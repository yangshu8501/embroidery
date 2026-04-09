package com.heritage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heritage.entity.HeritageItem;
import com.heritage.mapper.HeritageItemMapper;
import com.heritage.service.HeritageItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HeritageItemServiceImpl extends ServiceImpl<HeritageItemMapper, HeritageItem> implements HeritageItemService {
    
    @Override
    public List<HeritageItem> getLatestItems(int limit) {
        return lambdaQuery()
                .orderByDesc(HeritageItem::getCreateTime)
                .last("LIMIT " + limit)
                .list();
    }

    @Override
    public List<HeritageItem> getAllItems() {
        return lambdaQuery()
                .orderByDesc(HeritageItem::getCreateTime)
                .list();
    }

    @Override
    public IPage<HeritageItem> searchItems(String keyword, String category, String region, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<HeritageItem> wrapper = new LambdaQueryWrapper<>();
        
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(HeritageItem::getName, keyword)
                    .or()
                    .like(HeritageItem::getDescription, keyword);
        }
        
        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(HeritageItem::getCategory, category);
        }
        
        // 地区筛选
        if (StringUtils.hasText(region)) {
            wrapper.eq(HeritageItem::getRegion, region);
        }
        
        // 排序
        if ("popular".equals(sort)) {
            wrapper.orderByDesc(HeritageItem::getViewCount);
        } else if ("name".equals(sort)) {
            wrapper.orderByAsc(HeritageItem::getName);
        } else {
            wrapper.orderByDesc(HeritageItem::getCreateTime);
        }
        
        return page(new Page<>(page, size), wrapper);
    }

    @Override
    public List<HeritageItem> getHotItems(Integer limit) {
        // 构建查询条件：按浏览量降序，取前limit条
        QueryWrapper<HeritageItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("view_count") // 假设表中有view_count（浏览量）字段
                   .last("LIMIT " + limit);    // 限制返回条数
        
        return this.list(queryWrapper);
    }
    
    @Override
    public IPage<HeritageItem> newSearchItems(String keyword, String category, String region, String sort, Integer page, Integer size,Long userId) {
        LambdaQueryWrapper<HeritageItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HeritageItem::getUserId,userId);
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(HeritageItem::getName, keyword)
                    .or()
                    .like(HeritageItem::getDescription, keyword);
        }

        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(HeritageItem::getCategory, category);
        }

        // 地区筛选
        if (StringUtils.hasText(region)) {
            wrapper.eq(HeritageItem::getRegion, region);
        }

        // 排序
        if ("popular".equals(sort)) {
            wrapper.orderByDesc(HeritageItem::getViewCount);
        } else if ("name".equals(sort)) {
            wrapper.orderByAsc(HeritageItem::getName);
        } else {
            wrapper.orderByDesc(HeritageItem::getCreateTime);
        }

        return page(new Page<>(page, size), wrapper);
    }
} 