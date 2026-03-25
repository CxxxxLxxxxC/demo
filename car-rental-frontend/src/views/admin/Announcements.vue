<template>
  <div class="admin-announcements">
    <el-card>
      <template #header>
        <span>公告管理</span>
        <el-button type="primary" style="float:right" @click="openEdit()">新增公告</el-button>
      </template>
      <el-table :data="announcements" v-loading="loading">
        <el-table-column prop="title" label="标题" width="200" />
        <el-table-column prop="content" label="内容" show-overflow-tooltip />
        <el-table-column prop="type" label="类型" width="80" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">{{ row.status === 1 ? '显示' : '隐藏' }}</template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button size="small" @click="openEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="del(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="current" :page-size="size" :total="total" layout="total, prev, pager, next" @current-change="load" style="margin-top: 20px" />
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editId ? '编辑公告' : '新增公告'" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="内容"><el-input v-model="form.content" type="textarea" :rows="4" /></el-form-item>
        <el-form-item label="类型">
          <el-select v-model="form.type">
            <el-option label="普通" value="NORMAL" />
            <el-option label="重要" value="IMPORTANT" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">显示</el-radio>
            <el-radio :label="0">隐藏</el-radio>
          </el-radio-group>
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
import { ref, reactive, onMounted } from 'vue'
import { adminGetAnnouncements, adminSaveAnnouncement, adminUpdateAnnouncement, adminDeleteAnnouncement } from '@/api/admin'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const announcements = ref([])
const current = ref(1)
const size = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const editId = ref(null)
const form = reactive({ title: '', content: '', type: 'NORMAL', status: 1 })

const load = async () => {
  loading.value = true
  try {
    const res = await adminGetAnnouncements({ current: current.value, size: size.value })
    announcements.value = res.records || []
    total.value = res.total || 0
  } finally {
    loading.value = false
  }
}

const openEdit = (row) => {
  editId.value = row?.id || null
  Object.assign(form, row || { title: '', content: '', type: 'NORMAL', status: 1 })
  dialogVisible.value = true
}

const save = async () => {
  try {
    if (editId.value) {
      await adminUpdateAnnouncement(editId.value, form)
    } else {
      await adminSaveAnnouncement(form)
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } catch (e) {}
}

const del = async (id) => {
  await ElMessageBox.confirm('确定删除？', '提示', { type: 'warning' })
  try {
    await adminDeleteAnnouncement(id)
    ElMessage.success('删除成功')
    load()
  } catch (e) {}
}

onMounted(load)
</script>
