<template>
  <div class="home">
    <el-carousel height="400px" indicator-position="outside">
      <el-carousel-item v-for="(item, i) in banners" :key="i">
        <div class="banner" :style="{ background: item.color }">
          <h1>{{ item.title }}</h1>
          <p>{{ item.desc }}</p>
        </div>
      </el-carousel-item>
    </el-carousel>
    <div class="section">
      <h2>热门车辆</h2>
      <el-row :gutter="20" v-loading="loading">
        <el-col :span="6" v-for="car in cars" :key="car.id">
          <el-card shadow="hover" class="car-card" @click="$router.push(`/cars/${car.id}`)">
            <div v-if="car.imageUrl" class="car-img-wrap">
              <img :src="car.imageUrl" class="car-img" />
            </div>
            <div v-else class="car-img-placeholder">图片待替换</div>
            <div class="car-info">
              <div class="car-name">{{ car.brand }} {{ car.model }}</div>
              <div class="car-price">¥{{ car.dailyPrice }}/天</div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
    <div class="section" v-if="announcements.length">
      <h2>系统公告</h2>
      <el-timeline>
        <el-timeline-item v-for="a in announcements" :key="a.id" :timestamp="a.createTime">
          {{ a.title }}
        </el-timeline-item>
      </el-timeline>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getCarList } from '@/api/car'
import { getAnnouncementList } from '@/api/announcement'

const loading = ref(false)
const cars = ref([])
const announcements = ref([])
const banners = [
  { title: '便捷租车', desc: '随时随地，轻松出行', color: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)' },
  { title: '品质保障', desc: '精选车辆，安全可靠', color: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)' },
  { title: '优惠多多', desc: '新用户专享折扣', color: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)' }
]

onMounted(async () => {
  loading.value = true
  try {
    const [carRes, annRes] = await Promise.all([
      getCarList({ current: 1, size: 8 }),
      getAnnouncementList()
    ])
    cars.value = carRes.records || []
    announcements.value = annRes || []
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.home {
  max-width: 1200px;
  margin: 0 auto;
}
.banner {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  color: #fff;
  height: 100%;
}
.banner h1 { font-size: 36px; margin-bottom: 12px; }
.banner p { font-size: 18px; opacity: 0.9; }
.section {
  margin-top: 40px;
}
.section h2 {
  margin-bottom: 20px;
  font-size: 24px;
}
.car-card {
  cursor: pointer;
  margin-bottom: 20px;
}
.car-img-wrap { width: 100%; height: 140px; overflow: hidden; }
.car-img {
  width: 100%;
  height: 140px;
  object-fit: cover;
  background: #f5f7fa;
}
.car-img-placeholder {
  width: 100%;
  height: 140px;
  background: #e4e7ed;
  color: #909399;
  font-size: 14px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.car-info { padding-top: 12px; }
.car-name { font-weight: bold; margin-bottom: 8px; }
.car-price { color: #f56c6c; font-size: 18px; }
</style>
