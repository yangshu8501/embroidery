<template>
  <div class="community-list">
    <div class="page-header">
      <h1>交流社区</h1>
      <el-button type="primary" @click="$router.push('/community/post')" v-if="isAuthenticated">
        <i class="el-icon-edit"></i> 发布帖子
      </el-button>
    </div>

    <el-row :gutter="20">
      <el-col :span="18">
        <!-- 帖子列表 -->
        <div class="post-list">
          <el-card v-for="post in posts" :key="post.id" class="post-card">
            <div class="post-header">
              <div class="post-title">
                <router-link :to="'/community/posts/' + post.id">{{ post.title }}</router-link>
              </div>
              <div class="post-meta">
                <el-tag size="small" type="primary">{{ post.category }}</el-tag>
                <span class="post-time">
                  <i class="el-icon-time"></i>
                  {{ formatTime(post.createTime) }}
                </span>
                <span class="post-author">
                  <i class="el-icon-user"></i>
                  {{ post.author.username }}
                </span>
              </div>
            </div>

            <div class="post-content">
              <p>{{ post.content }}</p>
            </div>

            <div class="post-footer">
              <div class="post-stats">
                <span><i class="el-icon-view"></i> {{ post.viewCount }}</span>
                <span><i class="el-icon-chat-dot-round"></i> {{ post.replyCount }}</span>
                <span><i class="el-icon-star-off"></i> {{ post.likeCount }}</span>
              </div>
              <div class="post-actions">
                <el-button type="text" @click="handleLike(post)">
                  <i :class="['el-icon-star-off', { 'text-danger': post.liked }]"></i>
                  {{ post.liked ? '已点赞' : '点赞' }}
                </el-button>
                <el-button type="text" @click="$router.push('/community/posts/' + post.id)">
                  <i class="el-icon-chat-dot-round"></i> 评论
                </el-button>
              </div>
            </div>
          </el-card>

          <!-- 分页 -->
          <div class="pagination">
            <el-pagination
              background
              layout="prev, pager, next"
              :total="total"
              :page-size="pageSize"
              :current-page.sync="currentPage"
              @current-change="handlePageChange">
            </el-pagination>
          </div>
        </div>
      </el-col>

      <el-col :span="6">
        <!-- 侧边栏 -->

        <!-- 热门话题模块（新增，配合hotTopics数据） -->
        <el-card class="sidebar-card" v-if="hotTopics.length > 0">
          <div slot="header">
            <span>热门话题</span>
          </div>
          <ul class="topic-list">
            <li v-for="topic in hotTopics" :key="topic.id">
              <a href="javascript:;">{{ topic.title }}</a>
              <span class="topic-count">{{ topic.count }}条讨论</span>
            </li>
          </ul>
        </el-card>

        <el-card class="sidebar-card">
          <div slot="header">
            <span>社区公告</span>
          </div>
          <div class="announcement">
            <p>欢迎来到刺绣文化传承平台社区！</p>
            <p>在这里，您可以：</p>
            <ul>
              <li>分享刺绣文化知识</li>
              <li>交流学习心得</li>
              <li>参与文化活动</li>
              <li>结识志同道合的朋友</li>
            </ul>
            <p>请遵守社区规则，共建和谐环境。</p>
          </div>
        </el-card>

        <!-- 活跃用户模块（配合activeUsers数据） -->
        <el-card class="sidebar-card" v-if="activeUsers.length > 0">
          <div slot="header">
            <span>活跃用户</span>
          </div>
          <ul class="user-list">
            <li v-for="user in activeUsers" :key="user.id">
              <div class="user-avatar">
                <img src="https://ps.ssl.qhimg.com/sdmt/260_266_100/t0128dc245762fb1ec6.webp" alt="头像" width="40" height="40" class="avatar-img">
              </div>
              <div class="user-info">
                <div class="username">{{ user.username }}</div>
                <div class="user-stats">
                  <span>发帖：{{ user.postCount || 0 }}</span>
                  <span>评论：{{ user.commentCount || 0 }}</span>
                </div>
              </div>
            </li>
          </ul>
        </el-card>

      </el-col>
    </el-row>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import moment from 'moment'

export default {
  name: 'CommunityList',
  data() {
    return {
      posts: [],
      hotTopics: [], // 新增：存储热门话题数据
      activeUsers: [],// 活跃用户数据
      currentPage: 1,
      pageSize: 10,
      total: 0
    }
  },
  computed: {
    ...mapGetters(['isAuthenticated'])
  },
  created() {
    this.loadPosts()
    this.loadHotTopics()
    this.loadActiveUsers()
  },
  methods: {
    async loadPosts() {
      try {
        this.$message('加载帖子列表中...')
        const response = await this.$http.get('/community', {
          params: {
            page: this.currentPage,
            size: this.pageSize
          }
        })
        this.posts = response.data.data.posts
        this.total = response.data.data.total
      } catch (error) {
        console.error('加载帖子失败：', error)
        this.$message.error('加载帖子列表失败')
      }
    },
    // 加载热门话题
    async loadHotTopics() {
      try {
        this.$message('加载热门话题中...')
        const response = await this.$http.get('/community/hot-topics')
        console.log('热门话题接口返回的数据：', response.data)
        this.hotTopics = response.data.data?.topics || []
        this.$message.closeAll()
      } catch (error) {
        console.error('加载热门话题失败原因：', error)
        // this.$message.closeAll()
        this.$message.error('加载热门话题失败，请稍后重试')
      }
    },
    // 加载活跃用户
    async loadActiveUsers() {
    try {
            this.$message('加载活跃用户中...')
            const response = await this.$http.get('/community/users/active')
            console.log('活跃用户接口返回：', response.data)
            this.activeUsers = response.data.data || []
          } catch (error) {
            console.error('加载活跃用户失败：', error)
            this.$message.error('加载活跃用户失败，请稍后重试')
          }
    },
    async handleLike(post) {
      try {
        const response = await this.$http.post('/community/likes', {
          type: 'POST',
          targetId: post.id
        })
        if (response.data.code === 200) {
          post.liked = response.data.data?.liked || false
          post.likeCount = response.data.data?.count || post.likeCount
        }
      } catch (error) {
        console.error('点赞失败：', error)
        this.$message.error('点赞操作失败，请稍后重试')
      }
    },
    handlePageChange(page) {
      this.currentPage = page
      this.loadPosts()
    },
    formatTime(time) {
      return time ? moment(time).format('MM-DD HH:mm') : '未知时间'
    }
  }
}
</script>

<style scoped>
.community-list {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h1 {
  margin: 0;
  font-size: 24px;
  color: #2c3e50;
}

.post-card {
  margin-bottom: 20px;
}

.post-header {
  margin-bottom: 15px;
}

.post-title {
  margin-bottom: 10px;
}

.post-title a {
  font-size: 18px;
  color: #2c3e50;
  text-decoration: none;
}

.post-title a:hover {
  color: #409EFF;
}

.post-meta {
  display: flex;
  align-items: center;
  gap: 15px;
  color: #666;
  font-size: 14px;
}

.post-content {
  color: #666;
  margin-bottom: 15px;
  line-height: 1.6;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.post-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-top: 1px solid #eee;
  padding-top: 15px;
}

.post-stats {
  display: flex;
  gap: 15px;
  color: #999;
  font-size: 14px;
}

.post-actions {
  display: flex;
  gap: 15px;
}

.text-danger {
  color: #F56C6C;
}

.pagination {
  margin-top: 20px;
  text-align: center;
}

.sidebar-card {
  margin-bottom: 20px;
}

.topic-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.topic-list li {
  margin-bottom: 10px;
}

.topic-list a {
  display: flex;
  justify-content: space-between;
  color: #2c3e50;
  text-decoration: none;
}

.topic-list a:hover {
  color: #409EFF;
}

.topic-count {
  color: #999;
  font-size: 14px;
}

.user-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.user-list li {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 0;
  border-bottom: 1px solid #eee;
}

.user-list li:last-child {
  border-bottom: none;
}

.user-info {
  flex: 1;
}

.username {
  font-weight: bold;
  color: #2c3e50;
}

.user-stats {
  font-size: 12px;
  color: #999;
}

.user-stats span {
  margin-right: 10px;
}

.announcement {
  color: #666;
  line-height: 1.6;
}

.announcement p {
  margin: 0 0 10px;
}

.announcement ul {
  margin: 0 0 10px;
  padding-left: 20px;
}

.announcement li {
  margin-bottom: 5px;
}
</style> 