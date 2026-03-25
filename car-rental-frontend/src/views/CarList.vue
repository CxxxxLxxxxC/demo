<template>
  <div class="car-list">
    <el-card>
      <el-form :inline="true" class="filter-form">
        <el-form-item label="关键词">
          <el-input v-model="query.keyword" placeholder="品牌/型号" clearable @clear="search" />
        </el-form-item>
        <el-form-item label="品牌">
          <el-select v-model="query.brand" placeholder="全部" clearable>
            <el-option label="大众" value="大众" />
            <el-option label="丰田" value="丰田" />
            <el-option label="本田" value="本田" />
            <el-option label="宝马" value="宝马" />
            <el-option label="奔驰" value="奔驰" />
          </el-select>
        </el-form-item>
        <el-form-item label="座位数">
          <el-select v-model="query.seats" placeholder="全部" clearable>
            <el-option label="5座" :value="5" />
            <el-option label="7座" :value="7" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">搜索</el-button>
        </el-form-item>
      </el-form>
      <el-row :gutter="20" v-loading="loading">
        <el-col :span="6" v-for="car in cars" :key="car.id">
          <el-card shadow="hover" class="car-card" @click="$router.push(`/cars/${car.id}`)">
            <div v-if="car.imageUrl" class="car-img-wrap">
              <img :src="car.imageUrl" class="car-img" />
            </div>
            <div v-else class="car-img-placeholder">图片待替换</div>
            <div class="car-info">
              <div class="car-name">{{ car.brand }} {{ car.model }}</div>
              <div class="car-meta">{{ car.seats }}座 · {{ car.transmission === 'AUTO' ? '自动' : '手动' }}</div>
              <div class="car-price">¥{{ car.dailyPrice }}/天</div>
            </div>
          </el-card>
        </el-col>
      </el-row>
      <el-pagination
        v-model:current-page="query.current"
        v-model:page-size="query.size"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="loadCars"
        style="margin-top: 20px; justify-content: center;"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { getCarList } from '@/api/car'

const loading = ref(false)
const cars = ref([])
const total = ref(0)
const query = reactive({
  current: 1,
  size: 12,
  keyword: '',
  brand: '',
  seats: null
})

const loadCars = async () => {
  loading.value = true
  try {
    const res = await getCarList({
      current: query.current,
      size: query.size,
      keyword: query.keyword || undefined,
      brand: query.brand || undefined,
      seats: query.seats || undefined
    })
    cars.value = res.records || []
    total.value = res.total || 0
  } finally {
    loading.value = false
  }
}

const search = () => {
  query.current = 1
  loadCars()
}

onMounted(loadCars)
</script>

<style scoped>
.car-list { max-width: 1200px; margin: 0 auto; }
.filter-form { margin-bottom: 20px; }
.car-card { cursor: pointer; margin-bottom: 20px; }
.car-img-wrap { width: 100%; height: 140px; overflow: hidden; }
.car-img { width: 100%; height: 140px; object-fit: cover; background: #f5f7fa; }
.car-img-placeholder {
  width: 100%; height: 140px; background: #e4e7ed; color: #909399; font-size: 14px;
  display: flex; align-items: center; justify-content: center;
}
.car-info { padding-top: 12px; }
.car-name { font-weight: bold; margin-bottom: 4px; }
.car-meta { font-size: 12px; color: #909399; margin-bottom: 8px; }
.car-price { color: #f56c6c; font-size: 18px; }
</style>
