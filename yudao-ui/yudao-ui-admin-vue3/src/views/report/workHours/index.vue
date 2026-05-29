<template>
  <PageShell title="工时统计">
    <template #actions>
      <el-button type="primary" @click="message.success('工时统计已刷新（mock）')">刷新统计</el-button>
      <el-button type="success" @click="message.success('工时统计已导出（mock）')">导出报表</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="统计月份"><el-date-picker v-model="month" type="month" value-format="YYYY-MM" class="query-field query-field--md" /></el-form-item>
        <el-form-item label="归属地"><el-select v-model="location" class="query-field query-field--md"><el-option v-for="item in attendancePlaces" :key="item" :label="item" :value="item" /></el-select></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="employeeName" label="员工姓名" width="120" />
      <el-table-column prop="attendanceNo" label="考勤号" width="120" />
      <el-table-column prop="deptName" label="部门" width="140" />
      <el-table-column prop="normalHours" label="正常工时(h)" width="120" />
      <el-table-column prop="weekdayOtHours" label="工作日加班(h)" width="130" />
      <el-table-column prop="restOtHours" label="休息日加班(h)" width="130" />
      <el-table-column prop="holidayOtHours" label="节假日加班(h)" width="130" />
      <el-table-column prop="totalHours" label="总工时(h)" width="110" />
      <el-table-column prop="attendanceRate" label="出勤率" width="100" />
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { attendancePlaces } from '@/views/phams/mock'

defineOptions({ name: 'PhamsWorkHoursReport' })

const message = useMessage()
const month = ref(dayjs().format('YYYY-MM'))
const location = ref('全部归属地')
const tableList = computed(() => [
  { employeeName: '张敏', attendanceNo: '1001', deptName: '制造一部', normalHours: 168, weekdayOtHours: 6, restOtHours: 8, holidayOtHours: 0, totalHours: 182, attendanceRate: '97%' },
  { employeeName: '王悦', attendanceNo: '2001', deptName: '研发中心', normalHours: 160, weekdayOtHours: 4, restOtHours: 0, holidayOtHours: 0, totalHours: 164, attendanceRate: '95%' }
])
</script>

<style scoped>
.query-form { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 220px; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
