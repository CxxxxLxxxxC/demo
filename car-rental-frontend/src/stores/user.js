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
