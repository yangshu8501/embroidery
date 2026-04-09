<template>
  <div class="embroidery-detail">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb" style="margin-bottom: 20px;">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/heritage' }">刺绣文化</el-breadcrumb-item>
      <el-breadcrumb-item><i class="el-icon-location-outline" style="margin-right:4px;color:#48bb78"></i>蜀绣 · 四川成都</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="page-header">
      <h1>
        <span class="shu-tag">巴蜀刺绣</span>
        蜀绣（四川成都）- 刺绣文化详情
      </h1>
      <el-button @click="$router.push('/heritage')" type="primary" icon="el-icon-back" class="back-btn">
        返回刺绣列表
      </el-button>
    </div>

    <!-- 主视觉图（点击查看高清） -->
    <div class="main-visual">
      <img 
        src="http://5b0988e595225.cdn.sohucs.com/images/20190602/dcabd6dd00b5456cbe372441984baaaf.jpeg" 
        alt="蜀绣代表作展示" 
        class="main-img"
        @click="openPreview('http://5b0988e595225.cdn.sohucs.com/images/20190602/dcabd6dd00b5456cbe372441984baaaf.jpeg', '蜀绣代表作展示')"
        onerror="this.src='https://picsum.photos/800/400?random=30'"
      />
    </div>

    <!-- 巴蜀文化标签栏 -->
    <div class="culture-tags">
      <el-tag type="danger" size="medium">国家级刺绣</el-tag>
      <el-tag type="success" size="medium">巴蜀文化瑰宝</el-tag>
      <el-tag type="info" size="medium">成都工艺</el-tag>
      <el-tag type="warning" size="medium">古蜀千年传承</el-tag>
    </div>

    <el-card class="detail-card">
      <div slot="header" class="card-header">
        <i class="el-icon-time" style="margin-right:8px"></i>
        <span>蜀绣历史渊源 · 古蜀文脉</span>
      </div>
      <div class="history-content">
        <p>蜀绣发源于**四川成都**，始于古蜀国，距今已有3000多年历史，是中国最古老的刺绣之一，植根于巴蜀文化沃土。</p>
        <p>三国时期成为重要经济产业，唐宋时期为宫廷贡品，明清时期成都“绣市”林立，与蜀锦并称“蜀中之宝”。</p>
        <p>2006年，蜀绣被列入第一批国家级非物质文化遗产，是天府文化、巴蜀文明最鲜活的艺术载体。</p>
      </div>
    </el-card>

    <el-card class="detail-card" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <i class="el-icon-s-data" style="margin-right:8px"></i>
        <span>蜀绣工艺特色 · 天府雅韵</span>
      </div>
      <div class="feature-content">
        <ul>
          <li><strong>针法卓绝·巴蜀绝技</strong>：拥有12大类130余种针法，晕针、切针为核心，线条流畅，质感细腻。</li>
          <li><strong>巴蜀题材·地域鲜明</strong>：以国宝熊猫、成都市花芙蓉、锦鲤、竹林、山水为核心，辨识度极高。</li>
          <li><strong>色彩明快·天府气韵</strong>：清新自然、明快淡雅，贴合四川自然风光，兼具灵动与质朴。</li>
          <li><strong>实用唯美·生活艺术</strong>：既可以是艺术珍品，也融入日常用品，是川蜀生活美学的代表。</li>
        </ul>
      </div>
    </el-card>

    <!-- 新增：蜀绣文化寓意板块 -->
    <el-card class="detail-card" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <i class="el-icon-star-on" style="margin-right:8px;color:#48bb78"></i>
        <span>蜀绣文化寓意 · 吉祥天府</span>
      </div>
      <div class="culture-meaning">
        <p>蜀绣承载**巴蜀吉祥文化**，将川蜀人民对平安、喜乐、富足的祈愿融入一针一线：</p>
        <div class="meaning-list">
          <div class="meaning-item">
            <h4><i class="el-icon-moon"></i> 熊猫题材</h4>
            <p>国宝象征，寓意和平友善、吉祥安康，代表四川的包容与温润，是世界认识巴蜀的文化符号。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-sunny"></i> 芙蓉花题材</h4>
            <p>成都市花，寓意富贵荣华、坚韧不拔，象征蓉城繁花似锦、福气满满。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-crown"></i> 锦鲤题材</h4>
            <p>寓意年年有余、吉祥顺遂、步步高升，是川蜀民间最受欢迎的吉祥纹样。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-user"></i> 花鸟/竹林题材</h4>
            <p>象征生机盎然、宁静致远，寄托巴蜀人民热爱自然、乐享生活的豁达情怀。</p>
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
          <div class="work-item" @click="openPreview('https://p0.ssl.qhimgs1.com/sdr/400__/t0131ae3af50efb838e.jpg', '蜀绣 · 《熊猫》')">
            <div class="work-img-box">
              <img 
                src="https://p0.ssl.qhimgs1.com/sdr/400__/t0131ae3af50efb838e.jpg" 
                alt="《熊猫》" 
                class="work-img"
                onerror="this.src='https://picsum.photos/400/500?random=31'"
              />
              <div class="img-mask">点击查看高清 · 蜀绣《熊猫》</div>
            </div>
            <div class="work-desc">
              <h4>《熊猫》</h4>
              <p>蜀绣顶级代表作，细腻针法还原熊猫毛发，是巴蜀文化最具代表性的艺术符号。</p>
            </div>
          </div>
          <div class="work-item" @click="openPreview('https://p2.ssl.qhimgs1.com/sdr/400__/t047b65a8fd59ae7ffc.jpg', '蜀绣 · 《芙蓉锦鲤》')">
            <div class="work-img-box">
              <img 
                src="https://p2.ssl.qhimgs1.com/sdr/400__/t047b65a8fd59ae7ffc.jpg" 
                alt="《芙蓉锦鲤》" 
                class="work-img"
                onerror="this.src='https://picsum.photos/400/500?random=32'"
              />
              <div class="img-mask">点击查看高清 · 蜀绣《芙蓉锦鲤》</div>
            </div>
            <div class="work-desc">
              <h4>《芙蓉锦鲤》</h4>
              <p>融合成都芙蓉与吉祥锦鲤，色彩明快，寓意富贵吉祥，是蜀绣生活美学典范。</p>
            </div>
          </div>
        </div>
      </div>
    </el-card>

    <!-- 收藏/分享按钮 -->
    <div class="btn-group" style="margin-top: 30px; text-align: center;">
      <el-button 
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
  name: 'ShuEmbroidery',
  data() {
    return {
      previewVisible: false,
      previewImage: '',
      previewTitle: '',
      isCollected: false,
      currentItem: {
        id: 'shu-embroidery',
        title: '蜀绣（四川成都）- 刺绣文化详情',
        url: window.location.href
      }
    }
  },
  created() {
    this.getCollectStatus()
  },
  methods: {
    // 打开高清图片预览
    openPreview(url, title) {
      this.previewImage = url
      this.previewTitle = title
      this.previewVisible = true
    },
    handleCollect() {
      this.isCollected = !this.isCollected
      localStorage.setItem('collected_' + this.currentItem.id, this.isCollected)
      this.$message.success(this.isCollected ? '收藏成功' : '取消收藏成功')
    },
    getCollectStatus() {
      const status = localStorage.getItem('collected_' + this.currentItem.id)
      this.isCollected = status === 'true'
    },
    async handleShare() {
      try {
        if (navigator.share) {
          await navigator.share({
            title: this.currentItem.title,
            url: this.currentItem.url
          })
          this.$message.success('分享成功')
        } else {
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

/* 四川巴蜀标签 */
.shu-tag {
  display: inline-block;
  background: linear-gradient(135deg, #48bb78, #38a169);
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

/* 蜀绣主题色渐变：竹青绿 */
.page-header h1::after {
  content: "";
  position: absolute;
  left: 0;
  bottom: 0;
  width: 80px;
  height: 3px;
  background: linear-gradient(90deg, #48bb78, #38a169);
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
  box-shadow: 0 2px 8px rgba(72, 187, 120, 0.3);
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
  background: #f0fdf4; 
  padding: 15px 20px;
  border-bottom: 1px solid #dcfce7;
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
  color: #48bb78;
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
  border-left: 4px solid #48bb78;
}

.meaning-item h4 {
  margin: 0 0 8px;
  color: #48bb78;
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

/* 遮罩层使用蜀绣竹青主题色 */
.img-mask {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 0;
  background: rgba(72, 187, 120, 0.8);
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