<template>
  <div class="inheritor-list">
    <!-- 页面头部横幅 -->
    <div class="inheritor-banner">
      <div class="container">
        <div class="row align-items-center">
          <div class="col-md-6">
            <h1 class="banner-title">非遗传承人名录</h1>
            <p class="banner-subtitle">匠心传承，守护文化之魂</p>
          </div>
          <div class="col-md-6">
            <div class="search-form">
              <div class="input-group">
                <el-input
                  v-model="searchForm.keyword"
                  placeholder="搜索传承人..."
                  class="form-control form-control-lg"
                  @keyup.enter="handleSearch"
                >
                  <template #append>
                    <el-button @click="handleSearch" slot="append" icon="el-icon-search">
                    </el-button>
                  </template>
                </el-input>
              </div>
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
            <el-select v-model="searchForm.region" placeholder="所有地区" @change="handleSearch">
              <el-option label="所有地区" value=""></el-option>
              <el-option
                v-for="region in regions"
                :key="region"
                :label="region"
                :value="region"
              ></el-option>
            </el-select>
          </div>
          
          <div class="filter-item">
            <div class="filter-icon">
              <el-icon><Trophy /></el-icon>
            </div>
            <el-select v-model="searchForm.title" placeholder="所有级别" @change="handleSearch">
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
            <el-select v-model="searchForm.sort" placeholder="排序方式" @change="handleSearch">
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
              :src="inheritor.avatar || '/static/images/default-avatar.jpg'"
              :alt="inheritor.name"
              class="inheritor-avatar"
              fit="cover"
            ></el-image>
            <div class="header-content">
              <h3 class="inheritor-name">{{ inheritor.name }}</h3>
              <div class="inheritor-title">{{ inheritor.title }}</div>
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
      <el-empty v-else description="暂无数据"></el-empty>

      <!-- 分页控件 -->
      <div class="mt-4 mb-5" v-if="total > 0">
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
      regions: [], // 将从后端获取
      searchForm: {
        keyword: '',
        region: '',
        title: '',
        sort: 'latest'
      }
    }
  },
  created() {
    this.loadRegions()
    this.loadInheritors()
  },
  methods: {
    async loadRegions() {
      try {
        const response = await this.$http.get('/regions')
        this.regions = response.data.data.regions
      } catch (error) {
        this.$message.error('加载地区列表失败')
      }
    },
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
.inheritor-banner {
  background: linear-gradient(rgba(0, 0, 0, 0.7), rgba(0, 0, 0, 0.7)), url('/static/images/banner-bg.jpg');
  background-size: cover;
  background-position: center;
  padding: 80px 0;
  color: white;
  margin-bottom: 40px;
  position: relative;
  overflow: hidden;
}

.inheritor-banner::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: radial-gradient(circle at center, rgba(64, 158, 255, 0.2) 0%, rgba(0, 0, 0, 0) 70%);
}

.banner-title {
  font-size: 3rem;
  font-weight: 800;
  margin-bottom: 1.5rem;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
  position: relative;
}

.banner-subtitle {
  font-size: 1.3rem;
  opacity: 0.95;
  font-weight: 300;
  position: relative;
}

.search-form {
  position: relative;
  max-width: 600px;
  margin: 0 auto;
}

.search-form :deep(.el-input__wrapper) {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 4px;
  background: rgba(255, 255, 255, 0.95);
}

.search-form :deep(.el-input__inner) {
  height: 48px;
  font-size: 1.1rem;
}

.search-form :deep(.el-input-group__append) {
  padding: 0;
}

.search-form :deep(.el-button) {
  height: 48px;
  width: 60px;
  font-size: 1.2rem;
  border: none;
}

.filter-section {
  margin-bottom: 40px;
  background: #fff;
  border-radius: 16px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.06);
  padding: 20px;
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
}

.filter-item:hover {
  transform: translateY(-2px);
}

.filter-icon {
  margin-right: 12px;
  width: 40px;
  height: 40px;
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

.inheritor-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 25px;
  margin-bottom: 40px;
}

.inheritor-card {
  overflow: hidden;
  transition: all 0.3s;
  height: 100%;
}

.inheritor-card:hover {
  transform: translateY(-5px);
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
}

.card-tags :deep(.el-tag i) {
  font-size: 0.8rem;
}

.card-tags :deep(.el-icon) {
  margin-right: 4px;
  font-size: 14px;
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

.button-icon {
  margin-left: 8px;
  transition: transform 0.3s;
}

.card-footer :deep(.el-button:hover .button-icon) {
  transform: translateX(3px);
}

.card-footer :deep(.el-button .el-icon) {
  margin-left: 4px;
  transition: transform 0.3s;
}

.card-footer :deep(.el-button:hover .el-icon) {
  transform: translateX(3px);
}

:deep(.el-select) {
  flex: 1;
  min-width: 0;
}

:deep(.el-select .el-input__wrapper) {
  box-shadow: none !important;
  border: 1px solid #e0e5ed;
  border-radius: 8px;
  transition: all 0.3s ease;
}

:deep(.el-select .el-input__wrapper:hover) {
  border-color: #a3d0ff;
}

:deep(.el-select .el-input__wrapper.is-focus) {
  border-color: #409EFF;
  box-shadow: 0 0 0 1px #409EFF inset !important;
}

:deep(.el-pagination) {
  justify-content: center;
  margin-top: 40px;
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
</style> 