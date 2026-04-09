<template>
  <div class="heritage-list">
    <div class="page-header">
      <h1>刺绣文化</h1>
      <el-input
        v-model="searchQuery"
        placeholder="搜索刺绣文化"
        prefix-icon="el-icon-search"
        clearable
        @clear="handleSearch"
        @keyup.enter.native="handleSearch"
      >
      </el-input>
    </div>

    <!-- 四大刺绣 + 分类导航 整体布局（宽度与针法一致） -->
    <div class="top-container">
      <!-- 左侧：四大刺绣 -->
      <div class="left-embroidery">
        <div class="four-embroidery-module">
          <h2 class="embroidery-title">四大刺绣 · 中国刺绣瑰宝</h2>
          <div class="embroidery-cards">
            <!-- 第一行：苏绣 -->
            <el-card class="embroidery-card">
              <div slot="header" class="embroidery-card-header">
                <span>苏绣 · 江苏苏州</span>
              </div>
              <div class="embroidery-content">
                <p><strong>历史渊源：</strong>起源于春秋时期，距今已有2000余年历史，宋代日趋成熟，清代步入鼎盛，被誉为“东方艺术明珠”。</p>
                <p><strong>艺术特色：</strong>针法精细雅致，题材以山水花鸟为主，讲究平、齐、细、密、匀、顺，气质温婉典雅。</p>
                <p><strong>代表针法：</strong>平针、回针、抢针</p>
              </div>
            </el-card>

            <!-- 第一行：湘绣 -->
            <el-card class="embroidery-card">
              <div slot="header" class="embroidery-card-header">
                <span>湘绣 · 湖南长沙</span>
              </div>
              <div class="embroidery-content">
                <p><strong>历史渊源：</strong>起源于楚汉刺绣，拥有2000多年传承，清代形成独立体系，以写实传神闻名中外。</p>
                <p><strong>艺术特色：</strong>针法刚劲有力，擅长狮虎猛兽，色彩浓烈明快，兼具写实与写意，质感强烈、气势磅礴。</p>
                <p><strong>代表针法：</strong>打籽针、乱针绣、回针</p>
              </div>
            </el-card>

            <!-- 第二行：粤绣 -->
            <el-card class="embroidery-card">
              <div slot="header" class="embroidery-card-header">
                <span>粤绣 · 广东广州</span>
              </div>
              <div class="embroidery-content">
                <p><strong>历史渊源：</strong>始于唐代，兴盛于明清，分为广绣与潮绣，是中国最早走向海外的刺绣流派之一。</p>
                <p><strong>艺术特色：</strong>针法繁复华丽，擅长龙凤博古，多用金线勾勒，色彩富丽堂皇，装饰性极强、雍容大气。</p>
                <p><strong>代表针法：</strong>盘金绣、抢针、平针</p>
              </div>
            </el-card>

            <!-- 第二行：蜀绣 -->
            <el-card class="embroidery-card">
              <div slot="header" class="embroidery-card-header">
                <span>蜀绣 · 四川成都</span>
              </div>
              <div class="embroidery-content">
                <p><strong>历史渊源：</strong>始于商周，成熟于汉代，晋代被誉为“蜀中之宝”，是中国最古老的刺绣工艺之一。</p>
                <p><strong>艺术特色：</strong>针法严谨平齐，题材以芙蓉、熊猫为代表，色彩明快清秀，实用与艺术完美融合。</p>
                <p><strong>代表针法：</strong>平针、回针、打籽针</p>
              </div>
            </el-card>
          </div>
        </div>
      </div>

      <!-- 右侧：分类导航 -->
      <div class="right-category">
        <el-card class="category-card">
          <div slot="header">
            <span>分类导航</span>
          </div>
          <el-menu
            :default-active="activeCategory"
            @select="handleCategorySelect"
            text-color="#b72424"     
            active-text-color="#d32f2f"
          >
            <el-menu-item index="">全部</el-menu-item>
            <el-menu-item
              v-for="category in categories"
              :key="category.value"
              :index="category.value"
            >
              {{ category.label }}
            </el-menu-item>
          </el-menu>
        </el-card>
      </div>
    </div>

    <!-- ===================== 刺绣针法模块 ===================== -->
    <div class="stitch-module">
      <h2 class="stitch-title">刺绣针法・传统工艺精粹</h2>
      <div class="stitch-grid">
        <el-card v-for="stitch in stitchList" :key="stitch.id" class="stitch-card">
          <div class="stitch-header">
            <span class="stitch-id">针法 #{{ stitch.id }}</span>
            <el-tag :type="stitch.difficultyLevel === '初级' ? 'success' : 
                          stitch.difficultyLevel === '中级' ? 'warning' : 'danger'">
              {{ stitch.difficultyLevel }}
            </el-tag>
          </div>
          <h3 class="stitch-name">{{ stitch.name }}</h3>
          <div class="stitch-info">
            <p><strong>针法描述：</strong>{{ stitch.description }}</p>
            <p><strong>操作要点：</strong>{{ stitch.operationPoints }}</p>
          </div>
        </el-card>
      </div>
    </div>
    <!-- ===================== 刺绣针法模块结束 ===================== -->

    <el-row :gutter="20">
      <el-col :span="18">
        <!-- 刺绣文化列表 -->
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
                <el-button type="text" @click="handleLike(item)">
                  <i :class="['el-icon-star-off', { 'text-danger': item.liked }]"></i>
                  {{ item.liked ? '已收藏' : '收藏' }}
                </el-button>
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
            :current-page="currentPage"
            @current-change="handlePageChange"
          >
          </el-pagination>
        </div>
      </el-col>

      <el-col :span="6">
        <!-- 侧边栏 -->
        <el-card class="sidebar-card">
          <div slot="header">
            <span>热门刺绣</span>
          </div>
          <ul class="hot-list">
            <li v-for="item in hotHeritage" :key="item.id">
              <router-link :to="'/heritage/' + item.id">
                <span class="item-title">{{ item.name }}</span>
                <span class="item-count">{{ item.viewCount }}</span>
              </router-link>
            </li>
          </ul>
        </el-card>

        <el-card class="sidebar-card">
          <div slot="header">
            <span>刺绣地图</span>
          </div>
          <div class="map-container">
            <img src="https://p1.ssl.qhimgs1.com/t04e9648f571be7ac1.jpg" alt="刺绣地图">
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
        { value: '苏绣（江苏苏州）', label: '苏绣（江苏苏州）' },
        { value: '湘绣（湖南长沙）', label: '湘绣（湖南长沙）' },
        { value: '粤绣（广东广州）', label: '粤绣（广东广州）' },
        { value: '蜀绣（四川成都）', label: '蜀绣（四川成都）' }
      ],
      searchQuery: '',
      activeCategory: '',
      currentPage: 1,
      pageSize: 12,
      total: 0,
      stitchList: [
        {
          id: 1,
          name: '平针',
          description: '最基础的刺绣针法，线条平直均匀，是所有针法的基础',
          operationPoints: '针脚长短一致，走线平行排列，力度均匀',
          difficultyLevel: '初级'
        },
        {
          id: 2,
          name: '回针',
          description: '线条连贯紧实，适合勾勒轮廓和文字',
          operationPoints: '向后退针，向前进针，形成连续不断的线条',
          difficultyLevel: '初级'
        },
        {
          id: 3,
          name: '打籽针',
          description: '形成颗粒状凸起，适合点缀花蕊、眼睛等细节',
          operationPoints: '线绕针两圈，垂直刺入布料，形成圆润籽点',
          difficultyLevel: '中级'
        },
        {
          id: 4,
          name: '抢针',
          description: '分层刺绣，层次丰富，适合表现花瓣、叶片的渐变质感',
          operationPoints: '由外向内分层运针，层层相叠，色彩过渡自然',
          difficultyLevel: '中级'
        },
        {
          id: 5,
          name: '盘金绣',
          description: '用金线盘绕成型，富丽堂皇，是粤绣经典针法',
          operationPoints: '金线固定成型，辅线定点固定，线条流畅不松散',
          difficultyLevel: '高级'
        },
        {
          id: 6,
          name: '乱针绣',
          description: '长短交错、方向不一，模拟油画笔触，立体感极强',
          operationPoints: '针脚杂乱有序，分层叠加，注重光影和色彩层次',
          difficultyLevel: '高级'
        }
      ]
    }
  },
  created() {
    this.loadHeritageList()
    this.loadHotHeritage()
  },
  methods: {
    handlePageChange(val) {
      this.currentPage = val
      this.loadHeritageList()
    },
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
        this.$message.error('加载刺绣文化列表失败')
      }
    },
    async loadHotHeritage() {
      try {
        const response = await this.$http.get('/heritage/hot')
        this.hotHeritage = response.data.data
      } catch (error) {
        this.$message.error('加载热门刺绣失败')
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
      switch (category) {
        case '苏绣（江苏苏州）':
          this.$router.push('/heritage/suzhou')
          break
        case '湘绣（湖南长沙）':
          this.$router.push('/heritage/xiang')
          break
        case '粤绣（广东广州）':
          this.$router.push('/heritage/yue')
          break
        case '蜀绣（四川成都）':
          this.$router.push('/heritage/shu')
          break
        default:
          this.activeCategory = category
          this.currentPage = 1
          this.loadHeritageList()
      }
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

/* 顶部布局：四大刺绣 + 分类导航 */
.top-container {
  display: flex;
  gap: 20px;
  max-width: 1200px;
  margin: 0 auto 30px;
  align-items: stretch;
}
.left-embroidery {
  flex: 1;
}
.right-category {
  width: 220px;
  display: flex;
}

/* 四大刺绣红色背景样式 + 两行两列布局 */
.four-embroidery-module {
  padding: 20px;
  background: #fdf2f2;
  border-radius: 8px;
  border: 1px solid #f8d7d7;
  height: 100%;
}
.embroidery-title {
  font-size: 20px;
  color: #c93737;
  margin: 0 0 20px 0;
  padding-bottom: 10px;
  border-bottom: 2px solid #e8e8e8;
  text-align: center;
}
/* 核心布局：两行两列 */
.embroidery-cards {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}
.embroidery-card {
  width: 100%;
  transition: transform 0.3s ease;
}
.embroidery-card:hover {
  transform: translateY(-5px);
}
.embroidery-card-header {
  font-weight: bold;
  color: #d32f2f;
  text-align: center;
}
.embroidery-content {
  padding: 10px;
  color: #666;
  line-height: 1.7;
  font-size: 14px;
}
.embroidery-content p {
  margin: 6px 0;
}

/* 分类导航红色主题样式（强化醒目版） */
.category-card {
  background: #fdf2f2 !important;
  border: 1px solid #f8d7d7 !important;
  height: 100% !important;
  width: 100%;
  display: flex;
  flex-direction: column;
}
.category-card .el-card__header {
  background: #fde5e5 !important;
  border-bottom: 1px solid #f8d7d7 !important;
  color: #c93737;
  font-weight: bold;
  font-size: 16px;
  text-align: center;
}

/* 👇 关键：深层样式 + 高对比醒目字体 👇 */
::v-deep .category-card .el-menu {
  background: transparent !important;
  flex: 1;
  font-size: 15px !important;
}
/* 默认项：加粗 + 深红色 */
::v-deep .category-card .el-menu-item {
  color: #b72424 !important;
  font-weight: 600 !important;
  font-size: 15px !important;
  height: 46px;
  line-height: 46px;
  transition: all 0.2s;
}
/* 激活项：更亮红 + 加粗 + 背景加深 */
::v-deep .category-card .el-menu-item.is-active {
  background: #f6c4c4 !important;
  color: #d32f2f !important;
  font-weight: 700 !important;
  border-left: 3px solid #d32f2f !important;
}
/* 鼠标悬浮：高亮 + 轻微放大 */
::v-deep .category-card .el-menu-item:hover {
  background: #fce5e5 !important;
  color: #e53935 !important;
  transform: translateX(2px);
}

/* 刺绣针法模块样式 */
.stitch-module {
  margin: 0 0 40px 0;
  padding: 20px;
  background: #fdfbf6;
  border-radius: 8px;
  border: 1px solid #f2e6d8;
}
.stitch-title {
  font-size: 20px;
  color: orange;
  margin: 0 0 20px 0;
  padding-bottom: 10px;
  border-bottom: 2px solid #e8e8e8;
  text-align: center;
}
.stitch-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}
.stitch-card {
  transition: all 0.3s;
  border-left: 4px solid #f2c94d;
}
.stitch-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}
.stitch-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}
.stitch-id {
  font-size: 12px;
  color: #999;
}
.stitch-name {
  font-size: 16px;
  font-weight: bold;
  color: #2c3e50;
  margin: 0 0 10px 0;
}
.stitch-info p {
  margin: 8px 0;
  font-size: 14px;
  line-height: 1.5;
  color: #666;
}
.stitch-info strong {
  color: #d48806;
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
  color: #f56c6c;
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
  color: #409eff;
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