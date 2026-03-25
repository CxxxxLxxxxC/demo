import request from './request'

export const getAnnouncementList = () => request.get('/announcements')
export const getAnnouncementById = (id) => request.get(`/announcements/${id}`)
