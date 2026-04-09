package com.heritage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heritage.entity.Product;
import com.heritage.entity.User;
import com.heritage.mapper.ProductMapper;
import com.heritage.service.ProductService;
// 改 Result 包名！
import com.heritage.common.Result;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    // 发布作品（只有 aaa 能发）
    @Override
    public Result publishProduct(Product product, User loginUser) {
        if (loginUser == null) {
            return Result.error("请先登录");
        }
        if (!"2".equals(loginUser.getRadio())) {
            return Result.error("权限不足：只有继承人可以发布作品");
        }
        if (!"aaa".equals(loginUser.getUsername())) {
            return Result.error("权限不足：只有继承人账号 aaa 可发布");
        }
        product.setUserId(loginUser.getId());
        product.setStatus(1);
        save(product);
        return Result.success("作品发布成功");
    }

    // 下面是你原来的所有代码，保持不变
    @Override
    public IPage<Product> searchProducts(String keyword, String category, String region, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 1);
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Product::getName, keyword)
                    .or()
                    .like(Product::getDescription, keyword)
                    .or()
                    .like(Product::getHeritageItem, keyword);
        }
        if (StringUtils.hasText(category)) {
            wrapper.eq(Product::getCategory, category);
        }
        if (StringUtils.hasText(region)) {
            wrapper.eq(Product::getRegion, region);
        }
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
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Product::getName, keyword)
                    .or()
                    .like(Product::getDescription, keyword)
                    .or()
                    .like(Product::getHeritageItem, keyword);
        }
        if (StringUtils.hasText(category)) {
            wrapper.eq(Product::getCategory, category);
        }
        if (StringUtils.hasText(region)) {
            wrapper.eq(Product::getRegion, region);
        }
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
    public IPage<Product> newSearchAdminProducts(String keyword, String category, String region, String sort, Integer page, Integer size, Long userId) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getUserId, userId);
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Product::getName, keyword)
                    .or()
                    .like(Product::getDescription, keyword)
                    .or()
                    .like(Product::getHeritageItem, keyword);
        }
        if (StringUtils.hasText(category)) {
            wrapper.eq(Product::getCategory, category);
        }
        if (StringUtils.hasText(region)) {
            wrapper.eq(Product::getRegion, region);
        }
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