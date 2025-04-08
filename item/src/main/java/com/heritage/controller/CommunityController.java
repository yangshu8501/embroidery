package com.heritage.controller;

import com.heritage.common.Result;
import com.heritage.entity.Comment;
import com.heritage.entity.Like;
import com.heritage.entity.Post;
import com.heritage.entity.User;
import com.heritage.service.CommunityService;
import com.heritage.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/community")
@RequiredArgsConstructor
public class CommunityController {

    private final CommunityService communityService;
    private final UserService userService;

    @PostMapping("/posts")
    public Result<Post> createPost(@RequestBody Post post) {
        // 获取当前登录用户
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return Result.error("请先登录");
        }

        // 设置作者ID
        post.setAuthorId(currentUser.getId());
        
        // 初始化计数器
        post.setViewCount(0);
        post.setReplyCount(0);
        post.setLikeCount(0);

        // 创建帖子
        communityService.createPost(post);
        
        return Result.success(post);
    }

    @PostMapping("/comments")
    public Result<Comment> createComment(@RequestBody Comment comment) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return Result.error("请先登录");
        }
        System.out.println("====");
        System.out.println(currentUser.getId());
        comment.setAuthorId(currentUser.getId());
        comment.setLikeCount(0);
        communityService.createComment(comment);
        
        return Result.success(comment);
    }

    @PostMapping("/likes")
    public Result<Map<String, Object>> toggleLike(@RequestBody Like like) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return Result.error("请先登录");
        }
        
        // 验证必要字段
        if (like.getType() == null || like.getTargetId() == null) {
            return Result.error("参数错误");
        }
        
        like.setUserId(currentUser.getId());
        boolean liked = communityService.toggleLike(like);
        
        Map<String, Object> result = new HashMap<>();
        result.put("liked", liked);
        result.put("count", communityService.getLikeCount(like.getType(), like.getTargetId()));
        
        return Result.success(result);
    }
}