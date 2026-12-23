import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    // 方式二：Vite 开发代理 —— 前端请求同源 /api，由 dev server 转发到后端 8080，
    // 浏览器不触发跨域，因此不依赖后端 CORS。
    // 想切回「方式一：CORS 直连」，注释掉 proxy 并把 src/api/request.js 的 baseURL 改回 http://localhost:8080/api
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
})
