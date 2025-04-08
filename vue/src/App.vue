<template>
  <div id="app">
    <el-container direction="vertical">
      <el-header v-show="showNav" height="60px">
        <nav-header></nav-header>
      </el-header>
      <el-main :class="{ 'auth-page': !showNav }">
        <router-view></router-view>
      </el-main>
      <el-footer v-show="showNav">
        <nav-footer></nav-footer>
      </el-footer>
    </el-container>
  </div>
</template>

<script>
import NavHeader from '@/components/layout/NavHeader.vue'
import NavFooter from '@/components/layout/NavFooter.vue'

export default {
  name: 'App',
  components: {
    NavHeader,
    NavFooter
  },
  computed: {
    showNav() {
      return this.$route.meta.requiresNav !== false
    }
  }
}
</script>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  color: #2c3e50;
  min-height: 100vh;
}

.el-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.el-header {
  padding: 0;
  height: 60px !important;
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
  background-color: #fff;
}

.el-main {
  padding: 20px;
  flex: 1;
  margin-top: 60px;
  min-height: calc(100vh - 60px);
}

.el-main.auth-page {
  padding: 0;
  margin-top: 0;
  min-height: 100vh;
}

.el-footer {
  padding: 0;
  height: auto;
  background-color: transparent;
}
</style> 