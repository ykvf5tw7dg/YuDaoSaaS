<template>
  <PageShell
    title="工时统计"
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
        v-hasPermi="['phams:work-hours:query']"
        type="primary"
        @click="message.success('工时统计已刷新（mock）')"
        >刷新统计</el-button
      ><el-button
        v-hasPermi="['phams:work-hours:export']"
        type="success"
        @click="message.success('工时统计已导出（mock）')"
        >导出报表</el-button
      ></template
    ><template #query
      ><el-form :inline="true" label-width="84px" class="query-form"
        ><el-form-item label="统计月份"
          ><el-date-picker
            v-model="month"
            type="month"
            value-format="YYYY-MM"
            class="query-field--md" /></el-form-item
        ><el-form-item label="归属地"
          ><el-select v-model="location" class="query-field--md"
            ><el-option
              v-for="item in attendancePlaces"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item></el-form></template></PageShell
  ><ContentWrap
    ><div class="page-card-panel"
      ><div class="table-toolbar"
        ><div class="table-toolbar__left"
          ><div class="table-toolbar__title">工时统计明细</div></div
        ></div
      ><div class="page-table-body"
        ><el-table :data="pagedTableList" class="phams-table page-table" height="100%"
          ><el-table-column prop="employeeName" label="员工姓名" width="120" /><el-table-column
            prop="attendanceNo"
            label="考勤号"
            width="120" /><el-table-column
            prop="deptName"
            label="部门"
            width="140" /><el-table-column
            prop="normalHours"
            label="正常工时(h)"
            width="120" /><el-table-column
            prop="weekdayOtHours"
            label="工作日加班(h)"
            width="130" /><el-table-column
            prop="restOtHours"
            label="休息日加班(h)"
            width="130" /><el-table-column
            prop="holidayOtHours"
            label="节假日加班(h)"
            width="130" /><el-table-column
            prop="totalHours"
            label="总工时(h)"
            width="110" /><el-table-column
            prop="attendanceRate"
            label="出勤率"
            width="100" /></el-table></div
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
import { attendancePlaces } from '@/views/phams/mock'
import '@/views/phams/phams-page.css'
defineOptions({ name: 'PhamsWorkHoursReport' })
const message = useMessage()
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const month = ref(dayjs().format('YYYY-MM'))
const location = ref('全部归属地')
const tableList = ref<any[]>([])
const pagedTableList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
const refreshTable = () => {
  pageNo.value = 1
  tableList.value = [
    {
      employeeName: '张敏',
      attendanceNo: '1001',
      deptName: '制造一部',
      normalHours: 168,
      weekdayOtHours: 6,
      restOtHours: 8,
      holidayOtHours: 0,
      totalHours: 182,
      attendanceRate: '97%'
    },
    {
      employeeName: '王悦',
      attendanceNo: '2001',
      deptName: '研发中心',
      normalHours: 160,
      weekdayOtHours: 4,
      restOtHours: 0,
      holidayOtHours: 0,
      totalHours: 164,
      attendanceRate: '95%'
    }
  ]
}
const handlePagination = () => undefined
onMounted(() => refreshTable())
</script>
