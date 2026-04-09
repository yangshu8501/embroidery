package com.heritage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("heritage_item")
public class HeritageItem {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String category;
    private String region;
    private String description;
    private String coverImage;
    private String content;
    private Integer status;
    private Integer level;
    private Integer viewCount;
    private Integer favoriteCount;
    private Long userId;
    private String embroideryType;
    private String regionFeature;
    private String craftFeature;
    private String culturalMeaning;
    private String theme;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

}