<template>
  <div class="layout-shell">
    <aside class="layout-aside">
      <SidebarMenu />
    </aside>
    <section class="layout-main">
      <header class="layout-header">
        <TopHeader />
      </header>
      <main class="layout-content">
        <router-view />
      </main>
    </section>
  </div>
</template>

<script setup>
import SidebarMenu from './SidebarMenu.vue'
import TopHeader from './TopHeader.vue'
</script>

<style scoped>
.layout-shell {
  display: flex;
  height: 100vh;
  background: var(--bg-page);
}

.layout-aside {
  width: 220px;
  background: linear-gradient(180deg, #0c2148 0%, #102f67 100%);
  box-shadow: 3px 0 15px rgba(8, 29, 77, 0.2);
  z-index: 10;
}

.layout-main {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
}

.layout-header {
  height: 64px;
  background: #fff;
  border-bottom: 1px solid var(--line-color);
  box-shadow: 0 3px 10px rgba(8, 29, 77, 0.05);
  z-index: 5;
}

.layout-content {
  flex: 1;
  overflow: auto;
  padding: 20px;
  background: var(--bg-page);
}

@media (max-width: 960px) {
  .layout-aside {
    width: 72px;
  }
}
</style>
