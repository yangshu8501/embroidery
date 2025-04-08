<template>
  <div class="heritage-list">
    <div class="page-header">
      <h1>非遗文化</h1>
      <el-input
        v-model="searchQuery"
        placeholder="搜索非遗文化"
        prefix-icon="el-icon-search"
        clearable
        @clear="handleSearch"
        @keyup.enter.native="handleSearch">
      </el-input>
    </div>

    <el-row :gutter="20">
      <el-col :span="18">
        <!-- 非遗文化列表 -->
        <div class="heritage-grid">
          <el-card v-for="item in heritageList" :key="item.id" class="heritage-card">
            <img :src="item.coverImage" class="heritage-image">
            <div class="heritage-info">
              <h3 class="heritage-title">{{ item.name }}</h3>
              <p class="heritage-desc">{{ item.description }}</p>
              <div class="heritage-meta">
                <el-tag size="small" type="success">{{ item.category }}</el-tag>
                <span><i class="el-icon-view"></i> {{ item.viewCount }}</span>
                <span><i class="el-icon-star-off"></i> {{ item.likeCount }}</span>
              </div>
              <div class="heritage-footer">
                <!-- <el-button type="text" @click="handleLike(item)">
                  <i :class="['el-icon-star-off', { 'text-danger': item.liked }]"></i>
                  {{ item.liked ? '已收藏' : '收藏' }}
                </el-button> -->
                <el-button type="text" @click="$router.push('/heritage/' + item.id)">
                  查看详情
                </el-button>
              </div>
            </div>
          </el-card>
        </div>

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
      </el-col>

      <el-col :span="6">
        <!-- 侧边栏 -->
        <el-card class="sidebar-card">
          <div slot="header">
            <span>分类导航</span>
          </div>
          <el-menu
            :default-active="activeCategory"
            @select="handleCategorySelect">
            <el-menu-item index="">全部</el-menu-item>
            <el-menu-item
              v-for="category in categories"
              :key="category.value"
              :index="category.value">
              {{ category.label }}
            </el-menu-item>
          </el-menu>
        </el-card>

        <!-- <el-card class="sidebar-card">
          <div slot="header">
            <span>热门非遗</span>
          </div>
          <ul class="hot-list">
            <li v-for="item in hotHeritage" :key="item.id">
              <router-link :to="'/heritage/' + item.id">
                <span class="item-title">{{ item.name }}</span>
                <span class="item-count">{{ item.viewCount }}</span>
              </router-link>
            </li>
          </ul>
        </el-card> -->

        <el-card class="sidebar-card">
          <div slot="header">
            <span>非遗地图</span>
          </div>
          <div class="map-container">
            <img src="/images/heritage-map.jpg" alt="非遗地图">
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: 'HeritageList',
  data() {
    return {
      heritageList: [],
      hotHeritage: [],
      categories: [
        { value: '传统技艺', label: '传统技艺' },
        { value: '传统美术', label: '传统美术' },
        { value: '传统戏剧', label: '传统戏剧' },
        { value: '民俗文化', label: '民俗文化' },
        { value: '传统音乐', label: '传统音乐' },
        { value: '传统体育', label: '传统体育' }
      ],
      searchQuery: '',
      activeCategory: '',
      currentPage: 1,
      pageSize: 12,
      total: 0
    }
  },
  created() {
    this.loadHeritageList()
    // this.loadHotHeritage()
  },
  methods: {
    async loadHeritageList() {
      try {
        const response = await this.$http.get('/heritage', {
          params: {
            page: this.currentPage,
            size: this.pageSize,
            category: this.activeCategory,
            keyword: this.searchQuery
          }
        })
        this.heritageList = response.data.data.items
        this.total = response.data.data.total
      } catch (error) {
        this.$message.error('加载非遗文化列表失败')
      }
    },
    async loadHotHeritage() {
      try {
        const response = await this.$http.get('/heritage/hot')
        this.hotHeritage = response.data.data
      } catch (error) {
        this.$message.error('加载热门非遗失败')
      }
    },
    async handleLike(item) {
      try {
        const response = await this.$http.post('/heritage/likes', {
          heritageId: item.id
        })
        if (response.data.code === 200) {
          item.liked = response.data.data.liked
          item.likeCount = response.data.data.count
        }
      } catch (error) {
        this.$message.error('操作失败')
      }
    },
    handleSearch() {
      this.currentPage = 1
      this.loadHeritageList()
    },
    handleCategorySelect(category) {
      this.activeCategory = category
      this.currentPage = 1
      this.loadHeritageList()
    },
    handlePageChange(page) {
      this.currentPage = page
      this.loadHeritageList()
    }
  }
}
</script>

<style scoped>
.heritage-list {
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

.page-header .el-input {
  width: 300px;
}

.heritage-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.heritage-card {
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

.heritage-title {
  margin: 0 0 10px;
  font-size: 18px;
  color: #2c3e50;
}

.heritage-desc {
  color: #666;
  margin-bottom: 10px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.heritage-meta {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
  color: #999;
  font-size: 14px;
}

.heritage-footer {
  display: flex;
  justify-content: space-between;
  border-top: 1px solid #eee;
  padding-top: 10px;
}

.text-danger {
  color: #F56C6C;
}

.pagination {
  text-align: center;
  margin-top: 20px;
}

.sidebar-card {
  margin-bottom: 20px;
}

.hot-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.hot-list li {
  margin-bottom: 10px;
}

.hot-list a {
  display: flex;
  justify-content: space-between;
  color: #2c3e50;
  text-decoration: none;
}

.hot-list a:hover {
  color: #409EFF;
}

.item-count {
  color: #999;
  font-size: 14px;
}

.map-container {
  text-align: center;
}

.map-container img {
  max-width: 100%;
  border-radius: 4px;
}
</style> 