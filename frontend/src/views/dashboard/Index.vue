<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import ChartPanel from '@/components/ChartPanel.vue'
import { overviewApi } from '@/api/dashboard'
import { getNoticesApi } from '@/api/system'

const loading = ref(false)
const overview = ref<any>({ cards: {}, charts: {} })
const notices = ref<any[]>([])

const loadData = async () => {
  loading.value = true
  try {
    overview.value = await overviewApi()
    notices.value = await getNoticesApi()
  } finally {
    loading.value = false
  }
}

const pieOption = computed(() => ({
  tooltip: { trigger: 'item' },
  series: [
    {
      type: 'pie',
      radius: ['44%', '72%'],
      itemStyle: { borderRadius: 12 },
      label: { formatter: '{b}\n{d}%' },
      data: overview.value?.charts?.faultTypeDist || []
    }
  ]
}))

const barOption = computed(() => ({
  tooltip: { trigger: 'axis' },
  xAxis: {
    type: 'category',
    axisLabel: { color: '#597185', interval: 0, rotate: 18 },
    data: (overview.value?.charts?.workOrders || []).map((item: any) => item.label)
  },
  yAxis: { type: 'value', axisLabel: { color: '#597185' } },
  series: [
    {
      type: 'bar',
      barWidth: 22,
      itemStyle: {
        borderRadius: [12, 12, 0, 0],
        color: '#0f7a83'
      },
      data: (overview.value?.charts?.workOrders || []).map((item: any) => item.value)
    }
  ]
}))

onMounted(loadData)
</script>

<template>
  <div v-loading="loading" class="page-shell">
    <div class="page-title">
      <h2>运营驾驶舱</h2>
      <p>聚合设备、工单、巡检、保养和备件的关键指标，便于答辩展示系统价值。</p>
    </div>

    <div class="metric-grid">
      <div class="metric-card panel-card">
        <span>设备总数</span>
        <strong>{{ overview.cards.deviceTotal || 0 }}</strong>
        <small>已建档设备资产</small>
      </div>
      <div class="metric-card panel-card">
        <span>工单总数</span>
        <strong>{{ overview.cards.orderTotal || 0 }}</strong>
        <small>维修工单累计</small>
      </div>
      <div class="metric-card panel-card">
        <span>待闭环工单</span>
        <strong>{{ overview.cards.openOrderCount || 0 }}</strong>
        <small>待处理/待验收</small>
      </div>
      <div class="metric-card panel-card">
        <span>待审批领料</span>
        <strong>{{ overview.cards.sparePending || 0 }}</strong>
        <small>备件申请待审批</small>
      </div>
      <div class="metric-card panel-card">
        <span>巡检完成率</span>
        <strong>{{ overview.cards.inspectRate || 0 }}%</strong>
        <small>巡检任务闭环率</small>
      </div>
      <div class="metric-card panel-card">
        <span>保养完成率</span>
        <strong>{{ overview.cards.pmRate || 0 }}%</strong>
        <small>计划性保养执行率</small>
      </div>
    </div>

    <div class="metric-grid">
      <div class="chart-card panel-card">
        <div class="page-toolbar">
          <div class="page-title">
            <h2>故障类型分布</h2>
            <p>按历史工单近似聚合的类型占比</p>
          </div>
        </div>
        <ChartPanel :option="pieOption" />
      </div>
      <div class="chart-card panel-card">
        <div class="page-toolbar">
          <div class="page-title">
            <h2>工单工时统计</h2>
            <p>最近工单处理工时分布</p>
          </div>
        </div>
        <ChartPanel :option="barOption" />
      </div>
      <div class="chart-card panel-card">
        <div class="page-toolbar">
          <div class="page-title">
            <h2>库存预警</h2>
            <p>低于或接近安全库存的关键备件</p>
          </div>
        </div>
        <el-table :data="overview.charts.stockWarnings || []" height="260">
          <el-table-column label="备件名称">
            <template #default="scope">{{ scope.row.part.partName }}</template>
          </el-table-column>
          <el-table-column label="安全库存">
            <template #default="scope">{{ scope.row.part.safetyStock }}</template>
          </el-table-column>
          <el-table-column label="可用库存">
            <template #default="scope">{{ scope.row.stock.availableQty }}</template>
          </el-table-column>
        </el-table>
      </div>
    </div>

    <div class="panel-card card-table">
      <div class="page-toolbar">
        <div class="page-title">
          <h2>公告中心</h2>
          <p>用于展示通知、制度宣贯和预警提醒</p>
        </div>
      </div>
      <el-timeline>
        <el-timeline-item
          v-for="notice in notices"
          :key="notice.id"
          :timestamp="notice.publishTime || notice.createTime"
          type="primary"
        >
          <strong>{{ notice.title }}</strong>
          <p>{{ notice.content }}</p>
        </el-timeline-item>
      </el-timeline>
    </div>
  </div>
</template>
