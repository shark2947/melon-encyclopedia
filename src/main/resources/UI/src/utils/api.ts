import axios from 'axios'
import { storage } from './storage'
import { ElMessage } from 'element-plus'

const baseURL = '/api'

const instance = axios.create({
  baseURL,
  timeout: 15000,
})

const uploadInstance = axios.create({
  baseURL,
  timeout: 30000,
})

instance.interceptors.request.use(
  (config) => {
    const token = storage.getToken()
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

uploadInstance.interceptors.request.use(
  (config) => {
    const token = storage.getToken()
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

instance.interceptors.response.use(
  (response) => {
    const { code, message, data } = response.data
    if (code === 200) {
      return data
    } else {
      ElMessage.error(message || '请求失败')
      return Promise.reject(new Error(message))
    }
  },
  (error) => {
    if (error.response?.status === 401) {
      ElMessage.error('登录已过期，请重新登录')
      storage.clear()
      window.location.href = '/login'
    } else if (error.response?.status === 403) {
      ElMessage.error(error.response?.data?.message || '权限不足，需要管理员权限')
    } else {
      ElMessage.error(error.response?.data?.message || '网络错误')
    }
    return Promise.reject(error)
  }
)

uploadInstance.interceptors.response.use(
  (response) => {
    const { code, message, data } = response.data
    if (code === 200) {
      return data
    } else {
      ElMessage.error(message || '上传失败')
      return Promise.reject(new Error(message))
    }
  },
  (error) => {
    if (error.response?.status === 401) {
      ElMessage.error('登录已过期，请重新登录')
      storage.clear()
      window.location.href = '/login'
    } else if (error.response?.status === 403) {
      ElMessage.error(error.response?.data?.message || '权限不足')
    } else {
      ElMessage.error(error.response?.data?.message || '上传失败')
    }
    return Promise.reject(error)
  }
)

export const authApi = {
  login(username: string, password: string) {
    return instance.post('/auth/login', { username, password })
  },
  register(data: { username: string; password: string; nickname: string }) {
    return instance.post('/auth/register', data)
  }
}

export const melonApi = {
  getPage(params: {
    page?: number
    size?: number
    categoryId?: number
    season?: string
    keyword?: string
  }) {
    return instance.get('/melons/page', { params })
  },
  
  getDetail(id: number) {
    return instance.get(`/melons/${id}`)
  },
  
  getRandom(count?: number) {
    return instance.get('/melons/random', { params: { count } })
  }
}

export const categoryApi = {
  getAll() {
    return instance.get('/categories')
  },
  
  getById(id: number) {
    return instance.get(`/categories/${id}`)
  }
}

export const adminApi = {
  addMelon(data: MelonFormData) {
    return instance.post('/admin/melons', data)
  },
  
  updateMelon(id: number, data: MelonFormData) {
    return instance.put(`/admin/melons/${id}`, data)
  },
  
  deleteMelon(id: number) {
    return instance.delete(`/admin/melons/${id}`)
  }
}

export const uploadApi = {
  uploadImage(file: File) {
    const formData = new FormData()
    formData.append('file', file)
    return uploadInstance.post('/upload/image', formData, {
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  }
}

export interface MelonFormData {
  id?: number
  name: string
  scientificName?: string
  categoryId: number
  origin?: string
  season?: string
  sweetness?: number
  waterContent?: number
  description?: string
  nutrition?: string
  tips?: string
  coverImage?: string
  images?: string
}

export interface MelonVO {
  id: number
  name: string
  scientificName: string
  categoryName: string
  origin: string
  season: string
  sweetness: number
  waterContent: number
  description: string
  nutrition: Record<string, unknown>
  tips: string
  coverImage: string
  images: string[]
  viewCount: number
}

export interface Category {
  id: number
  name: string
  icon: string
  sortOrder: number
}

export interface PageResult<T> {
  records: T[]
  total: number
  size: number
  current: number
  pages: number
}