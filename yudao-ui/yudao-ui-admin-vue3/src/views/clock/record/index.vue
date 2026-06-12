<template>
  <PageShell
    title="打卡记录"
    :pinned="pageHeadPinned"
    :sticky-offset="pageHeadStickyOffset"
    :query-collapsed="queryCollapsed"
    @update:pinned="pageHeadPinned = $event"
  >
    <template #actions>
      <el-button @click="queryCollapsed = !queryCollapsed"
        ><Icon
          :icon="queryCollapsed ? 'ep:arrow-down-bold' : 'ep:arrow-up-bold'"
          class="mr-5px"
        />{{ queryCollapsed ? '展开筛选' : '收起筛选' }}</el-button
      >
      <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
      <el-button @click="handleReset"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
      <el-button
        v-hasPermi="['phams:clock-record:export']"
        type="success"
        @click="message.success(`CSV 导出成功，共 ${tableList.length} 条（mock）`)"
        >导出 CSV</el-button
      >
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="关键字"
          ><el-input
            v-model="queryParams.keyword"
            clearable
            class="query-field--md"
            placeholder="姓名 / 工号 / 卡号"
            @keyup.enter="handleQuery"
        /></el-form-item>
        <el-form-item label="卡号"
          ><el-input
            v-model="queryParams.cardNo"
            clearable
            class="query-field--md"
            @keyup.enter="handleQuery"
        /></el-form-item>
        <el-form-item label="设备名称"
          ><el-input
            v-model="queryParams.deviceName"
            clearable
            class="query-field--md"
            @keyup.enter="handleQuery"
        /></el-form-item>
        <el-form-item label="匹配状态"
          ><el-select v-model="queryParams.matchStatus" clearable class="query-field--sm"
            ><el-option label="已匹配" value="matched" /><el-option
              label="匹配异常"
              value="error" /></el-select
        ></el-form-item>
        <el-form-item label="打卡日期"
          ><el-date-picker
            v-model="queryParams.dateRange"
            type="daterange"
            value-format="YYYY-MM-DD"
            class="query-field--xl"
        /></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <div class="page-card-panel">
      <div class="table-toolbar"
        ><div class="table-toolbar__left"
          ><div class="table-toolbar__title">原始打卡列表</div
          ><el-tooltip content="支持按设备、卡号和匹配状态筛选 mock 记录" placement="top"
            ><el-icon class="hint-icon"><WarningFilled /></el-icon></el-tooltip></div
      ></div>
      <div class="page-table-body">
        <el-table :data="pagedTableList" class="phams-table page-table" height="100%">
          <el-table-column prop="id" label="ID" width="90" />
          <el-table-column prop="employeeName" label="员工姓名" width="120" />
          <el-table-column prop="attendanceNo" label="工号" width="120" />
          <el-table-column prop="cardNo" label="卡号" width="140" />
          <el-table-column prop="deviceName" label="设备名称" min-width="180" />
          <el-table-column prop="clockTime" label="打卡时间" width="180" />
          <el-table-column label="匹配状态" width="110"
            ><template #default="{ row }"
              ><el-tag :type="row.matchStatus === 'matched' ? 'success' : 'danger'">{{
                row.matchStatus === 'matched' ? '已匹配' : '匹配异常'
              }}</el-tag></template
            ></el-table-column
          >
          <el-table-column
            prop="errorMessage"
            label="错误信息"
            min-width="220"
            show-overflow-tooltip
          />
          <el-table-column prop="createTime" label="创建时间" width="180" />
        </el-table>
      </div>
      <div class="pagination-wrap">
        <Pagination
          :total="tableList.length"
          v-model:page="pageNo"
          v-model:limit="pageSize"
          @pagination="handlePagination"
        />
      </div>
    </div>
  </ContentWrap>
</template>

<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { employeeOptions, makeTimeRange } from '@/views/phams/mock'
import '@/views/phams/phams-page.css'

defineOptions({ name: 'PhamsClockRecord' })
type ClockRecord = {
  id: number
  employeeName: string
  attendanceNo: string
  cardNo: string
  deviceName: string
  clockTime: string
  matchStatus: 'matched' | 'error'
  errorMessage: string
  createTime: string
}
const message = useMessage()
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const queryParams = reactive({
  keyword: '',
  cardNo: '',
  deviceName: '',
  matchStatus: '',
  dateRange: makeTimeRange(14) as string[]
})
const sourceList = ref<ClockRecord[]>([
  {
    id: 9001,
    employeeName: employeeOptions[0].name,
    attendanceNo: employeeOptions[0].attendanceNo,
    cardNo: 'CARD-1001',
    deviceName: '东门闸机',
    clockTime: dayjs().subtract(1, 'day').hour(8).minute(2).format('YYYY-MM-DD HH:mm:ss'),
    matchStatus: 'matched',
    errorMessage: '',
    createTime: dayjs().format('YYYY-MM-DD HH:mm:ss')
  },
  {
    id: 9002,
    employeeName: employeeOptions[1].name,
    attendanceNo: employeeOptions[1].attendanceNo,
    cardNo: 'CARD-1002',
    deviceName: '东门闸机',
    clockTime: dayjs().subtract(1, 'day').hour(8).minute(26).format('YYYY-MM-DD HH:mm:ss'),
    matchStatus: 'error',
    errorMessage: '未匹配到有效班次',
    createTime: dayjs().format('YYYY-MM-DD HH:mm:ss')
  },
  {
    id: 9003,
    employeeName: employeeOptions[3].name,
    attendanceNo: employeeOptions[3].attendanceNo,
    cardNo: 'CARD-2001',
    deviceName: '办公楼前台机',
    clockTime: dayjs().format('YYYY-MM-DD HH:mm:ss'),
    matchStatus: 'matched',
    errorMessage: '',
    createTime: dayjs().format('YYYY-MM-DD HH:mm:ss')
  }
])
const tableList = ref<ClockRecord[]>([])
const pagedTableList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
const handleQuery = () => {
  pageNo.value = 1
  tableList.value = sourceList.value.filter((item) => {
    const day = item.clockTime.slice(0, 10)
    const [start, end] = queryParams.dateRange || []
    return (
      (!queryParams.keyword ||
        [item.employeeName, item.attendanceNo, item.cardNo].some((field) =>
          field.includes(queryParams.keyword)
        )) &&
      (!queryParams.cardNo || item.cardNo.includes(queryParams.cardNo)) &&
      (!queryParams.deviceName || item.deviceName.includes(queryParams.deviceName)) &&
      (!queryParams.matchStatus || item.matchStatus === queryParams.matchStatus) &&
      (!start || day >= start) &&
      (!end || day <= end)
    )
  })
}
const handleReset = () => {
  queryParams.keyword = ''
  queryParams.cardNo = ''
  queryParams.deviceName = ''
  queryParams.matchStatus = ''
  queryParams.dateRange = makeTimeRange(14) as string[]
  handleQuery()
}
const handlePagination = () => undefined
onMounted(() => handleQuery())
</script>
