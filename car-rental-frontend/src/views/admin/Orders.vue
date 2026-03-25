<template>
  <div class="admin-orders">
    <el-card>
      <template #header>订单管理</template>
      <el-form :inline="true">
        <el-form-item>
          <el-input v-model="query.keyword" placeholder="订单号" clearable />
        </el-form-item>
        <el-form-item>
          <el-select v-model="query.status" placeholder="状态" clearable>
            <el-option label="待支付" value="PENDING" />
            <el-option label="已支付" value="PAID" />
            <el-option label="已取车" value="PICKED" />
            <el-option label="已还车" value="RETURNED" />
            <el-option label="已取消" value="CANCELLED" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">查询</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="orders" v-loading="loading">
        <el-table-column prop="orderNo" label="订单号" width="200" />
        <el-table-column prop="userId" label="用户ID" width="80" />
        <el-table-column prop="days" label="租期" width="60" />
        <el-table-column prop="payAmount" label="金额" width="100">
          <template #default="{ row }">¥{{ row.payAmount }}</template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-select v-model="row.status" size="small" @change="updateStatus(row)">
              <el-option label="待支付" value="PENDING" />
              <el-option label="已支付" value="PAID" />
              <el-option label="已取车" value="PICKED" />
              <el-option label="已还车" value="RETURNED" />
              <el-option label="已取消" value="CANCELLED" />
            </el-select>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="下单时间" />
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
    ElMessage.success('更新成功')
  } catch (e) {
    load()
  }
}

onMounted(load)
</script>
