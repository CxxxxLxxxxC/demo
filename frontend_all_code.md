### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\admin.js
import request from './request'

// 杞﹁締
export const adminGetCars = (params) => request.get('/admin/cars', { params })
export const adminSaveCar = (data) => request.post('/admin/cars', data)
export const adminUpdateCar = (id, data) => request.put(`/admin/cars/${id}`, data)
export const adminDeleteCar = (id) => request.delete(`/admin/cars/${id}`)

// 璁㈠崟
export const adminGetOrders = (params) => request.get('/admin/orders', { params })
export const adminUpdateOrderStatus = (id, status) => request.put(`/admin/orders/${id}/status`, null, { params: { status } })

// 鐢ㄦ埛
export const adminGetUsers = (params) => request.get('/admin/users', { params })
export const adminUpdateUserStatus = (id, status) => request.put(`/admin/users/${id}/status`, null, { params: { status } })

// 闂ㄥ簵
export const adminGetStores = () => request.get('/admin/stores')
export const adminSaveStore = (data) => request.post('/admin/stores', data)
export const adminUpdateStore = (id, data) => request.put(`/admin/stores/${id}`, data)
export const adminDeleteStore = (id) => request.delete(`/admin/stores/${id}`)

// 淇冮攢
export const adminGetPromotions = (params) => request.get('/admin/promotions', { params })
export const adminSavePromotion = (data) => request.post('/admin/promotions', data)
export const adminUpdatePromotion = (id, data) => request.put(`/admin/promotions/${id}`, data)
export const adminDeletePromotion = (id) => request.delete(`/admin/promotions/${id}`)

// 鍏憡
export const adminGetAnnouncements = (params) => request.get('/admin/announcements', { params })
export const adminSaveAnnouncement = (data) => request.post('/admin/announcements', data)
export const adminUpdateAnnouncement = (id, data) => request.put(`/admin/announcements/${id}`, data)
export const adminDeleteAnnouncement = (id) => request.delete(`/admin/announcements/${id}`)

// 缁熻
export const adminGetStats = () => request.get('/admin/stats')

### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\announcement.js
import request from './request'

export const getAnnouncementList = () => request.get('/announcements')
export const getAnnouncementById = (id) => request.get(`/announcements/${id}`)

### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\auth.js
import request from './request'

export const login = (data) => request.post('/auth/login', data)
export const register = (data) => request.post('/auth/register', data)

### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\car.js
import request from './request'

export const getCarList = (params) => request.get('/cars', { params })
export const getCarById = (id) => request.get(`/cars/${id}`)

### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\favorite.js
import request from './request'

export const getFavoriteList = () => request.get('/favorites')
export const addFavorite = (carId) => request.post(`/favorites/${carId}`)
export const removeFavorite = (carId) => request.delete(`/favorites/${carId}`)
export const checkFavorite = (carId) => request.get(`/favorites/check/${carId}`)

### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\order.js
import request from './request'

export const createOrder = (data) => request.post('/orders', data)
export const getMyOrders = (params) => request.get('/orders/my', { params })
export const getOrderById = (id) => request.get(`/orders/${id}`)
export const payOrder = (id) => request.post(`/orders/${id}/pay`)
export const cancelOrder = (id) => request.post(`/orders/${id}/cancel`)

### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\promotion.js
import request from './request'

export const getActivePromotions = () => request.get('/promotions/active')

### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\request.js
import axios from 'axios'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

request.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  error => Promise.reject(error)
)

request.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code !== 200) {
      ElMessage.error(res.message || '璇锋眰澶辫触')
      if (res.code === 401) {
        useUserStore().logout()
      }
      return Promise.reject(new Error(res.message || '璇锋眰澶辫触'))
    }
    return res.data
  },
  error => {
    ElMessage.error(error.response?.data?.message || error.message || '缃戠粶閿欒')
    if (error.response?.status === 401 || error.response?.status === 403) {
      // 401 鏈璇佹垨 403 鏃犳潈闄愬潎瑙嗕负闇€瑕侀噸鏂扮櫥褰?      useUserStore().logout()
    }
    return Promise.reject(error)
  }
)

export default request

### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\store.js
import request from './request'

export const getStoreList = () => request.get('/stores')
export const getStoreById = (id) => request.get(`/stores/${id}`)

### Module: api
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\api\user.js
import request from './request'

export const getUserInfo = () => request.get('/users/me')
export const updateUserInfo = (data) => request.put('/users/me', data)

### Module: layouts
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\layouts\AdminLayout.vue
<template>
  <el-container class="admin-layout">
    <el-aside width="220px" class="aside">
      <div class="logo">绠＄悊鍚庡彴</div>
      <el-menu
        :default-active="$route.path"
        router
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409eff"
      >
        <el-menu-item index="/admin/dashboard">
          <el-icon><DataAnalysis /></el-icon>
          <span>鏁版嵁缁熻</span>
        </el-menu-item>
        <el-menu-item index="/admin/cars">
          <el-icon><Van /></el-icon>
          <span>杞﹁締绠＄悊</span>
        </el-menu-item>
        <el-menu-item index="/admin/orders">
          <el-icon><Document /></el-icon>
          <span>璁㈠崟绠＄悊</span>
        </el-menu-item>
        <el-menu-item index="/admin/users">
          <el-icon><User /></el-icon>
          <span>鐢ㄦ埛绠＄悊</span>
        </el-menu-item>
        <el-menu-item index="/admin/stores">
          <el-icon><OfficeBuilding /></el-icon>
          <span>闂ㄥ簵绠＄悊</span>
        </el-menu-item>
        <el-menu-item index="/admin/promotions">
          <el-icon><PriceTag /></el-icon>
          <span>淇冮攢绠＄悊</span>
        </el-menu-item>
        <el-menu-item index="/admin/announcements">
          <el-icon><Bell /></el-icon>
          <span>鍏憡绠＄悊</span>
        </el-menu-item>
        <el-menu-item index="/">
          <el-icon><HomeFilled /></el-icon>
          <span>杩斿洖鍓嶅彴</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { DataAnalysis, Van, Document, User, OfficeBuilding, PriceTag, Bell, HomeFilled } from '@element-plus/icons-vue'
</script>

<style scoped>
.admin-layout {
  height: 100vh;
}
.aside {
  background: #304156;
}
.logo {
  height: 50px;
  line-height: 50px;
  text-align: center;
  color: #fff;
  font-size: 18px;
  font-weight: bold;
}
.main {
  padding: 20px;
  background: #f0f2f5;
  overflow-y: auto;
}
</style>

### Module: layouts
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\layouts\UserLayout.vue
<template>
  <div class="user-layout">
    <el-header class="header">
      <div class="logo" @click="$router.push('/')">姹借溅绉熻祦</div>
      <el-menu
        mode="horizontal"
        :default-active="activeMenu"
        router
        class="nav-menu"
      >
        <el-menu-item index="/">棣栭〉</el-menu-item>
        <el-menu-item index="/cars">杞﹁締鍒楄〃</el-menu-item>
        <el-menu-item v-if="!userStore.isLoggedIn()" index="/login">鐧诲綍</el-menu-item>
        <el-menu-item v-else index="/user/orders">鎴戠殑璁㈠崟</el-menu-item>
        <el-sub-menu v-if="userStore.isLoggedIn()" index="user">
          <template #title>{{ userStore.userInfo?.nickname || userStore.userInfo?.username }}</template>
          <el-menu-item index="/user/profile">涓汉涓績</el-menu-item>
          <el-menu-item index="/user/favorites">鎴戠殑鏀惰棌</el-menu-item>
          <el-menu-item v-if="userStore.isAdmin()" index="/admin">绠＄悊鍚庡彴</el-menu-item>
          <el-menu-item @click="userStore.logout()">閫€鍑?/el-menu-item>
        </el-sub-menu>
      </el-menu>
    </el-header>
    <el-main class="main">
      <router-view />
    </el-main>
    <el-footer class="footer">漏 2024 姹借溅绉熻祦绯荤粺</el-footer>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const userStore = useUserStore()

const activeMenu = computed(() => route.path)
</script>

<style scoped>
.user-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}
.header {
  display: flex;
  align-items: center;
  padding: 0 24px;
  background: #fff;
  box-shadow: 0 1px 4px rgba(0,0,0,0.1);
}
.logo {
  font-size: 20px;
  font-weight: bold;
  color: #409eff;
  cursor: pointer;
  margin-right: 40px;
}
.nav-menu {
  flex: 1;
  border: none;
}
.main {
  flex: 1;
  padding: 24px;
  background: #f5f7fa;
}
.footer {
  text-align: center;
  color: #909399;
  font-size: 14px;
}
</style>

### Module: router
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\router\index.js
import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

const routes = [
  {
    path: '/',
    component: () => import('@/layouts/UserLayout.vue'),
    children: [
      { path: '', name: 'Home', component: () => import('@/views/Home.vue') },
      { path: 'cars', name: 'CarList', component: () => import('@/views/CarList.vue') },
      { path: 'cars/:id', name: 'CarDetail', component: () => import('@/views/CarDetail.vue') },
      { path: 'login', name: 'Login', component: () => import('@/views/Login.vue') },
      { path: 'register', name: 'Register', component: () => import('@/views/Register.vue') },
      {
        path: 'user',
        redirect: '/user/orders',
        component: () => import('@/views/user/UserCenter.vue'),
        meta: { requiresAuth: true },
        children: [
          { path: 'orders', name: 'MyOrders', component: () => import('@/views/user/MyOrders.vue') },
          { path: 'profile', name: 'Profile', component: () => import('@/views/user/Profile.vue') },
          { path: 'favorites', name: 'Favorites', component: () => import('@/views/user/Favorites.vue') }
        ]
      }
    ]
  },
  {
    path: '/admin',
    component: () => import('@/layouts/AdminLayout.vue'),
    meta: { requiresAuth: true, requiresAdmin: true },
    children: [
      { path: '', redirect: '/admin/dashboard' },
      { path: 'dashboard', name: 'AdminDashboard', component: () => import('@/views/admin/Dashboard.vue') },
      { path: 'cars', name: 'AdminCars', component: () => import('@/views/admin/Cars.vue') },
      { path: 'orders', name: 'AdminOrders', component: () => import('@/views/admin/Orders.vue') },
      { path: 'users', name: 'AdminUsers', component: () => import('@/views/admin/Users.vue') },
      { path: 'stores', name: 'AdminStores', component: () => import('@/views/admin/Stores.vue') },
      { path: 'promotions', name: 'AdminPromotions', component: () => import('@/views/admin/Promotions.vue') },
      { path: 'announcements', name: 'AdminAnnouncements', component: () => import('@/views/admin/Announcements.vue') }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach(async (to, from, next) => {
  const userStore = useUserStore()
  if (to.meta.requiresAuth && !userStore.isLoggedIn()) {
    next({ name: 'Login', query: { redirect: to.fullPath } })
  } else if (to.meta.requiresAdmin && !userStore.isAdmin()) {
    if (userStore.isLoggedIn()) {
      next('/')
    } else {
      next({ name: 'Login', query: { redirect: to.fullPath } })
    }
  } else {
    if (userStore.isLoggedIn() && !userStore.userInfo) {
      await userStore.fetchUserInfo()
    }
    next()
  }
})

export default router

### Module: stores
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\stores\user.js
import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login as loginApi, register as registerApi } from '@/api/auth'
import { getUserInfo } from '@/api/user'
import router from '@/router'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(null)

  const login = async (data) => {
    const res = await loginApi(data)
    token.value = res.token
    userInfo.value = res.user
    localStorage.setItem('token', res.token)
  }

  const register = async (data) => {
    const res = await registerApi(data)
    token.value = res.token
    userInfo.value = res.user
    localStorage.setItem('token', res.token)
  }

  const fetchUserInfo = async () => {
    if (!token.value) return
    userInfo.value = await getUserInfo()
  }

  const logout = () => {
    token.value = ''
    userInfo.value = null
    localStorage.removeItem('token')
    router.push('/login')
  }

  return {
    token,
    userInfo,
    login,
    register,
    fetchUserInfo,
    logout,
    isLoggedIn: () => !!token.value,
    isAdmin: () => userInfo.value?.role === 'ADMIN'
  }
})

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\admin\Announcements.vue
<template>
  <div class="admin-announcements">
    <el-card>
      <template #header>
        <span>鍏憡绠＄悊</span>
        <el-button type="primary" style="float:right" @click="openEdit()">鏂板鍏憡</el-button>
      </template>
      <el-table :data="announcements" v-loading="loading">
        <el-table-column prop="title" label="鏍囬" width="200" />
        <el-table-column prop="content" label="鍐呭" show-overflow-tooltip />
        <el-table-column prop="type" label="绫诲瀷" width="80" />
        <el-table-column prop="status" label="鐘舵€? width="80">
          <template #default="{ row }">{{ row.status === 1 ? '鏄剧ず' : '闅愯棌' }}</template>
        </el-table-column>
        <el-table-column label="鎿嶄綔" width="150">
          <template #default="{ row }">
            <el-button size="small" @click="openEdit(row)">缂栬緫</el-button>
            <el-button size="small" type="danger" @click="del(row.id)">鍒犻櫎</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="current" :page-size="size" :total="total" layout="total, prev, pager, next" @current-change="load" style="margin-top: 20px" />
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editId ? '缂栬緫鍏憡' : '鏂板鍏憡'" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="鏍囬"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="鍐呭"><el-input v-model="form.content" type="textarea" :rows="4" /></el-form-item>
        <el-form-item label="绫诲瀷">
          <el-select v-model="form.type">
            <el-option label="鏅€? value="NORMAL" />
            <el-option label="閲嶈" value="IMPORTANT" />
          </el-select>
        </el-form-item>
        <el-form-item label="鐘舵€?>
          <el-radio-group v-model="form.status">
            <el-radio :label="1">鏄剧ず</el-radio>
            <el-radio :label="0">闅愯棌</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">鍙栨秷</el-button>
        <el-button type="primary" @click="save">淇濆瓨</el-button>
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
    ElMessage.success('淇濆瓨鎴愬姛')
    dialogVisible.value = false
    load()
  } catch (e) {}
}

const del = async (id) => {
  await ElMessageBox.confirm('纭畾鍒犻櫎锛?, '鎻愮ず', { type: 'warning' })
  try {
    await adminDeleteAnnouncement(id)
    ElMessage.success('鍒犻櫎鎴愬姛')
    load()
  } catch (e) {}
}

onMounted(load)
</script>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\admin\Cars.vue
<template>
  <div class="admin-cars">
    <el-card>
      <template #header>
        <span>杞﹁締绠＄悊</span>
        <el-button type="primary" style="float:right" @click="openEdit()">鏂板杞﹁締</el-button>
      </template>
      <el-table :data="cars" v-loading="loading">
        <el-table-column prop="licensePlate" label="杞︾墝" width="120" />
        <el-table-column prop="brand" label="鍝佺墝" width="100" />
        <el-table-column prop="model" label="鍨嬪彿" width="120" />
        <el-table-column prop="seats" label="搴т綅" width="80" />
        <el-table-column prop="dailyPrice" label="鏃ョ閲? width="100">
          <template #default="{ row }">楼{{ row.dailyPrice }}</template>
        </el-table-column>
        <el-table-column prop="status" label="鐘舵€? width="80">
          <template #default="{ row }">{{ row.status === 1 ? '鍙' : '涓嶅彲绉? }}</template>
        </el-table-column>
        <el-table-column label="鎿嶄綔" width="180">
          <template #default="{ row }">
            <el-button size="small" @click="openEdit(row)">缂栬緫</el-button>
            <el-button size="small" type="danger" @click="del(row.id)">鍒犻櫎</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="current" :page-size="size" :total="total" layout="total, prev, pager, next" @current-change="load" style="margin-top: 20px" />
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editId ? '缂栬緫杞﹁締' : '鏂板杞﹁締'" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="鍝佺墝"><el-input v-model="form.brand" /></el-form-item>
        <el-form-item label="鍨嬪彿"><el-input v-model="form.model" /></el-form-item>
        <el-form-item label="杞︾墝"><el-input v-model="form.licensePlate" /></el-form-item>
        <el-form-item label="棰滆壊"><el-input v-model="form.color" /></el-form-item>
        <el-form-item label="搴т綅鏁?><el-input-number v-model="form.seats" :min="2" :max="9" /></el-form-item>
        <el-form-item label="鍙橀€熺">
          <el-select v-model="form.transmission">
            <el-option label="鑷姩" value="AUTO" />
            <el-option label="鎵嬪姩" value="MANUAL" />
          </el-select>
        </el-form-item>
        <el-form-item label="鐕冩补绫诲瀷"><el-input v-model="form.fuelType" /></el-form-item>
        <el-form-item label="鏃ョ閲?><el-input-number v-model="form.dailyPrice" :min="0" :precision="2" /></el-form-item>
        <el-form-item label="涓诲浘URL"><el-input v-model="form.imageUrl" /></el-form-item>
        <el-form-item label="鎻忚堪"><el-input v-model="form.description" type="textarea" /></el-form-item>
        <el-form-item label="鐘舵€?>
          <el-radio-group v-model="form.status">
            <el-radio :label="1">鍙</el-radio>
            <el-radio :label="0">涓嶅彲绉?/el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">鍙栨秷</el-button>
        <el-button type="primary" @click="save">淇濆瓨</el-button>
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
    ElMessage.success('淇濆瓨鎴愬姛')
    dialogVisible.value = false
    load()
  } catch (e) {}
}

const del = async (id) => {
  await ElMessageBox.confirm('纭畾鍒犻櫎锛?, '鎻愮ず', { type: 'warning' })
  try {
    await adminDeleteCar(id)
    ElMessage.success('鍒犻櫎鎴愬姛')
    load()
  } catch (e) {}
}

onMounted(load)
</script>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\admin\Dashboard.vue
<template>
  <div class="dashboard">
    <h2>鏁版嵁缁熻</h2>
    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="8">
        <el-card shadow="hover">
          <div class="stat-item">
            <el-icon :size="40" color="#409eff"><User /></el-icon>
            <div>
              <div class="stat-value">{{ stats.userCount || 0 }}</div>
              <div class="stat-label">鐢ㄦ埛鎬绘暟</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover">
          <div class="stat-item">
            <el-icon :size="40" color="#67c23a"><Van /></el-icon>
            <div>
              <div class="stat-value">{{ stats.carCount || 0 }}</div>
              <div class="stat-label">杞﹁締鎬绘暟</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover">
          <div class="stat-item">
            <el-icon :size="40" color="#e6a23c"><Document /></el-icon>
            <div>
              <div class="stat-value">{{ stats.orderCount || 0 }}</div>
              <div class="stat-label">璁㈠崟鎬绘暟</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminGetStats } from '@/api/admin'
import { User, Van, Document } from '@element-plus/icons-vue'

const stats = ref({})

onMounted(async () => {
  stats.value = await adminGetStats()
})
</script>

<style scoped>
.stat-item {
  display: flex;
  align-items: center;
  gap: 20px;
}
.stat-value { font-size: 28px; font-weight: bold; }
.stat-label { color: #909399; margin-top: 4px; }
</style>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\admin\Orders.vue
<template>
  <div class="admin-orders">
    <el-card>
      <template #header>璁㈠崟绠＄悊</template>
      <el-form :inline="true">
        <el-form-item>
          <el-input v-model="query.keyword" placeholder="璁㈠崟鍙? clearable />
        </el-form-item>
        <el-form-item>
          <el-select v-model="query.status" placeholder="鐘舵€? clearable>
            <el-option label="寰呮敮浠? value="PENDING" />
            <el-option label="宸叉敮浠? value="PAID" />
            <el-option label="宸插彇杞? value="PICKED" />
            <el-option label="宸茶繕杞? value="RETURNED" />
            <el-option label="宸插彇娑? value="CANCELLED" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">鏌ヨ</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="orders" v-loading="loading">
        <el-table-column prop="orderNo" label="璁㈠崟鍙? width="200" />
        <el-table-column prop="userId" label="鐢ㄦ埛ID" width="80" />
        <el-table-column prop="days" label="绉熸湡" width="60" />
        <el-table-column prop="payAmount" label="閲戦" width="100">
          <template #default="{ row }">楼{{ row.payAmount }}</template>
        </el-table-column>
        <el-table-column prop="status" label="鐘舵€? width="100">
          <template #default="{ row }">
            <el-select v-model="row.status" size="small" @change="updateStatus(row)">
              <el-option label="寰呮敮浠? value="PENDING" />
              <el-option label="宸叉敮浠? value="PAID" />
              <el-option label="宸插彇杞? value="PICKED" />
              <el-option label="宸茶繕杞? value="RETURNED" />
              <el-option label="宸插彇娑? value="CANCELLED" />
            </el-select>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="涓嬪崟鏃堕棿" />
      </el-table>
      <el-pagination v-model:current-page="current" :page-size="size" :total="total" layout="total, prev, pager, next" @current-change="load" style="margin-top: 20px" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { adminGetOrders, adminUpdateOrderStatus } from '@/api/admin'
import { ElMessage } from 'element-plus'

const loading = ref(false)
const orders = ref([])
const current = ref(1)
const size = ref(10)
const total = ref(0)
const query = reactive({ keyword: '', status: '' })

const load = async () => {
  loading.value = true
  try {
    const res = await adminGetOrders({ current: current.value, size: size.value, keyword: query.keyword || undefined, status: query.status || undefined })
    orders.value = res.records || []
    total.value = res.total || 0
  } finally {
    loading.value = false
  }
}

const updateStatus = async (row) => {
  try {
    await adminUpdateOrderStatus(row.id, row.status)
    ElMessage.success('鏇存柊鎴愬姛')
  } catch (e) {
    load()
  }
}

onMounted(load)
</script>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\admin\Promotions.vue
<template>
  <div class="admin-promotions">
    <el-card>
      <template #header>
        <span>淇冮攢绠＄悊</span>
        <el-button type="primary" style="float:right" @click="openEdit()">鏂板淇冮攢</el-button>
      </template>
      <el-table :data="promotions" v-loading="loading">
        <el-table-column prop="name" label="娲诲姩鍚嶇О" width="150" />
        <el-table-column prop="type" label="绫诲瀷" width="100">
          <template #default="{ row }">{{ row.type === 'DISCOUNT' ? '鎶樻墸' : '婊″噺' }}</template>
        </el-table-column>
        <el-table-column prop="discountRate" label="鎶樻墸鐜? width="80" />
        <el-table-column prop="minAmount" label="婊″噺鏉′欢" width="100" />
        <el-table-column prop="reduceAmount" label="鍑忓厤" width="80" />
        <el-table-column prop="startTime" label="寮€濮嬫椂闂? width="180" />
        <el-table-column prop="endTime" label="缁撴潫鏃堕棿" width="180" />
        <el-table-column prop="status" label="鐘舵€? width="80">
          <template #default="{ row }">{{ row.status === 1 ? '鍚敤' : '绂佺敤' }}</template>
        </el-table-column>
        <el-table-column label="鎿嶄綔" width="150">
          <template #default="{ row }">
            <el-button size="small" @click="openEdit(row)">缂栬緫</el-button>
            <el-button size="small" type="danger" @click="del(row.id)">鍒犻櫎</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="current" :page-size="size" :total="total" layout="total, prev, pager, next" @current-change="load" style="margin-top: 20px" />
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editId ? '缂栬緫淇冮攢' : '鏂板淇冮攢'" width="600px">
      <el-form :model="form" label-width="120px">
        <el-form-item label="娲诲姩鍚嶇О"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="绫诲瀷">
          <el-radio-group v-model="form.type">
            <el-radio label="DISCOUNT">鎶樻墸</el-radio>
            <el-radio label="REDUCE">婊″噺</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-if="form.type === 'DISCOUNT'" label="鎶樻墸鐜?%)"><el-input-number v-model="form.discountRate" :min="1" :max="99" /></el-form-item>
        <el-form-item v-if="form.type === 'REDUCE'" label="婊″噺鏉′欢(鍏?"><el-input-number v-model="form.minAmount" :min="0" /></el-form-item>
        <el-form-item v-if="form.type === 'REDUCE'" label="鍑忓厤(鍏?"><el-input-number v-model="form.reduceAmount" :min="0" /></el-form-item>
        <el-form-item label="寮€濮嬫椂闂?><el-date-picker v-model="form.startTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width:100%" /></el-form-item>
        <el-form-item label="缁撴潫鏃堕棿"><el-date-picker v-model="form.endTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width:100%" /></el-form-item>
        <el-form-item label="鐘舵€?>
          <el-radio-group v-model="form.status">
            <el-radio :label="1">鍚敤</el-radio>
            <el-radio :label="0">绂佺敤</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">鍙栨秷</el-button>
        <el-button type="primary" @click="save">淇濆瓨</el-button>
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
    ElMessage.success('淇濆瓨鎴愬姛')
    dialogVisible.value = false
    load()
  } catch (e) {}
}

const del = async (id) => {
  await ElMessageBox.confirm('纭畾鍒犻櫎锛?, '鎻愮ず', { type: 'warning' })
  try {
    await adminDeletePromotion(id)
    ElMessage.success('鍒犻櫎鎴愬姛')
    load()
  } catch (e) {}
}

onMounted(load)
</script>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\admin\Stores.vue
<template>
  <div class="admin-stores">
    <el-card>
      <template #header>
        <span>闂ㄥ簵绠＄悊</span>
        <el-button type="primary" style="float:right" @click="openEdit()">鏂板闂ㄥ簵</el-button>
      </template>
      <el-table :data="stores" v-loading="loading">
        <el-table-column prop="name" label="鍚嶇О" width="150" />
        <el-table-column prop="address" label="鍦板潃" />
        <el-table-column prop="phone" label="鐢佃瘽" width="120" />
        <el-table-column label="鎿嶄綔" width="180">
          <template #default="{ row }">
            <el-button size="small" @click="openEdit(row)">缂栬緫</el-button>
            <el-button size="small" type="danger" @click="del(row.id)">鍒犻櫎</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialogVisible" :title="editId ? '缂栬緫闂ㄥ簵' : '鏂板闂ㄥ簵'" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="鍚嶇О"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="鍦板潃"><el-input v-model="form.address" /></el-form-item>
        <el-form-item label="鐢佃瘽"><el-input v-model="form.phone" /></el-form-item>
        <el-form-item label="钀ヤ笟鏃堕棿"><el-input v-model="form.businessHours" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">鍙栨秷</el-button>
        <el-button type="primary" @click="save">淇濆瓨</el-button>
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
    ElMessage.success('淇濆瓨鎴愬姛')
    dialogVisible.value = false
    load()
  } catch (e) {}
}

const del = async (id) => {
  await ElMessageBox.confirm('纭畾鍒犻櫎锛?, '鎻愮ず', { type: 'warning' })
  try {
    await adminDeleteStore(id)
    ElMessage.success('鍒犻櫎鎴愬姛')
    load()
  } catch (e) {}
}

onMounted(load)
</script>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\admin\Users.vue
<template>
  <div class="admin-users">
    <el-card>
      <template #header>鐢ㄦ埛绠＄悊</template>
      <el-form :inline="true">
        <el-form-item>
          <el-input v-model="query.keyword" placeholder="鐢ㄦ埛鍚?鏄电О/鎵嬫満" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">鏌ヨ</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="users" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" label="鐢ㄦ埛鍚? width="120" />
        <el-table-column prop="nickname" label="鏄电О" width="120" />
        <el-table-column prop="phone" label="鎵嬫満" width="120" />
        <el-table-column prop="role" label="瑙掕壊" width="80" />
        <el-table-column prop="status" label="鐘舵€? width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">{{ row.status === 1 ? '姝ｅ父' : '绂佺敤' }}</el-tag>
            <el-button v-if="row.role !== 'ADMIN'" size="small" :type="row.status === 1 ? 'danger' : 'success'" @click="toggleStatus(row)" style="margin-left:8px">
              {{ row.status === 1 ? '绂佺敤' : '鍚敤' }}
            </el-button>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="娉ㄥ唽鏃堕棿" />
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
  await ElMessageBox.confirm(`纭畾${row.status === 1 ? '绂佺敤' : '鍚敤'}璇ョ敤鎴凤紵`, '鎻愮ず', { type: 'warning' })
  try {
    await adminUpdateUserStatus(row.id, row.status === 1 ? 0 : 1)
    ElMessage.success('鎿嶄綔鎴愬姛')
    load()
  } catch (e) {}
}

onMounted(load)
</script>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\user\Favorites.vue
<template>
  <div class="favorites">
    <el-card>
      <template #header>鎴戠殑鏀惰棌</template>
      <el-empty v-if="!loading && cars.length === 0" description="鏆傛棤鏀惰棌" />
      <el-row :gutter="20" v-else v-loading="loading">
        <el-col :span="6" v-for="car in cars" :key="car.id">
          <el-card shadow="hover" class="car-card">
            <div v-if="car.imageUrl" class="car-img-wrap" @click="$router.push(`/cars/${car.id}`)"><img :src="car.imageUrl" class="car-img" /></div>
            <div v-else class="car-img-placeholder" @click="$router.push(`/cars/${car.id}`)">鍥剧墖寰呮浛鎹?/div>
            <div class="car-info">
              <div class="car-name" @click="$router.push(`/cars/${car.id}`)">{{ car.brand }} {{ car.model }}</div>
              <div class="car-price">楼{{ car.dailyPrice }}/澶?/div>
              <el-button type="danger" size="small" @click="remove(car.id)">鍙栨秷鏀惰棌</el-button>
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
    ElMessage.success('宸插彇娑堟敹钘?)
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

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\user\MyOrders.vue
<template>
  <div class="my-orders">
    <el-card>
      <template #header>鎴戠殑璁㈠崟</template>
      <el-table :data="orders" v-loading="loading">
        <el-table-column prop="orderNo" label="璁㈠崟鍙? width="180" />
        <el-table-column prop="days" label="绉熸湡(澶?" width="80" />
        <el-table-column prop="payAmount" label="閲戦" width="100">
          <template #default="{ row }">楼{{ row.payAmount }}</template>
        </el-table-column>
        <el-table-column prop="status" label="鐘舵€? width="100">
          <template #default="{ row }">
            <el-tag :type="statusType[row.status]">{{ statusText[row.status] }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="涓嬪崟鏃堕棿" />
        <el-table-column label="鎿嶄綔" width="180">
          <template #default="{ row }">
            <el-button v-if="row.status === 'PENDING'" type="primary" size="small" @click="pay(row.id)">鏀粯</el-button>
            <el-button v-if="row.status === 'PENDING'" type="danger" size="small" @click="cancel(row.id)">鍙栨秷</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        v-model:current-page="current"
        :page-size="size"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="load"
        style="margin-top: 20px; justify-content: center;"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getMyOrders, payOrder, cancelOrder } from '@/api/order'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const orders = ref([])
const current = ref(1)
const size = ref(10)
const total = ref(0)

const statusText = {
  PENDING: '寰呮敮浠?,
  PAID: '宸叉敮浠?,
  PICKED: '宸插彇杞?,
  RETURNED: '宸茶繕杞?,
  CANCELLED: '宸插彇娑?
}
const statusType = {
  PENDING: 'warning',
  PAID: 'success',
  PICKED: 'primary',
  RETURNED: 'info',
  CANCELLED: 'info'
}

const load = async () => {
  loading.value = true
  try {
    const res = await getMyOrders({ current: current.value, size: size.value })
    orders.value = res.records || []
    total.value = res.total || 0
  } finally {
    loading.value = false
  }
}

const pay = async (id) => {
  try {
    await payOrder(id)
    ElMessage.success('鏀粯鎴愬姛锛堟ā鎷燂級')
    load()
  } catch (e) {}
}

const cancel = async (id) => {
  await ElMessageBox.confirm('纭畾鍙栨秷璁㈠崟锛?, '鎻愮ず', { type: 'warning' })
  try {
    await cancelOrder(id)
    ElMessage.success('宸插彇娑?)
    load()
  } catch (e) {}
}

onMounted(load)
</script>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\user\Profile.vue
<template>
  <div class="profile">
    <el-card>
      <template #header>涓汉璧勬枡</template>
      <el-form :model="form" label-width="100px" style="max-width: 500px">
        <el-form-item label="鐢ㄦ埛鍚?>{{ userStore.userInfo?.username }}</el-form-item>
        <el-form-item label="鏄电О">
          <el-input v-model="form.nickname" />
        </el-form-item>
        <el-form-item label="鎵嬫満鍙?>
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item label="閭">
          <el-input v-model="form.email" />
        </el-form-item>
        <el-form-item label="椹鹃┒璇佸彿">
          <el-input v-model="form.driverLicenseNo" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="save">淇濆瓨</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'
import { updateUserInfo } from '@/api/user'
import { ElMessage } from 'element-plus'

const userStore = useUserStore()
const form = reactive({
  nickname: '',
  phone: '',
  email: '',
  driverLicenseNo: '',
  driverLicenseExpiry: null,
  driverLicenseImage: ''
})

onMounted(() => {
  const u = userStore.userInfo
  if (u) {
    form.nickname = u.nickname || ''
    form.phone = u.phone || ''
    form.email = u.email || ''
    form.driverLicenseNo = u.driverLicenseNo || ''
    form.driverLicenseExpiry = u.driverLicenseExpiry || null
    form.driverLicenseImage = u.driverLicenseImage || ''
  }
})

const save = async () => {
  try {
    await updateUserInfo(form)
    ElMessage.success('淇濆瓨鎴愬姛')
    userStore.fetchUserInfo()
  } catch (e) {}
}
</script>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\user\UserCenter.vue
<template>
  <div class="user-center">
    <el-row :gutter="24">
      <el-col :span="6">
        <el-menu :default-active="$route.path" router>
          <el-menu-item index="/user/orders">鎴戠殑璁㈠崟</el-menu-item>
          <el-menu-item index="/user/profile">涓汉璧勬枡</el-menu-item>
          <el-menu-item index="/user/favorites">鎴戠殑鏀惰棌</el-menu-item>
        </el-menu>
      </el-col>
      <el-col :span="18">
        <router-view />
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
</script>

<style scoped>
.user-center {
  max-width: 1000px;
  margin: 0 auto;
}
</style>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\CarDetail.vue
<template>
  <div class="car-detail" v-loading="loading">
    <el-card v-if="car">
      <el-row :gutter="24">
        <el-col :span="12">
          <div v-if="car.imageUrl" class="main-img-wrap"><img :src="car.imageUrl" class="main-img" /></div>
          <div v-else class="main-img-placeholder">鍥剧墖寰呮浛鎹?/div>
        </el-col>
        <el-col :span="12">
          <h1>{{ car.brand }} {{ car.model }}</h1>
          <div class="meta">{{ car.licensePlate }} 路 {{ car.seats }}搴?路 {{ car.transmission === 'AUTO' ? '鑷姩鎸? : '鎵嬪姩鎸? }} 路 {{ car.color }}</div>
          <div class="price">楼{{ car.dailyPrice }}<span>/澶?/span></div>
          <div class="desc" v-if="car.description">{{ car.description }}</div>
          <div class="actions">
            <el-button v-if="userStore.isLoggedIn()" :type="isFavorited ? 'danger' : 'default'" @click="toggleFavorite">
              {{ isFavorited ? '宸叉敹钘? : '鏀惰棌' }}
            </el-button>
            <el-button type="primary" @click="showBookDialog = true">绔嬪嵆棰勮</el-button>
          </div>
        </el-col>
      </el-row>
    </el-card>
    <el-dialog v-model="showBookDialog" title="棰勮杞﹁締" width="500px" @close="resetBookForm">
      <el-form :model="bookForm" label-width="100px">
        <el-form-item label="鍙栬溅闂ㄥ簵">
          <el-select v-model="bookForm.pickupStoreId" placeholder="璇烽€夋嫨" style="width:100%">
            <el-option v-for="s in stores" :key="s.id" :label="s.name" :value="s.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="杩樿溅闂ㄥ簵">
          <el-select v-model="bookForm.returnStoreId" placeholder="璇烽€夋嫨" style="width:100%">
            <el-option v-for="s in stores" :key="s.id" :label="s.name" :value="s.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="鍙栬溅鏃堕棿">
          <el-date-picker v-model="bookForm.pickupTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="閫夋嫨鏃ユ湡鏃堕棿" style="width:100%" />
        </el-form-item>
        <el-form-item label="杩樿溅鏃堕棿">
          <el-date-picker v-model="bookForm.returnTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="閫夋嫨鏃ユ湡鏃堕棿" style="width:100%" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showBookDialog = false">鍙栨秷</el-button>
        <el-button type="primary" @click="submitBook" :loading="submitting">纭棰勮</el-button>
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
    ElMessage.warning('璇峰厛鐧诲綍')
    return
  }
  try {
    if (isFavorited.value) {
      await removeFavorite(route.params.id)
      isFavorited.value = false
      ElMessage.success('宸插彇娑堟敹钘?)
    } else {
      await addFavorite(route.params.id)
      isFavorited.value = true
      ElMessage.success('鏀惰棌鎴愬姛')
    }
  } catch (e) {}
}

const resetBookForm = () => {
  bookForm.value = { pickupStoreId: null, returnStoreId: null, pickupTime: '', returnTime: '' }
}

const submitBook = async () => {
  if (!userStore.isLoggedIn()) {
    ElMessage.warning('璇峰厛鐧诲綍')
    return
  }
  const { pickupStoreId, returnStoreId, pickupTime, returnTime } = bookForm.value
  if (!pickupStoreId || !returnStoreId || !pickupTime || !returnTime) {
    ElMessage.warning('璇峰～鍐欏畬鏁翠俊鎭?)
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
    ElMessage.success('棰勮鎴愬姛')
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

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\CarList.vue
<template>
  <div class="car-list">
    <el-card>
      <el-form :inline="true" class="filter-form">
        <el-form-item label="鍏抽敭璇?>
          <el-input v-model="query.keyword" placeholder="鍝佺墝/鍨嬪彿" clearable @clear="search" />
        </el-form-item>
        <el-form-item label="鍝佺墝">
          <el-select v-model="query.brand" placeholder="鍏ㄩ儴" clearable>
            <el-option label="澶т紬" value="澶т紬" />
            <el-option label="涓扮敯" value="涓扮敯" />
            <el-option label="鏈敯" value="鏈敯" />
            <el-option label="瀹濋┈" value="瀹濋┈" />
            <el-option label="濂旈┌" value="濂旈┌" />
          </el-select>
        </el-form-item>
        <el-form-item label="搴т綅鏁?>
          <el-select v-model="query.seats" placeholder="鍏ㄩ儴" clearable>
            <el-option label="5搴? :value="5" />
            <el-option label="7搴? :value="7" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">鎼滅储</el-button>
        </el-form-item>
      </el-form>
      <el-row :gutter="20" v-loading="loading">
        <el-col :span="6" v-for="car in cars" :key="car.id">
          <el-card shadow="hover" class="car-card" @click="$router.push(`/cars/${car.id}`)">
            <div v-if="car.imageUrl" class="car-img-wrap">
              <img :src="car.imageUrl" class="car-img" />
            </div>
            <div v-else class="car-img-placeholder">鍥剧墖寰呮浛鎹?/div>
            <div class="car-info">
              <div class="car-name">{{ car.brand }} {{ car.model }}</div>
              <div class="car-meta">{{ car.seats }}搴?路 {{ car.transmission === 'AUTO' ? '鑷姩' : '鎵嬪姩' }}</div>
              <div class="car-price">楼{{ car.dailyPrice }}/澶?/div>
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

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\Home.vue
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
      <h2>鐑棬杞﹁締</h2>
      <el-row :gutter="20" v-loading="loading">
        <el-col :span="6" v-for="car in cars" :key="car.id">
          <el-card shadow="hover" class="car-card" @click="$router.push(`/cars/${car.id}`)">
            <div v-if="car.imageUrl" class="car-img-wrap">
              <img :src="car.imageUrl" class="car-img" />
            </div>
            <div v-else class="car-img-placeholder">鍥剧墖寰呮浛鎹?/div>
            <div class="car-info">
              <div class="car-name">{{ car.brand }} {{ car.model }}</div>
              <div class="car-price">楼{{ car.dailyPrice }}/澶?/div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
    <div class="section" v-if="announcements.length">
      <h2>绯荤粺鍏憡</h2>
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
  { title: '渚挎嵎绉熻溅', desc: '闅忔椂闅忓湴锛岃交鏉惧嚭琛?, color: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)' },
  { title: '鍝佽川淇濋殰', desc: '绮鹃€夎溅杈嗭紝瀹夊叏鍙潬', color: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)' },
  { title: '浼樻儬澶氬', desc: '鏂扮敤鎴蜂笓浜姌鎵?, color: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)' }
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

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\Login.vue
<template>
  <div class="login-page">
    <el-card class="login-card">
      <h2>鐢ㄦ埛鐧诲綍</h2>
      <el-form :model="form" :rules="rules" ref="formRef">
        <el-form-item prop="username">
          <el-input v-model="form.username" placeholder="鐢ㄦ埛鍚? prefix-icon="User" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="form.password" type="password" placeholder="瀵嗙爜" prefix-icon="Lock" show-password @keyup.enter="submit" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" style="width:100%" @click="submit" :loading="loading">鐧诲綍</el-button>
        </el-form-item>
      </el-form>
      <div class="footer-link">
        娌℃湁璐﹀彿锛?router-link to="/register">绔嬪嵆娉ㄥ唽</router-link>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()
const formRef = ref()
const loading = ref(false)
const form = reactive({ username: '', password: '' })
const rules = {
  username: [{ required: true, message: '璇疯緭鍏ョ敤鎴峰悕', trigger: 'blur' }],
  password: [{ required: true, message: '璇疯緭鍏ュ瘑鐮?, trigger: 'blur' }]
}

const submit = async () => {
  await formRef.value.validate()
  loading.value = true
  try {
    await userStore.login(form)
    ElMessage.success('鐧诲綍鎴愬姛')
    router.push(route.query.redirect || '/')
  } catch (e) {
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 400px;
}
.login-card {
  width: 400px;
}
.login-card h2 {
  text-align: center;
  margin-bottom: 24px;
}
.footer-link {
  text-align: center;
  color: #909399;
  font-size: 14px;
}
.footer-link a { color: #409eff; }
</style>

### Module: views
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\views\Register.vue
<template>
  <div class="register-page">
    <el-card class="register-card">
      <h2>鐢ㄦ埛娉ㄥ唽</h2>
      <el-form :model="form" :rules="rules" ref="formRef">
        <el-form-item prop="username">
          <el-input v-model="form.username" placeholder="鐢ㄦ埛鍚? />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="form.password" type="password" placeholder="瀵嗙爜" show-password />
        </el-form-item>
        <el-form-item prop="confirmPassword">
          <el-input v-model="form.confirmPassword" type="password" placeholder="纭瀵嗙爜" show-password />
        </el-form-item>
        <el-form-item prop="nickname">
          <el-input v-model="form.nickname" placeholder="鏄电О锛堥€夊～锛? />
        </el-form-item>
        <el-form-item prop="phone">
          <el-input v-model="form.phone" placeholder="鎵嬫満鍙凤紙閫夊～锛? />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" style="width:100%" @click="submit" :loading="loading">娉ㄥ唽</el-button>
        </el-form-item>
      </el-form>
      <div class="footer-link">
        宸叉湁璐﹀彿锛?router-link to="/login">绔嬪嵆鐧诲綍</router-link>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()
const formRef = ref()
const loading = ref(false)
const form = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  nickname: '',
  phone: ''
})
const validatePass = (rule, value, callback) => {
  if (value !== form.password) callback(new Error('涓ゆ瀵嗙爜涓嶄竴鑷?))
  else callback()
}
const rules = {
  username: [{ required: true, message: '璇疯緭鍏ョ敤鎴峰悕', trigger: 'blur' }, { min: 3, message: '鑷冲皯3涓瓧绗?, trigger: 'blur' }],
  password: [{ required: true, message: '璇疯緭鍏ュ瘑鐮?, trigger: 'blur' }, { min: 6, message: '鑷冲皯6涓瓧绗?, trigger: 'blur' }],
  confirmPassword: [{ required: true, message: '璇风‘璁ゅ瘑鐮?, trigger: 'blur' }, { validator: validatePass, trigger: 'blur' }]
}

const submit = async () => {
  await formRef.value.validate()
  loading.value = true
  try {
    await userStore.register({
      username: form.username,
      password: form.password,
      nickname: form.nickname || undefined,
      phone: form.phone || undefined
    })
    ElMessage.success('娉ㄥ唽鎴愬姛')
    router.push('/')
  } catch (e) {
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.register-page {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 400px;
}
.register-card {
  width: 400px;
}
.register-card h2 {
  text-align: center;
  margin-bottom: 24px;
}
.footer-link {
  text-align: center;
  color: #909399;
  font-size: 14px;
}
.footer-link a { color: #409eff; }
</style>

### Module: App.vue
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\App.vue
<template>
  <router-view />
</template>

<script setup>
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
html, body, #app {
  height: 100%;
}
</style>

### Module: main.js
### C:\Users\Administrator\Desktop\demo\car-rental-frontend\src\main.js
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
import App from './App.vue'
import router from './router'

const app = createApp(App)
const pinia = createPinia()

for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

app.use(pinia)
app.use(router)
app.use(ElementPlus)
app.mount('#app')

