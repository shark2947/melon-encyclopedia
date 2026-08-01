<script setup lang="ts">
import { ref, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { melonApi, categoryApi, type MelonVO, type Category, type PageResult } from '@/utils/api'
import GlassCard from '@/components/GlassCard.vue'
import SweetnessStars from '@/components/SweetnessStars.vue'

const router = useRouter()
const route = useRoute()
const melons = ref<MelonVO[]>([])
const categories = ref<Category[]>([])
const loading = ref(true)
const currentPage = ref(1)
const pageSize = ref(12)
const total = ref(0)
const filters = ref({
  categoryId: undefined as number | undefined,
  season: '',
  keyword: ''
})

const seasons = ['春季', '夏季', '秋季', '冬季']

const fetchMelons = async () => {
  loading.value = true
  try {
    const data = await melonApi.getPage({
      page: currentPage.value,
      size: pageSize.value,
      categoryId: filters.value.categoryId,
      season: filters.value.season ? filters.value.season.slice(0, 1) : undefined,
      keyword: filters.value.keyword || undefined
    }) as PageResult<MelonVO>
    melons.value = data.records
    total.value = data.total
  } catch {
    melons.value = []
    total.value = 0
  } finally {
    loading.value = false
  }
}

const fetchCategories = async () => {
  try {
    categories.value = await categoryApi.getAll()
  } catch {
    categories.value = []
  }
}

onMounted(async () => {
  const categoryId = route.query.categoryId
  if (categoryId) {
    const num = Number(categoryId)
    if (!Number.isNaN(num)) {
      filters.value.categoryId = num
    }
  }
  await fetchCategories()
  await fetchMelons()
})

watch(currentPage, () => {
  fetchMelons()
})

watch(filters, () => {
  currentPage.value = 1
  fetchMelons()
}, { deep: true })

const goToDetail = (id: number) => {
  router.push(`/melons/${id}`)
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
  <div class="melon-list-page">
    <div class="page-header">
      <div class="container">
        <h1 class="page-title">瓜类百科</h1>
        <p class="page-subtitle">探索各类瓜的独特魅力</p>
      </div>
    </div>

    <div class="container main-content">
      <aside class="sidebar">
        <div class="filter-section glass-card">
          <h3 class="filter-title">筛选条件</h3>
          
          <div class="filter-group">
            <label class="filter-label">分类</label>
            <select
              v-model="filters.categoryId"
              class="filter-select"
            >
              <option :value="undefined">全部分类</option>
              <option v-for="cat in categories" :key="cat.id" :value="cat.id">
                {{ cat.name }}
              </option>
            </select>
          </div>

          <div class="filter-group">
            <label class="filter-label">季节</label>
            <div class="season-tags">
              <button
                v-for="s in seasons"
                :key="s"
                :class="['season-tag', { active: filters.season === s }]"
                @click="filters.season = filters.season === s ? '' : s"
              >
                {{ s }}
              </button>
            </div>
          </div>

          <div class="filter-group">
            <label class="filter-label">搜索</label>
            <input
              v-model="filters.keyword"
              type="text"
              class="filter-input"
              placeholder="搜索瓜类名称..."
            />
          </div>

          <button class="reset-btn" @click="filters = { categoryId: undefined, season: '', keyword: '' }">
            重置筛选
          </button>
        </div>
      </aside>

      <main class="content">
        <div class="content-header">
          <span class="result-count">共 {{ total }} 个结果</span>
        </div>

        <div v-if="!loading && melons.length > 0" class="melons-grid">
          <GlassCard
            v-for="(melon, index) in melons"
            :key="melon.id"
            :class="{ 'animate-fade-in-up': true }"
            :style="{ animationDelay: `${(index % 4) * 50}ms` }"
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
                  <span class="water-content">{{ melon.waterContent }}%</span>
                </div>
                <p class="melon-origin">{{ melon.origin }}</p>
              </div>
            </div>
          </GlassCard>
        </div>

        <div v-else-if="!loading && melons.length === 0" class="empty-state">
          <div class="empty-icon">
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
              <circle cx="12" cy="12" r="10"/>
              <path d="M8 15s1.5-2 4-2 4 2 4 2"/>
              <line x1="9" y1="9" x2="9.01" y2="9"/>
              <line x1="15" y1="9" x2="15.01" y2="9"/>
            </svg>
          </div>
          <p>暂无符合条件的瓜类</p>
        </div>

        <div v-else class="loading-state">
          <div class="skeleton-card" v-for="i in 8" :key="i"></div>
        </div>

        <div v-if="total > pageSize" class="pagination-wrapper">
          <el-pagination
            v-model:current-page="currentPage"
            :page-size="pageSize"
            :total="total"
            layout="prev, pager, next"
            background
            class="pagination"
          />
        </div>
      </main>
    </div>
  </div>
</template>

<style scoped>
.melon-list-page {
  min-height: 100vh;
  background: var(--bg-secondary);
}

.page-header {
  background: linear-gradient(135deg, var(--primary-color), var(--primary-dark));
  padding: var(--spacing-2xl) 20px;
}

.page-header .container {
  max-width: 1200px;
  margin: 0 auto;
}

.page-title {
  font-size: var(--font-3xl);
  font-weight: 700;
  color: white;
  margin-bottom: var(--spacing-sm);
}

.page-subtitle {
  font-size: var(--font-base);
  color: rgba(255, 255, 255, 0.8);
}

.main-content {
  display: grid;
  grid-template-columns: 280px 1fr;
  gap: var(--spacing-xl);
  padding: var(--spacing-2xl) 20px;
}

.sidebar {
  position: sticky;
  top: var(--spacing-xl);
  height: fit-content;
}

.filter-section {
  padding: var(--spacing-xl);
}

.filter-title {
  font-size: var(--font-lg);
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--spacing-lg);
}

.filter-group {
  margin-bottom: var(--spacing-lg);
}

.filter-label {
  display: block;
  font-size: var(--font-sm);
  font-weight: 500;
  color: var(--text-secondary);
  margin-bottom: var(--spacing-sm);
}

.filter-select {
  width: 100%;
  padding: var(--spacing-sm);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  font-size: var(--font-sm);
  background: white;
  color: var(--text-primary);
  cursor: pointer;
}

.filter-select:focus {
  outline: none;
  border-color: var(--primary-color);
}

.season-tags {
  display: flex;
  flex-wrap: wrap;
  gap: var(--spacing-sm);
}

.season-tag {
  padding: var(--spacing-xs) var(--spacing-md);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  font-size: var(--font-sm);
  background: white;
  color: var(--text-secondary);
  cursor: pointer;
  transition: all var(--transition-fast);
}

.season-tag:hover {
  border-color: var(--primary-color);
  color: var(--primary-color);
}

.season-tag.active {
  background: var(--primary-light);
  border-color: var(--primary-color);
  color: var(--primary-color);
}

.filter-input {
  width: 100%;
  padding: var(--spacing-sm);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  font-size: var(--font-sm);
  background: white;
  color: var(--text-primary);
}

.filter-input:focus {
  outline: none;
  border-color: var(--primary-color);
}

.filter-input::placeholder {
  color: var(--text-muted);
}

.reset-btn {
  width: 100%;
  padding: var(--spacing-sm);
  border: none;
  border-radius: var(--radius-lg);
  font-size: var(--font-sm);
  font-weight: 500;
  background: var(--bg-tertiary);
  color: var(--text-secondary);
  cursor: pointer;
  transition: background var(--transition-fast);
}

.reset-btn:hover {
  background: var(--border-color);
}

.content-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: var(--spacing-xl);
}

.result-count {
  font-size: var(--font-sm);
  color: var(--text-secondary);
}

.melons-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
  gap: var(--spacing-lg);
}

.melon-card {
  overflow: hidden;
}

.melon-image-wrapper {
  position: relative;
  width: 100%;
  height: 180px;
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
  top: var(--spacing-sm);
  right: var(--spacing-sm);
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

.empty-state {
  text-align: center;
  padding: var(--spacing-2xl);
}

.empty-icon {
  width: 64px;
  height: 64px;
  margin: 0 auto var(--spacing-lg);
  color: var(--text-muted);
}

.empty-state p {
  font-size: var(--font-base);
  color: var(--text-secondary);
}

.loading-state {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
  gap: var(--spacing-lg);
}

.skeleton-card {
  height: 320px;
  background: linear-gradient(90deg, var(--bg-tertiary) 25%, var(--border-light) 50%, var(--bg-tertiary) 75%);
  background-size: 200% 100%;
  animation: shimmer 1.5s infinite;
  border-radius: var(--radius-xl);
}

@keyframes shimmer {
  0% { background-position: 200% 0; }
  100% { background-position: -200% 0; }
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  padding: var(--spacing-xl) 0;
}

.pagination :deep(.el-pagination.is-background .el-pager li:not(.disabled).active) {
  background: var(--primary-color);
}

@media (max-width: 992px) {
  .main-content {
    grid-template-columns: 1fr;
  }
  
  .sidebar {
    position: static;
  }
  
  .filter-section {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
    gap: var(--spacing-lg);
  }
  
  .filter-group {
    margin-bottom: 0;
  }
  
  .reset-btn {
    grid-column: 1 / -1;
  }
}

@media (max-width: 768px) {
  .page-title {
    font-size: var(--font-2xl);
  }
  
  .melons-grid {
    grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
  }
}
</style>