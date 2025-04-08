package com.heritage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heritage.entity.Comment;
import com.heritage.entity.Like;
import com.heritage.entity.Post;
import com.heritage.entity.User;
import com.heritage.mapper.CommentMapper;
import com.heritage.mapper.LikeMapper;
import com.heritage.mapper.PostMapper;
import com.heritage.service.CommunityService;
import com.heritage.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CommunityServiceImpl extends ServiceImpl<PostMapper, Post> implements CommunityService {

    private final UserService userService;
    private final CommentMapper commentMapper;
    private final LikeMapper likeMapper;

    @Override
    public IPage<Post> searchPosts(String keyword, String category, String sort, Integer page, Integer size) {
        LambdaQueryWrapper<Post> wrapper = new LambdaQueryWrapper<>();
        
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Post::getTitle, keyword)
                    .or()
                    .like(Post::getContent, keyword);
        }
        
        // 分类筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(Post::getCategory, category);
        }
        
        // 排序
        if ("hot".equals(sort)) {
            wrapper.orderByDesc(Post::getReplyCount);
        } else if ("views".equals(sort)) {
            wrapper.orderByDesc(Post::getViewCount);
        } else {
            wrapper.orderByDesc(Post::getCreateTime);
        }
        
        IPage<Post> pageResult = page(new Page<>(page, size), wrapper);
        
        // 填充作者信息
        for (Post post : pageResult.getRecords()) {
            if (post.getAuthorId() != null) {
                User author = userService.getById(post.getAuthorId());
                post.setAuthor(author);
            }
        }
        
        return pageResult;
    }

    @Override
    public Post getPostById(Long id) {
        Post post = getById(id);
        if (post != null) {
            User author = userService.getById(post.getAuthorId());
            post.setAuthor(author);
        }
        return post;
    }

    @Override
    public void createPost(Post post) {
        save(post);
    }

    @Override
    public void updatePost(Post post) {
        updateById(post);
    }

    @Override
    public void deletePost(Long id) {
        removeById(id);
    }

    @Override
    public void incrementViewCount(Long id) {
        Post post = getById(id);
        if (post != null) {
            post.setViewCount(post.getViewCount() + 1);
            updateById(post);
        }
    }

    @Override
    @Transactional
    public void createComment(Comment comment) {
        // 保存评论
        commentMapper.insert(comment);
        
        // 更新帖子回复数
        Post post = getById(comment.getPostId());
        if (post != null) {
            post.setReplyCount(post.getReplyCount() + 1);
            updateById(post);
        }
    }

    @Override
    public List<Comment> getCommentsByPostId(Long postId) {
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getPostId, postId)
                .orderByDesc(Comment::getCreateTime);
        
        List<Comment> allComments = commentMapper.selectList(wrapper);
        Map<Long, Comment> commentMap = new HashMap<>();
        List<Comment> rootComments = new ArrayList<>();
        
        // 填充作者信息
        for (Comment comment : allComments) {
            User author = userService.getById(comment.getAuthorId());
            comment.setAuthor(author);
            comment.setReplies(new ArrayList<>());
            commentMap.put(comment.getId(), comment);
            
            // 如果是回复，填充父评论信息
            if (comment.getParentId() != null) {
                Comment parent = commentMap.get(comment.getParentId());
                if (parent != null) {
                    comment.setParent(parent);
                    parent.getReplies().add(comment);
                }
            } else {
                rootComments.add(comment);
            }
        }
        
        return rootComments;
    }

    @Override
    @Transactional
    public void deleteComment(Long id) {
        Comment comment = commentMapper.selectById(id);
        if (comment != null) {
            // 更新帖子回复数
            Post post = getById(comment.getPostId());
            if (post != null) {
                post.setReplyCount(post.getReplyCount() - 1);
                updateById(post);
            }
            
            // 删除评论
            commentMapper.deleteById(id);
        }
    }

    @Override
    @Transactional
    public boolean toggleLike(Like like) {
        // 验证目标是否存在
        if ("POST".equals(like.getType())) {
            Post post = getById(like.getTargetId());
            if (post == null) {
                throw new RuntimeException("帖子不存在");
            }
        } else if ("COMMENT".equals(like.getType())) {
            Comment comment = commentMapper.selectById(like.getTargetId());
            if (comment == null) {
                throw new RuntimeException("评论不存在");
            }
        } else {
            throw new RuntimeException("不支持的点赞类型");
        }
        
        LambdaQueryWrapper<Like> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Like::getType, like.getType())
                .eq(Like::getTargetId, like.getTargetId())
                .eq(Like::getUserId, like.getUserId());
        
        Like existingLike = likeMapper.selectOne(wrapper);
        
        if (existingLike != null) {
            // 取消点赞
            likeMapper.deleteById(existingLike.getId());
            updateLikeCount(like.getType(), like.getTargetId(), -1);
            return false;
        } else {
            // 添加点赞
            likeMapper.insert(like);
            updateLikeCount(like.getType(), like.getTargetId(), 1);
            return true;
        }
    }

    @Override
    public int getLikeCount(String type, Long targetId) {
        LambdaQueryWrapper<Like> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Like::getType, type)
                .eq(Like::getTargetId, targetId);
        return likeMapper.selectCount(wrapper).intValue();
    }

    @Override
    public boolean isLiked(String type, Long targetId, Long userId) {
        LambdaQueryWrapper<Like> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Like::getType, type)
                .eq(Like::getTargetId, targetId)
                .eq(Like::getUserId, userId);
        return likeMapper.selectCount(wrapper) > 0;
    }

    private void updateLikeCount(String type, Long targetId, int delta) {
        if ("POST".equals(type)) {
            Post post = getById(targetId);
            if (post != null) {
                post.setLikeCount(post.getLikeCount() + delta);
                updateById(post);
            }
        } else if ("COMMENT".equals(type)) {
            Comment comment = commentMapper.selectById(targetId);
            if (comment != null) {
                comment.setLikeCount(comment.getLikeCount() + delta);
                commentMapper.updateById(comment);
            }
        }
    }
}