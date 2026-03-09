<template>
  <div class="knowledge-page">
    <el-card class="toolbar-card" shadow="never">
      <div class="toolbar">
        <el-input
          v-model="keyword"
          placeholder="输入关键词搜索问题/答案/分类"
          clearable
          class="search-input"
          @keyup.enter="loadList"
        >
          <template #append>
            <el-button @click="loadList">搜索</el-button>
          </template>
        </el-input>

        <el-button type="primary" @click="openCreateDialog">新增问答</el-button>
      </div>
    </el-card>

    <el-card shadow="never">
      <el-table :data="tableData" :loading="loading" border>
        <el-table-column label="ID" prop="id" width="70" />
        <el-table-column label="问题" prop="question" min-width="220" />
        <el-table-column label="答案" min-width="360">
          <template #default="{ row }">
            <el-tooltip :content="row.answer" placement="top" :show-after="250">
              <span class="ellipsis">{{ row.answer }}</span>
            </el-tooltip>
          </template>
        </el-table-column>
        <el-table-column label="分类" prop="category" width="120" />
        <el-table-column label="启用状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.enabled ? 'success' : 'info'">
              {{ row.enabled ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="更新时间" prop="updateTime" width="180" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" @click="openEditDialog(row)">编辑</el-button>
            <el-button link type="danger" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑知识库' : '新增知识库'" width="620px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="82px">
        <el-form-item label="问题" prop="question">
          <el-input v-model="form.question" maxlength="255" show-word-limit />
        </el-form-item>
        <el-form-item label="答案" prop="answer">
          <el-input v-model="form.answer" type="textarea" :rows="5" maxlength="1000" show-word-limit />
        </el-form-item>
        <el-form-item label="分类">
          <el-input v-model="form.category" maxlength="32" />
        </el-form-item>
        <el-form-item label="启用">
          <el-switch v-model="form.enabled" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">
          {{ isEdit ? '保存' : '创建' }}
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

import {
  createKnowledgeApi,
  deleteKnowledgeApi,
  getKnowledgeListApi,
  updateKnowledgeApi
} from '@/api'

const loading = ref(false)
const submitLoading = ref(false)
const keyword = ref('')
const tableData = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const editId = ref(null)
const formRef = ref()

const form = reactive({
  question: '',
  answer: '',
  category: '',
  enabled: true
})

const rules = {
  question: [{ required: true, message: '请输入问题', trigger: 'blur' }],
  answer: [{ required: true, message: '请输入答案', trigger: 'blur' }]
}

function resetForm() {
  form.question = ''
  form.answer = ''
  form.category = ''
  form.enabled = true
  editId.value = null
}

async function loadList() {
  loading.value = true
  try {
    tableData.value = await getKnowledgeListApi(keyword.value.trim())
  } finally {
    loading.value = false
  }
}

function openCreateDialog() {
  isEdit.value = false
  dialogVisible.value = true
  resetForm()
}

function openEditDialog(row) {
  isEdit.value = true
  dialogVisible.value = true
  editId.value = row.id
  form.question = row.question
  form.answer = row.answer
  form.category = row.category
  form.enabled = !!row.enabled
}

function handleDelete(row) {
  ElMessageBox.confirm(`确认删除知识库记录【${row.question}】吗？`, '提示', {
    type: 'warning',
    confirmButtonText: '删除',
    cancelButtonText: '取消'
  })
    .then(async () => {
      await deleteKnowledgeApi(row.id)
      ElMessage.success('删除成功')
      await loadList()
    })
    .catch(() => {})
}

function handleSubmit() {
  formRef.value.validate(async (valid) => {
    if (!valid) {
      return
    }

    submitLoading.value = true
    try {
      const payload = {
        question: form.question,
        answer: form.answer,
        category: form.category,
        enabled: form.enabled
      }
      if (isEdit.value) {
        await updateKnowledgeApi(editId.value, payload)
        ElMessage.success('更新成功')
      } else {
        await createKnowledgeApi(payload)
        ElMessage.success('创建成功')
      }
      dialogVisible.value = false
      await loadList()
    } finally {
      submitLoading.value = false
    }
  })
}

loadList()
</script>

<style scoped>
.knowledge-page {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.toolbar-card {
  border: 0;
}

.toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
}

.search-input {
  width: min(520px, 100%);
}

.ellipsis {
  display: -webkit-box;
  overflow: hidden;
  line-clamp: 2;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  color: #37527e;
}

@media (max-width: 860px) {
  .toolbar {
    flex-direction: column;
    align-items: stretch;
  }
}
</style>
