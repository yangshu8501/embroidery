<template>
  <div class="heritage-detail">
    <div class="page-header">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/heritage' }">刺绣文化</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/heritage/list', query: { category: heritage.category } }">
          {{ heritage.category }}
        </el-breadcrumb-item>
        <el-breadcrumb-item>{{ heritage.name }}</el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <el-row :gutter="20">
      <el-col :span="18">
        <!-- 刺绣文化详情 -->
        <el-card class="detail-card">
          <div class="heritage-header">
            <h1>{{ heritage.name }}</h1>
            <div class="heritage-meta">
              <el-tag size="small" type="success" @click="goToCategory('category', heritage.category)">
                {{ heritage.category }}
              </el-tag>
              <el-tag size="small" type="primary" @click="goToCategory('region', heritage.region)">
                {{ heritage.region }}
              </el-tag>
              <el-tag size="small" type="info" @click="goToCategory('theme', heritage.theme)">
                {{ heritage.theme }}
              </el-tag>
              <span><i class="el-icon-view"></i> {{ heritage.viewCount }}</span>
            </div>
          </div>

          <!-- ✅ 修复：直接显示封面图，可点击放大 -->
          <div class="heritage-gallery">
            <el-image
              :src="heritage.coverImage || '/default-heritage.png'"
              :alt="heritage.name"
              fit="cover"
              style="width: 100%; height: 400px;"
              :preview-src-list="[heritage.coverImage || '/default-heritage.png']"
            ></el-image>
          </div>

          <div class="heritage-content">
            <!-- 项目简介 -->
            <div class="section">
              <h2>项目简介</h2>
              <p v-if="heritage.description">{{ heritage.description }}</p>
              <p class="empty-text" v-else>暂无简介信息</p>
            </div>

            <!-- 历史渊源 (绣种专属) -->
            <div class="section">
              <h2>历史渊源</h2>
              <p v-if="heritage.history">{{ heritage.history }}</p>
              <p class="empty-text" v-else>暂无历史渊源信息</p>
            </div>

            <!-- 地域特色 (绣种专属) -->
            <div class="section">
              <h2>地域特色</h2>
              <p v-if="heritage.regionFeature">{{ heritage.regionFeature }}</p>
              <p class="empty-text" v-else>暂无地域特色信息</p>
            </div>

            <!-- 工艺特点 (绣种专属) -->
            <div class="section">
              <h2>工艺特点</h2>
              <p v-if="heritage.craftFeature">{{ heritage.craftFeature }}</p>
              <p class="empty-text" v-else>暂无工艺特点信息</p>
            </div>

            <!-- 文化寓意 (绣种专属) -->
            <div class="section">
              <h2>文化寓意</h2>
              <p v-if="heritage.culturalMeaning">{{ heritage.culturalMeaning }}</p>
              <p class="empty-text" v-else>暂无文化寓意信息</p>
            </div>

            <!-- 刺绣作品展示 -->
            <div class="section" v-if="heritage.works && heritage.works.length">
              <h2>代表作品</h2>
              <div class="works-list">
                <div class="work-item" v-for="(work, index) in heritage.works" :key="index">
                  <el-image
                    :src="work.image"
                    :alt="work.name"
                    fit="cover"
                    :preview-src-list="[work.image]"
                    lazy
                    class="work-img"
                  ></el-image>
                  <div class="work-info">
                    <h4>{{ work.name }}</h4>
                    <p>{{ work.description }}</p>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div class="heritage-footer">
            <el-button 
              type="primary" 
              @click="handleLike"
              :loading="liking"
            >
              <i :class="['el-icon-star', { 'text-danger': heritage.liked }]"></i>
              {{ heritage.liked ? '已收藏' : '收藏' }}
              <span v-if="heritage.likeCount > 0" class="like-count">({{ heritage.likeCount }})</span>
            </el-button>
            <el-button 
              type="success" 
              @click="handleShare"
              :loading="sharing"
            >
              <i class="el-icon-share"></i> 分享
            </el-button>
          </div>
        </el-card>

        <!-- 评论区 -->
        <el-card class="comment-card">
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
              show-word-limit
              :disabled="!$store.state.user"
            >
              <template v-slot:prepend v-if="!$store.state.user">
                <el-button type="text" @click="$router.push('/login')">请先登录</el-button>
              </template>
            </el-input>
            <div class="form-footer">
              <el-button 
                type="primary" 
                @click="handleComment" 
                :loading="commenting"
                :disabled="!commentContent.trim() || !$store.state.user"
              >
                发表评论
              </el-button>
            </div>
          </div>

          <div class="comment-list">
            <div v-for="comment in comments" :key="comment.id" class="comment-item">
              <div class="comment-header">
                <el-avatar :size="40" :src="comment.user.avatar || '/default-avatar.png'"></el-avatar>
                <div class="comment-user">
                  <span class="username">{{ comment.user.username }}</span>
                  <span class="time">{{ formatTime(comment.createTime) }}</span>
                </div>

                <!-- ✅ 删除自己评论按钮 -->
                <el-button 
                  v-if="$store.state.user && comment.userId === $store.state.user.id"
                  type="text" 
                  icon="el-icon-delete" 
                  @click="deleteComment(comment.id)"
                  style="color:#f56c6c;margin-left:auto"
                >
                  删除
                </el-button>

              </div>
              <div class="comment-content">
                <p>{{ comment.content }}</p>
                <div class="comment-actions">
                  <el-button type="text" @click="handleReply(comment)" :disabled="!$store.state.user">
                    <i class="el-icon-chat-dot-round"></i> 回复
                  </el-button>
                  <el-button type="text" @click="handleLikeComment(comment)">
                    <i :class="['el-icon-star-off', { 'text-danger': comment.liked }]"></i>
                    {{ comment.likeCount || 0 }}
                  </el-button>
                </div>

                <!-- 回复列表 -->
                <div class="reply-list" v-if="comment.replies && comment.replies.length">
                  <div class="reply-item" v-for="reply in comment.replies" :key="reply.id">
                    <el-avatar :size="24" :src="reply.user.avatar || '/default-avatar.png'"></el-avatar>
                    <div class="reply-content">
                      <span class="reply-username">{{ reply.user.username }}：</span>
                      <span>{{ reply.content }}</span>
                      <span class="reply-time">{{ formatTime(reply.createTime) }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <!-- 空评论提示 -->
            <div class="empty-comment" v-if="!comments.length && !commenting">
              暂无评论，快来发表第一条评论吧～
            </div>
          </div>

          <!-- 评论分页 -->
          <div class="pagination" v-if="commentTotal > commentPageSize">
            <el-pagination
              background
              layout="prev, pager, next, jumper, ->, total"
              :total="commentTotal"
              :page-size="commentPageSize"
              :current-page.sync="commentCurrentPage"
              @current-change="handleCommentPageChange"
            >
            </el-pagination>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <!-- 侧边栏 - 分类检索 -->
        <el-card class="sidebar-card">
          <div slot="header">
            <span>分类检索</span>
          </div>
          <div class="category-nav">
            <div class="category-item">
              <h4>绣种分类</h4>
              <el-tag 
                v-for="item in categoryList" 
                :key="item.id"
                :type="item.name === heritage.category ? 'primary' : 'info'"
                @click="goToCategory('category', item.name)"
                class="category-tag"
              >
                {{ item.name }}
              </el-tag>
            </div>
            <div class="category-item">
              <h4>地域分类</h4>
              <el-tag 
                v-for="item in regionList" 
                :key="item.id"
                :type="item.name === heritage.region ? 'primary' : 'info'"
                @click="goToCategory('region', item.name)"
                class="category-tag"
              >
                {{ item.name }}
              </el-tag>
            </div>
            <div class="category-item">
              <h4>题材分类</h4>
              <el-tag 
                v-for="item in themeList" 
                :key="item.id"
                :type="item.name === heritage.theme ? 'primary' : 'info'"
                @click="goToCategory('theme', item.name)"
                class="category-tag"
              >
                {{ item.name }}
              </el-tag>
            </div>
          </div>
        </el-card>

        <!-- 侧边栏 - 相关刺绣 -->
        <el-card class="sidebar-card">
          <div slot="header">
            <span>相关刺绣</span>
          </div>
          <ul class="related-list">
            <li v-for="item in relatedHeritage" :key="item.id">
              <router-link :to="'/heritage/' + item.id">
                <el-image 
                  :src="item.coverImage || '/default-img.png'" 
                  :alt="item.name"
                  fit="cover"
                  lazy
                ></el-image>
                <div class="related-info">
                  <h4>{{ item.name }}</h4>
                  <p>{{ item.description | ellipsis(50) }}</p>
                </div>
              </router-link>
            </li>
            <li class="empty-related" v-if="!relatedHeritage.length">
              暂无相关刺绣内容
            </li>
          </ul>
        </el-card>

        <!-- 侧边栏 - 刺绣地图 -->
        <el-card class="sidebar-card">
          <div slot="header">
            <span>刺绣文化地图</span>
          </div>
          <div class="map-container">
            <el-image
              src="https://p1.ssl.qhimgs1.com/t04e9648f571be7ac17.jpg"
              alt="刺绣地图"
              fit="cover"
              lazy
              @click="openMapPreview"
            ></el-image>
            <p class="map-tip">点击查看高清地图</p>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 回复对话框 -->
    <el-dialog
      title="回复评论"
      :visible.sync="replyDialogVisible"
      width="500px"
      :close-on-click-modal="false"
    >
      <el-form :model="replyForm" :rules="replyRules" ref="replyForm">
        <el-form-item prop="content">
          <el-input
            type="textarea"
            v-model="replyForm.content"
            :rows="3"
            placeholder="写下你的回复..."
            :maxlength="200"
            show-word-limit
          ></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="replyDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleReplySubmit" :loading="replying">
          发表回复
        </el-button>
      </div>
    </el-dialog>

    <!-- 分享弹窗 -->
    <el-dialog
      title="分享刺绣文化"
      :visible.sync="shareDialogVisible"
      width="400px"
    >
      <div class="share-content">
        <div class="share-item">
          <span class="share-label">分享链接：</span>
          <el-input 
            v-model="shareLink" 
            readonly 
            class="share-input"
          >
            <template v-slot:append>
              <el-button @click="copyShareLink" :loading="copying">复制</el-button>
            </template>
          </el-input>
        </div>
        <div class="share-tips">
          <p>复制链接后可分享至微信、微博、朋友圈等平台</p>
        </div>
        <div class="share-icons">
          <el-button icon="el-icon-wechat" type="success" @click="shareToWechat">微信</el-button>
          <el-button icon="el-icon-weibo" type="warning" @click="shareToWeibo">微博</el-button>
          <el-button icon="el-icon-chat-line-round" type="primary" @click="shareToQQ">QQ</el-button>
        </div>
      </div>
      <div slot="footer">
        <el-button @click="shareDialogVisible = false">关闭</el-button>
      </div>
    </el-dialog>

    <!-- 地图预览弹窗 -->
    <el-dialog
      title="刺绣文化地图"
      :visible.sync="mapDialogVisible"
      width="80%"
    >
      <el-image
        src="https://p1.ssl.qhimgs1.com/t04e9648f571be7ac17.jpg"
        alt="刺绣地图"
        fit="contain"
        style="width: 100%; height: 600px;"
      ></el-image>
    </el-dialog>
  </div>
</template>

<script>
import moment from 'moment'
import { mapState } from 'vuex'

export default {
  name: 'HeritageDetail',
  filters: {
    ellipsis(value, length) {
      if (!value) return ''
      if (value.length <= length) return value
      return value.substring(0, length) + '...'
    }
  },
  data() {
    return {
      heritage: {
        id: null,
        name: '',
        category: '',
        region: '',
        theme: '',
        description: '',
        history: '',
        regionFeature: '',
        craftFeature: '',
        culturalMeaning: '',
        images: [],
        works: [],
        coverImage: '',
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
      replying: false,
      categoryList: [],
      regionList: [],
      themeList: [],
      liking: false,
      sharing: false,
      shareDialogVisible: false,
      shareLink: '',
      copying: false,
      mapDialogVisible: false
    }
  },
  computed: {
    ...mapState(['user'])
  },
  mounted() {
    this.loadHeritageDetail().then(() => {
      this.loadRelatedHeritage()
      this.generateShareLink()
    })
    this.loadComments()
    this.loadCategoryLists()
  },
  methods: {
    // ✅ 修复：加载详情，图片正常显示
    async loadHeritageDetail() {
      try {
        const response = await this.$http.get(`/heritage/${this.$route.params.id}`)
        const data = response.data.data
        
        this.heritage = {
          ...data,
          category: data.embroidery_type || data.category,
          theme: data.theme || '传统工艺',
          region: data.region || '西南地区',
          description: data.description || '',
          history: data.content || '',
          regionFeature: data.regionFeature || '',  
          craftFeature: data.craftFeature || '',    
          culturalMeaning: data.culturalMeaning || '', 
          images: data.coverImage ? [data.coverImage] : ['/default-heritage.png'],
          coverImage: data.coverImage || '/default-heritage.png',
          viewCount: data.view_count || 0,
          likeCount: data.favorite_count || 0,
          commentCount: data.comment_count || 0,
        }
      } catch (error) {
        this.$message.error('加载刺绣文化详情失败')
        console.error('加载失败：', error)
      }
    },
    // 加载评论
    async loadComments() {
      try {
        const response = await this.$http.get(`/heritage/${this.$route.params.id}/comments`, {
          params: {
            page: this.commentCurrentPage,
            size: this.commentPageSize
          }
        })
        this.comments = response.data.data.content || []
        this.commentTotal = response.data.data.total || 0
      } catch (error) {
        this.$message.error('加载评论失败')
        console.error('评论加载失败：', error)
      }
    },
    // 加载相关刺绣
    async loadRelatedHeritage() {
      try {
        const params = {}
        if (this.heritage.category) params.category = this.heritage.category
        if (this.heritage.region) params.region = this.heritage.region
        if (this.heritage.id) params.excludeId = this.heritage.id

        const response = await this.$http.get('/heritage', { params })
        this.relatedHeritage = response.data.data.items || []
      } catch (error) {
        this.$message.error('加载相关刺绣失败')
        console.error('相关内容加载失败：', error)
      }
    },
    // 加载分类列表
    async loadCategoryLists() {
      try {
        this.categoryList = [
          { id: 1, name: '苏绣' },
          { id: 2, name: '湘绣' },
          { id: 3, name: '粤绣' },
          { id: 4, name: '蜀绣' },
          { id: 5, name: '汴绣' }
        ]
        this.regionList = [
          { id: 1, name: '江苏' },
          { id: 2, name: '湖南' },
          { id: 3, name: '广东' },
          { id: 4, name: '四川' },
          { id: 5, name: '河南' }
        ]
        this.themeList = [
          { id: 1, name: '花鸟' },
          { id: 2, name: '山水' },
          { id: 3, name: '人物' },
          { id: 4, name: '吉祥图案' },
          { id: 5, name: '民俗' }
        ]
      } catch (error) {
        this.$message.error('加载分类列表失败')
        console.error('分类加载失败：', error)
      }
    },
    // 收藏功能
    async handleLike() {
      if (!this.user) {
        return this.$router.push('/login')
      }
      try {
        this.liking = true
        const response = await this.$http.post('/heritage/likes', {
          heritageId: this.heritage.id
        })
        if (response.data.code === 200) {
          this.heritage.liked = response.data.data.liked
          this.heritage.likeCount = response.data.data.count
          this.$message.success(this.heritage.liked ? '收藏成功' : '取消收藏成功')
        }
      } catch (error) {
        this.$message.error('收藏操作失败')
        console.error('收藏失败：', error)
      } finally {
        this.liking = false
      }
    },
    // 分享功能
    handleShare() {
      this.shareDialogVisible = true
    },
    generateShareLink() {
      this.shareLink = window.location.origin + this.$route.fullPath
    },
    async copyShareLink() {
      try {
        this.copying = true
        await navigator.clipboard.writeText(this.shareLink)
        this.$message.success('链接复制成功')
      } catch (error) {
        this.$message.error('复制失败，请手动复制')
        console.error('复制失败：', error)
      } finally {
        this.copying = false
      }
    },
    shareToWechat() {
      this.$message.info('已复制链接，请打开微信粘贴分享')
      this.shareDialogVisible = false
    },
    shareToWeibo() {
      window.open(`https://service.weibo.com/share/share.php?url=${encodeURIComponent(this.shareLink)}&title=${encodeURIComponent(this.heritage.name)}`, '_blank')
    },
    shareToQQ() {
      window.open(`https://connect.qq.com/widget/shareqq/index.html?url=${encodeURIComponent(this.shareLink)}&title=${encodeURIComponent(this.heritage.name)}`, '_blank')
    },
    // 发表评论
    async handleComment() {
      if (!this.user) {
        return this.$router.push('/login')
      }
      try {
        this.commenting = true
        const response = await this.$http.post(`/heritage/${this.$route.params.id}/comments`, {
          content: this.commentContent.trim()
        })
        if (response.data.code === 200) {
          this.$message.success('评论成功')
          this.commentContent = ''
          this.loadComments()
        }
      } catch (error) {
        this.$message.error('评论失败')
        console.error('评论失败：', error)
      } finally {
        this.commenting = false
      }
    },
    // ✅ 删除评论
    async deleteComment(commentId) {
      this.$confirm('确定要删除这条评论吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await this.$http.delete(`/heritage/comments/${commentId}`)
          this.$message.success('删除成功')
          this.loadComments()
        } catch (error) {
          this.$message.error('删除失败')
        }
      })
    },
    handleReply(comment) {
      if (!this.user) {
        return this.$router.push('/login')
      }
      this.replyForm = {
        content: '',
        commentId: comment.id
      }
      this.replyDialogVisible = true
    },
    async handleReplySubmit() {
      try {
        await this.$refs.replyForm.validate()
        this.replying = true
        const response = await this.$http.post(
          `/heritage/${this.$route.params.id}/comments/${this.replyForm.commentId}/replies`,
          { content: this.replyForm.content.trim() }
        )
        if (response.data.code === 200) {
          this.$message.success('回复成功')
          this.replyDialogVisible = false
          this.replyForm.content = ''
          this.loadComments()
        }
      } catch (error) {
        this.$message.error('回复失败')
        console.error('回复失败：', error)
      } finally {
        this.replying = false
      }
    },
    async handleLikeComment(comment) {
      if (!this.user) {
        return this.$router.push('/login')
      }
      try {
        const response = await this.$http.post(`/heritage/comments/${comment.id}/likes`)
        if (response.data.code === 200) {
          comment.liked = response.data.data.liked
          comment.likeCount = response.data.data.count
        }
      } catch (error) {
        this.$message.error('点赞失败')
        console.error('点赞失败：', error)
      }
    },
    handleCommentPageChange(page) {
      this.commentCurrentPage = page
      this.loadComments()
    },
    // ✅ 修复：路由跳转不报错
    goToCategory(type, value) {
      if (this.$route.query[type] === value) return
      this.$router.push({
        path: '/heritage/list',
        query: { [type]: value }
      }).catch(() => {})
    },
    openMapPreview() {
      this.mapDialogVisible = true
    },
    formatTime(time) {
      return time ? moment(time).format('YYYY-MM-DD HH:mm') : '未知时间'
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
  font-size: 28px;
  color: #2c3e50;
  font-weight: 600;
}

.heritage-meta {
  display: flex;
  align-items: center;
  gap: 15px;
  color: #666;
  flex-wrap: wrap;
}

.heritage-gallery {
  margin-bottom: 30px;
  border-radius: 8px;
  overflow: hidden;
}

.heritage-content {
  margin-bottom: 30px;
}

.section {
  margin-bottom: 40px;
}

.section h2 {
  font-size: 22px;
  color: #2c3e50;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 2px solid #e8f4f8;
  position: relative;
}

.section h2::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 80px;
  height: 2px;
  background: #409eff;
}

.section p {
  color: #555;
  line-height: 1.8;
  font-size: 16px;
}

.empty-text {
  color: #999;
  text-align: center;
  padding: 20px;
  background: #f9f9f9;
  border-radius: 4px;
}

.works-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  margin-top: 20px;
}

.work-item {
  border: 1px solid #eee;
  border-radius: 8px;
  overflow: hidden;
  transition: all 0.3s;
}

.work-item:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transform: translateY(-2px);
}

.work-img {
  width: 100%;
  height: 200px;
}

.work-info {
  padding: 15px;
}

.work-info h4 {
  margin: 0 0 10px;
  font-size: 16px;
  color: #2c3e50;
}

.work-info p {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.heritage-footer {
  display: flex;
  gap: 15px;
  border-top: 1px solid #eee;
  padding-top: 20px;
  align-items: center;
}

.like-count {
  margin-left: 5px;
  font-size: 14px;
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
  padding: 20px 0;
  border-bottom: 1px solid #f0f0f0;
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

.reply-list {
  margin-top: 10px;
  padding-left: 20px;
}

.reply-item {
  display: flex;
  align-items: flex-start;
  gap: 8px;
  margin-bottom: 8px;
  padding: 8px;
  background: #f9f9f9;
  border-radius: 4px;
}

.reply-username {
  font-weight: 60;
  color: #2c3e50;
  font-size: 14px;
}

.reply-content {
  flex: 1;
  font-size: 14px;
  color: #666;
}

.reply-time {
  display: block;
  font-size: 12px;
  color: #999;
  margin-top: 4px;
}

.empty-comment {
  text-align: center;
  padding: 40px;
  color: #999;
  font-size: 16px;
}

.pagination {
  margin-top: 20px;
  text-align: center;
}

.sidebar-card {
  margin-bottom: 20px;
}

.category-nav {
  padding: 10px 0;
}

.category-item {
  margin-bottom: 20px;
}

.category-item h4 {
  margin: 0 0 10px;
  font-size: 16px;
  color: #2c3e50;
}

.category-tag {
  margin: 0 5px 8px 0;
  cursor: pointer;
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
  transition: all 0.3s;
}

.related-list a:hover {
  background: #f5f5f5;
  border-radius: 4px;
}

.related-list el-image {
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

.empty-related {
  text-align: center;
  padding: 20px;
  color: #999;
}

.map-container {
  text-align: center;
  padding: 10px;
}

.map-container el-image {
  max-width: 100%;
  border-radius: 4px;
  cursor: pointer;
}

.map-tip {
  margin-top: 8px;
  font-size: 12px;
  color: #999;
}

.share-content {
  padding: 10px 0;
}

.share-item {
  margin-bottom: 15px;
}

.share-label {
  display: block;
  margin-bottom: 8px;
  font-size: 14px;
  color: #666;
}

.share-input {
  margin-bottom: 10px;
}

.share-tips {
  color: #999;
  font-size: 12px;
  margin-bottom: 15px;
  padding: 8px;
  background: #f5f5f5;
  border-radius: 4px;
}

.share-icons {
  display: flex;
  gap: 10px;
}

.text-danger {
  color: #F56C6C;
}

@media (max-width: 768px) {
  .heritage-header h1 {
    font-size: 24px;
  }
  
  .works-list {
    grid-template-columns: 1fr;
  }
  
  .heritage-gallery {
    height: auto !important;
  }
}
</style>