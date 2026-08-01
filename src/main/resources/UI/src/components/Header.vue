<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/store/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const isScrolled = ref(false)
const isMobileMenuOpen = ref(false)

const navItems = [
  { name: '首页', path: '/' },
  { name: '瓜类百科', path: '/melons' }
]

const handleScroll = () => {
  isScrolled.value = window.scrollY > 20
}

const goToPage = (path: string) => {
  router.push(path)
  isMobileMenuOpen.value = false
}

const handleLogout = () => {
  userStore.logout()
  router.push('/')
  isMobileMenuOpen.value = false
}

onMounted(() => {
  window.addEventListener('scroll', handleScroll)
})

onUnmounted(() => {
  window.removeEventListener('scroll', handleScroll)
})
</script>

<template>
  <header :class="['header', { scrolled: isScrolled }]">
    <div class="header-content">
      <div class="logo" @click="goToPage('/')">
        <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <circle cx="12" cy="12" r="10"/>
          <path d="M8 15s1.5-2 4-2 4 2 4 2"/>
          <line x1="9" y1="9" x2="9.01" y2="9"/>
          <line x1="15" y1="9" x2="15.01" y2="9"/>
        </svg>
        <span class="logo-text">Melonday</span>
      </div>

      <nav class="nav">
        <button
          v-for="item in navItems"
          :key="item.path"
          :class="['nav-item', { active: route.path === item.path }]"
          @click="goToPage(item.path)"
        >
          {{ item.name }}
        </button>
      </nav>

      <div class="header-right">
        <template v-if="userStore.isLoggedIn">
          <button v-if="userStore.isAdmin" class="nav-item" @click="goToPage('/admin')">
            管理后台
          </button>
          <button class="logout-btn" @click="handleLogout">
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4"/>
              <polyline points="16 17 21 12 16 7"/>
              <line x1="21" y1="12" x2="9" y2="12"/>
            </svg>
            <span>退出</span>
          </button>
        </template>
        <template v-else>
          <button class="login-btn" @click="goToPage('/login')">
            登录
          </button>
        </template>

        <button class="mobile-menu-btn" @click="isMobileMenuOpen = !isMobileMenuOpen">
          <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <line x1="3" y1="6" x2="21" y2="6"/>
            <line x1="3" y1="12" x2="21" y2="12"/>
            <line x1="3" y1="18" x2="21" y2="18"/>
          </svg>
        </button>
      </div>
    </div>

    <div :class="['mobile-menu', { open: isMobileMenuOpen }]">
      <button
        v-for="item in navItems"
        :key="item.path"
        :class="['mobile-nav-item', { active: route.path === item.path }]"
        @click="goToPage(item.path)"
      >
        {{ item.name }}
      </button>
      <template v-if="userStore.isLoggedIn">
        <button v-if="userStore.isAdmin" class="mobile-nav-item" @click="goToPage('/admin')">
          管理后台
        </button>
        <button class="mobile-nav-item logout" @click="handleLogout">
          退出登录
        </button>
      </template>
      <template v-else>
        <button class="mobile-nav-item login" @click="goToPage('/login')">
          登录
        </button>
      </template>
    </div>
  </header>
</template>

<style scoped>
.header {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
  padding: var(--spacing-md) 20px;
  background: transparent;
  transition: all var(--transition-normal);
}

.header.scrolled {
  background: rgba(255, 255, 255, 0.9);
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  box-shadow: var(--shadow-md);
}

.header-content {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  cursor: pointer;
  color: var(--text-primary);
}

.logo svg {
  width: 28px;
  height: 28px;
}

.logo-text {
  font-size: var(--font-lg);
  font-weight: 700;
}

.nav {
  display: flex;
  gap: var(--spacing-xl);
}

.nav-item {
  background: transparent;
  border: none;
  font-size: var(--font-base);
  font-weight: 500;
  color: var(--text-secondary);
  cursor: pointer;
  transition: color var(--transition-fast);
}

.nav-item:hover {
  color: var(--primary-color);
}

.nav-item.active {
  color: var(--primary-color);
}

.header-right {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
}

.login-btn {
  background: linear-gradient(135deg, var(--primary-color), var(--primary-dark));
  color: white;
  border: none;
  padding: var(--spacing-xs) var(--spacing-lg);
  border-radius: var(--radius-lg);
  font-size: var(--font-sm);
  font-weight: 500;
  cursor: pointer;
  transition: all var(--transition-normal);
}

.login-btn:hover {
  transform: translateY(-1px);
  box-shadow: var(--shadow-md);
}

.logout-btn {
  display: flex;
  align-items: center;
  gap: var(--spacing-xs);
  background: transparent;
  border: none;
  color: var(--text-secondary);
  font-size: var(--font-sm);
  cursor: pointer;
  transition: color var(--transition-fast);
}

.logout-btn:hover {
  color: var(--danger-color);
}

.logout-btn svg {
  width: 16px;
  height: 16px;
}

.mobile-menu-btn {
  display: none;
  background: transparent;
  border: none;
  color: var(--text-primary);
  cursor: pointer;
}

.mobile-menu-btn svg {
  width: 24px;
  height: 24px;
}

.mobile-menu {
  display: none;
  position: absolute;
  top: 100%;
  left: 0;
  right: 0;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  box-shadow: var(--shadow-lg);
  padding: var(--spacing-lg) 20px;
  transform: translateY(-10px);
  opacity: 0;
  visibility: hidden;
  transition: all var(--transition-normal);
}

.mobile-menu.open {
  transform: translateY(0);
  opacity: 1;
  visibility: visible;
}

.mobile-nav-item {
  display: block;
  width: 100%;
  text-align: left;
  background: transparent;
  border: none;
  padding: var(--spacing-md) 0;
  font-size: var(--font-base);
  color: var(--text-primary);
  cursor: pointer;
  transition: color var(--transition-fast);
  border-bottom: 1px solid var(--border-light);
}

.mobile-nav-item:last-child {
  border-bottom: none;
}

.mobile-nav-item:hover {
  color: var(--primary-color);
}

.mobile-nav-item.active {
  color: var(--primary-color);
  font-weight: 500;
}

.mobile-nav-item.login {
  background: linear-gradient(135deg, var(--primary-color), var(--primary-dark));
  color: white;
  border-radius: var(--radius-lg);
  text-align: center;
  border: none;
  margin-top: var(--spacing-md);
}

.mobile-nav-item.logout {
  color: var(--danger-color);
}

@media (max-width: 768px) {
  .nav {
    display: none;
  }
  
  .logout-btn span {
    display: none;
  }
  
  .mobile-menu-btn {
    display: block;
  }
  
  .mobile-menu {
    display: block;
  }
}
</style>