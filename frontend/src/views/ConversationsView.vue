<template>
  <div class="conv-page">
    <section class="list-panel">
      <div class="panel-title">会话列表</div>
      <el-scrollbar class="list-scroll">
        <div
          v-for="item in conversations"
          :key="item.id"
          class="conv-item"
          :class="{ active: activeConversationId === item.id }"
          @click="selectConversation(item)"
        >
          <div class="row">
            <span class="name">{{ item.visitorName || '访客' }}</span>
            <el-tag size="small" :type="statusTag(item.status)">
              {{ statusLabel(item.status) }}
            </el-tag>
          </div>
          <div class="meta">
            <span>ID: {{ item.id }}</span>
            <span>{{ formatTime(item.startTime) }}</span>
          </div>
        </div>
      </el-scrollbar>
    </section>

    <section class="chat-panel">
      <template v-if="detail">
        <div class="chat-header">
          <div>
            <h3>{{ detail.conversation.visitorName || '访客' }}</h3>
            <p>
              {{ detail.conversation.sessionId }}
              <span class="dot">·</span>
              {{ detail.conversation.visitorIp || '--' }}
            </p>
          </div>
          <el-tag :type="statusTag(detail.conversation.status)">
            {{ statusLabel(detail.conversation.status) }}
          </el-tag>
        </div>

        <el-scrollbar class="msg-scroll">
          <div v-for="msg in detail.messages" :key="msg.id" class="msg-row" :class="msg.role">
            <div class="bubble">
              <div class="role">{{ roleLabel(msg.role) }}</div>
              <div class="content">{{ msg.content }}</div>
              <div class="time">{{ formatTime(msg.createTime) }}</div>
            </div>
          </div>
        </el-scrollbar>
      </template>

      <el-empty v-else description="请选择左侧会话查看详情" />
    </section>
  </div>
</template>

<script setup>
import { ref } from 'vue'

import { getConversationDetailApi, getConversationListApi } from '@/api'

const conversations = ref([])
const activeConversationId = ref(null)
const detail = ref(null)

function statusLabel(status) {
  const map = {
    OPEN: '进行中',
    AI_REPLIED: 'AI已回复',
    TRANSFERRED: '已转人工',
    CLOSED: '已结束'
  }
  return map[status] || status
}

function statusTag(status) {
  const map = {
    OPEN: '',
    AI_REPLIED: 'primary',
    TRANSFERRED: 'warning',
    CLOSED: 'info'
  }
  return map[status] || 'info'
}

function roleLabel(role) {
  const map = {
    visitor: '访客',
    ai: 'AI',
    human: '人工客服'
  }
  return map[role] || role
}

function formatTime(value) {
  if (!value) {
    return '--'
  }
  return String(value).replace('T', ' ').slice(0, 16)
}

async function loadConversations() {
  conversations.value = await getConversationListApi()
  if (conversations.value.length) {
    await selectConversation(conversations.value[0])
  }
}

async function selectConversation(item) {
  activeConversationId.value = item.id
  detail.value = await getConversationDetailApi(item.id)
}

loadConversations()
</script>

<style scoped>
.conv-page {
  height: calc(100vh - 124px);
  min-height: 560px;
  display: grid;
  grid-template-columns: 330px 1fr;
  gap: 16px;
}

.list-panel,
.chat-panel {
  background: #fff;
  border-radius: 14px;
  border: 1px solid var(--line-color);
}

.panel-title {
  height: 56px;
  line-height: 56px;
  font-weight: 700;
  color: #1a3a6f;
  padding: 0 16px;
  border-bottom: 1px solid var(--line-color);
}

.list-scroll {
  height: calc(100% - 56px);
}

.conv-item {
  padding: 14px 16px;
  border-bottom: 1px solid #eef3fb;
  cursor: pointer;
  transition: all 0.25s;
}

.conv-item:hover {
  background: #f7faff;
}

.conv-item.active {
  background: #eaf3ff;
  border-left: 3px solid #2f7cf7;
  padding-left: 13px;
}

.row {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.name {
  color: var(--text-main);
  font-weight: 600;
}

.meta {
  margin-top: 8px;
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #7a91ba;
}

.chat-panel {
  display: flex;
  flex-direction: column;
}

.chat-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 14px 16px;
  border-bottom: 1px solid var(--line-color);
}

.chat-header h3 {
  margin: 0;
  color: var(--text-main);
}

.chat-header p {
  margin: 4px 0 0;
  color: #7d94bc;
  font-size: 12px;
}

.dot {
  margin: 0 6px;
}

.msg-scroll {
  height: calc(100% - 76px);
  padding: 14px 14px 18px;
}

.msg-row {
  display: flex;
  margin-bottom: 12px;
}

.msg-row.visitor {
  justify-content: flex-end;
}

.msg-row.ai,
.msg-row.human {
  justify-content: flex-start;
}

.bubble {
  max-width: 72%;
  border-radius: 14px;
  padding: 10px 12px;
  box-shadow: 0 6px 14px rgba(17, 58, 129, 0.08);
}

.msg-row.visitor .bubble {
  background: linear-gradient(120deg, #2f7cf7, #36a8ff);
  color: #fff;
  border-bottom-right-radius: 4px;
}

.msg-row.ai .bubble {
  background: #edf5ff;
  color: #23416f;
  border-bottom-left-radius: 4px;
}

.msg-row.human .bubble {
  background: #e8f8f4;
  color: #20685a;
  border-bottom-left-radius: 4px;
}

.role {
  font-size: 12px;
  opacity: 0.9;
  margin-bottom: 5px;
}

.content {
  font-size: 14px;
  line-height: 1.6;
  word-break: break-word;
}

.time {
  margin-top: 6px;
  font-size: 11px;
  opacity: 0.72;
}

@media (max-width: 1080px) {
  .conv-page {
    grid-template-columns: 1fr;
    height: auto;
  }

  .list-panel {
    height: 320px;
  }

  .chat-panel {
    min-height: 480px;
  }
}
</style>
