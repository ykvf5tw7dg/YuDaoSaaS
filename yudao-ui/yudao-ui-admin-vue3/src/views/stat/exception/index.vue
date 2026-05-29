<template>
  <PageShell title="考勤异常记录">
    <template #actions>
      <el-button type="primary" @click="message.success(`已加载 ${tableList.length} 条异常记录（mock）`)">查询</el-button>
      <el-button @click="handleReset">重置</el-button>
      <el-button type="success" @click="message.success('异常记录已导出（mock）')">导出</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="年份"><el-select v-model="queryParams.year" class="query-field query-field--sm"><el-option v-for="item in yearOptions" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="月份"><el-select v-model="queryParams.month" class="query-field query-field--sm"><el-option v-for="item in monthOptions" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="异常类型"><el-select v-model="queryParams.exceptionType" class="query-field query-field--sm"><el-option v-for="item in exceptionTypes" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="处理状态"><el-select v-model="queryParams.processStatus" class="query-field query-field--sm"><el-option v-for="item in processStatuses" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="员工"><el-input v-model="queryParams.keyword" clearable class="query-field query-field--md" placeholder="姓名 / 工号" /></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <div class="summary-cards">
      <div class="summary-card"><div class="label">总异常数</div><div class="value">{{ tableList.length }}</div></div>
      <div class="summary-card"><div class="label">未处理</div><div class="value danger">{{ pendingCount }}</div></div>
      <div class="summary-card"><div class="label">迟到</div><div class="value warning">{{ lateCount }}</div></div>
      <div class="summary-card"><div class="label">缺卡</div><div class="value">{{ missingCount }}</div></div>
    </div>
    <el-table :data="tableList" class="content-table">
      <el-table-column type="selection" width="55" />
      <el-table-column prop="attendanceNo" label="考勤工号" width="120" />
      <el-table-column prop="employeeName" label="员工姓名" width="120" />
      <el-table-column prop="deptName" label="所属部门" width="140" />
      <el-table-column prop="exceptionDate" label="异常日期" width="120" />
      <el-table-column prop="shiftRange" label="排班时段" width="170" />
      <el-table-column prop="actualClock" label="实际打卡" width="180" />
      <el-table-column prop="exceptionType" label="异常类型" width="110" />
      <el-table-column prop="duration" label="异常时长" width="100" />
      <el-table-column label="处理状态" width="110">
        <template #default="{ row }"><el-tag :type="row.processStatus === '已处理' ? 'success' : 'warning'">{{ row.processStatus }}</el-tag></template>
      </el-table-column>
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { exceptionTypes, processStatuses } from '@/views/phams/mock'

defineOptions({ name: 'PhamsAttendanceException' })

type Row = {
  attendanceNo: string
  employeeName: string
  deptName: string
  exceptionDate: string
  shiftRange: string
  actualClock: string
  exceptionType: string
  duration: string
  processStatus: string
}

const now = dayjs()
const yearOptions = [now.year() - 1, now.year(), now.year() + 1]
const monthOptions = Array.from({ length: 12 }, (_, index) => `${index + 1}`.padStart(2, '0'))
const queryParams = reactive({ year: now.year(), month: now.format('MM'), exceptionType: '全部', processStatus: '全部', keyword: '' })
const sourceList = ref<Row[]>([
  { attendanceNo: '1001', employeeName: '张敏', deptName: '制造一部', exceptionDate: '2026-05-26', shiftRange: '08:00-17:30', actualClock: '08:03 / 17:34', exceptionType: '迟到', duration: '3 分钟', processStatus: '未处理' },
  { attendanceNo: '2001', employeeName: '王悦', deptName: '研发中心', exceptionDate: '2026-05-26', shiftRange: '09:00-18:00', actualClock: '-- / 18:11', exceptionType: '缺卡', duration: '1 次', processStatus: '已处理' },
  { attendanceNo: '3001', employeeName: '赵宁', deptName: '装配车间', exceptionDate: '2026-05-25', shiftRange: '20:00-06:00', actualClock: '20:10 / 05:40', exceptionType: '早退', duration: '20 分钟', processStatus: '未处理' }
])
const tableList = computed(() => sourceList.value.filter((item) => {
  return item.exceptionDate.startsWith(`${queryParams.year}-${queryParams.month}`) &&
    (queryParams.exceptionType === '全部' || item.exceptionType === queryParams.exceptionType) &&
    (queryParams.processStatus === '全部' || item.processStatus === queryParams.processStatus) &&
    (!queryParams.keyword || [item.employeeName, item.attendanceNo].some((field) => field.includes(queryParams.keyword)))
}))
const pendingCount = computed(() => tableList.value.filter((item) => item.processStatus === '未处理').length)
const lateCount = computed(() => tableList.value.filter((item) => item.exceptionType === '迟到').length)
const missingCount = computed(() => tableList.value.filter((item) => item.exceptionType === '缺卡').length)

const handleReset = () => {
  queryParams.year = now.year()
  queryParams.month = now.format('MM')
  queryParams.exceptionType = '全部'
  queryParams.processStatus = '全部'
  queryParams.keyword = ''
}
</script>

<style scoped>
.query-form,.summary-cards { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 220px; }
.query-field--sm { width: 140px; }
.summary-cards { margin-bottom: 16px; }
.summary-card { min-width: 180px; padding: 16px 18px; border: 1px solid #e6edf5; border-radius: 4px; background: linear-gradient(180deg, #fff, #f8fbfe); }
.label { color: #667085; font-size: 13px; }
.value { margin-top: 6px; font-size: 28px; font-weight: 700; color: #0f172a; }
.value.danger { color: #dc2626; }
.value.warning { color: #d97706; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
