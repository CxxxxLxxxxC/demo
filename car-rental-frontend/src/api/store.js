import request from './request'

export const getStoreList = () => request.get('/stores')
export const getStoreById = (id) => request.get(`/stores/${id}`)
