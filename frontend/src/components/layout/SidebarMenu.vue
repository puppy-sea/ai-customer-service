<template>
  <div class="sidebar-wrap">
    <div class="brand">
      <div class="brand-logo">AI</div>
      <div class="brand-text">
        <div class="brand-title">客服管理</div>
        <div class="brand-sub">Customer Service</div>
      </div>
    </div>

    <el-menu
      router
      :default-active="activePath"
      class="menu"
      background-color="transparent"
      text-color="#d6e2ff"
      active-text-color="#ffffff"
    >
      <el-menu-item v-for="item in menus" :key="item.path" :index="item.path">
        <el-icon><component :is="item.icon" /></el-icon>
        <span>{{ item.label }}</span>
      </el-menu-item>
    </el-menu>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { Monitor, CollectionTag, ChatDotRound, Setting } from '@element-plus/icons-vue'

const route = useRoute()

const activePath = computed(() => route.path)

const menus = [
  { path: '/dashboard', label: '控制台', icon: Monitor },
  { path: '/knowledge', label: '知识库管理', icon: CollectionTag },
  { path: '/conversations', label: '对话记录', icon: ChatDotRound },
  { path: '/settings', label: 'AI设置', icon: Setting }
]
</script>

<style scoped>
.sidebar-wrap {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.brand {
  height: 64px;
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 0 16px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.brand-logo {
  width: 34px;
  height: 34px;
  border-radius: 10px;
  background: linear-gradient(135deg, #2f82ff, #62d3ff);
  color: #fff;
  font-size: 16px;
  font-weight: 700;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.brand-text {
  min-width: 0;
}

.brand-title {
  font-size: 14px;
  font-weight: 700;
  color: #ffffff;
  letter-spacing: 0.5px;
}

.brand-sub {
  font-size: 11px;
  color: #8ea9de;
}

.menu {
  border-right: none;
  margin-top: 8px;
}

:deep(.el-menu-item) {
  margin: 8px 10px;
  border-radius: 10px;
}

:deep(.el-menu-item.is-active) {
  background: linear-gradient(90deg, #2f82ff 0%, #326dff 100%);
  box-shadow: 0 8px 18px rgba(46, 117, 255, 0.28);
}

@media (max-width: 960px) {
  .brand-text {
    display: none;
  }

  .brand {
    justify-content: center;
    padding: 0;
  }

  :deep(.el-menu-item span) {
    display: none;
  }

  :deep(.el-menu-item .el-icon) {
    margin-right: 0;
    font-size: 18px;
  }
}
</style>
