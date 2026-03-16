<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { applySpareApi, approveSpareApplyApi, getSpareAppliesApi, getSpareCategoriesApi, getSparePartsApi, getSpareWarningsApi, saveSparePartApi, stockInApi } from '@/api/spare'
import { useUserStore } from '@/store/user'

const userStore = useUserStore()
const activeTab = ref('parts')
const loading = ref(false)
const categories = ref<any[]>([])
const parts = ref<any[]>([])
const applies = ref<any[]>([])
const warnings = ref<any[]>([])
const total = ref(0)
const searchForm = reactive({ keyword: '', categoryId: undefined as number | undefined, current: 1, size: 10 })
const partVisible = ref(false)
const stockVisible = ref(false)
const applyVisible = ref(false)
const partForm = reactive<any>({ partNo: '', partName: '', categoryId: undefined, categoryName: '', model: '', unit: '个', safetyStock: 1, shelfLocation: '', supplier: '', price: 0, status: 1 })
const stockForm = reactive<any>({ partId: undefined, qty: 1, supplier: '', batchNo: '', operator: userStore.profile.nickname || '仓库管理员吴倩' })
const applyForm = reactive<any>({ partId: undefined, partName: '', qty: 1, applicantName: '维修工程师张工', applyDept: '维修工程部', orderId: 1, reason: '' })

const loadData = async () => {
  loading.value = true
  try {
    const [categoryData, partData, applyData, warningData] = await Promise.all([
      getSpareCategoriesApi(),
      getSparePartsApi(searchForm),
      getSpareAppliesApi(),
      getSpareWarningsApi()
    ])
    categories.value = categoryData
    parts.value = partData.records
    total.value = partData.total
    applies.value = applyData
    warnings.value = warningData
  } finally {
    loading.value = false
  }
}

const savePart = async () => {
  const category = categories.value.find((item) => item.id === partForm.categoryId)
  partForm.categoryName = category?.categoryName || ''
  await saveSparePartApi(partForm)
  ElMessage.success('备件档案已创建')
  partVisible.value = false
  loadData()
}

const stockIn = async () => {
  await stockInApi(stockForm)
  ElMessage.success('备件入库成功')
  stockVisible.value = false
  loadData()
}

const applyPart = async () => {
  const row = parts.value.find((item) => item.part.id === applyForm.partId)
  applyForm.partName = row?.part?.partName || ''
  await applySpareApi(applyForm)
  ElMessage.success('领料申请已提交')
  applyVisible.value = false
  loadData()
}

const approve = async (id: number) => {
  await approveSpareApplyApi(id, userStore.profile.nickname || '仓库管理员吴倩')
  ElMessage.success('申请已审批出库')
  loadData()
}

onMounted(loadData)
</script>

<template>
  <div class="page-shell">
    <div class="page-toolbar">
      <div class="page-title">
        <h2>备件库存管理</h2>
        <p>支持备件档案、入库、领用申请、审批出库与库存预警。</p>
      </div>
      <div style="display: flex; gap: 12px">
        <el-button @click="partVisible = true">新增备件</el-button>
        <el-button @click="stockVisible = true">备件入库</el-button>
        <el-button type="primary" @click="applyVisible = true">发起领料</el-button>
      </div>
    </div>

    <div class="panel-card card-table">
      <el-tabs v-model="activeTab">
        <el-tab-pane label="备件档案" name="parts">
          <el-form :inline="true" :model="searchForm" class="page-toolbar">
            <el-form-item label="关键词"><el-input v-model="searchForm.keyword" placeholder="编号/名称" /></el-form-item>
            <el-form-item label="分类">
              <el-select v-model="searchForm.categoryId" clearable style="width: 180px">
                <el-option v-for="item in categories" :key="item.id" :label="item.categoryName" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item><el-button type="primary" @click="loadData">查询</el-button></el-form-item>
          </el-form>
          <el-table :data="parts" v-loading="loading">
            <el-table-column label="备件编号" min-width="120"><template #default="scope">{{ scope.row.part.partNo }}</template></el-table-column>
            <el-table-column label="备件名称" min-width="160"><template #default="scope">{{ scope.row.part.partName }}</template></el-table-column>
            <el-table-column label="分类" width="120"><template #default="scope">{{ scope.row.part.categoryName }}</template></el-table-column>
            <el-table-column label="库存" width="100"><template #default="scope">{{ scope.row.stock.availableQty }}</template></el-table-column>
            <el-table-column label="安全库存" width="120"><template #default="scope">{{ scope.row.part.safetyStock }}</template></el-table-column>
            <el-table-column label="货位" width="120"><template #default="scope">{{ scope.row.part.shelfLocation }}</template></el-table-column>
            <el-table-column label="供应商" min-width="160"><template #default="scope">{{ scope.row.part.supplier }}</template></el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="领料申请" name="apply">
          <el-table :data="applies">
            <el-table-column prop="applyNo" label="申请单号" min-width="160" />
            <el-table-column prop="partName" label="备件名称" min-width="160" />
            <el-table-column prop="qty" label="数量" width="100" />
            <el-table-column prop="applicantName" label="申请人" width="120" />
            <el-table-column prop="status" label="状态" width="120" />
            <el-table-column prop="reason" label="申请原因" min-width="220" />
            <el-table-column label="操作" width="120">
              <template #default="scope">
                <el-button v-if="scope.row.status === 'PENDING'" link type="primary" @click="approve(scope.row.id)">审批</el-button>
                <span v-else>已处理</span>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="库存预警" name="warning">
          <el-alert title="以下备件可用库存低于或接近安全库存" type="warning" show-icon :closable="false" />
          <el-table :data="warnings" style="margin-top: 16px">
            <el-table-column label="备件名称"><template #default="scope">{{ scope.row.part.partName }}</template></el-table-column>
            <el-table-column label="安全库存"><template #default="scope">{{ scope.row.part.safetyStock }}</template></el-table-column>
            <el-table-column label="可用库存"><template #default="scope">{{ scope.row.stock.availableQty }}</template></el-table-column>
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </div>

    <el-dialog v-model="partVisible" title="新增备件档案" width="760px">
      <el-form :model="partForm" label-position="top" class="form-grid">
        <el-form-item label="备件编号"><el-input v-model="partForm.partNo" /></el-form-item>
        <el-form-item label="备件名称"><el-input v-model="partForm.partName" /></el-form-item>
        <el-form-item label="备件分类">
          <el-select v-model="partForm.categoryId">
            <el-option v-for="item in categories" :key="item.id" :label="item.categoryName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="型号"><el-input v-model="partForm.model" /></el-form-item>
        <el-form-item label="安全库存"><el-input-number v-model="partForm.safetyStock" :min="1" style="width: 100%" /></el-form-item>
        <el-form-item label="货位"><el-input v-model="partForm.shelfLocation" /></el-form-item>
        <el-form-item label="供应商"><el-input v-model="partForm.supplier" /></el-form-item>
        <el-form-item label="单价"><el-input-number v-model="partForm.price" :min="0" style="width: 100%" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="partVisible = false">取消</el-button>
        <el-button type="primary" @click="savePart">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="stockVisible" title="备件入库" width="640px">
      <el-form :model="stockForm" label-position="top">
        <el-form-item label="备件">
          <el-select v-model="stockForm.partId" style="width: 100%">
            <el-option v-for="item in parts" :key="item.part.id" :label="item.part.partName" :value="item.part.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="入库数量"><el-input-number v-model="stockForm.qty" :min="1" style="width: 100%" /></el-form-item>
        <el-form-item label="供应商"><el-input v-model="stockForm.supplier" /></el-form-item>
        <el-form-item label="批次号"><el-input v-model="stockForm.batchNo" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="stockVisible = false">取消</el-button>
        <el-button type="primary" @click="stockIn">确认入库</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="applyVisible" title="发起领料申请" width="640px">
      <el-form :model="applyForm" label-position="top">
        <el-form-item label="备件">
          <el-select v-model="applyForm.partId" style="width: 100%">
            <el-option v-for="item in parts" :key="item.part.id" :label="item.part.partName" :value="item.part.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="申请数量"><el-input-number v-model="applyForm.qty" :min="1" style="width: 100%" /></el-form-item>
        <el-form-item label="维修工单 ID"><el-input-number v-model="applyForm.orderId" :min="1" style="width: 100%" /></el-form-item>
        <el-form-item label="申请原因"><el-input v-model="applyForm.reason" type="textarea" :rows="4" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="applyVisible = false">取消</el-button>
        <el-button type="primary" @click="applyPart">提交申请</el-button>
      </template>
    </el-dialog>
  </div>
</template>
