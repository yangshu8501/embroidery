package com.heritage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heritage.entity.CulturalActivity;

import java.util.List;

public interface CulturalActivityService extends IService<CulturalActivity> {
    IPage<CulturalActivity> searchActivities(String keyword, String category, String status, String sort, Integer page, Integer size);
    
    List<CulturalActivity> getLatestActivities(int limit);

    Boolean saveC(CulturalActivity culturalActivity);
}