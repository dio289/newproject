import request from '@/utils/request'

export const recommendSimilarOrdersApi = (data: Record<string, any>) => request.post('/api/ai/similar-orders', data)
export const recommendStepsApi = (data: Record<string, any>) => request.post('/api/ai/steps', data)
export const generateSummaryApi = (data: Record<string, any>) => request.post('/api/ai/summary', data)
export const aiKbSearchApi = (keyword: string) => request.get('/api/ai/kb-search', { params: { keyword } })
