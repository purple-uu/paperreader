import axios from 'axios'
import { ElMessage } from 'element-plus'

// 统一 Axios 实例：baseURL 用同源 /api，交给 Vite 代理转发到后端 8080（方式二）
const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 响应拦截器：统一处理 Result，code !== 0 视为业务失败并弹出提示
request.interceptors.response.use(
  (response) => {
    const res = response.data
    if (res && typeof res === 'object' && 'code' in res) {
      if (res.code !== 0) {
        ElMessage.error(res.message || '请求失败')
        return Promise.reject(new Error(res.message || '请求失败'))
      }
      // 成功时直接返回 data，业务代码不用再解包
      return res.data
    }
    return res
  },
  (error) => {
    ElMessage.error(error.message || '网络错误')
    return Promise.reject(error)
  }
)

export default request
