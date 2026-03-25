import request from './request'

export const getActivePromotions = () => request.get('/promotions/active')
