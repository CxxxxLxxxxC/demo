import request from './request'

export const createOrder = (data) => request.post('/orders', data)
export const getMyOrders = (params) => request.get('/orders/my', { params })
export const getOrderById = (id) => request.get(`/orders/${id}`)
export const payOrder = (id) => request.post(`/orders/${id}/pay`)
export const cancelOrder = (id) => request.post(`/orders/${id}/cancel`)
