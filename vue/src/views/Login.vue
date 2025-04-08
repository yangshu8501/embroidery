<template>
  <div class="login-container">
    <el-card class="login-card">
      <div class="login-header">
        <h2>登录</h2>
        <p>欢迎回来，请登录您的账号</p>
      </div>
      
      <el-form :model="loginForm" :rules="rules" ref="loginForm" label-width="0">
        <el-form-item prop="username">
          <el-input 
            v-model="loginForm.username"
            prefix-icon="el-icon-user"
            placeholder="用户名">
          </el-input>
        </el-form-item>
        
        <el-form-item prop="password">
          <el-input 
            v-model="loginForm.password"
            prefix-icon="el-icon-lock"
            type="password"
            placeholder="密码"
            @keyup.enter.native="handleLogin">
          </el-input>
          <el-radio v-model="loginForm.radio" label="1">用户登录</el-radio>
          <el-radio v-model="loginForm.radio" label="2">继承人登录</el-radio>
        </el-form-item>

        <!-- <div class="form-options">
          <el-checkbox v-model="loginForm.remember">记住我</el-checkbox>
          <el-button type="text" @click="$router.push('/forgot-password')">忘记密码？</el-button>
        </div> -->

        <el-form-item>
          <el-button 
            type="primary" 
            :loading="loading"
            class="login-button"
            @click="handleLogin">
            登录
          </el-button>
        </el-form-item>

        <div class="register-link">
          还没有账号？
          <el-button type="text" @click="$router.push('/register')">立即注册</el-button>
        </div>
      </el-form>

      <!-- <div class="social-login">
        <div class="divider">
          <span>其他登录方式</span>
        </div>
        <div class="social-icons">
          <el-button circle icon="el-icon-chat-dot-round"></el-button>
          <el-button circle icon="el-icon-share"></el-button>
          <el-button circle icon="el-icon-mobile"></el-button>
        </div>
      </div> -->
    </el-card>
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
        radio:'1',
        remember: false
      },
      rules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 3, max: 20, message: '长度在 3 到 20 个字符', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 1, max: 20, message: '长度在 6 到 20 个字符', trigger: 'blur' }
        ]
      },
      loading: false
    }
  },
  methods: {
    ...mapActions(['login']),
    async handleLogin() {
      try {
        await this.$refs.loginForm.validate()
        this.loading = true
        console.log("--------------------");
        
        const response = await this.$http.post('/user/login', {
          username: this.loginForm.username,
          password: this.loginForm.password,
          radio:this.loginForm.radio
        })

        if (response.data.code === 200) {
          console.log("Login response:", response.data);
          
          const { token, user } = response.data.data
          console.log("Received token:", token);
          
          // 检查token格式
          if (!token || typeof token !== 'string') {
            throw new Error('Invalid token format')
          }
          
          await this.login({ token, user })
          
          this.$message.success('登录成功')
          
          // 获取重定向地址或默认跳转到首页
          const redirect = this.$route.query.redirect || '/'
          this.$router.push(redirect)
        }else{
          this.$message.error(response?.data?.message);
        }
      } catch (error) {
        this.$message.error(error.response?.data?.message || '登录失败')
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.login-container {
  min-height: calc(100vh - 120px);
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f7fa;
  padding: 20px;
}

.login-card {
  width: 100%;
  max-width: 400px;
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.login-header h2 {
  margin: 0 0 10px;
  color: #2c3e50;
  font-size: 24px;
}

.login-header p {
  margin: 0;
  color: #666;
}

.form-options {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.login-button {
  width: 100%;
}

.register-link {
  text-align: center;
  margin-top: 20px;
  color: #666;
}

.social-login {
  margin-top: 30px;
}

.divider {
  display: flex;
  align-items: center;
  text-align: center;
  margin-bottom: 20px;
}

.divider::before,
.divider::after {
  content: '';
  flex: 1;
  border-bottom: 1px solid #dcdfe6;
}

.divider span {
  padding: 0 10px;
  color: #909399;
  font-size: 14px;
}

.social-icons {
  display: flex;
  justify-content: center;
  gap: 15px;
}

.social-icons .el-button {
  font-size: 20px;
  color: #909399;
}

.social-icons .el-button:hover {
  color: #409EFF;
}
</style> 