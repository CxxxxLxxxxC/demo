<template>
  <div class="user-layout">
    <el-header class="header">
      <div class="logo" @click="$router.push('/')">汽车租赁</div>
      <el-menu
        mode="horizontal"
        :default-active="activeMenu"
        router
        class="nav-menu"
      >
        <el-menu-item index="/">首页</el-menu-item>
        <el-menu-item index="/cars">车辆列表</el-menu-item>
        <el-menu-item v-if="!userStore.isLoggedIn()" index="/login">登录</el-menu-item>
        <el-menu-item v-else index="/user/orders">我的订单</el-menu-item>
        <el-sub-menu v-if="userStore.isLoggedIn()" index="user">
          <template #title>{{ userStore.userInfo?.nickname || userStore.userInfo?.username }}</template>
          <el-menu-item index="/user/profile">个人中心</el-menu-item>
          <el-menu-item index="/user/favorites">我的收藏</el-menu-item>
          <el-menu-item v-if="userStore.isAdmin()" index="/admin">管理后台</el-menu-item>
          <el-menu-item @click="userStore.logout()">退出</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </el-header>
    <el-main class="main">
      <router-view />
    </el-main>
    <el-footer class="footer">© 2024 汽车租赁系统</el-footer>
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
