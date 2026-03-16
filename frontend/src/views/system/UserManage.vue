<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getDeptsApi, getRolesApi, getUsersApi, saveUserApi, updateUserApi } from '@/api/system'

const loading = ref(false)
const dialogVisible = ref(false)
const searchForm = reactive({ keyword: '', deptId: undefined as number | undefined, status: undefined as number | undefined, current: 1, size: 10 })
const users = ref<any[]>([])
const total = ref(0)
const roles = ref<any[]>([])
const depts = ref<any[]>([])
const form = reactive<any>({ id: undefined, username: '', password: 'Admin@123', nickname: '', deptId: undefined, phone: '', email: '', status: 1, roleIds: [] })

const resetForm = () => {
  Object.assign(form, { id: undefined, username: '', password: 'Admin@123', nickname: '', deptId: undefined, phone: '', email: '', status: 1, roleIds: [] })
}

const loadOptions = async () => {
  roles.value = await getRolesApi()
  depts.value = await getDeptsApi()
}

const loadUsers = async () => {
  loading.value = true
  try {
    const data = await getUsersApi(searchForm)
    users.value = data.records
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const openCreate = () => {
  resetForm()
  dialogVisible.value = true
}

const openEdit = (row: any) => {
  Object.assign(form, { ...row, password: '', roleIds: row.roleIds || [] })
  dialogVisible.value = true
}

const submit = async () => {
  if (form.id) {
    await updateUserApi(form.id, form)
    ElMessage.success('用户已更新')
  } else {
    await saveUserApi(form)
    ElMessage.success('用户已创建')
  }
  dialogVisible.value = false
  loadUsers()
}

onMounted(async () => {
  await loadOptions()
  await loadUsers()
})
</script>

<template>
  <div class="page-shell">
    <div class="page-toolbar">
      <div class="page-title">
        <h2>用户与角色管理</h2>
        <p>管理平台用户、所属部门和角色授权，支撑 RBAC 权限体系。</p>
      </div>
      <el-button type="primary" @click="openCreate">新增用户</el-button>
    </div>

    <div class="panel-card card-table">
      <el-form :inline="true" :model="searchForm" class="page-toolbar">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="用户名/昵称" clearable />
        </el-form-item>
        <el-form-item label="部门">
          <el-select v-model="searchForm.deptId" clearable placeholder="全部部门" style="width: 180px">
            <el-option v-for="item in depts" :key="item.id" :label="item.deptName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" clearable placeholder="全部状态" style="width: 140px">
            <el-option label="启用" :value="1" />
            <el-option label="停用" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadUsers">查询</el-button>
          <el-button @click="Object.assign(searchForm, { keyword: '', deptId: undefined, status: undefined, current: 1 }); loadUsers()">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="users" v-loading="loading">
        <el-table-column prop="username" label="用户名" min-width="130" />
        <el-table-column prop="nickname" label="姓名" min-width="120" />
        <el-table-column prop="phone" label="手机号" min-width="140" />
        <el-table-column prop="email" label="邮箱" min-width="180" />
        <el-table-column label="角色" min-width="220">
          <template #default="scope">
            <el-tag v-for="id in scope.row.roleIds || []" :key="id" style="margin-right: 6px">
              {{ roles.find((item) => item.id === id)?.roleName || '未分配' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">{{ scope.row.status === 1 ? '启用' : '停用' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="最近登录" prop="lastLoginTime" min-width="180" />
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="scope">
            <el-button link type="primary" @click="openEdit(scope.row)">编辑</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="page-toolbar" style="margin-top: 14px; justify-content: flex-end">
        <el-pagination
          v-model:current-page="searchForm.current"
          v-model:page-size="searchForm.size"
          layout="total, prev, pager, next"
          :total="total"
          @current-change="loadUsers"
        />
      </div>
    </div>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑用户' : '新增用户'" width="760px">
      <el-form :model="form" label-position="top" class="form-grid">
        <el-form-item label="用户名">
          <el-input v-model="form.username" :disabled="!!form.id" />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="form.nickname" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" placeholder="编辑时留空表示不修改" show-password />
        </el-form-item>
        <el-form-item label="所属部门">
          <el-select v-model="form.deptId" placeholder="请选择部门">
            <el-option v-for="item in depts" :key="item.id" :label="item.deptName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio :value="1">启用</el-radio>
            <el-radio :value="0">停用</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="角色授权">
          <el-select v-model="form.roleIds" multiple placeholder="请选择角色">
            <el-option v-for="item in roles" :key="item.id" :label="item.roleName" :value="item.id" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>
