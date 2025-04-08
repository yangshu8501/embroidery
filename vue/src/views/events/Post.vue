<template>
  <div class="event-post">
    <div class="page-header">
      <h1>发布活动</h1>
      <el-breadcrumb separator="/">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/events' }">活动资讯</el-breadcrumb-item>
        <el-breadcrumb-item>发布活动</el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <el-card class="post-form">
      <el-form 
        ref="form" 
        :model="form" 
        :rules="rules" 
        label-width="100px"
        class="event-form">
        <!-- 基本信息 -->
        <el-form-item label="活动标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入活动标题"></el-input>
        </el-form-item>

        <el-form-item label="活动类型" prop="category">
          <el-select v-model="form.category" placeholder="请选择活动类型">
            <el-option
              v-for="item in categories"
              :key="item.value"
              :label="item.label"
              :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="活动时间" prop="time">
          <el-date-picker
            v-model="form.time"
            type="datetimerange"
            range-separator="至"
            start-placeholder="开始时间"
            end-placeholder="结束时间"
            :picker-options="pickerOptions">
          </el-date-picker>
        </el-form-item>

        <el-form-item label="活动地点" prop="location">
          <el-input v-model="form.location" placeholder="请输入活动地点"></el-input>
        </el-form-item>

        <el-form-item label="参与人数" prop="participants">
          <el-input-number 
            v-model="form.maxParticipants" 
            :min="1" 
            :max="1000"
            placeholder="请输入最大参与人数">
          </el-input-number>
        </el-form-item>

        <!-- 活动图片 -->
        <el-form-item label="活动图片" prop="images">
          <el-upload
            class="image-uploader"
            action="/api/upload"
            :headers="uploadHeaders"
            :show-file-list="true"
            :on-success="handleImageSuccess"
            :before-upload="beforeImageUpload"
            multiple
            :limit="5">
            <i class="el-icon-plus"></i>
            <div slot="tip" class="el-upload__tip">只能上传jpg/png文件，且不超过2MB</div>
          </el-upload>
        </el-form-item>

        <!-- 活动介绍 -->
        <el-form-item label="活动介绍" prop="description">
          <el-input
            type="textarea"
            v-model="form.description"
            :rows="4"
            placeholder="请输入活动介绍">
          </el-input>
        </el-form-item>

        <!-- 活动详情 -->
        <el-form-item label="活动详情" prop="content">
          <el-input
            type="textarea"
            v-model="form.content"
            :rows="6"
            placeholder="请输入活动详情">
          </el-input>
        </el-form-item>

        <!-- 活动流程 -->
        <el-form-item label="活动流程" prop="schedule">
          <div v-for="(step, index) in form.schedule" :key="index" class="schedule-item">
            <el-row :gutter="10">
              <el-col :span="8">
                <el-time-picker
                  v-model="step.time"
                  placeholder="选择时间"
                  format="HH:mm"
                  value-format="HH:mm">
                </el-time-picker>
              </el-col>
              <el-col :span="14">
                <el-input v-model="step.content" placeholder="请输入流程内容"></el-input>
              </el-col>
              <el-col :span="2">
                <el-button 
                  type="text" 
                  @click="removeScheduleStep(index)"
                  v-if="form.schedule.length > 1">
                  <i class="el-icon-delete"></i>
                </el-button>
              </el-col>
            </el-row>
          </div>
          <el-button type="text" @click="addScheduleStep">
            <i class="el-icon-plus"></i> 添加流程
          </el-button>
        </el-form-item>

        <!-- 注意事项 -->
        <el-form-item label="注意事项" prop="notices">
          <div v-for="(notice, index) in form.notices" :key="index" class="notice-item">
            <el-row :gutter="10">
              <el-col :span="22">
                <el-input v-model="notice" placeholder="请输入注意事项"></el-input>
              </el-col>
              <el-col :span="2">
                <el-button 
                  type="text" 
                  @click="removeNotice(index)"
                  v-if="form.notices.length > 1">
                  <i class="el-icon-delete"></i>
                </el-button>
              </el-col>
            </el-row>
          </div>
          <el-button type="text" @click="addNotice">
            <i class="el-icon-plus"></i> 添加注意事项
          </el-button>
        </el-form-item>

        <!-- 提交按钮 -->
        <el-form-item>
          <el-button type="primary" @click="submitForm" :loading="submitting">发布活动</el-button>
          <el-button @click="cancelForm">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import { mapState } from 'vuex'

export default {
  name: 'EventPost',
  data() {
    return {
      form: {
        title: '',
        category: '',
        time: [],
        location: '',
        maxParticipants: 50,
        images: [],
        description: '',
        content: '',
        schedule: [
          { time: '', content: '' }
        ],
        notices: ['']
      },
      categories: [
        { value: 'workshop', label: '工作坊' },
        { value: 'exhibition', label: '展览' },
        { value: 'performance', label: '表演' },
        { value: 'lecture', label: '讲座' },
        { value: 'competition', label: '比赛' },
        { value: 'other', label: '其他' }
      ],
      rules: {
        title: [
          { required: true, message: '请输入活动标题', trigger: 'blur' },
          { min: 2, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
        ],
        category: [
          { required: true, message: '请选择活动类型', trigger: 'change' }
        ],
        time: [
          { required: true, message: '请选择活动时间', trigger: 'change' }
        ],
        location: [
          { required: true, message: '请输入活动地点', trigger: 'blur' }
        ],
        maxParticipants: [
          { required: true, message: '请输入参与人数', trigger: 'blur' }
        ],
        images: [
          { required: true, message: '请上传活动图片', trigger: 'change' }
        ],
        description: [
          { required: true, message: '请输入活动介绍', trigger: 'blur' },
          { min: 10, max: 200, message: '长度在 10 到 200 个字符', trigger: 'blur' }
        ],
        content: [
          { required: true, message: '请输入活动详情', trigger: 'blur' },
          { min: 50, max: 2000, message: '长度在 50 到 2000 个字符', trigger: 'blur' }
        ]
      },
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() < Date.now() - 8.64e7 // 不能选择过去的日期
        }
      },
      submitting: false
    }
  },
  computed: {
    ...mapState({
      token: state => state.auth.token
    }),
    uploadHeaders() {
      return {
        Authorization: `Bearer ${this.token}`
      }
    }
  },
  methods: {
    handleImageSuccess(response, file) {
      this.form.images.push(response.data.url)
    },
    beforeImageUpload(file) {
      const isImage = file.type.startsWith('image/')
      const isLt2M = file.size / 1024 / 1024 < 2

      if (!isImage) {
        this.$message.error('只能上传图片文件!')
        return false
      }
      if (!isLt2M) {
        this.$message.error('图片大小不能超过 2MB!')
        return false
      }
      return true
    },
    addScheduleStep() {
      this.form.schedule.push({ time: '', content: '' })
    },
    removeScheduleStep(index) {
      this.form.schedule.splice(index, 1)
    },
    addNotice() {
      this.form.notices.push('')
    },
    removeNotice(index) {
      this.form.notices.splice(index, 1)
    },
    submitForm() {
      this.$refs.form.validate(async (valid) => {
        if (valid) {
          this.submitting = true
          try {
            const [startTime, endTime] = this.form.time
            const eventData = {
              ...this.form,
              startTime,
              endTime
            }
            await this.$http.post('/events', eventData)
            this.$message.success('活动发布成功')
            this.$router.push('/events')
          } catch (error) {
            this.$message.error('活动发布失败')
          } finally {
            this.submitting = false
          }
        }
      })
    },
    cancelForm() {
      this.$router.push('/events')
    }
  }
}
</script>

<style scoped>
.event-post {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.page-header {
  margin-bottom: 20px;
}

.page-header h1 {
  margin: 0 0 10px;
  font-size: 24px;
  color: #2c3e50;
}

.post-form {
  margin-bottom: 20px;
}

.event-form {
  max-width: 700px;
  margin: 0 auto;
}

.image-uploader {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  width: 178px;
  height: 178px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.image-uploader:hover {
  border-color: #409EFF;
}

.image-uploader i {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  line-height: 178px;
  text-align: center;
}

.el-upload__tip {
  margin-top: 10px;
  color: #666;
  font-size: 12px;
}

.schedule-item,
.notice-item {
  margin-bottom: 10px;
}

.schedule-item:last-child,
.notice-item:last-child {
  margin-bottom: 0;
}
</style> 