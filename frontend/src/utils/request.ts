import axios, { type AxiosRequestConfig, type AxiosResponse } from 'axios'
import { ElMessage } from 'element-plus'
import router from '@/router'
import { useUserStore } from '@/store/user'

interface ApiResult<T> {
  code: number
  message: string
  data: T
}

const instance = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || '/',
  timeout: 20000
})

instance.interceptors.request.use((config) => {
  const userStore = useUserStore()
  if (userStore.token) {
    config.headers.Authorization = `Bearer ${userStore.token}`
  }
  return config
})

const unwrap = <T>(promise: Promise<AxiosResponse<ApiResult<T>>>): Promise<T> => {
  return promise.then((response) => {
    const payload = response.data
    if (payload.code !== 200) {
      ElMessage.error(payload.message || 'Request failed')
      return Promise.reject(payload)
    }
    return payload.data
  }).catch((error) => {
    const status = error?.response?.status
    if (status === 401) {
      const userStore = useUserStore()
      userStore.logout()
      router.push('/login')
      ElMessage.error('Login expired, please sign in again')
    } else {
      ElMessage.error(error?.response?.data?.message || error.message || 'Network error')
    }
    return Promise.reject(error)
  })
}

const request = {
  get<T = any>(url: string, config?: AxiosRequestConfig) {
    return unwrap<T>(instance.get<ApiResult<T>>(url, config))
  },
  post<T = any>(url: string, data?: unknown, config?: AxiosRequestConfig) {
    return unwrap<T>(instance.post<ApiResult<T>>(url, data, config))
  },
  put<T = any>(url: string, data?: unknown, config?: AxiosRequestConfig) {
    return unwrap<T>(instance.put<ApiResult<T>>(url, data, config))
  },
  delete<T = any>(url: string, config?: AxiosRequestConfig) {
    return unwrap<T>(instance.delete<ApiResult<T>>(url, config))
  }
}

export default request
