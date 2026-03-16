import request from '@/utils/request'

export const getKbTagsApi = () => request.get('/api/kb/tags')
export const getKbArticlesApi = (params: Record<string, any>) => request.get('/api/kb/articles', { params })
export const getKbCasesApi = (params: Record<string, any>) => request.get('/api/kb/cases', { params })
export const saveKbArticleApi = (data: Record<string, any>) => request.post('/api/kb/articles', data)
export const saveKbCaseApi = (data: Record<string, any>) => request.post('/api/kb/cases', data)
export const searchKbApi = (keyword: string) => request.get('/api/kb/search', { params: { keyword } })
