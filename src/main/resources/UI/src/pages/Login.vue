<script setup lang="ts">
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { authApi } from '@/utils/api'
import { useUserStore } from '@/store/user'

const router = useRouter()
const userStore = useUserStore()

const isRegister = ref(false)

const form = ref({
  username: '',
  password: '',
  nickname: '',
  confirmPassword: ''
})

const loading = ref(false)

const toggleMode = () => {
  isRegister.value = !isRegister.value
  form.value = { username: '', password: '', nickname: '', confirmPassword: '' }
}

const handleLogin = async () => {
  if (!form.value.username || !form.value.password) {
    ElMessage.warning('请输入用户名和密码')
    return
  }

  loading.value = true
  try {
    const data = await authApi.login(form.value.username, form.value.password)
    userStore.login(
      {
        nickname: data.nickname,
        role: data.role,
        avatar: data.avatar
      },
      data.token
    )
    ElMessage.success('登录成功')
    router.push(data.role === 'ADMIN' ? '/admin' : '/')
  } catch {
    loading.value = false
  }
}

const handleRegister = async () => {
  if (!form.value.username || !form.value.password || !form.value.nickname) {
    ElMessage.warning('请填写所有必填项')
    return
  }
  if (form.value.username.length < 3) {
    ElMessage.warning('用户名至少3个字符')
    return
  }
  if (form.value.password.length < 6) {
    ElMessage.warning('密码至少6个字符')
    return
  }
  if (form.value.password !== form.value.confirmPassword) {
    ElMessage.warning('两次密码不一致')
    return
  }

  loading.value = true
  try {
    await authApi.register({
      username: form.value.username,
      password: form.value.password,
      nickname: form.value.nickname
    })
    ElMessage.success('注册成功，请登录')
    isRegister.value = false
    form.value = { username: form.value.username, password: '', nickname: '', confirmPassword: '' }
  } catch {
    // error handled by interceptor
  } finally {
    loading.value = false
  }
}

const goHome = () => {
  router.push('/')
}
</script>

<template>
  <div class="login-page">
    <div class="login-bg"></div>
    
    <div class="login-container">
      <div class="login-card glass-card">
        <div class="login-header">
          <div class="logo-wrapper">
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <circle cx="12" cy="12" r="10"/>
              <path d="M8 15s1.5-2 4-2 4 2 4 2"/>
              <line x1="9" y1="9" x2="9.01" y2="9"/>
              <line x1="15" y1="9" x2="15.01" y2="9"/>
            </svg>
          </div>
          <h1 class="login-title">Melonday</h1>
          <p class="login-subtitle">{{ isRegister ? '注册新账号' : '瓜类百科管理系统' }}</p>
        </div>

        <form class="login-form" @submit.prevent="isRegister ? handleRegister() : handleLogin()">
          <div class="form-group">
            <label class="form-label">用户名</label>
            <div class="input-wrapper">
              <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/>
                <circle cx="12" cy="7" r="4"/>
              </svg>
              <input
                v-model="form.username"
                type="text"
                class="form-input"
                placeholder="请输入用户名"
                autocomplete="username"
              />
            </div>
          </div>

          <div v-if="isRegister" class="form-group">
            <label class="form-label">昵称</label>
            <div class="input-wrapper">
              <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/>
                <circle cx="12" cy="7" r="4"/>
              </svg>
              <input
                v-model="form.nickname"
                type="text"
                class="form-input"
                placeholder="请输入昵称"
                autocomplete="nickname"
              />
            </div>
          </div>

          <div class="form-group">
            <label class="form-label">密码</label>
            <div class="input-wrapper">
              <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <rect x="3" y="11" width="18" height="11" rx="2" ry="2"/>
                <path d="M7 11V7a5 5 0 0 1 10 0v4"/>
              </svg>
              <input
                v-model="form.password"
                type="password"
                class="form-input"
                :placeholder="isRegister ? '请输入密码（至少6位）' : '请输入密码'"
                autocomplete="current-password"
              />
            </div>
          </div>

          <div v-if="isRegister" class="form-group">
            <label class="form-label">确认密码</label>
            <div class="input-wrapper">
              <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <rect x="3" y="11" width="18" height="11" rx="2" ry="2"/>
                <path d="M7 11V7a5 5 0 0 1 10 0v4"/>
              </svg>
              <input
                v-model="form.confirmPassword"
                type="password"
                class="form-input"
                placeholder="请再次输入密码"
                autocomplete="new-password"
              />
            </div>
          </div>

          <button type="submit" :disabled="loading" class="login-btn">
            <span v-if="loading" class="loading-spinner">
              <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <circle class="spin" cx="12" cy="12" r="10"/>
              </svg>
            </span>
            <span v-else>{{ isRegister ? '注 册' : '登 录' }}</span>
          </button>
        </form>

        <div class="toggle-row">
          <span v-if="!isRegister" class="toggle-text">
            还没有账号？<a class="toggle-link" @click="toggleMode">立即注册</a>
          </span>
          <span v-else class="toggle-text">
            已有账号？<a class="toggle-link" @click="toggleMode">返回登录</a>
          </span>
        </div>

        <p v-if="isRegister" class="terms-notice">
          注册即表示您同意我们的
          <router-link to="/terms" class="inline-link">用户协议</router-link>
          和
          <router-link to="/privacy" class="inline-link">隐私政策</router-link>
        </p>

        <button class="back-btn" @click="goHome">
          <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M19 12H5"/>
            <path d="M12 19l-7-7 7-7"/>
          </svg>
          返回首页
        </button>

        <div class="legal-links">
          <router-link to="/privacy">隐私政策</router-link>
          <span class="legal-divider">|</span>
          <router-link to="/terms">用户协议</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow-y: auto;
  background: linear-gradient(135deg, var(--primary-light) 0%, var(--accent-light) 100%);
}

.login-bg {
  position: absolute;
  top: -200px;
  right: -200px;
  width: 600px;
  height: 600px;
  background: radial-gradient(circle, rgba(79, 70, 229, 0.15) 0%, transparent 70%);
  border-radius: 50%;
}

.login-container {
  position: relative;
  z-index: 1;
  width: 100%;
  max-width: 440px;
  padding: var(--spacing-xl);
}

.login-card {
  padding: var(--spacing-2xl);
}

.login-header {
  text-align: center;
  margin-bottom: var(--spacing-2xl);
}

.logo-wrapper {
  width: 64px;
  height: 64px;
  margin: 0 auto var(--spacing-lg);
  background: linear-gradient(135deg, var(--primary-color), var(--accent-color));
  border-radius: var(--radius-2xl);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 28px;
}

.login-title {
  font-size: var(--font-2xl);
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: var(--spacing-xs);
}

.login-subtitle {
  font-size: var(--font-sm);
  color: var(--text-secondary);
}

.login-form {
  margin-bottom: var(--spacing-xl);
}

.form-group {
  margin-bottom: var(--spacing-lg);
}

.form-label {
  display: block;
  font-size: var(--font-sm);
  font-weight: 500;
  color: var(--text-secondary);
  margin-bottom: var(--spacing-sm);
}

.input-wrapper {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  background: white;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  padding: 0 var(--spacing-md);
  transition: border-color var(--transition-fast);
}

.input-wrapper:focus-within {
  border-color: var(--primary-color);
}

.input-wrapper svg {
  width: 20px;
  height: 20px;
  color: var(--text-muted);
}

.form-input {
  flex: 1;
  padding: var(--spacing-md);
  border: none;
  outline: none;
  font-size: var(--font-base);
  color: var(--text-primary);
  background: transparent;
}

.form-input::placeholder {
  color: var(--text-muted);
}

.login-btn {
  width: 100%;
  padding: var(--spacing-md);
  background: linear-gradient(135deg, var(--primary-color), var(--primary-dark));
  color: white;
  border: none;
  border-radius: var(--radius-lg);
  font-size: var(--font-base);
  font-weight: 600;
  cursor: pointer;
  transition: all var(--transition-normal);
  display: flex;
  align-items: center;
  justify-content: center;
  gap: var(--spacing-sm);
}

.login-btn:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: var(--shadow-lg);
}

.login-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.loading-spinner {
  width: 20px;
  height: 20px;
}

.loading-spinner svg {
  animation: spin 1s linear infinite;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.back-btn {
  width: 100%;
  padding: var(--spacing-sm);
  background: transparent;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  font-size: var(--font-sm);
  color: var(--text-secondary);
  cursor: pointer;
  transition: all var(--transition-fast);
  display: flex;
  align-items: center;
  justify-content: center;
  gap: var(--spacing-sm);
}

.toggle-row {
  text-align: center;
  margin-bottom: var(--spacing-lg);
}

.toggle-text {
  font-size: var(--font-sm);
  color: var(--text-secondary);
}

.toggle-link {
  color: var(--primary-color);
  cursor: pointer;
  font-weight: 500;
  transition: color var(--transition-fast);
}

.toggle-link:hover {
  color: var(--primary-dark);
}

.terms-notice {
  text-align: center;
  font-size: var(--font-xs);
  color: var(--text-muted);
  margin-bottom: var(--spacing-lg);
}

.inline-link {
  color: var(--primary-color);
  text-decoration: none;
  font-weight: 500;
}

.inline-link:hover {
  text-decoration: underline;
}

.legal-links {
  text-align: center;
  margin-top: var(--spacing-lg);
}

.legal-links a {
  font-size: var(--font-xs);
  color: var(--text-muted);
  text-decoration: none;
}

.legal-links a:hover {
  color: var(--primary-color);
}

.legal-divider {
  margin: 0 var(--spacing-sm);
  color: var(--text-muted);
  font-size: var(--font-xs);
}

.back-btn:hover {
  border-color: var(--primary-color);
  color: var(--primary-color);
}

.back-btn svg {
  width: 16px;
  height: 16px;
}

@media (max-width: 768px) {
  .login-container {
    padding: var(--spacing-lg);
  }
  
  .login-card {
    padding: var(--spacing-xl);
  }
}
</style>