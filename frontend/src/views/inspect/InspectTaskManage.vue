<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getInspectPlansApi, getInspectRoutesApi, getInspectTaskDetailApi, getInspectTasksApi, saveInspectTaskApi, transferInspectExceptionApi } from '@/api/inspect'

const loading = ref(false)
const dialogVisible = ref(false)
const detailVisible = ref(false)
const routes = ref<any[]>([])
const plans = ref<any[]>([])
const tasks = ref<any[]>([])
const total = ref(0)
const detail = ref<any>({ task: {}, records: [], exceptions: [] })
const searchForm = reactive({ keyword: '', status: '', current: 1, size: 10 })
const form = reactive<any>({ planId: undefined, routeId: undefined, routeName: '', inspectorId: 5, inspectorName: '巡检员陈晓' })

const loadOptions = async () => {
  routes.value = await getInspectRoutesApi()
  plans.value = await getInspectPlansApi()
}

const loadData = async () => {
  loading.value = true
  try {
    const data = await getInspectTasksApi(searchForm)
    tasks.value = data.records
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const openCreate = () => {
  Object.assign(form, { planId: undefined, routeId: undefined, routeName: '', inspectorId: 5, inspectorName: '巡检员陈晓' })
  dialogVisible.value = true
}

const openDetail = async (row: any) => {
  detail.value = await getInspectTaskDetailApi(row.id)
  detailVisible.value = true
}

const createTask = async () => {
  const route = routes.value.find((item) => item.id === form.routeId)
  form.routeName = route?.routeName || ''
  await saveInspectTaskApi(form)
  ElMessage.success('巡检任务已创建')
  dialogVisible.value = false
  loadData()
}

const transfer = async (id: number) => {
  await transferInspectExceptionApi(id)
  ElMessage.success('异常已转维修工单')
  if (detail.value.task?.id) {
    detail.value = await getInspectTaskDetailApi(detail.value.task.id)
  }
  loadData()
}

onMounted(async () => {
  await loadOptions()
  await loadData()
})
</script>

<template>
  <div class="page-shell">
    <div class="page-toolbar">
      <div class="page-title">
        <h2>巡检任务管理</h2>
        <p>支持巡检计划、任务执行、异常上报和异常自动转维修工单。</p>
      </div>
      <el-button type="primary" @click="openCreate">创建巡检任务</el-button>
    </div>

    <div class="panel-card card-table">
      <el-form :inline="true" :model="searchForm" class="page-toolbar">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="任务编号/路线名称" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" clearable placeholder="全部状态" style="width: 180px">
            <el-option label="PENDING" value="PENDING" />
            <el-option label="RUNNING" value="RUNNING" />
            <el-option label="ABNORMAL" value="ABNORMAL" />
            <el-option label="DONE" value="DONE" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
          <el-button @click="Object.assign(searchForm, { keyword: '', status: '', current: 1 }); loadData()">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tasks" v-loading="loading">
        <el-table-column prop="taskNo" label="任务编号" min-width="160" />
        <el-table-column prop="routeName" label="巡检路线" min-width="180" />
        <el-table-column prop="inspectorName" label="巡检人员" width="120" />
        <el-table-column prop="taskDate" label="巡检日期" min-width="170" />
        <el-table-column prop="abnormalCount" label="异常数" width="100" />
        <el-table-column label="状态" width="120">
          <template #default="scope">
            <el-tag :type="scope.row.status === 'DONE' ? 'success' : scope.row.status === 'ABNORMAL' ? 'danger' : 'warning'">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="scope">
            <el-button link type="primary" @click="openDetail(scope.row)">详情</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="page-toolbar" style="margin-top: 14px; justify-content: flex-end">
        <el-pagination v-model:current-page="searchForm.current" v-model:page-size="searchForm.size" layout="total, prev, pager, next" :total="total" @current-change="loadData" />
      </div>
    </div>

    <el-dialog v-model="dialogVisible" title="创建巡检任务" width="760px">
      <el-form :model="form" label-position="top" class="form-grid">
        <el-form-item label="关联计划">
          <el-select v-model="form.planId" style="width: 100%">
            <el-option v-for="item in plans" :key="item.id" :label="item.planName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="巡检路线">
          <el-select v-model="form.routeId" style="width: 100%">
            <el-option v-for="item in routes" :key="item.id" :label="item.routeName" :value="item.id" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="createTask">保存</el-button>
      </template>
    </el-dialog>

    <el-drawer v-model="detailVisible" title="巡检任务详情" size="780px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="任务编号">{{ detail.task?.taskNo }}</el-descriptions-item>
        <el-descriptions-item label="路线">{{ detail.task?.routeName }}</el-descriptions-item>
        <el-descriptions-item label="巡检员">{{ detail.task?.inspectorName }}</el-descriptions-item>
        <el-descriptions-item label="状态">{{ detail.task?.status }}</el-descriptions-item>
      </el-descriptions>
      <h3 style="margin-top: 18px">巡检记录</h3>
      <el-table :data="detail.records || []">
        <el-table-column prop="pointName" label="点位" min-width="140" />
        <el-table-column prop="actualValue" label="实际值" width="120" />
        <el-table-column prop="result" label="结果" width="100" />
        <el-table-column prop="description" label="说明" min-width="220" />
      </el-table>
      <h3 style="margin-top: 18px">异常列表</h3>
      <el-table :data="detail.exceptions || []">
        <el-table-column prop="title" label="异常标题" min-width="180" />
        <el-table-column prop="severity" label="级别" width="100" />
        <el-table-column prop="status" label="状态" width="120" />
        <el-table-column prop="reportTime" label="上报时间" min-width="180" />
        <el-table-column label="操作" width="120">
          <template #default="scope">
            <el-button v-if="scope.row.status !== 'TRANSFERRED'" link type="primary" @click="transfer(scope.row.id)">转工单</el-button>
            <span v-else>已转工单</span>
          </template>
        </el-table-column>
      </el-table>
    </el-drawer>
  </div>
</template>
