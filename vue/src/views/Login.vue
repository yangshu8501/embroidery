<template>
  <!-- 全屏登录背景 -->
  <div class="login-page">
    <!-- 登录卡片：右移到空白区域 -->
    <div class="login-card">
      <div class="card-header">
        <div class="title-decoration">
          <h2>刺绣传承管理系统</h2>
        </div>
        <p>守护文化根脉 · 传承千年技艺</p>
      </div>

      <el-form
        :model="loginForm"
        :rules="rules"
        ref="loginFormRef"
        label-width="0"
        autocomplete="off"
        class="login-form"
      >
        <!-- 用户名 -->
        <el-form-item prop="username">
          <el-input
            v-model="loginForm.username"
            prefix-icon="el-icon-user"
            placeholder="请输入用户名"
            size="large"
            class="login-input"
          ></el-input>
        </el-form-item>

        <!-- 密码 -->
        <el-form-item prop="password">
          <el-input
            v-model="loginForm.password"
            prefix-icon="el-icon-lock"
            :type="showPassword ? 'text' : 'password'"
            placeholder="请输入密码"
            size="large"
            @keyup.enter.native="handleLogin"
            suffix-icon="el-icon-eye"
            @suffix-click="togglePassword"
            class="login-input"
          ></el-input>
        </el-form-item>

        <!-- 用户 / 继承人登录 -->
        <el-form-item>
          <el-radio-group v-model="loginForm.radio" class="login-type">
            <el-radio label="1" border class="radio-item">用户登录</el-radio>
            <el-radio label="2" border class="radio-item">继承人登录</el-radio>
          </el-radio-group>
        </el-form-item>

        <!-- 记住我 + 忘记密码 -->
        <div class="form-option">
          <el-checkbox v-model="loginForm.remember" class="remember-checkbox">记住我</el-checkbox>
          <el-button type="text" @click="$router.push('/forgot-password')" class="forgot-btn">忘记密码？</el-button>
        </div>

        <!-- 登录按钮（国风红金渐变 + 立体） -->
        <el-form-item>
          <el-button
            type="primary"
            :loading="loading"
            class="login-btn"
            size="large"
            @click="handleLogin"
          >
            <span v-if="!loading">登 录</span>
            <i v-else class="el-icon-loading"></i>
          </el-button>
        </el-form-item>

        <!-- 注册 -->
        <div class="register-row">
          还没有账号？
          <el-button type="text" @click="$router.push('/register')" class="register-btn">立即注册</el-button>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script>
import { mapActions } from 'vuex'

export default {
  name: 'Login',
  data() {
    return {
      loginForm: {
        username: '',
        password: '',
        radio: '1',
        remember: false
      },
      rules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 3, max: 20, message: '长度在 3 到 20 个字符', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 6, max: 20, message: '长度在 6 到 20 个字符', trigger: 'blur' }
        ]
      },
      loading: false,
      showPassword: false
    }
  },
  methods: {
    ...mapActions(['login']),
    togglePassword() {
      this.showPassword = !this.showPassword
    },
    async handleLogin() {
      if (this.loading) return
      const valid = await this.$refs.loginFormRef.validate()
      if (!valid) return

      this.loading = true
      try {
        const { username, password, radio } = this.loginForm
        const res = await this.$http.post('/user/login', {
          username, password, radio
        })

        if (res.data.code === 200) {
          const { token, user } = res.data.data
          await this.login({ token, user })
          this.$message.success('登录成功')
          const redirect = this.$route.query.redirect || '/'
          this.$router.push(redirect)
        } else {
          this.$message.error(res.data.message || '登录失败')
        }
      } catch (err) {
        this.$message.error('登录失败，请检查账号密码')
      } finally {
        this.loading = false
      }
    }
  },
  mounted() {
    const user = localStorage.getItem('username')
    if (user) this.loginForm.username = user
  }
}
</script>

<style scoped>
/* 全屏背景：保留原始色彩 + 轻微全局蒙版（统一色调） */
.login-page {
  width: 100vw;
  height: 100vh;
  background: url("/images/login.jpg") no-repeat center;
  background-size: cover;
  display: flex;
  justify-content: flex-end; 
  align-items: center;
  position: relative;
  margin: 0;
  padding: 0;
  padding-right: 15%; 
  box-sizing: border-box;
  /* 关键：全局轻微蒙版，让背景色调更统一，方便卡片融合 */
  &::before {
    content: "";
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: rgba(139, 0, 0, 0.15); /* 和背景同色系的浅蒙版 */
    z-index: 1;
  }
}

/* 登录卡片：核心融合样式 */
.login-card {
  position: relative;
  z-index: 10;
  width: 100%;
  max-width: 450px; /* 保持卡片大小不变 */
  /* 1. 色彩匹配：提取背景的暗红，做低透明度渐变（从深到浅） */
  background: linear-gradient(
    135deg, 
    rgba(153, 10, 10, 0.08) 0%,  /* 背景暗红米底，低透明度 */
    rgba(175, 3, 3, 0.1) 100% /* 轻微渐变，增加层次 */
  );
  /* 2. 毛玻璃效果：让卡片穿透背景，过渡自然 */
  backdrop-filter: blur(15px); /* 模糊值加大，融合感更强 */
  -webkit-backdrop-filter: blur(15px); /* 兼容webkit内核 */
  padding: 60px 50px;
  border-radius: 24px;
  /* 3. 阴影：用同色系阴影，避免生硬的黑色阴影 */
  box-shadow: 0 10px 40px rgba(80, 0, 0, 0.25);
  /* 4. 边框：极细的同色系半透明边框，弱化卡片边缘 */
  border: 1px solid rgba(255, 255, 255, 0.18);
  box-sizing: border-box;
  /* 5. 轻微内发光：让边缘和背景“融”在一起 */
  box-shadow: 
    0 10px 40px rgba(80, 0, 0, 0.25),
    inset 0 1px 0 rgba(255, 255, 255, 0.1);
}

/* 标题区域：字体调大 + 白色文字 */
.card-header {
  text-align: center;
  margin-bottom: 45px;
}
.title-decoration h2 {
  font-size: 36px;
  color: #ffffff;
  margin-bottom: 12px;
  font-weight: 600;
  letter-spacing: 3px;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
}
.card-header p {
  font-size: 18px;
  color: #fff8e1;
  letter-spacing: 2px;
}

/* 输入框：占位符灰色 + 字体调大 */
.login-input {
  border-radius: 10px;
  background: rgba(255, 255, 255, 0.15);
  border: 1px solid rgba(255, 255, 255, 0.2);
  color: #ffffff;
  font-size: 18px;
  height: 55px;
}
.login-input ::v-deep .el-input__inner::placeholder {
  color: #cccccc;
  opacity: 1;
  font-size: 18px;
}
.login-input:focus {
  border-color: #d4a017;
  box-shadow: 0 0 0 2px rgba(212, 160, 23, 0.2);
  background: rgba(255, 255, 255, 0.2);
}
.login-input ::v-deep .el-input__icon {
  color: #e0e0e0;
  font-size: 20px;
}

/* 登录类型：字体调大 + 白色边框 */
.login-type {
  display: flex;
  justify-content: center;
  gap: 30px;
  margin: 10px 0 20px;
}
.radio-item {
  padding: 10px 25px;
  border-radius: 8px;
  background: rgba(255, 255, 255, 0.1);
  border: 1px solid rgba(255, 255, 255, 0.2) !important;
  color: #ffffff;
  font-size: 18px;
}
.el-radio__input.is-checked + .el-radio__label {
  color: #ffd700;
}
.el-radio__input.is-checked .el-radio__inner {
  background-color: #d4a017;
  border-color: #d4a017;
}
::v-deep .el-radio__label {
  color: #ffffff !important;
  font-size: 18px !important;
}
::v-deep .el-radio__inner {
  width: 18px;
  height: 18px;
}

/* 记住我 + 忘记密码：字体调大 */
.form-option {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  font-size: 18px;
}
.remember-checkbox .el-checkbox__label {
  color: #ffffff;
  font-size: 18px;
}
.remember-checkbox .el-checkbox__input.is-checked .el-checkbox__inner {
  background-color: #d4a017;
  border-color: #d4a017;
}
::v-deep .el-checkbox__inner {
  width: 18px;
  height: 18px;
}
.forgot-btn {
  color: #ffd700;
  padding: 0;
  font-size: 18px;
}
.forgot-btn:hover {
  color: #ffffff;
}

/* 登录按钮：字体调大 + 红金渐变 */
.login-btn {
  width: 100%;
  height: 60px;
  border-radius: 12px;
  font-size: 22px;
  font-weight: 600;
  letter-spacing: 4px;
  color: #ffffff;
  background: linear-gradient(135deg, #d4a017 0%, #ffd700 100%);
  border: none;
  transition: all 0.3s ease;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.2);
}
.login-btn:hover {
  transform: translateY(-3px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.3);
  background: linear-gradient(135deg, #ffd700 0%, #fffacd 100%);
  color: #8b0000;
}

/* 注册区域：字体调大 */
.register-row {
  text-align: center;
  margin-top: 25px;
  color: #fff8e1;
  font-size: 18px;
}
.register-btn {
  color: #ffd700;
  padding: 0;
  font-weight: 500;
  font-size: 18px;
}
.register-btn:hover {
  color: #ffffff;
}

/* 表单间距优化 */
.login-form .el-form-item {
  margin-bottom: 28px;
}
</style>