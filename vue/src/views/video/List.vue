<template>
  <div class="video-list-container">
    <!-- 页面头部横幅：统一背景图+优化布局 -->
    <div class="video-banner">
      <div class="banner-mask"></div> <!-- 柔光遮罩 -->
      <div class="container h-100">
        <div class="row h-100 align-items-center">
          <div class="col-lg-6 col-md-8 banner-content">
            <h1 class="banner-title">刺绣教学视频</h1>
            <p class="banner-subtitle">技艺传承，在线学习</p>
          </div>
          <div class="col-lg-6 col-md-8 offset-lg-0 offset-md-2 search-col">
            <div class="search-form">
              <el-input
                v-model="searchForm.keyword"
                placeholder="搜索视频..."
                clearable
                @keyup.enter="handleSearch"
                size="large"
                prefix-icon="el-icon-search"
              >
                <template #append>
                  <el-button type="primary" @click="handleSearch">
                    搜索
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
                :src="video.coverImage || '/images/video-default.jpg'"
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
                <span class="views">
                  <el-icon><View /></el-icon>
                  {{ video.viewCount }}
                </span>
                <span class="likes">
                  <el-icon><Star /></el-icon>
                  {{ video.likeCount }}
                </span>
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
/* 全局样式 */
.video-list-container {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  overflow-x: hidden;
}

/* 1. 横幅核心：替换为指定背景图 */
.video-banner {
  background: url('/images/bj-cx3.png') no-repeat center center;
  background-size: contain;
  height: 500px;
  color: white;
  position: relative;
  margin-bottom: 40px;
}

/* 柔光遮罩：保证文字可读性 */
.banner-mask {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(to right, rgba(20, 20, 20, 0.55), rgba(50, 50, 50, 0.3));
  z-index: 1;
}

/* 容器垂直居中 */
.container.h-100 {
  height: 100%;
  position: relative;
  z-index: 2;
}

.row.h-100 {
  height: 100%;
  align-items: center;
}

/* 文字区域样式 */
.banner-content {
  padding-left: 10%;
  padding-top: 10%;
}

.banner-title {
  font-size: 3.5rem;
  font-weight: 900;
  margin-bottom: 1.5rem;
  color: #FFFAF0; /* 暖白色，和背景呼应 */
  text-shadow: 0 2px 6px rgba(0, 0, 0, 0.4);
  letter-spacing: 2px;
  position: relative;
  padding-bottom: 15px;
}

/* 标题装饰线 */
.banner-title::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 60px;
  height: 4px;
  background: #409EFF;
  border-radius: 2px;
}

.banner-subtitle {
  font-size: 1.5rem;
  font-weight: 500;
  color: #E0F7FF; /* 浅灰蓝，增加层次感 */
  text-shadow: 0 1px 3px rgba(0, 0, 0, 0.4);
}

/* 搜索框区域 */
.search-col {
  margin-top: 160px;
}

.search-form {
  max-width: 800px;
  margin: -75px auto 40px;
  padding: 0 20px;
  position: relative;
  z-index: 3;
}

.search-form :deep(.el-input__wrapper) {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 4px;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 10px;
  height: 50px;
}

.search-form :deep(.el-input__inner) {
  font-size: 1.1rem;
}

.search-form :deep(.el-button--primary) {
  border-radius: 8px;
  height: 42px;
  margin-right: 4px;
}

/* 2. 筛选区域样式 */
.filter-section {
  background: #ffffff;
  border-radius: 16px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.06);
  padding: 24px;
}

.filter-card {
  display: flex;
  align-items: center;
  gap: 12px;
  background: #f9fafb;
  padding: 12px 16px;
  border-radius: 12px;
  transition: transform 0.3s ease;
}

.filter-card:hover {
  transform: translateY(-2px);
  background: #f0f7ff;
}

.filter-icon {
  width: 44px;
  height: 44px;
  border-radius: 10px;
  background: #f0f7ff;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #409EFF;
  font-size: 1.1rem;
  transition: all 0.3s ease;
  flex-shrink: 0;
}

.filter-card:hover .filter-icon {
  background: #409EFF;
  color: white;
}

/* 3. 视频卡片样式 */
.video-card {
  margin-bottom: 20px;
  transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  border-radius: 16px;
  overflow: hidden;
  border: none;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.video-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 24px rgba(0, 0, 0, 0.12);
}

.video-thumbnail {
  position: relative;
  padding-top: 56.25%; /* 16:9 比例 */
  overflow: hidden;
  border-radius: 8px;
  background-color: #f8f9fa; /* 给图片周围加浅灰色背景，避免留白突兀 */
}

.video-thumbnail .el-image {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  object-fit: contain; /* 关键：改为 contain，完整展示图片，不裁剪 */
  object-position: center center; /* 让图片在容器里居中显示 */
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
  background: #409EFF;
  color: white;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 0.8rem;
}

.video-info {
  padding: 15px;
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

/* 4. 下拉框样式 */
:deep(.el-select) {
  flex: 1;
  min-width: 0;
}

:deep(.el-select .el-input__wrapper) {
  box-shadow: none !important;
  border: 1px solid #e0e5ed;
  border-radius: 8px;
  transition: all 0.3s ease;
  height: 44px;
}

:deep(.el-select .el-input__wrapper:hover) {
  border-color: #a3d0ff;
}

:deep(.el-select .el-input__wrapper.is-focus) {
  border-color: #409EFF;
  box-shadow: 0 0 0 1px #409EFF inset !important;
}

/* 5. 分页样式 */
:deep(.el-pagination) {
  justify-content: center;
}

:deep(.el-pagination .el-pagination__total) {
  font-size: 1rem;
}

:deep(.el-pagination .el-pagination__sizes .el-input .el-input__wrapper) {
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

:deep(.el-pagination .btn-prev),
:deep(.el-pagination .btn-next) {
  background: #f8f9fb;
  border-radius: 8px;
  padding: 0 12px;
}

:deep(.el-pagination .el-pager li) {
  background: #f8f9fb;
  border-radius: 8px;
  margin: 0 4px;
  font-weight: 500;
  min-width: 36px;
}

:deep(.el-pagination .el-pager li.active) {
  background: #409EFF;
  color: white;
}

/* 6. 响应式适配 */
@media (max-width: 768px) {
  .video-banner {
    height: 400px;
  }
  .banner-title {
    font-size: 2.5rem;
  }
  .banner-subtitle {
    font-size: 1.2rem;
  }
  .search-col {
    margin-top: 30px;
    padding: 0 15px;
  }
  .filter-card {
    min-width: 100%;
  }
}
</style>