import axios from 'axios'
import { ElMessage } from 'element-plus'

const service = axios.create({
  baseURL: import.meta.env.VITE_APP_BASE_API,
  timeout: 15000
})

function redirectToLogin(reason) {
  localStorage.removeItem('token')
  localStorage.removeItem('username')
  localStorage.removeItem('perms')
  sessionStorage.setItem('cc_session_invalid', '1')
  if (window.location.pathname !== '/login') {
    window.location.replace('/login?reason=' + encodeURIComponent(reason))
  }
}

service.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = 'Bearer ' + token
    }
    return config
  },
  error => Promise.reject(error)
)

service.interceptors.response.use(
  response => {
    if (response.config.responseType === 'blob') {
      return response
    }
    const res = response.data
    const silent = response.config && response.config.silent
    const isAuth = (response.config && response.config.url || '').indexOf('/auth/') >= 0
    if (res.code !== 0 && res.code !== 200) {
      if (res.code === 401 || res.code === 4011) {
        redirectToLogin('expired')
        return Promise.reject(new Error(res.msg || '登录状态已失效，请重新登录'))
      }
      if (!silent && !isAuth) {
        ElMessage({ message: res.msg || '请求失败', type: 'error', duration: 5000 })
      }
      return Promise.reject(new Error(res.msg || '请求失败'))
    }
    return res
  },
  error => {
    const resp = error.response
    if (resp && resp.status === 401) {
      redirectToLogin('expired')
      return Promise.reject(new Error('登录状态已失效，请重新登录'))
    }
    const isAuth = (error.config && error.config.url || '').indexOf('/auth/') >= 0
    if (!isAuth) {
      ElMessage({ message: (resp && resp.data && resp.data.msg) || error.message, type: 'error', duration: 5000 })
    }
    return Promise.reject(error)
  }
)

// MyBatis-Plus Page {records,total} -> {list,total}
export function toPageData(res) {
  const page = res.data || {}
  return {
    code: res.code,
    msg: res.msg,
    data: { list: page.records || [], total: page.total || 0 }
  }
}

export default service
