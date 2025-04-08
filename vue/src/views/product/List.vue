<template>
  <div class="product-list-container">
    <!-- 页面头部横幅 -->
    <div class="product-banner">
      <div class="container">
        <div class="row align-items-center">
          <div class="col-md-6">
            <h1 class="banner-title">非遗文创产品</h1>
            <p class="banner-subtitle">传统匠心，现代创新</p>
          </div>
          <div class="col-md-6">
            <div class="search-form">
              <el-input
                v-model="searchForm.keyword"
                placeholder="搜索产品..."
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
                <el-icon><Location /></el-icon>
              </div>
              <el-select
                v-model="searchForm.region"
                placeholder="所有地区"
                clearable
                @change="handleSearch"
              >
                <el-option
                  v-for="reg in regions"
                  :key="reg"
                  :label="reg"
                  :value="reg"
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
                <el-option label="最新上架" value="latest"></el-option>
                <el-option label="价格从低到高" value="price-asc"></el-option>
                <el-option label="价格从高到低" value="price-desc"></el-option>
                <el-option label="销量优先" value="sales"></el-option>
              </el-select>
            </div>
          </el-col>
        </el-row>
      </div>

      <!-- 产品列表 -->
      <el-row :gutter="20" v-if="products.length > 0">
        <el-col :xs="24" :sm="12" :lg="8" v-for="product in products" :key="product.id">
          <el-card class="product-card" shadow="hover">
            <div class="product-image">
              <el-image
                :src="product.coverImage || '/static/images/product-default.jpg'"
                :alt="product.name"
                fit="cover"
              >
                <template #error>
                  <div class="image-slot">
                    <el-icon><Picture /></el-icon>
                  </div>
                </template>
              </el-image>
              <div class="product-category">{{ product.category }}</div>
            </div>
            <div class="product-info">
              <h3 class="product-name">{{ product.name }}</h3>
              <div class="product-meta">
                <el-tag size="small" effect="plain" type="info">
                  <el-icon><Location /></el-icon>
                  {{ product.region }}
                </el-tag>
                <el-tag size="small" effect="plain" type="warning">
                  <el-icon><Collection /></el-icon>
                  {{ product.heritageItem }}
                </el-tag>
              </div>
              <p class="product-desc">{{ product.description }}</p>
              <div class="product-footer">
                <div class="price">
                  <span class="currency">¥</span>
                  <span class="amount">{{ formatPrice(product.price) }}</span>
                </div>
                <el-button type="primary" round @click="goToDetail(product.id)">
                  <span>查看详情</span>
                  <el-icon><ArrowRight /></el-icon>
                </el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
      <el-empty v-else description="暂无产品数据"></el-empty>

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
  name: 'ProductList',
  data() {
    return {
      products: [],
      categories: [],
      regions: [],
      total: 0,
      currentPage: 1,
      pageSize: 12,
      searchForm: {
        keyword: '',
        category: '',
        region: '',
        sort: 'latest'
      }
    }
  },
  created() {
    this.loadProducts()
  },
  methods: {
    async loadProducts() {
      try {
        const params = {
          page: this.currentPage,
          size: this.pageSize,
          ...this.searchForm
        }
        const response = await this.$http.get('/products', { params })
        this.products = response.data.data.products
        this.categories = response.data.data.categories
        this.regions = response.data.data.regions
        this.total = response.data.total
      } catch (error) {
        console.error('加载产品列表失败:', error)
        this.$message.error('加载产品列表失败')
      }
    },
    handleSearch() {
      this.currentPage = 1
      this.loadProducts()
    },
    handleSizeChange(val) {
      this.pageSize = val
      this.loadProducts()
    },
    handleCurrentChange(val) {
      this.currentPage = val
      this.loadProducts()
    },
    goToDetail(id) {
      this.$router.push(`/product/${id}`)
    },
    formatPrice(price) {
      return Number(price).toFixed(2)
    }
  }
}
</script>

<style scoped>
.product-banner {
  background: linear-gradient(rgba(0, 0, 0, 0.7), rgba(0, 0, 0, 0.7)), url('/static/images/product-banner.jpg');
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

.product-card {
  margin-bottom: 20px;
  transition: all 0.3s;
}

.product-card:hover {
  transform: translateY(-5px);
}

.product-image {
  position: relative;
  padding-top: 75%; /* 4:3 比例 */
  overflow: hidden;
  border-radius: 8px;
}

.product-image .el-image {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
}

.product-category {
  position: absolute;
  top: 10px;
  right: 10px;
  background: rgba(64, 158, 255, 0.9);
  color: white;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 0.8rem;
}

.product-info {
  padding: 15px 0;
}

.product-name {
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

.product-meta {
  display: flex;
  gap: 8px;
  margin-bottom: 10px;
}

.product-desc {
  color: #606266;
  font-size: 0.9rem;
  margin-bottom: 15px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.product-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.price {
  color: #f56c6c;
  font-size: 1.2rem;
  font-weight: 600;
}

.price .currency {
  font-size: 0.9rem;
  margin-right: 2px;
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