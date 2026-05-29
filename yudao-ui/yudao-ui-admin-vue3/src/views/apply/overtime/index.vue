<template>
  <PageShell title="加班申请">
    <template #actions>
      <el-button type="primary" @click="handleQuery">查询</el-button>
      <el-button @click="handleReset">重置</el-button>
      <el-button type="success" @click="message.success('已同步企微加班数据（mock）')">同步企微数据</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="考勤号"><el-input v-model="queryParams.attendanceNo" clearable class="query-field query-field--md" /></el-form-item>
        <el-form-item label="加班类型"><el-select v-model="queryParams.type" class="query-field query-field--sm"><el-option v-for="item in overtimeTypes" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="审批状态"><el-select v-model="queryParams.status" class="query-field query-field--sm"><el-option v-for="item in approvalStatuses" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="加班日期"><el-date-picker v-model="queryParams.dateRange" type="daterange" value-format="YYYY-MM-DD" class="query-field query-field--lg" /></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="id" label="ID" width="100" />
      <el-table-column prop="processNo" label="外部流程号" min-width="180" />
      <el-table-column prop="company" label="公司" width="120" />
      <el-table-column prop="employeeName" label="员工姓名" width="120" />
      <el-table-column prop="attendanceNo" label="工号" width="120" />
      <el-table-column prop="type" label="加班类型" width="130" />
      <el-table-column prop="startTime" label="开始时间" width="170" />
      <el-table-column prop="endTime" label="结束时间" width="170" />
      <el-table-column prop="hours" label="时长(h)" width="100" />
      <el-table-column prop="days" label="天数" width="100" />
      <el-table-column prop="status" label="审批状态" width="110" />
      <el-table-column prop="reason" label="事由" min-width="220" show-overflow-tooltip />
      <el-table-column prop="approvalComment" label="审批意见" min-width="180" show-overflow-tooltip />
      <el-table-column prop="approvalTime" label="审批完成时间" width="180" />
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { approvalStatuses, overtimeTypes, makeTimeRange } from '@/views/phams/mock'

defineOptions({ name: 'PhamsOvertimeApply' })

type OvertimeRow = {
  id: number
  processNo: string
  company: string
  employeeName: string
  attendanceNo: string
  type: string
  startTime: string
  endTime: string
  hours: number
  days: number
  status: string
  reason: string
  approvalComment: string
  approvalTime: string
}

const message = useMessage()
const queryParams = reactive({ attendanceNo: '', type: '全部', status: '全部', dateRange: makeTimeRange(30) as string[] })
const sourceList = ref<OvertimeRow[]>([
  { id: 8001, processNo: 'JB-202605-0001', company: '股份上饶', employeeName: '李浩', attendanceNo: '1002', type: '公休日加班', startTime: dayjs().subtract(3, 'day').hour(9).format('YYYY-MM-DD HH:mm'), endTime: dayjs().subtract(3, 'day').hour(18).format('YYYY-MM-DD HH:mm'), hours: 8, days: 1, status: '已通过', reason: '月末赶工', approvalComment: '同意加班', approvalTime: dayjs().subtract(2, 'day').format('YYYY-MM-DD HH:mm') },
  { id: 8002, processNo: 'JB-202605-0002', company: '苏州协益', employeeName: '赵宁', attendanceNo: '3001', type: '项目加班', startTime: dayjs().subtract(1, 'day').hour(19).format('YYYY-MM-DD HH:mm'), endTime: dayjs().subtract(1, 'day').hour(22).format('YYYY-MM-DD HH:mm'), hours: 3, days: 0, status: '审批中', reason: '设备导入测试', approvalComment: '', approvalTime: '' }
])
const tableList = ref<OvertimeRow[]>([])

const handleQuery = () => {
  tableList.value = sourceList.value.filter((item) => {
    const [start, end] = queryParams.dateRange || []
    const day = item.startTime.slice(0, 10)
    return (!queryParams.attendanceNo || item.attendanceNo.includes(queryParams.attendanceNo)) &&
      (queryParams.type === '全部' || item.type === queryParams.type) &&
      (queryParams.status === '全部' || item.status === queryParams.status) &&
      (!start || day >= start) &&
      (!end || day <= end)
  })
}

const handleReset = () => {
  queryParams.attendanceNo = ''
  queryParams.type = '全部'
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
