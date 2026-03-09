<template>
  <div class="login-page">
    <div class="login-left">
      <h1>AI智能客服管理系统</h1>
      <p>统一管理知识库、会话流程与智能回复能力，快速搭建电商客服中台。</p>
      <ul>
        <li>智能问答匹配与人工转接</li>
        <li>知识库可视化维护与检索</li>
        <li>对话与服务数据实时看板</li>
      </ul>
    </div>

    <div class="login-card">
      <h2>欢迎登录</h2>
      <p class="desc">请输入账号信息进入控制台</p>

      <el-form ref="formRef" :model="form" :rules="rules" label-position="top" @keyup.enter="onSubmit">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" placeholder="请输入用户名" size="large" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="form.password"
            placeholder="请输入密码"
            show-password
            type="password"
            size="large"
          />
        </el-form-item>
        <el-button class="login-btn" type="primary" size="large" :loading="loading" @click="onSubmit">
          登录系统
        </el-button>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useRoute, useRouter } from 'vue-router'

import { loginApi } from '@/api'
import { setAuth } from '@/utils/auth'
import { normalizeMojibakeText } from '@/utils/text'

const router = useRouter()
const route = useRoute()

const loading = ref(false)
const formRef = ref()

const form = reactive({
  username: 'admin',
  password: 'admin123'
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

function onSubmit() {
  formRef.value.validate(async (valid) => {
    if (!valid) {
      return
    }

    loading.value = true
    try {
      const data = await loginApi(form)
      setAuth(data.token, {
        userId: data.userId,
        username: data.username,
        nickname: normalizeMojibakeText(data.nickname)
      })
      ElMessage.success('登录成功')
      const redirect = route.query.redirect || '/dashboard'
      router.replace(String(redirect))
    } finally {
      loading.value = false
    }
  })
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 1.15fr 0.85fr;
  background:
    radial-gradient(circle at 20% 20%, rgba(72, 151, 255, 0.35) 0%, transparent 50%),
    radial-gradient(circle at 80% 70%, rgba(11, 56, 170, 0.28) 0%, transparent 48%),
    linear-gradient(135deg, #091a39 0%, #143e85 100%);
}

.login-left {
  display: flex;
  flex-direction: column;
  justify-content: center;
  padding: 0 9vw;
  color: #eff6ff;
}

.login-left h1 {
  margin: 0;
  font-size: 44px;
  line-height: 1.2;
  letter-spacing: 1px;
}

.login-left p {
  margin: 20px 0 24px;
  color: rgba(239, 246, 255, 0.88);
  max-width: 520px;
  line-height: 1.7;
}

.login-left ul {
  margin: 0;
  padding-left: 18px;
  line-height: 2;
  color: #cddfff;
}

.login-card {
  width: 420px;
  margin: auto;
  background: rgba(255, 255, 255, 0.98);
  border-radius: 20px;
  box-shadow: 0 25px 60px rgba(4, 26, 77, 0.35);
  padding: 36px 34px 32px;
}

.login-card h2 {
  margin: 0;
  font-size: 28px;
  color: #0f2349;
}

.desc {
  margin: 6px 0 24px;
  font-size: 13px;
  color: var(--text-sub);
}

.login-btn {
  width: 100%;
  margin-top: 8px;
  height: 44px;
  font-weight: 600;
  border: none;
  background: linear-gradient(120deg, #2265f8, #1796ff);
}

@media (max-width: 1080px) {
  .login-page {
    grid-template-columns: 1fr;
  }

  .login-left {
    display: none;
  }

  .login-card {
    width: calc(100% - 48px);
    max-width: 420px;
  }
}
</style>
