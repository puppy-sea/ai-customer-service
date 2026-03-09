<template>
  <div class="dashboard-page">
    <el-row :gutter="16">
      <el-col v-for="card in cards" :key="card.label" :xl="6" :lg="12" :md="12" :sm="24" :xs="24">
        <StatCard
          :label="card.label"
          :value="card.value"
          :sub="card.sub"
          :icon="card.icon"
          :icon-bg="card.iconBg"
        />
      </el-col>
    </el-row>

    <el-row :gutter="16" class="chart-row">
      <el-col :xl="16" :lg="16" :md="24" :sm="24" :xs="24">
        <el-card class="chart-card" shadow="never">
          <template #header>
            <div class="card-header">
              <span>近7天对话趋势</span>
              <el-tag type="primary" effect="plain">模拟数据</el-tag>
            </div>
          </template>
          <div ref="lineRef" class="chart-box" />
        </el-card>
      </el-col>

      <el-col :xl="8" :lg="8" :md="24" :sm="24" :xs="24">
        <el-card class="chart-card" shadow="never">
          <template #header>
            <div class="card-header">
              <span>回复占比</span>
            </div>
          </template>
          <div ref="pieRef" class="chart-box pie" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { computed, nextTick, onBeforeUnmount, onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import { ChatDotRound, DataLine, Service, Trophy } from '@element-plus/icons-vue'

import { getDashboardStatsApi } from '@/api'
import StatCard from '@/components/StatCard.vue'

const stats = ref({
  totalConversations: 0,
  aiReplyCount: 0,
  humanReplyCount: 0,
  satisfactionRate: 0
})

const trendValues = ref([8, 11, 9, 13, 15, 17, 18])
const lineRef = ref()
const pieRef = ref()
let lineChart = null
let pieChart = null

const cards = computed(() => [
  {
    label: '今日对话数',
    value: stats.value.totalConversations,
    sub: '会话总量',
    icon: ChatDotRound,
    iconBg: 'linear-gradient(135deg, #2276ff, #36b3ff)'
  },
  {
    label: 'AI回复数',
    value: stats.value.aiReplyCount,
    sub: '自动回复',
    icon: DataLine,
    iconBg: 'linear-gradient(135deg, #2560f3, #4f85ff)'
  },
  {
    label: '人工回复数',
    value: stats.value.humanReplyCount,
    sub: '人工接待',
    icon: Service,
    iconBg: 'linear-gradient(135deg, #0f9cd8, #4ad5e8)'
  },
  {
    label: '满意度',
    value: `${Number(stats.value.satisfactionRate || 0).toFixed(0)}%`,
    sub: '客户评价',
    icon: Trophy,
    iconBg: 'linear-gradient(135deg, #2f4be6, #438fff)'
  }
])

const xAxisLabels = computed(() => {
  const labels = []
  const now = new Date()
  for (let i = 6; i >= 0; i -= 1) {
    const d = new Date(now)
    d.setDate(now.getDate() - i)
    labels.push(`${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`)
  }
  return labels
})

async function loadStats() {
  const data = await getDashboardStatsApi()
  stats.value = data

  const base = Number(data.totalConversations || 0)
  trendValues.value = Array.from({ length: 7 }, (_, idx) => {
    if (idx === 6) {
      return base
    }
    const randomScale = 0.68 + Math.random() * 0.5
    return Math.max(6, Math.round(base * randomScale))
  })

  await nextTick()
  renderCharts()
}

function renderCharts() {
  if (!lineRef.value || !pieRef.value) {
    return
  }

  if (!lineChart) {
    lineChart = echarts.init(lineRef.value)
  }
  if (!pieChart) {
    pieChart = echarts.init(pieRef.value)
  }

  lineChart.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: {
      type: 'category',
      data: xAxisLabels.value,
      axisLine: { lineStyle: { color: '#91a7cf' } },
      axisLabel: { color: '#6f87b4' }
    },
    yAxis: {
      type: 'value',
      splitLine: { lineStyle: { color: '#e8eef8' } },
      axisLabel: { color: '#6f87b4' }
    },
    grid: { top: 28, left: 42, right: 20, bottom: 24 },
    series: [
      {
        name: '对话数',
        type: 'line',
        smooth: true,
        data: trendValues.value,
        symbol: 'circle',
        symbolSize: 8,
        itemStyle: { color: '#2f7cf7' },
        lineStyle: { width: 4, color: '#2f7cf7' },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(47,124,247,0.35)' },
            { offset: 1, color: 'rgba(47,124,247,0.02)' }
          ])
        }
      }
    ]
  })

  pieChart.setOption({
    tooltip: { trigger: 'item' },
    legend: {
      bottom: 8,
      textStyle: { color: '#6f87b4' }
    },
    series: [
      {
        name: '回复占比',
        type: 'pie',
        radius: ['42%', '70%'],
        center: ['50%', '46%'],
        itemStyle: {
          borderColor: '#fff',
          borderWidth: 3
        },
        label: {
          formatter: '{b}\n{d}%',
          color: '#496491',
          fontSize: 12
        },
        data: [
          { name: 'AI回复', value: Number(stats.value.aiReplyCount || 0), itemStyle: { color: '#2f7cf7' } },
          { name: '人工回复', value: Number(stats.value.humanReplyCount || 0), itemStyle: { color: '#57c4ff' } }
        ]
      }
    ]
  })
}

function handleResize() {
  lineChart?.resize()
  pieChart?.resize()
}

onMounted(async () => {
  await loadStats()
  window.addEventListener('resize', handleResize)
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', handleResize)
  lineChart?.dispose()
  pieChart?.dispose()
})
</script>

<style scoped>
.dashboard-page {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.chart-row {
  margin-top: 2px;
}

.chart-card {
  border: 0;
}

.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-weight: 600;
  color: #1a3a6f;
}

.chart-box {
  width: 100%;
  height: 340px;
}

.chart-box.pie {
  height: 340px;
}

@media (max-width: 992px) {
  .chart-box,
  .chart-box.pie {
    height: 300px;
  }
}
</style>
