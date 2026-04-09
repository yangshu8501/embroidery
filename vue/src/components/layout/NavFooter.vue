<template>
  <div class="nav-footer">
    <div class="footer-container">
      <div class="footer-content">
        <div class="footer-section">
          <h3>关于我们</h3>
          <ul>
            <li><a href="#">平台介绍</a></li>
            <li><a href="#">联系我们</a></li>
            <li><a href="#">加入我们</a></li>
          </ul>
        </div>
        <div class="footer-section">
          <h3>帮助中心</h3>
          <ul>
            <li><a href="#">常见问题</a></li>
            <li><a href="#">使用指南</a></li>
            <li><a href="#">意见反馈</a></li>
          </ul>
        </div>
        <div class="footer-section">
          <h3>法律信息</h3>
          <ul>
            <li><a href="#">用户协议</a></li>
            <li><a href="#">隐私政策</a></li>
            <li><a href="#">免责声明</a></li>
          </ul>
        </div>
        <div class="footer-section">
          <h3>关注我们</h3>
          <div class="social-links">
            <a href="#" class="social-link">
              <i class="el-icon-chat-dot-round"></i>
            </a>
            <a href="#" class="social-link">
              <i class="el-icon-share"></i>
            </a>
            <a href="#" class="social-link">
              <i class="el-icon-mobile"></i>
            </a>
          </div>
        </div>
      </div>
      <div class="footer-bottom">
        <p>© 2025 刺绣文化传承平台..</p>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'NavFooter'
}
</script>

<style scoped>
.nav-footer {
  background-color: #2c3e50;
  color: #fff;
  padding: 40px 0 20px;
  margin-top: 40px;
}

.footer-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.footer-content {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 40px;
  margin-bottom: 40px;
}

.footer-section h3 {
  color: #fff;
  margin-bottom: 20px;
  font-size: 18px;
}

.footer-section ul {
  list-style: none;
  padding: 0;
  margin: 0;
}

.footer-section ul li {
  margin-bottom: 10px;
}

.footer-section ul li a {
  color: #a8b2bc;
  text-decoration: none;
  transition: color 0.3s;
}

.footer-section ul li a:hover {
  color: #fff;
}

.social-links {
  display: flex;
  gap: 15px;
}

.social-link {
  color: #a8b2bc;
  font-size: 24px;
  transition: color 0.3s;
}

.social-link:hover {
  color: #fff;
}

.footer-bottom {
  text-align: center;
  padding-top: 20px;
  border-top: 1px solid #3d4d5d;
}

.footer-bottom p {
  color: #a8b2bc;
  margin: 0;
  font-size: 14px;
}
</style> 