package com.example.uremic.dto;

import com.example.uremic.entity.Message;
import lombok.Data;
import java.util.Date;

@Data
public class MessageDTO extends Message {
    private String userName; // 接收人姓名
} 