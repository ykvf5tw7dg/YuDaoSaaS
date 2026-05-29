<template>
  <PageShell title="日考勤结果">
    <template #actions>
      <el-button type="primary" @click="message.success(`已加载 ${tableList.length} 条日考勤结果（mock）`)">查询</el-button>
      <el-button @click="message.success(`已导出 ${tableList.length} 条日考勤结果（mock）`)">导出 Excel</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="90px" class="query-form">
        <el-form-item label="考勤归属地"><el-select v-model="queryParams.location" class="query-field query-field--md"><el-option v-for="item in attendancePlaces" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="日期范围"><el-date-picker v-model="queryParams.dateRange" type="daterange" value-format="YYYY-MM-DD" class="query-field query-field--lg" /></el-form-item>
        <el-form-item label="员工"><el-input v-model="queryParams.keyword" clearable class="query-field query-field--md" placeholder="姓名 / 考勤号" /></el-form-item>
        <el-form-item label="状态"><el-select v-model="queryParams.status" class="query-field query-field--sm"><el-option label="全部状态" value="全部状态" /><el-option label="正常" value="正常" /><el-option label="异常" value="异常" /><el-option label="请假" value="请假" /><el-option label="出差公出" value="出差公出" /></el-select></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <div class="workspace">
      <aside class="tree-panel">
        <div class="panel-title">组织架构</div>
        <el-tree :data="orgTreeMock" node-key="orgId" :props="{ label: 'orgName', children: 'children' }" default-expand-all @node-click="handleOrgClick" />
      </aside>
      <div class="table-panel">
        <el-table :data="tableList" class="content-table">
          <el-table-column prop="employeeName" label="员工姓名" width="120"><template #default="{ row }"><el-button link type="primary" @click="openDetail(row)">{{ row.employeeName }}</el-button></template></el-table-column>
          <el-table-column prop="attendanceNo" label="考勤号" width="120" />
          <el-table-column prop="workDate" label="日期" width="150" />
          <el-table-column prop="shiftName" label="排班" width="150" />
          <el-table-column prop="checkInTime" label="上班打卡" width="120" />
          <el-table-column prop="checkOutTime" label="下班打卡" width="120" />
          <el-table-column prop="leaveHours" label="请假(h)" width="100" />
          <el-table-column prop="tripHours" label="出差(h)" width="100" />
          <el-table-column prop="weekdayOtHours" label="工作日加班(h)" width="120" />
          <el-table-column prop="restOtHours" label="休息日加班(h)" width="120" />
          <el-table-column prop="holidayOtHours" label="节假日加班(h)" width="120" />
          <el-table-column prop="totalOtHours" label="加班(h)" width="100" />
          <el-table-column prop="exceptionTips" label="异常提示" min-width="180" />
          <el-table-column label="状态" width="100"><template #default="{ row }"><el-tag :type="row.status === '正常' ? 'success' : 'danger'">{{ row.status }}</el-tag></template></el-table-column>
        </el-table>
      </div>
    </div>
  </ContentWrap>
  <Dialog v-model="detailVisible" title="考勤明细复核" width="900px">
    <el-descriptions :column="3" border>
      <el-descriptions-item label="员工">{{ activeRow?.employeeName }}</el-descriptions-item>
      <el-descriptions-item label="考勤号">{{ activeRow?.attendanceNo }}</el-descriptions-item>
      <el-descriptions-item label="状态">{{ activeRow?.status }}</el-descriptions-item>
    </el-descriptions>
    <el-alert class="mt-16px" type="info" :closable="false" :title="activeRow?.exceptionTips || '当日无异常提醒'" />
  </Dialog>
</template>

<script setup lang="ts">
import PageShell from '@/components/PageShell/index.vue'
import { attendancePlaces, makeTimeRange, orgTreeMock } from '@/views/phams/mock'

defineOptions({ name: 'PhamsDailyResult' })

type Row = {
  id: number
  orgId: number
  location: string
  employeeName: string
  attendanceNo: string
  workDate: string
  shiftName: string
  checkInTime: string
  checkOutTime: string
  leaveHours: number
  tripHours: number
  weekdayOtHours: number
  restOtHours: number
  holidayOtHours: number
  totalOtHours: number
  exceptionTips: string
  status: string
}

const queryParams = reactive({ location: '全部归属地', dateRange: makeTimeRange(7) as string[], keyword: '', status: '全部状态' })
const selectedOrgId = ref<number>()
const detailVisible = ref(false)
const activeRow = ref<Row>()
const sourceList = ref<Row[]>([
  { id: 1, orgId: 111, location: '股份上饶', employeeName: '张敏', attendanceNo: '1001', workDate: '2026-05-26 星期二', shiftName: '白班 A 08:00-17:30', checkInTime: '08:03', checkOutTime: '17:34', leaveHours: 0, tripHours: 0, weekdayOtHours: 0.5, restOtHours: 0, holidayOtHours: 0, totalOtHours: 0.5, exceptionTips: '迟到 3 分钟', status: '异常' },
  { id: 2, orgId: 121, location: '科技上饶', employeeName: '王悦', attendanceNo: '2001', workDate: '2026-05-26 星期二', shiftName: '弹性班 FLEX', checkInTime: '09:02', checkOutTime: '18:11', leaveHours: 0, tripHours: 4, weekdayOtHours: 0, restOtHours: 0, holidayOtHours: 0, totalOtHours: 0, exceptionTips: '', status: '正常' }
])
const tableList = computed(() => sourceList.value.filter((item) => {
  const day = item.workDate.slice(0, 10)
  const [start, end] = queryParams.dateRange || []
  return (queryParams.location === '全部归属地' || item.location === queryParams.location) &&
    (!selectedOrgId.value || item.orgId === selectedOrgId.value) &&
    (!queryParams.keyword || [item.employeeName, item.attendanceNo].some((field) => field.includes(queryParams.keyword))) &&
    (queryParams.status === '全部状态' || item.status === queryParams.status || (queryParams.status === '出差公出' && item.tripHours > 0) || (queryParams.status === '请假' && item.leaveHours > 0)) &&
    (!start || day >= start) &&
    (!end || day <= end)
}))

const handleOrgClick = (row: { orgId: number }) => { selectedOrgId.value = row.orgId }
const openDetail = (row: Row) => { activeRow.value = row; detailVisible.value = true }
</script>

<style scoped>
.query-form { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 220px; }
.query-field--sm { width: 160px; }
.query-field--lg { width: 300px; }
.workspace { display: flex; gap: 16px; min-height: 680px; }
.tree-panel { width: 280px; border: 1px solid #e6edf5; border-radius: 4px; background: #fff; padding: 16px; }
.table-panel { flex: 1; min-width: 0; }
.panel-title { font-weight: 700; margin-bottom: 12px; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
@media (max-width: 992px) { .workspace { flex-direction: column; } .tree-panel { width: 100%; } }
</style>
