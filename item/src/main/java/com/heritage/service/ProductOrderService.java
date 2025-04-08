package com.heritage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heritage.entity.Product;
import com.heritage.entity.ProductOrder;

public interface ProductOrderService extends IService<ProductOrder> {

    IPage<ProductOrder> searchByUserId(Long userId,Integer status, String sort, Integer page, Integer size);
    IPage<ProductOrder> searchProducts(String keyword, String category, String region, String sort, Integer page, Integer size);
    IPage<ProductOrder> searchAdminProducts(String keyword, String category, String region, String sort, Integer page, Integer size);

}