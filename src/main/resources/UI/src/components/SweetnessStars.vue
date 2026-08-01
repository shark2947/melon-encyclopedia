<script setup lang="ts">
import { computed } from 'vue'

const props = defineProps<{
  value: number
  size?: 'sm' | 'md' | 'lg'
  interactive?: boolean
}>()

const emit = defineEmits<{
  'update:modelValue': [value: number]
}>()

const sizeClasses = computed(() => {
  const sizes: Record<string, string> = {
    sm: '14px',
    md: '18px',
    lg: '24px'
  }
  return sizes[props.size || 'md']
})

const stars = computed(() => {
  return Array.from({ length: 5 }, (_, i) => i + 1)
})

const handleClick = (index: number) => {
  if (props.interactive) {
    emit('update:modelValue', index)
  }
}
</script>

<template>
  <div class="sweetness-stars">
    <svg
      v-for="star in stars"
      :key="star"
      :width="sizeClasses"
      :height="sizeClasses"
      :class="['star', { filled: star <= value, interactive: interactive }]"
      viewBox="0 0 24 24"
      fill="currentColor"
      @click="handleClick(star)"
    >
      <path d="M12 2l3.09 6.26L22 9.27l-5 4.87 1.18 6.88L12 17.77l-6.18 3.25L7 14.14 2 9.27l6.91-1.01L12 2z"/>
    </svg>
  </div>
</template>

<style scoped>
.sweetness-stars {
  display: flex;
  gap: 2px;
}

.star {
  color: var(--border-color);
  transition: color var(--transition-fast);
  flex-shrink: 0;
}

.star.filled {
  color: var(--accent-color);
}

.star.interactive {
  cursor: pointer;
}

.star.interactive:hover {
  color: var(--accent-color);
}

.star.interactive:hover ~ .star {
  color: var(--border-color);
}
</style>