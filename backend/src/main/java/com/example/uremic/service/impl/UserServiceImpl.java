package com.example.uremic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.uremic.entity.User;
import com.example.uremic.mapper.UserMapper;
import com.example.uremic.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {} 