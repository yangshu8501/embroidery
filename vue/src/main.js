import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import axios from 'axios'

Vue.use(ElementUI)
Vue.config.productionTip = false

// 配置axios
axios.defaults.baseURL = '/api'
axios.defaults.withCredentials = false // 明确设置为false

axios.interceptors.request.use(config => {
  const token = localStorage.getItem('token')
  if (token) {
    // 确保token格式正确
    if (typeof token !== 'string') {
      console.error('Invalid token format in localStorage:', token)
      return config
    }
    
    // 确保token以Bearer开头
    if (!token.startsWith('Bearer ')) {
      config.headers.Authorization = `Bearer ${token}`
    } else {
      config.headers.Authorization = token
    }
  }
  return config
})

axios.interceptors.response.use(
  response => response,
  error => {
    if (error.response) {
      switch (error.response.status) {
        case 401:
          ElementUI.Message.warning('登录已过期，请重新登录')
          localStorage.removeItem('token')
          router.push({
            name: 'Login',
            query: { redirect: router.currentRoute.fullPath }
          })
          break
        case 403:
          ElementUI.Message.error('没有权限访问该资源')
          break
        case 404:
          ElementUI.Message.error('请求的资源不存在')
          break
        case 500:
          ElementUI.Message.error('服务器错误，请稍后重试')
          break
        default:
          ElementUI.Message.error('请求失败，请稍后重试')
      }
    } else if (error.request) {
      ElementUI.Message.error('网络错误，请检查网络连接')
    } else {
      ElementUI.Message.error('请求配置错误')
    }
    return Promise.reject(error)
  }
)

Vue.prototype.$http = axios

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app') 