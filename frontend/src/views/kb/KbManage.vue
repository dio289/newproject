<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getKbArticlesApi, getKbCasesApi, getKbTagsApi, saveKbArticleApi, saveKbCaseApi } from '@/api/kb'

const activeTab = ref('articles')
const loading = ref(false)
const articleVisible = ref(false)
const caseVisible = ref(false)
const tags = ref<any[]>([])
const articles = ref<any[]>([])
const cases = ref<any[]>([])
const articleTotal = ref(0)
const caseTotal = ref(0)
const searchForm = reactive({ keyword: '', current: 1, size: 10 })
const articleForm = reactive<any>({ title: '', category: '维修经验', content: '', tags: '', status: 1 })
const caseForm = reactive<any>({ caseTitle: '', deviceType: '', faultSymptom: '', causeAnalysis: '', solution: '', tags: '', status: 1 })

const loadData = async () => {
  loading.value = true
  try {
    const [tagData, articleData, caseData] = await Promise.all([
      getKbTagsApi(),
      getKbArticlesApi(searchForm),
      getKbCasesApi(searchForm)
    ])
    tags.value = tagData
    articles.value = articleData.records
    cases.value = caseData.records
    articleTotal.value = articleData.total
    caseTotal.value = caseData.total
  } finally {
    loading.value = false
  }
}

const saveArticle = async () => {
  await saveKbArticleApi(articleForm)
  ElMessage.success('文章已保存')
  articleVisible.value = false
  loadData()
}

const saveCase = async () => {
  await saveKbCaseApi(caseForm)
  ElMessage.success('案例已保存')
  caseVisible.value = false
  loadData()
}

onMounted(loadData)
</script>

<template>
  <div class="page-shell">
    <div class="page-toolbar">
      <div class="page-title">
        <h2>知识库管理</h2>
        <p>沉淀故障案例与维修经验，为 AI 推荐与经验复用提供数据基础。</p>
      </div>
      <div style="display: flex; gap: 12px">
        <el-button @click="articleVisible = true">新增文章</el-button>
        <el-button type="primary" @click="caseVisible = true">新增案例</el-button>
      </div>
    </div>

    <div class="panel-card card-table">
      <el-form :inline="true" :model="searchForm" class="page-toolbar">
        <el-form-item label="关键词"><el-input v-model="searchForm.keyword" placeholder="标题/症状/内容" clearable /></el-form-item>
        <el-form-item><el-button type="primary" @click="loadData">查询</el-button></el-form-item>
      </el-form>
      <div style="margin-bottom: 16px">
        <el-tag v-for="item in tags" :key="item.id" style="margin-right: 8px">{{ item.tagName }}</el-tag>
      </div>
      <el-tabs v-model="activeTab">
        <el-tab-pane label="知识文章" name="articles">
          <el-table :data="articles" v-loading="loading">
            <el-table-column prop="title" label="标题" min-width="220" />
            <el-table-column prop="category" label="分类" width="120" />
            <el-table-column prop="tags" label="标签" min-width="160" />
            <el-table-column prop="viewCount" label="浏览量" width="100" />
            <el-table-column prop="content" label="内容摘要" min-width="320" show-overflow-tooltip />
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="故障案例" name="cases">
          <el-table :data="cases" v-loading="loading">
            <el-table-column prop="caseTitle" label="案例标题" min-width="220" />
            <el-table-column prop="deviceType" label="设备类型" width="140" />
            <el-table-column prop="faultSymptom" label="故障现象" min-width="220" show-overflow-tooltip />
            <el-table-column prop="solution" label="解决方案" min-width="260" show-overflow-tooltip />
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </div>

    <el-dialog v-model="articleVisible" title="新增知识文章" width="820px">
      <el-form :model="articleForm" label-position="top">
        <el-form-item label="标题"><el-input v-model="articleForm.title" /></el-form-item>
        <el-form-item label="分类"><el-input v-model="articleForm.category" /></el-form-item>
        <el-form-item label="标签"><el-input v-model="articleForm.tags" placeholder="多个标签用逗号分隔" /></el-form-item>
        <el-form-item label="内容"><el-input v-model="articleForm.content" type="textarea" :rows="8" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="articleVisible = false">取消</el-button>
        <el-button type="primary" @click="saveArticle">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="caseVisible" title="新增故障案例" width="820px">
      <el-form :model="caseForm" label-position="top">
        <el-form-item label="案例标题"><el-input v-model="caseForm.caseTitle" /></el-form-item>
        <el-form-item label="设备类型"><el-input v-model="caseForm.deviceType" /></el-form-item>
        <el-form-item label="故障现象"><el-input v-model="caseForm.faultSymptom" type="textarea" :rows="3" /></el-form-item>
        <el-form-item label="原因分析"><el-input v-model="caseForm.causeAnalysis" type="textarea" :rows="3" /></el-form-item>
        <el-form-item label="解决方案"><el-input v-model="caseForm.solution" type="textarea" :rows="4" /></el-form-item>
        <el-form-item label="标签"><el-input v-model="caseForm.tags" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="caseVisible = false">取消</el-button>
        <el-button type="primary" @click="saveCase">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>
