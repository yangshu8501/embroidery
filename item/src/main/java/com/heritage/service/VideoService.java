package com.heritage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heritage.entity.Video;

public interface VideoService extends IService<Video> {
    IPage<Video> searchVideos(String keyword, String category, String heritageItem, String sort, Integer page, Integer size);

    IPage<Video> newSearchVideos(String keyword, String category, String heritageItem, String sort, Integer page,Integer size, Long userId);
}