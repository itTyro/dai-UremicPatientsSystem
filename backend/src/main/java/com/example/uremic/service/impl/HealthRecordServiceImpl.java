package com.example.uremic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.uremic.entity.HealthRecord;
import com.example.uremic.mapper.HealthRecordMapper;
import com.example.uremic.service.HealthRecordService;
import org.springframework.stereotype.Service;

@Service
public class HealthRecordServiceImpl extends ServiceImpl<HealthRecordMapper, HealthRecord> implements HealthRecordService {} 