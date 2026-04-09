<template>
  <div class="embroidery-detail">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb" style="margin-bottom: 20px;">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/heritage' }">刺绣文化</el-breadcrumb-item>
      <el-breadcrumb-item><i class="el-icon-location-outline" style="margin-right:4px;color:#ed8936"></i>粤绣 · 广东广州</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="page-header">
      <h1>
        <span class="gd-tag">岭南刺绣</span>
        粤绣（广东广州）- 刺绣文化详情
      </h1>
      <el-button @click="$router.push('/heritage')" type="primary" icon="el-icon-back" class="back-btn">
        返回刺绣列表
      </el-button>
    </div>

    <!-- 主视觉图（点击查看高清） -->
    <div class="main-visual">
      <img 
        src="https://tse2-mm.cn.bing.net/th/id/OIP-C.pzMmmv6TFPiiyl4jZZgYBgHaEp?w=287&h=181&c=7&r=0&o=7&dpr=1.3&pid=1.7&rm=3" 
        alt="粤绣代表作展示" 
        class="main-img"
        @click="openPreview('https://tse2-mm.cn.bing.net/th/id/OIP-C.pzMmmv6TFPiiyl4jZZgYBgHaEp?w=287&h=181&c=7&r=0&o=7&dpr=1.3&pid=1.7&rm=3', '粤绣代表作展示')"
        onerror="this.src='https://picsum.photos/800/400?random=20'"
      />
    </div>

    <!-- 岭南文化标签栏 -->
    <div class="culture-tags">
      <el-tag type="danger" size="medium">国家级刺绣</el-tag>
      <el-tag type="success" size="medium">岭南文化瑰宝</el-tag>
      <el-tag type="info" size="medium">广府工艺</el-tag>
      <el-tag type="warning" size="medium">海上丝绸外销珍品</el-tag>
    </div>

    <el-card class="detail-card">
      <div slot="header" class="card-header">
        <i class="el-icon-time" style="margin-right:8px"></i>
        <span>粤绣历史渊源 · 岭南风骨</span>
      </div>
      <div class="history-content">
        <p>粤绣发源于**广东广州**，包含广绣与潮绣两大流派，植根于广府文化、岭南文化，是中国四大名绣中最具海洋文明特色的绣种。</p>
        <p>唐代已具雏形，明清时期依托广州十三行海上丝绸之路大量外销欧美、东南亚，富丽堂皇的风格成为东方工艺代表，是岭南地区千年工艺传承的结晶。</p>
        <p>2006年粤绣入选第一批国家级非物质文化遗产，是广东最具代表性的刺绣名片，承载着广府人的智慧与审美。</p>
      </div>
    </el-card>

    <el-card class="detail-card" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <i class="el-icon-s-data" style="margin-right:8px"></i>
        <span>粤绣工艺特色 · 金碧岭南</span>
      </div>
      <div class="feature-content">
        <ul>
          <li><strong>金银璀璨·广府绝技</strong>：大量使用金线、银线绣制，富丽堂皇、光泽夺目，是粤绣独步天下的特色。</li>
          <li><strong>岭南题材·地域鲜明</strong>：以荔枝、芭蕉、木棉花、孔雀、鱼虾等岭南风物为核心题材，地域辨识度极高。</li>
          <li><strong>针法繁密·立体饱满</strong>：垫绣、打籽针、捆针等繁复针法，让作品立体凸起，极具宫廷质感。</li>
          <li><strong>海丝基因·中西融合</strong>：受外销影响，融合西洋绘画光影，构图饱满、色彩浓烈，彰显岭南开放包容气质。</li>
        </ul>
      </div>
    </el-card>

    <!-- 新增：粤绣文化寓意板块 -->
    <el-card class="detail-card" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <i class="el-icon-star-on" style="margin-right:8px;color:#ed8936"></i>
        <span>粤绣文化寓意 · 吉祥岭南</span>
      </div>
      <div class="culture-meaning">
        <p>粤绣是**广府吉祥文化**的集大成者，每一幅作品都饱含广东人民对富贵、平安、兴旺的美好祈愿：</p>
        <div class="meaning-list">
          <div class="meaning-item">
            <h4><i class="el-icon-crown"></i> 龙凤题材</h4>
            <p>象征尊贵吉祥、喜庆圆满，是岭南婚嫁、节庆最经典的刺绣题材，寓意家族兴旺、福泽绵长。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-sunny"></i> 荔枝/花鸟题材</h4>
            <p>荔枝谐音“利枝”，寓意大吉大利、多子多福；花鸟象征生机盎然，是广府民俗最喜爱的吉祥符号。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-moon"></i> 百鸟朝凤</h4>
            <p>寓意国泰民安、富贵荣华、德高望重，是粤绣最高规格的吉祥纹样，彰显岭南大气风范。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-user"></i> 瑞兽/博古</h4>
            <p>镇宅辟邪、祈福纳祥，融合岭南民间信仰，寓意生意兴隆、平安顺遂、家业昌盛。</p>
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
          <div class="work-item" @click="openPreview('https://p0.ssl.qhimgs1.com/sdr/400__/t012790c45d1cc3a406.jpg', '粤绣 · 《百鸟朝凤》')">
            <div class="work-img-box">
              <img 
                src="https://p0.ssl.qhimgs1.com/sdr/400__/t012790c45d1cc3a406.jpg" 
                alt="《百鸟朝凤》" 
                class="work-img"
                onerror="this.src='https://picsum.photos/400/500?random=21'"
              />
              <div class="img-mask">点击查看高清 · 粤绣《百鸟朝凤》</div>
            </div>
            <div class="work-desc">
              <h4>《百鸟朝凤》</h4>
              <p>粤绣殿堂级作品，金线璀璨、构图繁复，是广府工艺与吉祥文化的巅峰结合。</p>
            </div>
          </div>
          <div class="work-item" @click="openPreview('https://p0.ssl.qhimgs1.com/sdr/400__/t015f7eb066004f8034.jpg', '粤绣 · 《龙袍》')">
            <div class="work-img-box">
              <img 
                src="https://p0.ssl.qhimgs1.com/sdr/400__/t015f7eb066004f8034.jpg" 
                alt="《龙袍》" 
                class="work-img"
                onerror="this.src='https://picsum.photos/400/500?random=22'"
              />
              <div class="img-mask">点击查看高清 · 粤绣《龙袍》</div>
            </div>
            <div class="work-desc">
              <h4>《龙袍》</h4>
              <p>潮绣顶级代表作，金银垫绣立体雄伟，尽显粤绣宫廷华贵与岭南匠人绝技。</p>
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
  name: 'YueEmbroidery',
  data() {
    return {
      previewVisible: false,
      previewImage: '',
      previewTitle: '',
      isCollected: false,
      currentItem: {
        id: 'yue-embroidery',
        title: '粤绣（广东广州）- 刺绣文化详情',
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

/* 广东地域标签 */
.gd-tag {
  display: inline-block;
  background: linear-gradient(135deg, #ed8936, #dd6b20);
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

/* 粤绣主题色渐变 */
.page-header h1::after {
  content: "";
  position: absolute;
  left: 0;
  bottom: 0;
  width: 80px;
  height: 3px;
  background: linear-gradient(90deg, #ed8936, #dd6b20);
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
  box-shadow: 0 2px 8px rgba(237, 137, 54, 0.3);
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
  background: #fef7e5; 
  padding: 15px 20px;
  border-bottom: 1px solid #fcf1d8;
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
  color: #ed8936;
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
  background: #fff9f5;
  padding: 15px;
  border-radius: 8px;
  border-left: 4px solid #ed8936;
}

.meaning-item h4 {
  margin: 0 0 8px;
  color: #ed8936;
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

/* 遮罩层使用粤绣主题色 */
.img-mask {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 0;
  background: rgba(237, 137, 54, 0.8);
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