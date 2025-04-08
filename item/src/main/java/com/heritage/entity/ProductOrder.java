package com.heritage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("product_order")
public class ProductOrder {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long proId;
    private Long userId;
    private String name;
    private String category;
    private String region;
    private String description;
    private String coverImage;
    private String images; // 图片列表，以逗号分隔
    private String details;
    private BigDecimal price;
    private String heritageItem; // 关联的非遗项目
    private String inheritor; // 制作传承人
    private String materials; // 材料工艺
    private Integer status;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
    @TableField(exist = false)
    private Integer stock;
    @TableField(exist = false)
    private Integer sales;
}