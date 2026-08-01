<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { melonApi, type MelonVO } from '@/utils/api'
import SweetnessStars from '@/components/SweetnessStars.vue'

const route = useRoute()
const router = useRouter()
const melon = ref<MelonVO | null>(null)
const loading = ref(true)
const activeImageIndex = ref(0)

const id = computed(() => Number(route.params.id))

onMounted(async () => {
  loading.value = true
  try {
    melon.value = await melonApi.getDetail(id.value)
    if (melon.value.images && melon.value.images.length > 0) {
      activeImageIndex.value = 0
    }
  } catch {
    melon.value = null
  } finally {
    loading.value = false
  }
})

const getSeasonLabel = (season: string) => {
  const map: Record<string, string> = {
    '春': '春季',
    '夏': '夏季',
    '秋': '秋季',
    '冬': '冬季'
  }
  return map[season] || season
}

const getNutritionList = (nutrition: Record<string, unknown>) => {
  return Object.entries(nutrition).map(([key, value]) => ({
    name: key,
    value: String(value)
  }))
}
</script>

<template>
  <div class="melon-detail-page">
    <!-- Loading -->
    <div v-if="loading" class="loading-wrapper">
      <div class="loading-pulse"></div>
    </div>

    <template v-else-if="melon">
      <!-- Top bar -->
      <div class="top-bar">
        <button class="back-btn" @click="router.back()">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M19 12H5"/>
            <path d="M12 19l-7-7 7-7"/>
          </svg>
          <span>返回</span>
        </button>
      </div>

      <!-- Hero image section -->
      <div class="hero-section">
        <div class="hero-image-wrap">
          <img
            :src="(melon.images[activeImageIndex] || melon.coverImage) || 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=fresh%20melon%20fruit%20on%20white%20background%20studio%20photo&image_size=square'"
            :alt="melon.name"
            class="hero-image"
          />
          <div class="hero-gradient"></div>
          <div class="hero-info">
            <span class="hero-category">{{ melon.categoryName }}</span>
            <h1 class="hero-name">{{ melon.name }}</h1>
            <p class="hero-scientific">{{ melon.scientificName }}</p>
          </div>
          <span class="season-tag" :class="melon.season">{{ getSeasonLabel(melon.season) }}</span>
        </div>

        <!-- Thumbnails -->
        <div v-if="melon.images && melon.images.length > 1" class="thumb-strip">
          <button
            v-for="(img, index) in melon.images"
            :key="index"
            :class="['thumb-dot', { active: activeImageIndex === index }]"
            @click="activeImageIndex = index"
          >
            <img :src="img" :alt="`${melon.name} ${index + 1}`" />
          </button>
        </div>
      </div>

      <!-- Quick stats -->
      <div class="quick-stats">
        <div class="stat-card">
          <div class="stat-icon-wrap sweet">
            <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M17 8.5A3.5 3.5 0 0 0 13.5 5"/>
              <path d="M7 14.5A3.5 3.5 0 0 0 10.5 18"/>
              <circle cx="12" cy="12" r="10"/>
              <path d="M8 8c.5-.5 1-1 2-1"/>
              <path d="M16 16c-.5.5-1 1-2 1"/>
            </svg>
          </div>
          <div class="stat-info">
            <span class="stat-val">{{ melon.sweetness }}/5</span>
            <span class="stat-lbl">甜度指数</span>
          </div>
          <SweetnessStars :value="melon.sweetness" size="sm" />
        </div>

        <div class="stat-card">
          <div class="stat-icon-wrap water">
            <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M12 2.69l5.66 5.66a8 8 0 1 1-11.31 0z"/>
            </svg>
          </div>
          <div class="stat-info">
            <span class="stat-val">{{ melon.waterContent }}%</span>
            <span class="stat-lbl">含水量</span>
          </div>
        </div>

        <div class="stat-card">
          <div class="stat-icon-wrap origin">
            <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M20 10c0 6-8 12-8 12s-8-6-8-12a8 8 0 0 1 16 0z"/>
              <circle cx="12" cy="10" r="3"/>
            </svg>
          </div>
          <div class="stat-info">
            <span class="stat-val origin-text">{{ melon.origin }}</span>
            <span class="stat-lbl">产地</span>
          </div>
        </div>
      </div>

      <!-- Content sections -->
      <div class="content-body">
        <!-- Description -->
        <section class="content-block">
          <div class="block-header">
            <span class="block-dot"></span>
            <h2>详细介绍</h2>
          </div>
          <p class="desc-text">{{ melon.description }}</p>
        </section>

        <!-- Nutrition -->
        <section class="content-block">
          <div class="block-header">
            <span class="block-dot green"></span>
            <h2>营养成分</h2>
          </div>
          <div class="nutrition-grid">
            <div
              v-for="item in getNutritionList(melon.nutrition)"
              :key="item.name"
              class="nutrition-card"
            >
              <span class="nutri-value">{{ item.value }}</span>
              <span class="nutri-label">{{ item.name }}</span>
            </div>
          </div>
        </section>

        <!-- Tips -->
        <section class="content-block">
          <div class="block-header">
            <span class="block-dot orange"></span>
            <h2>食用建议</h2>
          </div>
          <div class="tips-card">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <circle cx="12" cy="12" r="10"/>
              <line x1="12" y1="16" x2="12" y2="12"/>
              <line x1="12" y1="8" x2="12.01" y2="8"/>
            </svg>
            <p>{{ melon.tips }}</p>
          </div>
        </section>
      </div>
    </template>

    <!-- Error -->
    <div v-else class="error-state">
      <div class="error-illustration">
        <svg width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
          <circle cx="12" cy="12" r="10"/>
          <line x1="15" y1="9" x2="9" y2="15"/>
          <line x1="9" y1="9" x2="15" y2="15"/>
        </svg>
      </div>
      <p class="error-text">未找到该瓜类信息</p>
      <button class="error-btn" @click="router.push('/melons')">返回列表</button>
    </div>
  </div>
</template>

<style scoped>
/* ========== Page ========== */
.melon-detail-page {
  min-height: 100vh;
  background: #fafbfc;
}

/* ========== Loading ========== */
.loading-wrapper {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 100vh;
}
.loading-pulse {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background: var(--primary-color);
  opacity: 0.3;
  animation: pulse 1.2s ease-in-out infinite;
}
@keyframes pulse {
  0%, 100% { transform: scale(1); opacity: 0.3; }
  50% { transform: scale(1.3); opacity: 0.6; }
}

/* ========== Top Bar ========== */
.top-bar {
  position: sticky;
  top: 0;
  z-index: 100;
  padding: 12px 20px;
  background: rgba(250, 251, 252, 0.85);
  backdrop-filter: blur(16px);
  -webkit-backdrop-filter: blur(16px);
  border-bottom: 1px solid rgba(0,0,0,0.04);
}
.back-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 8px 16px;
  background: #fff;
  border: 1px solid #e8ecf1;
  border-radius: 10px;
  color: var(--text-secondary);
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}
.back-btn:hover {
  color: var(--primary-color);
  border-color: rgba(79, 70, 229, 0.25);
  background: var(--primary-light);
  box-shadow: 0 2px 8px rgba(79, 70, 229, 0.08);
}

/* ========== Hero ========== */
.hero-section {
  position: relative;
  max-width: 960px;
  margin: 0 auto;
  padding: 24px 20px 0;
}
.hero-image-wrap {
  position: relative;
  border-radius: 20px;
  overflow: hidden;
  aspect-ratio: 16 / 9;
  background: #eef1f5;
}
.hero-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  display: block;
}
.hero-gradient {
  position: absolute;
  inset: 0;
  background: linear-gradient(
    180deg,
    transparent 40%,
    rgba(0, 0, 0, 0.05) 70%,
    rgba(0, 0, 0, 0.45) 100%
  );
}
.hero-info {
  position: absolute;
  bottom: 28px;
  left: 28px;
  right: 28px;
  color: #fff;
}
.hero-category {
  display: inline-block;
  font-size: 12px;
  font-weight: 600;
  letter-spacing: 0.06em;
  text-transform: uppercase;
  background: rgba(255,255,255,0.2);
  backdrop-filter: blur(8px);
  padding: 4px 10px;
  border-radius: 6px;
  margin-bottom: 8px;
}
.hero-name {
  font-size: 32px;
  font-weight: 700;
  letter-spacing: 0.02em;
  margin-bottom: 4px;
  text-shadow: 0 2px 8px rgba(0,0,0,0.2);
}
.hero-scientific {
  font-size: 14px;
  font-style: italic;
  opacity: 0.8;
  margin: 0;
}
.season-tag {
  position: absolute;
  top: 20px;
  right: 20px;
  padding: 6px 14px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: 600;
  backdrop-filter: blur(12px);
  color: #fff;
  background: rgba(255,255,255,0.2);
  border: 1px solid rgba(255,255,255,0.25);
}
.season-tag.春 { background: rgba(16, 185, 129, 0.7); border-color: rgba(16, 185, 129, 0.5); }
.season-tag.夏 { background: rgba(249, 115, 22, 0.7); border-color: rgba(249, 115, 22, 0.5); }
.season-tag.秋 { background: rgba(245, 158, 11, 0.7); border-color: rgba(245, 158, 11, 0.5); }
.season-tag.冬 { background: rgba(59, 130, 246, 0.7); border-color: rgba(59, 130, 246, 0.5); }

/* Thumbnails */
.thumb-strip {
  display: flex;
  justify-content: center;
  gap: 10px;
  padding: 16px 0 0;
}
.thumb-dot {
  width: 56px;
  height: 56px;
  border-radius: 12px;
  overflow: hidden;
  border: 2px solid transparent;
  padding: 0;
  background: none;
  cursor: pointer;
  transition: all 0.25s;
  opacity: 0.6;
}
.thumb-dot:hover {
  opacity: 0.85;
}
.thumb-dot.active {
  opacity: 1;
  border-color: var(--primary-color);
  box-shadow: 0 0 0 3px rgba(79, 70, 229, 0.12);
}
.thumb-dot img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  display: block;
}

/* ========== Quick Stats ========== */
.quick-stats {
  max-width: 960px;
  margin: 28px auto 0;
  padding: 0 20px;
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 14px;
}
.stat-card {
  background: #fff;
  border: 1px solid #eef1f5;
  border-radius: 16px;
  padding: 18px 20px;
  display: flex;
  align-items: center;
  gap: 14px;
  transition: box-shadow 0.25s, transform 0.25s;
}
.stat-card:hover {
  box-shadow: 0 4px 20px rgba(0,0,0,0.04);
  transform: translateY(-1px);
}
.stat-icon-wrap {
  width: 44px;
  height: 44px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}
.stat-icon-wrap.sweet { background: #fef3c7; color: #f59e0b; }
.stat-icon-wrap.water { background: #dbeafe; color: #3b82f6; }
.stat-icon-wrap.origin { background: #ede9fe; color: #8b5cf6; }
.stat-info {
  display: flex;
  flex-direction: column;
  min-width: 0;
}
.stat-val {
  font-size: 16px;
  font-weight: 700;
  color: var(--text-primary);
  line-height: 1.3;
}
.stat-val.origin-text {
  font-size: 13px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.stat-lbl {
  font-size: 12px;
  color: var(--text-muted);
  margin-top: 1px;
}

/* ========== Content Body ========== */
.content-body {
  max-width: 720px;
  margin: 0 auto;
  padding: 32px 20px 60px;
}

.content-block {
  margin-bottom: 36px;
}

.block-header {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 16px;
}
.block-header h2 {
  font-size: 20px;
  font-weight: 700;
  color: var(--text-primary);
  margin: 0;
}
.block-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: var(--primary-color);
  flex-shrink: 0;
}
.block-dot.green { background: #10b981; }
.block-dot.orange { background: #f59e0b; }

/* Description */
.desc-text {
  font-size: 15px;
  line-height: 1.85;
  color: var(--text-secondary);
  margin: 0;
}

/* Nutrition */
.nutrition-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(140px, 1fr));
  gap: 10px;
}
.nutrition-card {
  background: #fff;
  border: 1px solid #eef1f5;
  border-radius: 14px;
  padding: 16px 18px;
  text-align: center;
  transition: box-shadow 0.25s;
}
.nutrition-card:hover {
  box-shadow: 0 2px 12px rgba(0,0,0,0.04);
}
.nutri-value {
  display: block;
  font-size: 20px;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 4px;
}
.nutri-label {
  font-size: 12px;
  color: var(--text-muted);
}

/* Tips */
.tips-card {
  display: flex;
  gap: 14px;
  padding: 18px 20px;
  background: #fffbeb;
  border: 1px solid #fde68a;
  border-radius: 14px;
  color: #92400e;
}
.tips-card svg {
  flex-shrink: 0;
  margin-top: 2px;
  color: #f59e0b;
}
.tips-card p {
  font-size: 14px;
  line-height: 1.7;
  margin: 0;
  color: #78350f;
}

/* ========== Error ========== */
.error-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 60vh;
  text-align: center;
}
.error-illustration {
  color: var(--text-muted);
  margin-bottom: 20px;
  opacity: 0.5;
}
.error-text {
  font-size: 16px;
  color: var(--text-secondary);
  margin-bottom: 24px;
}
.error-btn {
  padding: 10px 28px;
  background: var(--primary-color);
  color: #fff;
  border: none;
  border-radius: 10px;
  font-size: 15px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.25s;
}
.error-btn:hover {
  background: var(--primary-dark);
  box-shadow: 0 4px 16px rgba(79, 70, 229, 0.25);
}

/* ========== Responsive ========== */
@media (max-width: 768px) {
  .hero-image-wrap {
    aspect-ratio: 4 / 3;
    border-radius: 14px;
  }
  .hero-name {
    font-size: 24px;
  }
  .hero-info {
    bottom: 20px;
    left: 20px;
    right: 20px;
  }
  .quick-stats {
    grid-template-columns: 1fr;
    gap: 10px;
  }
  .stat-card {
    padding: 14px 16px;
  }
  .nutrition-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>