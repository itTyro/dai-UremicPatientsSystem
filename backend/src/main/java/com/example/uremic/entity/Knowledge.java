package com.example.uremic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("knowledge")
public class Knowledge {
    @TableId
    private Long id;
    private String title;
    private String content;
    private Date createTime;
} 