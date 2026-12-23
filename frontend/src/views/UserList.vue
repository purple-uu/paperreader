<template>
  <div>
    <div class="toolbar">
      <el-button type="primary" @click="openCreate">新增用户</el-button>
      <el-button @click="load">刷新</el-button>
    </div>

    <el-table :data="pagedUsers" v-loading="loading" border stripe empty-text="暂无用户数据">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="username" label="用户名" />
      <el-table-column prop="email" label="邮箱" />
      <el-table-column prop="createTime" label="创建时间" width="180" />
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button size="small" @click="openEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      class="pager"
      v-model:current-page="page"
      v-model:page-size="pageSize"
      :total="users.length"
      :page-sizes="[5, 10, 20]"
      layout="total, sizes, prev, pager, next"
      background
    />

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑用户' : '新增用户'" width="440px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="form.username" placeholder="必填" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" placeholder="选填" />
        </el-form-item>
        <el-form-item v-if="!form.id" label="密码">
          <el-input v-model="form.password" type="password" show-password placeholder="必填" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { listUsers, createUser, updateUser, deleteUser } from '../api/user'

const users = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const form = reactive({ id: null, username: '', email: '', password: '' })

// 前端分页：数据量小，后端返回全量，这里切片显示
const page = ref(1)
const pageSize = ref(10)
const pagedUsers = computed(() => {
  const start = (page.value - 1) * pageSize.value
  return users.value.slice(start, start + pageSize.value)
})

async function load() {
  loading.value = true
  try {
    users.value = await listUsers()
    // 删除后当前页可能为空，自动回退到最后一页
    const maxPage = Math.max(1, Math.ceil(users.value.length / pageSize.value))
    if (page.value > maxPage) page.value = maxPage
  } catch (e) {
    // 错误已由拦截器弹出
  } finally {
    loading.value = false
  }
}

function openCreate() {
  Object.assign(form, { id: null, username: '', email: '', password: '' })
  dialogVisible.value = true
}

function openEdit(row) {
  Object.assign(form, { id: row.id, username: row.username, email: row.email, password: '' })
  dialogVisible.value = true
}

async function save() {
  if (!form.username) {
    ElMessage.warning('用户名不能为空')
    return
  }
  try {
    if (form.id) {
      await updateUser(form.id, { username: form.username, email: form.email })
    } else {
      if (!form.password) {
        ElMessage.warning('密码不能为空')
        return
      }
      await createUser({ username: form.username, email: form.email, password: form.password })
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } catch (e) {
    // 错误已由拦截器弹出
  }
}

async function remove(row) {
  try {
    await ElMessageBox.confirm(`确认删除用户「${row.username}」？`, '提示', { type: 'warning' })
  } catch {
    return // 用户点了取消
  }
  await deleteUser(row.id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>

<style scoped>
.toolbar {
  margin-bottom: 16px;
}
.pager {
  margin-top: 16px;
  justify-content: flex-end;
}
</style>
