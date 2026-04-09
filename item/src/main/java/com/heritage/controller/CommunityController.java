package com.heritage.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.heritage.common.Result;
import com.heritage.entity.Comment;
import com.heritage.entity.Like;
import com.heritage.entity.Post;
import com.heritage.entity.User;
import com.heritage.mapper.CommentMapper;
import com.heritage.mapper.PostMapper;
import com.heritage.mapper.UserMapper;
import com.heritage.service.CommunityService;
import com.heritage.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/community")// 类前缀，所有接口自动加/api/community
@RequiredArgsConstructor
public class CommunityController {

    private final CommunityService communityService;
    private final UserService userService;
    private final PostMapper postMapper;
    private final CommentMapper commentMapper;
    private final UserMapper userMapper;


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

    // ========== 新增：查询热门话题接口 ==========
    @GetMapping("/hot-topics") // 接口路径，前端访问/community/hot-topics会匹配到这里
    public Result<Map<String, Object>> getHotTopics() {
        // 1. 模拟热门话题数据（后续你可以替换成真实数据库查询）
        Map<String, Object> hotTopicsData = new HashMap<>();
        hotTopicsData.put("topics", new Object[]{
            new HashMap<String, Object>() {{
                put("id", 1);
                put("title", "刺绣文化传承的意义");
                put("count", 128); // 讨论数
            }},
            new HashMap<String, Object>() {{
                put("id", 2);
                put("title", "四大名绣的制作工艺");
                put("count", 99);
            }},
            new HashMap<String, Object>() {{
                put("id", 3);
                put("title", "传统节日的刺绣保护");
                put("count", 85);
            }}
        });
        
        // 2. 返回成功结果，把模拟数据传给前端
        return Result.success(hotTopicsData);
    }

    // ========== 新增：加载活跃用户接口 ==========
    @GetMapping("/users/active")
    public Result<Object> getActiveUsers() {
        // 模拟活跃用户数据（后续可替换为真实数据库查询）
        Object[] activeUsers = new Object[]{
            new HashMap<String, Object>() {{
                put("id", 1);
                put("username", "刺绣传承者");
                put("postCount", 28);
                put("commentCount", 126);
            }},
            new HashMap<String, Object>() {{
                put("id", 2);
                put("username", "文化爱好者");
                put("postCount", 15);
                put("commentCount", 89);
            }},
            new HashMap<String, Object>() {{
                put("id", 3);
                put("username", "手工匠人");
                put("postCount", 22);
                put("commentCount", 98);
            }}
        };
        
        return Result.success(activeUsers);
    }

    // ========== 1.新增：查询帖子列表接口 ==========
    @GetMapping("/posts") // 完整路径：/api/community/posts
    public Result<Map<String, Object>> getPostList(
        @RequestParam(defaultValue = "1") Integer page,
        @RequestParam(defaultValue = "10") Integer size
    ) {
        // 1. 构建分页结果
        Map<String, Object> result = new HashMap<>();
        
        // 2. 模拟你的数据库里的刺绣相关帖子数据（和你的SQL完全对应）
        List<Map<String, Object>> posts = new ArrayList<>();
        
        // 帖子1：蜀绣学习心得（对应SQL里的id=2）
        posts.add(new HashMap<String, Object>() {{
            put("id", 2);
            put("title", "分享一下蜀绣制作技艺的学习心得");
            put("content", "最近参加了蜀绣制作技艺的培训班，学习了基础的滚针、掺针等针法，蜀绣的熊猫题材刺绣需要特别注意毛发的层次感，收获很多...");
            put("category", "分享");
            put("createTime", "2025-03-12 19:09:31");
            put("author", new HashMap<String, Object>() {{
                put("username", "管理员"); // 对应author_id=1
            }});
            put("viewCount", 202);
            put("replyCount", 11);
            put("likeCount", 1);
            put("liked", false);
        }});
        
        // 帖子2：苏绣双面三异绣请教（对应SQL里的id=3）
        posts.add(new HashMap<String, Object>() {{
            put("id", 3);
            put("title", "请教苏绣双面三异绣的制作问题");
            put("content", "在练习苏绣双面三异绣过程中，遇到了正反图案色彩协调的困惑，有没有老师傅能指点一下...");
            put("category", "提问");
            put("createTime", "2025-03-12 19:09:31");
            put("author", new HashMap<String, Object>() {{
                put("username", "测试用户1"); // 对应author_id=2
            }});
            put("viewCount", 96);
            put("replyCount", 0);
            put("likeCount", 1);
            put("liked", false);
        }});
        
        // 帖子3：四大名绣交流活动建议（对应SQL里的id=4）
        posts.add(new HashMap<String, Object>() {{
            put("id", 4);
            put("title", "建议增加更多四大名绣的线下交流活动");
            put("content", "希望能有更多机会和苏绣、湘绣、粤绣、蜀绣的爱好者面对面交流，互相学习不同绣种的技法...");
            put("category", "建议");
            put("createTime", "2025-03-12 19:09:31");
            put("author", new HashMap<String, Object>() {{
                put("username", "root"); // 对应author_id=3
            }});
            put("viewCount", 238);
            put("replyCount", 1);
            put("likeCount", 0);
            put("liked", false);
        }});
        
        // 帖子4：粤绣金银线绣传承（对应SQL里的id=9）
        posts.add(new HashMap<String, Object>() {{
            put("id", 9);
            put("title", "粤绣金银线绣的特色与传承");
            put("content", "粤绣又称广绣，是以广东省广州市为中心的珠江三角洲民间刺绣工艺的总称，其中金银线绣是粤绣最具特色的技法之一...");
            put("category", "讨论");
            put("createTime", "2025-03-18 17:24:40");
            put("author", new HashMap<String, Object>() {{
                put("username", "res"); // 对应author_id=6
            }});
            put("viewCount", 11);
            put("replyCount", 2);
            put("likeCount", 2);
            put("liked", false);
        }});
        
        // 3. 组装分页返回数据
        result.put("records", posts);
        result.put("total", 4); // 总帖子数（和你的SQL里的community_post记录数对应）
        result.put("size", size);
        result.put("current", page);
        result.put("pages", 1); // 总页数
        
        return Result.success(result);
    }


    // 2. 新增：查【我的帖子】（当前登录用户的帖子）
    @GetMapping("/posts/my")
    public Result<List<Post>> getMyPosts(@RequestParam("userId") Long userId) {
        LambdaQueryWrapper<Post> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Post::getAuthorId, userId)
            .orderByDesc(Post::getCreateTime);
        List<Post> myPosts = postMapper.selectList(wrapper);
        return Result.success(myPosts);
    }

    // 3. 新增：查【我的评论】（当前登录用户的评论）
    @GetMapping("/comments/my")
    public Result<List<Map<String, Object>>> getMyComments(@RequestParam Long userId) {
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getAuthorId, userId)
            .orderByDesc(Comment::getCreateTime);
        List<Comment> myComments = commentMapper.selectList(wrapper);

        // 👇 补充：查询每个评论对应的帖子标题
        List<Map<String, Object>> result = myComments.stream().map(comment -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", comment.getId());
            map.put("content", comment.getContent());
            map.put("createTime", comment.getCreateTime());
            
            // 查询帖子标题（假设 postId 存在）
            Post post = postMapper.selectById(comment.getPostId());
            map.put("postTitle", post != null ? post.getTitle() : "未知帖子");
            
            // 如果是回复别人的评论，还可以查被回复的用户名
            if (comment.getParentId() != null) {
            Comment parent = commentMapper.selectById(comment.getParentId());
            User replyToUser = userMapper.selectById(parent.getAuthorId());
            map.put("replyToUsername", replyToUser != null ? replyToUser.getUsername() : "未知用户");
            }
            return map;
        }).collect(Collectors.toList());
        return Result.success(result);
    }

    // 删除帖子接口（仅作者可删）
    @DeleteMapping("/posts/{id}")
    public Result<?> deletePost(@PathVariable Long id, @RequestAttribute Long userId) {
        communityService.deletePost(id, userId);
        return Result.success("删除帖子成功");
    }

    // 删除评论接口（仅作者可删）
    @DeleteMapping("/comments/{id}")
    public Result<?> deleteComment(@PathVariable Long id, @RequestAttribute Long userId) {
        communityService.deleteComment(id, userId);
        return Result.success("删除评论成功");
    }
}