<template>
  <div>
    <el-card class="upload-card">
      <div class="upload-row">
        <el-upload
          :auto-upload="false"
          :limit="1"
          accept=".pdf"
          :on-change="onFileChange"
          :on-remove="onFileRemove"
          v-model:file-list="fileList"
        >
          <el-button type="primary">选择 PDF</el-button>
        </el-upload>
        <el-input v-model="title" placeholder="标题（可选，默认用文件名）" class="title-input" />
        <el-button type="success" :disabled="!currentFile" @click="doUpload">上传</el-button>
      </div>
    </el-card>

    <el-table :data="pagedDocuments" v-loading="loading" border stripe empty-text="暂无文档，请先上传 PDF">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="originalFilename" label="原文件名" />
      <el-table-column prop="fileSize" label="大小" width="100">
        <template #default="{ row }">{{ formatSize(row.fileSize) }}</template>
      </el-table-column>
      <el-table-column prop="createTime" label="上传时间" width="180" />
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button size="small" @click="download(row)">下载</el-button>
          <el-button size="small" type="danger" @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      class="pager"
      v-model:current-page="page"
      v-model:page-size="pageSize"
      :total="documents.length"
      :page-sizes="[5, 10, 20]"
      layout="total, sizes, prev, pager, next"
      background
    />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { listDocuments, uploadDocument, deleteDocument } from '../api/document'

const documents = ref([])
const loading = ref(false)
const title = ref('')
const fileList = ref([])
const currentFile = ref(null)

// 前端分页
const page = ref(1)
const pageSize = ref(10)
const pagedDocuments = computed(() => {
  const start = (page.value - 1) * pageSize.value
  return documents.value.slice(start, start + pageSize.value)
})

function onFileChange(file) {
  currentFile.value = file.raw
}

function onFileRemove() {
  currentFile.value = null
}

async function load() {
  loading.value = true
  try {
    documents.value = await listDocuments()
    const maxPage = Math.max(1, Math.ceil(documents.value.length / pageSize.value))
    if (page.value > maxPage) page.value = maxPage
  } catch (e) {
    // 错误已由拦截器弹出
  } finally {
    loading.value = false
  }
}

async function doUpload() {
  if (!currentFile.value) {
    ElMessage.warning('请先选择文件')
    return
  }
  const fd = new FormData()
  fd.append('file', currentFile.value)
  if (title.value) {
    fd.append('title', title.value)
  }
  try {
    await uploadDocument(fd)
    ElMessage.success('上传成功')
    title.value = ''
    fileList.value = []
    currentFile.value = null
    load()
  } catch (e) {
    // 错误已由拦截器弹出
  }
}

function download(row) {
  // 走 Vite 代理的同源地址，由 dev server 转发到后端
  window.open(`/api/documents/${row.id}/download`)
}

async function remove(row) {
  try {
    await ElMessageBox.confirm(`确认删除文档「${row.title}」？`, '提示', { type: 'warning' })
  } catch {
    return // 用户点了取消
  }
  await deleteDocument(row.id)
  ElMessage.success('删除成功')
  load()
}

function formatSize(bytes) {
  if (bytes == null) return '-'
  if (bytes < 1024) return bytes + ' B'
  if (bytes < 1024 * 1024) return (bytes / 1024).toFixed(1) + ' KB'
  return (bytes / 1024 / 1024).toFixed(2) + ' MB'
}

onMounted(load)
</script>

<style scoped>
.upload-card {
  margin-bottom: 16px;
}
.upload-row {
  display: flex;
  gap: 12px;
  align-items: center;
}
.title-input {
  max-width: 320px;
}
.pager {
  margin-top: 16px;
  justify-content: flex-end;
}
</style>
