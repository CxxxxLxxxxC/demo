<template>
  <div class="favorites">
    <el-card>
      <template #header>我的收藏</template>
      <el-empty v-if="!loading && cars.length === 0" description="暂无收藏" />
      <el-row :gutter="20" v-else v-loading="loading">
        <el-col :span="6" v-for="car in cars" :key="car.id">
          <el-card shadow="hover" class="car-card">
            <div v-if="car.imageUrl" class="car-img-wrap" @click="$router.push(`/cars/${car.id}`)"><img :src="car.imageUrl" class="car-img" /></div>
            <div v-else class="car-img-placeholder" @click="$router.push(`/cars/${car.id}`)">图片待替换</div>
            <div class="car-info">
              <div class="car-name" @click="$router.push(`/cars/${car.id}`)">{{ car.brand }} {{ car.model }}</div>
              <div class="car-price">¥{{ car.dailyPrice }}/天</div>
              <el-button type="danger" size="small" @click="remove(car.id)">取消收藏</el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getFavoriteList } from '@/api/favorite'
import { removeFavorite } from '@/api/favorite'
import { ElMessage } from 'element-plus'

const loading = ref(false)
const cars = ref([])

const load = async () => {
  loading.value = true
  try {
    cars.value = await getFavoriteList()
  } finally {
    loading.value = false
  }
}

const remove = async (carId) => {
  try {
    await removeFavorite(carId)
    ElMessage.success('已取消收藏')
    load()
  } catch (e) {}
}

onMounted(load)
</script>

<style scoped>
.car-card { margin-bottom: 20px; }
.car-img-wrap { width: 100%; height: 140px; overflow: hidden; cursor: pointer; }
.car-img { width: 100%; height: 140px; object-fit: cover; background: #f5f7fa; }
.car-img-placeholder {
  width: 100%; height: 140px; background: #e4e7ed; color: #909399; font-size: 14px;
  display: flex; align-items: center; justify-content: center; cursor: pointer;
}
.car-info { padding-top: 12px; }
.car-name { font-weight: bold; cursor: pointer; margin-bottom: 8px; }
.car-price { color: #f56c6c; margin-bottom: 8px; }
</style>
