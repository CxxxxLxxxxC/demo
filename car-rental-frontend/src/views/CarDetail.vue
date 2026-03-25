<template>
  <div class="car-detail" v-loading="loading">
    <el-card v-if="car">
      <el-row :gutter="24">
        <el-col :span="12">
          <div v-if="car.imageUrl" class="main-img-wrap"><img :src="car.imageUrl" class="main-img" /></div>
          <div v-else class="main-img-placeholder">图片待替换</div>
        </el-col>
        <el-col :span="12">
          <h1>{{ car.brand }} {{ car.model }}</h1>
          <div class="meta">{{ car.licensePlate }} · {{ car.seats }}座 · {{ car.transmission === 'AUTO' ? '自动挡' : '手动挡' }} · {{ car.color }}</div>
          <div class="price">¥{{ car.dailyPrice }}<span>/天</span></div>
          <div class="desc" v-if="car.description">{{ car.description }}</div>
          <div class="actions">
            <el-button v-if="userStore.isLoggedIn()" :type="isFavorited ? 'danger' : 'default'" @click="toggleFavorite">
              {{ isFavorited ? '已收藏' : '收藏' }}
            </el-button>
            <el-button type="primary" @click="showBookDialog = true">立即预订</el-button>
          </div>
        </el-col>
      </el-row>
    </el-card>
    <el-dialog v-model="showBookDialog" title="预订车辆" width="500px" @close="resetBookForm">
      <el-form :model="bookForm" label-width="100px">
        <el-form-item label="取车门店">
          <el-select v-model="bookForm.pickupStoreId" placeholder="请选择" style="width:100%">
            <el-option v-for="s in stores" :key="s.id" :label="s.name" :value="s.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="还车门店">
          <el-select v-model="bookForm.returnStoreId" placeholder="请选择" style="width:100%">
            <el-option v-for="s in stores" :key="s.id" :label="s.name" :value="s.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="取车时间">
          <el-date-picker v-model="bookForm.pickupTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="选择日期时间" style="width:100%" />
        </el-form-item>
        <el-form-item label="还车时间">
          <el-date-picker v-model="bookForm.returnTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="选择日期时间" style="width:100%" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showBookDialog = false">取消</el-button>
        <el-button type="primary" @click="submitBook" :loading="submitting">确认预订</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getCarById } from '@/api/car'
import { getStoreList } from '@/api/store'
import { createOrder } from '@/api/order'
import { addFavorite, removeFavorite, checkFavorite } from '@/api/favorite'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const loading = ref(true)
const car = ref(null)
const stores = ref([])
const showBookDialog = ref(false)
const submitting = ref(false)
const isFavorited = ref(false)

const bookForm = ref({
  pickupStoreId: null,
  returnStoreId: null,
  pickupTime: '',
  returnTime: ''
})

onMounted(async () => {
  const id = route.params.id
  car.value = await getCarById(id)
  stores.value = await getStoreList()
  if (userStore.isLoggedIn()) {
    try {
      isFavorited.value = await checkFavorite(id)
    } catch {}
  }
  loading.value = false
})

const toggleFavorite = async () => {
  if (!userStore.isLoggedIn()) {
    ElMessage.warning('请先登录')
    return
  }
  try {
    if (isFavorited.value) {
      await removeFavorite(route.params.id)
      isFavorited.value = false
      ElMessage.success('已取消收藏')
    } else {
      await addFavorite(route.params.id)
      isFavorited.value = true
      ElMessage.success('收藏成功')
    }
  } catch (e) {}
}

const resetBookForm = () => {
  bookForm.value = { pickupStoreId: null, returnStoreId: null, pickupTime: '', returnTime: '' }
}

const submitBook = async () => {
  if (!userStore.isLoggedIn()) {
    ElMessage.warning('请先登录')
    return
  }
  const { pickupStoreId, returnStoreId, pickupTime, returnTime } = bookForm.value
  if (!pickupStoreId || !returnStoreId || !pickupTime || !returnTime) {
    ElMessage.warning('请填写完整信息')
    return
  }
  submitting.value = true
  try {
    const order = await createOrder({
      carId: Number(route.params.id),
      pickupStoreId,
      returnStoreId,
      pickupTime,
      returnTime
    })
    ElMessage.success('预订成功')
    showBookDialog.value = false
    router.push(`/user/orders`)
  } catch (e) {
  } finally {
    submitting.value = false
  }
}
</script>

<style scoped>
.car-detail { max-width: 1000px; margin: 0 auto; }
.main-img-wrap { width: 100%; height: 300px; overflow: hidden; border-radius: 8px; }
.main-img { width: 100%; height: 300px; object-fit: cover; border-radius: 8px; }
.main-img-placeholder {
  width: 100%; height: 300px; background: #e4e7ed; color: #909399; font-size: 16px;
  display: flex; align-items: center; justify-content: center; border-radius: 8px;
}
h1 { margin-bottom: 12px; font-size: 24px; }
.meta { color: #909399; margin-bottom: 16px; }
.price { font-size: 28px; color: #f56c6c; }
.price span { font-size: 14px; color: #909399; }
.desc { margin: 20px 0; color: #606266; }
.actions { margin-top: 24px; }
</style>
