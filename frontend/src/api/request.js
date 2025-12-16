import axios from 'axios'
import { ElMessage } from 'element-plus'

const request = axios.create({
  baseURL: '/api',
  timeout: 5000
})

// 响应拦截器，统一处理后端异常
request.interceptors.response.use(
  res => {
    if (res.data && res.data.code && res.data.code !== 0) {
      ElMessage.error(res.data.msg || '请求失败')
      return Promise.reject(res.data)
    }
    return res
  },
  err => {
    ElMessage.error(err?.response?.data?.msg || err.message || '网络异常')
    return Promise.reject(err)
  }
)

export default request 