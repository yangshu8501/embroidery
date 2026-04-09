package com.heritage.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.entity.Product;
import com.heritage.service.ProductService;
import com.heritage.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    // ===================== ✅ 发布产品（继承人用） =====================
    @PostMapping("/publish")
    public Result publish(@RequestBody Product product, HttpServletRequest request) {
        // 给默认值
        if (product.getSales() == null) {
            product.setSales(0);
        }
        product.setStatus(1); // 上架状态

        // 绑定当前传承人ID（你之前写死12，现在保留，因为你只有一个传承人）
        product.setUserId(12L); 

        // 保存到数据库
        productService.save(product);
        return Result.success("发布成功");
    }

    // ===================== ✅ 产品列表（所有人看） =====================
    @GetMapping("/list")
    public Result list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(defaultValue = "createTime") String sort) {
        
        IPage<Product> productPage = productService.searchProducts(keyword, category, region, sort, page, size);
        return Result.success(productPage);
    }

    // ===================== ✅【新增】删除产品（只能删自己的） =====================
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id, HttpServletRequest request) {
        // 1. 先查产品是否存在
        Product product = productService.getById(id);
        if (product == null) {
            return Result.error("产品不存在");
        }

        // 2. 校验：只能删除自己发布的产品
        // 你目前只有传承人 aaa，userId=12，所以直接校验
        if (!product.getUserId().equals(12L)) {
            return Result.error("无权限删除他人产品");
        }

        // 3. 执行删除
        productService.removeById(id);
        return Result.success("删除成功");
    }
}