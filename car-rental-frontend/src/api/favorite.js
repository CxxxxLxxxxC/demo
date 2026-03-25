import request from './request'

export const getFavoriteList = () => request.get('/favorites')
export const addFavorite = (carId) => request.post(`/favorites/${carId}`)
export const removeFavorite = (carId) => request.delete(`/favorites/${carId}`)
export const checkFavorite = (carId) => request.get(`/favorites/check/${carId}`)
