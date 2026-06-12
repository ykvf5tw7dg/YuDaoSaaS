<template>
  <PageShell
    title="月度考勤汇总"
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
        v-hasPermi="['phams:monthly-summary:query']"
        type="primary"
        @click="message.success(`报表生成完成，共 ${tableList.length} 人（mock）`)"
        >生成报表</el-button
      ><el-button
        v-hasPermi="['phams:monthly-summary:export']"
        type="success"
        @click="message.success('月度汇总已导出（mock）')"
        >导出 Excel</el-button
      ></template
    ><template #query
      ><el-form :inline="true" label-width="84px" class="query-form"
        ><el-form-item label="年份"
          ><el-select v-model="year" class="query-field--sm"
            ><el-option
              v-for="item in yearOptions"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item
        ><el-form-item label="月份"
          ><el-select v-model="month" class="query-field--sm"
            ><el-option
              v-for="item in monthOptions"
              :key="item"
              :label="item"
              :value="item" /></el-select></el-form-item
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
          ><div class="table-toolbar__title">{{ year }} 年 {{ month }} 月考勤汇总</div></div
        ></div
      ><div class="page-table-body"
        ><el-table :data="pagedTableList" class="phams-table page-table" height="100%"
          ><el-table-column prop="company" label="公司" width="120" fixed="left" /><el-table-column
            prop="deptName"
            label="部门"
            width="140"
            fixed="left" /><el-table-column
            prop="attendanceNo"
            label="考勤号"
            width="120"
            fixed="left" /><el-table-column
            prop="employeeName"
            label="姓名"
            width="120"
            fixed="left" /><el-table-column
            v-for="item in dayColumns"
            :key="item"
            :label="item"
            min-width="80"
            ><template #default="{ row }">{{ row.dayMap[item] }}</template></el-table-column
          ><el-table-column
            prop="attendDays"
            label="出勤天数"
            width="110"
            fixed="right" /><el-table-column
            prop="lateCount"
            label="迟到次数"
            width="100"
            fixed="right" /><el-table-column
            prop="earlyCount"
            label="早退次数"
            width="100"
            fixed="right" /></el-table></div
      ><div class="pagination-wrap"
        ><Pagination
          :total="tableList.length"
          v-model:page="pageNo"
          v-model:limit="pageSize"
          @pagination="handlePagination" /></div></div
  ></ContentWrap>
</template>
<script setup lang="ts">
import PageShell from '@/components/PageShell/index.vue'
import { attendancePlaces } from '@/views/phams/mock'
import '@/views/phams/phams-page.css'
defineOptions({ name: 'PhamsMonthlySummaryReport' })
const message = useMessage()
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const yearOptions = [2025, 2026, 2027]
const monthOptions = Array.from({ length: 12 }, (_, index) => `${index + 1}`.padStart(2, '0'))
const year = ref(2026)
const month = ref('05')
const location = ref('全部归属地')
const dayColumns = computed(() =>
  Array.from({ length: 31 }, (_, index) => `${index + 1}`.padStart(2, '0'))
)
const tableList = ref<any[]>([])
const pagedTableList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
const refreshTable = () => {
  pageNo.value = 1
  tableList.value = [
    {
      company: '股份上饶',
      deptName: '制造一部',
      attendanceNo: '1001',
      employeeName: '张敏',
      attendDays: 20.5,
      lateCount: 1,
      earlyCount: 0,
      dayMap: Object.fromEntries(
        dayColumns.value.map((item, index) => [
          item,
          index % 7 === 5 || index % 7 === 6 ? '休' : index === 4 ? '迟' : '出'
        ])
      )
    },
    {
      company: '科技上饶',
      deptName: '研发中心',
      attendanceNo: '2001',
      employeeName: '王悦',
      attendDays: 21,
      lateCount: 0,
      earlyCount: 1,
      dayMap: Object.fromEntries(
        dayColumns.value.map((item, index) => [
          item,
          index === 9 ? '差' : index % 7 === 5 || index % 7 === 6 ? '休' : '出'
        ])
      )
    }
  ].filter((item) => location.value === '全部归属地' || item.company === location.value)
}
const handlePagination = () => undefined
onMounted(() => refreshTable())
</script>
