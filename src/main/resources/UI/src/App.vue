<script setup lang="ts">
import { useRoute } from 'vue-router'
import Header from '@/components/Header.vue'

const route = useRoute()

const hideHeader = ['/login', '/admin', '/privacy', '/terms'].includes(route.path)
</script>

<template>
  <div class="app">
    <Header v-if="!hideHeader" />
    <main :class="['main-content', { 'has-header': !hideHeader }]">
      <router-view />
    </main>
    <footer class="footer">
      <div class="container">
        <p>&copy; 2024 Melonday. All rights reserved.</p>
      </div>
    </footer>
  </div>
</template>

<style scoped>
.app {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.main-content {
  flex: 1;
}

.main-content.has-header {
  padding-top: 70px;
}

.footer {
  background: var(--bg-tertiary);
  padding: var(--spacing-xl);
  text-align: center;
}

.footer .container {
  max-width: 1200px;
  margin: 0 auto;
}

.footer p {
  font-size: var(--font-sm);
  color: var(--text-muted);
}

.footer-links {
  margin-bottom: var(--spacing-sm);
}

.footer-links a {
  font-size: var(--font-sm);
  color: var(--text-muted);
  text-decoration: none;
  transition: color var(--transition-fast);
}

.footer-links a:hover {
  color: var(--primary-color);
}

.footer-divider {
  margin: 0 var(--spacing-sm);
  color: var(--text-muted);
}
</style>