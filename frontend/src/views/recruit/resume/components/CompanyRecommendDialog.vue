<template>
  <el-dialog
    :model-value="visible"
    title="推荐公司"
    width="1100px"
    @update:model-value="handleDialogVisibleChange"
    @close="handleClose"
  >
    <!-- 筛选区域 -->
    <el-form :model="filterForm" inline class="mb-15px">
      <el-form-item label="公司名称">
        <el-input
          v-model="filterForm.companyName"
          placeholder="请输入公司名称"
          clearable
          class="!w-180px"
          @keyup.enter="handleFilter"
        />
      </el-form-item>
      <el-form-item label="职位名称">
        <el-input
          v-model="filterForm.positionName"
          placeholder="请输入职位名称"
          clearable
          class="!w-180px"
          @keyup.enter="handleFilter"
        />
      </el-form-item>
      <el-form-item>
        <el-button @click="handleFilter"><Icon icon="ep:search" />搜索</el-button>
        <el-button @click="handleReset"><Icon icon="ep:refresh" />重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 职位列表 -->
    <el-table v-loading="loading" :data="jobList" border>
      <el-table-column label="公司名称" min-width="150" :show-overflow-tooltip="true">
        <template #default="{ row }">
          {{ row.companyInfo?.companyName || row.companyName || '-' }}
        </template>
      </el-table-column>
      <el-table-column label="职位名称" prop="positionName" min-width="150" :show-overflow-tooltip="true"/>
      <el-table-column label="招聘人数" prop="headcount" min-width="100" align="center"/>
      <el-table-column label="薪资范围" prop="salaryRange" min-width="120" align="center"/>
      <el-table-column label="职位类型" prop="positionType" min-width="100" align="center"/>
      <el-table-column label="状态" min-width="100" align="center">
        <template #default="{ row }">
          <el-tag v-if="row.publishStatus === 2" type="success">已发布</el-tag>
          <el-tag v-else-if="row.publishStatus === 1" type="warning">待审核</el-tag>
          <el-tag v-else type="info">待发布</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" align="center" fixed="right">
        <template #default="{ row }">
          <el-button
            v-if="recommendedJobIds.has(row.id)"
            type="success"
            size="small"
            disabled
          >
            已推荐
          </el-button>
          <el-button
            v-else
            type="primary"
            size="small"
            :loading="recommendingJobIds.has(row.id)"
            :disabled="recommendingJobIds.has(row.id)"
            @click="handleRecommend(row)"
          >
            推荐
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="pagination-wrapper">
      <Pagination
        :total="total"
        v-model:page="listQuery.page"
        v-model:limit="listQuery.limit"
        @pagination="(data: { page: number; limit: number }) => getJobList(data.page, data.limit)"
      />
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, reactive, watch } from 'vue'
import { ElMessage } from 'element-plus'
import Pagination from '@/components/Pagination/index.vue'
import { getJobRequirementPage } from '@/api/recruit/job_requirement'
import { createApplication, getRecommendedJobIds } from '@/api/recruit/application'
import type { JobRequirement } from '@/api/recruit/job_requirement/types'

interface Props {
  visible: boolean
  resumeId: number | undefined
}

const props = defineProps<Props>()
const emit = defineEmits<{
  close: []
  success: []
}>()

const loading = ref(false)
const jobList = ref<JobRequirement[]>([])
const total = ref(0)
const recommendingJobIds = ref<Set<number>>(new Set())
const recommendedJobIds = ref<Set<number>>(new Set())

const filterForm = reactive({
  companyName: '',
  positionName: ''
})

const listQuery = reactive({
  page: 1,
  limit: 10
})

const getJobList = async (page?: number, limit?: number) => {
  loading.value = true
  try {
    const res = await getJobRequirementPage({
      page: page ?? listQuery.page,
      limit: limit ?? listQuery.limit,
      companyName: filterForm.companyName || undefined,
      positionName: filterForm.positionName || undefined,
      publishStatus: 2
    })
    jobList.value = res.list || []
    total.value = res.total || 0
  } catch {
    ElMessage.error('获取职位列表失败')
    jobList.value = []
    total.value = 0
  } finally {
    loading.value = false
  }
}

const handleFilter = () => {
  listQuery.page = 1
  getJobList()
}

const handleReset = () => {
  filterForm.companyName = ''
  filterForm.positionName = ''
  listQuery.page = 1
  getJobList()
}

const handleRecommend = async (row: JobRequirement) => {
  if (!props.resumeId) {
    ElMessage.warning('简历ID不存在')
    return
  }
  if (!row.id) {
    ElMessage.warning('职位ID不存在')
    return
  }

  recommendingJobIds.value.add(row.id)

  try {
    await createApplication({
      resumeId: props.resumeId,
      jobId: row.id
    })
    ElMessage.success('推荐成功')
    recommendedJobIds.value.add(row.id)
    emit('success')
  } catch (error: any) {
    ElMessage.error(error.message || '推荐失败')
  } finally {
    recommendingJobIds.value.delete(row.id)
  }
}

const handleDialogVisibleChange = (value: boolean) => {
  if (!value) {
    emit('close')
  }
}

const handleClose = () => {
  // 重置状态
  filterForm.companyName = ''
  filterForm.positionName = ''
  listQuery.page = 1
  recommendingJobIds.value = new Set()
  recommendedJobIds.value = new Set()
  jobList.value = []
  total.value = 0
  emit('close')
}

watch(() => props.visible, async (newVal) => {
  if (newVal) {
    // 对话框打开时重置并加载
    filterForm.companyName = ''
    filterForm.positionName = ''
    listQuery.page = 1
    recommendedJobIds.value = new Set()
    // 加载已推荐的职位ID列表
    if (props.resumeId) {
      try {
        const ids = await getRecommendedJobIds(props.resumeId)
        if (ids && Array.isArray(ids)) {
          recommendedJobIds.value = new Set(ids)
        }
      } catch {
        // 忽略错误，不影响推荐功能
      }
    }
    getJobList()
  }
})
</script>

<style scoped>
.mb-15px {
  margin-bottom: 15px;
}

.pagination-wrapper {
  overflow: hidden;
}
</style>
