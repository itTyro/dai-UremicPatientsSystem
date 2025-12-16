package com.example.uremic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.uremic.entity.HealthRecord;
import com.example.uremic.entity.User;
import com.example.uremic.service.HealthRecordService;
import com.example.uremic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {
    @Autowired
    private HealthRecordService healthRecordService;
    
    @Autowired
    private UserService userService;

    // 获取各项健康指标合格/不合格人数和比例
    @GetMapping("/overview")
    public Map<String, Object> overview() {
        List<HealthRecord> list = healthRecordService.list();
        int total = list.size();
        int bmiOk = 0, bpOk = 0, sugarOk = 0, potassiumOk = 0, cholOk = 0, creaOk = 0;
        for (HealthRecord r : list) {
            if (r.getBmi() != null && r.getBmi() >= 18.5 && r.getBmi() <= 23.9) bmiOk++;
            if (r.getBloodPressureLow() != null && r.getBloodPressureLow() < 80 && r.getBloodPressureHigh() != null && r.getBloodPressureHigh() < 120) bpOk++;
            if (r.getBloodSugar() != null && r.getBloodSugar() >= 3.9 && r.getBloodSugar() <= 6.1) sugarOk++;
            if (r.getPotassium() != null && r.getPotassium() >= 3.5 && r.getPotassium() <= 5.5) potassiumOk++;
            if (r.getCholesterol() != null && r.getCholesterol() >= 3.0 && r.getCholesterol() <= 5.2) cholOk++;
            if (r.getGender() != null && r.getCreatinine() != null) {
                if ((r.getGender() == 1 && r.getCreatinine() >= 100 && r.getCreatinine() <= 110) || (r.getGender() == 0 && r.getCreatinine() >= 90 && r.getCreatinine() <= 100)) creaOk++;
            }
        }
        Map<String, Object> res = new HashMap<>();
        res.put("total", total);
        res.put("bmiOk", bmiOk);
        res.put("bmiNotOk", total - bmiOk);
        res.put("bmiRate", total == 0 ? 0 : bmiOk * 1.0 / total);
        res.put("bpOk", bpOk);
        res.put("bpNotOk", total - bpOk);
        res.put("bpRate", total == 0 ? 0 : bpOk * 1.0 / total);
        res.put("sugarOk", sugarOk);
        res.put("sugarNotOk", total - sugarOk);
        res.put("sugarRate", total == 0 ? 0 : sugarOk * 1.0 / total);
        res.put("potassiumOk", potassiumOk);
        res.put("potassiumNotOk", total - potassiumOk);
        res.put("potassiumRate", total == 0 ? 0 : potassiumOk * 1.0 / total);
        res.put("cholOk", cholOk);
        res.put("cholNotOk", total - cholOk);
        res.put("cholRate", total == 0 ? 0 : cholOk * 1.0 / total);
        res.put("creaOk", creaOk);
        res.put("creaNotOk", total - creaOk);
        res.put("creaRate", total == 0 ? 0 : creaOk * 1.0 / total);
        return res;
    }

    // 获取各项指标不合格的详细用户列表
    @GetMapping("/warning-list")
    public Map<String, Object> warningList() {
        List<HealthRecord> list = healthRecordService.list();
        List<User> users = userService.list();
        Map<Long, String> userMap = users.stream()
            .collect(Collectors.toMap(User::getId, User::getName));
            
        Map<String, Object> res = new HashMap<>();
        res.put("bmiWarning", list.stream()
            .filter(r -> r.getBmi() == null || r.getBmi() < 18.5 || r.getBmi() > 23.9)
            .map(r -> {
                Map<String, Object> record = new HashMap<>();
                record.put("userId", r.getUserId());
                record.put("userName", userMap.get(r.getUserId()));
                record.put("bmi", r.getBmi());
                record.put("recordTime", r.getRecordTime());
                return record;
            })
            .toArray());
            
        res.put("bpWarning", list.stream()
            .filter(r -> r.getBloodPressureLow() == null || r.getBloodPressureLow() >= 80 || r.getBloodPressureHigh() == null || r.getBloodPressureHigh() >= 120)
            .map(r -> {
                Map<String, Object> record = new HashMap<>();
                record.put("userId", r.getUserId());
                record.put("userName", userMap.get(r.getUserId()));
                record.put("bloodPressureHigh", r.getBloodPressureHigh());
                record.put("bloodPressureLow", r.getBloodPressureLow());
                record.put("recordTime", r.getRecordTime());
                return record;
            })
            .toArray());
            
        res.put("sugarWarning", list.stream()
            .filter(r -> r.getBloodSugar() == null || r.getBloodSugar() < 3.9 || r.getBloodSugar() > 6.1)
            .map(r -> {
                Map<String, Object> record = new HashMap<>();
                record.put("userId", r.getUserId());
                record.put("userName", userMap.get(r.getUserId()));
                record.put("bloodSugar", r.getBloodSugar());
                record.put("recordTime", r.getRecordTime());
                return record;
            })
            .toArray());
            
        res.put("potassiumWarning", list.stream()
            .filter(r -> r.getPotassium() == null || r.getPotassium() < 3.5 || r.getPotassium() > 5.5)
            .map(r -> {
                Map<String, Object> record = new HashMap<>();
                record.put("userId", r.getUserId());
                record.put("userName", userMap.get(r.getUserId()));
                record.put("potassium", r.getPotassium());
                record.put("recordTime", r.getRecordTime());
                return record;
            })
            .toArray());
            
        res.put("cholWarning", list.stream()
            .filter(r -> r.getCholesterol() == null || r.getCholesterol() < 3.0 || r.getCholesterol() > 5.2)
            .map(r -> {
                Map<String, Object> record = new HashMap<>();
                record.put("userId", r.getUserId());
                record.put("userName", userMap.get(r.getUserId()));
                record.put("cholesterol", r.getCholesterol());
                record.put("recordTime", r.getRecordTime());
                return record;
            })
            .toArray());
            
        res.put("creaWarning", list.stream()
            .filter(r -> r.getGender() == null || r.getCreatinine() == null || 
                (r.getGender() == 1 && (r.getCreatinine() < 100 || r.getCreatinine() > 110)) || 
                (r.getGender() == 0 && (r.getCreatinine() < 90 || r.getCreatinine() > 100)))
            .map(r -> {
                Map<String, Object> record = new HashMap<>();
                record.put("userId", r.getUserId());
                record.put("userName", userMap.get(r.getUserId()));
                record.put("creatinine", r.getCreatinine());
                record.put("recordTime", r.getRecordTime());
                return record;
            })
            .toArray());
            
        return res;
    }

    // 获取整体健康状况分布
    @GetMapping("/health-distribution")
    public Map<String, Object> healthDistribution() {
        List<HealthRecord> list = healthRecordService.list();
        int total = list.size();
        int normal = 0;
        
        for (HealthRecord r : list) {
            boolean isNormal = true;
            // 检查BMI
            if (r.getBmi() == null || r.getBmi() < 18.5 || r.getBmi() > 23.9) isNormal = false;
            // 检查血压
            if (r.getBloodPressureLow() == null || r.getBloodPressureLow() >= 80 || 
                r.getBloodPressureHigh() == null || r.getBloodPressureHigh() >= 120) isNormal = false;
            // 检查血糖
            if (r.getBloodSugar() == null || r.getBloodSugar() < 3.9 || r.getBloodSugar() > 6.1) isNormal = false;
            // 检查血钾
            if (r.getPotassium() == null || r.getPotassium() < 3.5 || r.getPotassium() > 5.5) isNormal = false;
            // 检查胆固醇
            if (r.getCholesterol() == null || r.getCholesterol() < 3.0 || r.getCholesterol() > 5.2) isNormal = false;
            // 检查肌酐
            if (r.getGender() == null || r.getCreatinine() == null || 
                (r.getGender() == 1 && (r.getCreatinine() < 100 || r.getCreatinine() > 110)) || 
                (r.getGender() == 0 && (r.getCreatinine() < 90 || r.getCreatinine() > 100))) isNormal = false;
                
            if (isNormal) normal++;
        }
        
        Map<String, Object> res = new HashMap<>();
        res.put("total", total);
        res.put("normal", normal);
        res.put("abnormal", total - normal);
        res.put("normalRate", total == 0 ? 0 : normal * 1.0 / total);
        res.put("abnormalRate", total == 0 ? 0 : (total - normal) * 1.0 / total);
        return res;
    }
}
