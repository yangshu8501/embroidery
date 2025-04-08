<template>
  <div class="home">
    <!-- 轮播图 -->
    <el-carousel height="400px" class="banner">
      <el-carousel-item v-for="(item, index) in banners" :key="index">
        <img :src="item.image" :alt="item.title">
        <div class="banner-content">
          <h2>{{ item.title }}</h2>
          <p>{{ item.description }}</p>
          <el-button type="primary" @click="handleBannerClick(item)">了解更多</el-button>
        </div>
      </el-carousel-item>
    </el-carousel>

    <!-- 非遗文化展示 -->
    <div class="section heritage-section">
      <div class="section-header">
        <h2>非遗文化</h2>
        <el-button type="text" @click="$router.push('/heritage')">查看更多</el-button>
      </div>
      <el-row :gutter="20">
        <el-col :span="6" v-for="item in heritageList" :key="item.id">
          <el-card class="heritage-card" :body-style="{ padding: '0px' }">
            <img :src="item.coverImage" class="heritage-image">
            <div class="heritage-info">
              <h3>{{ item.name }}</h3>
              <p>{{ item.description }}</p>
              <div class="heritage-meta">
                <span><i class="el-icon-view"></i> {{ item.viewCount }}</span>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import moment from 'moment'

export default {
  name: 'Home',
  data() {
    return {
      banners: [
        {
          title: '非遗文化产品',
          description: '探索中华文化的瑰宝',
          image: '/images/banner1.jpg',
          link: '/product'
        },
        {
          title: '文化体验活动',
          description: '参与非遗文化体验',
          image: '/images/banner2.jpg',
          link: '/events'
        },
        {
          title: '社区交流',
          description: '分享文化传承心得',
          image: '/images/banner3.jpg',
          link: '/community'
        }
      ],
      heritageList: [],
      events: [],
      posts: [],
      hotTopics: []
    }
  },
  created() {
    this.loadHeritageList()
    this.loadPosts()
    this.loadHotTopics()
  },
  methods: {
    async loadHeritageList() {
      try {
        const response = await this.$http.get('/home', {
          params: { limit: 4 }
        })
        console.log("--------");
        console.log(response.data.data);
        
        this.heritageList = response.data.data.items
      } catch (error) {
        this.$message.error('加载非遗文化列表失败')
      }
    },
    handleBannerClick(item) {
      this.$router.push(item.link)
    },
    formatTime(time) {
      return moment(time).format('MM-DD HH:mm')
    },
    formatDay(time) {
      return moment(time).format('DD')
    },
    formatMonth(time) {
      return moment(time).format('MM月')
    }
  }
}
</script>

<style scoped>
.home {
  padding-top: 60px;
}

.banner {
  margin-bottom: 40px;
}

.banner img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.banner-content {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  text-align: center;
  color: #fff;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.3);
}

.banner-content h2 {
  font-size: 36px;
  margin-bottom: 20px;
}

.banner-content p {
  font-size: 18px;
  margin-bottom: 30px;
}

.section {
  max-width: 1200px;
  margin: 0 auto 40px;
  padding: 0 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-header h2 {
  font-size: 24px;
  color: #2c3e50;
}

.heritage-card {
  margin-bottom: 20px;
  transition: transform 0.3s;
}

.heritage-card:hover {
  transform: translateY(-5px);
}

.heritage-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.heritage-info {
  padding: 15px;
}

.heritage-info h3 {
  margin: 0 0 10px;
  font-size: 18px;
}

.heritage-info p {
  color: #666;
  margin-bottom: 10px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.heritage-meta {
  display: flex;
  gap: 15px;
  color: #999;
  font-size: 14px;
}

.event-card {
  margin-bottom: 20px;
  display: flex;
}

.event-date {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 15px;
  background-color: #f5f7fa;
  border-radius: 4px;
  margin-right: 15px;
}

.event-date .day {
  font-size: 24px;
  font-weight: bold;
  color: #409EFF;
}

.event-date .month {
  font-size: 14px;
  color: #666;
}

.event-content {
  flex: 1;
}

.event-content h3 {
  margin: 0 0 10px;
  font-size: 18px;
}

.event-content p {
  color: #666;
  margin-bottom: 10px;
}

.event-meta {
  display: flex;
  gap: 15px;
  color: #999;
  font-size: 14px;
}

.post-list {
  margin-bottom: 20px;
}

.post-item {
  display: flex;
  padding: 20px 0;
  border-bottom: 1px solid #eee;
}

.post-avatar {
  margin-right: 15px;
}

.post-content {
  flex: 1;
}

.post-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10px;
}

.post-author {
  font-weight: bold;
  color: #2c3e50;
}

.post-time {
  color: #999;
  font-size: 14px;
}

.post-title {
  margin: 0 0 10px;
  font-size: 18px;
}

.post-excerpt {
  color: #666;
  margin-bottom: 10px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.post-footer {
  display: flex;
  gap: 15px;
  color: #999;
  font-size: 14px;
}

.hot-topics {
  margin-bottom: 20px;
}

.topic-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.topic-list li {
  display: flex;
  justify-content: space-between;
  padding: 10px 0;
  border-bottom: 1px solid #eee;
}

.topic-list li:last-child {
  border-bottom: none;
}

.topic-title {
  color: #2c3e50;
}

.topic-count {
  color: #999;
  font-size: 14px;
}
</style> 