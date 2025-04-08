package com.heritage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heritage.entity.Video;
import com.heritage.mapper.VideoMapper;
import com.heritage.service.VideoService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class VideoServiceImpl extends ServiceImpl<VideoMapper, Video> implements VideoService {
    
    @Override
    public IPage<Video> searchVideos(String keyword, String category, String heritageItem, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<Video> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Video::getStatus, 1); // 只查询已发布视频
        
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Video::getTitle, keyword)
                    .or()
                    .like(Video::getDescription, keyword)
                    .or()
                    .like(Video::getHeritageItem, keyword);
        }
        
        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(Video::getCategory, category);
        }
        
        // 非遗项目筛选
        if (StringUtils.hasText(heritageItem)) {
            wrapper.eq(Video::getHeritageItem, heritageItem);
        }
        
        // 排序
        if ("views".equals(sort)) {
            wrapper.orderByDesc(Video::getViewCount);
        } else if ("likes".equals(sort)) {
            wrapper.orderByDesc(Video::getLikeCount);
        } else {
            wrapper.orderByDesc(Video::getCreateTime);
        }
        
        return page(new Page<>(page, size), wrapper);
    }
    @Override
    public IPage<Video> newSearchVideos(String keyword, String category, String heritageItem, String sort, Integer page, Integer size,Long userId) {
        LambdaQueryWrapper<Video> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Video::getStatus, 1); // 只查询已发布视频
        wrapper.eq(Video::getUserId,userId);

        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Video::getTitle, keyword)
                    .or()
                    .like(Video::getDescription, keyword)
                    .or()
                    .like(Video::getHeritageItem, keyword);
        }

        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(Video::getCategory, category);
        }

        // 非遗项目筛选
        if (StringUtils.hasText(heritageItem)) {
            wrapper.eq(Video::getHeritageItem, heritageItem);
        }

        // 排序
        if ("views".equals(sort)) {
            wrapper.orderByDesc(Video::getViewCount);
        } else if ("likes".equals(sort)) {
            wrapper.orderByDesc(Video::getLikeCount);
        } else {
            wrapper.orderByDesc(Video::getCreateTime);
        }

        return page(new Page<>(page, size), wrapper);
    }
}