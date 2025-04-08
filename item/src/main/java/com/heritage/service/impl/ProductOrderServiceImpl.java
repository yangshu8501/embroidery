package com.heritage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heritage.entity.ProductOrder;
import com.heritage.entity.ProductOrder;
import com.heritage.mapper.ProductMapper;
import com.heritage.mapper.ProductOrderMapper;
import com.heritage.service.ProductOrderService;
import com.heritage.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ProductOrderServiceImpl extends ServiceImpl<ProductOrderMapper, ProductOrder> implements ProductOrderService {

    @Override
    public IPage<ProductOrder> searchByUserId(Long userId, Integer status, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<ProductOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProductOrder::getStatus, status).eq(ProductOrder::getUserId,userId);
        // 排序
        if ("price-asc".equals(sort)) {
            wrapper.orderByAsc(ProductOrder::getPrice);
        } else if ("price-desc".equals(sort)) {
            wrapper.orderByDesc(ProductOrder::getPrice);
        } else {
            wrapper.orderByDesc(ProductOrder::getCreateTime);
        }
        return page(new Page<>(page, size), wrapper);
    }

    @Override
    public IPage<ProductOrder> searchProducts(String keyword, String category, String region, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<ProductOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProductOrder::getStatus, 1); // 只查询上架商品
        
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(ProductOrder::getName, keyword)
                    .or()
                    .like(ProductOrder::getDescription, keyword)
                    .or()
                    .like(ProductOrder::getHeritageItem, keyword);
        }
        
        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(ProductOrder::getCategory, category);
        }
        
        // 地区筛选
        if (StringUtils.hasText(region)) {
            wrapper.eq(ProductOrder::getRegion, region);
        }
        
        // 排序
        if ("price-asc".equals(sort)) {
            wrapper.orderByAsc(ProductOrder::getPrice);
        } else if ("price-desc".equals(sort)) {
            wrapper.orderByDesc(ProductOrder::getPrice);
        } else {
            wrapper.orderByDesc(ProductOrder::getCreateTime);
        }
        
        return page(new Page<>(page, size), wrapper);
    }

    @Override
    public IPage<ProductOrder> searchAdminProducts(String keyword, String category, String region, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<ProductOrder> wrapper = new LambdaQueryWrapper<>();

        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(ProductOrder::getName, keyword)
                    .or()
                    .like(ProductOrder::getDescription, keyword)
                    .or()
                    .like(ProductOrder::getHeritageItem, keyword);
        }

        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(ProductOrder::getCategory, category);
        }

        // 地区筛选
        if (StringUtils.hasText(region)) {
            wrapper.eq(ProductOrder::getRegion, region);
        }

        // 排序
        if ("price-asc".equals(sort)) {
            wrapper.orderByAsc(ProductOrder::getPrice);
        } else if ("price-desc".equals(sort)) {
            wrapper.orderByDesc(ProductOrder::getPrice);
        } else {
            wrapper.orderByDesc(ProductOrder::getCreateTime);
        }

        return page(new Page<>(page, size), wrapper);
    }

}