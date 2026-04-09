<template>
  <div class="admin-container">
    <!-- 侧边栏 + 主内容布局 -->
    <el-container style="height: 100vh;">
      <el-aside width="200px" style="background-color: #2e3b4e;">
        <el-menu
          default-active="1"
          class="el-menu-vertical-demo"
          background-color="#2e3b4e"
          text-color="#fff"
          active-text-color="#ffd04b"
        >
          <el-menu-item index="1">
            <router-link to="/admin/user-manage">
              <i class="el-icon-user"></i>
              <span slot="title">用户账号管控</span>
            </router-link>
          </el-menu-item>
          <el-menu-item index="2">
            <router-link to="/admin/inheritor-audit">
              <i class="el-icon-idcard"></i>
              <span slot="title">传承人资质审核</span>
            </router-link>
          </el-menu-item>
          <el-menu-item index="3">
            <router-link to="/admin/community-check">
              <i class="el-icon-s-tools"></i>
              <span slot="title">社区违规管控</span>
            </router-link>
          </el-menu-item>
          <el-menu-item index="4">
            <router-link to="/admin/trade-audit">
              <i class="el-icon-data-analysis"></i>
              <span slot="title">交易数据审计</span>
            </router-link>
          </el-menu-item>
        </el-menu>
      </el-aside>

      <el-container>
        <el-header style="text-align: right; font-size: 12px">
          <el-dropdown>
            <i class="el-icon-setting" style="margin-right: 15px"></i>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item>退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
          <span>管理员（ID:1）</span>
        </el-header>
        <el-main>
          <router-view /> <!-- 子页面渲染区域 -->
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'AdminIndex',
  created() {
    // 权限校验：仅管理员ID=1可访问
    const currentUser = this.$store.state.user
    if (!currentUser || currentUser.id !== 1) {
      this.$message.error('无管理员权限！')
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.admin-container {
  height: 100%;
}
.el-header {
  background-color: #fff;
  color: #333;
  line-height: 60px;
  border-bottom: 1px solid #e6e6e6;
}
.el-aside {
  color: #333;
}
</style>