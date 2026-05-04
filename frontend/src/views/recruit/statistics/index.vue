<template>
  <ContentWrap>
    <el-form :model="queryParams" inline label-width="80px">
      <el-form-item label="日期范围">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          value-format="YYYY-MM-DD"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          style="width: 240px"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">
          <Icon icon="ep:search" class="mr-5px" /> 查询
        </el-button>
        <el-button @click="resetQuery">
          <Icon icon="ep:refresh" class="mr-5px" /> 重置
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 概览卡片 -->
  <el-row :gutter="16" class="mt-16px">
    <el-col :xs="24" :sm="12" :md="6" v-for="card in overviewCards" :key="card.title">
      <el-card shadow="hover" class="text-center">
        <el-statistic :title="card.title" :value="card.value">
          <template #suffix>{{ card.suffix }}</template>
        </el-statistic>
      </el-card>
    </el-col>
  </el-row>

  <!-- 图表行1: 申请状态 + 学历分布 -->
  <el-row :gutter="16" class="mt-16px">
    <el-col :xs="24" :md="12">
      <el-card shadow="never">
        <template #header><span class="font-bold">申请状态分布</span></template>
        <el-skeleton :loading="chartLoading" animated>
          <Echart :options="statusChartOptions" :height="350" />
        </el-skeleton>
      </el-card>
    </el-col>
    <el-col :xs="24" :md="12">
      <el-card shadow="never">
        <template #header><span class="font-bold">学历分布</span></template>
        <el-skeleton :loading="chartLoading" animated>
          <Echart :options="educationChartOptions" :height="350" />
        </el-skeleton>
      </el-card>
    </el-col>
  </el-row>

  <!-- 图表行2: 专业分布 + 性别分布 -->
  <el-row :gutter="16" class="mt-16px">
    <el-col :xs="24" :md="12">
      <el-card shadow="never">
        <template #header><span class="font-bold">专业分布 (Top 20)</span></template>
        <el-skeleton :loading="chartLoading" animated>
          <Echart :options="majorChartOptions" :height="350" />
        </el-skeleton>
      </el-card>
    </el-col>
    <el-col :xs="24" :md="12">
      <el-card shadow="never">
        <template #header><span class="font-bold">性别分布</span></template>
        <el-skeleton :loading="chartLoading" animated>
          <Echart :options="genderChartOptions" :height="350" />
        </el-skeleton>
      </el-card>
    </el-col>
  </el-row>

  <!-- 申请趋势折线图 -->
  <el-row class="mt-16px">
    <el-col :span="24">
      <el-card shadow="never">
        <template #header><span class="font-bold">申请时间趋势</span></template>
        <el-skeleton :loading="chartLoading" animated>
          <Echart :options="trendChartOptions" :height="300" />
        </el-skeleton>
      </el-card>
    </el-col>
  </el-row>

  <!-- 职位申请统计表格 -->
  <el-card shadow="never" class="mt-16px">
    <template #header>
      <div class="flex justify-between items-center">
        <span class="font-bold">各职位申请统计</span>
        <el-button type="primary" link @click="$router.push('/recruit/statistics/job-applications')">
          查看更多
        </el-button>
      </div>
    </template>
    <el-table :data="jobStatsList" v-loading="tableLoading" stripe>
      <el-table-column align="center" label="职位名称" prop="positionName" min-width="150" />
      <el-table-column align="center" label="公司" prop="companyName" min-width="150" />
      <el-table-column align="center" label="招聘人数" prop="headcount" width="100" />
      <el-table-column align="center" label="申请总数" prop="applicationCount" width="100" sortable />
      <el-table-column align="center" label="待处理" prop="pendingCount" width="90" />
      <el-table-column align="center" label="审核中" prop="reviewingCount" width="90" />
      <el-table-column align="center" label="面试中" prop="interviewCount" width="90" />
      <el-table-column align="center" label="已录用" prop="acceptedCount" width="90" />
      <el-table-column align="center" label="已拒绝" prop="rejectedCount" width="90" />
    </el-table>
  </el-card>

  <!-- 公司统计表格 -->
  <el-card shadow="never" class="mt-16px mb-16px">
    <template #header><span class="font-bold">公司维度统计</span></template>
    <el-table :data="companyStatsList" v-loading="tableLoading" stripe>
      <el-table-column align="center" label="公司名称" prop="companyName" min-width="200" />
      <el-table-column align="center" label="职位数" prop="positionCount" width="100" sortable />
      <el-table-column align="center" label="申请数" prop="applicationCount" width="100" sortable />
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
import { EChartsOption } from 'echarts'
import { StatisticsApi, StatisticsOverviewVO } from '@/api/recruit/statistics'

defineOptions({ name: 'RecruitStatistics' })

const dateRange = ref<[string, string] | []>([])
const queryParams = reactive<{ startDate?: string; endDate?: string; companyId?: number }>({})
const chartLoading = ref(false)
const tableLoading = ref(false)

// 概览数据
const overviewCards = ref<Array<{ title: string; value: number; suffix?: string }>>([])

// 图表配置
const statusChartOptions = reactive<EChartsOption>({
  tooltip: { trigger: 'item' },
  legend: { orient: 'vertical', left: 'left' },
  series: [{ type: 'pie', radius: ['40%', '70%'], data: [], itemStyle: { borderRadius: 8 } }]
})

const educationChartOptions = reactive<EChartsOption>({
  tooltip: { trigger: 'item' },
  legend: { orient: 'vertical', left: 'left' },
  series: [{ type: 'pie', radius: ['40%', '70%'], data: [], itemStyle: { borderRadius: 8 } }]
})

const majorChartOptions = reactive<EChartsOption>({
  tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
  grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
  xAxis: { type: 'value' },
  yAxis: { type: 'category', data: [], axisLabel: { interval: 0 } },
  series: [{ type: 'bar', data: [], itemStyle: { color: '#409EFF' } }]
})

const genderChartOptions = reactive<EChartsOption>({
  tooltip: { trigger: 'item' },
  legend: { orient: 'vertical', left: 'left' },
  series: [{ type: 'pie', radius: ['40%', '70%'], data: [], itemStyle: { borderRadius: 8 } }]
})

const trendChartOptions = reactive<EChartsOption>({
  tooltip: { trigger: 'axis' },
  grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
  xAxis: { type: 'category', data: [], boundaryGap: false },
  yAxis: { type: 'value' },
  series: [{ type: 'line', data: [], smooth: true, itemStyle: { color: '#67C23A' }, areaStyle: { opacity: 0.3 } }]
})

// 表格数据
const jobStatsList = ref<any[]>([])
const companyStatsList = ref<any[]>([])

/** 查询所有数据 */
const loadAll = async () => {
  // 处理日期范围
  if (dateRange.value && dateRange.value.length === 2) {
    queryParams.startDate = dateRange.value[0]
    queryParams.endDate = dateRange.value[1]
  } else {
    queryParams.startDate = undefined
    queryParams.endDate = undefined
  }

  chartLoading.value = true
  tableLoading.value = true

  try {
    await Promise.all([
      loadOverview(),
      loadEducationChart(),
      loadMajorChart(),
      loadGenderChart(),
      loadTrendChart(),
      loadJobStats(),
      loadCompanyStats()
    ])
  } finally {
    chartLoading.value = false
    tableLoading.value = false
  }
}

const loadOverview = async () => {
  const data = await StatisticsApi.getOverview(queryParams)
  overviewCards.value = [
    { title: '简历总数', value: data.totalResumes || 0 },
    { title: '申请总数', value: data.totalApplications || 0 },
    { title: '在招职位', value: data.activeJobs || 0 },
    { title: '公司总数', value: data.totalCompanies || 0 }
  ]

  // 同时更新状态饼图
  const statusMap: Record<string, string> = {
    PENDING: '待处理',
    REVIEWING: '审核中',
    INTERVIEW: '面试中',
    ACCEPTED: '已录用',
    REJECTED: '已拒绝',
    CANCELLED: '已取消'
  }
  const seriesData = [
    { name: statusMap.PENDING, value: data.pendingCount || 0 },
    { name: statusMap.REVIEWING, value: data.reviewingCount || 0 },
    { name: statusMap.INTERVIEW, value: data.interviewCount || 0 },
    { name: statusMap.ACCEPTED, value: data.acceptedCount || 0 },
    { name: statusMap.REJECTED, value: data.rejectedCount || 0 },
    { name: statusMap.CANCELLED, value: data.cancelledCount || 0 }
  ].filter((item) => item.value > 0)

  if (statusChartOptions.series && statusChartOptions.series[0]) {
    ;(statusChartOptions.series[0] as any).data = seriesData
  }
}

const loadEducationChart = async () => {
  const data = await StatisticsApi.getEducationStats(queryParams)
  const seriesData = data.map((item) => ({
    name: item.educationLevel,
    value: item.count
  }))
  if (educationChartOptions.series && educationChartOptions.series[0]) {
    ;(educationChartOptions.series[0] as any).data = seriesData
  }
}

const loadMajorChart = async () => {
  const data = await StatisticsApi.getMajorStats(queryParams)
  const top20 = data.slice(0, 20)
  if (majorChartOptions.yAxis) {
    ;(majorChartOptions.yAxis as any).data = top20.map((item) => item.major).reverse()
  }
  if (majorChartOptions.series && majorChartOptions.series[0]) {
    ;(majorChartOptions.series[0] as any).data = top20.map((item) => item.count).reverse()
  }
}

const loadGenderChart = async () => {
  const data = await StatisticsApi.getGenderStats(queryParams)
  const seriesData = data.map((item) => ({
    name: item.gender,
    value: item.count
  }))
  if (genderChartOptions.series && genderChartOptions.series[0]) {
    ;(genderChartOptions.series[0] as any).data = seriesData
  }
}

const loadTrendChart = async () => {
  const data = await StatisticsApi.getApplicationTrend(queryParams)
  if (trendChartOptions.xAxis) {
    ;(trendChartOptions.xAxis as any).data = data.map((item) => item.date)
  }
  if (trendChartOptions.series && trendChartOptions.series[0]) {
    ;(trendChartOptions.series[0] as any).data = data.map((item) => item.applicationCount)
  }
}

const loadJobStats = async () => {
  const data = await StatisticsApi.getJobApplicationStats(queryParams)
  jobStatsList.value = data
}

const loadCompanyStats = async () => {
  const data = await StatisticsApi.getCompanyStats(queryParams)
  companyStatsList.value = data
}

const handleQuery = () => {
  loadAll()
}

const resetQuery = () => {
  dateRange.value = []
  loadAll()
}

onMounted(() => {
  loadAll()
})
</script>
