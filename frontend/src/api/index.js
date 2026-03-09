import axios from 'axios'
import { ElMessage } from 'element-plus'

import { clearAuth, getToken } from '@/utils/auth'

const service = axios.create({
  baseURL: '/api',
  timeout: 15000
})

service.interceptors.request.use(
  (config) => {
    const token = getToken()
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => Promise.reject(error)
)

service.interceptors.response.use(
  (response) => {
    const res = response.data
    if (res.code === 200) {
      return res.data
    }

    ElMessage.error(res.message || '请求失败')
    if (res.code === 401) {
      clearAuth()
      redirectToLogin()
    }
    return Promise.reject(new Error(res.message || '请求失败'))
  },
  (error) => {
    if (error.response?.status === 401) {
      clearAuth()
      redirectToLogin()
    }
    ElMessage.error(error.response?.data?.message || error.message || '网络异常')
    return Promise.reject(error)
  }
)

function redirectToLogin() {
  if (window.location.pathname !== '/login') {
    window.location.href = '/login'
  }
}

export function loginApi(payload) {
  return service.post('/auth/login', payload)
}

export function getDashboardStatsApi() {
  return service.get('/dashboard/stats')
}

export function getKnowledgeListApi(keyword = '') {
  return service.get('/knowledge', { params: { keyword } })
}

export function createKnowledgeApi(payload) {
  return service.post('/knowledge', payload)
}

export function updateKnowledgeApi(id, payload) {
  return service.put(`/knowledge/${id}`, payload)
}

export function deleteKnowledgeApi(id) {
  return service.delete(`/knowledge/${id}`)
}

export function getConversationListApi() {
  return service.get('/conversations')
}

export function getConversationDetailApi(id) {
  return service.get(`/conversations/${id}`)
}

export function sendChatMessageApi(payload) {
  return service.post('/chat/send', payload)
}
