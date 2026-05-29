<template>
  <PageShell title="迟到早退分析">
    <template #actions>
      <el-button type="primary" @click="message.success('迟到早退分析已刷新（mock）')">刷新分析</el-button>
      <el-button type="success" @click="message.success('分析报表已导出（mock）')">导出报表</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="统计月份"><el-date-picker v-model="month" type="month" value-format="YYYY-MM" class="query-field query-field--md" /></el-form-item>
        <el-form-item label="归属地"><el-select v-model="location" class="query-field query-field--md"><el-option v-for="item in attendancePlaces" :key="item" :label="item" :value="item" /></el-select></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <div class="summary-cards">
      <div class="summary-card"><div class="label">本月迟到人数</div><div class="value warning">18</div></div>
      <div class="summary-card"><div class="label">本月早退人数</div><div class="value danger">7</div></div>
      <div class="summary-card"><div class="label">平均迟到分钟</div><div class="value">12</div></div>
    </div>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="employeeName" label="员工姓名" width="120" />
      <el-table-column prop="attendanceNo" label="考勤号" width="120" />
      <el-table-column prop="deptName" label="部门" width="140" />
      <el-table-column prop="lateCount" label="迟到次数" width="100" />
      <el-table-column prop="lateMinutes" label="迟到总分钟" width="120" />
      <el-table-column prop="earlyCount" label="早退次数" width="100" />
      <el-table-column prop="earlyMinutes" label="早退总分钟" width="120" />
      <el-table-column prop="topReason" label="主要原因" min-width="180" />
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { attendancePlaces } from '@/views/phams/mock'

defineOptions({ name: 'PhamsLateEarlyAnalysisReport' })

const message = useMessage()
const month = ref(dayjs().format('YYYY-MM'))
const location = ref('全部归属地')
const tableList = computed(() => [
  { employeeName: '张敏', attendanceNo: '1001', deptName: '制造一部', lateCount: 3, lateMinutes: 28, earlyCount: 0, earlyMinutes: 0, topReason: '通勤拥堵' },
  { employeeName: '赵宁', attendanceNo: '3001', deptName: '装配车间', lateCount: 1, lateMinutes: 5, earlyCount: 2, earlyMinutes: 18, topReason: '夜班交接提前离岗' }
])
</script>

<style scoped>
.query-form,.summary-cards { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 220px; }
.summary-cards { margin-bottom: 16px; }
.summary-card { min-width: 180px; padding: 16px 18px; border: 1px solid #e6edf5; border-radius: 4px; background: #fff; }
.label { color: #667085; font-size: 13px; }
.value { margin-top: 6px; font-size: 28px; font-weight: 700; color: #0f172a; }
.value.warning { color: #d97706; }
.value.danger { color: #dc2626; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
