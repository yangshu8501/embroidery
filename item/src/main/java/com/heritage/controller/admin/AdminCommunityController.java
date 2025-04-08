package com.heritage.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.common.Result;
import com.heritage.entity.Comment;
import com.heritage.entity.HeritageItem;
import com.heritage.entity.Post;
import com.heritage.entity.Video;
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
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminCommunityController {

    @Autowired
    private final CommunityService communityService;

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

    // 删除非遗项目
    @DeleteMapping("/community/posts/{id}")
    public Result<?> deleteHeritage(@PathVariable Long id) {
        Post item = communityService.getPostById(id);
        if (item == null) {
            return Result.error(404, "贴子不存在");
        }

        boolean success = true;
                communityService.deletePost(id);
        return success ? Result.success("删除成功") : Result.error(500, "删除失败");
    }

}
