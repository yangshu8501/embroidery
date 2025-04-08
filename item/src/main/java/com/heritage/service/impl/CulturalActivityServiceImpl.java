package com.heritage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heritage.entity.CulturalActivity;
import com.heritage.mapper.CulturalActivityMapper;
import com.heritage.service.CulturalActivityService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CulturalActivityServiceImpl extends ServiceImpl<CulturalActivityMapper, CulturalActivity> implements CulturalActivityService {

    @Override
    public IPage<CulturalActivity> searchActivities(String keyword, String category, String status, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<CulturalActivity> wrapper = new LambdaQueryWrapper<>();

        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(CulturalActivity::getTitle, keyword)
                    .or()
                    .like(CulturalActivity::getDescription, keyword)
                    .or()
                    .like(CulturalActivity::getLocation, keyword);
        }

        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(CulturalActivity::getCategory, category);
        }

        // 状态筛选   (0:未开始 1:进行中 2:已结束 3:已取消)
        if(!StringUtils.isEmpty(status)){
            wrapper.eq(CulturalActivity::getStatus, status);
        }

        LocalDateTime now = LocalDateTime.now();
        if ("upcoming".equals(status)) {
            wrapper.gt(CulturalActivity::getStartTime, now);
        } else if ("ongoing".equals(status)) {
            wrapper.le(CulturalActivity::getStartTime, now)
                    .ge(CulturalActivity::getEndTime, now);
        } else if ("ended".equals(status)) {
            wrapper.lt(CulturalActivity::getEndTime, now);
        }

        // 排序
        if ("startTime".equals(sort)) {
            wrapper.orderByAsc(CulturalActivity::getStartTime);
        } else if ("popular".equals(sort)) {
            wrapper.orderByDesc(CulturalActivity::getCurrentParticipants);
        } else {
            wrapper.orderByDesc(CulturalActivity::getCreateTime);
        }

        return page(new Page<>(page, size), wrapper);
    }

    @Override
    public List<CulturalActivity> getLatestActivities(int limit) {
        LambdaQueryWrapper<CulturalActivity> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(CulturalActivity::getCreateTime)
                .last("LIMIT " + limit);
        return list(wrapper);
    }

    @Override
    public Boolean saveC(CulturalActivity culturalActivity) {
        culturalActivity.setCurrentParticipants(culturalActivity.getCurrentParticipants()+1);
        return updateById(culturalActivity);
    }
}