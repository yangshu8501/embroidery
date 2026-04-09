<template>
  <div class="publish-page">
    <div class="container">
      <div class="publish-card">
        <h2 class="title">发布文化活动</h2>

        <el-form :model="form" label-width="130px" class="publish-form">
          <el-form-item label="活动标题">
            <el-input v-model="form.title" placeholder="如：非遗刺绣体验" />
          </el-form-item>

          <el-form-item label="活动类别">
            <el-select v-model="form.category" placeholder="请选择活动类别">
              <el-option label="刺绣体验" value="刺绣体验" />
              <el-option label="非遗讲座" value="非遗讲座" />
              <el-option label="手工工坊" value="手工工坊" />
              <el-option label="文化展览" value="文化展览" />
              <el-option label="其他" value="其他" />
            </el-select>
          </el-form-item>

          <!-- 🔥 完全复制产品发布的上传控件 -->
          <el-form-item label="活动封面">
            <input
              ref="fileInput"
              type="file"
              accept="image/*"
              style="display: none"
              @change="handleLocalImage"
            />
            <el-button type="primary" size="small" @click="$refs.fileInput.click()">
              本地上传封面
            </el-button>

            <div v-if="localImageUrl" class="mt-3">
              <el-image :src="localImageUrl" style="width: 200px; height: 150px; object-fit: cover; border-radius: 8px;" />
            </div>
          </el-form-item>

          <el-form-item label="活动描述">
            <el-input type="textarea" v-model="form.description" :rows="3" placeholder="请输入活动详细介绍" />
          </el-form-item>

          <el-form-item label="活动地点">
            <el-input v-model="form.location" placeholder="活动举办地点" />
          </el-form-item>

          <el-form-item label="最大参与人数">
            <el-input-number v-model="form.maxParticipants" :min="1" :max="1000" />
          </el-form-item>

          <el-form-item label="开始时间">
            <el-date-picker
              v-model="form.startTime"
              type="datetime"
              format="yyyy-MM-dd HH:mm"
              value-format="yyyy-MM-dd HH:mm:ss"
              placeholder="选择开始时间"
            />
          </el-form-item>

          <el-form-item label="结束时间">
            <el-date-picker
              v-model="form.endTime"
              type="datetime"
              format="yyyy-MM-dd HH:mm"
              value-format="yyyy-MM-dd HH:mm:ss"
              placeholder="选择结束时间"
            />
          </el-form-item>

          <el-form-item label="主办方">
            <el-input v-model="form.organizer" placeholder="主办方名称" />
          </el-form-item>

          <el-form-item label="联系方式">
            <el-input v-model="form.contact" placeholder="联系电话/微信" />
          </el-form-item>

          <el-form-item>
            <el-button type="primary" @click="submitActivity" block :disabled="!form.coverImage">
              确认发布活动
            </el-button>

            <p style="margin-top:8px;font-size:12px;color:#f56c6c" v-if="!form.coverImage">
              请先上传图片再发布
            </p>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "ActivityPublish",
  data() {
    return {
      localImageUrl: "",
      form: {
        title: "",
        category: "",
        coverImage: "",
        description: "",
        location: "",
        maxParticipants: 30,
        startTime: "",
        endTime: "",
        organizer: "",
        contact: "",
        currentParticipants: 0,
        status: 0
      }
    };
  },
  methods: {
    // 🔥 核心修复：使用和产品发布**完全一致**的逻辑，访问绝对地址
    async handleLocalImage(event) {
      const file = event.target.files[0];
      if (!file) return;

      // 1. 本地预览
      this.localImageUrl = URL.createObjectURL(file);

      // 2. 构造FormData
      const formData = new FormData();
      formData.append("file", file);

      try {
        // 🔴 关键：直接写后端真实的绝对地址，避免前端axios拦截器搞事情
        // 和你产品发布的地址一模一样！
        const res = await this.$http.post("http://localhost:8080/admin/upload", formData);

        console.log("上传成功：", res.data);
        if (res.data.code === 200) {
          this.form.coverImage = res.data.data.url;
          this.$message.success("图片上传成功！");
        } else {
          this.$message.error("图片上传失败");
        }
      } catch (err) {
        this.$message.error("上传请求失败");
        console.error(err);
      }
    },

    async submitActivity() {
      if (!this.form.title) {
        this.$message.warning("请输入活动标题");
        return;
      }
      if (!this.form.coverImage) {
        this.$message.warning("请先上传活动封面");
        return;
      }

      try {
        await this.$http.post("/activities/publish", this.form);
        this.$message.success("活动发布成功！");
        this.$router.push("/events");
      } catch (err) {
        console.error("发布失败", err);
        this.$message.error("发布失败");
      }
    }
  }
};
</script>

<style scoped>
.publish-page {
  padding: 60px 0;
  background: #f5f7fa;
  min-height: calc(100vh - 100px);
}
.container {
  max-width: 850px;
  margin: 0 auto;
}
.publish-card {
  background: #fff;
  padding: 45px 40px;
  border-radius: 20px;
  box-shadow: 0 6px 25px rgba(0, 0, 0, 0.07);
}
.title {
  text-align: center;
  font-size: 26px;
  font-weight: bold;
  margin-bottom: 40px;
  color: #333;
}
.publish-form {
  max-width: 700px;
  margin: 0 auto;
}
</style>