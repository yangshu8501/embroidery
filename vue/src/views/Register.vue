<template>
  <div class="register-container">
    <el-card class="register-card">
      <div class="register-header">
        <h2>注册账号</h2>
        <p>欢迎加入我们，请填写以下信息</p>
      </div>
      
      <el-form :model="registerForm" :rules="rules" ref="registerForm" label-width="0">
        <el-form-item prop="username">
          <el-input 
            v-model="registerForm.username"
            prefix-icon="el-icon-user"
            placeholder="用户名">
          </el-input>
        </el-form-item>
        
        <el-form-item prop="email">
          <el-input 
            v-model="registerForm.email"
            prefix-icon="el-icon-message"
            placeholder="邮箱">
          </el-input>
        </el-form-item>
        
        <el-form-item prop="password">
          <el-input 
            v-model="registerForm.password"
            prefix-icon="el-icon-lock"
            type="password"
            placeholder="密码">
          </el-input>
        </el-form-item>

        <el-form-item prop="confirmPassword">
          <el-input 
            v-model="registerForm.confirmPassword"
            prefix-icon="el-icon-lock"
            type="password"
            placeholder="确认密码">
          </el-input>
          <el-radio v-model="registerForm.radio" label="1">用户注册</el-radio>
          <el-radio v-model="registerForm.radio" label="2">继承人注册</el-radio>
        </el-form-item>

        <el-form-item>
          <el-button 
            type="primary" 
            :loading="loading"
            class="register-button"
            @click="handleRegister">
            注册
          </el-button>
        </el-form-item>

        <div class="login-link">
          已有账号？
          <el-button type="text" @click="$router.push('/login')">立即登录</el-button>
        </div>
      </el-form>

      <div class="agreement">
        <p>注册即表示同意
          <el-button type="text">用户协议</el-button>
          和
          <el-button type="text">隐私政策</el-button>
        </p>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'Register',
  data() {
    // 密码验证规则
    const validatePass = (rule, value, callback) => {
      if (value === '') {
        callback(new Error('请输入密码'))
      } else {
        if (this.registerForm.confirmPassword !== '') {
          this.$refs.registerForm.validateField('confirmPassword')
        }
        callback()
      }
    }
    // 确认密码验证规则
    const validatePass2 = (rule, value, callback) => {
      if (value === '') {
        callback(new Error('请再次输入密码'))
      } else if (value !== this.registerForm.password) {
        callback(new Error('两次输入密码不一致!'))
      } else {
        callback()
      }
    }
    // 邮箱验证规则
    const validateEmail = (rule, value, callback) => {
      const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
      if (value === '') {
        callback(new Error('请输入邮箱地址'))
      } else if (!emailRegex.test(value)) {
        callback(new Error('请输入有效的邮箱地址'))
      } else {
        callback()
      }
    }

    return {
      registerForm: {
        username: '',
        email: '',
        password: '',
        confirmPassword: '',
        radio:'1'
      },
      rules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 3, max: 20, message: '长度在 3 到 20 个字符', trigger: 'blur' }
        ],
        email: [
          { required: true, trigger: 'blur', validator: validateEmail }
        ],
        password: [
          { required: true, validator: validatePass, trigger: 'blur' },
          { min: 6, max: 20, message: '长度在 6 到 20 个字符', trigger: 'blur' }
        ],
        confirmPassword: [
          { required: true, validator: validatePass2, trigger: 'blur' }
        ]
      },
      loading: false
    }
  },
  methods: {
    async handleRegister() {
      try {
        await this.$refs.registerForm.validate()
        this.loading = true
        
        const response = await this.$http.post('/user/register', {
          username: this.registerForm.username,
          email: this.registerForm.email,
          password: this.registerForm.password,
          radio:this.registerForm.radio
        })

        if (response.data.code === 200) {
          this.$message.success('注册成功')
          this.$router.push('/login')
        }else{
          this.$message.error(response?.data?.message || '注册失败')
        }
      } catch (error) {
        this.$message.error(error.response?.data?.message || '注册失败')
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.register-container {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f7fa;
  padding: 20px;
}

.register-card {
  width: 100%;
  max-width: 400px;
}

.register-header {
  text-align: center;
  margin-bottom: 30px;
}

.register-header h2 {
  margin: 0 0 10px;
  color: #2c3e50;
  font-size: 24px;
}

.register-header p {
  margin: 0;
  color: #666;
}

.register-button {
  width: 100%;
}

.login-link {
  text-align: center;
  margin-top: 20px;
  color: #666;
}

.agreement {
  margin-top: 20px;
  text-align: center;
  color: #666;
  font-size: 14px;
}

.agreement p {
  margin: 0;
}

.el-button--text {
  padding: 0 3px;
}
</style> 