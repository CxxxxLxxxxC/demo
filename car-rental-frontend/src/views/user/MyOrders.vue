<template>
  <div class="my-orders">
    <el-card>
      <template #header>我的订单</template>
      <el-table :data="orders" v-loading="loading">
        <el-table-column prop="orderNo" label="订单号" width="180" />
        <el-table-column prop="days" label="租期(天)" width="80" />
        <el-table-column prop="payAmount" label="金额" width="100">
          <template #default="{ row }">¥{{ row.payAmount }}</template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="statusType[row.status]">{{ statusText[row.status] }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="下单时间" />
        <el-table-column label="操作" width="180">
          <template #default="{ row }">
            <el-button v-if="row.status === 'PENDING'" type="primary" size="small" @click="pay(row.id)">支付</el-button>
            <el-button v-if="row.status === 'PENDING'" type="danger" size="small" @click="cancel(row.id)">取消</el-button>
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
  PENDING: '待支付',
  PAID: '已支付',
  PICKED: '已取车',
  RETURNED: '已还车',
  CANCELLED: '已取消'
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
    ElMessage.success('支付成功（模拟）')
    load()
  } catch (e) {}
}

const cancel = async (id) => {
  await ElMessageBox.confirm('确定取消订单？', '提示', { type: 'warning' })
  try {
    await cancelOrder(id)
    ElMessage.success('已取消')
    load()
  } catch (e) {}
}

onMounted(load)
</script>
