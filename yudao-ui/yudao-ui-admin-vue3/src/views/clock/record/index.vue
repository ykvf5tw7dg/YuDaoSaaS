<template>
  <PageShell title="打卡记录">
    <template #actions>
      <el-button type="primary" @click="handleQuery">查询记录</el-button>
      <el-button @click="handleReset">重置条件</el-button>
      <el-button type="success" @click="message.success(`CSV 导出成功，共 ${tableList.length} 条（mock）`)">导出 CSV</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="关键字"><el-input v-model="queryParams.keyword" clearable class="query-field query-field--md" placeholder="姓名 / 工号 / 卡号" /></el-form-item>
        <el-form-item label="卡号"><el-input v-model="queryParams.cardNo" clearable class="query-field query-field--md" /></el-form-item>
        <el-form-item label="设备名称"><el-input v-model="queryParams.deviceName" clearable class="query-field query-field--md" /></el-form-item>
        <el-form-item label="匹配状态"><el-select v-model="queryParams.matchStatus" clearable class="query-field query-field--sm"><el-option label="已匹配" value="matched" /><el-option label="匹配异常" value="error" /></el-select></el-form-item>
        <el-form-item label="打卡日期"><el-date-picker v-model="queryParams.dateRange" type="daterange" value-format="YYYY-MM-DD" class="query-field query-field--lg" /></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="id" label="ID" width="90" />
      <el-table-column prop="employeeName" label="员工姓名" width="120" />
      <el-table-column prop="attendanceNo" label="工号" width="120" />
      <el-table-column prop="cardNo" label="卡号" width="140" />
      <el-table-column prop="deviceName" label="设备名称" min-width="180" />
      <el-table-column prop="clockTime" label="打卡时间" width="180" />
      <el-table-column label="匹配状态" width="110">
        <template #default="{ row }">
          <el-tag :type="row.matchStatus === 'matched' ? 'success' : 'danger'">
            {{ row.matchStatus === 'matched' ? '已匹配' : '匹配异常' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="errorMessage" label="错误信息" min-width="220" show-overflow-tooltip />
      <el-table-column prop="createTime" label="创建时间" width="180" />
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { employeeOptions, makeTimeRange } from '@/views/phams/mock'

defineOptions({ name: 'PhamsClockRecord' })

type ClockRecord = {
  id: number
  employeeName: string
  attendanceNo: string
  cardNo: string
  deviceName: string
  clockTime: string
  matchStatus: 'matched' | 'error'
  errorMessage: string
  createTime: string
}

const message = useMessage()
const queryParams = reactive({ keyword: '', cardNo: '', deviceName: '', matchStatus: '', dateRange: makeTimeRange(14) as string[] })
const sourceList = ref<ClockRecord[]>([
  { id: 9001, employeeName: employeeOptions[0].name, attendanceNo: employeeOptions[0].attendanceNo, cardNo: 'CARD-1001', deviceName: '东门闸机', clockTime: dayjs().subtract(1, 'day').hour(8).minute(2).format('YYYY-MM-DD HH:mm:ss'), matchStatus: 'matched', errorMessage: '', createTime: dayjs().format('YYYY-MM-DD HH:mm:ss') },
  { id: 9002, employeeName: employeeOptions[1].name, attendanceNo: employeeOptions[1].attendanceNo, cardNo: 'CARD-1002', deviceName: '东门闸机', clockTime: dayjs().subtract(1, 'day').hour(8).minute(26).format('YYYY-MM-DD HH:mm:ss'), matchStatus: 'error', errorMessage: '未匹配到有效班次', createTime: dayjs().format('YYYY-MM-DD HH:mm:ss') },
  { id: 9003, employeeName: employeeOptions[3].name, attendanceNo: employeeOptions[3].attendanceNo, cardNo: 'CARD-2001', deviceName: '办公楼前台机', clockTime: dayjs().format('YYYY-MM-DD HH:mm:ss'), matchStatus: 'matched', errorMessage: '', createTime: dayjs().format('YYYY-MM-DD HH:mm:ss') }
])
const tableList = ref<ClockRecord[]>([])

const handleQuery = () => {
  tableList.value = sourceList.value.filter((item) => {
    const day = item.clockTime.slice(0, 10)
    const [start, end] = queryParams.dateRange || []
    return (!queryParams.keyword || [item.employeeName, item.attendanceNo, item.cardNo].some((field) => field.includes(queryParams.keyword))) &&
      (!queryParams.cardNo || item.cardNo.includes(queryParams.cardNo)) &&
      (!queryParams.deviceName || item.deviceName.includes(queryParams.deviceName)) &&
      (!queryParams.matchStatus || item.matchStatus === queryParams.matchStatus) &&
      (!start || day >= start) &&
      (!end || day <= end)
  })
}

const handleReset = () => {
  queryParams.keyword = ''
  queryParams.cardNo = ''
  queryParams.deviceName = ''
  queryParams.matchStatus = ''
  queryParams.dateRange = makeTimeRange(14) as string[]
  handleQuery()
}

onMounted(() => handleQuery())
</script>

<style scoped>
.query-form { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 220px; }
.query-field--sm { width: 150px; }
.query-field--lg { width: 300px; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
