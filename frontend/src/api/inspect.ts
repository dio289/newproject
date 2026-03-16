import request from '@/utils/request'

export const getInspectRoutesApi = () => request.get('/api/inspect/routes')
export const getInspectPointsApi = (params?: Record<string, any>) => request.get('/api/inspect/points', { params })
export const getInspectPlansApi = () => request.get('/api/inspect/plans')
export const getInspectTasksApi = (params: Record<string, any>) => request.get('/api/inspect/tasks', { params })
export const getInspectTaskDetailApi = (id: number) => request.get(`/api/inspect/tasks/${id}`)
export const saveInspectTaskApi = (data: Record<string, any>) => request.post('/api/inspect/tasks', data)
export const saveInspectRecordApi = (data: Record<string, any>) => request.post('/api/inspect/records', data)
export const saveInspectExceptionApi = (data: Record<string, any>) => request.post('/api/inspect/exceptions', data)
export const transferInspectExceptionApi = (id: number) => request.put(`/api/inspect/exceptions/${id}/transfer-order`)
