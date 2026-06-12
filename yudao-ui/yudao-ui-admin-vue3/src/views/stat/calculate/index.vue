<template>
  <PageShell
    title="考勤运算"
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
      ><el-button
        v-hasPermi="['phams:attendance-calculate:run']"
        type="primary"
        @click="message.success('已按筛选条件重新核算考勤（mock）')"
        >开始计算</el-button
      ><el-button
        v-hasPermi="['phams:attendance-calculate:save']"
        type="success"
        @click="message.success('手动调整已保存（mock）')"
        >保存调整</el-button
      ><el-button
        v-hasPermi="['phams:attendance-calculate:export']"
        @click="message.success(`已导出 ${tableList.length} 条考勤运算结果（mock）`)"
        >导出结果</el-button
      ></template
    ><template #query
      ><el-form :inline="true" label-width="90px" class="query-form"
        ><el-form-item label="考勤归属地"
          ><el-select v-model="queryParams.location" class="query-field--md"
            ><el-option
              v-for="item in attendancePlaces"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item
        ><el-form-item label="统计范围"
          ><el-date-picker
            v-model="queryParams.dateRange"
            type="daterange"
            value-format="YYYY-MM-DD"
            class="query-field--xl" /></el-form-item
        ><el-form-item label="员工"
          ><el-input
            v-model="queryParams.keyword"
            clearable
            class="query-field--md"
            placeholder="姓名 / 考勤号"
            @keyup.enter="refreshTable" /></el-form-item></el-form></template></PageShell
  ><ContentWrap
    ><div class="phams-workspace"
      ><aside v-show="!treeCollapsed" class="phams-tree-panel"
        ><div class="panel-head"
          ><div class="panel-head__title-group"
            ><div class="panel-head__title">组织树</div
            ><el-tooltip content="点击组织节点后，右侧只展示当前组织 mock 运算结果" placement="top"
              ><el-icon class="hint-icon"><WarningFilled /></el-icon></el-tooltip></div
          ><el-button text @click="treeCollapsed = true">收起</el-button></div
        ><el-scrollbar class="phams-tree-panel__scroll"
          ><el-tree
            :data="orgTreeMock"
            node-key="orgId"
            :props="{ label: 'orgName', children: 'children' }"
            default-expand-all
            @node-click="handleOrgClick" /></el-scrollbar></aside
      ><div class="phams-table-panel"
        ><div class="table-toolbar"
          ><div class="table-toolbar__left"
            ><el-button v-if="treeCollapsed" plain @click="treeCollapsed = false"
              ><Icon icon="ep:fold" class="mr-5px" /> 展开组织树</el-button
            ><div class="table-toolbar__title">{{
              selectedOrgId ? '当前组织运算结果' : '全部运算结果'
            }}</div></div
          ></div
        ><el-table :data="pagedTableList" class="phams-table"
          ><el-table-column prop="employeeName" label="员工姓名" width="120"
            ><template #default="{ row }"
              ><el-button link type="primary" @click="openDetail(row)">{{
                row.employeeName
              }}</el-button></template
            ></el-table-column
          ><el-table-column prop="attendanceNo" label="考勤号" width="120" /><el-table-column
            prop="workDate"
            label="日期"
            width="120"
          /><el-table-column prop="shiftName" label="班次" width="130" /><el-table-column
            prop="scheduledRange"
            label="排班时段"
            width="170"
          /><el-table-column prop="checkInTime" label="上班打卡" width="160" /><el-table-column
            prop="checkOutTime"
            label="下班打卡"
            width="160"
          /><el-table-column prop="workHours" label="工时(h)" width="100" /><el-table-column
            prop="lateMinutes"
            label="迟到(分)"
            width="100"
          /><el-table-column prop="earlyMinutes" label="早退(分)" width="100" /><el-table-column
            prop="absentHours"
            label="旷工(h)"
            width="100"
          /><el-table-column prop="leaveHours" label="请假(h)" width="100" /><el-table-column
            prop="overtimeHours"
            label="加班(h)"
            width="100"
          /><el-table-column
            prop="exceptionTips"
            label="异常提示"
            min-width="180"
          /><el-table-column label="状态" width="100"
            ><template #default="{ row }"
              ><el-tag :type="row.status === '正常' ? 'success' : 'danger'">{{
                row.status
              }}</el-tag></template
            ></el-table-column
          ></el-table
        ><Pagination
          :total="tableList.length"
          v-model:page="pageNo"
          v-model:limit="pageSize"
          @pagination="handlePagination" /></div></div></ContentWrap
  ><Dialog v-model="detailVisible" title="考勤明细复核" width="960px"
    ><el-descriptions :column="3" border
      ><el-descriptions-item label="员工">{{ activeRow?.employeeName }}</el-descriptions-item
      ><el-descriptions-item label="日期">{{ activeRow?.workDate }}</el-descriptions-item
      ><el-descriptions-item label="状态">{{
        activeRow?.status
      }}</el-descriptions-item></el-descriptions
    ><el-tabs class="mt-16px"
      ><el-tab-pane label="打卡记录"
        ><el-table :data="detailClockRows" size="small"
          ><el-table-column prop="type" label="类型" width="120" /><el-table-column
            prop="time"
            label="时间"
            width="180" /><el-table-column
            prop="device"
            label="设备"
            min-width="160" /></el-table></el-tab-pane
      ><el-tab-pane label="请假记录"
        ><el-table :data="detailLeaveRows" size="small"
          ><el-table-column prop="type" label="类型" width="120" /><el-table-column
            prop="hours"
            label="时长(h)"
            width="120" /><el-table-column
            prop="status"
            label="状态"
            width="120" /></el-table></el-tab-pane
      ><el-tab-pane label="出差公出"
        ><el-table :data="detailTripRows" size="small"
          ><el-table-column prop="destination" label="地点" min-width="160" /><el-table-column
            prop="hours"
            label="时长(h)"
            width="120" /></el-table></el-tab-pane
      ><el-tab-pane label="加班记录"
        ><el-table :data="detailOtRows" size="small"
          ><el-table-column prop="type" label="类型" width="120" /><el-table-column
            prop="hours"
            label="时长(h)"
            width="120" /><el-table-column
            prop="status"
            label="状态"
            width="120" /></el-table></el-tab-pane
      ><el-tab-pane label="补卡记录"
        ><el-table :data="detailPatchRows" size="small"
          ><el-table-column prop="time" label="补卡时间" width="180" /><el-table-column
            prop="reason"
            label="原因"
            min-width="200" /></el-table></el-tab-pane></el-tabs
  ></Dialog>
</template>
<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import PageShell from '@/components/PageShell/index.vue'
import { attendancePlaces, makeTimeRange, orgTreeMock } from '@/views/phams/mock'
import '@/views/phams/phams-page.css'
defineOptions({ name: 'PhamsAttendanceCalculate' })
type Row = {
  id: number
  orgId: number
  location: string
  employeeName: string
  attendanceNo: string
  workDate: string
  shiftName: string
  scheduledRange: string
  checkInTime: string
  checkOutTime: string
  workHours: number
  lateMinutes: number
  earlyMinutes: number
  absentHours: number
  leaveHours: number
  overtimeHours: number
  exceptionTips: string
  status: string
}
const message = useMessage()
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const queryParams = reactive({
  location: '全部归属地',
  dateRange: makeTimeRange(7) as string[],
  keyword: ''
})
const treeCollapsed = ref(false)
const selectedOrgId = ref<number>()
const detailVisible = ref(false)
const activeRow = ref<Row>()
const sourceList = ref<Row[]>([
  {
    id: 1,
    orgId: 111,
    location: '股份上饶',
    employeeName: '张敏',
    attendanceNo: '1001',
    workDate: '2026-05-26',
    shiftName: '白班 A',
    scheduledRange: '08:00-17:30',
    checkInTime: '08:03',
    checkOutTime: '17:34',
    workHours: 8.1,
    lateMinutes: 3,
    earlyMinutes: 0,
    absentHours: 0,
    leaveHours: 0,
    overtimeHours: 0.5,
    exceptionTips: '轻微迟到',
    status: '异常'
  },
  {
    id: 2,
    orgId: 112,
    location: '股份上饶',
    employeeName: '李浩',
    attendanceNo: '1002',
    workDate: '2026-05-26',
    shiftName: '夜班 N1',
    scheduledRange: '20:00-06:00',
    checkInTime: '19:56',
    checkOutTime: '06:02',
    workHours: 9.5,
    lateMinutes: 0,
    earlyMinutes: 0,
    absentHours: 0,
    leaveHours: 0,
    overtimeHours: 1,
    exceptionTips: '',
    status: '正常'
  },
  {
    id: 3,
    orgId: 121,
    location: '科技上饶',
    employeeName: '王悦',
    attendanceNo: '2001',
    workDate: '2026-05-26',
    shiftName: '弹性班 FLEX',
    scheduledRange: '09:00-18:00',
    checkInTime: '',
    checkOutTime: '18:12',
    workHours: 4.5,
    lateMinutes: 0,
    earlyMinutes: 0,
    absentHours: 3.5,
    leaveHours: 0,
    overtimeHours: 0,
    exceptionTips: '上班缺卡',
    status: '异常'
  }
])
const tableList = ref<Row[]>([])
const pagedTableList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
const refreshTable = () => {
  pageNo.value = 1
  const [start, end] = queryParams.dateRange || []
  tableList.value = sourceList.value.filter(
    (item) =>
      (queryParams.location === '全部归属地' || item.location === queryParams.location) &&
      (!selectedOrgId.value || item.orgId === selectedOrgId.value) &&
      (!queryParams.keyword ||
        [item.employeeName, item.attendanceNo].some((field) =>
          field.includes(queryParams.keyword)
        )) &&
      (!start || item.workDate >= start) &&
      (!end || item.workDate <= end)
  )
}
const handleOrgClick = (row: { orgId: number }) => {
  selectedOrgId.value = row.orgId
  refreshTable()
}
const handlePagination = () => undefined
const openDetail = (row: Row) => {
  activeRow.value = row
  detailVisible.value = true
}
const detailClockRows = computed(() =>
  activeRow.value
    ? [
        { type: '上班', time: activeRow.value.checkInTime || '缺卡', device: '东门闸机' },
        { type: '下班', time: activeRow.value.checkOutTime || '缺卡', device: '东门闸机' }
      ]
    : []
)
const detailLeaveRows = computed(() =>
  activeRow.value?.leaveHours
    ? [{ type: '病假', hours: activeRow.value.leaveHours, status: '已通过' }]
    : []
)
const detailTripRows = computed(() =>
  activeRow.value?.employeeName === '王悦' ? [{ destination: '杭州客户现场', hours: 4 }] : []
)
const detailOtRows = computed(() =>
  activeRow.value?.overtimeHours
    ? [{ type: '平时加班', hours: activeRow.value.overtimeHours, status: '已通过' }]
    : []
)
const detailPatchRows = computed(() =>
  activeRow.value?.exceptionTips.includes('缺卡')
    ? [{ time: `${activeRow.value.workDate} 08:58`, reason: '忘记打卡，待补录' }]
    : []
)
onMounted(() => refreshTable())
</script>
