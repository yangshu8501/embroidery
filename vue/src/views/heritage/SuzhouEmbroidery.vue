<template>
  <div class="embroidery-detail">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb" style="margin-bottom: 20px;">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/heritage' }">刺绣文化</el-breadcrumb-item>
      <el-breadcrumb-item><i class="el-icon-location-outline" style="margin-right:4px;color:#4299e1"></i>苏绣 · 江苏苏州</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="page-header">
      <h1>
        <span class="jiangsu-tag">江南刺绣</span>
        苏绣（江苏苏州）- 刺绣文化详情
      </h1>
      <el-button @click="$router.push('/heritage')" type="primary" icon="el-icon-back" class="back-btn">
        返回刺绣列表
      </el-button>
    </div>

    <!-- 主视觉图（点击查看高清） -->
    <div class="main-visual">
      <img 
        src="https://n.sinaimg.cn/sinacn20110/315/w690h425/20200303/597e-iqfqmat7166178.jpg" 
        alt="苏绣代表作展示" 
        class="main-img"
        @click="openPreview('https://n.sinaimg.cn/sinacn20110/315/w690h425/20200303/597e-iqfqmat7166178.jpg', '苏绣代表作展示')"
        onerror="this.src='https://picsum.photos/800/400?random=5'"
      />
    </div>

    <!-- 江南文化标签栏 -->
    <div class="culture-tags">
      <el-tag type="danger" size="medium">国家级刺绣</el-tag>
      <el-tag type="success" size="medium">江南文化瑰宝</el-tag>
      <el-tag type="info" size="medium">苏州工艺</el-tag>
      <el-tag type="warning" size="medium">东方艺术明珠</el-tag>
    </div>

    <el-card class="detail-card">
      <div slot="header" class="card-header">
        <i class="el-icon-time" style="margin-right:8px"></i>
        <span>苏绣历史渊源 · 江南文脉</span>
      </div>
      <div class="history-content">
        <p>苏绣发源于**江苏苏州**，植根于江南水乡文脉，始于春秋时期，距今已有2000多年历史，是吴文化最璀璨的艺术瑰宝。</p>
        <p>明清时期达到鼎盛，苏州“家家养蚕，户户刺绣”，作为宫廷贡品与东方艺术代表远销海外，凭借精细雅致的风格被誉为“东方明珠”。</p>
        <p>2006年苏绣入选第一批国家级非物质文化遗产，是江南温婉雅致审美与匠人精神的完美体现。</p>
      </div>
    </el-card>

    <el-card class="detail-card" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <i class="el-icon-s-data" style="margin-right:8px"></i>
        <span>苏绣工艺特色 · 水乡雅韵</span>
      </div>
      <div class="feature-content">
        <ul>
          <li><strong>针法精妙·江南绝技</strong>：拥有40余种经典针法，严守“平、齐、细、密、匀、顺、和、光”八大准则，细腻至极。</li>
          <li><strong>江南题材·温婉灵动</strong>：以水乡、园林、荷花、锦鲤、猫咪、花鸟为核心，尽显苏州灵秀气质。</li>
          <li><strong>色彩清雅·水墨意境</strong>：借鉴吴门画派水墨风格，配色柔和淡雅，层次细腻，完美贴合江南审美。</li>
          <li><strong>以针代笔·书画合一</strong>：将江南书画意境融入刺绣，针线如笔墨，极具文人艺术气息。</li>
        </ul>
      </div>
    </el-card>

    <!-- 新增：苏绣文化寓意板块 -->
    <el-card class="detail-card" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <i class="el-icon-star-on" style="margin-right:8px;color:#4299e1"></i>
        <span>苏绣文化寓意 · 吉祥江南</span>
      </div>
      <div class="culture-meaning">
        <p>苏绣是**江南吉祥文化**的诗意表达，每一幅作品都藏着水乡人民的美好祈愿：</p>
        <div class="meaning-list">
          <div class="meaning-item">
            <h4><i class="el-icon-cat"></i> 猫咪题材</h4>
            <p>苏绣标志性题材，寓意吉祥如意、阖家欢乐，象征江南生活的安逸与美好。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-sunny"></i> 荷花/锦鲤题材</h4>
            <p>江南经典符号，荷谐音“和”，锦鲤象征富贵有余，寓意家庭和睦、年年有余。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-moon"></i> 山水园林题材</h4>
            <p>以苏州园林、江南水乡为原型，寓意宁静致远、福寿绵长，尽显文人雅致情怀。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-user"></i> 花鸟/百鸟朝凤</h4>
            <p>象征富贵吉祥、德才兼备，是江南婚嫁、礼赠的顶级吉祥艺术品。</p>
          </div>
        </div>
      </div>
    </el-card>

    <el-card class="detail-card works-card" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <i class="el-icon-picture" style="margin-right:8px"></i>
        <span>经典代表作品（点击查看高清图）</span>
      </div>
      <div class="works-content">
        <div class="works-list">
          <div class="work-item" @click="openPreview('https://p2.ssl.qhimgs1.com/sdr/400__/t043223493698117de8.jpg', '苏绣 · 《猫》')">
            <div class="work-img-box">
              <img 
                src="https://p2.ssl.qhimgs1.com/sdr/400__/t043223493698117de8.jpg" 
                alt="《猫》" 
                class="work-img"
                onerror="this.src='https://picsum.photos/400/500?random=6'"
              />
              <div class="img-mask">点击查看高清 · 苏绣《猫》</div>
            </div>
            <div class="work-desc">
              <h4>《猫》</h4>
              <p>苏绣大师沈寿经典之作，针法细腻入微，毛发栩栩如生，代表苏绣写实技艺巅峰。</p>
            </div>
          </div>
          <div class="work-item" @click="openPreview('https://p2.ssl.qhimgs1.com/sdr/400__/t04d22e3b5efb116922.jpg', '苏绣 · 《百鸟朝凤》')">
            <div class="work-img-box">
              <img 
                src="https://p2.ssl.qhimgs1.com/sdr/400__/t04d22e3b5efb116922.jpg" 
                alt="《百鸟朝凤》" 
                class="work-img"
                onerror="this.src='https://picsum.photos/400/500?random=7'"
              />
              <div class="img-mask">点击查看高清 · 苏绣《百鸟朝凤》</div>
            </div>
            <div class="work-desc">
              <h4>《百鸟朝凤》</h4>
              <p>苏绣传世经典，色彩清雅柔和，构图精致典雅，尽显江南刺绣的艺术高度。</p>
            </div>
          </div>
        </div>
      </div>
    </el-card>

    <!-- 收藏/分享按钮 → 现在点击有效果！-->
    <div class="btn-group" style="margin-top: 30px; text-align: center;">
      <el-button 
        type="primary" 
        icon="el-icon-star" 
        class="custom-btn"
        :type="isCollected ? 'warning' : 'primary'"
        @click="handleCollect"
      >
        {{ isCollected ? '已收藏' : '收藏' }}
      </el-button>
      <el-button 
        type="success" 
        icon="el-icon-share" 
        class="custom-btn" 
        style="margin-left: 15px;"
        @click="handleShare"
      >
        分享
      </el-button>
    </div>

    <!-- 高清图片预览弹窗 -->
    <el-dialog
      title="作品高清预览"
      :visible.sync="previewVisible"
      width="80%"
      center
      append-to-body
    >
      <div style="text-align:center">
        <img :src="previewImage" alt="高清作品" style="max-width:100%;max-height:70vh;object-fit:contain">
        <p style="margin-top:15px;font-size:16px;color:#666">{{ previewTitle }}</p>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'SuzhouEmbroidery',
  data() {
    return {
      previewVisible: false,
      previewImage: '',
      previewTitle: '',
      // 收藏状态
      isCollected: false,
      // 当前文化内容信息
      currentItem: {
        id: 'suzhou-embroidery',
        title: '苏绣（江苏苏州）- 刺绣文化详情',
        url: window.location.href
      }
    }
  },
  created() {
    // 进入页面时读取本地收藏状态
    this.getCollectStatus()
  },
  methods: {
    // 打开高清图片预览
    openPreview(url, title) {
      this.previewImage = url
      this.previewTitle = title
      this.previewVisible = true
    },

    // ======================================
    // 收藏功能（本地存储，刷新仍保留）
    // ======================================
    handleCollect() {
      this.isCollected = !this.isCollected
      // 保存到本地 localStorage
      localStorage.setItem('collected_' + this.currentItem.id, this.isCollected)
      this.$message.success(this.isCollected ? '收藏成功' : '取消收藏成功')
    },

    // 获取收藏状态
    getCollectStatus() {
      const status = localStorage.getItem('collected_' + this.currentItem.id)
      this.isCollected = status === 'true'
    },

    // ======================================
    // 分享功能（浏览器原生分享 / 复制链接）
    // ======================================
    async handleShare() {
      try {
        // 支持原生分享的设备（手机/新版浏览器）
        if (navigator.share) {
          await navigator.share({
            title: this.currentItem.title,
            url: this.currentItem.url
          })
          this.$message.success('分享成功')
        } else {
          // 不支持原生分享 → 复制链接
          await navigator.clipboard.writeText(this.currentItem.url)
          this.$message.success('链接已复制，可直接分享')
        }
      } catch (err) {
        this.$message.info('链接已复制到剪贴板')
      }
    }
  }
}
</script>

<style scoped>
/* 全局容器 */
.embroidery-detail {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
  font-family: "Microsoft Yahei", "PingFang SC", sans-serif;
}

/* 面包屑样式 */
.breadcrumb {
  font-size: 14px;
  color: #666;
}

/* 江苏江南标签 */
.jiangsu-tag {
  display: inline-block;
  background: linear-gradient(135deg, #4299e1, #3182ce);
  color: #fff;
  font-size: 14px;
  padding: 3px 10px;
  border-radius: 20px;
  margin-right: 10px;
  vertical-align: middle;
}

/* 页面头部 */
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  flex-wrap: wrap;
  gap: 15px;
}

.page-header h1 {
  margin: 0;
  color: #2d3748;
  font-size: 30px;
  font-weight: 600;
  letter-spacing: 1px;
  position: relative;
  padding-bottom: 10px;
}

/* 苏绣主题色渐变：江南蓝 */
.page-header h1::after {
  content: "";
  position: absolute;
  left: 0;
  bottom: 0;
  width: 80px;
  height: 3px;
  background: linear-gradient(90deg, #4299e1, #3182ce);
  border-radius: 3px;
}

/* 返回按钮 */
.back-btn {
  padding: 8px 20px;
  border-radius: 6px;
  transition: all 0.3s ease;
}

.back-btn:hover {
  transform: scale(1.05);
  box-shadow: 0 2px 8px rgba(66, 153, 225, 0.3);
}

/* 文化标签栏 */
.culture-tags {
  display: flex;
  gap: 10px;
  margin-bottom: 25px;
  flex-wrap: wrap;
}

/* 主视觉图 */
.main-visual {
  text-align: center;
  margin-bottom: 30px;
  cursor: pointer;
}

.main-img {
  width: 90%;
  height: auto;
  max-height: 450px;
  object-fit: contain;
  border-radius: 8px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.main-img:hover {
  transform: scale(1.01);
}

/* 通用卡片样式 */
.detail-card {
  box-shadow: 0 3px 12px rgba(0, 0, 0, 0.08);
  border: none;
  border-radius: 8px;
  overflow: hidden;
  transition: box-shadow 0.3s ease;
}

.detail-card:hover {
  box-shadow: 0 5px 18px rgba(0, 0, 0, 0.12);
}

.card-header {
  font-size: 20px;
  font-weight: 600;
  color: #2d3748;
  background: #f0f8fb; 
  padding: 15px 20px;
  border-bottom: 1px solid #e8f4f8;
}

/* 文字内容样式 */
.history-content, .feature-content {
  line-height: 1.8;
  color: #4a5568;
  font-size: 16px;
  padding: 20px;
}

.feature-content ul {
  padding-left: 25px;
  margin: 0;
}

.feature-content li {
  margin-bottom: 12px;
  list-style: disc;
}

.feature-content li strong {
  color: #4299e1;
}

/* 文化寓意板块 */
.culture-meaning {
  padding: 20px;
  line-height: 1.8;
  color: #4a5568;
  font-size: 16px;
}

.meaning-list {
  margin-top: 15px;
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
}

.meaning-item {
  background: #f7fafc;
  padding: 15px;
  border-radius: 8px;
  border-left: 4px solid #4299e1;
}

.meaning-item h4 {
  margin: 0 0 8px;
  color: #4299e1;
  font-size: 16px;
}

.meaning-item p {
  margin: 0;
  color: #666;
  line-height: 1.6;
}

/* 作品列表样式 */
.works-card .works-content {
  padding: 0;
}

.works-list {
  display: flex;
  flex-wrap: wrap;
  gap: 30px;
  justify-content: center;
  padding: 25px 20px;
}

.work-item {
  width: 45%;
  min-width: 320px;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.06);
  transition: transform 0.3s ease;
  cursor: pointer;
}

.work-item:hover {
  transform: translateY(-6px);
}

.work-img-box {
  position: relative;
  overflow: hidden;
}

.work-img {
  width: 100%;
  height: 380px;
  object-fit: contain;
  background: #f8f8f8;
  transition: transform 0.5s ease;
}

.work-img-box:hover .work-img {
  transform: scale(1.03);
}

/* 遮罩层使用苏绣江南蓝主题色 */
.img-mask {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 0;
  background: rgba(66, 153, 225, 0.8);
  color: #fff;
  text-align: center;
  line-height: 60px;
  font-size: 17px;
  transition: height 0.3s ease;
}

.work-img-box:hover .img-mask {
  height: 60px;
}

.work-desc {
  padding: 20px;
}

.work-desc h4 {
  color: #2d3748;
  font-size: 18px;
  margin: 0 0 10px;
  font-weight: 600;
}

.work-desc p {
  color: #718096;
  line-height: 1.7;
  font-size: 15px;
  margin: 0;
}

/* 按钮样式 */
.custom-btn {
  padding: 10px 30px;
  font-size: 16px;
  border-radius: 6px;
  transition: all 0.3s ease;
}

.custom-btn:hover {
  transform: scale(1.05);
}

/* 响应式适配 */
@media (max-width: 768px) {
  .page-header h1 {
    font-size: 24px;
    width: 100%;
  }

  .back-btn {
    width: 100%;
    justify-content: center;
  }

  .main-img {
    width: 100%;
  }

  .work-item {
    width: 100%;
  }

  .work-img {
    height: 300px;
  }

  .meaning-list {
    grid-template-columns: 1fr;
  }
}
</style>