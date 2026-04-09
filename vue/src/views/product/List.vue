<template>
  <div class="product-list-container">
    <!-- 横幅 -->
    <div class="product-banner">
      <div class="banner-mask"></div>
      <div class="container h-100">
        <div class="row h-100 align-items-center">
          <div class="col-lg-8 col-md-10 banner-content">
            <h1 class="banner-title">刺绣文创产品</h1>
            <p class="banner-subtitle">传统匠心，现代创新</p>
            <p class="banner-desc">
              集传统技艺之大成，融现代审美于一体，让刺绣文化走进日常生活
            </p>
          </div>
        </div>
      </div>
    </div>

    <!-- 搜索框独立 -->
    <div class="search-container">
      <el-input
        v-model="searchForm.keyword"
        placeholder="搜索产品、类别、地区..."
        clearable
        @keyup.enter="handleSearch"
        size="large"
      >
        <template #append>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
        </template>
      </el-input>
    </div>

    <!-- 发布按钮（只有继承人 aaa 能看见） -->
    <div class="publish-btn-wrapper" 
        v-if="$store.state.user.username === 'aaa'">
      <el-button type="primary" 
                size="medium" 
                @click="$router.push('/product/publish')"
                class="publish-btn">
        <el-icon><Plus /></el-icon>
        我要发布产品
      </el-button>
    </div>

    <div class="container mt-4">
      <!-- 筛选区域 -->
      <div class="filter-section mb-5">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :lg="8" v-for="(item, index) in filterCols" :key="index">
            <div class="filter-card">
              <div class="filter-icon">
                <el-icon :icon-style="item.iconStyle">{{ item.icon }}</el-icon>
              </div>
              <el-select
                v-model="searchForm[item.model]"
                :placeholder="item.placeholder"
                clearable
                @change="handleSearch"
                class="w-100"
              >
                <el-option
                  v-for="option in item.options"
                  :key="option.value"
                  :label="option.label"
                  :value="option.value"
                ></el-option>
              </el-select>
            </div>
          </el-col>
        </el-row>
      </div>

      <!-- 产品列表 -->
      <el-row :gutter="20" class="product-grid">
        <el-col :xs="24" :sm="12" :lg="8" v-for="product in products" :key="product.id">
          <el-card class="product-card" shadow="hover">
            <div class="product-image-wrapper">
              <el-image
                :src="product.coverImage || '/images/product-default.jpg'"
                :alt="product.name"
                fit="cover"
                class="product-image"
              >
                <template #error>
                  <div class="image-slot">
                    <el-icon><Picture /></el-icon>
                    <p>暂无图片</p>
                  </div>
                </template>
              </el-image>
              <div class="product-category-badge">{{ product.category }}</div>
            </div>
            <div class="product-content">
              <h3 class="product-name" :title="product.name">{{ product.name }}</h3>
              
              <div class="product-tags">
                <el-tag size="small" effect="plain" type="info">
                  <el-icon><Location /></el-icon>
                  {{ product.region }}
                </el-tag>
                <el-tag size="small" effect="plain" type="success">
                  <el-icon><Collection /></el-icon>
                  {{ product.heritageItem }}
                </el-tag>
              </div>
              
              <p class="product-desc" :title="product.description">
                {{ product.description }}
              </p>
              
              <div class="product-footer">
                <div class="price">
                  <span class="currency">¥</span>
                  <span class="amount">{{ formatPrice(product.price) }}</span>
                </div>
                <el-button type="primary" round @click="goToDetail(product.id)">
                  查看详情
                </el-button>

                <!-- ✅ 传承人删除自己产品的按钮 -->
                <el-button 
                  type="danger" 
                  round 
                  size="small"
                  v-if="$store.state.user.username === 'aaa' && product.userId === currentUserId"
                  @click="deleteProduct(product.id)">
                  删除
                </el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
      
      <!-- 空状态 -->
      <div class="empty-state" v-if="products.length === 0">
        <el-empty description="暂无产品数据" image="https://img.icons8.com/fluency/96/000000/no-data.png"></el-empty>
      </div>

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
      currentUserId: null, // ✅ 登录用户ID
      searchForm: {
        keyword: '',
        category: '',
        region: '',
        sort: 'latest'
      },
      filterCols: [
        { icon: 'Collection', iconStyle: 'color: #409EFF', model: 'category', options: [] },
        { icon: 'Location', iconStyle: 'color: #e6a23c', model: 'region', options: [] },
        { icon: 'Sort', iconStyle: 'color: #67c23a', model: 'sort', options: [
          { label: '最新上架', value: 'latest' },
          { label: '价格从低到高', value: 'price-asc' },
          { label: '价格从高到低', value: 'price-desc' },
          { label: '销量优先', value: 'sales' }
        ]}
      ]
    }
  },
  created() {
    this.getCurrentUser()
    this.loadProducts()
  },
  methods: {
    // ✅ 获取当前登录用户ID
    getCurrentUser() {
      const user = this.$store.state.user
      if (user) {
        this.currentUserId = user.id
      }
    },

    async loadProducts() {
      try {
        const response = await this.$http.get('/products', {
          params: { page: this.currentPage, size: this.pageSize, ...this.searchForm }
        })
        this.products = response.data.data.products
        this.categories = response.data.data.categories
        this.regions = response.data.data.regions
        this.total = response.data.total
        this.filterCols[0].options = this.categories.map(cat => ({ label: cat, value: cat }))
        this.filterCols[1].options = this.regions.map(reg => ({ label: reg, value: reg }))
      } catch (error) {
        this.$message.error('加载产品列表失败')
      }
    },

    // ✅ 删除产品
    async deleteProduct(id) {
      this.$confirm('确定要删除该产品吗？删除后无法恢复', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        await this.$http.delete('/product/' + id)
        this.$message.success('删除成功')
        this.loadProducts()
      }).catch(() => {
        this.$message.info('已取消')
      })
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
.publish-btn-wrapper {
  text-align: right;
  margin: -1px 20px 20px 0; 
}
.publish-btn {
  background: linear-gradient(135deg, #d4a373 0%, #b08968 100%);
  border: none;
  border-radius: 20px;
  color: #fff;
  padding: 8px 18px;
  font-weight: 500;
  box-shadow: 0 4px 12px rgba(212, 163, 115, 0.3);
}
.publish-btn:hover {
  background: linear-gradient(135deg, #c19a6b 0%, #9c7c5e 100%);
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(212, 163, 115, 0.4);
}

.product-list-container {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
}

.product-banner {
  background: url('/images/bj-cx2.png') no-repeat center center;
  background-size: contain;
  background-color: #f5f5f5;
  min-height: 500px;
  height: auto;
  position: relative;
  margin-bottom: 0;
}

.banner-mask {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(to right, rgba(20, 20, 20, 0.55), rgba(50, 50, 50, 0.3));
  z-index: 1;
}

.banner-content {
  position: absolute;
  top: 50%;
  left: 12%;
  transform: translateY(-50%);
  z-index: 2;
}

.banner-title {
  font-size: 3.5rem;
  font-weight: 900;
  margin-bottom: 15px;
  color: #FFFAF0; 
  text-shadow: 0 2px 6px rgba(0, 0, 0, 0.4);
  letter-spacing: 2px;
  position: relative;
  padding-bottom: 15px;
}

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
  margin-bottom: 1rem;
  color: #E0F7FF;
  text-shadow: 0 1px 3px rgba(0, 0, 0, 0.4);
}

.banner-desc {
  font-size: 1.1rem;
  line-height: 1.8;
  color: #F0F2F5;
  text-shadow: 0 1px 2px rgba(0, 0, 0, 0.3);
  max-width: 600px;
}

.search-container {
  max-width: 800px;
  margin: -75px auto 40px;
  padding: 0 20px;
  position: relative;
  z-index: 3;
}

.filter-section {
  background: #ffffff;
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.08);
}

.filter-card {
  display: flex;
  align-items: center;
  gap: 12px;
  background: #f9fafb;
  padding: 12px 16px;
  border-radius: 12px;
  transition: all 0.3s ease;
}

.filter-card:hover {
  background: #f0f7ff;
  box-shadow: 0 2px 8px rgba(64, 158, 255, 0.1);
}

.filter-icon {
  width: 44px;
  height: 44px;
  border-radius: 10px;
  background: #f0f7ff;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s ease;
}

.filter-card:hover .filter-icon {
  background: #409EFF;
  color: white;
}

.product-grid {
  margin-bottom: 40px;
}

.product-card {
  margin-bottom: 24px;
  transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  border-radius: 16px;
  overflow: hidden;
  border: none;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.product-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 24px rgba(0, 0, 0, 0.12);
}

.product-image-wrapper {
  position: relative;
  padding-top: 100%;
  overflow: hidden;
  border-radius: 12px;
  background-color: #f8f9fa;
}

.product-image {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  object-fit: contain; 
  transition: transform 0.5s ease;
}

.product-card:hover .product-image {
  transform: scale(1.08);
}

.product-category-badge {
  position: absolute;
  top: 12px;
  right: 12px;
  background: #409EFF;
  color: white;
  padding: 4px 12px;
  border-radius: 20px;
  font-size: 0.75rem;
  font-weight: 500;
}

.product-content {
  padding: 16px;
}

.product-name {
  margin: 0 0 12px;
  font-size: 1.1rem;
  font-weight: 600;
  color: #1f2937;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  line-height: 1.4;
}

.product-tags {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
}

.product-desc {
  color: #6b7280;
  font-size: 0.9rem;
  margin-bottom: 16px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  line-height: 1.5;
}

.product-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.price {
  color: #f56c6c;
  font-size: 1.4rem;
  font-weight: 700;
}

.price .currency {
  font-size: 1rem;
  margin-right: 2px;
}

.empty-state {
  padding: 60px 20px;
  text-align: center;
}

.pagination-container {
  margin-top: 40px;
  display: flex;
  justify-content: center;
}

:deep(.el-card__body) {
  padding: 0;
}

:deep(.el-input__wrapper) {
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
  border-radius: 10px;
  height: 50px;
  background-color: #ffffff;
}

:deep(.el-button--primary) {
  background-color: #409EFF;
  border-color: #409EFF;
  border-radius: 8px;
}
</style>