package com.heritage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heritage.entity.Product;
import com.heritage.entity.User;
// 同样改 Result 的包名！
import com.heritage.common.Result;

public interface ProductService extends IService<Product> {
    Result publishProduct(Product product, User loginUser);

    IPage<Product> searchProducts(String keyword, String category, String region, String sort, Integer page, Integer size);
    IPage<Product> searchAdminProducts(String keyword, String category, String region, String sort, Integer page, Integer size);

    IPage<Product> newSearchAdminProducts(String keyword, String category, String region, String sort, Integer page, Integer pageSize, Long userId);
}