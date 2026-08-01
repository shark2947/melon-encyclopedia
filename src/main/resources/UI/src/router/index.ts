import { createRouter, createWebHistory } from 'vue-router'
import { storage } from '@/utils/storage'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('@/pages/Home.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/melons',
    name: 'MelonList',
    component: () => import('@/pages/MelonList.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/melons/:id',
    name: 'MelonDetail',
    component: () => import('@/pages/MelonDetail.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/pages/Login.vue')
  },
  {
    path: '/privacy',
    name: 'Privacy',
    component: () => import('@/pages/Privacy.vue')
  },
  {
    path: '/terms',
    name: 'Terms',
    component: () => import('@/pages/Terms.vue')
  },
  {
    path: '/admin',
    name: 'Admin',
    component: () => import('@/pages/Admin.vue'),
    meta: { requiresAuth: true, requiresAdmin: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  }
})

router.beforeEach((to) => {
  const token = storage.getToken()

  // 已登录用户访问登录页，自动跳转首页
  if (to.path === '/login' && token) {
    return { path: '/' }
  }

  if (to.meta.requiresAuth) {
    if (!token) {
      return { path: '/login' }
    }
  }
  
  if (to.meta.requiresAdmin) {
    const user = storage.getUser()
    if (user?.role !== 'ADMIN') {
      return { path: '/' }
    }
  }
})

export default router