<template>
  <div class="video-list-container">
    <!-- 页面头部横幅 -->
    <div class="video-banner">
      <div class="container">
        <div class="row align-items-center">
          <div class="col-md-6">
            <h1 class="banner-title">非遗教学视频</h1>
            <p class="banner-subtitle">技艺传承，在线学习</p>
          </div>
          <div class="col-md-6">
            <div class="search-form">
              <el-input
                v-model="searchForm.keyword"
                placeholder="搜索视频..."
                clearable
                @keyup.enter="handleSearch"
              >
                <template #append>
                  <el-button @click="handleSearch">
                    <el-icon><Search /></el-icon>
                  </el-button>
                </template>
              </el-input>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="container mt-4">
      <!-- 筛选区域 -->
      <div class="filter-section mb-4">
        <el-row :gutter="20">
          <el-col :span="8">
            <div class="filter-card">
              <div class="filter-icon">
                <el-icon><Collection /></el-icon>
              </div>
              <el-select
                v-model="searchForm.category"
                placeholder="所有类别"
                clearable
                @change="handleSearch"
              >
                <el-option
                  v-for="cat in categories"
                  :key="cat"
                  :label="cat"
                  :value="cat"
                ></el-option>
              </el-select>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="filter-card">
              <div class="filter-icon">
                <el-icon><Sort /></el-icon>
              </div>
              <el-select
                v-model="searchForm.sort"
                placeholder="排序方式"
                @change="handleSearch"
              >
                <el-option label="最新发布" value="latest"></el-option>
                <el-option label="观看最多" value="views"></el-option>
                <el-option label="点赞最多" value="likes"></el-option>
              </el-select>
            </div>
          </el-col>
        </el-row>
      </div>

      <!-- 视频列表 -->
      <el-row :gutter="20" v-if="videos.length > 0">
        <el-col :xs="24" :sm="12" :lg="8" v-for="video in videos" :key="video.id">
          <el-card class="video-card" shadow="hover">
            <div class="video-thumbnail">
              <el-image
                :src="video.coverImage || '/static/images/video-default.jpg'"
                :alt="video.title"
                fit="cover"
              >
                <template #error>
                  <div class="image-slot">
                    <el-icon><Picture /></el-icon>
                  </div>
                </template>
              </el-image>
              <div class="video-duration">{{ formatDuration(video.duration) }}</div>
              <div class="video-category">{{ video.category }}</div>
            </div>
            <div class="video-info">
              <h3 class="video-title">{{ video.title }}</h3>
              <div class="video-meta">
                <el-tag size="small" effect="plain" type="info">
                  <el-icon><Collection /></el-icon>
                  {{ video.heritageItem }}
                </el-tag>
                <el-tag size="small" effect="plain" type="warning">
                  <el-icon><User /></el-icon>
                  {{ video.inheritor }}
                </el-tag>
              </div>
              <p class="video-desc">{{ video.description }}</p>
              <div class="video-stats">
                <!-- <span class="views">
                  <el-icon><View /></el-icon>
                  {{ video.viewCount }}
                </span>
                <span class="likes">
                  <el-icon><Star /></el-icon>
                  {{ video.likeCount }}
                </span> -->
                <el-button type="primary" round @click="goToDetail(video.id)">
                  <span>观看视频</span>
                  <el-icon><VideoPlay /></el-icon>
                </el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
      <el-empty v-else description="暂无视频数据"></el-empty>

      <!-- 分页控件 -->
      <div class="pagination-container" v-if="total > 0">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :total="total"
          :page-sizes="[12, 24, 36]"
          layout="total, sizes, prev, pager, next"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        ></el-pagination>
      </div>
    </div>
  </div>
</template>

<script>

export default {
  name: 'VideoList',
  data() {
    return {
      videos: [],
      categories: [],
      total: 0,
      currentPage: 1,
      pageSize: 12,
      searchForm: {
        keyword: '',
        category: '',
        sort: 'latest'
      }
    }
  },
  created() {
    this.loadVideos()
  },
  methods: {
  
    async loadVideos() {
      try {
        const params = {
          page: this.currentPage,
          size: this.pageSize,
          ...this.searchForm
        }
        const response = await this.$http.get('/videos', { params })
        this.videos = response.data.data.videos
        this.categories = response.data.data.categories
        this.total = response.data.total
      } catch (error) {
        console.error('加载视频列表失败:', error)
        this.$message.error('加载视频列表失败')
      }
    },
    handleSearch() {
      this.currentPage = 1
      this.loadVideos()
    },
    handleSizeChange(val) {
      this.pageSize = val
      this.loadVideos()
    },
    handleCurrentChange(val) {
      this.currentPage = val
      this.loadVideos()
    },
    goToDetail(id) {
      this.$router.push(`/video/${id}`)
    },
    formatDuration(seconds) {
      const minutes = Math.floor(seconds / 60)
      const remainingSeconds = seconds % 60
      return `${minutes.toString().padStart(2, '0')}:${remainingSeconds.toString().padStart(2, '0')}`
    }
  }
}
</script>

<style scoped>
.video-banner {
  background: linear-gradient(rgba(0, 0, 0, 0.7), rgba(0, 0, 0, 0.7)), url('/static/images/video-banner.jpg');
  background-size: cover;
  background-position: center;
  padding: 80px 0;
  color: white;
  margin-bottom: 40px;
}

.banner-title {
  font-size: 3rem;
  font-weight: 800;
  margin-bottom: 1.5rem;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
}

.banner-subtitle {
  font-size: 1.3rem;
  opacity: 0.95;
  font-weight: 300;
}

.search-form {
  max-width: 600px;
  margin: 0 auto;
}

.filter-section {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.filter-card {
  display: flex;
  align-items: center;
  gap: 10px;
}

.filter-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  background: #f0f7ff;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #409EFF;
}

.video-card {
  margin-bottom: 20px;
  transition: all 0.3s;
}

.video-card:hover {
  transform: translateY(-5px);
}

.video-thumbnail {
  position: relative;
  padding-top: 56.25%; /* 16:9 比例 */
  overflow: hidden;
  border-radius: 8px;
}

.video-thumbnail .el-image {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
}

.video-duration {
  position: absolute;
  bottom: 10px;
  right: 10px;
  background: rgba(0, 0, 0, 0.7);
  color: white;
  padding: 2px 6px;
  border-radius: 4px;
  font-size: 0.8rem;
}

.video-category {
  position: absolute;
  top: 10px;
  right: 10px;
  background: rgba(64, 158, 255, 0.9);
  color: white;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 0.8rem;
}

.video-info {
  padding: 15px 0;
}

.video-title {
  margin: 0 0 10px;
  font-size: 1.1rem;
  font-weight: 600;
  color: #303133;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.video-meta {
  display: flex;
  gap: 8px;
  margin-bottom: 10px;
}

.video-desc {
  color: #606266;
  font-size: 0.9rem;
  margin-bottom: 15px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.video-stats {
  display: flex;
  align-items: center;
  gap: 15px;
  color: #909399;
  font-size: 0.9rem;
}

.video-stats span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.pagination-container {
  margin-top: 40px;
  display: flex;
  justify-content: center;
}

:deep(.el-card__body) {
  padding: 15px;
}

:deep(.el-select) {
  flex: 1;
}

:deep(.el-input__wrapper) {
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

:deep(.el-button .el-icon) {
  margin-left: 4px;
}

:deep(.el-tag) {
  display: flex;
  align-items: center;
  gap: 4px;
}

:deep(.el-tag .el-icon) {
  margin-right: 4px;
}
</style> 