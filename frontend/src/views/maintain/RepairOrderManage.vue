<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { acceptRepairOrderApi, dispatchRepairOrderApi, getFaultTypesApi, getRepairOrderDetailApi, getRepairOrdersApi, processRepairOrderApi, saveRepairOrderApi } from '@/api/maintain'
import { getUsersApi } from '@/api/system'
import { getDevicesApi } from '@/api/asset'

const loading = ref(false)
const dialogVisible = ref(false)
const detailVisible = ref(false)
const actionVisible = ref(false)
const actionType = ref<'dispatch' | 'process' | 'accept'>('dispatch')
const searchForm = reactive({ keyword: '', status: '', current: 1, size: 10 })
const orders = ref<any[]>([])
const total = ref(0)
const faultTypes = ref<any[]>([])
const engineers = ref<any[]>([])
const devices = ref<any[]>([])
const detail = ref<any>({ order: {}, flows: [], acceptance: {} })
const form = reactive<any>({ id: undefined, reportTitle: '', deviceId: undefined, deviceName: '', faultTypeId: undefined, faultTypeName: '', faultDesc: '', urgency: 'MEDIUM', reporterName: '设备主管' })
const actionForm = reactive<any>({ id: undefined, assigneeId: undefined, assigneeName: '', workHours: 1, downtimeHours: 0.5, spareCost: 0, rootCause: '', solution: '', score: 5, comment: '处理及时，设备已恢复' })

const loadOptions = async () => {
  faultTypes.value = await getFaultTypesApi()
  engineers.value = (await getUsersApi({ current: 1, size: 50 })).records.filter((item: any) => (item.roleIds || []).includes(3))
  devices.value = (await getDevicesApi({ current: 1, size: 50 })).records
}

const loadData = async () => {
  loading.value = true
  try {
    const data = await getRepairOrdersApi(searchForm)
    orders.value = data.records
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const openCreate = () => {
  Object.assign(form, { id: undefined, reportTitle: '', deviceId: undefined, deviceName: '', faultTypeId: undefined, faultTypeName: '', faultDesc: '', urgency: 'MEDIUM', reporterName: '设备主管' })
  dialogVisible.value = true
}

const openDetail = async (row: any) => {
  detail.value = await getRepairOrderDetailApi(row.id)
  detailVisible.value = true
}

const openAction = (type: 'dispatch' | 'process' | 'accept', row: any) => {
  actionType.value = type
  Object.assign(actionForm, { id: row.id, assigneeId: undefined, assigneeName: '', workHours: 1, downtimeHours: 0.5, spareCost: 0, rootCause: '', solution: '', score: 5, comment: '处理及时，设备已恢复' })
  actionVisible.value = true
}

const submitCreate = async () => {
  const device = devices.value.find((item) => item.id === form.deviceId)
  const fault = faultTypes.value.find((item) => item.id === form.faultTypeId)
  form.deviceName = device?.deviceName || ''
  form.deviceCategoryName = device?.categoryName || ''
  form.faultTypeName = fault?.faultTypeName || ''
  await saveRepairOrderApi(form)
  ElMessage.success('工单已创建')
  dialogVisible.value = false
  loadData()
}

const submitAction = async () => {
  if (actionType.value === 'dispatch') {
    const engineer = engineers.value.find((item) => item.id === actionForm.assigneeId)
    await dispatchRepairOrderApi(actionForm.id, { assigneeId: engineer?.id, assigneeName: engineer?.nickname })
  }
  if (actionType.value === 'process') {
    await processRepairOrderApi(actionForm.id, actionForm)
  }
  if (actionType.value === 'accept') {
    await acceptRepairOrderApi(actionForm.id, { result: 'PASS', score: actionForm.score, comment: actionForm.comment })
  }
  ElMessage.success('操作成功')
  actionVisible.value = false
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
        <h2>故障报修与维修工单</h2>
        <p>完整覆盖报修、派单、处理、验收与工单归档的运维闭环。</p>
      </div>
      <el-button type="primary" @click="openCreate">新建报修</el-button>
    </div>

    <div class="panel-card card-table">
      <el-form :inline="true" :model="searchForm" class="page-toolbar">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="工单号/标题/设备名称" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" clearable placeholder="全部状态" style="width: 180px">
            <el-option label="REPORTED" value="REPORTED" />
            <el-option label="DISPATCHED" value="DISPATCHED" />
            <el-option label="COMPLETED" value="COMPLETED" />
            <el-option label="ACCEPTED" value="ACCEPTED" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
          <el-button @click="Object.assign(searchForm, { keyword: '', status: '', current: 1 }); loadData()">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="orders" v-loading="loading">
        <el-table-column prop="orderNo" label="工单号" min-width="160" />
        <el-table-column prop="reportTitle" label="报修标题" min-width="180" />
        <el-table-column prop="deviceName" label="设备名称" min-width="160" />
        <el-table-column prop="faultTypeName" label="故障类型" width="120" />
        <el-table-column prop="assigneeName" label="维修工程师" width="120" />
        <el-table-column label="状态" width="120">
          <template #default="scope">
            <el-tag>{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="reportedTime" label="报修时间" min-width="170" />
        <el-table-column label="操作" width="260" fixed="right">
          <template #default="scope">
            <el-button link type="primary" @click="openDetail(scope.row)">详情</el-button>
            <el-button v-if="scope.row.status === 'REPORTED'" link type="primary" @click="openAction('dispatch', scope.row)">派单</el-button>
            <el-button v-if="scope.row.status === 'DISPATCHED'" link type="primary" @click="openAction('process', scope.row)">处理</el-button>
            <el-button v-if="scope.row.status === 'COMPLETED'" link type="primary" @click="openAction('accept', scope.row)">验收</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="page-toolbar" style="margin-top: 14px; justify-content: flex-end">
        <el-pagination v-model:current-page="searchForm.current" v-model:page-size="searchForm.size" layout="total, prev, pager, next" :total="total" @current-change="loadData" />
      </div>
    </div>

    <el-dialog v-model="dialogVisible" title="新建报修工单" width="880px">
      <el-form :model="form" label-position="top" class="form-grid">
        <el-form-item label="报修标题"><el-input v-model="form.reportTitle" /></el-form-item>
        <el-form-item label="设备名称">
          <el-select v-model="form.deviceId" filterable>
            <el-option v-for="item in devices" :key="item.id" :label="item.deviceName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="故障类型">
          <el-select v-model="form.faultTypeId">
            <el-option v-for="item in faultTypes" :key="item.id" :label="item.faultTypeName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="紧急程度">
          <el-select v-model="form.urgency">
            <el-option label="LOW" value="LOW" />
            <el-option label="MEDIUM" value="MEDIUM" />
            <el-option label="HIGH" value="HIGH" />
          </el-select>
        </el-form-item>
        <el-form-item label="故障描述" style="grid-column: 1 / -1">
          <el-input v-model="form.faultDesc" type="textarea" :rows="5" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitCreate">提交报修</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="actionVisible" :title="actionType === 'dispatch' ? '工单派单' : actionType === 'process' ? '工单处理' : '工单验收'" width="760px">
      <el-form :model="actionForm" label-position="top" class="form-grid">
        <template v-if="actionType === 'dispatch'">
          <el-form-item label="指派工程师" style="grid-column: 1 / -1">
            <el-select v-model="actionForm.assigneeId" style="width: 100%">
              <el-option v-for="item in engineers" :key="item.id" :label="item.nickname" :value="item.id" />
            </el-select>
          </el-form-item>
        </template>
        <template v-else-if="actionType === 'process'">
          <el-form-item label="工时"><el-input-number v-model="actionForm.workHours" :min="0" style="width: 100%" /></el-form-item>
          <el-form-item label="停机时长"><el-input-number v-model="actionForm.downtimeHours" :min="0" style="width: 100%" /></el-form-item>
          <el-form-item label="备件费用"><el-input-number v-model="actionForm.spareCost" :min="0" style="width: 100%" /></el-form-item>
          <el-form-item label="根因分析"><el-input v-model="actionForm.rootCause" /></el-form-item>
          <el-form-item label="处理方案" style="grid-column: 1 / -1"><el-input v-model="actionForm.solution" type="textarea" :rows="4" /></el-form-item>
        </template>
        <template v-else>
          <el-form-item label="评分"><el-rate v-model="actionForm.score" /></el-form-item>
          <el-form-item label="验收意见" style="grid-column: 1 / -1"><el-input v-model="actionForm.comment" type="textarea" :rows="4" /></el-form-item>
        </template>
      </el-form>
      <template #footer>
        <el-button @click="actionVisible = false">取消</el-button>
        <el-button type="primary" @click="submitAction">确认</el-button>
      </template>
    </el-dialog>

    <el-drawer v-model="detailVisible" title="工单详情" size="760px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="工单号">{{ detail.order?.orderNo }}</el-descriptions-item>
        <el-descriptions-item label="报修标题">{{ detail.order?.reportTitle }}</el-descriptions-item>
        <el-descriptions-item label="设备">{{ detail.order?.deviceName }}</el-descriptions-item>
        <el-descriptions-item label="故障类型">{{ detail.order?.faultTypeName }}</el-descriptions-item>
        <el-descriptions-item label="状态">{{ detail.order?.status }}</el-descriptions-item>
        <el-descriptions-item label="处理方案">{{ detail.order?.solution }}</el-descriptions-item>
      </el-descriptions>
      <h3 style="margin-top: 18px">流转记录</h3>
      <el-timeline>
        <el-timeline-item v-for="item in detail.flows || []" :key="item.id" :timestamp="item.operateTime">
          {{ item.nodeName }} / {{ item.actionName }} / {{ item.operator }} / {{ item.comment }}
        </el-timeline-item>
      </el-timeline>
      <div v-if="detail.acceptance">
        <h3>验收信息</h3>
        <el-descriptions :column="2" border>
          <el-descriptions-item label="验收结果">{{ detail.acceptance.result }}</el-descriptions-item>
          <el-descriptions-item label="评分">{{ detail.acceptance.score }}</el-descriptions-item>
          <el-descriptions-item label="验收人">{{ detail.acceptance.acceptBy }}</el-descriptions-item>
          <el-descriptions-item label="验收意见">{{ detail.acceptance.comment }}</el-descriptions-item>
        </el-descriptions>
      </div>
    </el-drawer>
  </div>
</template>
