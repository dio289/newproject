import request from '@/utils/request'

export const loginApi = (data: { username: string; password: string }) => request.post('/api/auth/login', data)
export const profileApi = () => request.get('/api/auth/me')
export const menusApi = () => request.get('/api/auth/menus')
