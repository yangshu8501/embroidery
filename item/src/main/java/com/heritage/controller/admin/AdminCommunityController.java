package com.heritage.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.common.Result;
import com.heritage.entity.Comment;
import com.heritage.entity.HeritageItem;
import com.heritage.entity.Post;
import com.heritage.entity.Video;
import com.heritage.mapper.CommentMapper;
import com.heritage.service.CommunityService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 社区帖子
 */
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor // 删掉@Autowired,因为@RequiredArgsConstructor会自动注入
public class AdminCommunityController {

    // @Autowired
    private final CommunityService communityService;
    private final CommentMapper commentMapper;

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
        Post post = communityService.getPostById(id);
        if (post == null) {
            return Result.error(404, "帖子不存在");
        }

        // 增加浏览次数
        communityService.incrementViewCount(id);

        // 获取评论列表
        List<Comment> comments = communityService.getCommentsByPostId(id);

        Map<String, Object> data = new HashMap<>();
        data.put("post", post);
        data.put("comments", comments);

        return Result.success(data);
    }

    // 删除帖子
    @DeleteMapping("/community/posts/{id}")
    public Result<?> deletePost(
            @PathVariable Long id, // 帖子ID
            @RequestParam Long userId // 前端传当前登录用户ID（权限校验用）
    ) {
        // 1. 校验帖子是否存在
        Post post = communityService.getPostById(id);
        if (post == null) {
            return Result.error(404, "帖子不存在");
        }

        try {
            // 2. 调用Service的删除方法（传2个参数：帖子ID + 用户ID）
            communityService.deletePost(id, userId);
            return Result.success("删除成功");
        } catch (RuntimeException e) {
            // 3. 捕获权限/业务异常，返回给前端
            return Result.error(500, e.getMessage());
        }
    }

    // 删除评论接口（仅作者可删）
    @DeleteMapping("/community/comments/{id}")
    public Result<?> deleteComment(
            @PathVariable Long id,
            @RequestParam Long userId
    ) {
        System.out.println("===== 收到删除评论请求：commentId=" + id + ", userId=" + userId);//看控制台是否输出
        Comment comment = commentMapper.selectById(id);
        if (comment == null) {
            System.out.println("===== 评论不存在：commentId=" + id);
            return Result.error(404, "评论不存在");
        }

        try {
            communityService.deleteComment(id, userId);
            return Result.success("删除成功");
        } catch (RuntimeException e) {
            return Result.error(500, e.getMessage());
        }
    }
}
