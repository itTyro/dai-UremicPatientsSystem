package com.example.uremic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@TableName("appointment")
public class Appointment {
    @TableId
    private Long id;
    private Long userId;
    private Long doctorId;
    private LocalDateTime date;
    private Integer status;
    private Date createTime;
} 