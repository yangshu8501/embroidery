<template>
  <div class="inheritor-list">
    <!-- 页面头部横幅：统一背景图+优化布局 -->
    <div class="inheritor-banner">
      <div class="banner-mask"></div> <!-- 柔光遮罩 -->
      <div class="container h-100">
        <div class="row h-100 align-items-center">
          <div class="col-lg-6 col-md-8 banner-content">
            <h1 class="banner-title">刺绣传承人名录</h1>
            <p class="banner-subtitle">匠心传承，守护文化之魂</p>
          </div>
          <div class="col-lg-6 col-md-8 offset-lg-0 offset-md-2 search-col">
            <div class="search-form">
              <el-input
                v-model="searchForm.keyword"
                placeholder="搜索传承人..."
                class="form-control-lg"
                @keyup.enter="handleSearch"
                size="large"
                prefix-icon="el-icon-search"
              >
                <template #append>
                  <el-button type="primary" @click="handleSearch">
                    搜索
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
        <div class="filter-container">
          <div class="filter-item">
            <div class="filter-icon">
              <el-icon><Location /></el-icon>
            </div>
            <el-select v-model="searchForm.region" placeholder="所有地区" @change="handleSearch" clearable>
              <el-option label="所有地区" value=""></el-option>
              <el-option label="华东地区" value="华东地区"></el-option>
              <el-option label="西南地区" value="西南地区"></el-option>
              <el-option label="中南地区" value="中南地区"></el-option>
            </el-select>
          </div>
          
          <div class="filter-item">
            <div class="filter-icon">
              <el-icon><Trophy /></el-icon>
            </div>
            <el-select v-model="searchForm.title" placeholder="所有级别" @change="handleSearch" clearable>
              <el-option label="所有级别" value=""></el-option>
              <el-option label="国家级传承人" value="国家级"></el-option>
              <el-option label="省级传承人" value="省级"></el-option>
              <el-option label="市级传承人" value="市级"></el-option>
            </el-select>
          </div>
          
          <div class="filter-item">
            <div class="filter-icon">
              <el-icon><Sort /></el-icon>
            </div>
            <el-select v-model="searchForm.sort" placeholder="排序方式" @change="handleSearch" clearable>
              <el-option label="最新加入" value="latest"></el-option>
              <el-option label="年龄排序" value="age"></el-option>
              <el-option label="姓名排序" value="name"></el-option>
            </el-select>
          </div>
        </div>
      </div>

      <!-- 传承人列表 -->
      <div v-if="inheritors.length > 0" class="inheritor-grid">
        <el-card 
          v-for="inheritor in inheritors" 
          :key="inheritor.id" 
          class="inheritor-card"
          :body-style="{ padding: '0' }"
          shadow="hover"
        >
          <!-- 卡片头部 -->
          <div class="card-header">
            <el-image
              :src="inheritor.avatar || '/images/default-avatar.jpg'"
              :alt="inheritor.name"
              class="inheritor-avatar"
              fit="cover"
              fallback-src="/images/default-avatar.jpg"
            ></el-image>
            <div class="header-content">
              <h3 class="inheritor-name">{{ inheritor.name }}</h3>
              <div class="inheritor-title">{{ inheritor.title }}传承人</div>
            </div>
          </div>
          
          <!-- 卡片标签区 -->
          <div class="card-tags">
            <el-tag size="small" effect="plain" type="info">
              <el-icon><Location /></el-icon> {{ inheritor.region }}
            </el-tag>
            <el-tag size="small" effect="plain" type="warning">
              <el-icon><Calendar /></el-icon> {{ inheritor.age }}岁
            </el-tag>
            <el-tag size="small" effect="plain" type="primary">
              <el-icon><Collection /></el-icon> {{ inheritor.heritageItem }}
            </el-tag>
          </div>
          
          <!-- 卡片内容 -->
          <div class="card-content">
            <el-collapse accordion>
              <el-collapse-item title="个人简介" name="1">
                <template #title>
                  <div class="collapse-title">
                    <el-icon><User /></el-icon>
                    <span>个人简介</span>
                  </div>
                </template>
                <div class="inheritor-description">{{ inheritor.description }}</div>
              </el-collapse-item>
              <el-collapse-item title="主要成就" name="2">
                <template #title>
                  <div class="collapse-title">
                    <el-icon><Trophy /></el-icon>
                    <span>主要成就</span>
                  </div>
                </template>
                <div class="inheritor-achievement">{{ inheritor.achievement }}</div>
              </el-collapse-item>
            </el-collapse>
          </div>
          
          <!-- 卡片底部 -->
          <div class="card-footer">
            <router-link :to="'/inheritor/' + inheritor.id">
              <el-button type="primary" round>
                <span>查看详情</span>
                <el-icon><ArrowRight /></el-icon>
              </el-button>
            </router-link>
          </div>
        </el-card>
      </div>
      <el-empty v-else description="暂无数据" :image-size="100"></el-empty>

      <!-- 分页控件 -->
      <div class="mt-4 mb-5 pagination-container" v-if="total > 0">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :total="total"
          :page-sizes="[12, 24, 36, 48]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        ></el-pagination>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'InheritorList',
  data() {
    return {
      inheritors: [],
      total: 0,
      currentPage: 1,
      pageSize: 12,
      regions: [], // 已内置，无需接口
      searchForm: {
        keyword: '',
        region: '',
        title: '',
        sort: 'latest'
      }
    }
  },
  created() {
    this.loadInheritors()
  },
  methods: {
    async loadInheritors() {
      try {
        const params = {
          page: this.currentPage,
          size: this.pageSize,
          ...this.searchForm
        }
        const response = await this.$http.get('/inheritors', { params })
        this.inheritors = response.data.data.inheritors
        this.total = response.data.data.total
      } catch (error) {
        this.$message.error('加载传承人列表失败')
      }
    },
    handleSearch() {
      this.currentPage = 1
      this.loadInheritors()
    },
    handleSizeChange(val) {
      this.pageSize = val
      this.loadInheritors()
    },
    handleCurrentChange(val) {
      this.currentPage = val
      this.loadInheritors()
    }
  }
}
</script>

<style scoped>
/* 全局样式 */
.inheritor-list {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  overflow-x: hidden;
}

/* 1. 横幅核心：替换为指定背景图 */
.inheritor-banner {
  background: url('/images/bj-cx1.png') no-repeat center center;
  background-size: contain;
  height: 500px;
  background-color: #f5f5f5; 
  position: relative;
  margin-bottom: 0;
}

/* 渐变遮罩：保证文字可读性 */
.inheritor-banner::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(to right, rgba(0, 0, 0, 0.55), rgba(0, 0, 0, 0.2));
  z-index: 1;
}


/* 柔光遮罩：让文字更清晰 */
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

/* 文字区域：左对齐+配色优化 */
.banner-content {
  padding-left: 10%;
  padding-top: 10%;
}

.banner-title {
  font-size: 3.5rem;
  font-weight: 900;
  margin-bottom: 1.5rem;
  color: #FFFAF0; /* 暖白色，和背景仙鹤呼应 */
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

.filter-container {
  display: flex;
  gap: 20px;
  justify-content: space-between;
  flex-wrap: wrap;
}

.filter-item {
  display: flex;
  align-items: center;
  flex: 1;
  min-width: 200px;
  transition: transform 0.3s ease;
  background: #f9fafb;
  padding: 12px 16px;
  border-radius: 12px;
}

.filter-item:hover {
  transform: translateY(-2px);
  background: #f0f7ff;
}

.filter-icon {
  margin-right: 12px;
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

.filter-item:hover .filter-icon {
  background: #409EFF;
  color: white;
}

/* 3. 传承人列表样式 */
.inheritor-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(340px, 1fr));
  gap: 25px;
  margin-bottom: 40px;
}

.inheritor-card {
  overflow: hidden;
  transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  height: 100%;
  border-radius: 16px;
  border: none;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.inheritor-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 24px rgba(0, 0, 0, 0.12);
}

.card-header {
  position: relative;
  padding: 24px;
  display: flex;
  align-items: center;
  gap: 16px;
  background: linear-gradient(135deg, #f0f7ff 0%, #ffffff 100%);
}

.inheritor-avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
  border: 3px solid white;
  transition: all 0.3s;
  background-color: #f8f9fa;
}

.inheritor-card:hover .inheritor-avatar {
  transform: scale(1.05);
  box-shadow: 0 5px 18px rgba(64, 158, 255, 0.2);
}

.header-content {
  flex: 1;
  min-width: 0;
}

.inheritor-name {
  font-size: 1.4rem;
  font-weight: 600;
  margin: 0 0 8px;
  color: #2c3e50;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.inheritor-title {
  display: inline-block;
  padding: 4px 12px;
  background-color: rgba(64, 158, 255, 0.1);
  color: #409EFF;
  border-radius: 20px;
  font-size: 0.9rem;
  font-weight: 500;
}

.card-tags {
  padding: 12px 20px;
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  border-bottom: 1px solid #f0f0f0;
}

.card-tags :deep(.el-tag) {
  display: flex;
  align-items: center;
  gap: 5px;
  padding: 0 10px;
  height: 28px;
  border-radius: 4px;
}

.card-content {
  padding: 0;
}

.card-content :deep(.el-collapse) {
  border: none;
}

.card-content :deep(.el-collapse-item__header) {
  padding: 0 20px;
  height: 48px;
  font-size: 1rem;
}

.card-content :deep(.el-collapse-item__content) {
  padding: 10px 20px 20px;
}

.collapse-title {
  display: flex;
  align-items: center;
  gap: 8px;
  font-weight: 600;
  color: #2c3e50;
}

.collapse-title .el-icon {
  margin-right: 8px;
  font-size: 16px;
  color: #409EFF;
}

.inheritor-description,
.inheritor-achievement {
  color: #606266;
  line-height: 1.7;
  font-size: 0.95rem;
}

.card-footer {
  padding: 20px;
  text-align: center;
  border-top: 1px solid #f0f0f0;
  background-color: #fafafa;
}

.card-footer :deep(.el-button--primary) {
  border-radius: 20px;
  padding: 8px 24px;
  transition: all 0.3s;
}

.card-footer :deep(.el-button:hover) {
  background-color: #66b1ff;
}

.card-footer :deep(.el-button:hover .el-icon) {
  transform: translateX(3px);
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
.pagination-container {
  display: flex;
  justify-content: center;
  margin-top: 40px !important;
}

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
  .inheritor-banner {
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
  .filter-container {
    gap: 15px;
  }
  .filter-item {
    min-width: 100%;
  }
  .inheritor-grid {
    grid-template-columns: 1fr;
  }
}
</style>