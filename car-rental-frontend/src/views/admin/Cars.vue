<template>
  <div class="admin-cars">
    <el-card>
      <template #header>
        <span>车辆管理</span>
        <el-button type="primary" style="float:right" @click="openEdit()">新增车辆</el-button>
      </template>
      <el-table :data="cars" v-loading="loading">
        <el-table-column prop="licensePlate" label="车牌" width="120" />
        <el-table-column prop="brand" label="品牌" width="100" />
        <el-table-column prop="model" label="型号" width="120" />
        <el-table-column prop="seats" label="座位" width="80" />
        <el-table-column prop="dailyPrice" label="日租金" width="100">
          <template #default="{ row }">¥{{ row.dailyPrice }}</template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">{{ row.status === 1 ? '可租' : '不可租' }}</template>
        </el-table-column>
        <el-table-column label="操作" width="180">
          <template #default="{ row }">
            <el-button size="small" @click="openEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="del(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="current" :page-size="size" :total="total" layout="total, prev, pager, next" @current-change="load" style="margin-top: 20px" />
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editId ? '编辑车辆' : '新增车辆'" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="品牌"><el-input v-model="form.brand" /></el-form-item>
        <el-form-item label="型号"><el-input v-model="form.model" /></el-form-item>
        <el-form-item label="车牌"><el-input v-model="form.licensePlate" /></el-form-item>
        <el-form-item label="颜色"><el-input v-model="form.color" /></el-form-item>
        <el-form-item label="座位数"><el-input-number v-model="form.seats" :min="2" :max="9" /></el-form-item>
        <el-form-item label="变速箱">
          <el-select v-model="form.transmission">
            <el-option label="自动" value="AUTO" />
            <el-option label="手动" value="MANUAL" />
          </el-select>
        </el-form-item>
        <el-form-item label="燃油类型"><el-input v-model="form.fuelType" /></el-form-item>
        <el-form-item label="日租金"><el-input-number v-model="form.dailyPrice" :min="0" :precision="2" /></el-form-item>
        <el-form-item label="主图URL"><el-input v-model="form.imageUrl" /></el-form-item>
        <el-form-item label="描述"><el-input v-model="form.description" type="textarea" /></el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">可租</el-radio>
            <el-radio :label="0">不可租</el-radio>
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
import { adminGetCars, adminSaveCar, adminUpdateCar, adminDeleteCar } from '@/api/admin'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const cars = ref([])
const current = ref(1)
const size = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const editId = ref(null)
const form = reactive({
  brand: '', model: '', licensePlate: '', color: '', seats: 5, transmission: 'AUTO',
  fuelType: '', dailyPrice: 200, imageUrl: '', description: '', status: 1
})

const load = async () => {
  loading.value = true
  try {
    const res = await adminGetCars({ current: current.value, size: size.value })
    cars.value = res.records || []
    total.value = res.total || 0
  } finally {
    loading.value = false
  }
}

const openEdit = (row) => {
  editId.value = row?.id || null
  Object.assign(form, row || { brand: '', model: '', licensePlate: '', color: '', seats: 5, transmission: 'AUTO', fuelType: '', dailyPrice: 200, imageUrl: '', description: '', status: 1 })
  dialogVisible.value = true
}

const save = async () => {
  try {
    if (editId.value) {
      await adminUpdateCar(editId.value, form)
    } else {
      await adminSaveCar(form)
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } catch (e) {}
}

const del = async (id) => {
  await ElMessageBox.confirm('确定删除？', '提示', { type: 'warning' })
  try {
    await adminDeleteCar(id)
    ElMessage.success('删除成功')
    load()
  } catch (e) {}
}

onMounted(load)
</script>
