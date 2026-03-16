import { defineStore } from 'pinia'
import { loginApi, profileApi } from '@/api/auth'

export const useUserStore = defineStore('user', {
  state: () => ({
    token: localStorage.getItem('ops-token') || '',
    profile: {
      userId: 0,
      username: '',
      nickname: '',
      roles: [] as string[],
      permissions: [] as string[]
    }
  }),
  actions: {
    async login(payload: { username: string; password: string }) {
      const data = await loginApi(payload)
      this.token = data.token
      localStorage.setItem('ops-token', data.token)
      this.profile = {
        userId: data.userId,
        username: data.username,
        nickname: data.nickname,
        roles: data.roles,
        permissions: data.permissions
      }
    },
    async fetchProfile() {
      if (!this.token) return
      const data = await profileApi()
      this.profile = {
        userId: data.userId,
        username: data.username,
        nickname: data.nickname,
        roles: data.roles,
        permissions: data.permissions
      }
    },
    logout() {
      this.token = ''
      this.profile = { userId: 0, username: '', nickname: '', roles: [], permissions: [] }
      localStorage.removeItem('ops-token')
    }
  }
})
