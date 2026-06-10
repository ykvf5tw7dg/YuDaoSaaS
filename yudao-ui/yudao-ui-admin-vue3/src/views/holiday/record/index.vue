<template>
  <PageShell
    title="假期记录"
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
        v-hasPermi="['phams:holiday-record:query']"
        type="success"
        @click="message.success('假期余额已刷新（mock）')"
        >刷新余额</el-button
      ></template
    ><template #query
      ><el-form :inline="true" label-width="84px" class="query-form"
        ><el-form-item label="员工"
          ><el-input
            v-model="queryParams.keyword"
            clearable
            class="query-field--md"
            placeholder="姓名 / 工号"
            @keyup.enter="refreshTable" /></el-form-item
        ><el-form-item label="假期类型"
          ><el-select v-model="queryParams.type" class="query-field--sm"
            ><el-option label="全部" value="全部" /><el-option
              label="年假"
              value="年假" /><el-option label="病假" value="病假" /><el-option
              label="事假"
              value="事假" /></el-select></el-form-item
        ><el-form-item label="统计年度"
          ><el-select v-model="queryParams.year" class="query-field--sm"
            ><el-option
              v-for="item in yearOptions"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item></el-form></template></PageShell
  ><ContentWrap
    ><div class="page-card-panel"
      ><div class="table-toolbar"
        ><div class="table-toolbar__left"
          ><div class="table-toolbar__title">假期余额列表</div></div
        ></div
      ><div class="page-table-body"
        ><el-table :data="pagedTableList" class="phams-table page-table" height="100%"
          ><el-table-column prop="attendanceNo" label="工号" width="120" /><el-table-column
            prop="employeeName"
            label="员工姓名"
            width="120" /><el-table-column
            prop="company"
            label="公司"
            width="120" /><el-table-column
            prop="deptName"
            label="部门"
            width="140" /><el-table-column
            prop="holidayType"
            label="假期类型"
            width="120" /><el-table-column
            prop="grantAmount"
            label="发放额度"
            width="120" /><el-table-column
            prop="usedAmount"
            label="已使用"
            width="120" /><el-table-column
            prop="remainingAmount"
            label="剩余额度"
            width="120" /><el-table-column
            prop="lastUsedTime"
            label="最近使用时间"
            width="180" /><el-table-column
            prop="remark"
            label="备注"
            min-width="220" /></el-table></div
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
import '@/views/phams/phams-page.css'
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
const message = useMessage()
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const yearOptions = [2025, 2026, 2027]
const queryParams = reactive({ keyword: '', type: '全部', year: 2026 })
const sourceList = ref<Row[]>([
  {
    attendanceNo: '1001',
    employeeName: '张敏',
    company: '股份上饶',
    deptName: '制造一部',
    holidayType: '年假',
    grantAmount: 10,
    usedAmount: 2,
    remainingAmount: 8,
    lastUsedTime: dayjs().subtract(2, 'day').format('YYYY-MM-DD'),
    remark: '年度自动发放'
  },
  {
    attendanceNo: '2001',
    employeeName: '王悦',
    company: '科技上饶',
    deptName: '研发中心',
    holidayType: '病假',
    grantAmount: 999,
    usedAmount: 8,
    remainingAmount: 991,
    lastUsedTime: dayjs().subtract(15, 'day').format('YYYY-MM-DD'),
    remark: '按记录累计'
  }
])
const tableList = ref<Row[]>([])
const pagedTableList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
const refreshTable = () => {
  pageNo.value = 1
  tableList.value = sourceList.value.filter(
    (item) =>
      (!queryParams.keyword ||
        [item.employeeName, item.attendanceNo].some((field) =>
          field.includes(queryParams.keyword)
        )) &&
      (queryParams.type === '全部' || item.holidayType === queryParams.type)
  )
}
const handleReset = () => {
  queryParams.keyword = ''
  queryParams.type = '全部'
  queryParams.year = 2026
  refreshTable()
}
const handlePagination = () => undefined
onMounted(() => refreshTable())
</script>
