<template>
  <el-row :gutter="24">
    <el-col :span="24" :xs="24">
      <!-- 搜索 -->
      <ContentWrap>
        <el-form
          class="-mb-15px"
          :model="queryParams"
          ref="queryFormRef"
          :inline="true"
          label-width="90px"
        >
          <el-form-item label="公司名称" prop="companyName">
            <el-input
              v-model="queryParams.companyName"
              placeholder="请输入公司名称"
              clearable
              @keyup.enter="handleQuery"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="申请岗位" prop="positionName">
            <el-input
              v-model="queryParams.positionName"
              placeholder="请输入申请岗位"
              clearable
              @keyup.enter="handleQuery"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="求职者姓名" prop="applicantName">
            <el-input
              v-model="queryParams.applicantName"
              placeholder="请输入求职者姓名"
              clearable
              @keyup.enter="handleQuery"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="申请状态" prop="status">
            <el-select
              v-model="queryParams.status"
              placeholder="请选择申请状态"
              clearable
              class="!w-240px"
            >
              <el-option label="全部" value="" />
              <el-option label="待处理" value="PENDING" />
              <el-option label="审核中" value="REVIEWING" />
              <el-option label="已通过" value="ACCEPTED" />
              <el-option label="已拒绝" value="REJECTED" />
              <el-option label="面试中" value="INTERVIEW" />
              <el-option label="已取消" value="CANCELLED" />
            </el-select>
          </el-form-item>
          <el-form-item label="申请日期" prop="applyTime">
            <el-date-picker
              v-model="applyTimeRange"
              type="daterange"
              range-separator="-"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="YYYY-MM-DD"
              class="!w-240px"
              @change="handleDateChange"
            />
          </el-form-item>
          <el-form-item>
            <el-button @click="handleQuery"><Icon icon="ep:search" />搜索</el-button>
            <el-button @click="resetQuery"><Icon icon="ep:refresh" />重置</el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>
      <ContentWrap>
        <el-table v-loading="loading" :data="list" row-key="id">
          <el-table-column label="申请ID" align="center" prop="id" min-width="80" />
          <el-table-column label="求职者姓名" align="center" prop="applicantName" min-width="100" />
          <el-table-column label="申请岗位" align="center" prop="positionName" min-width="120" :show-overflow-tooltip="true" />
          <el-table-column label="公司名称" align="center" prop="companyName" min-width="150" :show-overflow-tooltip="true" />
          <el-table-column label="毕业院校" align="center" prop="graduateSchool" min-width="120" :show-overflow-tooltip="true" />
          <el-table-column label="学历" align="center" prop="educationLevel" min-width="80" />
          <el-table-column label="专业" align="center" prop="major" min-width="120" :show-overflow-tooltip="true" />
          <el-table-column label="联系方式" align="center" prop="applicantPhone" min-width="120" />
          <el-table-column label="申请日期" align="center" prop="applyTime" min-width="160">
            <template #default="scope">
              {{ formatDateTime(scope.row.applyTime) }}
            </template>
          </el-table-column>
          <el-table-column label="申请状态" align="center" prop="status" min-width="100">
            <template #default="scope">
              <el-tag :type="getStatusType(scope.row.status)">
                {{ getStatusText(scope.row.status) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" width="100" fixed="right">
            <template #default="scope">
              <el-dropdown trigger="click">
                <el-button type="primary" link>
                  更多 <Icon icon="ep:arrow-down" />
                </el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click="handleView(scope.row)" v-hasPermi="['recruit:application:query']">
                      <Icon icon="ep:view" class="mr-5px" /> 查看
                    </el-dropdown-item>
                    <el-dropdown-item
                      v-if="scope.row.resumeAttachment"
                      @click="handlePreviewAttachment(scope.row)"
                      v-hasPermi="['recruit:application:query']"
                    >
                      <Icon icon="ep:document" class="mr-5px" /> 查看简历
                    </el-dropdown-item>
                    <el-dropdown-item
                      v-if="scope.row.status === 'PENDING' || scope.row.status === 'REVIEWING'"
                      @click="handleApprove(scope.row)"
                      v-hasPermi="['recruit:application:update']"
                    >
                      <Icon icon="ep:check" class="mr-5px text-success" /> 通过
                    </el-dropdown-item>
                    <el-dropdown-item
                      v-if="scope.row.status === 'PENDING' || scope.row.status === 'REVIEWING'"
                      @click="handleReject(scope.row)"
                      v-hasPermi="['recruit:application:update']"
                    >
                      <Icon icon="ep:close" class="mr-5px text-warning" /> 拒绝
                    </el-dropdown-item>
                    <el-dropdown-item
                      @click="handleDelete(scope.row.id)"
                      v-hasPermi="['recruit:application:delete']"
                      divided
                    >
                      <span class="text-danger"><Icon icon="ep:delete" class="mr-5px" /> 删除</span>
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </template>
          </el-table-column>
        </el-table>
        <Pagination
          v-model:page="queryParams.pageNo"
          v-model:limit="queryParams.pageSize"
          :total="total"
          @pagination="getList"
        />
      </ContentWrap>
    </el-col>
  </el-row>

  <!-- 详情对话框 -->
  <el-dialog v-model="detailOpen" title="申请详情" width="600px">
    <el-descriptions :column="2" border>
      <el-descriptions-item label="申请ID">{{ detailData.id }}</el-descriptions-item>
      <el-descriptions-item label="公司名称">{{ detailData.companyName || '-' }}</el-descriptions-item>
      <el-descriptions-item label="申请岗位">{{ detailData.positionName || '-' }}</el-descriptions-item>
      <el-descriptions-item label="申请状态">
        <el-tag :type="getStatusType(detailData.status)">
          {{ getStatusText(detailData.status) }}
        </el-tag>
      </el-descriptions-item>
      <el-descriptions-item label="求职者姓名">{{ detailData.applicantName || '-' }}</el-descriptions-item>
      <el-descriptions-item label="联系方式">{{ detailData.applicantPhone || '-' }}</el-descriptions-item>
      <el-descriptions-item label="毕业院校">{{ detailData.graduateSchool || '-' }}</el-descriptions-item>
      <el-descriptions-item label="学历">{{ detailData.educationLevel || '-' }}</el-descriptions-item>
      <el-descriptions-item label="专业">{{ detailData.major || '-' }}</el-descriptions-item>
      <el-descriptions-item label="申请时间">{{ formatDateTime(detailData.applyTime) || '-' }}</el-descriptions-item>
      <el-descriptions-item label="审核时间">{{ formatDateTime(detailData.reviewTime) || '-' }}</el-descriptions-item>
      <el-descriptions-item label="面试时间">{{ formatDateTime(detailData.interviewTime) || '-' }}</el-descriptions-item>
      <el-descriptions-item label="备注" :span="2">{{ detailData.notes || '-' }}</el-descriptions-item>
    </el-descriptions>
    <template #footer>
      <el-button @click="detailOpen = false">关闭</el-button>
    </template>
  </el-dialog>

  <!-- 审核备注对话框 -->
  <el-dialog v-model="remarkOpen" :title="remarkTitle" width="400px">
    <el-form ref="remarkFormRef" :model="remarkForm" label-width="80px">
      <el-form-item label="备注">
        <el-input
          v-model="remarkForm.notes"
          type="textarea"
          :rows="3"
          placeholder="请输入审核备注（可选）"
        />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="remarkOpen = false">取消</el-button>
      <el-button type="primary" @click="submitRemark" :loading="remarkLoading">确定</el-button>
    </template>
  </el-dialog>

  <!-- 简历附件预览对话框 -->
  <ResumeAttachmentPreview
    v-model:visible="attachmentPreviewVisible"
    :resume-id="attachmentResumeId"
    :file-name="currentFileName"
    :name="currentApplicantName"
    :applied-position="currentPositionName"
    @close="handleCloseAttachmentPreview"
  />
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { FormInstance } from 'element-plus'
import dayjs from 'dayjs'
import * as ApplicationApi from '@/api/recruit/application'
import ResumeAttachmentPreview from '@/views/recruit/resume/components/ResumeAttachmentPreview.vue'

defineOptions({ name: 'RecruitApplication' })

const router = useRouter()

const loading = ref(true)
const total = ref(0)
const list = ref<any[]>([])
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  companyName: undefined as string | undefined,
  positionName: undefined as string | undefined,
  applicantName: undefined as string | undefined,
  status: undefined as string | undefined,
  applyTimeStart: undefined as string | undefined,
  applyTimeEnd: undefined as string | undefined
})
const queryFormRef = ref<FormInstance>()
const applyTimeRange = ref<[string, string] | null>(null)

// 详情对话框
const detailOpen = ref(false)
const detailData = ref<any>({})

// 审核备注对话框
const remarkOpen = ref(false)
const remarkTitle = ref('')
const remarkForm = reactive({
  id: 0,
  notes: '',
  type: '' // 'approve' | 'reject'
})
const remarkLoading = ref(false)

// 简历附件预览相关状态
const attachmentPreviewVisible = ref(false)
const attachmentResumeId = ref<number>(0)
const currentFileName = ref<string>('')
const currentApplicantName = ref<string>('')
const currentPositionName = ref<string>('')

/** 格式化日期时间 */
const formatDateTime = (date: any) => {
  if (!date) return ''
  // dayjs 支持多种输入格式：字符串、数组、Date对象
  return dayjs(date).format('YYYY-MM-DD HH:mm:ss')
}

/** 查询列表 */
const getList = () => {
  loading.value = true
  ApplicationApi.getApplicationPage(queryParams)
    .then((response: any) => {
      if (response) {
        list.value = response.list || []
        total.value = response.total || 0
      } else {
        list.value = []
        total.value = 0
      }
    })
    .catch(() => {
      list.value = []
      total.value = 0
    })
    .finally(() => {
      loading.value = false
    })
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields()
  applyTimeRange.value = null
  queryParams.applyTimeStart = undefined
  queryParams.applyTimeEnd = undefined
  handleQuery()
}

/** 日期范围变化 */
const handleDateChange = (val: [string, string] | null) => {
  if (val) {
    queryParams.applyTimeStart = val[0] + ' 00:00:00'
    queryParams.applyTimeEnd = val[1] + ' 23:59:59'
  } else {
    queryParams.applyTimeStart = undefined
    queryParams.applyTimeEnd = undefined
  }
}

/** 查看详情 */
const handleView = (row: any) => {
  detailData.value = row
  detailOpen.value = true
}

/** 查看简历 */
const handleViewResume = (resumeId: number) => {
  router.push({
    path: '/recruit/resume',
    query: { resumeId }
  })
}

/** 审核通过 */
const handleApprove = (row: any) => {
  remarkForm.id = row.id
  remarkForm.notes = ''
  remarkForm.type = 'approve'
  remarkTitle.value = '审核通过'
  remarkOpen.value = true
}

/** 审核拒绝 */
const handleReject = (row: any) => {
  remarkForm.id = row.id
  remarkForm.notes = ''
  remarkForm.type = 'reject'
  remarkTitle.value = '审核拒绝'
  remarkOpen.value = true
}

/** 提交审核备注 */
const submitRemark = async () => {
  remarkLoading.value = true
  try {
    if (remarkForm.type === 'approve') {
      await ApplicationApi.approveApplication(remarkForm.id, remarkForm.notes)
      ElMessage.success('审核通过成功')
    } else {
      await ApplicationApi.rejectApplication(remarkForm.id, remarkForm.notes)
      ElMessage.success('审核拒绝成功')
    }
    remarkOpen.value = false
    getList()
  } finally {
    remarkLoading.value = false
  }
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    await ElMessageBox.confirm('是否确认删除该申请记录？', '系统提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await ApplicationApi.deleteApplication(id)
    ElMessage.success('删除成功')
    getList()
  } catch {}
}

/** 获取状态类型 */
const getStatusType = (status: string) => {
  switch (status) {
    case 'PENDING':
      return 'warning'
    case 'REVIEWING':
      return ''
    case 'ACCEPTED':
      return 'success'
    case 'REJECTED':
      return 'danger'
    case 'INTERVIEW':
      return 'primary'
    case 'CANCELLED':
      return 'info'
    default:
      return ''
  }
}

/** 获取状态文本 */
const getStatusText = (status: string) => {
  switch (status) {
    case 'PENDING':
      return '待处理'
    case 'REVIEWING':
      return '审核中'
    case 'ACCEPTED':
      return '已通过'
    case 'REJECTED':
      return '已拒绝'
    case 'INTERVIEW':
      return '面试中'
    case 'CANCELLED':
      return '已取消'
    default:
      return '未知'
  }
}

/** 预览简历附件 */
const handlePreviewAttachment = (row: any) => {
  if (!row.resumeAttachment) {
    ElMessage.warning('该申请没有简历附件')
    return
  }
  if (!row.resumeId) {
    ElMessage.error('无法获取简历ID')
    return
  }
  attachmentResumeId.value = row.resumeId
  currentFileName.value = row.resumeAttachment
  currentApplicantName.value = row.applicantName
  currentPositionName.value = row.positionName
  attachmentPreviewVisible.value = true
}

/** 关闭简历附件预览对话框 */
const handleCloseAttachmentPreview = () => {
  attachmentPreviewVisible.value = false
  attachmentResumeId.value = 0
  currentFileName.value = ''
  currentApplicantName.value = ''
  currentPositionName.value = ''
}

onMounted(() => {
  getList()
})
</script>

<style scoped>
.text-danger {
  color: var(--el-color-danger);
}

.text-success {
  color: var(--el-color-success);
}

.text-warning {
  color: var(--el-color-warning);
}
</style>