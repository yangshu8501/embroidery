<template>
  <div class="nav-header">
    <div class="nav-container">
      <div class="nav-left">
        <router-link to="/" class="logo">
          <img src="/images/logo.jpg" alt="Logo">
        </router-link>
      </div>
      
      <div class="nav-center">
        <el-menu mode="horizontal" :router="true" :default-active="activeMenu">
          <el-menu-item index="/">首页</el-menu-item>
          <el-menu-item index="/inheritor">刺绣传承人</el-menu-item>
          <el-menu-item index="/heritage">刺绣文化</el-menu-item>
          <el-menu-item index="/product">刺绣产品</el-menu-item>
          <el-menu-item index="/video">刺绣教学</el-menu-item>
          <el-menu-item index="/events">活动资讯</el-menu-item>
          <el-menu-item index="/community">交流社区</el-menu-item>
          <!-- ========== 新增：管理员后台入口（仅管理员可见） ========== -->
          <el-menu-item v-if="isAdmin" index="/admin" class="admin-menu-item">
            管理员后台
          </el-menu-item>
        </el-menu>
      </div>

      <div class="nav-right">
        <template v-if="isAuthenticated">
          <el-dropdown trigger="click" @command="handleCommand">
            <span class="user-info">
              <el-avatar :size="32" :src="user.avatar || '/static/images/default-avatar.jpg'"></el-avatar>
              <span class="username">{{ user.username }}</span>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="profile">个人中心</el-dropdown-item>
              <el-dropdown-item command="messages">对话中心</el-dropdown-item>
              <el-dropdown-item command="proOrder">我的订单</el-dropdown-item> 
              <el-dropdown-item divided command="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </template>
        <template v-else>
          <el-button type="text" @click="$router.push('/login')">登录</el-button>
          <el-button type="primary" @click="$router.push('/register')">注册</el-button>
        </template>
      </div>
    </div>
  </div>
</template>

<script>
import { mapState, mapGetters, mapActions } from 'vuex'

export default {
  name: 'NavHeader',
  computed: {
    ...mapState(['user']),
    ...mapGetters(['isAuthenticated']),
    activeMenu() {
      return this.$route.path
    },
    // ========== 新增：判断是否是管理员（ID=1） ==========
    isAdmin() {
      // 已登录 + 用户ID为1 才显示管理员入口
      return this.isAuthenticated && this.user && this.user.id === 1
    }
  },
  methods: {
    ...mapActions(['logout']),
    handleCommand(command) {
      switch (command) {
        case 'profile':
          this.$router.push('/profile')
          break
        case 'messages':
          this.$router.push('/messages')
          break
        case 'proOrder':
          this.$router.push('/proOrder')
          break
        case 'logout':
          this.logout()
          this.$router.push('/login')
          break
      }
    }
  }
}
</script>

<style scoped>
.nav-header {
  background-color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
}

.nav-container {
  max-width: 1200px;
  margin: 0 auto;
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
}

.nav-left .logo img {
  height: 40px;
}

.nav-center {
  flex: 1;
  display: flex;
  justify-content: center;
}

.nav-right {
  display: flex;
  align-items: center;
  gap: 15px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
}

.username {
  font-size: 14px;
  color: #333;
}

.el-menu {
  border-bottom: none;
}

.el-menu-item {
  font-size: 16px;
  height: 60px;
  line-height: 60px;
}

/* ========== 新增：管理员入口样式（标红突出） ========== */
.admin-menu-item {
  color: #e64340 !important;
  font-weight: bold;
}
/* 鼠标悬浮时的样式 */
.admin-menu-item:hover {
  background-color: #fef2f2 !important;
}
</style>