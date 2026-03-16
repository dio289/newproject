<script setup lang="ts">
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/store/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const menuItems = [
  { title: '首页总览', path: '/dashboard' },
  { title: '用户与日志', path: '/system/users' },
  { title: '公告与审计', path: '/system/notices' },
  { title: '设备台账', path: '/asset/devices' },
  { title: '维修工单', path: '/maintain/orders' },
  { title: '巡检管理', path: '/inspect/tasks' },
  { title: '预防保养', path: '/pm/tasks' },
  { title: '备件库存', path: '/spare/parts' },
  { title: '知识库', path: '/kb/articles' },
  { title: 'AI 辅助', path: '/ai/assistant' }
]

const activePath = computed(() => route.path)

const go = (path: string) => router.push(path)
const logout = () => {
  userStore.logout()
  router.push('/login')
}
</script>

<template>
  <div class="layout-shell">
    <aside class="sidebar panel-card">
      <div class="brand-box">
        <span class="brand-badge">OPS</span>
        <div>
          <h1>设备运维平台</h1>
          <p>Manufacturing Ops Suite</p>
        </div>
      </div>
      <div class="nav-list">
        <button
          v-for="item in menuItems"
          :key="item.path"
          class="nav-item"
          :class="{ active: activePath === item.path }"
          @click="go(item.path)"
        >
          {{ item.title }}
        </button>
      </div>
      <div class="sidebar-foot">
        <div class="user-box">
          <strong>{{ userStore.profile.nickname || '演示用户' }}</strong>
          <span>{{ userStore.profile.roles.join(' / ') }}</span>
        </div>
        <el-button type="danger" plain @click="logout">退出登录</el-button>
      </div>
    </aside>
    <main class="layout-main">
      <header class="topbar panel-card">
        <div>
          <strong>中小制造企业智能设备运维与备件工单管理平台</strong>
          <p>面向制造现场的设备、工单、巡检、保养、备件与知识协同管理</p>
        </div>
        <div class="topbar-info">
          <span>当前用户：{{ userStore.profile.username }}</span>
          <span>答辩演示版</span>
        </div>
      </header>
      <section class="content-wrap">
        <router-view />
      </section>
    </main>
  </div>
</template>

<style scoped>
.layout-shell {
  display: grid;
  grid-template-columns: 290px 1fr;
  min-height: 100vh;
  padding: 18px;
  gap: 18px;
}

.sidebar {
  display: flex;
  flex-direction: column;
  padding: 22px;
  background: linear-gradient(180deg, rgba(18, 48, 69, 0.98), rgba(12, 31, 45, 0.96));
  color: #eff8ff;
}

.brand-box {
  display: flex;
  gap: 14px;
  align-items: center;
  margin-bottom: 28px;
}

.brand-box h1,
.brand-box p {
  margin: 0;
}

.brand-box p {
  margin-top: 4px;
  color: rgba(239, 248, 255, 0.74);
  font-size: 13px;
}

.brand-badge {
  display: grid;
  place-items: center;
  width: 54px;
  height: 54px;
  border-radius: 18px;
  background: linear-gradient(135deg, var(--color-primary), var(--color-accent));
  color: #fff;
  font-size: 18px;
  font-weight: 800;
}

.nav-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
  flex: 1;
}

.nav-item {
  width: 100%;
  border: 0;
  background: transparent;
  color: #dcecf9;
  text-align: left;
  padding: 13px 16px;
  border-radius: 14px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.nav-item:hover,
.nav-item.active {
  background: rgba(255, 255, 255, 0.1);
  color: #fff;
  transform: translateX(4px);
}

.sidebar-foot {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.user-box {
  display: flex;
  flex-direction: column;
  gap: 6px;
  padding: 14px 16px;
  border-radius: 16px;
  background: rgba(255, 255, 255, 0.08);
}

.user-box span {
  color: rgba(255, 255, 255, 0.74);
  font-size: 13px;
}

.layout-main {
  display: flex;
  flex-direction: column;
  gap: 18px;
}

.topbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 24px;
}

.topbar strong {
  display: block;
  font-size: 22px;
}

.topbar p {
  margin: 6px 0 0;
  color: var(--color-subtext);
}

.topbar-info {
  display: flex;
  gap: 14px;
  color: var(--color-subtext);
  font-size: 14px;
}

.content-wrap {
  min-height: 0;
}

@media (max-width: 1100px) {
  .layout-shell {
    grid-template-columns: 1fr;
  }

  .sidebar {
    order: 2;
  }

  .topbar {
    flex-direction: column;
    gap: 10px;
    align-items: flex-start;
  }

  .topbar-info {
    flex-wrap: wrap;
  }
}
</style>
