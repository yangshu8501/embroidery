<template>
  <div class="heritage-detail">
    <div class="page-header">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/heritage' }">非遗文化</el-breadcrumb-item>
        <el-breadcrumb-item>{{ heritage.name }}</el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <el-row :gutter="20">
      <el-col :span="18">
        <!-- 非遗文化详情 -->
        <el-card class="detail-card">
          <div class="heritage-header">
            <h1>{{ heritage.name }}</h1>
            <div class="heritage-meta">
              <el-tag size="small" type="success">{{ heritage.category }}</el-tag>
              <span><i class="el-icon-view"></i> {{ heritage.viewCount }}</span>
            </div>
          </div>

          <div class="heritage-gallery">
            <el-carousel height="400px">
              <el-carousel-item v-for="(coverImage, index) in heritage.images" :key="index">
                <img :src="coverImage" :alt="heritage.name">
              </el-carousel-item>
            </el-carousel>
          </div>

          <div class="heritage-content">
            <div class="section">
              <h2>项目简介</h2>
              <p>{{ heritage.description }}</p>
            </div>

            <div class="section">
              <h2>详情</h2>
              <p>{{ heritage.content }}</p>
            </div>
<!-- 
            <div class="section">
              <h2>技艺特点</h2>
              <p>{{ heritage.features }}</p>
            </div> -->

          </div>

          <div class="heritage-footer">
            <!-- <el-button type="primary" @click="handleLike">
              <i :class="['el-icon-star-off', { 'text-danger': heritage.liked }]"></i>
              {{ heritage.liked ? '已收藏' : '收藏' }}
            </el-button> -->
            <el-button type="success" @click="handleShare">
              <i class="el-icon-share"></i> 分享
            </el-button>
          </div>
        </el-card>

        <!-- 评论区 -->
        <!-- <el-card class="comment-card">
          <div slot="header">
            <span>评论区</span>
            <span class="comment-count">({{ heritage.commentCount }})</span>
          </div>

          <div class="comment-form">
            <el-input
              type="textarea"
              v-model="commentContent"
              :rows="3"
              placeholder="写下你的评论..."
              :maxlength="500"
              show-word-limit>
            </el-input>
            <div class="form-footer">
              <el-button type="primary" @click="handleComment" :loading="commenting">
                发表评论
              </el-button>
            </div>
          </div>

          <div class="comment-list">
            <div v-for="comment in comments" :key="comment.id" class="comment-item">
              <div class="comment-header">
                <el-avatar :size="40" :src="comment.user.avatar"></el-avatar>
                <div class="comment-user">
                  <span class="username">{{ comment.user.username }}</span>
                  <span class="time">{{ formatTime(comment.createTime) }}</span>
                </div>
              </div>
              <div class="comment-content">
                <p>{{ comment.content }}</p>
                <div class="comment-actions">
                  <el-button type="text" @click="handleReply(comment)">
                    <i class="el-icon-chat-dot-round"></i> 回复
                  </el-button>
                  <el-button type="text" @click="handleLikeComment(comment)">
                    <i :class="['el-icon-star-off', { 'text-danger': comment.liked }]"></i>
                    {{ comment.likeCount }}
                  </el-button>
                </div>
              </div>
            </div>
          </div> -->

          <!-- 评论分页 -->
          <!--<div class="pagination">
            <el-pagination
              background
              layout="prev, pager, next"
              :total="commentTotal"
              :page-size="commentPageSize"
              :current-page.sync="commentCurrentPage"
              @current-change="handleCommentPageChange">
            </el-pagination>
          </div>
        </el-card> -->
      </el-col>

      <el-col :span="6">
        <!-- 侧边栏 -->
        <el-card class="sidebar-card">
          <div slot="header">
            <span>相关非遗</span>
          </div>
          <ul class="related-list">
            <li v-for="item in relatedHeritage" :key="item.id">
              <router-link :to="'/heritage/' + item.id">
                <img :src="item.coverImage" :alt="item.name">
                <div class="related-info">
                  <h4>{{ item.name }}</h4>
                  <p>{{ item.description }}</p>
                </div>
              </router-link>
            </li>
          </ul>
        </el-card>

        <!-- <el-card class="sidebar-card">
          <div slot="header">
            <span>非遗地图</span>
          </div>
          <div class="map-container">
            <img src="/static/images/heritage-map.jpg" alt="非遗地图">
          </div>
        </el-card> -->
      </el-col>
    </el-row>

    <!-- 回复对话框 -->
    <el-dialog
      title="回复评论"
      :visible.sync="replyDialogVisible"
      width="500px">
      <el-form :model="replyForm" :rules="replyRules" ref="replyForm">
        <el-form-item prop="content">
          <el-input
            type="textarea"
            v-model="replyForm.content"
            :rows="3"
            placeholder="写下你的回复..."
            :maxlength="200"
            show-word-limit>
          </el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="replyDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleReplySubmit" :loading="replying">
          发表回复
        </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import moment from 'moment'

export default {
  name: 'HeritageDetail',
  data() {
    return {
      heritage: {
        id: null,
        name: '',
        category: '',
        description: '',
        history: '',
        features: '',
        images: [],
        videos: [],
        inheritors: [],
        viewCount: 0,
        likeCount: 0,
        commentCount: 0,
        liked: false
      },
      comments: [],
      relatedHeritage: [],
      commentContent: '',
      commenting: false,
      commentCurrentPage: 1,
      commentPageSize: 10,
      commentTotal: 0,
      replyDialogVisible: false,
      replyForm: {
        content: '',
        commentId: null
      },
      replyRules: {
        content: [
          { required: true, message: '请输入回复内容', trigger: 'blur' },
          { min: 1, max: 200, message: '长度在 1 到 200 个字符', trigger: 'blur' }
        ]
      },
      replying: false
    }
  },
  mounted() {
    this.loadHeritageDetail().then(()=>{
      this.loadRelatedHeritage()
    })
    // this.loadComments()
  },
  methods: {
    async loadHeritageDetail() {
      try {
        const response = await this.$http.get(`/heritage/${this.$route.params.id}`)
        this.heritage = response.data.data
        let coverImags = []
        coverImags.push(response.data.data.coverImage);
        this.heritage.images = coverImags
      } catch (error) {
        this.$message.error('加载非遗文化详情失败')
      }
    },
    // async loadComments() {
    //   try {
    //     const response = await this.$http.get(`/heritage/${this.$route.params.id}/comments`, {
    //       params: {
    //         page: this.commentCurrentPage,
    //         size: this.commentPageSize
    //       }
    //     })
    //     this.comments = response.data.data.content
    //     this.commentTotal = response.data.data.total
    //   } catch (error) {
    //     this.$message.error('加载评论失败')
    //   }
    // },
    async loadRelatedHeritage() {
      try {
        console.log("======");
        console.log(
          this.$route.params
        );
        
        const response = await this.$http.get('/heritage', {
          params: {
            category: this.heritage.category
          }})
        this.relatedHeritage = response.data.data.items
      } catch (error) {
        this.$message.error('加载相关非遗失败')
      }
    },
    async handleLike() {
      try {
        const response = await this.$http.post('/heritage/likes', {
          heritageId: this.heritage.id
        })
        if (response.data.code === 200) {
          this.heritage.liked = response.data.data.liked
          this.heritage.likeCount = response.data.data.count
        }
      } catch (error) {
        this.$message.error('操作失败')
      }
    },
    handleShare() {
      // 实现分享功能
      this.$message.info('分享功能开发中')
    },
    async handleComment() {
      if (!this.commentContent.trim()) {
        this.$message.warning('请输入评论内容')
        return
      }
      try {
        this.commenting = true
        const response = await this.$http.post(`/heritage/${this.$route.params.id}/comments`, {
          content: this.commentContent
        })
        if (response.data.code === 200) {
          this.$message.success('评论成功')
          this.commentContent = ''
          this.loadComments()
        }
      } catch (error) {
        this.$message.error('评论失败')
      } finally {
        this.commenting = false
      }
    },
    handleReply(comment) {
      this.replyForm.commentId = comment.id
      this.replyDialogVisible = true
    },
    async handleReplySubmit() {
      try {
        await this.$refs.replyForm.validate()
        this.replying = true
        const response = await this.$http.post(`/heritage/${this.$route.params.id}/comments/${this.replyForm.commentId}/replies`, {
          content: this.replyForm.content
        })
        if (response.data.code === 200) {
          this.$message.success('回复成功')
          this.replyDialogVisible = false
          this.replyForm.content = ''
          this.loadComments()
        }
      } catch (error) {
        this.$message.error('回复失败')
      } finally {
        this.replying = false
      }
    },
    async handleLikeComment(comment) {
      try {
        const response = await this.$http.post(`/heritage/comments/${comment.id}/likes`)
        if (response.data.code === 200) {
          comment.liked = response.data.data.liked
          comment.likeCount = response.data.data.count
        }
      } catch (error) {
        this.$message.error('操作失败')
      }
    },
    handleCommentPageChange(page) {
      this.commentCurrentPage = page
      this.loadComments()
    },
    formatTime(time) {
      return moment(time).format('YYYY-MM-DD HH:mm')
    }
  }
}
</script>

<style scoped>
.heritage-detail {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.page-header {
  margin-bottom: 20px;
}

.detail-card {
  margin-bottom: 20px;
}

.heritage-header {
  margin-bottom: 20px;
}

.heritage-header h1 {
  margin: 0 0 10px;
  font-size: 24px;
  color: #2c3e50;
}

.heritage-meta {
  display: flex;
  align-items: center;
  gap: 15px;
  color: #666;
}

.heritage-gallery {
  margin-bottom: 30px;
}

.heritage-gallery img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.heritage-content {
  margin-bottom: 30px;
}

.section {
  margin-bottom: 30px;
}

.section h2 {
  font-size: 20px;
  color: #2c3e50;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.section p {
  color: #666;
  line-height: 1.8;
}

.inheritor-list {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.inheritor-item {
  display: flex;
  align-items: center;
  gap: 15px;
}

.inheritor-info h3 {
  margin: 0 0 5px;
  font-size: 16px;
  color: #2c3e50;
}

.inheritor-info p {
  margin: 0;
  color: #666;
  font-size: 14px;
}

.video-list {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.video-item video {
  width: 100%;
  border-radius: 4px;
}

.video-item p {
  margin: 10px 0 0;
  text-align: center;
}

.heritage-footer {
  display: flex;
  gap: 15px;
  border-top: 1px solid #eee;
  padding-top: 20px;
}

.comment-card {
  margin-bottom: 20px;
}

.comment-count {
  color: #999;
  font-size: 14px;
  margin-left: 5px;
}

.comment-form {
  margin-bottom: 20px;
}

.form-footer {
  margin-top: 10px;
  text-align: right;
}

.comment-item {
  padding: 15px 0;
  border-bottom: 1px solid #eee;
}

.comment-header {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
}

.comment-user {
  display: flex;
  flex-direction: column;
}

.username {
  font-weight: bold;
  color: #2c3e50;
}

.time {
  font-size: 12px;
  color: #999;
}

.comment-content p {
  margin: 0 0 10px;
  color: #666;
  line-height: 1.6;
}

.comment-actions {
  display: flex;
  gap: 15px;
}

.pagination {
  margin-top: 20px;
  text-align: center;
}

.sidebar-card {
  margin-bottom: 20px;
}

.related-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.related-list li {
  margin-bottom: 15px;
}

.related-list a {
  display: flex;
  gap: 10px;
  text-decoration: none;
  color: inherit;
}

.related-list img {
  width: 80px;
  height: 60px;
  object-fit: cover;
  border-radius: 4px;
}

.related-info h4 {
  margin: 0 0 5px;
  font-size: 14px;
  color: #2c3e50;
}

.related-info p {
  margin: 0;
  font-size: 12px;
  color: #666;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.map-container {
  text-align: center;
}

.map-container img {
  max-width: 100%;
  border-radius: 4px;
}

.text-danger {
  color: #F56C6C;
}
</style> 