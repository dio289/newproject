import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/store/user'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/login',
      component: () => import('@/views/auth/Login.vue')
    },
    {
      path: '/',
      component: () => import('@/layout/AppLayout.vue'),
      redirect: '/dashboard',
      children: [
        { path: 'dashboard', component: () => import('@/views/dashboard/Index.vue') },
        { path: 'system/users', component: () => import('@/views/system/UserManage.vue') },
        { path: 'system/notices', component: () => import('@/views/system/NoticeLogManage.vue') },
        { path: 'asset/devices', component: () => import('@/views/asset/DeviceManage.vue') },
        { path: 'maintain/orders', component: () => import('@/views/maintain/RepairOrderManage.vue') },
        { path: 'inspect/tasks', component: () => import('@/views/inspect/InspectTaskManage.vue') },
        { path: 'pm/tasks', component: () => import('@/views/pm/PmTaskManage.vue') },
        { path: 'spare/parts', component: () => import('@/views/spare/SpareManage.vue') },
        { path: 'kb/articles', component: () => import('@/views/kb/KbManage.vue') },
        { path: 'ai/assistant', component: () => import('@/views/ai/AiAssistant.vue') }
      ]
    }
  ]
})

router.beforeEach(async (to) => {
  const userStore = useUserStore()
  if (to.path === '/login') {
    if (userStore.token) return '/dashboard'
    return true
  }
  if (!userStore.token) {
    return '/login'
  }
  if (!userStore.profile.userId) {
    await userStore.fetchProfile()
  }
  return true
})

export default router
