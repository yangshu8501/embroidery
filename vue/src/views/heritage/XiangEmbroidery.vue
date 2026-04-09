<template>
  <div class="embroidery-detail">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb" style="margin-bottom: 20px;">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/heritage' }">刺绣文化</el-breadcrumb-item>
      <el-breadcrumb-item><i class="el-icon-location-outline" style="margin-right:4px;color:#e53e3e"></i>湘绣 · 湖南长沙</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="page-header">
      <h1>
        <span class="hunan-tag">湖湘刺绣</span>
        湘绣（湖南长沙）- 刺绣文化详情
      </h1>
      <el-button @click="$router.push('/heritage')" type="primary" icon="el-icon-back" class="back-btn">
        返回刺绣列表
      </el-button>
    </div>

    <!-- 湘绣主视觉图 -->
    <div class="main-visual">
      <img 
        src="https://p1.ssl.qhimgs1.com/sdr/400__/t01a7223ececf864f07.jpg" 
        alt="湘绣代表作展示" 
        class="main-img"
        @click="openPreview('https://p1.ssl.qhimgs1.com/sdr/400__/t01a7223ececf864f07.jpg', '湘绣代表作展示')"
        onerror="this.src='https://picsum.photos/800/400?random=10'"
      />
    </div>

    <!-- 湖南地域文化标签栏 -->
    <div class="culture-tags">
      <el-tag type="danger" size="medium">国家级刺绣</el-tag>
      <el-tag type="success" size="medium">湖湘文化瑰宝</el-tag>
      <el-tag type="info" size="medium">楚文化传承</el-tag>
      <el-tag type="warning" size="medium">长沙特色工艺</el-tag>
    </div>

    <el-card class="detail-card">
      <div slot="header" class="card-header">
        <i class="el-icon-time" style="margin-right:8px"></i>
        <span>湘绣历史渊源 · 楚韵湘魂</span>
      </div>
      <div class="history-content">
        <p>湘绣发源于**湖南长沙**，植根于荆楚大地，起源于战国时期的楚国，距今已有2000多年历史，长沙马王堆汉墓出土的刺绣珍品，印证了湘绣源自楚地的深厚根基。</p>
        <p>作为**湖湘文化**的重要载体，湘绣融合了湖南人坚韧、豪迈、灵动的性格特质，清代光绪年间形成独立刺绣体系，民国时期远销海外，与苏绣、粤绣、蜀绣并称中国四大名绣。</p>
        <p>2006年，湘绣被列入第一批国家级非物质文化遗产名录，成为湖南最具代表性的传统工艺名片。</p>
      </div>
    </el-card>

    <el-card class="detail-card" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <i class="el-icon-s-data" style="margin-right:8px"></i>
        <span>湘绣工艺特色 · 楚韵雄风</span>
      </div>
      <div class="feature-content">
        <ul>
          <li><strong>鬅毛针·湖湘绝技</strong>：湘绣独创核心针法，专为绣制虎狮而生，完美还原猛兽毛发的蓬松质感，是湖南匠人智慧的结晶。</li>
          <li><strong>色彩浓艳·楚风遗韵</strong>：传承楚国刺绣配色风格，大胆明快、对比强烈，彰显湖南人热情奔放、敢为人先的精神。</li>
          <li><strong>以针代笔·潇湘画意</strong>：融合潇湘山水画、湖湘工笔画技法，针线之间尽显湖南山水灵秀之气。</li>
          <li><strong>地域题材·湘情满满</strong>：擅长绣制岳麓山、湘江、芙蓉花、湘妃竹等湖南特色元素，地域辨识度极高。</li>
        </ul>
      </div>
    </el-card>

    <!-- 新增：文化寓意板块（核心强化） -->
    <el-card class="detail-card" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <i class="el-icon-star-on" style="margin-right:8px;color:#e53e3e"></i>
        <span>湘绣文化寓意 · 吉祥湘韵</span>
      </div>
      <div class="culture-meaning">
        <p>湘绣不仅是工艺，更是**湖湘吉祥文化**的具象表达，每一幅作品都承载着湖南人民的美好祈愿：</p>
        <div class="meaning-list">
          <div class="meaning-item">
            <h4><i class="el-icon-crown"></i> 虎狮题材</h4>
            <p>象征湖南人勇猛刚毅、自强不息的精神，寓意镇宅辟邪、事业蒸蒸日上、前程似锦。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-sunny"></i> 芙蓉题材</h4>
            <p>湖南简称“湘”，芙蓉为省花，绣制芙蓉寓意富贵吉祥、繁荣昌盛，是湖湘地域的专属吉祥符号。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-moon"></i> 山水题材</h4>
            <p>以湘江、岳麓山、洞庭湖为原型，寓意风调雨顺、胸怀宽广，寄托对三湘大地的热爱。</p>
          </div>
          <div class="meaning-item">
            <h4><i class="el-icon-user"></i> 人物花鸟</h4>
            <p>传承楚文化浪漫主义，寓意幸福美满、长寿安康、家庭和睦，是湖南民间最受欢迎的刺绣题材。</p>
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
          <div class="work-item" @click="openPreview('https://p0.ssl.qhimgs1.com/sdr/400__/t011d0888fe2ba9952e.jpg', '湘绣 · 《雄狮》')">
            <div class="work-img-box">
              <img 
                src="https://p0.ssl.qhimgs1.com/sdr/400__/t011d0888fe2ba9952e.jpg" 
                alt="《雄狮》" 
                class="work-img"
                onerror="this.src='https://picsum.photos/400/500?random=11'"
              />
              <div class="img-mask">点击查看高清 · 湘绣《雄狮》</div>
            </div>
            <div class="work-desc">
              <h4>《雄狮》</h4>
              <p>湘绣巅峰之作，鬅毛针绝技完美呈现，象征湖湘儿女勇毅果敢的精神，是国家级刺绣珍品。</p>
            </div>
          </div>
          <div class="work-item" @click="openPreview('https://p1.ssl.qhimgs1.com/sdr/400__/t04a0951fb35bb2187b.jpg', '湘绣 · 《百鹤图》')">
            <div class="work-img-box">
              <img 
                src="https://p1.ssl.qhimgs1.com/sdr/400__/t04a0951fb35bb2187b.jpg" 
                alt="《百鹤图》" 
                class="work-img"
                onerror="this.src='https://picsum.photos/400/500?random=12'"
              />
              <div class="img-mask">点击查看高清 · 湘绣《百鹤图》</div>
            </div>
            <div class="work-desc">
              <h4>《百鹤图》</h4>
              <p>融合潇湘画意，仙鹤寓意长寿吉祥，是湘绣清雅风格与湖湘文化结合的经典作品。</p>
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
  name: 'XiangEmbroidery',
  data() {
    return {
      // 高清预览控制
      previewVisible: false,
      previewImage: '',
      previewTitle: '',
      isCollected: false,
      currentItem: {
        id: 'xiang-embroidery',
        title: '湘绣（湖南长沙）- 刺绣文化详情',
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

/* 湖南地域标签 */
.hunan-tag {
  display: inline-block;
  background: linear-gradient(135deg, #e53e3e, #c0392b);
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

/* 标题下划线装饰 */
.page-header h1::after {
  content: "";
  position: absolute;
  left: 0;
  bottom: 0;
  width: 80px;
  height: 3px;
  background: linear-gradient(90deg, #e53e3e, #d35400); /* 湘绣主题色：湘红渐变 */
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
  box-shadow: 0 2px 8px rgba(229, 62, 62, 0.3);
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
  background: #faf6f0; /* 浅米色，贴合湘绣传统质感 */
  padding: 15px 20px;
  border-bottom: 1px solid #f0e6d6;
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
  color: #e53e3e; /* 湘红强调色 */
}

/* 文化寓意板块样式 */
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
  border-left: 4px solid #e53e3e;
}

.meaning-item h4 {
  margin: 0 0 8px;
  color: #e53e3e;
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

/* 作品图片容器 */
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

/* 图片遮罩层 */
.img-mask {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 0;
  background: rgba(229, 62, 62, 0.8);
  color: #fff;
  text-align: center;
  line-height: 60px;
  font-size: 17px;
  transition: height 0.3s ease;
}

.work-img-box:hover .img-mask {
  height: 60px;
}

/* 作品描述 */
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