<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/user'

const router = useRouter()
const userStore = useUserStore()
const loading = ref(false)
const form = reactive({ username: 'admin', password: 'Admin@123' })

const onSubmit = async () => {
  loading.value = true
  try {
    await userStore.login(form)
    ElMessage.success('登录成功')
    router.push('/dashboard')
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="login-shell">
    <section class="login-side">
      <div class="hero-card panel-card">
        <span class="hero-kicker">Graduation Design Demo</span>
        <h1>中小制造企业智能设备运维与备件工单管理平台</h1>
        <p>
          覆盖设备台账、故障报修、维修工单、巡检、预防性保养、备件库存、知识库、数据分析与 AI 辅助诊断的企业级管理系统。
        </p>
        <div class="hero-grid">
          <div>
            <strong>5</strong>
            <span>核心角色</span>
          </div>
          <div>
            <strong>10+</strong>
            <span>业务模块</span>
          </div>
          <div>
            <strong>全链路</strong>
            <span>闭环流程</span>
          </div>
        </div>
      </div>
    </section>
    <section class="login-main">
      <div class="login-card panel-card">
        <div class="page-title">
          <h2>平台登录</h2>
          <p>默认演示账号：admin / Admin@123</p>
        </div>
        <el-form :model="form" label-position="top" @submit.prevent>
          <el-form-item label="用户名">
            <el-input v-model="form.username" placeholder="请输入用户名" size="large" />
          </el-form-item>
          <el-form-item label="密码">
            <el-input v-model="form.password" type="password" placeholder="请输入密码" size="large" show-password />
          </el-form-item>
          <el-button type="primary" :loading="loading" size="large" class="submit-btn" @click="onSubmit">
            登录系统
          </el-button>
        </el-form>
        <div class="demo-list">
          <span>设备主管：manager</span>
          <span>维修工程师：engineer1</span>
          <span>巡检人员：inspector1</span>
          <span>仓库管理员：store1</span>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.login-shell {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 1.2fr 0.9fr;
  padding: 28px;
  gap: 20px;
}

.login-side,
.login-main {
  display: flex;
  align-items: center;
  justify-content: center;
}

.hero-card,
.login-card {
  width: 100%;
  max-width: 680px;
  padding: 34px;
}

.hero-card {
  background:
    linear-gradient(150deg, rgba(14, 58, 81, 0.94), rgba(16, 117, 126, 0.86)),
    linear-gradient(180deg, #102d40, #17506f);
  color: #f6fbff;
}

.hero-kicker {
  display: inline-flex;
  padding: 7px 12px;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.16);
  font-size: 13px;
  letter-spacing: 0.08em;
  text-transform: uppercase;
}

.hero-card h1 {
  margin: 18px 0 14px;
  font-size: 40px;
  line-height: 1.2;
}

.hero-card p {
  color: rgba(246, 251, 255, 0.86);
  line-height: 1.8;
}

.hero-grid {
  margin-top: 30px;
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
}

.hero-grid div {
  padding: 18px;
  border-radius: 18px;
  background: rgba(255, 255, 255, 0.12);
}

.hero-grid strong {
  display: block;
  font-size: 28px;
}

.hero-grid span {
  margin-top: 8px;
  display: block;
  color: rgba(255, 255, 255, 0.78);
}

.login-card {
  max-width: 500px;
}

.submit-btn {
  width: 100%;
  margin-top: 8px;
  height: 48px;
  border-radius: 14px;
}

.demo-list {
  margin-top: 18px;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  color: var(--color-subtext);
}

.demo-list span {
  padding: 8px 12px;
  border-radius: 999px;
  background: rgba(15, 122, 131, 0.08);
}

@media (max-width: 992px) {
  .login-shell {
    grid-template-columns: 1fr;
  }

  .hero-card h1 {
    font-size: 32px;
  }

  .hero-grid {
    grid-template-columns: 1fr;
  }
}
</style>
