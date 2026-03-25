<template>
  <div class="dashboard">
    <h2>数据统计</h2>
    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="8">
        <el-card shadow="hover">
          <div class="stat-item">
            <el-icon :size="40" color="#409eff"><User /></el-icon>
            <div>
              <div class="stat-value">{{ stats.userCount || 0 }}</div>
              <div class="stat-label">用户总数</div>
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
              <div class="stat-label">车辆总数</div>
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
              <div class="stat-label">订单总数</div>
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
