<template>
  <div class="admin-promotions">
    <el-card>
      <template #header>
        <span>促销管理</span>
        <el-button type="primary" style="float:right" @click="openEdit()">新增促销</el-button>
      </template>
      <el-table :data="promotions" v-loading="loading">
        <el-table-column prop="name" label="活动名称" width="150" />
        <el-table-column prop="type" label="类型" width="100">
          <template #default="{ row }">{{ row.type === 'DISCOUNT' ? '折扣' : '满减' }}</template>
        </el-table-column>
        <el-table-column prop="discountRate" label="折扣率" width="80" />
        <el-table-column prop="minAmount" label="满减条件" width="100" />
        <el-table-column prop="reduceAmount" label="减免" width="80" />
        <el-table-column prop="startTime" label="开始时间" width="180" />
        <el-table-column prop="endTime" label="结束时间" width="180" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">{{ row.status === 1 ? '启用' : '禁用' }}</template>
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
    <el-dialog v-model="dialogVisible" :title="editId ? '编辑促销' : '新增促销'" width="600px">
      <el-form :model="form" label-width="120px">
        <el-form-item label="活动名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="类型">
          <el-radio-group v-model="form.type">
            <el-radio label="DISCOUNT">折扣</el-radio>
            <el-radio label="REDUCE">满减</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-if="form.type === 'DISCOUNT'" label="折扣率(%)"><el-input-number v-model="form.discountRate" :min="1" :max="99" /></el-form-item>
        <el-form-item v-if="form.type === 'REDUCE'" label="满减条件(元)"><el-input-number v-model="form.minAmount" :min="0" /></el-form-item>
        <el-form-item v-if="form.type === 'REDUCE'" label="减免(元)"><el-input-number v-model="form.reduceAmount" :min="0" /></el-form-item>
        <el-form-item label="开始时间"><el-date-picker v-model="form.startTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width:100%" /></el-form-item>
        <el-form-item label="结束时间"><el-date-picker v-model="form.endTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width:100%" /></el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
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
import { adminGetPromotions, adminSavePromotion, adminUpdatePromotion, adminDeletePromotion } from '@/api/admin'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const promotions = ref([])
const current = ref(1)
const size = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const editId = ref(null)
const form = reactive({
  name: '', type: 'DISCOUNT', discountRate: 90, minAmount: null, reduceAmount: null,
  startTime: '', endTime: '', status: 1
})

const load = async () => {
  loading.value = true
  try {
    const res = await adminGetPromotions({ current: current.value, size: size.value })
    promotions.value = res.records || []
    total.value = res.total || 0
  } finally {
    loading.value = false
  }
}

const openEdit = (row) => {
  editId.value = row?.id || null
  Object.assign(form, row || { name: '', type: 'DISCOUNT', discountRate: 90, minAmount: null, reduceAmount: null, startTime: '', endTime: '', status: 1 })
  dialogVisible.value = true
}

const save = async () => {
  try {
    if (editId.value) {
      await adminUpdatePromotion(editId.value, form)
    } else {
      await adminSavePromotion(form)
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } catch (e) {}
}

const del = async (id) => {
  await ElMessageBox.confirm('确定删除？', '提示', { type: 'warning' })
  try {
    await adminDeletePromotion(id)
    ElMessage.success('删除成功')
    load()
  } catch (e) {}
}

onMounted(load)
</script>
