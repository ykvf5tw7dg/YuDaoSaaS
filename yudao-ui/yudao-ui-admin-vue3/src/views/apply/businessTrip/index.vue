<template>
  <PageShell title="出差申请">
    <template #actions>
      <el-button type="primary" @click="handleQuery">查询</el-button>
      <el-button @click="handleReset">重置</el-button>
      <el-button type="success" @click="message.success('已同步 OA 公出数据（mock）')">OA 数据同步</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="考勤号"><el-input v-model="queryParams.attendanceNo" clearable class="query-field query-field--md" /></el-form-item>
        <el-form-item label="审批状态"><el-select v-model="queryParams.status" class="query-field query-field--sm"><el-option v-for="item in approvalStatuses" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="出差日期"><el-date-picker v-model="queryParams.dateRange" type="daterange" value-format="YYYY-MM-DD" class="query-field query-field--lg" /></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="id" label="ID" width="100" />
      <el-table-column prop="processNo" label="OA 流程号" min-width="180" />
      <el-table-column prop="company" label="公司" width="120" />
      <el-table-column prop="employeeName" label="员工姓名" width="120" />
      <el-table-column prop="attendanceNo" label="工号" width="120" />
      <el-table-column prop="startTime" label="出差开始" width="170" />
      <el-table-column prop="endTime" label="出差结束" width="170" />
      <el-table-column prop="hours" label="出差时长(h)" width="110" />
      <el-table-column prop="destination" label="出差地点" width="150" />
      <el-table-column prop="reason" label="出差事由" min-width="220" show-overflow-tooltip />
      <el-table-column prop="status" label="审批状态" width="110" />
      <el-table-column prop="approvalComment" label="审批意见" min-width="180" show-overflow-tooltip />
      <el-table-column prop="approvalTime" label="审批完成时间" width="180" />
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { approvalStatuses, makeTimeRange } from '@/views/phams/mock'

defineOptions({ name: 'PhamsBusinessTripApply' })

type BusinessTripRow = {
  id: number
  processNo: string
  company: string
  employeeName: string
  attendanceNo: string
  startTime: string
  endTime: string
  hours: number
  destination: string
  reason: string
  status: string
  approvalComment: string
  approvalTime: string
}

const message = useMessage()
const queryParams = reactive({ attendanceNo: '', status: '全部', dateRange: makeTimeRange(30) as string[] })
const sourceList = ref<BusinessTripRow[]>([
  { id: 8201, processNo: 'OA-CC-202605-0001', company: '科技上饶', employeeName: '王悦', attendanceNo: '2001', startTime: dayjs().subtract(5, 'day').hour(9).format('YYYY-MM-DD HH:mm'), endTime: dayjs().subtract(4, 'day').hour(18).format('YYYY-MM-DD HH:mm'), hours: 18, destination: '杭州客户现场', reason: '项目验收支持', status: '已通过', approvalComment: '按流程执行', approvalTime: dayjs().subtract(5, 'day').hour(8).format('YYYY-MM-DD HH:mm') },
  { id: 8202, processNo: 'OA-CC-202605-0002', company: '苏州协益', employeeName: '赵宁', attendanceNo: '3001', startTime: dayjs().subtract(1, 'day').hour(10).format('YYYY-MM-DD HH:mm'), endTime: dayjs().hour(18).format('YYYY-MM-DD HH:mm'), hours: 12, destination: '昆山供应商', reason: '设备联调', status: '审批中', approvalComment: '', approvalTime: '' }
])
const tableList = ref<BusinessTripRow[]>([])

const handleQuery = () => {
  tableList.value = sourceList.value.filter((item) => {
    const [start, end] = queryParams.dateRange || []
    const day = item.startTime.slice(0, 10)
    return (!queryParams.attendanceNo || item.attendanceNo.includes(queryParams.attendanceNo)) &&
      (queryParams.status === '全部' || item.status === queryParams.status) &&
      (!start || day >= start) &&
      (!end || day <= end)
  })
}

const handleReset = () => {
  queryParams.attendanceNo = ''
  queryParams.status = '全部'
  queryParams.dateRange = makeTimeRange(30) as string[]
  handleQuery()
}

onMounted(() => handleQuery())
</script>

<style scoped>
.query-form { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 200px; }
.query-field--sm { width: 160px; }
.query-field--lg { width: 300px; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
