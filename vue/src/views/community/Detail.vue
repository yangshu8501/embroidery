<template>
  <div class="post-detail">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/community' }">交流社区</el-breadcrumb-item>
      <el-breadcrumb-item>{{ post.title }}</el-breadcrumb-item>
    </el-breadcrumb>

    <el-row :gutter="20" class="mt-4">
      <el-col :span="18">
        <!-- 帖子内容 -->
        <el-card class="post-card">
          <div class="post-header">
            <h1 class="post-title">{{ post.title }}</h1>
            <div class="post-meta">
              <el-tag size="small" type="primary">{{ post.category }}</el-tag>
              <span class="post-time">
                <i class="el-icon-time"></i>
                {{ formatTime(post.createTime) }}
              </span>
              <span class="post-stats">
                <span><i class="el-icon-view"></i> {{ post.viewCount }}</span>
                <span><i class="el-icon-chat-dot-round"></i> {{ post.replyCount }}</span>
              </span>
            </div>
          </div>

          <div class="post-author-info">
            <el-avatar :src="post.author?.avatar || '/images/default-avatar.jpg'" 
                      :size="40"></el-avatar>
            <div class="author-detail">
              <div class="author-name">{{ post.author?.username || '未知用户' }}</div>
              <div class="author-title">社区成员</div>
            </div>
          </div>

          <div class="post-content" v-html="post.content"></div>

          <div class="post-footer">
            <div class="post-actions">
              <el-button type="text" 
                         :class="{ 'text-danger': postLiked }"
                         @click="toggleLike('POST', post.id)">
                <i class="el-icon-star-off"></i>
                <span class="like-count">{{ post.likeCount }}</span>
              </el-button>
              <el-button type="text" @click="scrollToComment">
                <i class="el-icon-chat-dot-round"></i>
              </el-button>
            </div>
          </div>
        </el-card>

        <!-- 评论区 -->
        <div class="comment-section mt-4" id="comment-section">
          <h3 class="comment-title">
            <i class="el-icon-chat-dot-round"></i> 评论区
            <span class="comment-count">（{{ post.replyCount }}）</span>
          </h3>

          <!-- 评论输入框 -->
          <el-card class="comment-form-card mb-4">
            <el-form :model="commentForm" :rules="commentRules" ref="commentForm">
              <el-form-item prop="content">
                <el-input type="textarea" 
                          v-model="commentForm.content"
                          :rows="3"
                          placeholder="写下你的评论..."></el-input>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="submitComment">发表评论</el-button>
              </el-form-item>
            </el-form>
          </el-card>

          <!-- 评论列表 -->
          <div class="comment-list">
            <div class="comment-card" v-for="comment in comments" :key="comment.id">
              <div class="comment-header">
                <el-avatar :src="comment.author?.avatar || '/static/images/default-avatar.jpg'"
                          :size="32"></el-avatar>
                <div class="comment-info">
                  <div class="comment-author">{{ comment.author?.username }}</div>
                  <div class="comment-time">{{ formatTime(comment.createTime) }}</div>
                </div>
              </div>
              <div class="comment-content">{{ comment.content }}</div>
              <div class="comment-footer">
                <!-- <el-button type="text" @click="showReplyModal(comment)">
                  <i class="el-icon-chat-dot-round"></i> 回复
                </el-button> -->
                <el-button type="text"
                           :class="{ 'text-danger': comment.liked }"
                           @click="toggleLike('COMMENT', comment.id)">
                  <i class="el-icon-star-off"></i>
                  <span class="like-count">{{ comment.likeCount }}</span>
                </el-button>
              </div>

              <!-- 回复列表 -->
              <div class="reply-list" v-if="comment.replies && comment.replies.length">
                <div class="reply-card" v-for="reply in comment.replies" :key="reply.id">
                  <div class="reply-header">
                    <el-avatar :src="reply.author?.avatar || '/static/images/default-avatar.jpg'"
                              :size="32"></el-avatar>
                    <div class="reply-info">
                      <div class="reply-author">{{ reply.author?.username }}</div>
                      <div class="reply-time">{{ formatTime(reply.createTime) }}</div>
                    </div>
                  </div>
                  <div class="reply-content">
                    <span class="reply-to" v-if="reply.parent">
                      回复 {{ reply.parent.author?.username }}：
                    </span>
                    <span>{{ reply.content }}</span>
                  </div>
                  <div class="reply-footer">
                    <el-button type="text" @click="showReplyModal(reply)">
                      <i class="el-icon-chat-dot-round"></i> 回复
                    </el-button>
                    <el-button type="text"
                               :class="{ 'text-danger': reply.liked }"
                               @click="toggleLike('COMMENT', reply.id)">
                      <i class="el-icon-star-off"></i>
                      <span class="like-count">{{ reply.likeCount }}</span>
                    </el-button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </el-col>

      <el-col :span="6">
        <!-- 侧边栏 -->
        <el-card class="sidebar-card">
          <div slot="header">
            <span>温馨提示</span>
          </div>
          <ul class="sidebar-tips">
            <li>请文明发言，共建和谐社区</li>
            <li>分享经验，互帮互助</li>
            <li>遵守社区规则</li>
          </ul>
        </el-card>
      </el-col>
    </el-row>

    <!-- 回复对话框 -->
    <el-dialog title="回复评论" :visible.sync="replyDialogVisible" width="500px">
      <el-form :model="replyForm" :rules="replyRules" ref="replyForm">
        <el-form-item prop="content">
          <el-input type="textarea"
                    v-model="replyForm.content"
                    :rows="3"
                    placeholder="写下你的回复..."></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="replyDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitReply">发表回复</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { mapState, mapActions } from 'vuex'
import moment from 'moment'

export default {
  name: 'CommunityDetail',
  data() {
    return {
      post: {},
      comments: [],
      postLiked: false,
      commentForm: {
        content: ''
      },
      replyForm: {
        content: '',
        parentId: null
      },
      replyDialogVisible: false,
      commentRules: {
        content: [
          { required: true, message: '请输入评论内容', trigger: 'blur' }
        ]
      },
      replyRules: {
        content: [
          { required: true, message: '请输入回复内容', trigger: 'blur' }
        ]
      }
    }
  },
  computed: {
    ...mapState(['user'])
  },
  created() {
    this.loadPost()
  },
  methods: {
    async loadPost() {
      try {
        const postId = this.$route.params.id
        const response = await this.$http.get(`/community/posts/${postId}`)
        this.post = response.data.data.post
        this.postLiked = response.data.data.liked
        this.comments = response.data.data.comments
      } catch (error) {
        this.$message.error('加载帖子失败')
      }
    },
    formatTime(time) {
      return moment(time).format('MM-DD HH:mm')
    },
    async submitComment() {
      try {
        await this.$refs.commentForm.validate()
        const response = await this.$http.post('/community/comments', {
          postId: this.post.id,
          content: this.commentForm.content
        })
        if (response.data.code === 200) {
          this.$message.success('评论成功')
          this.commentForm.content = ''
          this.loadPost()
        }
      } catch (error) {
        this.$message.error('评论失败')
        console.log(error);
        
      }
    },
    showReplyModal(comment) {
      this.replyForm.parentId = comment.id
      this.replyDialogVisible = true
    },
    async submitReply() {
      try {
        await this.$refs.replyForm.validate()
        const response = await this.$http.post('/community/comments', {
          postId: this.post.id,
          parentId: this.replyForm.parentId,
          content: this.replyForm.content
        })
        if (response.data.code === 200) {
          this.$message.success('回复成功')
          this.replyForm.content = ''
          this.replyDialogVisible = false
          this.loadPost()
        }
      } catch (error) {
        this.$message.error('回复失败')
      }
    },
    async toggleLike(type, targetId) {
      try {
        const response = await this.$http.post('/community/likes', {
          type,
          targetId
        })
        if (response.data.code === 200) {
          if (type === 'POST') {
            this.postLiked = response.data.data.liked
            this.post.likeCount = response.data.data.count
          } else {
            this.updateCommentLike(targetId, response.data.data)
          }
        }
      } catch (error) {
        this.$message.error('操作失败')
      }
    },
    updateCommentLike(commentId, data) {
      const updateComment = (comments) => {
        for (let comment of comments) {
          if (comment.id === commentId) {
            comment.liked = data.liked
            comment.likeCount = data.count
            return true
          }
          if (comment.replies && comment.replies.length) {
            if (updateComment(comment.replies)) {
              return true
            }
          }
        }
        return false
      }
      updateComment(this.comments)
    },
    scrollToComment() {
      document.getElementById('comment-section').scrollIntoView({ behavior: 'smooth' })
    }
  }
}
</script>

<style scoped>
.post-detail {
  max-width: 1200px;
  margin: 0 auto;
}

.post-card {
  margin-bottom: 20px;
}

.post-header {
  margin-bottom: 20px;
}

.post-title {
  font-size: 24px;
  margin-bottom: 10px;
}

.post-meta {
  display: flex;
  align-items: center;
  gap: 15px;
  color: #666;
}

.post-author-info {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 20px;
}

.author-detail {
  display: flex;
  flex-direction: column;
}

.author-name {
  font-weight: bold;
}

.author-title {
  font-size: 12px;
  color: #666;
}

.post-content {
  line-height: 1.8;
  margin-bottom: 20px;
}

.post-footer {
  border-top: 1px solid #eee;
  padding-top: 15px;
}

.post-actions {
  display: flex;
  gap: 15px;
}

.comment-section {
  margin-top: 30px;
}

.comment-title {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 20px;
}

.comment-card {
  margin-bottom: 20px;
  padding: 15px;
  border: 1px solid #eee;
  border-radius: 4px;
}

.comment-header {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
}

.comment-info {
  display: flex;
  flex-direction: column;
}

.comment-author {
  font-weight: bold;
}

.comment-time {
  font-size: 12px;
  color: #666;
}

.comment-content {
  margin: 10px 0;
  line-height: 1.6;
}

.comment-footer {
  display: flex;
  gap: 15px;
}

.reply-list {
  margin-left: 40px;
  margin-top: 15px;
}

.reply-card {
  background: #f8f9fa;
  padding: 10px;
  border-radius: 4px;
  margin-bottom: 10px;
}

.reply-to {
  color: #409EFF;
  font-weight: 500;
}

.text-danger {
  color: #F56C6C;
}

.sidebar-card {
  margin-bottom: 20px;
}

.sidebar-tips {
  list-style: none;
  padding: 0;
  margin: 0;
}

.sidebar-tips li {
  padding: 8px 0;
  color: #666;
  border-bottom: 1px solid #eee;
}

.sidebar-tips li:last-child {
  border-bottom: none;
}
</style> 