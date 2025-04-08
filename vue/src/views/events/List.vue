<template>
  <div class="events-list">
    <div class="page-header">
      <h1>活动资讯</h1>
      <el-input
        v-model="searchQuery"
        placeholder="搜索活动..."
        prefix-icon="el-icon-search"
        clearable
        @clear="handleSearch"
        @keyup.enter.native="handleSearch">
      </el-input>
    </div>

    <el-row :gutter="20">
      <el-col :span="18">
        <!-- 筛选区域 -->
        <div class="filter-section">
          <el-row :gutter="20">
            <el-col :span="8">
              <el-select v-model="category" placeholder="所有类别" @change="handleFilter">
                <el-option label="所有类别" value=""></el-option>
                <el-option
                  v-for="cat in categories"
                  :key="cat"
                  :label="cat"
                  :value="cat">
                </el-option>
              </el-select>
            </el-col>
            <el-col :span="8">
              <el-select v-model="status" placeholder="所有状态" @change="handleFilter">
                <el-option label="所有状态" value=""></el-option>
                <el-option value="0" label="未开始"></el-option>
                <el-option value="1" label="进行中"></el-option>
                <el-option value="2" label="已结束"></el-option>
                <el-option value="3" label="已取消"></el-option>
              </el-select>
            </el-col>
            <el-col :span="8">
              <el-select v-model="sort" placeholder="排序方式" @change="handleFilter">
                <el-option value="latest" label="最新发布"></el-option>
                <el-option value="startTime" label="开始时间"></el-option>
                <el-option value="popular" label="参与人数"></el-option>
              </el-select>
            </el-col>
          </el-row>
        </div>

        <!-- 活动列表 -->
        <div class="events-grid">
          <el-card v-for="activity in activities" :key="activity.id" class="event-card">
            <div class="event-image">
              <img :src="activity.coverImage || '/static/images/activity-default.jpg'" :alt="activity.title">
              <div class="event-status" :class="getStatusClass(activity.status)">
                {{ getStatusText(activity.status) }}
              </div>
              <div class="event-category">{{ activity.category }}</div>
            </div>
            <div class="event-info">
              <h3 class="event-title">{{ activity.title }}</h3>
              <p class="event-desc">{{ activity.description }}</p>
              <div class="event-meta">
                <span><i class="el-icon-time"></i> {{ formatTime(activity.startTime) }}</span>
                <span><i class="el-icon-location"></i> {{ activity.location }}</span>
                <span><i class="el-icon-user"></i> {{ activity.currentParticipants }}/{{ activity.maxParticipants }}</span>
              </div>
              <div class="event-footer">
                <el-button 
                  type="primary" 
                  @click="$router.push('/activities/' + activity.id)">
                  了解详情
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
            <span>活动通知</span>
          </div>
          <div class="announcement">
            <p>欢迎参加非遗活动！</p>
            <ul>
              <li>1.活动只允许报名未开始的</li>
              <li>2.如遇不可抗力因素导致活动无法正常进行,活动组织方将提前通知并协商调整方案</li>
              <li>3.一切解释权归举办方所有</li>
            </ul>
            <p>请遵守活动规则，共建和谐环境。</p>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import moment from 'moment'

export default {
  name: 'EventsList',
  data() {
    return {
      activities: [],
      categories: [],
      searchQuery: '',
      category: '',
      status: '',
      sort: 'latest',
      currentPage: 1,
      pageSize: 9,
      total: 0,
      currentDate: new Date()
    }
  },
  created() {
    this.loadCategories()
    this.loadActivities()
  },
  methods: {
    async loadCategories() {
      try {
        const response = await this.$http.get('/activities/categories')
        this.categories = response.data.data.categories
        console.log(this.categories);
        
      } catch (error) {
        this.$message.error('加载活动类别失败')
      }
    },
    async loadActivities() {
      try {
        const response = await this.$http.get('/activities', {
          params: {
            page: this.currentPage,
            keyword: this.searchQuery,
            category: this.category,
            status:  this.status.toString(),
            sort: this.sort
          }
        })
        this.activities = response.data.data.activities
        this.total = response.data.data.totalElements
      } catch (error) {
        this.$message.error('加载活动列表失败')
      }
    },
    handleSearch() {
      this.currentPage = 1
      this.loadActivities()
    },
    handleFilter() {
      this.currentPage = 1
      this.loadActivities()
    },
    handlePageChange(page) {
      this.currentPage = page
      this.loadActivities()
    },
    formatTime(time) {
      return moment(time).format('MM-DD HH:mm')
    },
    getStatusText(status) {
      const statusMap = {
        0: '未开始',
        1: '进行中',
        2: '已结束',
        3: '已取消'
      }
      return statusMap[status] || '未知状态'
    },
    getStatusClass(status) {
      const statusMap = {
        0: 'upcoming',
        1: 'ongoing',
        2: 'ended',
        3: 'cancelled'
      }
      return statusMap[status] || ''
    },
    hasEventOnDate(date) {
      return this.activities.some(activity => {
        const eventDate = moment(activity.startTime).format('YYYY-MM-DD')
        return eventDate === moment(date).format('YYYY-MM-DD')
      })
    }
  }
}
</script>

<style scoped>
.events-list {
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

.filter-section {
  margin-bottom: 20px;
}

.filter-section .el-select {
  width: 100%;
}

.events-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.event-card {
  transition: transform 0.3s;
}

.event-card:hover {
  transform: translateY(-5px);
}

.event-image {
  position: relative;
  height: 200px;
  overflow: hidden;
}

.event-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.event-status {
  position: absolute;
  top: 10px;
  right: 10px;
  padding: 4px 8px;
  border-radius: 4px;
  color: #fff;
  font-size: 12px;
}

.event-category {
  position: absolute;
  top: 10px;
  left: 10px;
  padding: 4px 8px;
  border-radius: 4px;
  background-color: rgba(255, 255, 255, 0.9);
  color: #333;
  font-size: 12px;
}

.event-status.upcoming {
  background-color: #409EFF;
}

.event-status.ongoing {
  background-color: #67C23A;
}

.event-status.ended {
  background-color: #909399;
}

.event-status.cancelled {
  background-color: #F56C6C;
}

.event-info {
  padding: 15px;
}

.event-title {
  margin: 0 0 10px;
  font-size: 18px;
  color: #2c3e50;
}

.event-desc {
  color: #666;
  margin-bottom: 10px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.event-meta {
  display: flex;
  flex-direction: column;
  gap: 5px;
  margin-bottom: 15px;
  color: #666;
  font-size: 14px;
}

.event-footer {
  display: flex;
  justify-content: flex-end;
  border-top: 1px solid #eee;
  padding-top: 15px;
}

.pagination {
  text-align: center;
  margin-top: 20px;
}

.sidebar-card {
  margin-bottom: 20px;
}

.calendar-cell {
  position: relative;
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.event-dot {
  width: 6px;
  height: 6px;
  background-color: #409EFF;
  border-radius: 50%;
  margin-top: 4px;
}
</style> 