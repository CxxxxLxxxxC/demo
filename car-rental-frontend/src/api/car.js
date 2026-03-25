import request from './request'

export const getCarList = (params) => request.get('/cars', { params })
export const getCarById = (id) => request.get(`/cars/${id}`)
