<template>
  <div class="admin-stores">
    <el-card>
      <template #header>
        <span>门店管理</span>
        <el-button type="primary" style="float:right" @click="openEdit()">新增门店</el-button>
      </template>
      <el-table :data="stores" v-loading="loading">
        <el-table-column prop="name" label="名称" width="150" />
        <el-table-column prop="address" label="地址" />
        <el-table-column prop="phone" label="电话" width="120" />
        <el-table-column label="操作" width="180">
          <template #default="{ row }">
            <el-button size="small" @click="openEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="del(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editId ? '编辑门店' : '新增门店'" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="地址"><el-input v-model="form.address" /></el-form-item>
        <el-form-item label="电话"><el-input v-model="form.phone" /></el-form-item>
        <el-form-item label="营业时间"><el-input v-model="form.businessHours" /></el-form-item>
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
import { adminGetStores, adminSaveStore, adminUpdateStore, adminDeleteStore } from '@/api/admin'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const stores = ref([])
const dialogVisible = ref(false)
const editId = ref(null)
const form = reactive({ name: '', address: '', phone: '', businessHours: '' })

const load = async () => {
  loading.value = true
  try {
    stores.value = await adminGetStores()
  } finally {
    loading.value = false
  }
}

const openEdit = (row) => {
  editId.value = row?.id || null
  Object.assign(form, row || { name: '', address: '', phone: '', businessHours: '' })
  dialogVisible.value = true
}

const save = async () => {
  try {
    if (editId.value) {
      await adminUpdateStore(editId.value, form)
    } else {
      await adminSaveStore(form)
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } catch (e) {}
}

const del = async (id) => {
  await ElMessageBox.confirm('确定删除？', '提示', { type: 'warning' })
  try {
    await adminDeleteStore(id)
    ElMessage.success('删除成功')
    load()
  } catch (e) {}
}

onMounted(load)
</script>
