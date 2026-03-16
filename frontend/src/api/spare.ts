import request from '@/utils/request'

export const getSpareCategoriesApi = () => request.get('/api/spare/categories')
export const getSparePartsApi = (params: Record<string, any>) => request.get('/api/spare/parts', { params })
export const getSpareAppliesApi = () => request.get('/api/spare/applies')
export const getSpareWarningsApi = () => request.get('/api/spare/warnings')
export const saveSparePartApi = (data: Record<string, any>) => request.post('/api/spare/parts', data)
export const stockInApi = (data: Record<string, any>) => request.post('/api/spare/stock-in', data)
export const stockOutApi = (data: Record<string, any>) => request.post('/api/spare/stock-out', data)
export const applySpareApi = (data: Record<string, any>) => request.post('/api/spare/apply', data)
export const approveSpareApplyApi = (id: number, approveBy: string) => request.put(`/api/spare/apply/${id}/approve`, null, { params: { approveBy } })
