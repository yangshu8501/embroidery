<template>
  <div class="profile-page">
    <el-row :gutter="20">
      <!-- 左侧卡片 -->
      <el-col :span="8">
        <el-card class="info-card card-left">
          <div class="avatar-wrapper">
            <el-avatar :size="100" :src="editForm.avatar || '/images/default-avatar.jpg'"></el-avatar>
            <div class="username">{{ editForm.nickname || 'admin' }}</div>
            <div class="user-desc">{{ editForm.bio || '社区成员' }}</div>
          </div>
          <el-divider></el-divider>
          <div class="stats">
            <div class="stat-item">
              <span class="num">{{ postCount }}</span>
              <span class="label">发布帖子</span>
            </div>
            <div class="stat-item">
              <span class="num">{{ commentCount }}</span>
              <span class="label">发布评论</span>
            </div>
            <div class="stat-item">
              <span class="num">{{ collectCount }}</span>
              <span class="label">我的收藏</span>
            </div>
          </div>
        </el-card>
      </el-col>

      <!-- 右侧 -->
      <el-col :span="16">
        <!-- 右上角菜单卡片：纯HTML实现，100%显示 -->
        <el-card class="card-top" style="padding: 15px; margin-bottom: 20px;">
          <div class="custom-menu">
            <!-- 菜单选项：点击切换activeMenu -->
            <div 
              class="menu-item" 
              :class="{ active: activeMenu === '1' }"
              @click="handleMenuClick('1')"
            >
              <i class="el-icon-document"></i>
              <span>我的帖子</span>
            </div>
            <div 
              class="menu-item" 
              :class="{ active: activeMenu === '2' }"
              @click="handleMenuClick('2')"
            >
              <i class="el-icon-chat-dot-round"></i>
              <span>我的评论</span>
            </div>
            <div 
              class="menu-item" 
              :class="{ active: activeMenu === '3' }"
              @click="handleMenuClick('3')"
            >
              <i class="el-icon-star-on"></i>
              <span>我的收藏</span>
            </div>
            <div 
              class="menu-item" 
              :class="{ active: activeMenu === '4' }"
              @click="handleMenuClick('4')"
            >
              <i class="el-icon-user"></i>
              <span>个人信息</span>
            </div>
          </div>
        </el-card>

        <!-- 我的帖子 -->
        <el-card class="content-card card-bottom mt-4" v-if="activeMenu === '1'">
          <div class="card-content-scroll">
            <h3>我的帖子</h3>
            <div v-if="myPosts.length === 0" class="empty-tip">暂无发布的帖子~</div>
            <div v-else class="post-list">
              <div 
                class="post-item" 
                v-for="post in myPosts" 
                :key="post.id"
                @click="goToPostDetail(post.id)"
                style="cursor: pointer;"
              >
                <h4>{{ post.title }}</h4>
                <p class="content">{{ post.content }}</p>
                <div class="meta">
                  <span>{{ formatTime(post.createTime) }}</span>
                  <span>{{ post.viewCount }} 浏览</span>
                  <span>{{ post.replyCount }} 回复</span>
                </div>
              </div>
            </div>
          </div>
        </el-card>

        <!-- 我的评论 -->
        <el-card class="content-card card-bottom mt-4" v-if="activeMenu === '2'">
          <div class="card-content-scroll">
            <h3>我的评论</h3>
            <div v-if="myComments.length === 0" class="empty-tip">暂无发布的评论~</div>
            <div v-else class="comment-list">
              <div 
                class="comment-item" 
                v-for="comment in myComments" 
                :key="comment.id"
                @click="goToCommentPostDetail(comment.postId)"
                style="cursor: pointer;"
              >
                <p class="content">{{ comment.content }}</p>
                <div class="meta">
                  <span>{{ formatTime(comment.createTime) }}</span>
                  <span>回复给：{{ comment.postTitle || '未知帖子' }}</span>
                </div>
              </div>
            </div>
          </div>
        </el-card>

        <!-- 我的收藏 -->
        <el-card class="content-card card-bottom mt-4" v-if="activeMenu === '3'">
          <div class="card-content-scroll">
            <h3>我的收藏（刺绣刺绣）</h3>
            <div v-if="myCollections.length === 0" class="empty-tip">暂无收藏～</div>
            <div v-else class="collect-list">
              <div class="collect-item" v-for="item in myCollections" :key="item.id" @click="goDetail(item.path)">
                <div class="collect-title">{{ item.title }}</div>
                <div class="collect-desc">{{ item.desc }}</div>
              </div>
            </div>
          </div>
        </el-card>

        <!-- 个人信息 -->
        <el-card class="content-card card-bottom mt-4" v-if="activeMenu === '4'">
          <div class="card-content-scroll">
            <h3>个人信息</h3>
            <el-form :model="editForm" label-width="80px">
              <el-form-item label="头像">
                <el-avatar :size="80" :src="editForm.avatar"></el-avatar>
                <input ref="avatarInput" type="file" accept="image/*" style="display: none" @change="handleAvatarUpload" />
                <el-button type="primary" @click="selectAvatarFile" style="margin-left:10px">上传本地头像</el-button>
                <el-input v-model="editForm.avatar" placeholder="或输入头像URL" style="width:300px; margin-left:10px" />
              </el-form-item>
              <el-form-item label="昵称">
                <el-input v-model="editForm.nickname" placeholder="请输入昵称"></el-input>
              </el-form-item>
              <el-form-item label="简介">
                <el-input type="textarea" v-model="editForm.bio" placeholder="请输入个人简介" rows="3"></el-input>
              </el-form-item>
              <el-form-item label="邮箱">
                <el-input v-model="editForm.email" placeholder="请输入邮箱"></el-input>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="saveUserProfile">保存修改</el-button>
              </el-form-item>
            </el-form>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { mapState } from 'vuex'
export default {
  name: 'Profile',
  data() {
    return {
      activeMenu: '1',
      postCount: 0,
      commentCount: 0,
      collectCount: 0,
      myPosts: [],
      myComments: [],
      allHeritage: [
        { id: 'suzhou-embroidery', title: '苏绣 · 江苏苏州', desc: '江南刺绣', path: '/heritage/suzhou' },
        { id: 'xiang-embroidery', title: '湘绣 · 湖南长沙', desc: '湖湘刺绣', path: '/heritage/xiang' },
        { id: 'yue-embroidery', title: '粤绣 · 广东广州', desc: '岭南刺绣', path: '/heritage/yue' },
        { id: 'shu-embroidery', title: '蜀绣 · 四川成都', desc: '巴蜀刺绣', path: '/heritage/shu' }
      ],
      myCollections: [],
      editForm: { avatar: '', nickname: '', bio: '', email: '' }
    }
  },
  computed: { ...mapState(['user']) },
  created() {
    this.initActiveMenuFromRoute()
    this.loadMyStats()
    this.loadMyPosts()
    this.loadMyComments()
    this.loadMyCollections()
    this.loadEditProfile()
  },
  methods: {
    initActiveMenuFromRoute() {
      const subPath = this.$route.path.split('/profile/')[1]
      if (subPath === 'posts') this.activeMenu = '1'
      else if (subPath === 'comments') this.activeMenu = '2'
      else if (subPath === 'collections') this.activeMenu = '3'
      else if (subPath === 'info') this.activeMenu = '4'
    },
    loadEditProfile() {
      const local = JSON.parse(localStorage.getItem('userProfile')) || {}
      this.editForm = {
        avatar: local.avatar || this.user.avatar || '/images/default-avatar.jpg',
        nickname: local.nickname || this.user.nickname || this.user.username || '用户',
        bio: local.bio || '热爱刺绣文化',
        email: local.email || this.user.email || ''
      }
    },
    saveUserProfile() {
      localStorage.setItem('userProfile', JSON.stringify(this.editForm))
      this.$message.success('保存成功！')
    },
    selectAvatarFile() { this.$refs.avatarInput.click() },
    handleAvatarUpload(e) {
      const file = e.target.files[0]
      if (!file || !file.type.startsWith('image/')) return this.$message.error('请选择图片')
      const reader = new FileReader()
      reader.onload = ev => this.editForm.avatar = ev.target.result
      reader.readAsDataURL(file)
      e.target.value = ''
    },
    async loadMyStats() {
      try {
        const [p, c] = await Promise.all([
          this.$http.get('/community/posts/my', { params: { userId: this.user.id } }),
          this.$http.get('/community/comments/my', { params: { userId: this.user.id } })
        ])
        this.postCount = p.data.data.length
        this.commentCount = c.data.data.length
        this.loadMyCollections()
      } catch (e) { this.$message.error('加载统计失败') }
    },
    async loadMyPosts() {
      try { const r = await this.$http.get('/community/posts/my', { params: { userId: this.user.id } }); this.myPosts = r.data.data }
      catch (e) { this.$message.error('加载帖子失败') }
    },
    async loadMyComments() {
      try { const r = await this.$http.get('/community/comments/my', { params: { userId: this.user.id } }); this.myComments = r.data.data }
      catch (e) { this.$message.error('加载评论失败') }
    },
    loadMyCollections() {
      this.myCollections = this.allHeritage.filter(i => localStorage.getItem('collected_' + i.id) === 'true')
      this.collectCount = this.myCollections.length
    },
    goDetail(p) { this.$router.push(p) },
    goToPostDetail(postId) {
      this.$router.push({ name: 'CommunityDetail', params: { id: postId } })
    },
    goToCommentPostDetail(postId) {
      if (postId) {
        this.$router.push({ name: 'CommunityDetail', params: { id: postId } })
      } else {
        this.$message.warning('无法跳转到对应帖子')
      }
    },
    // 替换原来的handleMenuSelect，逻辑完全一致
    handleMenuClick(i) {
      this.activeMenu = i
      if (i === '1') {
        this.loadMyPosts()
        this.$router.push('/profile/posts')
      }
      if (i === '2') {
        this.loadMyComments()
        this.$router.push('/profile/comments')
      }
      if (i === '3') {
        this.loadMyCollections()
        this.$router.push('/profile/collections')
      }
      if (i === '4') {
        this.loadEditProfile()
        this.$router.push('/profile/info')
      }
    },
    formatTime(t) { return t ? new Date(t).toLocaleString() : '' }
  }
}
</script>

<style>
* { margin:0; padding:0; box-sizing:border-box; }
html,body { width:100%; height:100%; }
</style>

<style scoped>
.profile-page {
  width: 100%;
  min-height: 100vh;
  padding: 40px 0;
  background: url("https://p0.ssl.qhimgs1.com/sdr/400__/t0138c9b51986c0f9e0.jpg") no-repeat center center scroll;
  background-size: cover;
  display: flex;
  justify-content: center;
}

.profile-page >>> .el-row {
  width: 1200px;
  max-width: 90%;
}

/* 卡片基础样式：确保轮廓清晰 */
.card-left,
.card-top,
.card-bottom {
  position: relative;
  border-radius: 18px;
  overflow: hidden;
  background: #ffffff !important; /* 纯白色背景，彻底解决文字对比问题 */
  border: 1px solid #e8e8e8 !important;
  box-shadow: 0 8px 24px rgba(0,0,0,0.05) !important;
}

/* 左侧卡片背景图 */
.card-left::before {
  content: "";
  position: absolute;
  left:0; top:0; width:100%; height:100%;
  background: url("https://p0.ssl.qhimgs1.com/t0109acb30a71a39450.jpg") no-repeat center;
  background-size: cover;
  opacity: 0.1;
  z-index: 0;
}

/* 右上角菜单卡片背景图 */
.card-top::before {
  content: "";
  position: absolute;
  left:0; top:0; width:100%; height:100%;
  background: url("https://p5.ssl.qhimgs1.com/sdr/400__/t0491292218b3287e6f.jpg") no-repeat center;
  background-size: cover;
  opacity: 0.1;
  z-index: 0;
}

/* 右下角内容卡片背景图 */
.card-bottom::before {
  content: "";
  position: absolute;
  left:0; top:0; width:100%; height:100%;
  background: url("https://p0.ssl.qhimgs1.com/sdr/400__/t042e7df69ea3b36296.png") no-repeat center;
  background-size: cover;
  opacity: 0.1;
  z-index: 0;
}

/* 确保卡片内容在背景图上方 */
.card-left >>> *,
.card-top >>> *,
.card-bottom >>> * {
  position: relative;
  z-index: 1;
}

/* ========== 自定义菜单样式（核心：确保显示） ========== */
.custom-menu {
  display: flex;
  align-items: center;
  width: 100%;
  height: 60px;
  gap: 10px; /* 菜单选项间距 */
}

.menu-item {
  display: flex;
  align-items: center;
  padding: 0 20px;
  height: 45px;
  border-radius: 8px;
  cursor: pointer;
  font-size: 16px;
  color: #333333;
  transition: all 0.2s ease;
}

/* 菜单图标间距 */
.menu-item i {
  margin-right: 8px;
  font-size: 18px;
}

/* 未激活状态hover */
.menu-item:hover {
  background-color: #f5f7fa;
  color: #409EFF;
}

/* 激活状态样式 */
.menu-item.active {
  background-color: #409EFF;
  color: #ffffff !important;
}

/* 滚动容器样式 */
.card-content-scroll {
  height: 400px;
  overflow-y: auto;
  padding: 15px;
}

/* 滚动条美化 */
.profile-page >>> .card-content-scroll::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}
.profile-page >>> .card-content-scroll::-webkit-scrollbar-track {
  background: #f5f5f5;
  border-radius: 3px;
}
.profile-page >>> .card-content-scroll::-webkit-scrollbar-thumb {
  background: #409EFF;
  border-radius: 3px;
}

/* 基础样式 */
.info-card { text-align: center; padding: 20px 0; }
.avatar-wrapper { padding:30px 0; }
.username { font-size:22px; font-weight:bold; margin-top:12px; color:#2c3e50; }
.user-desc { color:#7f8c8d; margin-top:6px; }
.stats { display:flex; justify-content:space-around; padding:10px 0; }
.stat-item { text-align:center; }
.num { font-size:24px; font-weight:bold; color:#409EFF; }
.label { color:#7f8c8d; font-size:13px; }
.content-card { min-height:300px; padding: 15px; }
.mt-4 { margin-top:20px; }
.empty-tip { text-align:center; padding:50px 0; color:#999; font-size:16px; }
.post-item,.comment-item { 
  padding:16px; 
  background: #f9f9f9;
  border-radius: 8px;
  margin-bottom: 10px;
  transition: all 0.2s;
}
.post-item:hover,.comment-item:hover {
  background: #f0f7ff;
  transform: translateX(2px);
}
.collect-item { 
  padding:18px; 
  background: #f9f9f9 !important;
  border-radius: 8px !important; 
  margin-bottom: 10px !important; 
  cursor:pointer; 
  transition: all 0.2s;
}
.collect-item:hover { 
  background: #f0f7ff !important;
  transform:translateX(4px); 
}
.collect-title { font-size: 16px; color: #2c3e50; }
.collect-desc { font-size: 14px; color: #7f8c8d; margin-top: 4px; }
</style>