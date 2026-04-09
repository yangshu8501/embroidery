<template>
  <div class="activity-detail">
    <div class="breadcrumb-container">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/events' }">文化活动</el-breadcrumb-item>
        <el-breadcrumb-item>{{ activity.title }}</el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <el-row :gutter="20" class="mt-4">
      <el-col :span="16">
        <div class="activity-cover-card">
          <img :src="activity.coverImage || '/static/images/activity-default.jpg'" 
               :alt="activity.title" 
               class="activity-cover-img">
          <div class="activity-status-badge" :class="getStatusClass(activity.status)">
            {{ getStatusText(activity.status) }}
          </div>
          <el-button
            type="danger"
            icon="el-icon-delete"
            size="small"
            round
            class="delete-btn"
            @click="deleteActivity"
          >
            删除活动
          </el-button>
        </div>

        <el-card class="activity-detail-card">
          <h1 class="activity-title">{{ activity.title }}</h1>
          <div class="activity-meta">
            <div class="meta-item">
              <i class="el-icon-date"></i>
              <span>开始时间：</span>
              <span>{{ formatTime(activity.startTime) }}</span>
            </div>
            <div class="meta-item">
              <i class="el-icon-time"></i>
              <span>结束时间：</span>
              <span>{{ formatTime(activity.endTime) }}</span>
            </div>
            <div class="meta-item">
              <i class="el-icon-location"></i>
              <span>活动地点：</span>
              <span>{{ activity.location }}</span>
            </div>
            <div class="meta-item">
              <i class="el-icon-user"></i>
              <span>参与人数：</span>
              <span>{{ activity.currentParticipants }}/{{ activity.maxParticipants }}</span>
            </div>
            <div class="meta-item">
              <i class="el-icon-collection-tag"></i>
              <span>活动类别：</span>
              <span>{{ activity.category }}</span>
            </div>
          </div>

          <div class="activity-description">
            <h4>活动介绍</h4>
            <p>{{ activity.description }}</p>
          </div>
        </el-card>
      </el-col>

      <el-col :span="8">
        <el-card class="signup-card">
          <div slot="header">
            <span>报名参与</span>
          </div>
          <div class="signup-info">
            <div class="info-item">
              <i class="el-icon-office-building"></i>
              <span>主办方：</span>
              <span>{{ activity.organizer }}</span>
            </div>
            <div class="info-item">
              <i class="el-icon-phone"></i>
              <span>联系方式：</span>
              <span>{{ activity.contact }}</span>
            </div>
            <div class="info-item">
              <i class="el-icon-user-solid"></i>
              <span>剩余名额：</span>
              <span>{{ activity.maxParticipants - activity.currentParticipants }}</span>
            </div>
          </div>
          <div class="signup-action">
            <el-button 
              type="primary" 
              size="large" 
              :disabled="!canJoin" 
              @click="handleJoin"
              style="width: 100%">
              立即报名
            </el-button>
            <div v-if="activity.status !== 0" class="signup-notice">
              活动已开始或已结束
            </div>
            <div v-if="activity.currentParticipants >= activity.maxParticipants" class="signup-notice">
              名额已满
            </div>
          </div>
        </el-card>

        <el-card class="notice-card">
          <div slot="header">
            <span>温馨提示</span>
          </div>
          <ul class="notice-list">
            <li>请准时参加活动</li>
            <li>请携带相关证件</li>
            <li>现场遵守秩序</li>
            <li>保管好随身物品</li>
          </ul>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import moment from 'moment'

export default {
  name: 'EventDetail',
  data() {
    return {
      activity: {
        id: '',
        title: '',
        description: '',
        coverImage: '',
        startTime: '',
        endTime: '',
        location: '',
        category: '',
        status: 0,
        organizer: '',
        contact: '',
        currentParticipants: 0,
        maxParticipants: 0
      }
    }
  },
  computed: {
    canJoin() {
      return this.activity.status === 0 && 
             this.activity.currentParticipants < this.activity.maxParticipants
    }
  },
  created() {
    this.loadActivityDetail()
  },
  methods: {
    async loadActivityDetail() {
      try {
        const response = await this.$http.get(`/activities/${this.$route.params.id}`)
        this.activity = response.data.data
      } catch (error) {
        this.$message.error('加载活动详情失败')
      }
    },

    // ✅ 核心修复：去掉手动的 /api，避免重复拼接
    async deleteActivity() {
      this.$confirm('确定要删除该活动吗？删除后无法恢复', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await this.$http.delete(`/activities/${this.activity.id}`)
          this.$message.success('删除成功！')
          this.$router.push('/events')
        } catch (e) {
          this.$message.error('删除失败')
        }
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },

    formatTime(time) {
      return moment(time).format('YYYY-MM-DD HH:mm')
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
        0: 'status-upcoming',
        1: 'status-ongoing',
        2: 'status-ended',
        3: 'status-cancelled'
      }
      return statusMap[status] || ''
    },
    async handleJoin() {
      if (!this.$store.getters.isAuthenticated) {
        this.$router.push({
          name: 'Login',
          query: { redirect: this.$route.fullPath }
        })
        return
      }

      try {
        await this.$http.post(`/activities/${this.activity.id}/join`)
        this.$message.success('报名成功！')
        await this.loadActivityDetail()
      } catch (error) {
        let errorMessage = '报名失败'
        switch (this.activity.status) {
          case 1:
            errorMessage = '报名失败，该活动已开始！'
            break
          case 2:
            errorMessage = '报名失败，该活动已结束！'
            break
          case 3:
            errorMessage = '报名失败，该活动已取消！'
            break
          default:
            errorMessage = '报名失败，您已报名过该活动！'
        }
        this.$message.error(errorMessage)
      }
    }
  }
}
</script>

<style scoped>
.activity-detail {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.breadcrumb-container {
  margin-bottom: 20px;
}

.activity-cover-card {
  position: relative;
  margin-bottom: 20px;
  border-radius: 8px;
  overflow: hidden;
}

.activity-cover-img {
  width: 100%;
  height: 400px;
  object-fit: cover;
}

.activity-status-badge {
  position: absolute;
  top: 20px;
  right: 20px;
  padding: 8px 16px;
  border-radius: 4px;
  color: #fff;
  font-weight: bold;
}

.delete-btn {
  position: absolute;
  top: 20px;
  left: 20px;
  z-index: 10;
}

.status-upcoming {
  background-color: #409EFF;
}

.status-ongoing {
  background-color: #67C23A;
}

.status-ended {
  background-color: #909399;
}

.status-cancelled {
  background-color: #F56C6C;
}

.activity-detail-card {
  margin-bottom: 20px;
}

.activity-title {
  font-size: 24px;
  color: #2c3e50;
  margin-bottom: 20px;
}

.activity-meta {
  margin-bottom: 30px;
}

.meta-item {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
  color: #666;
}

.meta-item i {
  margin-right: 8px;
  font-size: 18px;
}

.activity-description {
  color: #666;
  line-height: 1.6;
}

.activity-description h4 {
  color: #2c3e50;
  margin-bottom: 15px;
}

.signup-card,
.notice-card {
  margin-bottom: 20px;
}

.signup-info {
  margin-bottom: 20px;
}

.signup-info .info-item {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
  color: #666;
}

.signup-info .info-item i {
  margin-right: 8px;
  font-size: 18px;
}

.signup-notice {
  text-align: center;
  color: #F56C6C;
  font-size: 12px;
  margin-top: 8px;
}

.notice-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.notice-list li {
  position: relative;
  padding-left: 20px;
  margin-bottom: 10px;
  color: #666;
}

.notice-list li::before {
  content: "•";
  position: absolute;
  left: 0;
  color: #409EFF;
}
</style>