module.exports = {
  lintOnSave: false,
  devServer: {
    port: 8081,
    // 把两个 proxy 合并到一个 proxy 对象里！
    proxy: {
      // 代理 /api 开头的请求（原来的接口）
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        pathRewrite: {
          '^/api': '/api'
        }
      },
      // 新增：代理 /admin 开头的请求（上传接口）
      '/admin': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        pathRewrite: {
          '^/admin': '/admin'
        }
      }
    }
  }
}