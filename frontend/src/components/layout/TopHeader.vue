<template>
  <div class="top-header">
    <div class="title">
      <h3>{{ pageTitle }}</h3>
      <p>AI智能客服管理系统</p>
    </div>

    <div class="user-area">
      <el-avatar :size="34" class="avatar">
        {{ displayName.slice(0, 1) }}
      </el-avatar>
      <span class="name">{{ displayName }}</span>
      <el-button link type="primary" @click="handleLogout">退出</el-button>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { ElMessageBox } from 'element-plus'
import { useRoute, useRouter } from 'vue-router'

import { clearAuth, getUser } from '@/utils/auth'
import { normalizeMojibakeText } from '@/utils/text'

const route = useRoute()
const router = useRouter()

const user = computed(() => getUser() || {})
const displayName = computed(() => {
  const raw = user.value.nickname || user.value.username || '管理员'
  return normalizeMojibakeText(raw)
})
const pageTitle = computed(() => route.meta.title || '控制台')

function handleLogout() {
  ElMessageBox.confirm('确认退出当前登录状态吗？', '退出登录', {
    confirmButtonText: '退出',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      clearAuth()
      router.replace('/login')
    })
    .catch(() => {})
}
</script>

<style scoped>
.top-header {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 18px 0 20px;
}

.title h3 {
  margin: 0;
  font-size: 18px;
  color: var(--text-main);
}

.title p {
  margin: 2px 0 0;
  font-size: 12px;
  color: var(--text-sub);
}

.user-area {
  display: flex;
  align-items: center;
  gap: 10px;
}

.avatar {
  background: linear-gradient(135deg, #296bff, #1cb4ff);
  color: #fff;
}

.name {
  color: var(--text-main);
  font-weight: 600;
}
</style>
