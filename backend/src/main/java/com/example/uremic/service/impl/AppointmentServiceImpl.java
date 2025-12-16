package com.example.uremic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.uremic.entity.Appointment;
import com.example.uremic.mapper.AppointmentMapper;
import com.example.uremic.service.AppointmentService;
import org.springframework.stereotype.Service;

@Service
public class AppointmentServiceImpl extends ServiceImpl<AppointmentMapper, Appointment> implements AppointmentService {} 