package com.heritage.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.common.Result;
import com.heritage.entity.*;
import com.heritage.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
// @CrossOrigin(origins = "*", allowCredentials = "true")
@CrossOrigin(originPatterns = "http://localhost:8081", allowCredentials = "true") // 正确写法
public class ApiController {

    private final CulturalActivityService activityService;
    private final HeritageItemService heritageItemService;
    private final InheritorService inheritorService;
    private final ProductService productService;
    private final ProductOrderService productOrderService;
    private final VideoService videoService;
    private final CommunityService communityService;
    private final UserService userService;

    // 首页数据
    @GetMapping("/home")
    public Result<Map<String, Object>> getHomeData() {
        Map<String, Object> data = new HashMap<>();
        data.put("items", heritageItemService.getLatestItems(4));
        return Result.success(data);
    }

    // 刺绣项目列表
    @GetMapping("/heritage")
    public Result<Map<String, Object>> getHeritageList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page) {
        
        IPage<HeritageItem> pageResult = heritageItemService.searchItems(keyword, category, region, sort, page, 12);
        List<String> categories = Arrays.asList("苏绣（江苏苏州）","湘绣（湖南长沙）","粤绣（广东广州）","蜀绣（四川成都）");
        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");
        Map<String, Object> data = new HashMap<>();
        data.put("items", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("categories", categories);
        data.put("regions", regions);
        
        return Result.success(data);
    }

    @GetMapping("/heritage/hot")
    public Result<List<HeritageItem>> getHotHeritage() {
        // 调用service层获取热门刺绣列表（建议返回8-10条）
        List<HeritageItem> hotItems = heritageItemService.getHotItems(8);
        // 返回成功结果，格式与前端预期一致
        return Result.success(hotItems);
    }

    // 刺绣项目详情
    @GetMapping("/heritage/{id}")
    public Result<HeritageItem> getHeritageDetail(@PathVariable Long id) {
        HeritageItem item = heritageItemService.getById(id);
        if (item == null) {
            return Result.error(404, "刺绣项目不存在");
        }
        return Result.success(item);
    }

    // 刺绣项目评论列表（新增）
    @GetMapping("/heritage/{id}/comments")
    public Result<Map<String, Object>> getHeritageComments(
            @PathVariable Long id,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        try {
            IPage<Comment> pageResult = communityService.getCommentsByHeritageId(id, page, size);
            Map<String, Object> data = new HashMap<>();
            data.put("comments", pageResult.getRecords());
            data.put("total", pageResult.getTotal());
            data.put("pages", pageResult.getPages());
            return Result.success(data);
        } catch (Exception e) {
            return Result.error(500, "评论加载失败：" + e.getMessage());
        }
    }

    // 传承人列表
    @GetMapping("/inheritors")
    public Result<Map<String, Object>> getInheritorList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String region,
            @RequestParam(required = false) String title,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page) {

        IPage<Inheritor> pageResult = inheritorService.searchInheritors(keyword, region, title, sort, page, 12);
        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");

        Map<String, Object> data = new HashMap<>();
        data.put("inheritors", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("regions", regions);

        return Result.success(data);
    }

    // 传承人详情
    @GetMapping("/inheritors/{id}")
    public Result<Inheritor> getInheritorDetail(@PathVariable Long id) {
        Inheritor inheritor = inheritorService.getById(id);
        if (inheritor == null) {
            return Result.error(404, "传承人不存在");
        }
        return Result.success(inheritor);
    }

    // 地区
    @GetMapping("/regions")
    public Result<Map<String, Object>> getRegions() {

        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");

        Map<String, Object> data = new HashMap<>();
        data.put("regions", regions);
        return Result.success(data);
    }

    // 产品列表
    @GetMapping("/products")
    public Result<Map<String, Object>> getProductList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page) {

        IPage<Product> pageResult = productService.searchProducts(keyword, category, region, sort, page, 12);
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
    public Result<Product> getProductDetail(@PathVariable Long id) {
        Product product = productService.getById(id);
        if (product == null) {
            return Result.error(404, "产品不存在");
        }
        return Result.success(product);
    }

    // 购买产品
    @PostMapping("/product/order/add")
    public Result<?> createProduct(@RequestBody ProductOrder product) {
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
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return Result.error("请先登录");
        }
        Product product1 = new Product();
        product1.setId(product.getId());
        product1.setStock(product.getStock()-1); //库存减一
        product1.setSales(product.getSales()+1); //销量加一
        productService.updateById(product1);
        product.setUserId(currentUser.getId());
        product.setProId(product.getId());
        boolean success = productOrderService.save(product);
        return success ? Result.success("购买成功") : Result.error(500, "购买失败");
    }

    // 产品订单列表
    @GetMapping("/product/orders")
    public Result<Map<String, Object>> getProductOrderList(
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return Result.error("请先登录");
        }
        IPage<ProductOrder> pageResult = productOrderService.searchByUserId(currentUser.getId(), 1, sort, page, 12);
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

    // 视频列表
    @GetMapping("/videos")
    public Result<Map<String, Object>> getVideoList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String heritageItem,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page) {

        IPage<Video> pageResult = videoService.searchVideos(keyword, category, heritageItem, sort, page, 12);
        List<String> categories = Arrays.asList("技艺教学", "制作过程", "文化讲解", "活动记录");

        Map<String, Object> data = new HashMap<>();
        data.put("videos", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("categories", categories);

        return Result.success(data);
    }

    // 视频详情
    @GetMapping("/videos/{id}")
    public Result<Video> getVideoDetail(@PathVariable Long id) {
        Video video = videoService.getById(id);
        if (video == null) {
            return Result.error(404, "视频不存在");
        }
        return Result.success(video);
    }

    // 活动列表
    @GetMapping("/activities")
    public Result<Map<String, Object>> getActivityList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page) {
        System.out.println("111111--"+status);
        IPage<CulturalActivity> pageResult = activityService.searchActivities(keyword, category, status, sort, page, 9);
        List<String> categories = Arrays.asList("展览展示", "技艺体验", "讲座论坛", "文化节庆");

        Map<String, Object> data = new HashMap<>();
        data.put("activities", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("categories", categories);
        return Result.success(data);
    }

    // 活动类型
    @GetMapping("/activities/categories")
    public Result<Map<String, Object>> getCategories() {

        List<String> categories = Arrays.asList("展览展示", "技艺体验", "讲座论坛", "文化节庆");

        Map<String, Object> data = new HashMap<>();
        data.put("categories", categories);
        return Result.success(data);
    }

    // 活动详情
    @GetMapping("/activities/{id}")
    public Result<CulturalActivity> getActivityDetail(@PathVariable Long id) {
        CulturalActivity activity = activityService.getById(id);
        if (activity == null) {
            return Result.error(404, "活动不存在");
        }
        return Result.success(activity);
    }

    // 社区帖子列表
    @GetMapping("/community")
    public Result<Map<String, Object>> getCommunityList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page) {

        IPage<Post> pageResult = communityService.searchPosts(keyword, category, sort, page, 10);
        List<String> categories = Arrays.asList("讨论", "提问", "分享", "建议");

        Map<String, Object> data = new HashMap<>();
        data.put("posts", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        data.put("categories", categories);

        return Result.success(data);
    }

    // 帖子详情
    @GetMapping("/community/posts/{id}")
    public Result<Map<String, Object>> getPostDetail(@PathVariable Long id) {
        try {
            Post post = communityService.getPostById(id);
            if (post == null) {
                return Result.error(404, "帖子不存在");
            }

            // 增加浏览次数（判空避免空指针）
            communityService.incrementViewCount(id);

            // 获取评论列表（兜底处理，避免空指针导致500）
            List<Comment> comments;
            try {
                comments = communityService.getCommentsByPostId(id);
            } catch (Exception e) {
                comments = new ArrayList<>(); // 评论查询失败时返回空列表
            }

            Map<String, Object> data = new HashMap<>();
            data.put("post", post);
            data.put("comments", comments);

            return Result.success(data);
        } catch (Exception e) {
            // 全局捕获异常，避免返回500
            return Result.error(500, "帖子加载失败：" + e.getMessage());
        }
    }
} 