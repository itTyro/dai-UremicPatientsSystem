package com.example.uremic.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("health_record")
public class HealthRecord {
    @TableId
    private Long id;
    private Long userId;
    private Double weight;
    private Double bmi;
    private Integer age;
    private Integer gender;
    private Integer bloodPressureHigh;
    private Integer bloodPressureLow;
    private Double bloodSugar;
    private Double potassium;
    private Double cholesterol;
    private Double creatinine;
    private Date recordTime;
}
