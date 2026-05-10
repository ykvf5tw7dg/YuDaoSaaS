<template>
  <el-dialog
    :model-value="visible"
    title="岗位详情"
    width="800px"
    @update:model-value="handleDialogVisibleChange"
    @close="handleClose"
  >
    <div v-loading="loading">
      <template v-if="jobData">
        <!-- 基本信息 -->
        <el-descriptions title="基本信息" :column="2" border class="mb-20px">
          <el-descriptions-item label="职位名称">{{ jobData.positionName || '-' }}</el-descriptions-item>
          <el-descriptions-item label="职位类型">{{ jobData.positionType || '-' }}</el-descriptions-item>
          <el-descriptions-item label="招聘人数">{{ jobData.headcount || '-' }}</el-descriptions-item>
          <el-descriptions-item label="薪资范围">{{ formatSalaryDisplay(jobData) }}</el-descriptions-item>
          <el-descriptions-item label="优先级">{{ jobData.priority || '-' }}</el-descriptions-item>
          <el-descriptions-item label="上班时间">{{ jobData.workTime || '-' }}</el-descriptions-item>
          <el-descriptions-item label="工作地点" :span="2">{{ jobData.workLocation || '-' }}</el-descriptions-item>
        </el-descriptions>

        <!-- 职位亮点 -->
        <el-descriptions :column="1" border class="mb-20px">
          <el-descriptions-item label="职位亮点">
            <div class="text-content">{{ jobData.jobHighlights || '-' }}</div>
          </el-descriptions-item>
        </el-descriptions>

        <!-- 职位描述 -->
        <el-descriptions :column="1" border class="mb-20px">
          <el-descriptions-item label="职位描述">
            <div class="text-content">{{ jobData.jobDescription || '-' }}</div>
          </el-descriptions-item>
        </el-descriptions>

        <!-- 任职要求 -->
        <el-descriptions title="任职要求" :column="2" border class="mb-20px">
          <el-descriptions-item label="工作经验">{{ jobData.workExperience || '-' }}</el-descriptions-item>
          <el-descriptions-item label="学历要求">{{ jobData.educationRequirement || '-' }}</el-descriptions-item>
          <el-descriptions-item label="专业要求">{{ jobData.majorRequirement || '-' }}</el-descriptions-item>
          <el-descriptions-item label="技能要求">{{ jobData.jobRequirements || '-' }}</el-descriptions-item>
        </el-descriptions>

        <!-- 其他要求 -->
        <el-descriptions :column="1" border class="mb-20px" v-if="jobData.otherRequirements">
          <el-descriptions-item label="其他要求">
            <div class="text-content">{{ jobData.otherRequirements }}</div>
          </el-descriptions-item>
        </el-descriptions>

        <!-- 岗位职责 -->
        <el-descriptions :column="1" border class="mb-20px" v-if="jobData.jobResponsibilities">
          <el-descriptions-item label="岗位职责">
            <div class="text-content">{{ jobData.jobResponsibilities }}</div>
          </el-descriptions-item>
        </el-descriptions>

        <!-- 公司信息 -->
        <el-descriptions title="公司信息" :column="2" border v-if="jobData.companyInfo">
          <el-descriptions-item label="公司名称">{{ jobData.companyInfo.companyName || '-' }}</el-descriptions-item>
          <el-descriptions-item label="行业">{{ jobData.companyInfo.industry || '-' }}</el-descriptions-item>
          <el-descriptions-item label="公司规模">{{ jobData.companyInfo.companySize || '-' }}</el-descriptions-item>
          <el-descriptions-item label="公司简介" :span="2">
            <div class="text-content">{{ jobData.companyInfo.companyIntro || '-' }}</div>
          </el-descriptions-item>
        </el-descriptions>
      </template>
    </div>

    <template #footer>
      <el-button @click="handleClose">关闭</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { getJobRequirement } from '@/api/recruit/job_requirement'
import type { JobRequirement } from '@/api/recruit/job_requirement/types'

interface Props {
  visible: boolean
  jobId: number | undefined
}

const props = defineProps<Props>()
const emit = defineEmits<{
  close: []
}>()

const loading = ref(false)
const jobData = ref<JobRequirement | null>(null)

// 格式化薪资展示
const formatSalaryDisplay = (job: JobRequirement | null) => {
  if (!job) return '-'
  if (job.salaryMin != null && job.salaryMax != null) {
    let text = `${job.salaryMin}-${job.salaryMax}K`
    if (job.salaryMonths && job.salaryMonths !== 12) {
      text += `·${job.salaryMonths}薪`
    }
    return text
  }
  return job.salaryRange || '-'
}

const fetchJobDetail = async () => {
  if (!props.jobId) return

  loading.value = true
  try {
    jobData.value = await getJobRequirement(props.jobId)
  } catch (error: any) {
    ElMessage.error(error?.message || '获取岗位详情失败')
  } finally {
    loading.value = false
  }
}

const handleDialogVisibleChange = (value: boolean) => {
  if (!value) emit('close')
}

const handleClose = () => {
  jobData.value = null
  emit('close')
}

watch(() => props.visible, (newVal) => {
  if (newVal) {
    fetchJobDetail()
  }
})
</script>

<style scoped>
.mb-20px {
  margin-bottom: 20px;
}

.text-content {
  white-space: pre-wrap;
  word-break: break-word;
}
</style>
