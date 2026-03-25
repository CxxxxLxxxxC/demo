<template>
  <div class="profile">
    <el-card>
      <template #header>个人资料</template>
      <el-form :model="form" label-width="100px" style="max-width: 500px">
        <el-form-item label="用户名">{{ userStore.userInfo?.username }}</el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="form.nickname" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" />
        </el-form-item>
        <el-form-item label="驾驶证号">
          <el-input v-model="form.driverLicenseNo" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="save">保存</el-button>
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
    ElMessage.success('保存成功')
    userStore.fetchUserInfo()
  } catch (e) {}
}
</script>
