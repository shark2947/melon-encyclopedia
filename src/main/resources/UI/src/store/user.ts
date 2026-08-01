import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { storage, type UserInfo } from '@/utils/storage'

export const useUserStore = defineStore('user', () => {
  const user = ref<UserInfo | null>(storage.getUser())
  
  const isLoggedIn = computed(() => !!user.value)
  const isAdmin = computed(() => user.value?.role === 'ADMIN')
  
  const login = (userInfo: UserInfo, token: string) => {
    user.value = userInfo
    storage.setUser(userInfo)
    storage.setToken(token)
  }
  
  const logout = () => {
    user.value = null
    storage.clear()
  }
  
  return {
    user,
    isLoggedIn,
    isAdmin,
    login,
    logout
  }
})