import request from '@/utils/request'

export const getFaultTypesApi = () => request.get('/api/maintain/fault-types')
export const getRepairOrdersApi = (params: Record<string, any>) => request.get('/api/maintain/orders', { params })
export const getRepairOrderDetailApi = (id: number) => request.get(`/api/maintain/orders/${id}`)
export const saveRepairOrderApi = (data: Record<string, any>) => request.post('/api/maintain/orders', data)
export const dispatchRepairOrderApi = (id: number, data: Record<string, any>) => request.put(`/api/maintain/orders/${id}/dispatch`, data)
export const processRepairOrderApi = (id: number, data: Record<string, any>) => request.put(`/api/maintain/orders/${id}/process`, data)
export const acceptRepairOrderApi = (id: number, data: Record<string, any>) => request.put(`/api/maintain/orders/${id}/accept`, data)
