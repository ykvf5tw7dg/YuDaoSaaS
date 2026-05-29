<template>
  <PageShell title="请假申请">
    <template #actions>
      <el-button type="primary" @click="handleQuery">查询</el-button>
      <el-button @click="handleReset">重置</el-button>
      <el-button type="success" @click="message.success('已同步近 30 天企微请假数据（mock）')">同步企微数据</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="考勤号"><el-input v-model="queryParams.attendanceNo" clearable class="query-field query-field--md" /></el-form-item>
        <el-form-item label="假期类型"><el-select v-model="queryParams.leaveType" class="query-field query-field--sm"><el-option v-for="item in leaveTypes" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="审批状态"><el-select v-model="queryParams.status" class="query-field query-field--sm"><el-option v-for="item in approvalStatuses" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="日期范围"><el-date-picker v-model="queryParams.dateRange" type="daterange" value-format="YYYY-MM-DD" class="query-field query-field--lg" /></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="id" label="申请ID" width="110" />
      <el-table-column prop="processNo" label="流程编号" min-width="180" />
      <el-table-column prop="company" label="公司" width="120" />
      <el-table-column prop="employeeName" label="员工姓名" width="120" />
      <el-table-column prop="attendanceNo" label="工号" width="120" />
      <el-table-column prop="leaveType" label="假期类型" width="120" />
      <el-table-column prop="applyTime" label="申请时间" width="170" />
      <el-table-column prop="startTime" label="请假开始" width="170" />
      <el-table-column prop="endTime" label="请假结束" width="170" />
      <el-table-column prop="hours" label="请假时长(h)" width="110" />
      <el-table-column prop="days" label="请假天数" width="100" />
      <el-table-column prop="status" label="审批状态" width="110" />
      <el-table-column prop="reason" label="请假事由" min-width="220" show-overflow-tooltip />
      <el-table-column prop="approvalComment" label="审批意见" min-width="180" show-overflow-tooltip />
      <el-table-column prop="approvalTime" label="审批完成时间" width="180" />
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { approvalStatuses, employeeOptions, leaveTypes, makeTimeRange } from '@/views/phams/mock'

defineOptions({ name: 'PhamsLeaveApply' })

type LeaveRow = {
  id: number
  processNo: string
  company: string
  employeeName: string
  attendanceNo: string
  leaveType: string
  applyTime: string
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
const queryParams = reactive({ attendanceNo: '', leaveType: '全部', status: '全部', dateRange: makeTimeRange(30) as string[] })
const sourceList = ref<LeaveRow[]>([
  { id: 7001, processNo: 'QJ-202605-0001', company: '股份上饶', employeeName: '张敏', attendanceNo: '1001', leaveType: '年假', applyTime: dayjs().subtract(4, 'day').format('YYYY-MM-DD HH:mm'), startTime: dayjs().subtract(1, 'day').hour(9).minute(0).format('YYYY-MM-DD HH:mm'), endTime: dayjs().hour(18).minute(0).format('YYYY-MM-DD HH:mm'), hours: 16, days: 2, status: '已通过', reason: '家庭事务处理', approvalComment: '同意', approvalTime: dayjs().subtract(3, 'day').format('YYYY-MM-DD HH:mm') },
  { id: 7002, processNo: 'QJ-202605-0002', company: '科技上饶', employeeName: '王悦', attendanceNo: '2001', leaveType: '病假', applyTime: dayjs().subtract(2, 'day').format('YYYY-MM-DD HH:mm'), startTime: dayjs().subtract(2, 'day').hour(13).minute(0).format('YYYY-MM-DD HH:mm'), endTime: dayjs().subtract(2, 'day').hour(18).minute(0).format('YYYY-MM-DD HH:mm'), hours: 5, days: 0.5, status: '审批中', reason: '门诊复查', approvalComment: '', approvalTime: '' }
])
const tableList = ref<LeaveRow[]>([])

const handleQuery = () => {
  tableList.value = sourceList.value.filter((item) => {
    const [start, end] = queryParams.dateRange || []
    const day = item.startTime.slice(0, 10)
    return (!queryParams.attendanceNo || item.attendanceNo.includes(queryParams.attendanceNo)) &&
      (queryParams.leaveType === '全部' || item.leaveType === queryParams.leaveType) &&
      (queryParams.status === '全部' || item.status === queryParams.status) &&
      (!start || day >= start) &&
      (!end || day <= end)
  })
}

const handleReset = () => {
  queryParams.attendanceNo = ''
  queryParams.leaveType = '全部'
  queryParams.status = '全部'
  queryParams.dateRange = makeTimeRange(30) as string[]
  handleQuery()
}

onMounted(() => {
  if (!sourceList.value.length) {
    sourceList.value = employeeOptions.map((item, index) => ({
      id: 7100 + index,
      processNo: `QJ-202605-${String(index + 1).padStart(4, '0')}`,
      company: item.company,
      employeeName: item.name,
      attendanceNo: item.attendanceNo,
      leaveType: index % 2 === 0 ? '年假' : '事假',
      applyTime: dayjs().subtract(index + 1, 'day').format('YYYY-MM-DD HH:mm'),
      startTime: dayjs().subtract(index + 1, 'day').hour(9).minute(0).format('YYYY-MM-DD HH:mm'),
      endTime: dayjs().subtract(index + 1, 'day').hour(18).minute(0).format('YYYY-MM-DD HH:mm'),
      hours: 8,
      days: 1,
      status: '已通过',
      reason: 'mock 请假单',
      approvalComment: '同意',
      approvalTime: dayjs().subtract(index, 'day').format('YYYY-MM-DD HH:mm')
    }))
  }
  handleQuery()
})
</script>

<style scoped>
.query-form { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 200px; }
.query-field--sm { width: 150px; }
.query-field--lg { width: 300px; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
