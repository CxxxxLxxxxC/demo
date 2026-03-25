import request from './request'

// 车辆
export const adminGetCars = (params) => request.get('/admin/cars', { params })
export const adminSaveCar = (data) => request.post('/admin/cars', data)
export const adminUpdateCar = (id, data) => request.put(`/admin/cars/${id}`, data)
export const adminDeleteCar = (id) => request.delete(`/admin/cars/${id}`)

// 订单
export const adminGetOrders = (params) => request.get('/admin/orders', { params })
export const adminUpdateOrderStatus = (id, status) => request.put(`/admin/orders/${id}/status`, null, { params: { status } })

// 用户
export const adminGetUsers = (params) => request.get('/admin/users', { params })
export const adminUpdateUserStatus = (id, status) => request.put(`/admin/users/${id}/status`, null, { params: { status } })

// 门店
export const adminGetStores = () => request.get('/admin/stores')
export const adminSaveStore = (data) => request.post('/admin/stores', data)
export const adminUpdateStore = (id, data) => request.put(`/admin/stores/${id}`, data)
export const adminDeleteStore = (id) => request.delete(`/admin/stores/${id}`)

// 促销
export const adminGetPromotions = (params) => request.get('/admin/promotions', { params })
export const adminSavePromotion = (data) => request.post('/admin/promotions', data)
export const adminUpdatePromotion = (id, data) => request.put(`/admin/promotions/${id}`, data)
export const adminDeletePromotion = (id) => request.delete(`/admin/promotions/${id}`)

// 公告
export const adminGetAnnouncements = (params) => request.get('/admin/announcements', { params })
export const adminSaveAnnouncement = (data) => request.post('/admin/announcements', data)
export const adminUpdateAnnouncement = (id, data) => request.put(`/admin/announcements/${id}`, data)
export const adminDeleteAnnouncement = (id) => request.delete(`/admin/announcements/${id}`)

// 统计
export const adminGetStats = () => request.get('/admin/stats')
