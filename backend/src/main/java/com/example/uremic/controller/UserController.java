package com.example.uremic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.uremic.entity.User;
import com.example.uremic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    // 用户注册
    @PostMapping
    public Map<String, Object> register(@RequestBody User user) {
        Map<String, Object> res = new HashMap<>();
        if (userService.getOne(new QueryWrapper<User>().eq("username", user.getUsername())) != null) {
            res.put("code", 1);
            res.put("msg", "用户名已存在");
            return res;
        }
        userService.save(user);
        res.put("code", 0);
        res.put("msg", "注册成功");
        return res;
    }

    // 用户登录
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User user) {
        Map<String, Object> res = new HashMap<>();
        User dbUser = userService.getOne(new QueryWrapper<User>().eq("username", user.getUsername()).eq("password", user.getPassword()));
        if (dbUser == null) {
            res.put("code", 1);
            res.put("msg", "用户名或密码错误");
            return res;
        }
        res.put("code", 0);
        res.put("msg", "登录成功");
        res.put("user", dbUser);
        return res;
    }

    // 获取用户信息
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getById(id);
    }

    // 修改用户信息
    @PutMapping("")
    public boolean updateUser(@RequestBody User user) {
        return userService.updateById(user);
    }

    // 获取所有用户（管理端用）
    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.list();
    }

    @DeleteMapping("{id}")
    public boolean deleteUserById(@PathVariable Long id) {
        return userService.removeById(id);
    }

    // 获取所有医生列表
    @GetMapping("/doctors")
    public Map<String, Object> getDoctors() {
        Map<String, Object> res = new HashMap<>();
        List<User> doctors = userService.list(new QueryWrapper<User>().eq("role", 2));
        res.put("code", 0);
        res.put("data", doctors);
        return res;
    }
} 