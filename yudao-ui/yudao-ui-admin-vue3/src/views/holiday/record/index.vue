<template>
  <PageShell title="假期记录">
    <template #actions>
      <el-button type="primary" @click="message.success(`已加载 ${tableList.length} 条假期记录（mock）`)">查询</el-button>
      <el-button @click="handleReset">重置</el-button>
      <el-button type="success" @click="message.success('假期余额已刷新（mock）')">刷新余额</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="员工"><el-input v-model="queryParams.keyword" clearable class="query-field query-field--md" placeholder="姓名 / 工号" /></el-form-item>
        <el-form-item label="假期类型"><el-select v-model="queryParams.type" class="query-field query-field--sm"><el-option label="全部" value="全部" /><el-option label="年假" value="年假" /><el-option label="病假" value="病假" /><el-option label="事假" value="事假" /></el-select></el-form-item>
        <el-form-item label="统计年度"><el-select v-model="queryParams.year" class="query-field query-field--sm"><el-option v-for="item in yearOptions" :key="item" :label="item" :value="item" /></el-select></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="attendanceNo" label="工号" width="120" />
      <el-table-column prop="employeeName" label="员工姓名" width="120" />
      <el-table-column prop="company" label="公司" width="120" />
      <el-table-column prop="deptName" label="部门" width="140" />
      <el-table-column prop="holidayType" label="假期类型" width="120" />
      <el-table-column prop="grantAmount" label="发放额度" width="120" />
      <el-table-column prop="usedAmount" label="已使用" width="120" />
      <el-table-column prop="remainingAmount" label="剩余额度" width="120" />
      <el-table-column prop="lastUsedTime" label="最近使用时间" width="180" />
      <el-table-column prop="remark" label="备注" min-width="220" />
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'

defineOptions({ name: 'PhamsHolidayRecord' })

type Row = {
  attendanceNo: string
  employeeName: string
  company: string
  deptName: string
  holidayType: string
  grantAmount: number
  usedAmount: number
  remainingAmount: number
  lastUsedTime: string
  remark: string
}

const yearOptions = [2025, 2026, 2027]
const queryParams = reactive({ keyword: '', type: '全部', year: 2026 })
const sourceList = ref<Row[]>([
  { attendanceNo: '1001', employeeName: '张敏', company: '股份上饶', deptName: '制造一部', holidayType: '年假', grantAmount: 10, usedAmount: 2, remainingAmount: 8, lastUsedTime: dayjs().subtract(2, 'day').format('YYYY-MM-DD'), remark: '年度自动发放' },
  { attendanceNo: '2001', employeeName: '王悦', company: '科技上饶', deptName: '研发中心', holidayType: '病假', grantAmount: 999, usedAmount: 8, remainingAmount: 991, lastUsedTime: dayjs().subtract(15, 'day').format('YYYY-MM-DD'), remark: '按记录累计' }
])
const tableList = computed(() => sourceList.value.filter((item) => (!queryParams.keyword || [item.employeeName, item.attendanceNo].some((field) => field.includes(queryParams.keyword))) && (queryParams.type === '全部' || item.holidayType === queryParams.type)))
const handleReset = () => { queryParams.keyword = ''; queryParams.type = '全部'; queryParams.year = 2026 }
</script>

<style scoped>
.query-form { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 220px; }
.query-field--sm { width: 140px; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
