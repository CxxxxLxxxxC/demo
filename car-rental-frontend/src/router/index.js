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
