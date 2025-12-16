package com.example.uremic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.uremic.entity.HealthRecord;
import com.example.uremic.service.HealthRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/healthRecord")
public class HealthRecordController {
    @Autowired
    private HealthRecordService healthRecordService;

    // 新增健康记录
    @PostMapping("")
    public boolean add(@RequestBody HealthRecord record) {
        return healthRecordService.save(record);
    }

    // 修改健康记录
    @PutMapping("")
    public boolean update(@RequestBody HealthRecord record) {
        return healthRecordService.updateById(record);
    }

    // 删除健康记录
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return healthRecordService.removeById(id);
    }

    // 查询某用户的健康记录
    @GetMapping("/user/{userId}")
    public List<HealthRecord> listByUser(@PathVariable Long userId) {
        return healthRecordService.list(new QueryWrapper<HealthRecord>().eq("user_id", userId).orderByDesc("record_time"));
    }

    // 查询所有健康记录（管理端用）
    @GetMapping("/all")
    public List<HealthRecord> listAll() {
        return healthRecordService.list();
    }
} 