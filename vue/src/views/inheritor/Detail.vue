<template>
  <div class="inheritor-detail">
    <!-- 面包屑导航 -->
    <div class="container mt-4">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/inheritors' }">传承人名录</el-breadcrumb-item>
        <el-breadcrumb-item>{{ inheritor.name }}</el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <!-- 传承人详情 -->
    <div class="container mt-4">
      <div class="row">
        <!-- 左侧个人信息 -->
        <div class="col-md-4">
          <div class="inheritor-profile-card">
            <div class="profile-header">
              <el-image
                :src="inheritor.avatar || '/static/images/default-avatar.jpg'"
                :alt="inheritor.name"
                class="profile-avatar"
                fit="cover"
              ></el-image>
              <h2 class="profile-name">{{ inheritor.name }}</h2>
              <span class="profile-title">{{ inheritor.title }}传承人</span>
            </div>
            <div class="profile-info">
              <div class="info-item">
                <i class="fas fa-map-marker-alt"></i>
                <span>{{ inheritor.region }}</span>
              </div>
              <div class="info-item">
                <i class="fas fa-birthday-cake"></i>
                <span>{{ inheritor.age }}岁</span>
              </div>
              <div class="info-item">
                <i class="fas fa-venus-mars"></i>
                <span>{{ inheritor.gender }}</span>
              </div>
              <div class="info-item">
                <i class="fas fa-bookmark"></i>
                <span>{{ inheritor.heritageItem }}</span>
              </div>
            </div>
            <div class="profile-contact" v-if="inheritor.contact">
              <h3>联系方式</h3>
              <p>{{ inheritor.contact }}</p>
            </div>
          </div>
        </div>
        
        <!-- 右侧详细信息 -->
        <div class="col-md-8">
          <div class="inheritor-detail-card">
            <!-- 个人简介 -->
            <section class="detail-section">
              <h3>个人简介</h3>
              <p class="detail-text">{{ inheritor.description }}</p>
            </section>
            
            <!-- 技艺流派 -->
            <section class="detail-section">
              <h3>技艺流派</h3>
              <p class="detail-text">
                {{ inheritor.artschool || '该传承人暂未填写技艺流派' }}
              </p>
            </section>

            <!-- 代表作品 -->
            <section class="detail-section">
              <h3>代表作品</h3>
              <p class="detail-text">
                {{ inheritor.representativeworks || '该传承人暂未填写代表作品' }}
              </p>
            </section>

            <!-- 传承脉络 -->
            <section class="detail-section">
              <h3>传承脉络</h3>
              <p class="detail-text">
                {{ inheritor.inheritcontext || '该传承人暂未填写传承脉络' }}
              </p>
            </section>

            <!-- 教学经历 -->
            <section class="detail-section">
              <h3>教学经历</h3>
              <p class="detail-text">
                {{ inheritor.teachingexperience || '该传承人暂未填写教学经历' }}
              </p>
            </section>
            
            <!-- 主要成就 -->
            <section class="detail-section">
              <h3>主要成就</h3>
              <div class="achievement-content">
                <p>{{ inheritor.achievement }}</p>
              </div>
            </section>
            
            <!-- 传承项目介绍 -->
            <section class="detail-section">
              <h3>传承项目</h3>
              <div class="heritage-item-info">
                <h4>{{ inheritor.heritageItem }}</h4>
                <p v-if="inheritor.heritageItemDescription">{{ inheritor.heritageItemDescription }}</p>
              </div>
            </section>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'InheritorDetail',
  data() {
    return {
      inheritor: {
        id: '',
        name: '',
        title: '',
        avatar: '',
        region: '',
        age: '',
        gender: '',
        heritageItem: '',
        heritageItemDescription: '',
        description: '',
        achievement: '',
        contact: '',
        // 新增字段
        artschool: '',
        representativeworks: '',
        inheritcontext: '',
        teachingexperience: ''
      }
    }
  },
  created() {
    this.loadInheritorDetail()
  },
  methods: {
    async loadInheritorDetail() {
      try {
        const response = await this.$http.get(`/inheritors/${this.$route.params.id}`)
        this.inheritor = response.data.data
      } catch (error) {
        this.$message.error('加载传承人详情失败')
      }
    }
  }
}
</script>

<style scoped>
.inheritor-detail {
  padding-bottom: 60px;
  background: #f8f9fb;
  min-height: 100vh;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
}

:deep(.el-breadcrumb) {
  font-size: 1rem;
  margin-bottom: 30px;
}

:deep(.el-breadcrumb__item) {
  color: #606266;
}

:deep(.el-breadcrumb__inner.is-link:hover) {
  color: #409EFF;
}

.inheritor-profile-card {
  background: #fff;
  border-radius: 16px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.inheritor-profile-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.12);
}

.profile-header {
  text-align: center;
  padding: 40px 20px;
  background: linear-gradient(135deg, #409EFF 0%, #66b1ff 100%);
  color: white;
  position: relative;
  overflow: hidden;
}

.profile-header::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: radial-gradient(circle at center, rgba(255, 255, 255, 0.2) 0%, rgba(255, 255, 255, 0) 70%);
}

.profile-avatar {
  width: 140px;
  height: 140px;
  border-radius: 20px;
  margin-bottom: 20px;
  border: 4px solid rgba(255, 255, 255, 0.3);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
  position: relative;
}

.profile-name {
  font-size: 1.8rem;
  font-weight: 600;
  margin: 0 0 10px;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
  position: relative;
}

.profile-title {
  font-size: 1.1rem;
  opacity: 0.95;
  font-weight: 500;
  background: rgba(255, 255, 255, 0.2);
  padding: 6px 16px;
  border-radius: 20px;
  display: inline-block;
  position: relative;
}

.profile-info {
  padding: 30px;
}

.info-item {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  padding: 12px 16px;
  background: #f8f9fb;
  border-radius: 12px;
  transition: all 0.3s ease;
}

.info-item:hover {
  background: #f0f7ff;
  transform: translateX(4px);
}

.info-item i {
  width: 32px;
  height: 32px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 12px;
  color: #409EFF;
  font-size: 1.2rem;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(64, 158, 255, 0.15);
}

.info-item span {
  color: #2c3e50;
  font-size: 1.05rem;
}

.profile-contact {
  padding: 30px;
  border-top: 1px solid #eef2f6;
  background: #f8f9fb;
}

.profile-contact h3 {
  font-size: 1.2rem;
  color: #2c3e50;
  margin-bottom: 15px;
  font-weight: 600;
  display: flex;
  align-items: center;
}

.profile-contact h3::before {
  content: '';
  width: 4px;
  height: 18px;
  background: #409EFF;
  margin-right: 10px;
  border-radius: 2px;
}

.profile-contact p {
  color: #606266;
  line-height: 1.8;
  margin: 0;
  padding: 12px 16px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.inheritor-detail-card {
  background: #fff;
  border-radius: 16px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.08);
  padding: 40px;
  height: 100%;
}

.detail-section {
  margin-bottom: 40px;
  animation: fadeIn 0.6s ease-out;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.detail-section:last-child {
  margin-bottom: 0;
}

.detail-section h3 {
  font-size: 1.5rem;
  color: #2c3e50;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 2px solid #409EFF;
  font-weight: 600;
  display: flex;
  align-items: center;
}

.detail-section h3::before {
  content: '';
  width: 6px;
  height: 24px;
  background: #409EFF;
  margin-right: 12px;
  border-radius: 3px;
}

.detail-text {
  color: #606266;
  line-height: 2;
  font-size: 1.05rem;
  padding: 20px;
  background: #f8f9fb;
  border-radius: 12px;
  margin: 0;
}

.achievement-content {
  background: #f0f7ff;
  padding: 25px;
  border-radius: 12px;
  color: #2c3e50;
  line-height: 2;
  font-size: 1.05rem;
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.1);
}

.heritage-item-info {
  padding: 25px;
  background: #f8f9fb;
  border-radius: 12px;
  border-left: 4px solid #409EFF;
}

.heritage-item-info h4 {
  color: #409EFF;
  font-size: 1.3rem;
  margin-bottom: 20px;
  font-weight: 600;
}

.heritage-item-info p {
  color: #606266;
  line-height: 2;
  font-size: 1.05rem;
  margin: 0;
}
</style>