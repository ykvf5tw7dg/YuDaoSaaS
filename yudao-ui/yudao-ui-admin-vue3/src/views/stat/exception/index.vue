<template>
  <PageShell
    title="考勤异常记录"
    :pinned="pageHeadPinned"
    :sticky-offset="pageHeadStickyOffset"
    :query-collapsed="queryCollapsed"
    @update:pinned="pageHeadPinned = $event"
    ><template #actions
      ><el-button @click="queryCollapsed = !queryCollapsed"
        ><Icon
          :icon="queryCollapsed ? 'ep:arrow-down-bold' : 'ep:arrow-up-bold'"
          class="mr-5px"
        />{{ queryCollapsed ? '展开筛选' : '收起筛选' }}</el-button
      ><el-button @click="refreshTable"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button
      ><el-button @click="handleReset"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button
      ><el-button
        v-hasPermi="['phams:attendance-exception:export']"
        type="success"
        @click="message.success('异常记录已导出（mock）')"
        >导出</el-button
      ></template
    ><template #query
      ><el-form :inline="true" label-width="84px" class="query-form"
        ><el-form-item label="年份"
          ><el-select v-model="queryParams.year" class="query-field--sm"
            ><el-option
              v-for="item in yearOptions"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item
        ><el-form-item label="月份"
          ><el-select v-model="queryParams.month" class="query-field--sm"
            ><el-option
              v-for="item in monthOptions"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item
        ><el-form-item label="异常类型"
          ><el-select v-model="queryParams.exceptionType" class="query-field--sm"
            ><el-option
              v-for="item in exceptionTypes"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item
        ><el-form-item label="处理状态"
          ><el-select v-model="queryParams.processStatus" class="query-field--sm"
            ><el-option
              v-for="item in processStatuses"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item
        ><el-form-item label="员工"
          ><el-input
            v-model="queryParams.keyword"
            clearable
            class="query-field--md"
            placeholder="姓名 / 工号"
            @keyup.enter="refreshTable" /></el-form-item></el-form></template></PageShell
  ><ContentWrap
    ><div class="page-card-panel"
      ><div class="table-toolbar"
        ><div class="table-toolbar__left"><div class="table-toolbar__title">异常记录列表</div></div
        ><div class="table-toolbar__right"
          ><el-tag effect="light" type="warning">未处理 {{ pendingCount }} 条</el-tag></div
        ></div
      ><div class="page-table-body"
        ><el-table :data="pagedTableList" class="phams-table page-table" height="100%"
          ><el-table-column type="selection" width="55" /><el-table-column
            prop="attendanceNo"
            label="考勤工号"
            width="120"
          /><el-table-column prop="employeeName" label="员工姓名" width="120" /><el-table-column
            prop="deptName"
            label="所属部门"
            width="140"
          /><el-table-column prop="exceptionDate" label="异常日期" width="120" /><el-table-column
            prop="shiftRange"
            label="排班时段"
            width="170"
          /><el-table-column prop="actualClock" label="实际打卡" width="180" /><el-table-column
            prop="exceptionType"
            label="异常类型"
            width="110"
          /><el-table-column prop="duration" label="异常时长" width="100" /><el-table-column
            label="处理状态"
            width="110"
            ><template #default="{ row }"
              ><el-tag :type="row.processStatus === '已处理' ? 'success' : 'warning'">{{
                row.processStatus
              }}</el-tag></template
            ></el-table-column
          ></el-table
        ></div
      ><div class="pagination-wrap"
        ><Pagination
          :total="tableList.length"
          v-model:page="pageNo"
          v-model:limit="pageSize"
          @pagination="handlePagination" /></div></div
  ></ContentWrap>
</template>
<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { exceptionTypes, processStatuses } from '@/views/phams/mock'
import '@/views/phams/phams-page.css'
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
const message = useMessage()
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const now = dayjs()
const yearOptions = [now.year() - 1, now.year(), now.year() + 1]
const monthOptions = Array.from({ length: 12 }, (_, index) => `${index + 1}`.padStart(2, '0'))
const queryParams = reactive({
  year: now.year(),
  month: now.format('MM'),
  exceptionType: '全部',
  processStatus: '全部',
  keyword: ''
})
const sourceList = ref<Row[]>([
  {
    attendanceNo: '1001',
    employeeName: '张敏',
    deptName: '制造一部',
    exceptionDate: '2026-05-26',
    shiftRange: '08:00-17:30',
    actualClock: '08:03 / 17:34',
    exceptionType: '迟到',
    duration: '3 分钟',
    processStatus: '未处理'
  },
  {
    attendanceNo: '2001',
    employeeName: '王悦',
    deptName: '研发中心',
    exceptionDate: '2026-05-26',
    shiftRange: '09:00-18:00',
    actualClock: '-- / 18:11',
    exceptionType: '缺卡',
    duration: '1 次',
    processStatus: '已处理'
  },
  {
    attendanceNo: '3001',
    employeeName: '赵宁',
    deptName: '装配车间',
    exceptionDate: '2026-05-25',
    shiftRange: '20:00-06:00',
    actualClock: '20:10 / 05:40',
    exceptionType: '早退',
    duration: '20 分钟',
    processStatus: '未处理'
  }
])
const tableList = ref<Row[]>([])
const pagedTableList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
const pendingCount = computed(
  () => tableList.value.filter((item) => item.processStatus === '未处理').length
)
const refreshTable = () => {
  pageNo.value = 1
  tableList.value = sourceList.value.filter(
    (item) =>
      item.exceptionDate.startsWith(`${queryParams.year}-${queryParams.month}`) &&
      (queryParams.exceptionType === '全部' || item.exceptionType === queryParams.exceptionType) &&
      (queryParams.processStatus === '全部' || item.processStatus === queryParams.processStatus) &&
      (!queryParams.keyword ||
        [item.employeeName, item.attendanceNo].some((field) => field.includes(queryParams.keyword)))
  )
}
const handleReset = () => {
  queryParams.year = now.year()
  queryParams.month = now.format('MM')
  queryParams.exceptionType = '全部'
  queryParams.processStatus = '全部'
  queryParams.keyword = ''
  refreshTable()
}
const handlePagination = () => undefined
onMounted(() => refreshTable())
</script>
