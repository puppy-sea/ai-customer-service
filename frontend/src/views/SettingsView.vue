<template>
  <div class="settings-page">
    <el-card shadow="never">
      <template #header>
        <div class="header">
          <div>
            <h3>AI回复策略设置</h3>
            <p>本页面配置保存到浏览器 localStorage，用于演示。</p>
          </div>
        </div>
      </template>

      <el-form label-width="120px" class="form">
        <el-form-item label="自动回复开关">
          <el-switch
            v-model="form.autoReply"
            inline-prompt
            active-text="开启"
            inactive-text="关闭"
          />
        </el-form-item>

        <el-form-item label="回复风格">
          <el-radio-group v-model="form.replyStyle">
            <el-radio-button label="professional">专业</el-radio-button>
            <el-radio-button label="friendly">友好</el-radio-button>
            <el-radio-button label="concise">简洁</el-radio-button>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="欢迎语">
          <el-input
            v-model="form.welcomeMessage"
            type="textarea"
            :rows="4"
            maxlength="200"
            show-word-limit
            placeholder="请输入客服欢迎语"
          />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="saveSettings">保存设置</el-button>
          <el-button @click="resetSettings">恢复默认</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="never" class="preview-card">
      <template #header>效果预览</template>
      <div class="preview">
        <el-tag :type="form.autoReply ? 'success' : 'info'">
          {{ form.autoReply ? '自动回复已开启' : '自动回复已关闭' }}
        </el-tag>
        <p class="line"><b>回复风格：</b>{{ styleText }}</p>
        <p class="line"><b>欢迎语：</b>{{ form.welcomeMessage }}</p>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { computed, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

const STORAGE_KEY = 'ai_cs_settings'

const defaultSettings = {
  autoReply: true,
  replyStyle: 'professional',
  welcomeMessage: '您好，欢迎来到在线客服中心，请问有什么可以帮您？'
}

const form = reactive({ ...defaultSettings })

const styleMap = {
  professional: '专业',
  friendly: '友好',
  concise: '简洁'
}

const styleText = computed(() => styleMap[form.replyStyle] || '专业')

function loadSettings() {
  const raw = localStorage.getItem(STORAGE_KEY)
  if (!raw) {
    return
  }
  try {
    const parsed = JSON.parse(raw)
    Object.assign(form, defaultSettings, parsed)
  } catch {
    Object.assign(form, defaultSettings)
  }
}

function saveSettings() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(form))
  ElMessage.success('设置已保存')
}

function resetSettings() {
  ElMessageBox.confirm('确认恢复默认设置吗？', '提示', {
    type: 'warning',
    confirmButtonText: '恢复',
    cancelButtonText: '取消'
  })
    .then(() => {
      Object.assign(form, defaultSettings)
      saveSettings()
    })
    .catch(() => {})
}

loadSettings()
</script>

<style scoped>
.settings-page {
  display: grid;
  gap: 16px;
  grid-template-columns: 1.4fr 1fr;
}

.header h3 {
  margin: 0;
  color: #1a3a6f;
}

.header p {
  margin: 6px 0 0;
  font-size: 12px;
  color: #6d88b6;
}

.form {
  margin-top: 12px;
  max-width: 760px;
}

.preview-card {
  border: 1px solid var(--line-color);
}

.preview {
  display: flex;
  flex-direction: column;
  gap: 12px;
  color: #2f4c7c;
}

.line {
  margin: 0;
  line-height: 1.75;
}

@media (max-width: 1080px) {
  .settings-page {
    grid-template-columns: 1fr;
  }
}
</style>
