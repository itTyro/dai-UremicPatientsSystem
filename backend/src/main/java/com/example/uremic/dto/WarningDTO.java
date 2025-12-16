package com.example.uremic.dto;

import com.example.uremic.entity.Message;
import lombok.Data;

@Data
public class WarningDTO extends Message {
    private String userName; // 患者姓名
    private String warningType; // 预警类型
    private Double value; // 预警值
} 