package com.example.uremic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("message")
public class Message {
    @TableId
    private Long id;
    private Long userId;
    private Integer type; // 0健康建议 1预警
    private String content;
    private Date createTime;
    private Integer readFlag;
}