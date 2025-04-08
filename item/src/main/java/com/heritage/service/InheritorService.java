package com.heritage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heritage.entity.Inheritor;

public interface InheritorService extends IService<Inheritor> {
    IPage<Inheritor> searchInheritors(String keyword, String region, String title, String sort, Integer page, Integer size);
    IPage<Inheritor> newSearchInheritors(String keyword, String region, String title, String sort, Integer page, Integer size,Long userId);
}