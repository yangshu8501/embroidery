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

import java.time.LocalDateTime;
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
        // 1. 校验参数：返回默认数据，不抛异常
        if (id == null || id <= 0) {
            Post defaultPost = new Post();
            defaultPost.setId(id);
            defaultPost.setTitle("帖子ID无效");
            defaultPost.setContent("请传入合法的帖子ID");
            User defaultUser = new User();
            defaultUser.setNickname("系统提示");
            defaultUser.setAvatar("/default-avatar.jpg");
            defaultPost.setAuthor(defaultUser);
            return defaultPost;
        }

        // 2. 查询帖子：不存在则返回默认数据
        Post post = getById(id);
        if (post == null) {
            Post defaultPost = new Post();
            defaultPost.setId(id);
            defaultPost.setTitle("该帖子不存在");
            defaultPost.setContent("暂无该帖子的相关数据");
            User defaultUser = new User();
            defaultUser.setNickname("未知用户");
            defaultUser.setAvatar("/default-avatar.jpg");
            defaultPost.setAuthor(defaultUser);
            return defaultPost;
        }

        // 3. 处理作者信息（防止空指针）
        User defaultUser = new User();
        defaultUser.setNickname("未知用户");
        defaultUser.setAvatar("/default-avatar.jpg");

        if (post.getAuthorId() != null) {
            User author = userService.getById(post.getAuthorId());
            post.setAuthor(author != null ? author : defaultUser);
        } else {
            post.setAuthor(defaultUser);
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
    @Transactional // 事务注解：确保删除帖子和更新回复数原子性
    public void deletePost(Long postId, Long userId) {
        // 1. 查询帖子是否存在
        Post post = getById(postId);
        if (post == null) {
            throw new RuntimeException("帖子不存在，无法删除");
        }
        
        // 2. 权限校验：只有帖子作者能删除
        if (!post.getAuthorId().equals(userId)) {
            throw new RuntimeException("无权限删除该帖子（仅作者可删）");
        }
        
        // 3. 先删除该帖子下的所有评论（级联删除，避免数据库残留）
        LambdaQueryWrapper<Comment> commentWrapper = new LambdaQueryWrapper<>();
        commentWrapper.eq(Comment::getPostId, postId);
        commentMapper.delete(commentWrapper);
        
        // 4. 最后删除帖子本身
        removeById(postId);
    }

    @Override
    public void incrementViewCount(Long id) {
        Post post = getById(id);
        if (post != null) {
            // post.setViewCount(post.getViewCount() + 1);
            // 若 viewCount 为 null，默认赋值 0，再加 1
            post.setViewCount(post.getViewCount() == null ? 1 : post.getViewCount() + 1);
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
            // post.setReplyCount(post.getReplyCount() + 1);
            post.setReplyCount(post.getReplyCount() == null ? 1 : post.getReplyCount() + 1);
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
        
        // 填充作者信息（加判空！）
        for (Comment comment : allComments) {
            // 👇 关键修复：authorId 为 null 或查不到用户时，设为默认用户
            if (comment.getAuthorId() != null) {
                User author = userService.getById(comment.getAuthorId());
                if (author == null) {
                    author = new User();
                    author.setNickname("未知用户");
                }
                comment.setAuthor(author);
            } else {
                User defaultUser = new User();
                defaultUser.setNickname("匿名用户");
                comment.setAuthor(defaultUser);
            }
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
    public IPage<Comment> getCommentsByHeritageId(Long heritageId, Integer page, Integer size) {
        try {
            // 1. 先判空，避免 null 传入 SQL
            if (heritageId == null || heritageId <= 0) {
                Page<Comment> emptyPage = new Page<>(page, size);
                emptyPage.setRecords(new ArrayList<>());
                emptyPage.setTotal(0);
                return emptyPage;
            }

            // 2. 构建查询条件
            Page<Comment> pageParam = new Page<>(page, size);
            LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Comment::getHeritageId, heritageId)
                .orderByDesc(Comment::getCreateTime);

            IPage<Comment> commentPage = commentMapper.selectPage(pageParam, wrapper);

            // 3. 填充作者信息（加完整判空！）
            for (Comment comment : commentPage.getRecords()) {
                if (comment.getAuthorId() != null) {
                    User author = userService.getById(comment.getAuthorId());
                    // 查不到用户时，设为默认用户
                    if (author == null) {
                        author = new User();
                        author.setNickname("未知用户");
                    }
                    comment.setAuthor(author);
                } else {
                    // authorId 为 null 时，设为匿名用户
                    User defaultUser = new User();
                    defaultUser.setNickname("匿名用户");
                    comment.setAuthor(defaultUser);
                }
            }
            return commentPage;
        } catch (Exception e) {
            // 兜底：任何异常都返回空列表，避免 500
            Page<Comment> emptyPage = new Page<>(page, size);
            emptyPage.setRecords(new ArrayList<>());
            emptyPage.setTotal(0);
            return emptyPage;
        }
    }


    @Override
    @Transactional
    public void deleteComment(Long commentId, Long userId) {
        // 1. 查询评论是否存在
        Comment comment = commentMapper.selectById(commentId);
        if (comment == null) {
            throw new RuntimeException("评论不存在，无法删除");
        }
        
        // 2. 权限校验：只有评论作者能删除
        if (!comment.getAuthorId().equals(userId)) {
            throw new RuntimeException("无权限删除该评论（仅作者可删）");
        }
        
        // 3. 更新帖子回复数（减1）
        Post post = getById(comment.getPostId());
        if (post != null) {
            post.setReplyCount(Math.max(0, post.getReplyCount() - 1)); // 避免回复数为负数
            updateById(post);
        }
        
        // 4. 删除评论本身
        commentMapper.deleteById(commentId);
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