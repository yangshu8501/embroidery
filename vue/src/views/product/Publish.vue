<template>
  <div class="publish-page">
    <div class="container">
      <div class="publish-card">
        <h2 class="title">传承人发布产品</h2>

        <el-form :model="form" label-width="120px" class="publish-form">
          <el-form-item label="产品名称">
            <el-input v-model="form.name" placeholder="如：苏绣手帕" />
          </el-form-item>

          <!-- 图片上传 -->
          <el-form-item label="产品图片">
            <input
              ref="fileInput"
              type="file"
              accept="image/*"
              style="display: none"
              @change="handleLocalImage"
            />
            <el-button type="primary" size="small" @click="$refs.fileInput.click()">
              本地上传图片
            </el-button>

            <div v-if="localImageUrl" class="mt-3">
              <el-image :src="localImageUrl" style="width: 120px; height: 120px; object-fit: cover; border-radius: 8px;" />
            </div>
          </el-form-item>

          <el-form-item label="产品分类">
            <el-input v-model="form.category" placeholder="如：日用品" />
          </el-form-item>

          <el-form-item label="地区">
            <el-input v-model="form.region" placeholder="如：苏州市" />
          </el-form-item>

          <el-form-item label="价格">
            <el-input v-model="form.price" placeholder="如：0.30" />
          </el-form-item>

          <el-form-item label="库存">
            <el-input v-model="form.stock" placeholder="库存数量" />
          </el-form-item>

          <el-form-item label="销量">
            <el-input v-model="form.sales" placeholder="初始销量（默认0）" />
          </el-form-item>

          <el-form-item label="产品描述">
            <el-input type="textarea" v-model="form.description" :rows="3" placeholder="如：苏绣手工刺绣手帕..." />
          </el-form-item>

          <el-form-item label="材料工艺">
            <el-input v-model="form.materials" placeholder="如：真丝面料、彩色桑蚕丝线" />
          </el-form-item>

          <el-form-item label="制作传承人">
            <el-input v-model="form.inheritor" placeholder="如：卢福英" />
          </el-form-item>

          <el-form-item>
            <!-- 🔥 关键：没上传图片就不能点发布 -->
            <el-button type="primary" @click="submitProduct" block :disabled="!form.coverImage">
              确认发布产品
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
  name: "ProductPublish",
  data() {
    return {
      localImageUrl: "",
      form: {
        name: "",
        coverImage: "",
        category: "",
        region: "",
        price: "",
        stock: "",
        sales: 0,
        description: "",
        materials: "",
        inheritor: "",
        status: 1
      },
    };
  },
  methods: {
    // 🔥 完全修复版：上传图片并赋值
    async handleLocalImage(event) {
      const file = event.target.files[0];
      if (!file) return;

      // 本地预览
      this.localImageUrl = URL.createObjectURL(file);

      const formData = new FormData();
      formData.append("file", file);

      try {
        const res = await this.$http.post("http://localhost:8080/admin/upload", formData, {
          headers: { "Content-Type": "multipart/form-data" }
        });

        console.log("上传返回：", res.data); // 看控制台是否正确

        // ✅ 你的后端返回格式是 { code:200, data: { url:"xxx" } }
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

    async submitProduct() {
      if (!this.form.name) {
        this.$message.warning("请输入产品名称");
        return;
      }
      if (!this.form.price) {
        this.$message.warning("请输入价格");
        return;
      }

      // 🔥 最终校验：必须有图片
      if (!this.form.coverImage) {
        this.$message.warning("请先上传产品图片");
        return;
      }

      try {
        await this.$http.post("/product/publish", this.form);
        this.$message.success("产品发布成功！");
        this.$router.push("/product/list");
      } catch (err) {
        console.error("发布失败", err);
        this.$message.error("发布失败");
      }
    },
  },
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