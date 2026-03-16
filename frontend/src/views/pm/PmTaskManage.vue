<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { executePmTaskApi, generatePmTasksApi, getPmPlansApi, getPmTaskDetailApi, getPmTasksApi, getPmTemplatesApi, savePmPlanApi, savePmTemplateApi } from '@/api/pm'
import { getDevicesApi } from '@/api/asset'

const loading = ref(false)
const activeTab = ref('tasks')
const detailVisible = ref(false)
const executeVisible = ref(false)
const templateVisible = ref(false)
const planVisible = ref(false)
const tasks = ref<any[]>([])
const plans = ref<any[]>([])
const templates = ref<any[]>([])
const devices = ref<any[]>([])
const total = ref(0)
const detail = ref<any>({ task: {}, records: [] })
const searchForm = reactive({ keyword: '', status: '', current: 1, size: 10 })
const executeForm = reactive<any>({ id: undefined, executorId: 3, executorName: '维修工程师张工', summary: '' })
const templateForm = reactive<any>({ templateName: '', deviceCategoryName: '', itemsJson: '["润滑检查","清洁","紧固"]', standardDuration: 60, status: 1 })
const planForm = reactive<any>({ planName: '', templateId: undefined, templateName: '', deviceId: undefined, deviceName: '', cycleType: 'MONTHLY', cycleValue: 1, nextGenerateTime: '', status: 1 })

const loadData = async () => {
  loading.value = true
  try {
    const [taskData, planData, templateData, deviceData] = await Promise.all([
      getPmTasksApi(searchForm),
      getPmPlansApi(),
      getPmTemplatesApi(),
      getDevicesApi({ current: 1, size: 50 })
    ])
    tasks.value = taskData.records
    total.value = taskData.total
    plans.value = planData
    templates.value = templateData
    devices.value = deviceData.records
  } finally {
    loading.value = false
  }
}

const openDetail = async (row: any) => {
  detail.value = await getPmTaskDetailApi(row.id)
  detailVisible.value = true
}

const openExecute = (row: any) => {
  Object.assign(executeForm, { id: row.id, executorId: 3, executorName: '维修工程师张工', summary: '' })
  executeVisible.value = true
}

const submitExecute = async () => {
  await executePmTaskApi(executeForm.id, executeForm)
  ElMessage.success('保养任务执行完成')
  executeVisible.value = false
  loadData()
}

const generateTasks = async () => {
  await generatePmTasksApi()
  ElMessage.success('已触发保养任务生成')
  loadData()
}

const saveTemplate = async () => {
  await savePmTemplateApi(templateForm)
  ElMessage.success('保养模板已新增')
  templateVisible.value = false
  loadData()
}

const savePlan = async () => {
  const template = templates.value.find((item) => item.id === planForm.templateId)
  const device = devices.value.find((item) => item.id === planForm.deviceId)
  planForm.templateName = template?.templateName || ''
  planForm.deviceName = device?.deviceName || ''
  await savePmPlanApi(planForm)
  ElMessage.success('保养计划已新增')
  planVisible.value = false
  loadData()
}

onMounted(loadData)
</script>

<template>
  <div class="page-shell">
    <div class="page-toolbar">
      <div class="page-title">
        <h2>预防性保养管理</h2>
        <p>支持保养模板、计划和自动生成保养任务，体现计划性维护能力。</p>
      </div>
      <div style="display: flex; gap: 12px">
        <el-button @click="templateVisible = true">新增模板</el-button>
        <el-button @click="planVisible = true">新增计划</el-button>
        <el-button type="primary" @click="generateTasks">生成任务</el-button>
      </div>
    </div>

    <div class="panel-card card-table">
      <el-tabs v-model="activeTab">
        <el-tab-pane label="保养任务" name="tasks">
          <el-form :inline="true" :model="searchForm" class="page-toolbar">
            <el-form-item label="关键词"><el-input v-model="searchForm.keyword" placeholder="任务号/设备名称" /></el-form-item>
            <el-form-item label="状态">
              <el-select v-model="searchForm.status" clearable style="width: 160px">
                <el-option label="PENDING" value="PENDING" />
                <el-option label="DONE" value="DONE" />
              </el-select>
            </el-form-item>
            <el-form-item><el-button type="primary" @click="loadData">查询</el-button></el-form-item>
          </el-form>
          <el-table :data="tasks" v-loading="loading">
            <el-table-column prop="taskNo" label="任务号" min-width="160" />
            <el-table-column prop="deviceName" label="设备" min-width="180" />
            <el-table-column prop="scheduledTime" label="计划时间" min-width="170" />
            <el-table-column prop="executorName" label="执行人" width="120" />
            <el-table-column prop="status" label="状态" width="120" />
            <el-table-column label="操作" width="180">
              <template #default="scope">
                <el-button link type="primary" @click="openDetail(scope.row)">详情</el-button>
                <el-button v-if="scope.row.status !== 'DONE'" link type="primary" @click="openExecute(scope.row)">执行</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="保养计划" name="plans">
          <el-table :data="plans">
            <el-table-column prop="planName" label="计划名称" min-width="180" />
            <el-table-column prop="deviceName" label="设备名称" min-width="180" />
            <el-table-column prop="cycleType" label="周期类型" width="120" />
            <el-table-column prop="cycleValue" label="周期值" width="100" />
            <el-table-column prop="nextGenerateTime" label="下次生成时间" min-width="180" />
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="保养模板" name="templates">
          <el-table :data="templates">
            <el-table-column prop="templateName" label="模板名称" min-width="180" />
            <el-table-column prop="deviceCategoryName" label="设备分类" min-width="140" />
            <el-table-column prop="itemsJson" label="保养项" min-width="260" show-overflow-tooltip />
            <el-table-column prop="standardDuration" label="标准时长(分钟)" width="140" />
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </div>

    <el-drawer v-model="detailVisible" title="保养任务详情" size="720px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="任务号">{{ detail.task?.taskNo }}</el-descriptions-item>
        <el-descriptions-item label="设备名称">{{ detail.task?.deviceName }}</el-descriptions-item>
        <el-descriptions-item label="状态">{{ detail.task?.status }}</el-descriptions-item>
        <el-descriptions-item label="执行人">{{ detail.task?.executorName }}</el-descriptions-item>
      </el-descriptions>
      <h3 style="margin-top: 18px">执行记录</h3>
      <el-table :data="detail.records || []">
        <el-table-column prop="itemName" label="项目" min-width="140" />
        <el-table-column prop="result" label="结果" width="100" />
        <el-table-column prop="note" label="说明" min-width="220" />
      </el-table>
    </el-drawer>

    <el-dialog v-model="executeVisible" title="执行保养任务" width="720px">
      <el-form :model="executeForm" label-position="top">
        <el-form-item label="执行总结">
          <el-input v-model="executeForm.summary" type="textarea" :rows="6" placeholder="填写保养结果、发现问题和后续建议" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="executeVisible = false">取消</el-button>
        <el-button type="primary" @click="submitExecute">提交执行</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="templateVisible" title="新增保养模板" width="720px">
      <el-form :model="templateForm" label-position="top">
        <el-form-item label="模板名称"><el-input v-model="templateForm.templateName" /></el-form-item>
        <el-form-item label="设备分类"><el-input v-model="templateForm.deviceCategoryName" /></el-form-item>
        <el-form-item label="保养项(JSON字符串)"><el-input v-model="templateForm.itemsJson" type="textarea" :rows="4" /></el-form-item>
        <el-form-item label="标准时长"><el-input-number v-model="templateForm.standardDuration" :min="10" style="width: 100%" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="templateVisible = false">取消</el-button>
        <el-button type="primary" @click="saveTemplate">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="planVisible" title="新增保养计划" width="760px">
      <el-form :model="planForm" label-position="top" class="form-grid">
        <el-form-item label="计划名称"><el-input v-model="planForm.planName" /></el-form-item>
        <el-form-item label="模板">
          <el-select v-model="planForm.templateId">
            <el-option v-for="item in templates" :key="item.id" :label="item.templateName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="设备">
          <el-select v-model="planForm.deviceId">
            <el-option v-for="item in devices" :key="item.id" :label="item.deviceName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="周期类型">
          <el-select v-model="planForm.cycleType">
            <el-option label="DAILY" value="DAILY" />
            <el-option label="WEEKLY" value="WEEKLY" />
            <el-option label="MONTHLY" value="MONTHLY" />
          </el-select>
        </el-form-item>
        <el-form-item label="周期值"><el-input-number v-model="planForm.cycleValue" :min="1" style="width: 100%" /></el-form-item>
        <el-form-item label="下次生成时间"><el-date-picker v-model="planForm.nextGenerateTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="planVisible = false">取消</el-button>
        <el-button type="primary" @click="savePlan">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

