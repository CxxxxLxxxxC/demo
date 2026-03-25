<template>
  <div class="admin-users">
    <el-card>
      <template #header>用户管理</template>
      <el-form :inline="true">
        <el-form-item>
          <el-input v-model="query.keyword" placeholder="用户名/昵称/手机" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">查询</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="users" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" label="用户名" width="120" />
        <el-table-column prop="nickname" label="昵称" width="120" />
        <el-table-column prop="phone" label="手机" width="120" />
        <el-table-column prop="email" label="邮箱" width="180" />
        <el-table-column prop="role" label="角色" width="80" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">{{ row.status === 1 ? '正常' : '禁用' }}</el-tag>
            <el-button v-if="row.role !== 'ADMIN'" size="small" :type="row.status === 1 ? 'danger' : 'success'" @click="toggleStatus(row)" style="margin-left:8px">
              {{ row.status === 1 ? '禁用' : '启用' }}
            </el-button>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="注册时间" />
      </el-table>
      <el-pagination v-model:current-page="current" :page-size="size" :total="total" layout="total, prev, pager, next" @current-change="load" style="margin-top: 20px" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { adminGetUsers, adminUpdateUserStatus } from '@/api/admin'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const users = ref([])
const current = ref(1)
const size = ref(10)
const total = ref(0)
const query = reactive({ keyword: '' })

const load = async () => {
  loading.value = true
  try {
    const res = await adminGetUsers({ current: current.value, size: size.value, keyword: query.keyword || undefined })
    users.value = res.records || []
    total.value = res.total || 0
  } finally {
    loading.value = false
  }
}

const toggleStatus = async (row) => {
  await ElMessageBox.confirm(`确定${row.status === 1 ? '禁用' : '启用'}该用户？`, '提示', { type: 'warning' })
  try {
    await adminUpdateUserStatus(row.id, row.status === 1 ? 0 : 1)
    ElMessage.success('操作成功')
    load()
  } catch (e) {}
}

onMounted(load)
</script>
