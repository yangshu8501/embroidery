import Vue from 'vue'
import VueRouter from 'vue-router'
import Home from '@/views/Home.vue'
import Login from '@/views/Login.vue'
import Register from '@/views/Register.vue'
import CommunityList from '@/views/community/List.vue'
import CommunityDetail from '@/views/community/Detail.vue'
import CommunityPost from '@/views/community/Post.vue'
import EventsList from '@/views/events/List.vue'
import InheritorList from '@/views/inheritor/List.vue'
import VideoList from '@/views/video/List.vue'
import ProductList from '@/views/product/List.vue'
import ProOrderList from '@/views/product/OrderList.vue'
import HeritageList from '@/views/heritage/List.vue'



Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home,
    meta: { requiresNav: true }
  },
  {
    path: '/login',
    name: 'Login',
    component: Login,
    meta: { requiresNav: false }
  },
  {
    path: '/register',
    name: 'Register',
    component: Register,
    meta: { requiresNav: false }
  },
  {
    path: '/community',
    name: 'CommunityList',
    component: CommunityList,
    meta: { requiresNav: true }
  },
  {
    path: '/community/posts/:id',
    name: 'CommunityDetail',
    component: CommunityDetail,
    meta: { requiresNav: true }
  },
  {
    path: '/community/post',
    name: 'CommunityPost',
    component: CommunityPost,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/events',
    name: 'EventsList',
    component: EventsList,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/activities/:id',
    name: 'EventDetail',
    component: () => import('@/views/events/Detail.vue'),
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/inheritor',
    name: 'InheritorList',
    component: InheritorList,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/inheritor/:id',
    name: 'inheritorDetail',
    component: () => import('@/views/inheritor/Detail.vue'),
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/video',
    name: 'VideoList',
    component: VideoList,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/video/:id',
    name: 'videoDetail',
    component: () => import('@/views/video/Detail.vue'),
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/product',
    name: 'ProductList',
    component: ProductList,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/proOrder',
    name: 'ProOrderList',
    component: ProOrderList,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/productOrder/:id',
    name: 'productOrderDetail',
    component: () => import('@/views/product/OrderDetail.vue'),
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/product/:id',
    name: 'productDetail',
    component: () => import('@/views/product/Detail.vue'),
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/heritage',
    name: 'HeritageList',
    component: HeritageList,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/heritage/:id',
    name: 'heritageDetail',
    component: () => import('@/views/heritage/Detail.vue'),
    meta: { requiresAuth: true, requiresNav: true }
  },
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes,
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition
    } else {
      return { x: 0, y: 0 }
    }
  }
})

// 路由守卫
router.beforeEach((to, from, next) => {
  // 确保路由总是有名称
  if (!to.name) {
    next({ name: 'Home' })
    return
  }

  const token = localStorage.getItem('token')
  const requiresAuth = to.matched.some(record => record.meta.requiresAuth)
  const isAuthPage = to.name === 'Login' || to.name === 'Register'

  if (requiresAuth) {
    if (!token) {
      next({
        name: 'Login',
        query: { redirect: to.fullPath }
      })
    } else {
      next()
    }
  } else if (isAuthPage && token) {
    // 如果已登录且访问登录/注册页面，重定向到首页
    next({ name: 'Home' })
  } else {
    next()
  }
})

export default router 