import request from '@/utils/request'

export const getDeviceCategoriesApi = () => request.get('/api/asset/categories')
export const getDevicesApi = (params: Record<string, any>) => request.get('/api/asset/devices', { params })
export const getDeviceDetailApi = (id: number) => request.get(`/api/asset/devices/${id}`)
export const saveDeviceApi = (data: Record<string, any>) => request.post('/api/asset/devices', data)
export const updateDeviceApi = (id: number, data: Record<string, any>) => request.put(`/api/asset/devices/${id}`, data)
