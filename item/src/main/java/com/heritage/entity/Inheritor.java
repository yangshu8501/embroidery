package com.heritage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("inheritor")
public class Inheritor {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String avatar;
    private Integer age;
    private String gender;
    private String region;
    private String heritageItem;
    private String title; // 称号：如"国家级刺绣传承人"
    private String description;
    private String achievement; // 主要成就
    private String contact; // 联系方式
    private Integer status;
    private String artschool;        // 技艺流派
    private String representativeworks; // 代表作品
    private String inheritcontext;   // 传承脉络
    private String teachingexperience; // 教学经历

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
    private Long userId;
} 