<template>
  <PageShell title="补卡申请">
    <template #actions>
      <el-button type="primary" @click="handleQuery">查询</el-button>
      <el-button @click="handleReset">重置</el-button>
      <el-button type="success" @click="message.success('已同步企微补卡数据（mock）')">同步企微数据</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="考勤号"><el-input v-model="queryParams.attendanceNo" clearable class="query-field query-field--md" /></el-form-item>
        <el-form-item label="审批状态"><el-select v-model="queryParams.status" class="query-field query-field--sm"><el-option v-for="item in approvalStatuses" :key="item" :label="item" :value="item" /></el-select></el-form-item>
        <el-form-item label="补卡日期"><el-date-picker v-model="queryParams.dateRange" type="daterange" value-format="YYYY-MM-DD" class="query-field query-field--lg" /></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="id" label="ID" width="100" />
      <el-table-column prop="processNo" label="外部流程号" min-width="180" />
      <el-table-column prop="company" label="公司" width="120" />
      <el-table-column prop="employeeName" label="员工姓名" width="120" />
      <el-table-column prop="attendanceNo" label="工号" width="120" />
      <el-table-column prop="patchType" label="补卡类型" width="120" />
      <el-table-column prop="patchDate" label="补卡日期" width="120" />
      <el-table-column prop="patchTime" label="补卡时间" width="170" />
      <el-table-column prop="reason" label="补卡原因" min-width="220" show-overflow-tooltip />
      <el-table-column prop="status" label="审批状态" width="110" />
      <el-table-column prop="approvalComment" label="审批意见" min-width="180" show-overflow-tooltip />
      <el-table-column prop="approvalTime" label="审批完成时间" width="180" />
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { approvalStatuses, makeTimeRange } from '@/views/phams/mock'

defineOptions({ name: 'PhamsPatchCardApply' })

type PatchCardRow = {
  id: number
  processNo: string
  company: string
  employeeName: string
  attendanceNo: string
  patchType: string
  patchDate: string
  patchTime: string
  reason: string
  status: string
  approvalComment: string
  approvalTime: string
}

const message = useMessage()
const queryParams = reactive({ attendanceNo: '', status: '全部', dateRange: makeTimeRange(30) as string[] })
const sourceList = ref<PatchCardRow[]>([
  { id: 8101, processNo: 'BK-202605-0001', company: '股份上饶', employeeName: '陈晨', attendanceNo: '1003', patchType: '补卡', patchDate: dayjs().subtract(2, 'day').format('YYYY-MM-DD'), patchTime: dayjs().subtract(2, 'day').hour(8).minute(3).format('YYYY-MM-DD HH:mm'), reason: '早班忘记刷卡', status: '已通过', approvalComment: '同意补录', approvalTime: dayjs().subtract(1, 'day').format('YYYY-MM-DD HH:mm') },
  { id: 8102, processNo: 'BK-202605-0002', company: '科技上饶', employeeName: '王悦', attendanceNo: '2001', patchType: '补卡', patchDate: dayjs().subtract(1, 'day').format('YYYY-MM-DD'), patchTime: dayjs().subtract(1, 'day').hour(18).minute(12).format('YYYY-MM-DD HH:mm'), reason: '下班未成功签到', status: '审批中', approvalComment: '', approvalTime: '' }
])
const tableList = ref<PatchCardRow[]>([])

const handleQuery = () => {
  tableList.value = sourceList.value.filter((item) => {
    const [start, end] = queryParams.dateRange || []
    return (!queryParams.attendanceNo || item.attendanceNo.includes(queryParams.attendanceNo)) &&
      (queryParams.status === '全部' || item.status === queryParams.status) &&
      (!start || item.patchDate >= start) &&
      (!end || item.patchDate <= end)
  })
}

const handleReset = () => {
  queryParams.attendanceNo = ''
  queryParams.status = '全部'
  queryParams.dateRange = makeTimeRange(30) as string[]
  handleQuery()
}

onMounted(() => handleQuery())
</script>

<style scoped>
.query-form { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 200px; }
.query-field--sm { width: 160px; }
.query-field--lg { width: 300px; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
