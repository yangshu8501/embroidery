package com.heritage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heritage.entity.Comment;
import com.heritage.entity.Like;
import com.heritage.entity.Post;

import java.util.List;

public interface CommunityService{
    IPage<Post> searchPosts(String keyword, String category, String sort, Integer page, Integer size);
    Post getPostById(Long id);
    void createPost(Post post);
    void updatePost(Post post);
    // 👇 注意：删除帖子方法要传2个参数（帖子ID + 用户ID），用于权限校验
    void deletePost(Long postId, Long userId);
    void incrementViewCount(Long id);
    
    // 评论相关
    void createComment(Comment comment);
    List<Comment> getCommentsByPostId(Long postId);
     // 👇 新增：按刺绣ID查询评论（分页）
    IPage<Comment> getCommentsByHeritageId(Long heritageId, Integer page, Integer size);
    // 👇 删除评论方法也要传2个参数（评论ID + 用户ID）
    void deleteComment(Long commentId, Long userId);
    
    // 点赞相关
    boolean toggleLike(Like like);
    int getLikeCount(String type, Long targetId);
    boolean isLiked(String type, Long targetId, Long userId);

}