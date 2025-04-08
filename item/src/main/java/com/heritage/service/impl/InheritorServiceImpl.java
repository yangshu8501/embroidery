package com.heritage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heritage.entity.Inheritor;
import com.heritage.mapper.InheritorMapper;
import com.heritage.service.InheritorService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class InheritorServiceImpl extends ServiceImpl<InheritorMapper, Inheritor> implements InheritorService {
    
    @Override
    public IPage<Inheritor> searchInheritors(String keyword, String region, String title, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<Inheritor> wrapper = new LambdaQueryWrapper<>();
        
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Inheritor::getName, keyword)
                    .or()
                    .like(Inheritor::getDescription, keyword)
                    .or()
                    .like(Inheritor::getHeritageItem, keyword);
        }
        
        // 地区筛选
        if (StringUtils.hasText(region)) {
            wrapper.eq(Inheritor::getRegion, region);
        }
        
        // 称号筛选
        if (StringUtils.hasText(title)) {
            wrapper.eq(Inheritor::getTitle, title);
        }
        
        // 排序
        if ("age".equals(sort)) {
            wrapper.orderByDesc(Inheritor::getAge);
        } else if ("name".equals(sort)) {
            wrapper.orderByAsc(Inheritor::getName);
        } else {
            wrapper.orderByDesc(Inheritor::getCreateTime);
        }
        
        return page(new Page<>(page, size), wrapper);
    }
    @Override
    public IPage<Inheritor> newSearchInheritors(String keyword, String region, String title, String sort, Integer page, Integer size,Long userId) {
        LambdaQueryWrapper<Inheritor> wrapper = new LambdaQueryWrapper<>();
        if(userId != 1){  //不是管理员只能查询自己的
            wrapper.eq(Inheritor::getUserId,userId);
        }
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Inheritor::getName, keyword)
                    .or()
                    .like(Inheritor::getDescription, keyword)
                    .or()
                    .like(Inheritor::getHeritageItem, keyword);
        }

        // 地区筛选
        if (StringUtils.hasText(region)) {
            wrapper.eq(Inheritor::getRegion, region);
        }

        // 称号筛选
        if (StringUtils.hasText(title)) {
            wrapper.eq(Inheritor::getTitle, title);
        }

        // 排序
        if ("age".equals(sort)) {
            wrapper.orderByDesc(Inheritor::getAge);
        } else if ("name".equals(sort)) {
            wrapper.orderByAsc(Inheritor::getName);
        } else {
            wrapper.orderByDesc(Inheritor::getCreateTime);
        }

        return page(new Page<>(page, size), wrapper);
    }
} 