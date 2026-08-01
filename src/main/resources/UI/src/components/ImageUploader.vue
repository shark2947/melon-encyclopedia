<script setup lang="ts">
import { ref, computed, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { uploadApi } from '@/utils/api'

const props = defineProps<{
  modelValue: string | undefined
  single?: boolean
}>()

const emit = defineEmits<{
  'update:modelValue': [value: string | string[]]
}>()

const imageList = ref<string[]>([])
const uploading = ref(false)
const fileInput = ref<HTMLInputElement | null>(null)

const openFileDialog = () => {
  fileInput.value?.click()
}

watch(() => props.modelValue, (val) => {
  if (val) {
    try {
      const parsed = JSON.parse(val)
      imageList.value = Array.isArray(parsed) ? parsed : [parsed]
    } catch {
      imageList.value = [val]
    }
  } else {
    imageList.value = []
  }
}, { immediate: true })

const uploadText = computed(() => {
  if (uploading.value) return '上传中...'
  if (props.single) {
    return imageList.value.length > 0 ? '点击更换图片' : '点击上传图片'
  }
  return '点击上传图片或拖拽到此处'
})

const uploadFile = async (file: File) => {
  if (!file.type.startsWith('image/')) {
    ElMessage.warning('请上传图片文件')
    return null
  }

  if (file.size > 5 * 1024 * 1024) {
    ElMessage.warning('图片大小不能超过5MB')
    return null
  }

  return await uploadApi.uploadImage(file)
}

const handleFileSelect = async (event: Event) => {
  const target = event.target as HTMLInputElement
  const files = target.files
  if (!files || files.length === 0) return

  const maxCount = props.single ? 1 : 6
  const remaining = maxCount - imageList.value.length
  const filesToProcess = Array.from(files).slice(0, remaining)

  uploading.value = true
  try {
    for (const file of filesToProcess) {
      const url = await uploadFile(file)
      if (!url) continue

      if (props.single) {
        imageList.value = [url]
        emit('update:modelValue', url)
      } else {
        if (imageList.value.length < 6) {
          imageList.value.push(url)
          emit('update:modelValue', JSON.stringify(imageList.value))
        }
      }
    }
  } catch {
    ElMessage.error('图片上传失败，请重试')
  } finally {
    uploading.value = false
  }

  target.value = ''
}

const handleDelete = (index: number) => {
  imageList.value.splice(index, 1)
  if (props.single) {
    emit('update:modelValue', imageList.value[0] || '')
  } else {
    emit('update:modelValue', JSON.stringify(imageList.value))
  }
}

const handleDragOver = (e: DragEvent) => {
  e.preventDefault()
}

const handleDrop = async (e: DragEvent) => {
  e.preventDefault()
  const files = e.dataTransfer?.files
  if (!files || files.length === 0) return

  const maxCount = props.single ? 1 : 6
  const remaining = maxCount - imageList.value.length
  const filesToProcess = Array.from(files).slice(0, remaining)

  uploading.value = true
  try {
    for (const file of filesToProcess) {
      const url = await uploadFile(file)
      if (!url) continue

      if (props.single) {
        imageList.value = [url]
        emit('update:modelValue', url)
      } else {
        if (imageList.value.length < 6) {
          imageList.value.push(url)
          emit('update:modelValue', JSON.stringify(imageList.value))
        }
      }
    }
  } catch {
    ElMessage.error('图片上传失败，请重试')
  } finally {
    uploading.value = false
  }
}
</script>

<template>
  <div class="image-uploader">
    <input
      ref="fileInput"
      type="file"
      class="file-input"
      accept="image/*"
      :multiple="!single"
      @change="handleFileSelect"
    />

    <div
      v-if="single && imageList.length > 0"
      class="single-preview"
      @click="openFileDialog"
      @dragover="handleDragOver"
      @drop="handleDrop"
    >
      <img :src="imageList[0]" alt="预览" />
      <div class="preview-overlay">
        <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"/>
          <polyline points="17 8 12 3 7 8"/>
          <line x1="12" y1="3" x2="12" y2="15"/>
        </svg>
      </div>
      <button class="delete-btn" @click.stop="handleDelete(0)">
        <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <line x1="18" y1="6" x2="6" y2="18"/>
          <line x1="6" y1="6" x2="18" y2="18"/>
        </svg>
      </button>
    </div>

    <div
      v-else
      class="upload-area"
      @click="openFileDialog"
      @dragover="handleDragOver"
      @drop="handleDrop"
    >
      <div class="upload-icon">
        <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"/>
          <polyline points="17 8 12 3 7 8"/>
          <line x1="12" y1="3" x2="12" y2="15"/>
        </svg>
      </div>
      <span class="upload-text">{{ uploadText }}</span>
      <span class="upload-hint">支持 JPG, PNG, GIF，最大 5MB</span>
    </div>

    <div v-if="!single && imageList.length > 0" class="image-grid">
      <div
        v-for="(image, index) in imageList"
        :key="index"
        class="image-item"
      >
        <img :src="image" :alt="`图片 ${index + 1}`" />
        <button class="image-delete" @click="handleDelete(index)">
          <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <line x1="18" y1="6" x2="6" y2="18"/>
            <line x1="6" y1="6" x2="18" y2="18"/>
          </svg>
        </button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.image-uploader {
  width: 100%;
}

.upload-area {
  border: 2px dashed var(--border-color);
  border-radius: var(--radius-lg);
  padding: var(--spacing-xl);
  text-align: center;
  cursor: pointer;
  transition: all var(--transition-normal);
  background: var(--bg-secondary);
}

.upload-area:hover {
  border-color: var(--primary-color);
  background: var(--primary-light);
}

.upload-icon {
  width: 48px;
  height: 48px;
  margin: 0 auto var(--spacing-md);
  color: var(--text-muted);
}

.upload-text {
  display: block;
  font-size: var(--font-base);
  font-weight: 500;
  color: var(--text-primary);
  margin-bottom: var(--spacing-xs);
}

.upload-hint {
  display: block;
  font-size: var(--font-sm);
  color: var(--text-muted);
}

.file-input {
  display: none;
}

.single-preview {
  position: relative;
  width: 200px;
  height: 150px;
  border-radius: var(--radius-lg);
  overflow: hidden;
  cursor: pointer;
  border: 2px dashed transparent;
  transition: all var(--transition-normal);
}

.single-preview:hover {
  border-color: var(--primary-color);
}

.single-preview img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.preview-overlay {
  position: absolute;
  inset: 0;
  background: rgba(0, 0, 0, 0.4);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity var(--transition-fast);
}

.single-preview:hover .preview-overlay {
  opacity: 1;
}

.preview-overlay svg {
  width: 32px;
  height: 32px;
  color: white;
}

.delete-btn {
  position: absolute;
  top: var(--spacing-sm);
  right: var(--spacing-sm);
  width: 28px;
  height: 28px;
  background: rgba(239, 68, 68, 0.9);
  border: none;
  border-radius: 50%;
  color: white;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: background var(--transition-fast);
}

.delete-btn:hover {
  background: var(--danger-color);
}

.delete-btn svg {
  width: 14px;
  height: 14px;
}

.image-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(100px, 1fr));
  gap: var(--spacing-sm);
  margin-top: var(--spacing-md);
}

.image-item {
  position: relative;
  width: 100%;
  aspect-ratio: 1;
  border-radius: var(--radius-md);
  overflow: hidden;
}

.image-item img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.image-delete {
  position: absolute;
  top: 4px;
  right: 4px;
  width: 24px;
  height: 24px;
  background: rgba(239, 68, 68, 0.9);
  border: none;
  border-radius: 50%;
  color: white;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: background var(--transition-fast);
}

.image-delete:hover {
  background: var(--danger-color);
}

.image-delete svg {
  width: 12px;
  height: 12px;
}
</style>