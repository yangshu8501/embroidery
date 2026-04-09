<template>
  <div class="post-editor">
    <div class="page-header">
      <h1>发布帖子</h1>
      <el-button @click="$router.back()">返回</el-button>
    </div>

    <el-card class="editor-card">
      <el-form :model="postForm" :rules="rules" ref="postForm" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="postForm.title" placeholder="请输入标题"></el-input>
        </el-form-item>

        <el-form-item label="分类" prop="category">
          <el-select v-model="postForm.category" placeholder="请选择分类">
            <el-option
              v-for="item in categories"
              :key="item.value"
              :label="item.label"
              :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="内容" prop="content">
          <el-input
            type="textarea"
            v-model="postForm.content"
            :rows="10"
            placeholder="请输入内容">
          </el-input>
        </el-form-item>

        <el-form-item label="标签" prop="tags">
          <el-select
            v-model="postForm.tags"
            multiple
            filterable
            allow-create
            default-first-option
            placeholder="请选择标签">
            <el-option
              v-for="tag in commonTags"
              :key="tag"
              :label="tag"
              :value="tag">
            </el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="图片">
          <el-upload
            class="image-uploader"
            action="/admin/upload/image"
            :show-file-list="false"
            :on-success="handleImageSuccess"
            :before-upload="beforeImageUpload"
            :headers="uploadHeaders">
            <img v-if="postForm.image" :src="postForm.image" class="preview-image">
            <i v-else class="el-icon-plus image-uploader-icon"></i>
          </el-upload>
        </el-form-item>

        <!-- 新增：视频上传模块 -->
        <el-form-item label="视频">
          <el-upload
            class="video-uploader"
            action="/admin/upload/video"  
            :show-file-list="false"     
            :on-success="handleVideoSuccess"  
            :before-upload="beforeVideoUpload" 
            :headers="uploadHeaders">   <!-- 带token认证 -->
            <!-- 视频预览/上传按钮 -->
            <div v-if="postForm.video" class="video-preview">
              <video :src="postForm.video" width="200" height="150" controls></video>
            </div>
            <div v-else class="video-uploader-icon">
              <i class="el-icon-video-camera"></i>
              <p>点击上传视频</p>
            </div>
          </el-upload>
          <div class="upload-tip">支持mp4格式，文件不超过500MB</div>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="loading">发布</el-button>
          <el-button @click="$router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 发布提示 -->
    <el-card class="tips-card">
      <div slot="header">
        <span>发布提示</span>
      </div>
      <ul class="tips-list">
        <li>标题应简洁明了，突出主题</li>
        <li>内容应详细描述，可以包含图片</li>
        <li>选择合适的分类和标签，有助于他人发现</li>
        <li>遵守社区规则，文明发言</li>
        <li>发布前请仔细检查内容</li>
      </ul>
    </el-card>
  </div>
</template>

<script>
import { mapState } from 'vuex'

export default {
  name: 'CommunityPost',
  data() {
    return {
      postForm: {
        title: '',
        category: '',
        content: '',
        tags: [],
        image: '',
        video:''
      },
      rules: {
        title: [
          { required: true, message: '请输入标题', trigger: 'blur' },
          { min: 2, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
        ],
        category: [
          { required: true, message: '请选择分类', trigger: 'change' }
        ],
        content: [
          { required: true, message: '请输入内容', trigger: 'blur' },
          { min: 10, max: 5000, message: '长度在 10 到 5000 个字符', trigger: 'blur' }
        ],
        tags: [
          { type: 'array', max: 5, message: '最多选择5个标签', trigger: 'change' }
        ]
      },
      categories: [
        { value: '讨论', label: '讨论' },
        { value: '问答', label: '问答' },
        { value: '分享', label: '分享' },
        { value: '活动', label: '活动' },
        { value: '其他', label: '其他' }
      ],
      commonTags: [
        '刺绣文化',
        '传统工艺',
        '文化传承',
        '手工艺',
        '民俗文化',
        '文化体验',
        '技艺交流',
        '文化保护'
      ],
      loading: false
    }
  },
  computed: {
    ...mapState(['token']),
    uploadHeaders() {
      return {
        Authorization: `Bearer ${this.token}`
      }
    }
  },
  methods: {
    async handleSubmit() {
      try {
        await this.$refs.postForm.validate()
        this.loading = true
        console.log('要发布的帖子数据：', this.postForm)

        const response = await this.$http.post('/community/posts', this.postForm)
        if (response.data.code === 200) {
          this.$message.success('发布成功')
          this.$router.push('/community/posts/' + response.data.data.id)
        }
      } catch (error) {
        this.$message.error(error.response?.data?.message || '发布失败')
      } finally {
        this.loading = false
      }
    },
    handleImageSuccess(response) {
      if (response.code === 200) {
        this.postForm.image = response.data.url
      } else {
        this.$message.error('图片上传失败')
      }
    },
    beforeImageUpload(file) {
      const isImage = file.type.startsWith('image/')
      const isLt10M = file.size / 1024 / 1024 < 10

      if (!isImage) {
        this.$message.error('只能上传图片文件!')
      }
      if (!isLt10M) {
        this.$message.error('图片大小不能超过 10MB!')
      }
      return isImage && isLt10M
    },
    // 新增：视频上传成功回调
    handleVideoSuccess(response) {
      if (response.code === 200) {
        this.postForm.video = response.data.url  // 把后端返回的视频地址存起来
        this.$message.success('视频上传成功')
      } else {
        this.$message.error('视频上传失败')
      }
    },
    // 新增：视频上传前校验
    beforeVideoUpload(file) {
    const isVideo = file.type.startsWith('video/')  
    const isLt500M = file.size / 1024 / 1024 < 500 

    if (!isVideo) {
      this.$message.error('只能上传视频文件!')
    }
    if (!isLt500M) {
      this.$message.error('视频大小不能超过 500MB!') 
    }
    return isVideo && isLt500M  
  }
  }
}
</script>

<style scoped>
.post-editor {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h1 {
  margin: 0;
  font-size: 24px;
  color: #2c3e50;
}

.editor-card {
  margin-bottom: 20px;
}

.image-uploader {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  width: 200px;
  height: 200px;
}

.image-uploader:hover {
  border-color: #409EFF;
}

.image-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 200px;
  height: 200px;
  line-height: 200px;
  text-align: center;
}

.preview-image {
  width: 200px;
  height: 200px;
  display: block;
  object-fit: cover;
}

.tips-card {
  margin-top: 20px;
}

.tips-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.tips-list li {
  padding: 8px 0;
  color: #666;
  border-bottom: 1px solid #eee;
}

.tips-list li:last-child {
  border-bottom: none;
}

.tips-list li:before {
  content: "•";
  color: #409EFF;
  font-weight: bold;
  margin-right: 8px;
}

/* 新增视频上传样式 */
.video-uploader {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  width: 200px;
  height: 150px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.video-uploader:hover {
  border-color: #409EFF;
}

.video-uploader-icon {
  text-align: center;
  color: #8c939d;
}

.video-uploader-icon i {
  font-size: 28px;
  margin-bottom: 8px;
  display: block;
}

.video-preview {
  width: 200px;
  height: 150px;
}

.upload-tip {
  margin-top: 8px;
  font-size: 12px;
  color: #999;
}
</style> 