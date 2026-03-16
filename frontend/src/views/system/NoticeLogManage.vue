<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getLoginLogsApi, getNoticesApi, getOperationLogsApi, saveNoticeApi, updateNoticeApi } from '@/api/system'

const activeTab = ref('notices')
const notices = ref<any[]>([])
const loginLogs = ref<any[]>([])
const operationLogs = ref<any[]>([])
const dialogVisible = ref(false)
const form = reactive<any>({ id: undefined, title: '', content: '', publishStatus: 1, publishTime: '' })

const loadData = async () => {
  ;[notices.value, loginLogs.value, operationLogs.value] = await Promise.all([
    getNoticesApi(),
    getLoginLogsApi(),
    getOperationLogsApi()
  ])
}

const openCreate = () => {
  Object.assign(form, { id: undefined, title: '', content: '', publishStatus: 1, publishTime: '' })
  dialogVisible.value = true
}

const openEdit = (row: any) => {
  Object.assign(form, row)
  dialogVisible.value = true
}

const submit = async () => {
  if (form.id) {
    await updateNoticeApi(form.id, form)
  } else {
    await saveNoticeApi(form)
  }
  ElMessage.success('公告保存成功')
  dialogVisible.value = false
  loadData()
}

onMounted(loadData)
</script>

<template>
  <div class="page-shell">
    <div class="page-toolbar">
      <div class="page-title">
        <h2>公告与日志中心</h2>
        <p>统一查看公告通知、登录日志和操作审计，体现平台后台治理能力。</p>
      </div>
      <el-button type="primary" @click="openCreate">新增公告</el-button>
    </div>

    <div class="panel-card card-table">
      <el-tabs v-model="activeTab">
        <el-tab-pane label="公告管理" name="notices">
          <el-table :data="notices">
            <el-table-column prop="title" label="标题" min-width="220" />
            <el-table-column prop="content" label="内容" min-width="360" show-overflow-tooltip />
            <el-table-column prop="publishTime" label="发布时间" min-width="180" />
            <el-table-column label="操作" width="120">
              <template #default="scope">
                <el-button link type="primary" @click="openEdit(scope.row)">编辑</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="登录日志" name="logins">
          <el-table :data="loginLogs">
            <el-table-column prop="username" label="用户名" width="140" />
            <el-table-column prop="loginIp" label="IP" width="140" />
            <el-table-column prop="browser" label="浏览器" min-width="160" />
            <el-table-column prop="message" label="结果" width="180" />
            <el-table-column prop="loginTime" label="登录时间" min-width="180" />
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="操作日志" name="operations">
          <el-table :data="operationLogs">
            <el-table-column prop="module" label="模块" width="140" />
            <el-table-column prop="operationType" label="操作类型" width="140" />
            <el-table-column prop="operator" label="操作人" width="120" />
            <el-table-column prop="requestUri" label="请求地址" min-width="220" />
            <el-table-column prop="costMillis" label="耗时(ms)" width="120" />
            <el-table-column prop="operateTime" label="时间" min-width="180" />
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </div>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑公告' : '新增公告'" width="720px">
      <el-form :model="form" label-position="top">
        <el-form-item label="公告标题">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="公告内容">
          <el-input v-model="form.content" type="textarea" :rows="6" />
        </el-form-item>
        <el-form-item label="发布时间">
          <el-date-picker v-model="form.publishTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

