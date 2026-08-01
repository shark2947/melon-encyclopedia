<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { melonApi, categoryApi, type MelonVO, type Category } from '@/utils/api'
import { storage } from '@/utils/storage'
import GlassCard from '@/components/GlassCard.vue'
import SweetnessStars from '@/components/SweetnessStars.vue'

const router = useRouter()
const randomMelons = ref<MelonVO[]>([])
const categories = ref<Category[]>([])
const loading = ref(true)

const isLoggedIn = computed(() => !!storage.getToken())

onMounted(async () => {
  loading.value = true
  try {
    const [melons, cats] = await Promise.all([
      melonApi.getRandom(6),
      categoryApi.getAll()
    ])
    randomMelons.value = melons
    categories.value = cats.sort((a, b) => (a.sortOrder || 0) - (b.sortOrder || 0))
  } catch {
    randomMelons.value = []
    categories.value = []
  } finally {
    loading.value = false
  }
})

const goToDetail = (id: number) => {
  if (!isLoggedIn.value) {
    router.push('/login')
    return
  }
  router.push(`/melons/${id}`)
}

const goToList = (categoryId?: number) => {
  if (!isLoggedIn.value) {
    router.push('/login')
    return
  }
  if (categoryId) {
    router.push({ path: '/melons', query: { categoryId: String(categoryId) } })
  } else {
    router.push('/melons')
  }
}

const getSeasonLabel = (season: string) => {
  const map: Record<string, string> = {
    '春': '春季',
    '夏': '夏季',
    '秋': '秋季',
    '冬': '冬季'
  }
  return map[season] || season
}
</script>

<template>
  <div class="home-page">
    <section class="hero">
      <div class="hero-content">
        <h1 class="hero-title animate-fade-in-up">
          探索<span class="text-gradient">瓜类</span>世界
        </h1>
        <p class="hero-subtitle animate-fade-in-up delay-100">
          从传统西瓜到稀有品种，了解每一种瓜的独特魅力
        </p>
        <button class="hero-btn animate-fade-in-up delay-200" @click="goToList">
          开始探索
        </button>
      </div>
      <div class="hero-decoration"></div>
    </section>

    <section class="categories-section">
      <div class="container">
        <h2 class="section-title">分类浏览</h2>
        <div class="categories-grid">
          <div
            v-for="cat in categories"
            :key="cat.id"
            class="category-item glass-card"
            @click="goToList(cat.id)"
          >
            <div class="category-icon">
              <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M21 16V8a2 2 0 0 0-1-1.73l-7-4a2 2 0 0 0-2 0l-7 4A2 2 0 0 0 3 8v8a2 2 0 0 0 1 1.73l7 4a2 2 0 0 0 2 0l7-4A2 2 0 0 0 21 16z"/>
                <polyline points="3.27 6.96 12 12.01 20.73 6.96"/>
                <line x1="12" y1="22.08" x2="12" y2="12"/>
              </svg>
            </div>
            <span class="category-name">{{ cat.name }}</span>
          </div>
        </div>
      </div>
    </section>

    <section class="featured-section">
      <div class="container">
        <div class="section-header">
          <h2 class="section-title">今日推荐</h2>
          <button class="view-all" @click="goToList">查看全部</button>
        </div>
        
        <div v-if="!loading" class="melons-grid">
          <GlassCard
            v-for="(melon, index) in randomMelons"
            :key="melon.id"
            :class="{ 'animate-fade-in-up': true }"
            :style="{ animationDelay: `${index * 100}ms` }"
            @click="goToDetail(melon.id)"
          >
            <div class="melon-card">
              <div class="melon-image-wrapper">
                <img
                  :src="melon.coverImage || 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=fresh%20melon%20fruit%20on%20white%20background%20studio%20photo&image_size=square'"
                  :alt="melon.name"
                  class="melon-image"
                />
                <span class="season-badge">{{ getSeasonLabel(melon.season) }}</span>
              </div>
              <div class="melon-info">
                <div class="melon-category">{{ melon.categoryName }}</div>
                <h3 class="melon-name">{{ melon.name }}</h3>
                <p class="melon-scientific">{{ melon.scientificName }}</p>
                <div class="melon-meta">
                  <SweetnessStars :value="melon.sweetness" />
                  <span class="water-content">{{ melon.waterContent }}% 含水量</span>
                </div>
                <p class="melon-origin">{{ melon.origin }}</p>
              </div>
            </div>
          </GlassCard>
        </div>
        
        <div v-else class="loading-state">
          <div class="skeleton-card" v-for="i in 6" :key="i"></div>
        </div>
      </div>
    </section>

    <section class="stats-section">
      <div class="container">
        <div class="stats-grid">
          <div class="stat-item glass-card">
            <div class="stat-number">100+</div>
            <div class="stat-label">瓜类品种</div>
          </div>
          <div class="stat-item glass-card">
            <div class="stat-number">50+</div>
            <div class="stat-label">产地覆盖</div>
          </div>
          <div class="stat-item glass-card">
            <div class="stat-number">10万+</div>
            <div class="stat-label">浏览次数</div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.home-page {
  min-height: 100vh;
  background: linear-gradient(180deg, #EEF2FF 0%, #F8FAFC 40%, #FFF7ED 100%);
}

.hero {
  position: relative;
  padding: 80px 20px 120px;
  text-align: center;
  overflow: hidden;
}

.hero-content {
  position: relative;
  z-index: 1;
  max-width: 800px;
  margin: 0 auto;
}

.hero-title {
  font-size: var(--font-4xl);
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: var(--spacing-lg);
  line-height: 1.2;
}

.hero-subtitle {
  font-size: var(--font-lg);
  color: var(--text-secondary);
  margin-bottom: var(--spacing-2xl);
  line-height: 1.6;
}

.hero-btn {
  background: linear-gradient(135deg, var(--primary-color), var(--primary-dark));
  color: white;
  border: none;
  padding: var(--spacing-md) var(--spacing-xl);
  border-radius: var(--radius-xl);
  font-size: var(--font-base);
  font-weight: 600;
  cursor: pointer;
  transition: all var(--transition-normal);
}

.hero-btn:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-xl);
}

.hero-decoration {
  position: absolute;
  top: -100px;
  right: -100px;
  width: 400px;
  height: 400px;
  background: radial-gradient(circle, rgba(79, 70, 229, 0.1) 0%, transparent 70%);
  border-radius: 50%;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.categories-section {
  padding: var(--spacing-2xl) 0;
}

.section-title {
  font-size: var(--font-2xl);
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--spacing-xl);
}

.categories-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(120px, 1fr));
  gap: var(--spacing-lg);
}

.category-item {
  padding: var(--spacing-lg);
  text-align: center;
  cursor: pointer;
}

.category-icon {
  width: 48px;
  height: 48px;
  margin: 0 auto var(--spacing-md);
  background: linear-gradient(135deg, var(--primary-light), var(--accent-light));
  border-radius: var(--radius-xl);
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--primary-color);
  font-size: 20px;
}

.category-name {
  font-size: var(--font-sm);
  font-weight: 500;
  color: var(--text-primary);
}

.featured-section {
  padding: var(--spacing-2xl) 0;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: var(--spacing-xl);
}

.view-all {
  background: transparent;
  border: none;
  color: var(--primary-color);
  font-size: var(--font-sm);
  font-weight: 500;
  cursor: pointer;
  transition: color var(--transition-fast);
}

.view-all:hover {
  color: var(--primary-dark);
}

.melons-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: var(--spacing-lg);
}

.melon-card {
  overflow: hidden;
}

.melon-image-wrapper {
  position: relative;
  width: 100%;
  height: 200px;
  overflow: hidden;
  border-radius: var(--radius-xl);
}

.melon-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform var(--transition-slow);
}

.glass-card:hover .melon-image {
  transform: scale(1.05);
}

.season-badge {
  position: absolute;
  top: var(--spacing-md);
  right: var(--spacing-md);
  background: rgba(255, 255, 255, 0.9);
  backdrop-filter: blur(8px);
  padding: var(--spacing-xs) var(--spacing-sm);
  border-radius: var(--radius-md);
  font-size: var(--font-xs);
  font-weight: 500;
  color: var(--accent-color);
}

.melon-info {
  padding: var(--spacing-md);
}

.melon-category {
  font-size: var(--font-xs);
  color: var(--primary-color);
  font-weight: 500;
  margin-bottom: var(--spacing-xs);
}

.melon-name {
  font-size: var(--font-lg);
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--spacing-xs);
}

.melon-scientific {
  font-size: var(--font-xs);
  color: var(--text-muted);
  font-style: italic;
  margin-bottom: var(--spacing-sm);
}

.melon-meta {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
  margin-bottom: var(--spacing-sm);
}

.water-content {
  font-size: var(--font-xs);
  color: var(--text-secondary);
}

.melon-origin {
  font-size: var(--font-xs);
  color: var(--text-muted);
}

.loading-state {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: var(--spacing-lg);
}

.skeleton-card {
  height: 350px;
  background: linear-gradient(90deg, var(--bg-tertiary) 25%, var(--border-light) 50%, var(--bg-tertiary) 75%);
  background-size: 200% 100%;
  animation: shimmer 1.5s infinite;
  border-radius: var(--radius-xl);
}

@keyframes shimmer {
  0% { background-position: 200% 0; }
  100% { background-position: -200% 0; }
}

.stats-section {
  padding: var(--spacing-2xl) 0;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: var(--spacing-lg);
}

.stat-item {
  padding: var(--spacing-xl);
  text-align: center;
}

.stat-number {
  font-size: var(--font-3xl);
  font-weight: 700;
  background: linear-gradient(135deg, var(--primary-color), var(--accent-color));
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  margin-bottom: var(--spacing-sm);
}

.stat-label {
  font-size: var(--font-sm);
  color: var(--text-secondary);
}

@media (max-width: 768px) {
  .hero {
    padding: 60px 20px 80px;
  }
  
  .hero-title {
    font-size: var(--font-3xl);
  }
  
  .hero-subtitle {
    font-size: var(--font-base);
  }
  
  .section-title {
    font-size: var(--font-xl);
  }
  
  .melons-grid {
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  }
  
  .stats-grid {
    grid-template-columns: repeat(3, 1fr);
  }
  
  .stat-number {
    font-size: var(--font-2xl);
  }
}
</style>