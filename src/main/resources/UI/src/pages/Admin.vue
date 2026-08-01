<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { melonApi, categoryApi, adminApi, type MelonVO, type Category, type PageResult, type MelonFormData } from '@/utils/api'
import { useUserStore } from '@/store/user'
import GlassCard from '@/components/GlassCard.vue'
import SweetnessStars from '@/components/SweetnessStars.vue'
import ImageUploader from '@/components/ImageUploader.vue'

const router = useRouter()
const userStore = useUserStore()

const melons = ref<MelonVO[]>([])
const categories = ref<Category[]>([])
const loading = ref(true)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const searchKeyword = ref('')

const showModal = ref(false)
const isEditing = ref(false)
const form = ref<MelonFormData>({
  name: '',
  scientificName: '',
  categoryId: 1,
  origin: '',
  season: '',
  sweetness: 3,
  waterContent: 0,
  description: '',
  nutrition: '',
  tips: '',
  coverImage: '',
  images: ''
})

const seasons = ['春季', '夏季', '秋季', '冬季']

const fetchMelons = async () => {
  loading.value = true
  try {
    const data = await melonApi.getPage({
      page: currentPage.value,
      size: pageSize.value,
      keyword: searchKeyword.value || undefined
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
  await fetchCategories()
  await fetchMelons()
})

const handleSearch = () => {
  currentPage.value = 1
  fetchMelons()
}

const handleAdd = () => {
  isEditing.value = false
  form.value = {
    name: '',
    scientificName: '',
    categoryId: categories.value[0]?.id || 1,
    origin: '',
    season: '',
    sweetness: 3,
    waterContent: 0,
    description: '',
    nutrition: '',
    tips: '',
    coverImage: '',
    images: ''
  }
  showModal.value = true
}

const handleEdit = (melon: MelonVO) => {
  isEditing.value = true
  // 根据 categoryName 从 categories 中查找对应的 categoryId
  const matchedCategory = categories.value.find(c => c.name === melon.categoryName)
  form.value = {
    id: melon.id,
    name: melon.name,
    scientificName: melon.scientificName,
    categoryId: matchedCategory?.id || categories.value[0]?.id || 1,
    origin: melon.origin,
    season: melon.season?.length > 1 ? melon.season.slice(0, 1) : melon.season,
    sweetness: melon.sweetness,
    waterContent: melon.waterContent,
    description: melon.description || '',
    nutrition: typeof melon.nutrition === 'object' ? JSON.stringify(melon.nutrition) : (melon.nutrition as string || ''),
    tips: melon.tips || '',
    coverImage: melon.coverImage || '',
    images: Array.isArray(melon.images) ? melon.images.join(',') : (melon.images as string || '')
  }
  showModal.value = true
}

const handleDelete = async (id: number) => {
  try {
    await ElMessageBox.confirm('确定要删除这个瓜类吗？', '确认删除', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await adminApi.deleteMelon(id)
    ElMessage.success('删除成功')
    fetchMelons()
  } catch {
    ElMessage.info('已取消删除')
  }
}

const handleSubmit = async () => {
  if (!form.value.name) {
    ElMessage.warning('请输入名称')
    return
  }

  // 构建提交数据，将空字符串的 JSON 字段转为 null，NaN 转为 null
  const submitData = { ...form.value }
  // 修复 v-model.number 清空输入框时产生的 NaN 值
  if (Number.isNaN(submitData.waterContent)) {
    submitData.waterContent = null as unknown as number
  }
  if (Number.isNaN(submitData.sweetness)) {
    submitData.sweetness = null as unknown as number
  }
  if (Number.isNaN(submitData.categoryId)) {
    submitData.categoryId = null as unknown as number
  }
  if (submitData.nutrition === '') {
    submitData.nutrition = null
  }
  if (submitData.images === '') {
    submitData.images = null
  }

  try {
    if (isEditing.value && submitData.id && !Number.isNaN(submitData.id)) {
      await adminApi.updateMelon(submitData.id, submitData)
      ElMessage.success('更新成功')
    } else {
      await adminApi.addMelon(submitData)
      ElMessage.success('添加成功')
    }
    showModal.value = false
    fetchMelons()
  } catch {
    // error handled by interceptor
  }
}

const handleLogout = () => {
  userStore.logout()
  router.push('/')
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

const handleCoverImageUpload = (url: string) => {
  form.value.coverImage = url
}

const handleImagesUpload = (value: string) => {
  form.value.images = value
}

</script>

<template>
  <div class="admin-page">
    <header class="admin-header">
      <div class="header-content">
        <div class="header-left">
          <h1 class="admin-title">后台管理</h1>
          <p class="admin-subtitle">瓜类百科管理系统</p>
        </div>
        <button class="logout-btn" @click="handleLogout">
          <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4"/>
            <polyline points="16 17 21 12 16 7"/>
            <line x1="21" y1="12" x2="9" y2="12"/>
          </svg>
          退出登录
        </button>
      </div>
    </header>

    <main class="admin-main">
      <div class="container">
        <div class="page-header">
          <div class="header-info">
            <h2 class="page-title">瓜类管理</h2>
            <p class="page-desc">管理所有瓜类数据</p>
          </div>
          <button class="add-btn" @click="handleAdd">
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <line x1="12" y1="5" x2="12" y2="19"/>
              <line x1="5" y1="12" x2="19" y2="12"/>
            </svg>
            添加瓜类
          </button>
        </div>

        <div class="search-bar glass-card">
          <input
            v-model="searchKeyword"
            type="text"
            class="search-input"
            placeholder="搜索瓜类名称..."
            @keyup.enter="handleSearch"
          />
          <button class="search-btn" @click="handleSearch">
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <circle cx="11" cy="11" r="8"/>
              <line x1="21" y1="21" x2="16.65" y2="16.65"/>
            </svg>
          </button>
        </div>

        <GlassCard class="table-card">
          <div v-if="!loading && melons.length > 0" class="melon-table">
            <table>
              <thead>
                <tr>
                  <th>封面</th>
                  <th>名称</th>
                  <th>分类</th>
                  <th>甜度</th>
                  <th>季节</th>
                  <th>浏览量</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="melon in melons" :key="melon.id">
                  <td>
                    <img
                      :src="melon.coverImage || 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=fresh%20melon%20fruit%20on%20white%20background%20studio%20photo&image_size=square'"
                      :alt="melon.name"
                      class="cover-thumb"
                    />
                  </td>
                  <td>
                    <div class="melon-name-cell">
                      <span class="melon-name">{{ melon.name }}</span>
                      <span class="melon-scientific">{{ melon.scientificName }}</span>
                    </div>
                  </td>
                  <td>{{ melon.categoryName }}</td>
                  <td>
                    <SweetnessStars :value="melon.sweetness" size="sm" />
                  </td>
                  <td>{{ getSeasonLabel(melon.season) }}</td>
                  <td>{{ melon.viewCount }}</td>
                  <td>
                    <div class="action-buttons">
                      <button class="action-btn edit" @click="handleEdit(melon)">
                        <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                          <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"/>
                          <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"/>
                        </svg>
                      </button>
                      <button class="action-btn delete" @click="handleDelete(melon.id)">
                        <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                          <path d="M3 6h18"/>
                          <path d="M19 6v14c0 1-1 2-2 2H7c-1 0-2-1-2-2V6"/>
                          <path d="M8 6V4c0-1 1-2 2-2h4c1 0 2 1 2 2v2"/>
                        </svg>
                      </button>
                    </div>
                  </td>
                </tr>
              </tbody>
            </table>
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
            <p>暂无数据</p>
          </div>

          <div v-else class="loading-state">
            <div class="skeleton-row" v-for="i in 5" :key="i"></div>
          </div>
        </GlassCard>

        <div v-if="total > pageSize" class="pagination-wrapper">
          <el-pagination
            v-model:current-page="currentPage"
            :page-size="pageSize"
            :total="total"
            layout="prev, pager, next"
            background
            @current-change="fetchMelons"
            class="pagination"
          />
        </div>
      </div>
    </main>

    <el-dialog
      v-model="showModal"
      :title="isEditing ? '编辑瓜类' : '添加瓜类'"
      width="600px"
      :close-on-click-modal="false"
      class="modal-dialog"
    >
      <div class="form-container">
        <div class="form-row">
          <div class="form-col">
            <label class="form-label">名称 *</label>
            <input
              v-model="form.name"
              type="text"
              class="form-input"
              placeholder="请输入名称"
            />
          </div>
          <div class="form-col">
            <label class="form-label">拉丁学名</label>
            <input
              v-model="form.scientificName"
              type="text"
              class="form-input"
              placeholder="请输入拉丁学名"
            />
          </div>
        </div>

        <div class="form-row">
          <div class="form-col">
            <label class="form-label">分类 *</label>
            <select v-model="form.categoryId" class="form-select">
              <option v-for="cat in categories" :key="cat.id" :value="cat.id">
                {{ cat.name }}
              </option>
            </select>
          </div>
          <div class="form-col">
            <label class="form-label">季节</label>
            <select v-model="form.season" class="form-select">
              <option value="">请选择季节</option>
              <option v-for="s in seasons" :key="s" :value="s.slice(0, 1)">
                {{ s }}
              </option>
            </select>
          </div>
        </div>

        <div class="form-row">
          <div class="form-col">
            <label class="form-label">甜度</label>
            <div class="sweetness-input">
              <SweetnessStars :value="form.sweetness" interactive v-model="form.sweetness" />
              <span class="sweetness-value">{{ form.sweetness }}/5</span>
            </div>
          </div>
          <div class="form-col">
            <label class="form-label">含水量 (%)</label>
            <input
              v-model.number="form.waterContent"
              type="number"
              class="form-input"
              placeholder="请输入含水量"
              min="0"
              max="100"
            />
          </div>
        </div>

        <div class="form-row">
          <div class="form-col">
            <label class="form-label">产地</label>
            <input
              v-model="form.origin"
              type="text"
              class="form-input"
              placeholder="请输入产地，多个用分号隔开"
            />
          </div>
        </div>

        <div class="form-row">
          <div class="form-col-full">
            <label class="form-label">封面图</label>
            <ImageUploader :model-value="form.coverImage" @update:model-value="handleCoverImageUpload" single />
          </div>
        </div>

        <div class="form-row">
          <div class="form-col-full">
            <label class="form-label">多图</label>
            <ImageUploader :model-value="form.images" @update:model-value="handleImagesUpload" />
          </div>
        </div>

        <div class="form-row">
          <div class="form-col-full">
            <label class="form-label">详细介绍</label>
            <textarea
              v-model="form.description"
              class="form-textarea"
              placeholder="请输入详细介绍"
              rows="3"
            ></textarea>
          </div>
        </div>

        <div class="form-row">
          <div class="form-col-full">
            <label class="form-label">营养成分 (JSON)</label>
            <textarea
              v-model="form.nutrition"
              class="form-textarea"
              placeholder='{"热量": "30千卡", "维生素C": "10mg"}'
              rows="3"
            ></textarea>
          </div>
        </div>

        <div class="form-row">
          <div class="form-col-full">
            <label class="form-label">食用建议</label>
            <textarea
              v-model="form.tips"
              class="form-textarea"
              placeholder="请输入食用/挑选建议"
              rows="3"
            ></textarea>
          </div>
        </div>
      </div>

      <template #footer>
        <button class="modal-btn cancel" @click="showModal = false">取消</button>
        <button class="modal-btn confirm" @click="handleSubmit">
          {{ isEditing ? '更新' : '添加' }}
        </button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.admin-page {
  min-height: 100vh;
  background: var(--bg-secondary);
}

.admin-header {
  background: linear-gradient(135deg, var(--primary-color), var(--primary-dark));
  padding: var(--spacing-lg) 20px;
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-content {
  max-width: 1400px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-left {
  color: white;
}

.admin-title {
  font-size: var(--font-xl);
  font-weight: 600;
  margin-bottom: var(--spacing-xs);
}

.admin-subtitle {
  font-size: var(--font-sm);
  opacity: 0.8;
}

.logout-btn {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  background: rgba(255, 255, 255, 0.2);
  border: none;
  color: white;
  padding: var(--spacing-sm) var(--spacing-md);
  border-radius: var(--radius-lg);
  font-size: var(--font-sm);
  cursor: pointer;
  transition: background var(--transition-fast);
}

.logout-btn:hover {
  background: rgba(255, 255, 255, 0.3);
}

.logout-btn svg {
  width: 16px;
  height: 16px;
}

.admin-main {
  padding: var(--spacing-2xl) 20px;
}

.container {
  max-width: 1400px;
  margin: 0 auto;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: var(--spacing-xl);
}

.header-info {
  display: flex;
  flex-direction: column;
}

.page-title {
  font-size: var(--font-2xl);
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--spacing-xs);
}

.page-desc {
  font-size: var(--font-sm);
  color: var(--text-secondary);
}

.add-btn {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  background: linear-gradient(135deg, var(--primary-color), var(--primary-dark));
  color: white;
  border: none;
  padding: var(--spacing-sm) var(--spacing-lg);
  border-radius: var(--radius-lg);
  font-size: var(--font-sm);
  font-weight: 500;
  cursor: pointer;
  transition: all var(--transition-normal);
}

.add-btn:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-lg);
}

.add-btn svg {
  width: 18px;
  height: 18px;
}

.search-bar {
  display: flex;
  gap: var(--spacing-sm);
  padding: var(--spacing-sm);
  margin-bottom: var(--spacing-xl);
}

.search-input {
  flex: 1;
  padding: var(--spacing-sm) var(--spacing-md);
  border: none;
  border-radius: var(--radius-lg);
  font-size: var(--font-base);
  background: white;
  color: var(--text-primary);
}

.search-input:focus {
  outline: none;
}

.search-input::placeholder {
  color: var(--text-muted);
}

.search-btn {
  background: var(--primary-color);
  border: none;
  color: white;
  padding: var(--spacing-sm) var(--spacing-md);
  border-radius: var(--radius-lg);
  cursor: pointer;
  transition: background var(--transition-fast);
}

.search-btn:hover {
  background: var(--primary-dark);
}

.search-btn svg {
  width: 20px;
  height: 20px;
}

.table-card {
  padding: var(--spacing-xl);
  overflow-x: auto;
}

.melon-table {
  width: 100%;
  min-width: 800px;
}

.melon-table table {
  width: 100%;
  border-collapse: collapse;
}

.melon-table th {
  text-align: left;
  padding: var(--spacing-md);
  font-size: var(--font-sm);
  font-weight: 600;
  color: var(--text-secondary);
  border-bottom: 2px solid var(--border-color);
}

.melon-table td {
  padding: var(--spacing-md);
  font-size: var(--font-sm);
  color: var(--text-primary);
  border-bottom: 1px solid var(--border-light);
  vertical-align: middle;
}

.cover-thumb {
  width: 60px;
  height: 60px;
  object-fit: cover;
  border-radius: var(--radius-md);
}

.melon-name-cell {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-xs);
}

.melon-name-cell .melon-name {
  font-weight: 500;
}

.melon-name-cell .melon-scientific {
  font-size: var(--font-xs);
  color: var(--text-muted);
  font-style: italic;
}

.action-buttons {
  display: flex;
  gap: var(--spacing-sm);
}

.action-btn {
  width: 36px;
  height: 36px;
  border: none;
  border-radius: var(--radius-md);
  cursor: pointer;
  transition: all var(--transition-fast);
  display: flex;
  align-items: center;
  justify-content: center;
}

.action-btn svg {
  width: 18px;
  height: 18px;
}

.action-btn.edit {
  background: var(--primary-light);
  color: var(--primary-color);
}

.action-btn.edit:hover {
  background: var(--primary-color);
  color: white;
}

.action-btn.delete {
  background: rgba(239, 68, 68, 0.1);
  color: var(--danger-color);
}

.action-btn.delete:hover {
  background: var(--danger-color);
  color: white;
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
  display: flex;
  flex-direction: column;
  gap: var(--spacing-md);
}

.skeleton-row {
  height: 60px;
  background: linear-gradient(90deg, var(--bg-tertiary) 25%, var(--border-light) 50%, var(--bg-tertiary) 75%);
  background-size: 200% 100%;
  animation: shimmer 1.5s infinite;
  border-radius: var(--radius-md);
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

.form-container {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-lg);
}

.form-row {
  display: flex;
  gap: var(--spacing-lg);
}

.form-col {
  flex: 1;
}

.form-col-full {
  flex: 1;
  min-width: 100%;
}

.form-label {
  display: block;
  font-size: var(--font-sm);
  font-weight: 500;
  color: var(--text-secondary);
  margin-bottom: var(--spacing-sm);
}

.form-input {
  width: 100%;
  padding: var(--spacing-sm);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  font-size: var(--font-base);
  background: white;
  color: var(--text-primary);
}

.form-input:focus {
  outline: none;
  border-color: var(--primary-color);
}

.form-select {
  width: 100%;
  padding: var(--spacing-sm);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  font-size: var(--font-base);
  background: white;
  color: var(--text-primary);
  cursor: pointer;
}

.form-select:focus {
  outline: none;
  border-color: var(--primary-color);
}

.sweetness-input {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
}

.sweetness-value {
  font-size: var(--font-sm);
  font-weight: 600;
  color: var(--primary-color);
}

.form-textarea {
  width: 100%;
  padding: var(--spacing-sm);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  font-size: var(--font-base);
  background: white;
  color: var(--text-primary);
  resize: vertical;
  font-family: inherit;
}

.form-textarea:focus {
  outline: none;
  border-color: var(--primary-color);
}

.form-textarea::placeholder {
  color: var(--text-muted);
}

.modal-btn {
  padding: var(--spacing-sm) var(--spacing-lg);
  border: none;
  border-radius: var(--radius-lg);
  font-size: var(--font-sm);
  font-weight: 500;
  cursor: pointer;
  transition: all var(--transition-fast);
}

.modal-btn.cancel {
  background: var(--bg-tertiary);
  color: var(--text-secondary);
}

.modal-btn.cancel:hover {
  background: var(--border-color);
}

.modal-btn.confirm {
  background: linear-gradient(135deg, var(--primary-color), var(--primary-dark));
  color: white;
}

.modal-btn.confirm:hover {
  transform: translateY(-1px);
  box-shadow: var(--shadow-md);
}

@media (max-width: 768px) {
  .admin-header {
    padding: var(--spacing-md) 20px;
  }
  
  .admin-title {
    font-size: var(--font-lg);
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: var(--spacing-md);
  }
  
  .form-row {
    flex-direction: column;
  }
}
</style>