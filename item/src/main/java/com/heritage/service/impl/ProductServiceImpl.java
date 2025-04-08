package com.heritage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heritage.entity.Product;
import com.heritage.mapper.ProductMapper;
import com.heritage.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {
    
    @Override
    public IPage<Product> searchProducts(String keyword, String category, String region, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 1); // 只查询上架商品
        
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Product::getName, keyword)
                    .or()
                    .like(Product::getDescription, keyword)
                    .or()
                    .like(Product::getHeritageItem, keyword);
        }
        
        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(Product::getCategory, category);
        }
        
        // 地区筛选
        if (StringUtils.hasText(region)) {
            wrapper.eq(Product::getRegion, region);
        }
        
        // 排序
        if ("price-asc".equals(sort)) {
            wrapper.orderByAsc(Product::getPrice);
        } else if ("price-desc".equals(sort)) {
            wrapper.orderByDesc(Product::getPrice);
        } else if ("sales".equals(sort)) {
            wrapper.orderByDesc(Product::getSales);
        } else {
            wrapper.orderByDesc(Product::getCreateTime);
        }
        
        return page(new Page<>(page, size), wrapper);
    }

    @Override
    public IPage<Product> searchAdminProducts(String keyword, String category, String region, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();

        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Product::getName, keyword)
                    .or()
                    .like(Product::getDescription, keyword)
                    .or()
                    .like(Product::getHeritageItem, keyword);
        }

        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(Product::getCategory, category);
        }

        // 地区筛选
        if (StringUtils.hasText(region)) {
            wrapper.eq(Product::getRegion, region);
        }

        // 排序
        if ("price-asc".equals(sort)) {
            wrapper.orderByAsc(Product::getPrice);
        } else if ("price-desc".equals(sort)) {
            wrapper.orderByDesc(Product::getPrice);
        } else if ("sales".equals(sort)) {
            wrapper.orderByDesc(Product::getSales);
        } else {
            wrapper.orderByDesc(Product::getCreateTime);
        }

        return page(new Page<>(page, size), wrapper);
    }

    @Override
    public IPage<Product> newSearchAdminProducts(String keyword, String category, String region, String sort, Integer page, Integer size,Long userId) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getUserId,userId);
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Product::getName, keyword)
                    .or()
                    .like(Product::getDescription, keyword)
                    .or()
                    .like(Product::getHeritageItem, keyword);
        }

        // 类别筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(Product::getCategory, category);
        }

        // 地区筛选
        if (StringUtils.hasText(region)) {
            wrapper.eq(Product::getRegion, region);
        }

        // 排序
        if ("price-asc".equals(sort)) {
            wrapper.orderByAsc(Product::getPrice);
        } else if ("price-desc".equals(sort)) {
            wrapper.orderByDesc(Product::getPrice);
        } else if ("sales".equals(sort)) {
            wrapper.orderByDesc(Product::getSales);
        } else {
            wrapper.orderByDesc(Product::getCreateTime);
        }

        return page(new Page<>(page, size), wrapper);
    }
}