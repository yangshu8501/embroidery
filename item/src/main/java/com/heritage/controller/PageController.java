package com.heritage.controller;

import com.heritage.entity.*;
import com.heritage.service.CulturalActivityService;
import com.heritage.service.UserService;
import com.heritage.service.HeritageItemService;
import com.heritage.service.InheritorService;
import com.heritage.service.ProductService;
import com.heritage.service.VideoService;
import com.heritage.service.CommunityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import com.baomidou.mybatisplus.core.metadata.IPage;

import java.util.Arrays;
import java.util.List;

@Controller
public class PageController {

    @Autowired
    private CulturalActivityService activityService;

    @Autowired
    private UserService userService;

    @Autowired
    private HeritageItemService heritageItemService;

    @Autowired
    private InheritorService inheritorService;

    @Autowired
    private ProductService productService;

    @Autowired
    private VideoService videoService;

    @Autowired
    private CommunityService communityService;

    @GetMapping("/")
    public String index(Model model) {
        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 获取最新活动
        model.addAttribute("activities", activityService.getLatestActivities(5));

        // 获取非遗项目
        model.addAttribute("heritageItems", heritageItemService.getLatestItems(6));

        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/heritage/{id}")
    public String heritageDetail(@PathVariable Long id, Model model) {
        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 获取非遗项目详情
        HeritageItem item = heritageItemService.getById(id);
        if (item == null) {
            throw new RuntimeException("非遗项目不存在");
        }
        model.addAttribute("item", item);

        return "heritage/detail";
    }

    @GetMapping("/heritage")
    public String heritageList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            Model model) {

        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 搜索非遗项目
        IPage<HeritageItem> pageResult = heritageItemService.searchItems(keyword, category, region, sort, page, 12);

        // 添加类别和地区列表
        List<String> categories = Arrays.asList("传统技艺", "传统美术", "传统音乐", "传统舞蹈", "传统戏剧", "传统体育");
        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");

        model.addAttribute("heritageItems", pageResult.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageResult.getPages());
        model.addAttribute("totalElements", pageResult.getTotal());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedRegion", region);
        model.addAttribute("selectedSort", sort);
        model.addAttribute("categories", categories);
        model.addAttribute("regions", regions);

        return "heritage/list";
    }

    @GetMapping("/inheritors")
    public String inheritorList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String region,
            @RequestParam(required = false) String title,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            Model model) {

        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 搜索传承人
        IPage<Inheritor> pageResult = inheritorService.searchInheritors(keyword, region, title, sort, page, 12);

        // 添加地区列表
        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");

        model.addAttribute("inheritors", pageResult.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageResult.getPages());
        model.addAttribute("totalElements", pageResult.getTotal());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedRegion", region);
        model.addAttribute("selectedTitle", title);
        model.addAttribute("selectedSort", sort);
        model.addAttribute("regions", regions);

        return "inheritor/list";
    }

    @GetMapping("/inheritors/{id}")
    public String inheritorDetail(@PathVariable Long id, Model model) {
        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 获取传承人详情
        Inheritor inheritor = inheritorService.getById(id);
        if (inheritor == null) {
            throw new RuntimeException("传承人不存在");
        }
        model.addAttribute("inheritor", inheritor);

        return "inheritor/detail";
    }

    @GetMapping("/products")
    public String productList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            Model model) {

        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 搜索产品
        IPage<Product> pageResult = productService.searchProducts(keyword, category, region, sort, page, 12);

        // 添加类别和地区列表
        List<String> categories = Arrays.asList("工艺品", "家居饰品", "茶具", "首饰", "服饰", "文具");
        List<String> regions = Arrays.asList("华北地区", "东北地区", "华东地区", "中南地区", "西南地区", "西北地区");

        model.addAttribute("products", pageResult.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageResult.getPages());
        model.addAttribute("totalElements", pageResult.getTotal());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedRegion", region);
        model.addAttribute("selectedSort", sort);
        model.addAttribute("categories", categories);
        model.addAttribute("regions", regions);

        return "product/list";
    }

    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 获取产品详情
        Product product = productService.getById(id);
        if (product == null) {
            throw new RuntimeException("产品不存在");
        }
        model.addAttribute("product", product);

        return "product/detail";
    }

    @GetMapping("/videos")
    public String videoList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String heritageItem,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            Model model) {

        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 搜索视频
        IPage<Video> pageResult = videoService.searchVideos(keyword, category, heritageItem, sort, page, 12);

        // 添加类别列表
        List<String> categories = Arrays.asList("技艺教学", "制作过程", "文化讲解", "活动记录");

        model.addAttribute("videos", pageResult.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageResult.getPages());
        model.addAttribute("totalElements", pageResult.getTotal());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedHeritageItem", heritageItem);
        model.addAttribute("selectedSort", sort);
        model.addAttribute("categories", categories);

        return "video/list";
    }

    @GetMapping("/videos/{id}")
    public String videoDetail(@PathVariable Long id, Model model) {
        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 获取视频详情
        Video video = videoService.getById(id);
        if (video == null) {
            throw new RuntimeException("视频不存在");
        }
        model.addAttribute("video", video);

        return "video/detail";
    }

    @GetMapping("/activities")
    public String activityList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            Model model) {

        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 搜索活动
        IPage<CulturalActivity> pageResult = activityService.searchActivities(keyword, category, status, sort, page, 9);

        // 添加类别列表
        List<String> categories = Arrays.asList("展览展示", "技艺体验", "讲座论坛", "文化节庆");

        model.addAttribute("activities", pageResult.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageResult.getPages());
        model.addAttribute("totalElements", pageResult.getTotal());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedSort", sort);
        model.addAttribute("categories", categories);

        return "activity/list";
    }

    @GetMapping("/activities/{id}")
    public String activityDetail(@PathVariable Long id, Model model) {
        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }

        // 获取活动详情
        CulturalActivity activity = activityService.getById(id);
        if (activity == null) {
            throw new RuntimeException("活动不存在");
        }
        model.addAttribute("activity", activity);

        return "activity/detail";
    }

    @GetMapping("/community")
    public String communityList(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false, defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            Model model) {
        
        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            User user = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", user);
        }
        
        // 获取帖子列表
        IPage<Post> pageResult = communityService.searchPosts(keyword, category, sort, page, 10);
        
        // 添加分类列表
        List<String> categories = Arrays.asList("讨论", "提问", "分享", "建议");
        
        model.addAttribute("posts", pageResult.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageResult.getPages());
        model.addAttribute("totalElements", pageResult.getTotal());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedSort", sort);
        model.addAttribute("categories", categories);
        return "community/list";
    }

    @GetMapping("/community/post")
    public String showPostForm(Model model) {
        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            return "redirect:/login";
        }
        
        User user = userService.getUserByUsername(auth.getName());
        model.addAttribute("currentUser", user);
        
        // 添加分类列表
        List<String> categories = Arrays.asList("讨论", "提问", "分享", "建议");
        model.addAttribute("categories", categories);
        
        return "community/post";
    }

    @GetMapping("/community/posts/{id}")
    public String postDetail(@PathVariable Long id, Model model) {
        // 获取当前登录用户
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = null;
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            currentUser = userService.getUserByUsername(auth.getName());
            model.addAttribute("currentUser", currentUser);
        }

        // 获取帖子详情
        Post post = communityService.getPostById(id);
        if (post == null) {
            throw new RuntimeException("帖子不存在");
        }
        
        // 增加浏览次数
        communityService.incrementViewCount(id);
        
        // 获取评论列表
        List<Comment> comments = communityService.getCommentsByPostId(id);
        
        // 如果用户已登录，检查点赞状态
        if (currentUser != null) {
            // 检查帖子点赞状态
            boolean postLiked = communityService.isLiked("POST", id, currentUser.getId());
            model.addAttribute("postLiked", postLiked);
            
            // 检查评论点赞状态
            for (Comment comment : comments) {
                comment.setLiked(communityService.isLiked("COMMENT", comment.getId(), currentUser.getId()));
            }
        }
        
        model.addAttribute("post", post);
        model.addAttribute("comments", comments);
        return "community/detail";
    }
} 