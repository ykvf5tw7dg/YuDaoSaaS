<template>
  <PageShell
    title="加班申请"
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
      ><el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button
      ><el-button @click="handleReset"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button
      ><el-button
        v-hasPermi="['phams:overtime-apply:sync']"
        type="success"
        @click="message.success('已同步企微加班数据（mock）')"
        >同步企微数据</el-button
      ></template
    ><template #query
      ><el-form :inline="true" label-width="84px" class="query-form"
        ><el-form-item label="考勤号"
          ><el-input
            v-model="queryParams.attendanceNo"
            clearable
            class="query-field--md"
            @keyup.enter="handleQuery" /></el-form-item
        ><el-form-item label="加班类型"
          ><el-select v-model="queryParams.type" class="query-field--sm"
            ><el-option
              v-for="item in overtimeTypes"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item
        ><el-form-item label="审批状态"
          ><el-select v-model="queryParams.status" class="query-field--sm"
            ><el-option
              v-for="item in approvalStatuses"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item
        ><el-form-item label="加班日期"
          ><el-date-picker
            v-model="queryParams.dateRange"
            type="daterange"
            value-format="YYYY-MM-DD"
            class="query-field--xl" /></el-form-item></el-form></template></PageShell
  ><ContentWrap
    ><div class="page-card-panel"
      ><div class="table-toolbar"
        ><div class="table-toolbar__left"
          ><div class="table-toolbar__title">加班申请列表</div></div
        ></div
      ><div class="page-table-body"
        ><el-table :data="pagedTableList" class="phams-table page-table" height="100%"
          ><el-table-column prop="id" label="ID" width="100" /><el-table-column
            prop="processNo"
            label="外部流程号"
            min-width="180" /><el-table-column
            prop="company"
            label="公司"
            width="120" /><el-table-column
            prop="employeeName"
            label="员工姓名"
            width="120" /><el-table-column
            prop="attendanceNo"
            label="工号"
            width="120" /><el-table-column
            prop="type"
            label="加班类型"
            width="130" /><el-table-column
            prop="startTime"
            label="开始时间"
            width="170" /><el-table-column
            prop="endTime"
            label="结束时间"
            width="170" /><el-table-column
            prop="hours"
            label="时长(h)"
            width="100" /><el-table-column prop="days" label="天数" width="100" /><el-table-column
            prop="status"
            label="审批状态"
            width="110" /><el-table-column
            prop="reason"
            label="事由"
            min-width="220"
            show-overflow-tooltip /><el-table-column
            prop="approvalComment"
            label="审批意见"
            min-width="180"
            show-overflow-tooltip /><el-table-column
            prop="approvalTime"
            label="审批完成时间"
            width="180" /></el-table></div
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
import { approvalStatuses, overtimeTypes, makeTimeRange } from '@/views/phams/mock'
import '@/views/phams/phams-page.css'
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
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const queryParams = reactive({
  attendanceNo: '',
  type: '全部',
  status: '全部',
  dateRange: makeTimeRange(30) as string[]
})
const sourceList = ref<OvertimeRow[]>([
  {
    id: 8001,
    processNo: 'JB-202605-0001',
    company: '股份上饶',
    employeeName: '李浩',
    attendanceNo: '1002',
    type: '公休日加班',
    startTime: dayjs().subtract(3, 'day').hour(9).format('YYYY-MM-DD HH:mm'),
    endTime: dayjs().subtract(3, 'day').hour(18).format('YYYY-MM-DD HH:mm'),
    hours: 8,
    days: 1,
    status: '已通过',
    reason: '月末赶工',
    approvalComment: '同意加班',
    approvalTime: dayjs().subtract(2, 'day').format('YYYY-MM-DD HH:mm')
  },
  {
    id: 8002,
    processNo: 'JB-202605-0002',
    company: '苏州协益',
    employeeName: '赵宁',
    attendanceNo: '3001',
    type: '项目加班',
    startTime: dayjs().subtract(1, 'day').hour(19).format('YYYY-MM-DD HH:mm'),
    endTime: dayjs().subtract(1, 'day').hour(22).format('YYYY-MM-DD HH:mm'),
    hours: 3,
    days: 0,
    status: '审批中',
    reason: '设备导入测试',
    approvalComment: '',
    approvalTime: ''
  }
])
const tableList = ref<OvertimeRow[]>([])
const pagedTableList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
const handleQuery = () => {
  pageNo.value = 1
  tableList.value = sourceList.value.filter((item) => {
    const [start, end] = queryParams.dateRange || []
    const day = item.startTime.slice(0, 10)
    return (
      (!queryParams.attendanceNo || item.attendanceNo.includes(queryParams.attendanceNo)) &&
      (queryParams.type === '全部' || item.type === queryParams.type) &&
      (queryParams.status === '全部' || item.status === queryParams.status) &&
      (!start || day >= start) &&
      (!end || day <= end)
    )
  })
}
const handleReset = () => {
  queryParams.attendanceNo = ''
  queryParams.type = '全部'
  queryParams.status = '全部'
  queryParams.dateRange = makeTimeRange(30) as string[]
  handleQuery()
}
const handlePagination = () => undefined
onMounted(() => handleQuery())
</script>
