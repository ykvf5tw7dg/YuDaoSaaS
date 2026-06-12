<template>
  <PageShell
    title="迟到早退分析"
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
        v-hasPermi="['phams:late-early-analysis:query']"
        type="primary"
        @click="message.success('迟到早退分析已刷新（mock）')"
        >刷新分析</el-button
      ><el-button
        v-hasPermi="['phams:late-early-analysis:export']"
        type="success"
        @click="message.success('分析报表已导出（mock）')"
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
          ><div class="table-toolbar__title">迟到早退明细</div></div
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
            prop="lateCount"
            label="迟到次数"
            width="100" /><el-table-column
            prop="lateMinutes"
            label="迟到总分钟"
            width="120" /><el-table-column
            prop="earlyCount"
            label="早退次数"
            width="100" /><el-table-column
            prop="earlyMinutes"
            label="早退总分钟"
            width="120" /><el-table-column
            prop="topReason"
            label="主要原因"
            min-width="180" /></el-table></div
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
defineOptions({ name: 'PhamsLateEarlyAnalysisReport' })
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
      lateCount: 3,
      lateMinutes: 28,
      earlyCount: 0,
      earlyMinutes: 0,
      topReason: '通勤拥堵'
    },
    {
      employeeName: '赵宁',
      attendanceNo: '3001',
      deptName: '装配车间',
      lateCount: 1,
      lateMinutes: 5,
      earlyCount: 2,
      earlyMinutes: 18,
      topReason: '夜班交接提前离岗'
    }
  ]
}
const handlePagination = () => undefined
onMounted(() => refreshTable())
</script>
