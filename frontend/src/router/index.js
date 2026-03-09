import { createRouter, createWebHistory } from 'vue-router'

import AppLayout from '@/components/layout/AppLayout.vue'
import { getToken } from '@/utils/auth'
import LoginView from '@/views/LoginView.vue'
import DashboardView from '@/views/DashboardView.vue'
import KnowledgeView from '@/views/KnowledgeView.vue'
import ConversationsView from '@/views/ConversationsView.vue'
import SettingsView from '@/views/SettingsView.vue'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: LoginView,
    meta: { title: '登录', public: true }
  },
  {
    path: '/',
    component: AppLayout,
    redirect: '/dashboard',
    children: [
      {
        path: '/dashboard',
        name: 'Dashboard',
        component: DashboardView,
        meta: { title: '控制台' }
      },
      {
        path: '/knowledge',
        name: 'Knowledge',
        component: KnowledgeView,
        meta: { title: '知识库管理' }
      },
      {
        path: '/conversations',
        name: 'Conversations',
        component: ConversationsView,
        meta: { title: '对话记录' }
      },
      {
        path: '/settings',
        name: 'Settings',
        component: SettingsView,
        meta: { title: 'AI设置' }
      }
    ]
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = getToken()
  const isPublic = !!to.meta.public

  if (!isPublic && !token) {
    next({ path: '/login', query: { redirect: to.fullPath } })
    return
  }

  if (to.path === '/login' && token) {
    next('/dashboard')
    return
  }

  next()
})

router.afterEach((to) => {
  const title = to.meta.title ? `${to.meta.title} - AI客服管理系统` : 'AI客服管理系统'
  document.title = title
})

export default router
