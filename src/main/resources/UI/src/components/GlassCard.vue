<script setup lang="ts">
defineProps<{
  clickable?: boolean
}>()
</script>

<template>
  <div :class="['glass-card', { 'clickable': clickable }]">
    <slot></slot>
  </div>
</template>

<style scoped>
.glass-card {
  background: rgba(255, 255, 255, 0.85);
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.5);
  border-radius: var(--radius-xl);
  box-shadow: var(--shadow-md);
  transition: transform var(--transition-normal), box-shadow var(--transition-normal);
}

.glass-card:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-lg);
}

.clickable {
  cursor: pointer;
}
</style>