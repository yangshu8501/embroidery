import Vue from 'vue'
import VueRouter from 'vue-router'
import Profile from '@/views/user/Profile'
import Home from '@/views/Home.vue'
import Messages from '@/views/Messages/Messages.vue'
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
import HeritageDetail from '@/views/heritage/Detail.vue'

import SuzhouEmbroidery from '@/views/heritage/SuzhouEmbroidery'
import XiangEmbroidery from '@/views/heritage/XiangEmbroidery'
import YueEmbroidery from '@/views/heritage/YueEmbroidery'
import ShuEmbroidery from '@/views/heritage/ShuEmbroidery'

// ========== 新增：导入你已创建的 admin 5个文件 ==========
import AdminIndex from '@/views/admin/index.vue'
import UserManage from '@/views/admin/userManage.vue'
import InheritorAudit from '@/views/admin/inheritorAudit.vue'
import CommunityCheck from '@/views/admin/communityCheck.vue'
import TradeAudit from '@/views/admin/tradeAudit.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home,
    meta: { requiresNav: true }
  },
  // ========== 新增：管理员后台路由（完全匹配你创建的文件） ==========
  {
    path: '/admin',
    name: 'AdminIndex',
    component: AdminIndex,
    meta: { 
      requiresAuth: true, 
      adminAuth: true,
      requiresNav: false
    },
    children: [
      { path: 'user-manage', name: 'UserManage', component: UserManage },
      { path: 'inheritor-audit', name: 'InheritorAudit', component: InheritorAudit },
      { path: 'community-check', name: 'CommunityCheck', component: CommunityCheck },
      { path: 'trade-audit', name: 'TradeAudit', component: TradeAudit },
      { path: '', redirect: 'user-manage' }
    ]
  },
  // ========== 原有路由（完全保留，不做任何修改） ==========
  {
    path: '/messages',
    name: 'Messages',
    component: Messages,
    meta: { requiresAuth: true }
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
    path: '/profile',
    name: 'Profile',
    component: Profile,
    meta: { title: '个人中心' },
    children: [
      { path: 'posts', name: 'MyPosts', component: Profile },
      { path: 'comments', name: 'MyComments', component: Profile },
      { path: 'collections', name: 'MyCollections', component: Profile },
      { path: 'info', name: 'UserInfo', component: Profile },
      { path: '', redirect: 'posts' }
    ]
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
    path: '/activity/publish',
    name: 'ActivityPublish',
    component: () => import('@/views/events/Publish.vue'),
    meta: { requiresAuth: true }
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
    path: '/product/publish',
    name: 'ProductPublish',
    component: () => import('@/views/product/Publish.vue'),
    meta: { requiresAuth: true }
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
    path: '/heritage/suzhou',
    name: 'SuzhouEmbroidery',
    component: SuzhouEmbroidery,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/heritage/xiang',
    name: 'XiangEmbroidery',
    component: XiangEmbroidery,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/heritage/yue',
    name: 'YueEmbroidery',
    component: YueEmbroidery,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/heritage/shu',
    name: 'ShuEmbroidery',
    component: ShuEmbroidery,
    meta: { requiresAuth: true, requiresNav: true }
  },
  {
    path: '/heritage/:id',
    name: 'heritageDetail',
    component: () => import('@/views/heritage/Detail.vue'),
    meta: { requiresAuth: true, requiresNav: true }
  }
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

// ========== 升级路由守卫：增加管理员权限校验（仅ID=1可访问） ==========
router.beforeEach((to, from, next) => {
  if (!to.name) {
    next({ name: 'Home' })
    return
  }

  const token = localStorage.getItem('token')
  // 从localStorage取用户信息（登录时必须存user对象，包含id字段）
  const userStr = localStorage.getItem('user')
  const user = userStr ? JSON.parse(userStr) : null

  const requiresAuth = to.matched.some(record => record.meta.requiresAuth)
  const requiresAdmin = to.matched.some(record => record.meta.adminAuth)
  const isAuthPage = to.name === 'Login' || to.name === 'Register'

  // 1. 管理员权限校验（优先级最高）
  if (requiresAdmin) {
    if (!token) {
      next({ name: 'Login', query: { redirect: to.fullPath } })
    } else if (!user || user.id !== 1) {
      // 非管理员，跳首页+提示
      alert('无管理员权限，禁止访问！')
      next({ name: 'Home' })
    } else {
      next()
    }
  }
  // 2. 原有登录校验逻辑（完全保留）
  else if (requiresAuth) {
    if (!token) {
      next({ name: 'Login', query: { redirect: to.fullPath } })
    } else {
      next()
    }
  } else if (isAuthPage && token) {
    next({ name: 'Home' })
  } else {
    next()
  }
})

export default router