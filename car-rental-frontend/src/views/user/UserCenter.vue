<template>
  <div class="user-center">
    <el-row :gutter="24">
      <el-col :span="6">
        <el-menu :default-active="$route.path" router>
          <el-menu-item index="/user/orders">我的订单</el-menu-item>
          <el-menu-item index="/user/profile">个人资料</el-menu-item>
          <el-menu-item index="/user/favorites">我的收藏</el-menu-item>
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
