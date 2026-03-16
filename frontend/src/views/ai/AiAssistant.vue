<script setup lang="ts">
import { reactive, ref } from 'vue'
import { aiKbSearchApi, generateSummaryApi, recommendSimilarOrdersApi, recommendStepsApi } from '@/api/ai'

const similarForm = reactive({ keyword: '', symptom: '', deviceType: '', faultType: '' })
const summaryForm = reactive({ deviceName: '', faultDesc: '', rootCause: '', solution: '', workHours: 1.5 })
const kbKeyword = ref('振动异常')
const similarResult = ref<any>(null)
const stepsResult = ref<any>(null)
const summaryResult = ref<any>('')
const kbResult = ref<any>(null)

const runSimilar = async () => {
  similarResult.value = await recommendSimilarOrdersApi(similarForm)
}

const runSteps = async () => {
  stepsResult.value = await recommendStepsApi(similarForm)
}

const runSummary = async () => {
  const data = await generateSummaryApi(summaryForm)
  summaryResult.value = data.summary
}

const runKb = async () => {
  kbResult.value = await aiKbSearchApi(kbKeyword.value)
}
</script>

<template>
  <div class="page-shell">
    <div class="page-title">
      <h2>AI 辅助诊断与知识检索</h2>
      <p>通过历史工单、故障案例和规则化推荐，展示 AI 辅助运维的应用效果。</p>
    </div>

    <div class="metric-grid">
      <div class="panel-card card-table">
        <div class="page-title">
          <h2>相似工单推荐</h2>
          <p>输入故障现象后，返回相似工单和处置建议。</p>
        </div>
        <el-form :model="similarForm" label-position="top">
          <el-form-item label="关键词/现象"><el-input v-model="similarForm.keyword" placeholder="如：电机温升报警" /></el-form-item>
          <el-form-item label="设备类型"><el-input v-model="similarForm.deviceType" placeholder="如：输送设备" /></el-form-item>
          <el-form-item label="故障类型"><el-input v-model="similarForm.faultType" placeholder="如：电气故障" /></el-form-item>
          <el-button type="primary" @click="runSimilar">推荐相似工单</el-button>
          <div v-if="similarResult" style="margin-top: 16px">
            <el-alert :title="similarResult.advice" type="success" :closable="false" />
            <el-table :data="similarResult.matchedOrders || []" style="margin-top: 12px">
              <el-table-column prop="orderNo" label="工单号" min-width="160" />
              <el-table-column prop="reportTitle" label="标题" min-width="160" />
              <el-table-column prop="solution" label="处理方案" min-width="220" show-overflow-tooltip />
            </el-table>
          </div>
        </el-form>
      </div>

      <div class="panel-card card-table">
        <div class="page-title">
          <h2>处理步骤推荐</h2>
          <p>根据设备类型和故障类型自动整理排查步骤。</p>
        </div>
        <el-form :model="similarForm" label-position="top">
          <el-form-item label="故障现象"><el-input v-model="similarForm.symptom" placeholder="如：振动异常" /></el-form-item>
          <el-button type="primary" @click="runSteps">生成排查步骤</el-button>
        </el-form>
        <el-input v-if="stepsResult" :model-value="stepsResult.steps" type="textarea" :rows="10" readonly style="margin-top: 16px" />
      </div>

      <div class="panel-card card-table">
        <div class="page-title">
          <h2>维修总结生成</h2>
          <p>将工单处理信息自动整理成标准化总结。</p>
        </div>
        <el-form :model="summaryForm" label-position="top">
          <el-form-item label="设备名称"><el-input v-model="summaryForm.deviceName" /></el-form-item>
          <el-form-item label="故障现象"><el-input v-model="summaryForm.faultDesc" type="textarea" :rows="2" /></el-form-item>
          <el-form-item label="根因分析"><el-input v-model="summaryForm.rootCause" type="textarea" :rows="2" /></el-form-item>
          <el-form-item label="处理方案"><el-input v-model="summaryForm.solution" type="textarea" :rows="2" /></el-form-item>
          <el-form-item label="工时"><el-input-number v-model="summaryForm.workHours" :min="0.5" style="width: 100%" /></el-form-item>
          <el-button type="primary" @click="runSummary">生成总结</el-button>
        </el-form>
        <el-input v-if="summaryResult" :model-value="summaryResult" type="textarea" :rows="8" readonly style="margin-top: 16px" />
      </div>
    </div>

    <div class="panel-card card-table">
      <div class="page-toolbar">
        <div class="page-title">
          <h2>知识库智能检索</h2>
          <p>同时检索知识文章和故障案例，辅助维修人员快速定位经验。</p>
        </div>
        <div style="display: flex; gap: 12px">
          <el-input v-model="kbKeyword" placeholder="请输入检索关键词" style="width: 280px" />
          <el-button type="primary" @click="runKb">检索</el-button>
        </div>
      </div>
      <div v-if="kbResult" class="metric-grid" style="margin-top: 10px">
        <div class="panel-card card-table">
          <h3>知识文章</h3>
          <el-table :data="kbResult.articles || []">
            <el-table-column prop="title" label="标题" min-width="180" />
            <el-table-column prop="tags" label="标签" min-width="140" />
          </el-table>
        </div>
        <div class="panel-card card-table">
          <h3>故障案例</h3>
          <el-table :data="kbResult.cases || []">
            <el-table-column prop="caseTitle" label="案例标题" min-width="180" />
            <el-table-column prop="solution" label="处理方案" min-width="220" show-overflow-tooltip />
          </el-table>
        </div>
      </div>
    </div>
  </div>
</template>
