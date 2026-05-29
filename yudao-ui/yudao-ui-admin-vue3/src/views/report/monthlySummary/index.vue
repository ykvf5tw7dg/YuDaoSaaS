<template>
  <PageShell title="月度考勤汇总">
    <template #actions>
      <el-button type="primary" @click="message.success(`报表生成完成，共 ${tableList.length} 人（mock）`)">生成报表</el-button>
      <el-button type="success" @click="message.success('月度汇总已导出（mock）')">导出 Excel</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="年份"><el-select v-model="year" class="query-field query-field--sm"><el-option v-for="item in yearOptions" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="月份"><el-select v-model="month" class="query-field query-field--sm"><el-option v-for="item in monthOptions" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="归属地"><el-select v-model="location" class="query-field query-field--md"><el-option v-for="item in attendancePlaces" :key="item" :label="item" :value="item" /></el-select></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <div class="report-tip">报表生成完成，共 {{ tableList.length }} 人</div>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="company" label="公司" width="120" fixed="left" />
      <el-table-column prop="deptName" label="部门" width="140" fixed="left" />
      <el-table-column prop="attendanceNo" label="考勤号" width="120" fixed="left" />
      <el-table-column prop="employeeName" label="姓名" width="120" fixed="left" />
      <el-table-column v-for="item in dayColumns" :key="item" :label="item" min-width="80">
        <template #default="{ row }">{{ row.dayMap[item] }}</template>
      </el-table-column>
      <el-table-column prop="attendDays" label="出勤天数" width="110" fixed="right" />
      <el-table-column prop="lateCount" label="迟到次数" width="100" fixed="right" />
      <el-table-column prop="earlyCount" label="早退次数" width="100" fixed="right" />
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import { attendancePlaces } from '@/views/phams/mock'
import PageShell from '@/components/PageShell/index.vue'

defineOptions({ name: 'PhamsMonthlySummaryReport' })

const message = useMessage()
const yearOptions = [2025, 2026, 2027]
const monthOptions = Array.from({ length: 12 }, (_, index) => `${index + 1}`.padStart(2, '0'))
const year = ref(2026)
const month = ref('05')
const location = ref('全部归属地')
const dayColumns = computed(() => Array.from({ length: 31 }, (_, index) => `${index + 1}`.padStart(2, '0')))
const tableList = computed(() => [
  { company: '股份上饶', deptName: '制造一部', attendanceNo: '1001', employeeName: '张敏', attendDays: 20.5, lateCount: 1, earlyCount: 0, dayMap: Object.fromEntries(dayColumns.value.map((item, index) => [item, index % 7 === 5 || index % 7 === 6 ? '休' : index === 4 ? '迟' : '出'])) },
  { company: '科技上饶', deptName: '研发中心', attendanceNo: '2001', employeeName: '王悦', attendDays: 21, lateCount: 0, earlyCount: 1, dayMap: Object.fromEntries(dayColumns.value.map((item, index) => [item, index === 9 ? '差' : index % 7 === 5 || index % 7 === 6 ? '休' : '出'])) }
].filter((item) => location.value === '全部归属地' || item.company === location.value))
</script>

<style scoped>
.query-form { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 220px; }
.query-field--sm { width: 140px; }
.report-tip { margin-bottom: 16px; color: #475467; font-size: 14px; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
