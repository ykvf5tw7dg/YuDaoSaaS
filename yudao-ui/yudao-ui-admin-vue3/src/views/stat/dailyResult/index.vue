<template>
  <PageShell
    title="日考勤结果"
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
        v-hasPermi="['phams:daily-result:export']"
        @click="message.success(`已导出 ${tableList.length} 条日考勤结果（mock）`)"
        >导出 Excel</el-button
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
        ><el-form-item label="日期范围"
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
            @keyup.enter="refreshTable" /></el-form-item
        ><el-form-item label="状态"
          ><el-select v-model="queryParams.status" class="query-field--sm"
            ><el-option label="全部状态" value="全部状态" /><el-option
              label="正常"
              value="正常" /><el-option label="异常" value="异常" /><el-option
              label="请假"
              value="请假" /><el-option
              label="出差公出"
              value="出差公出" /></el-select></el-form-item></el-form></template></PageShell
  ><ContentWrap
    ><div class="phams-workspace"
      ><aside v-show="!treeCollapsed" class="phams-tree-panel"
        ><div class="panel-head"
          ><div class="panel-head__title-group"
            ><div class="panel-head__title">组织树</div
            ><el-tooltip
              content="点击组织节点后，右侧切换为当前组织及其 mock 考勤结果"
              placement="top"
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
              selectedOrgId ? '当前组织日考勤结果' : '全部日考勤结果'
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
            width="150"
          /><el-table-column prop="shiftName" label="排班" width="150" /><el-table-column
            prop="checkInTime"
            label="上班打卡"
            width="120"
          /><el-table-column prop="checkOutTime" label="下班打卡" width="120" /><el-table-column
            prop="leaveHours"
            label="请假(h)"
            width="100"
          /><el-table-column prop="tripHours" label="出差(h)" width="100" /><el-table-column
            prop="weekdayOtHours"
            label="工作日加班(h)"
            width="120"
          /><el-table-column prop="restOtHours" label="休息日加班(h)" width="120" /><el-table-column
            prop="holidayOtHours"
            label="节假日加班(h)"
            width="120"
          /><el-table-column prop="totalOtHours" label="加班(h)" width="100" /><el-table-column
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
  ><Dialog v-model="detailVisible" title="考勤明细复核" width="900px"
    ><el-descriptions :column="3" border
      ><el-descriptions-item label="员工">{{ activeRow?.employeeName }}</el-descriptions-item
      ><el-descriptions-item label="考勤号">{{ activeRow?.attendanceNo }}</el-descriptions-item
      ><el-descriptions-item label="状态">{{
        activeRow?.status
      }}</el-descriptions-item></el-descriptions
    ><el-alert
      class="mt-16px"
      type="info"
      :closable="false"
      :title="activeRow?.exceptionTips || '当日无异常提醒'"
  /></Dialog>
</template>
<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import PageShell from '@/components/PageShell/index.vue'
import { attendancePlaces, makeTimeRange, orgTreeMock } from '@/views/phams/mock'
import '@/views/phams/phams-page.css'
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
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const treeCollapsed = ref(false)
const queryParams = reactive({
  location: '全部归属地',
  dateRange: makeTimeRange(7) as string[],
  keyword: '',
  status: '全部状态'
})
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
    workDate: '2026-05-26 星期二',
    shiftName: '白班 A 08:00-17:30',
    checkInTime: '08:03',
    checkOutTime: '17:34',
    leaveHours: 0,
    tripHours: 0,
    weekdayOtHours: 0.5,
    restOtHours: 0,
    holidayOtHours: 0,
    totalOtHours: 0.5,
    exceptionTips: '迟到 3 分钟',
    status: '异常'
  },
  {
    id: 2,
    orgId: 121,
    location: '科技上饶',
    employeeName: '王悦',
    attendanceNo: '2001',
    workDate: '2026-05-26 星期二',
    shiftName: '弹性班 FLEX',
    checkInTime: '09:02',
    checkOutTime: '18:11',
    leaveHours: 0,
    tripHours: 4,
    weekdayOtHours: 0,
    restOtHours: 0,
    holidayOtHours: 0,
    totalOtHours: 0,
    exceptionTips: '',
    status: '正常'
  }
])
const tableList = ref<Row[]>([])
const pagedTableList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
const refreshTable = () => {
  pageNo.value = 1
  tableList.value = sourceList.value.filter((item) => {
    const day = item.workDate.slice(0, 10)
    const [start, end] = queryParams.dateRange || []
    return (
      (queryParams.location === '全部归属地' || item.location === queryParams.location) &&
      (!selectedOrgId.value || item.orgId === selectedOrgId.value) &&
      (!queryParams.keyword ||
        [item.employeeName, item.attendanceNo].some((field) =>
          field.includes(queryParams.keyword)
        )) &&
      (queryParams.status === '全部状态' ||
        item.status === queryParams.status ||
        (queryParams.status === '出差公出' && item.tripHours > 0) ||
        (queryParams.status === '请假' && item.leaveHours > 0)) &&
      (!start || day >= start) &&
      (!end || day <= end)
    )
  })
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
onMounted(() => refreshTable())
</script>
