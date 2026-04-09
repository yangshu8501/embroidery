<template>
  <div class="video-detail-container">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/videos' }">教学视频</el-breadcrumb-item>
      <el-breadcrumb-item>{{ video.title }}</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="container mt-4">
      <el-row :gutter="20">
        <!-- 视频播放区域 -->
        <el-col :lg="16">
          <el-card class="video-player-card" shadow="hover">
            <video
              class="video-player"
              controls
              :src="video.videoUrl"
              :poster="video.coverImage"
              @error="handleVideoError"
            >
              您的浏览器不支持 HTML5 视频播放
            </video>
          </el-card>

          <!-- 视频信息 -->
          <el-card class="video-info-card mt-4" shadow="hover">
            <template #header>
              <h1 class="video-title">{{ video.title }}</h1>
            </template>
            <div class="video-meta">
              <el-tag size="small" effect="plain" type="info">
                <el-icon><View /></el-icon>
                {{ video.viewCount }} 次观看
              </el-tag>
              <el-tag size="small" effect="plain" type="warning">
                <el-icon><Star /></el-icon>
                {{ video.likeCount }} 次点赞
              </el-tag>
              <el-tag size="small" effect="plain" type="success">
                <el-icon><Timer /></el-icon>
                {{ formatDuration(video.duration) }}
              </el-tag>
              <el-tag size="small" effect="plain" type="info">
                <el-icon><Calendar /></el-icon>
                {{ formatDate(video.createTime) }}
              </el-tag>
            </div>
            <div class="video-description mt-4">
              {{ video.description }}
            </div>
          </el-card>
        </el-col>

        <!-- 右侧信息 -->
        <el-col :lg="8">
          <!-- 传承人信息 -->
          <el-card class="inheritor-info-card" shadow="hover">
            <template #header>
              <div class="card-header">
                <h3>传承人信息</h3>
              </div>
            </template>
            <div class="inheritor-info">
              <div class="info-item">
                <el-icon><User /></el-icon>
                <span>{{ video.inheritor }}</span>
              </div>
              <div class="info-item">
                <el-icon><Collection /></el-icon>
                <span>{{ video.heritageItem }}</span>
              </div>
              <div class="info-item">
                <el-icon><Collection /></el-icon>
                <span>{{ video.category }}</span>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>

export default {
  name: 'VideoDetail',
  data() {
    return {
      video: {
        id: null,
        title: '',
        description: '',
        videoUrl: '',
        coverImage: '',
        duration: 0,
        viewCount: 0,
        likeCount: 0,
        createTime: '',
        inheritor: '',
        heritageItem: '',
        category: ''
      }
    }
  },
  created() {
    this.loadVideoDetail()
  },
  methods: {
    // 新增：视频加载失败提示
    handleVideoError() {
      this.$message.error('视频加载失败，请检查 public/videos 文件夹中是否有对应视频文件')
    },
    async loadVideoDetail() {
      try {
        const videoId = this.$route.params.id
        const response = await this.$http.get(`/videos/${videoId}`)
        this.video = response.data.data
      } catch (error) {
        console.error('加载视频详情失败:', error)
        this.$message.error('加载视频详情失败')
      }
    },
    formatDuration(seconds) {
      const minutes = Math.floor(seconds / 60)
      const remainingSeconds = seconds % 60
      return `${minutes.toString().padStart(2, '0')}:${remainingSeconds.toString().padStart(2, '0')}`
    },
    formatDate(dateString) {
      const date = new Date(dateString)
      return date.toLocaleDateString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
      })
    }
  }
}
</script>

<style scoped>
.video-detail-container {
  padding: 20px;
}

.breadcrumb {
  margin-bottom: 20px;
}

.video-player-card {
  margin-bottom: 20px;
}

.video-player {
  width: 100%;
  aspect-ratio: 16/9;
  background: #000;
  border-radius: 8px;
}

.video-info-card {
  margin-bottom: 20px;
}

.video-title {
  margin: 0;
  font-size: 1.5rem;
  font-weight: 600;
  color: #303133;
}

.video-meta {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
  margin-bottom: 15px;
}

.video-description {
  color: #606266;
  line-height: 1.6;
  font-size: 1rem;
}

.inheritor-info-card {
  margin-bottom: 20px;
}

.inheritor-info {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.info-item {
  display: flex;
  align-items: center;
  gap: 10px;
  color: #606266;
  font-size: 1rem;
}

.info-item .el-icon {
  color: #409EFF;
  font-size: 1.2rem;
}

:deep(.el-card__header) {
  padding: 15px 20px;
  border-bottom: 1px solid #ebeef5;
}

:deep(.el-card__body) {
  padding: 20px;
}

:deep(.el-tag) {
  display: flex;
  align-items: center;
  gap: 4px;
}

:deep(.el-tag .el-icon) {
  margin-right: 4px;
}

:deep(.el-breadcrumb) {
  font-size: 1rem;
}

:deep(.el-breadcrumb__item:last-child .el-breadcrumb__inner) {
  color: #409EFF;
}
</style> 