package com.example.uremic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("user")
public class User {
    @TableId
    private Long id;
    private String username;
    private String password;
    private String name;
    private Integer age;
    private Integer gender;
    private String phone;
    private Integer role;
    private Date createTime;
} 