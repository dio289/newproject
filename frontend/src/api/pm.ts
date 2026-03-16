import request from '@/utils/request'

export const getPmTemplatesApi = () => request.get('/api/pm/templates')
export const getPmPlansApi = () => request.get('/api/pm/plans')
export const getPmTasksApi = (params: Record<string, any>) => request.get('/api/pm/tasks', { params })
export const getPmTaskDetailApi = (id: number) => request.get(`/api/pm/tasks/${id}`)
export const savePmTemplateApi = (data: Record<string, any>) => request.post('/api/pm/templates', data)
export const savePmPlanApi = (data: Record<string, any>) => request.post('/api/pm/plans', data)
export const executePmTaskApi = (id: number, data: Record<string, any>) => request.put(`/api/pm/tasks/${id}/execute`, data)
export const generatePmTasksApi = () => request.post('/api/pm/tasks/generate')
