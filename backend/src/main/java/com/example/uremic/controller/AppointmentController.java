package com.example.uremic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.uremic.entity.Appointment;
import com.example.uremic.entity.User;
import com.example.uremic.service.AppointmentService;
import com.example.uremic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;
    
    @Autowired
    private UserService userService;

    // 新增预约
    @PostMapping("")
    public Map<String, Object> add(@RequestBody Appointment appointment) {
        Map<String, Object> res = new HashMap<>();
        if (appointmentService.save(appointment)) {
            res.put("code", 0);
            res.put("msg", "预约成功");
        } else {
            res.put("code", 1);
            res.put("msg", "预约失败");
        }
        return res;
    }

    // 删除预约
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return appointmentService.removeById(id);
    }

    // 查询某用户的预约
    @GetMapping("/user/{userId}")
    public Map<String, Object> listByUser(@PathVariable Long userId) {
        Map<String, Object> res = new HashMap<>();
        List<Appointment> appointments = appointmentService.list(
            new QueryWrapper<Appointment>()
                .eq("user_id", userId)
                .orderByDesc("create_time")
        );
        if (ObjectUtils.isEmpty(appointments)) {
            res.put("code", 0);
            res.put("data", Collections.emptyList());
            return res;
        }
        
        // 获取所有相关医生的信息
        List<Long> doctorIds = appointments.stream()
            .map(Appointment::getDoctorId)
            .collect(Collectors.toList());
        List<User> doctors = userService.listByIds(doctorIds);
        Map<Long, String> doctorMap = doctors.stream()
            .collect(Collectors.toMap(User::getId, User::getName));
            
        // 将医生信息添加到预约数据中
        List<Map<String, Object>> appointmentList = appointments.stream()
            .map(apt -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", apt.getId());
                map.put("userId", apt.getUserId());
                map.put("doctorId", apt.getDoctorId());
                map.put("doctorName", doctorMap.get(apt.getDoctorId()));
                map.put("date", apt.getDate());
                map.put("status", apt.getStatus());
                map.put("createTime", apt.getCreateTime());
                return map;
            })
            .collect(Collectors.toList());
            
        res.put("code", 0);
        res.put("data", appointmentList);
        return res;
    }

    // 查询所有预约（管理端）
    @GetMapping("/all")
    public Map<String, Object> listAll() {
        Map<String, Object> res = new HashMap<>();
        List<Appointment> appointments = appointmentService.list();
        
        // 获取所有相关用户的信息
        List<Long> userIds = appointments.stream()
            .map(Appointment::getUserId)
            .collect(Collectors.toList());
        List<Long> doctorIds = appointments.stream()
            .map(Appointment::getDoctorId)
            .collect(Collectors.toList());
        userIds.addAll(doctorIds);
        
        List<User> users = userService.listByIds(userIds);
        Map<Long, String> userMap = users.stream()
            .collect(Collectors.toMap(User::getId, User::getName));
            
        // 将用户信息添加到预约数据中
        List<Map<String, Object>> appointmentList = appointments.stream()
            .map(apt -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", apt.getId());
                map.put("userId", apt.getUserId());
                map.put("userName", userMap.get(apt.getUserId()));
                map.put("doctorId", apt.getDoctorId());
                map.put("doctorName", userMap.get(apt.getDoctorId()));
                map.put("date", apt.getDate());
                map.put("status", apt.getStatus());
                map.put("createTime", apt.getCreateTime());
                return map;
            })
            .collect(Collectors.toList());
            
        res.put("code", 0);
        res.put("data", appointmentList);
        return res;
    }

    // 修改预约状态
    @PutMapping("")
    public boolean update(@RequestBody Appointment appointment) {
        return appointmentService.updateById(appointment);
    }
}