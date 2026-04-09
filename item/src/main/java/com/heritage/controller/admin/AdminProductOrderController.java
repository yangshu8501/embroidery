package com.heritage.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.common.Result;
import com.heritage.entity.Product;
import com.heritage.entity.ProductOrder;
import com.heritage.service.ProductOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单管理
 */
@RestController
@RequestMapping("/admin/order")
@RequiredArgsConstructor
public class AdminProductOrderController {

    @Autowired
    private ProductOrderService productOrderService;

    // 新增：我的订单接口
    @GetMapping("/my")
    public Result<List<ProductOrder>> getMyOrders(@RequestParam Long userId) {
        List<ProductOrder> myOrders = productOrderService.list(
            new LambdaQueryWrapper<ProductOrder>()
                .eq(ProductOrder::getUserId, userId)
                .orderByDesc(ProductOrder::getCreateTime)
        );
        return Result.success(myOrders);
    }

    // 产品列表
    @GetMapping("/products")
    public Result<Map<String, Object>> getProductList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "12") Integer pageSize) {

        IPage<ProductOrder> pageResult = productOrderService.searchAdminProducts(keyword, category, region, sort, page, pageSize);
        List<String> categories = Arrays.asList("工艺品","服饰","日用品","家居饰品","手拿包", "香囊");
        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");

        Map<String, Object> data = new HashMap<>();
        data.put("products", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("categories", categories);
        data.put("regions", regions);

        return Result.success(data);
    }

    // 产品详情
    @GetMapping("/products/{id}")
    public Result<ProductOrder> getProductDetail(@PathVariable Long id) {
        ProductOrder product = productOrderService.getById(id);
        if (product == null) {
            return Result.error(404, "产品不存在");
        }
        return Result.success(product);
    }

    // 添加产品
    @PostMapping("/products/add")
    public Result<?> createProduct(@RequestBody ProductOrder product) {
        // 验证必填字段

        if (product.getUserId() == null) {
            return Result.error(400, "用户id不能为空");
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            return Result.error(400, "产品名称不能为空");
        }
        if (product.getCategory() == null || product.getCategory().trim().isEmpty()) {
            return Result.error(400, "产品类别不能为空");
        }
        if (product.getRegion() == null || product.getRegion().trim().isEmpty()) {
            return Result.error(400, "产品地区不能为空");
        }
        if (product.getHeritageItem() == null || product.getHeritageItem().trim().isEmpty()) {
            return Result.error(400, "刺绣项目不能为空");
        }

        boolean success = productOrderService.save(product);
        return success ? Result.success("添加成功") : Result.error(500, "添加失败");
    }

    // 更新产品
    @PutMapping("/products/{id}")
    public Result<?> updateProduct(@PathVariable Long id, @RequestBody ProductOrder product) {
        ProductOrder existingProduct = productOrderService.getById(id);
        if (existingProduct == null) {
            return Result.error(404, "产品不存在");
        }

        // 验证必填字段
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            return Result.error(400, "产品名称不能为空");
        }
        if (product.getCategory() == null || product.getCategory().trim().isEmpty()) {
            return Result.error(400, "产品类别不能为空");
        }
        if (product.getRegion() == null || product.getRegion().trim().isEmpty()) {
            return Result.error(400, "产品地区不能为空");
        }
        if (product.getHeritageItem() == null || product.getHeritageItem().trim().isEmpty()) {
            return Result.error(400, "刺绣项目不能为空");
        }

        product.setId(id);
        boolean success = productOrderService.updateById(product);
        return success ? Result.success("添加成功") : Result.error(500, "更新失败");
    }

    // 删除产品
    @DeleteMapping("/products/{id}")
    public Result<?> deleteProduct(@PathVariable Long id) {
        ProductOrder product = productOrderService.getById(id);
        if (product == null) {
            return Result.error(404, "产品订单不存在");
        }

        boolean success = productOrderService.removeById(id);
        return success ? Result.success("删除成功") : Result.error(500, "删除失败");
    }
}
