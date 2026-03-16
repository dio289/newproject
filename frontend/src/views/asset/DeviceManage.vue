<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getDeviceCategoriesApi, getDeviceDetailApi, getDevicesApi, saveDeviceApi, updateDeviceApi } from '@/api/asset'

const loading = ref(false)
const dialogVisible = ref(false)
const detailVisible = ref(false)
const categories = ref<any[]>([])
const devices = ref<any[]>([])
const total = ref(0)
const detail = ref<any>({ device: {}, files: [], statusLogs: [] })
const searchForm = reactive({ keyword: '', categoryId: undefined as number | undefined, status: '', current: 1, size: 10 })
const form = reactive<any>({ id: undefined, assetNo: '', deviceName: '', categoryId: undefined, categoryName: '', model: '', manufacturer: '', serialNumber: '', location: '', status: 'RUNNING', lifecycleStage: '使用中', responsiblePerson: '', installDate: '', nextMaintainDate: '', assetValue: 0, runningHours: 0 })

const loadData = async () => {
  loading.value = true
  try {
    const data = await getDevicesApi(searchForm)
    devices.value = data.records
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const loadCategories = async () => {
  categories.value = await getDeviceCategoriesApi()
}

const openCreate = () => {
  Object.assign(form, { id: undefined, assetNo: '', deviceName: '', categoryId: undefined, categoryName: '', model: '', manufacturer: '', serialNumber: '', location: '', status: 'RUNNING', lifecycleStage: '使用中', responsiblePerson: '', installDate: '', nextMaintainDate: '', assetValue: 0, runningHours: 0 })
  dialogVisible.value = true
}

const openEdit = (row: any) => {
  Object.assign(form, row)
  dialogVisible.value = true
}

const openDetail = async (row: any) => {
  detail.value = await getDeviceDetailApi(row.id)
  detailVisible.value = true
}

const submit = async () => {
  const selected = categories.value.find((item) => item.id === form.categoryId)
  form.categoryName = selected?.categoryName || ''
  if (form.id) {
    await updateDeviceApi(form.id, form)
    ElMessage.success('设备档案已更新')
  } else {
    await saveDeviceApi(form)
    ElMessage.success('设备档案已创建')
  }
  dialogVisible.value = false
  loadData()
}

onMounted(async () => {
  await loadCategories()
  await loadData()
})
</script>

<template>
  <div class="page-shell">
    <div class="page-toolbar">
      <div class="page-title">
        <h2>设备台账管理</h2>
        <p>管理设备分类、位置、状态和生命周期信息，支持附件与状态轨迹展示。</p>
      </div>
      <el-button type="primary" @click="openCreate">新增设备</el-button>
    </div>

    <div class="panel-card card-table">
      <el-form :inline="true" :model="searchForm" class="page-toolbar">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="设备编号/设备名称" clearable />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="searchForm.categoryId" clearable placeholder="全部分类" style="width: 180px">
            <el-option v-for="item in categories" :key="item.id" :label="item.categoryName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" clearable placeholder="全部状态" style="width: 160px">
            <el-option label="运行中" value="RUNNING" />
            <el-option label="待维修" value="REPAIRING" />
            <el-option label="停机" value="STOPPED" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
          <el-button @click="Object.assign(searchForm, { keyword: '', categoryId: undefined, status: '', current: 1 }); loadData()">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="devices" v-loading="loading">
        <el-table-column prop="assetNo" label="设备编号" min-width="140" />
        <el-table-column prop="deviceName" label="设备名称" min-width="180" />
        <el-table-column prop="categoryName" label="分类" min-width="120" />
        <el-table-column prop="location" label="设备位置" min-width="160" />
        <el-table-column prop="responsiblePerson" label="负责人" width="120" />
        <el-table-column prop="nextMaintainDate" label="下次保养" min-width="140" />
        <el-table-column label="状态" width="120">
          <template #default="scope">
            <el-tag :type="scope.row.status === 'RUNNING' ? 'success' : scope.row.status === 'REPAIRING' ? 'warning' : 'danger'">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="scope">
            <el-button link type="primary" @click="openDetail(scope.row)">详情</el-button>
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
          @current-change="loadData"
        />
      </div>
    </div>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑设备' : '新增设备'" width="880px">
      <el-form :model="form" label-position="top" class="form-grid">
        <el-form-item label="设备编号"><el-input v-model="form.assetNo" /></el-form-item>
        <el-form-item label="设备名称"><el-input v-model="form.deviceName" /></el-form-item>
        <el-form-item label="设备分类">
          <el-select v-model="form.categoryId">
            <el-option v-for="item in categories" :key="item.id" :label="item.categoryName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status">
            <el-option label="运行中" value="RUNNING" />
            <el-option label="待维修" value="REPAIRING" />
            <el-option label="停机" value="STOPPED" />
          </el-select>
        </el-form-item>
        <el-form-item label="型号"><el-input v-model="form.model" /></el-form-item>
        <el-form-item label="制造商"><el-input v-model="form.manufacturer" /></el-form-item>
        <el-form-item label="序列号"><el-input v-model="form.serialNumber" /></el-form-item>
        <el-form-item label="设备位置"><el-input v-model="form.location" /></el-form-item>
        <el-form-item label="负责人"><el-input v-model="form.responsiblePerson" /></el-form-item>
        <el-form-item label="安装日期"><el-date-picker v-model="form.installDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" /></el-form-item>
        <el-form-item label="下次保养"><el-date-picker v-model="form.nextMaintainDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" /></el-form-item>
        <el-form-item label="资产原值"><el-input-number v-model="form.assetValue" :min="0" style="width: 100%" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit">保存</el-button>
      </template>
    </el-dialog>

    <el-drawer v-model="detailVisible" title="设备详情" size="760px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="设备编号">{{ detail.device?.assetNo }}</el-descriptions-item>
        <el-descriptions-item label="设备名称">{{ detail.device?.deviceName }}</el-descriptions-item>
        <el-descriptions-item label="设备分类">{{ detail.device?.categoryName }}</el-descriptions-item>
        <el-descriptions-item label="型号">{{ detail.device?.model }}</el-descriptions-item>
        <el-descriptions-item label="制造商">{{ detail.device?.manufacturer }}</el-descriptions-item>
        <el-descriptions-item label="位置">{{ detail.device?.location }}</el-descriptions-item>
      </el-descriptions>
      <h3>附件信息</h3>
      <el-table :data="detail.files || []" size="small">
        <el-table-column prop="fileName" label="文件名" />
        <el-table-column prop="fileType" label="类型" width="180" />
        <el-table-column prop="fileUrl" label="访问地址" show-overflow-tooltip />
      </el-table>
      <h3 style="margin-top: 20px">状态轨迹</h3>
      <el-timeline>
        <el-timeline-item v-for="item in detail.statusLogs || []" :key="item.id" :timestamp="item.occurTime">
          {{ item.fromStatus || '初始状态' }} → {{ item.toStatus }} ｜ {{ item.reason }} ｜ {{ item.operator }}
        </el-timeline-item>
      </el-timeline>
    </el-drawer>
  </div>
</template>

