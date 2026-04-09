<template>
  <div class="product-detail-container">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/products' }">刺绣产品</el-breadcrumb-item>
      <el-breadcrumb-item>{{ product.name }}</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="container mt-4">
      <el-row :gutter="20">
        <!-- 左侧产品图片 -->
        <el-col :lg="12">
          <el-card class="product-gallery-card" shadow="hover">
            <div class="main-image">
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
            </div>
            <div class="image-thumbnails mt-3" v-if="productImages.length > 0">
              <el-row :gutter="10">
                <el-col :span="6" v-for="(image, index) in productImages" :key="index">
                  <el-image
                    :src="image"
                    class="thumbnail"
                    :alt="product.name"
                    fit="cover"
                    @click="handleThumbnailClick(image)"
                  ></el-image>
                </el-col>
              </el-row>
            </div>
          </el-card>
        </el-col>

        <!-- 右侧产品信息 -->
        <el-col :lg="12">
          <el-card class="product-info-card" shadow="hover">
            <template #header>
              <h1 class="product-title">{{ product.name }}</h1>
            </template>
            <div class="product-meta">
              <el-tag size="small" effect="plain" type="info">
                <el-icon><Collection /></el-icon>
                {{ product.category }}
              </el-tag>
              <el-tag size="small" effect="plain" type="warning">
                <el-icon><Location /></el-icon>
                {{ product.region }}
              </el-tag>
              <el-tag size="small" effect="plain" type="success">
                <el-icon><Collection /></el-icon>
                {{ product.heritageItem }}
              </el-tag>
            </div>

            <div class="price-section">
              <div class="current-price">
                <span class="currency">¥</span>
                <span class="amount">{{ formatPrice(product.price) }}</span>
              </div>
              <div class="sales-info">
                <el-tag size="small" effect="plain" type="info">
                  <el-icon><Box /></el-icon>
                  库存: {{ product.stock }}
                </el-tag>
                <el-tag size="small" effect="plain" type="warning">
                  <el-icon><TrendCharts /></el-icon>
                  销量: {{ product.sales }}
                </el-tag>
              </div>
            </div>

            <div class="product-description">
              <h3>产品描述</h3>
              <p>{{ product.description }}</p>
            </div>

            <div class="craftsmanship">
              <h3>材料工艺</h3>
              <p>{{ product.materials }}</p>
            </div>

            <div class="inheritor-info">
              <h3>制作传承人</h3>
              <div class="inheritor-card">
                <el-icon><User /></el-icon>
                <span>{{ product.inheritor }}</span>
              </div>
            </div>
            <el-button type="primary" round @click="add(product.id)">
                  <span>购买</span>
                </el-button>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ProductDetail',
  data() {
    return {
      product: {
        id: null,
        name: '',
        description: '',
        coverImage: '',
        images: '',
        price: 0,
        stock: 0,
        sales: 0,
        category: '',
        region: '',
        heritageItem: '',
        materials: '',
        inheritor: ''
      }
    }
  },
  computed: {
    productImages() {
      return this.product.images ? this.product.images.split(',') : []
    }
  },
  created() {
    this.loadProductDetail()
  },
  methods: {
    async loadProductDetail() {
      try {
        const productId = this.$route.params.id
        const response = await this.$http.get(`/products/${productId}`)
        this.product = response.data.data
      } catch (error) {
        console.error('加载产品详情失败:', error)
        this.$message.error('加载产品详情失败')
      }
    },
    async add() {
      try {
        const productId = this.$route.params.id
        const response = await this.$http.post(`/product/order/add`,this.product)
        if (response.data.code === 200) {
          this.$message.success('购买成功')
        }
      
      } catch (error) {
        console.error('购买失败:', error)
        this.$message.error('购买失败')
      }
    },
    handleThumbnailClick(image) {
      this.product.coverImage = image
    },
    formatPrice(price) {
      return Number(price).toFixed(2)
    }
  }
}
</script>

<style scoped>
.product-detail-container {
  padding: 20px;
}

.breadcrumb {
  margin-bottom: 20px;
}

.product-gallery-card {
  margin-bottom: 20px;
}

.main-image {
  width: 100%;
  aspect-ratio: 1;
  overflow: hidden;
  border-radius: 8px;
}

.main-image .el-image {
  width: 100%;
  height: 100%;
}

.image-thumbnails {
  margin-top: 15px;
}

.thumbnail {
  width: 100%;
  aspect-ratio: 1;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
}

.thumbnail:hover {
  transform: scale(1.05);
}

.product-info-card {
  margin-bottom: 20px;
}

.product-title {
  margin: 0;
  font-size: 1.8rem;
  font-weight: 600;
  color: #303133;
}

.product-meta {
  display: flex;
  gap: 10px;
  margin: 15px 0;
}

.price-section {
  margin: 20px 0;
  padding: 15px;
  background: #f8f9fa;
  border-radius: 8px;
}

.current-price {
  color: #f56c6c;
  font-size: 1.8rem;
  font-weight: 600;
  margin-bottom: 10px;
}

.current-price .currency {
  font-size: 1rem;
  margin-right: 2px;
}

.sales-info {
  display: flex;
  gap: 15px;
}

.product-description,
.craftsmanship {
  margin: 20px 0;
}

.product-description h3,
.craftsmanship h3 {
  font-size: 1.2rem;
  color: #303133;
  margin-bottom: 10px;
}

.product-description p,
.craftsmanship p {
  color: #606266;
  line-height: 1.6;
}

.inheritor-info {
  margin-top: 20px;
}

.inheritor-info h3 {
  font-size: 1.2rem;
  color: #303133;
  margin-bottom: 10px;
}

.inheritor-card {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px;
  background: #f8f9fa;
  border-radius: 8px;
  color: #606266;
}

.inheritor-card .el-icon {
  font-size: 1.5rem;
  color: #409EFF;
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