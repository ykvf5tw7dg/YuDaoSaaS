<template>
  <ContentWrap title="各职位申请统计">
    <el-form :model="queryParams" ref="queryFormRef" inline>
      <el-form-item label="日期范围">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          value-format="YYYY-MM-DD"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          style="width: 240px"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">
          <Icon icon="ep:search" class="mr-5px" /> 查询
        </el-button>
        <el-button @click="resetQuery">
          <Icon icon="ep:refresh" class="mr-5px" /> 重置
        </el-button>
      </el-form-item>
    </el-form>

    <el-button
      type="success"
      plain
      @click="handleExport"
      :loading="exportLoading"
      class="mb-16px"
    >
      <Icon icon="ep:download" class="mr-5px" /> 导出
    </el-button>

    <el-table :data="list" v-loading="loading" stripe>
      <el-table-column align="center" label="职位名称" prop="positionName" min-width="150" />
      <el-table-column align="center" label="公司" prop="companyName" min-width="150" />
      <el-table-column align="center" label="招聘人数" prop="headcount" width="100" />
      <el-table-column align="center" label="申请总数" prop="applicationCount" width="100" sortable />
      <el-table-column align="center" label="待处理" prop="pendingCount" width="90" />
      <el-table-column align="center" label="审核中" prop="reviewingCount" width="90" />
      <el-table-column align="center" label="面试中" prop="interviewCount" width="90" />
      <el-table-column align="center" label="已录用" prop="acceptedCount" width="90" />
      <el-table-column align="center" label="已拒绝" prop="rejectedCount" width="90" />
    </el-table>

    <Pagination
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />
  </ContentWrap>
</template>

<script lang="ts" setup>
import { ref, reactive } from 'vue'
import { useMessage } from '@/hooks/web/useMessage'
import { StatisticsApi } from '@/api/recruit/statistics'
import download from '@/utils/download'

defineOptions({ name: 'RecruitJobApplicationStats' })

const message = useMessage()
const dateRange = ref<[string, string] | []>([])
const loading = ref(false)
const exportLoading = ref(false)
const list = ref<any[]>([])

const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  startDate: undefined as string | undefined,
  endDate: undefined as string | undefined,
  companyId: undefined as number | undefined
})

const total = ref(0)

const getList = async () => {
  if (dateRange.value && dateRange.value.length === 2) {
    queryParams.startDate = dateRange.value[0]
    queryParams.endDate = dateRange.value[1]
  } else {
    queryParams.startDate = undefined
    queryParams.endDate = undefined
  }

  loading.value = true
  try {
    const data = await StatisticsApi.getJobApplicationStatsPage(queryParams as any)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

const resetQuery = () => {
  dateRange.value = []
  queryParams.pageNo = 1
  getList()
}

const handleExport = async () => {
  try {
    await message.exportConfirm()
    exportLoading.value = true
    const exportParams: any = {}
    if (dateRange.value && dateRange.value.length === 2) {
      exportParams.startDate = dateRange.value[0]
      exportParams.endDate = dateRange.value[1]
    }
    const data = await StatisticsApi.exportJobApplicationStats(exportParams)
    download.excel(data, '各职位申请统计.xlsx')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

onMounted(() => {
  getList()
})
</script>
