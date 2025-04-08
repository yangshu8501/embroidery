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
    void deletePost(Long id);
    void incrementViewCount(Long id);
    
    // 评论相关
    void createComment(Comment comment);
    List<Comment> getCommentsByPostId(Long postId);
    void deleteComment(Long id);
    
    // 点赞相关
    boolean toggleLike(Like like);
    int getLikeCount(String type, Long targetId);
    boolean isLiked(String type, Long targetId, Long userId);
}