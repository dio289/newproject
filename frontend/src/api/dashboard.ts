import request from '@/utils/request'

export const overviewApi = () => request.get('/api/dashboard/overview')
