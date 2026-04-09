package com.heritage.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heritage.entity.HeritageItem;
import com.baomidou.mybatisplus.core.metadata.IPage;

import java.util.List;

public interface HeritageItemService extends IService<HeritageItem> {
    List<HeritageItem> getLatestItems(int limit);
    List<HeritageItem> getAllItems();
    List<HeritageItem> getHotItems(Integer limit);
    IPage<HeritageItem> searchItems(String keyword, String category, String region, String sort, Integer page, Integer size);
    IPage<HeritageItem> newSearchItems(String keyword, String category, String region, String sort, Integer page, Integer size,Long id);
}