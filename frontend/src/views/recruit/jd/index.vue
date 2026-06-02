<script setup lang="ts">
import {ref, reactive, onMounted} from 'vue'
import {ElMessage, ElMessageBox, ElLoading} from 'element-plus'
import {formatDate} from '@/utils/formatTime'
import {getJobRequirementPage, deleteJobRequirement, getJobTagIds, updateJobTags, standardizePosition, createJobRequirement} from '@/api/recruit/job_requirement'
import {getJobTagSimpleList} from '@/api/recruit/job-tag'
import {searchCompany} from '@/api/recruit/company'
import type {JobRequirement, JobRequirementPageReqVO} from '@/api/recruit/job_requirement/types'
import type {JobTag} from '@/api/recruit/job-tag/types'
import {getIntDictOptions, getStrDictOptions, DICT_TYPE} from '@/utils/dict'
import JobDialog from './components/JobDialog.vue'
import JobImportForm from './components/JobImportForm.vue'
import JobBatchPreview from './components/JobBatchPreview.vue'
import JobWechatPreview from './components/JobWechatPreview.vue'
import PublishPreviewDialog from './components/PublishPreviewDialog.vue'
import PosterGenerateDialog from './components/PosterGenerateDialog.vue'
import JobDetailDialog from '@/views/recruit/components/JobDetailDialog.vue'

const loading = ref(false)
const list = ref<JobRequirement[]>([])
const total = ref(0)

// 格式化薪资展示
const formatSalaryDisplay = (row: JobRequirement) => {
  if (row.salaryMin != null && row.salaryMax != null) {
    let text = `${row.salaryMin}-${row.salaryMax}K`
    if (row.salaryMonths) {
      text += `·${row.salaryMonths}薪`
    }
    return text
  }
  return row.salaryRange || '-'
}
const queryParams = reactive<JobRequirementPageReqVO>({
  page: 1,
  limit: 20,
  positionName: '',
  positionType: '',
  companyInfoId: undefined,
  companyName: '',
  publishStartTime: undefined,
  publishEndTime: undefined,
  publishStatus: undefined,
  tagId: undefined
})

// 公司远程搜索
const companyLoading = ref(false)
const companyOptions = ref<{id: number, companyName: string}[]>([])

// 标签列表（用于筛选和显示）
const tagList = ref<JobTag[]>([])
const tagLoading = ref(false)

// 日期范围
const publishDateRange = ref<[string, string] | null>(null)

// 职位类型选项 - 从字典获取
const positionTypeOptions = getStrDictOptions(DICT_TYPE.RECRUIT_POSITION_TYPE)

// 职位状态选项 - 从字典获取
const publishStatusOptions = getIntDictOptions(DICT_TYPE.RECRUIT_JOB_PUBLISH_STATUS)

// 远程搜索公司
const remoteSearchCompany = async (query: string) => {
  if (!query) {
    companyOptions.value = []
    return
  }
  companyLoading.value = true
  try {
    const res = await searchCompany(query)
    // 假设返回格式为 { data: [...] } 或直接是数组
    companyOptions.value = Array.isArray(res) ? res : (res.list || [])
  } catch (error) {
    console.error('搜索公司失败:', error)
  } finally {
    companyLoading.value = false
  }
}

// 翻译 publishStatus
const translatePublishStatus = (status: string | number) => {
  if (status === 0 || status === '0') {
    return '待发布'
  } else if (status === 1 || status === '1') {
    return '待审核'
  } else if (status === 2 || status === '2') {
    return '已发布'
  }
  return status
}

// 获取发布状态的 tag 类型
const getPublishStatusType = (status: string | number): 'info' | 'warning' | 'success' => {
  if (status === 0 || status === '0') {
    return 'info' // 待发布 - 灰色
  } else if (status === 1 || status === '1') {
    return 'warning' // 待审核 - 橙色
  } else if (status === 2 || status === '2') {
    return 'success' // 已发布 - 绿色
  }
  return 'info'
}

// 对话框相关状态
const jobDialogVisible = ref(false)
const jobDialogMode = ref<'create' | 'edit' | 'import'>('create')
const jobDialogId = ref<number>()
const jobDialogCompanyId = ref<number>()
const jobDialogParsedData = ref<any>()

// 发布预览对话框相关状态
const publishPreviewDialogVisible = ref(false)
const currentPreviewJob = ref<JobRequirement>()

// 微信公众号发布相关状态
const wechatPublishDialogVisible = ref(false)
const currentPublishJobId = ref<number>()

// 子组件引用
const jobWechatPreviewRef = ref()
const jobImportFormRef = ref()

// 标签选择对话框
const tagSelectDialogVisible = ref(false)
const currentEditJobId = ref<number>()
const selectedTagIds = ref<number[]>([])

// 海报生成对话框
const posterGenerateDialogVisible = ref(false)
const posterGenerateJobId = ref<number>()
const posterGenerateJobName = ref<string>()

// 岗位详情对话框
const jobDetailDialogVisible = ref(false)
const jobDetailJobId = ref<number>()

// 批量导入预览状态
const batchPreviewVisible = ref(false)
const batchPreviewResults = ref<any[]>([])

const handleViewDetail = (row: JobRequirement) => {
  if (!row.id) return
  jobDetailJobId.value = row.id
  jobDetailDialogVisible.value = true
}

const getList = async () => {
  loading.value = true
  try {
    const res = await getJobRequirementPage(queryParams)
    list.value = res.list
    total.value = res.total
  } catch (error) {
    console.error('获取职位需求列表失败:', error)
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

// 获取标签列表
const getTagList = async () => {
  tagLoading.value = true
  try {
    tagList.value = await getJobTagSimpleList()
  } catch (error) {
    console.error('获取标签列表失败:', error)
  } finally {
    tagLoading.value = false
  }
}

// 根据标签ID列表获取标签对象列表
const getTagsByIds = (tagIds: number[] | undefined): JobTag[] => {
  if (!tagIds || tagIds.length === 0) return []
  return tagList.value.filter(tag => tagIds.includes(tag.id!))
}

const handleFilter = () => {
  // 处理日期范围
  if (publishDateRange.value && publishDateRange.value.length === 2) {
    queryParams.publishStartTime = publishDateRange.value[0]
    queryParams.publishEndTime = publishDateRange.value[1]
  } else {
    queryParams.publishStartTime = undefined
    queryParams.publishEndTime = undefined
  }
  queryParams.page = 1
  getList()
}

const handleReset = () => {
  queryParams.positionName = ''
  queryParams.positionType = ''
  queryParams.companyInfoId = undefined
  queryParams.companyName = ''
  queryParams.publishStatus = undefined
  queryParams.publishStartTime = undefined
  queryParams.publishEndTime = undefined
  queryParams.tagId = undefined
  publishDateRange.value = null
  queryParams.page = 1
  getList()
}

const handleCreate = () => {
  jobDialogMode.value = 'create'
  jobDialogId.value = undefined
  jobDialogCompanyId.value = undefined
  jobDialogParsedData.value = undefined
  jobDialogVisible.value = true
}

const handleUpdate = (row: JobRequirement) => {
  jobDialogMode.value = 'edit'
  jobDialogId.value = row.id
  jobDialogCompanyId.value = row.companyInfoId
  jobDialogParsedData.value = undefined
  jobDialogVisible.value = true
}

// 处理发布按钮点击（打开预览对话框）
const handlePublishClick = (row: JobRequirement) => {
  currentPreviewJob.value = row
  publishPreviewDialogVisible.value = true
}

// 发布预览对话框成功回调
const handlePublishPreviewSuccess = () => {
  // 刷新列表
  getList()
}

// 关闭微信公众号发布对话框
const handleWechatPublishDialogClose = () => {
  wechatPublishDialogVisible.value = false
  currentPublishJobId.value = undefined
}

// 确认发布到微信公众号（调用子组件的方法）
const confirmPublishToWechat = async () => {
  try {
    // 检查子组件引用是否存在
    if (!jobWechatPreviewRef.value) {
      ElMessage.error('预览组件未初始化')
      return
    }

    // 直接调用子组件的 confirmPublishToWechat 方法
    const success = await jobWechatPreviewRef.value.confirmPublishToWechat()

    if (success) {
      wechatPublishDialogVisible.value = false
      ElMessage.success('发布到微信公众号成功')
    }
  } catch (error: any) {
    console.error('发布到微信公众号失败:', error)
    if (error !== 'cancel') {
      ElMessage.error('发布失败: ' + (error.message || '未知错误'))
    }
  }
}

const handlePublishToWechat = (rowOrJobId: JobRequirement | number) => {
  // 支持两种调用方式：从列表行传入 JobRequirement 对象，或从对话框传入 jobId 数字
  const jobId = typeof rowOrJobId === 'number' ? rowOrJobId : rowOrJobId.id
  if (!jobId) return

  currentPublishJobId.value = jobId
  wechatPublishDialogVisible.value = true
}

// 导入职位（Excel批量导入）
const handleImportExcel = () => {
  jobImportFormRef.value?.open()
}

// 处理Excel解析完成
const handleJobBatchParsed = (rows: any[]) => {
  batchPreviewResults.value = rows
  batchPreviewVisible.value = true
}

// 批量预览关闭
const handleBatchPreviewClose = () => {
  batchPreviewVisible.value = false
  batchPreviewResults.value = []
}

// 批量保存
const handleBatchPreviewSaved = async (items: any[]) => {
  if (!items || items.length === 0) return

  let successCount = 0
  let failCount = 0

  for (let i = 0; i < items.length; i++) {
    const item = items[i]
    try {
      // 拼接备注信息（department + Q1-Q4），与后端 parseRowToReqVO 行为一致
      const remarks: string[] = []
      if (item.department) remarks.push(`部门: ${item.department}`)
      if (item.q1) remarks.push(`Q1: ${item.q1}`)
      if (item.q2) remarks.push(`Q2: ${item.q2}`)
      if (item.q3) remarks.push(`Q3: ${item.q3}`)
      if (item.q4) remarks.push(`Q4: ${item.q4}`)
      const remarksSection = remarks.length > 0 ? '\n---\n【Excel备注信息】\n' + remarks.join('\n') : ''
      const finalDesc = (item.jobDescription || '') + remarksSection

      const jobData: any = {
        positionName: item.positionName,
        workLocation: item.workLocation,
        salaryRange: item.salaryRange,
        headcount: item.headcount,
        priority: item.priority,
        jobDescription: finalDesc,
        companyInfoId: item.companyId
      }
      await createJobRequirement(jobData)
      successCount++
    } catch (error: any) {
      failCount++
      console.error(`保存岗位 "${item.positionName}" 失败:`, error)
      ElMessage.error(`"${item.positionName}" 保存失败: ${error.message || '未知错误'}`)
    }
  }

  if (successCount > 0) {
    ElMessage.success(`成功导入 ${successCount} 个岗位`)
  }
  if (failCount > 0) {
    ElMessage.warning(`${failCount} 个岗位导入失败`)
  }

  batchPreviewVisible.value = false
  batchPreviewResults.value = []

  // 刷新列表
  if (successCount > 0) {
    getList()
  }
}

// 对话框成功回调
const handleJobDialogSuccess = () => {
  // 刷新列表
  getList()
}

// 删除职位
const handleDelete = (row: JobRequirement) => {
  if (!row.id) {
    ElMessage.warning('职位ID不存在')
    return
  }
  ElMessageBox.confirm(
    `确定要删除职位"${row.positionName}"吗？删除后将无法恢复。`,
    '删除确认',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    try {
      await deleteJobRequirement(row.id!)
      ElMessage.success('删除成功')
      getList() // 刷新列表
    } catch (error: any) {
      ElMessage.error(error.message || '删除失败')
    }
  }).catch(() => {
    // 用户取消删除
  })
}

// 打开标签选择对话框
const handleEditTags = async (row: JobRequirement) => {
  if (!row.id) return
  currentEditJobId.value = row.id
  // 获取当前职位的标签
  try {
    const tagIds = await getJobTagIds(row.id)
    selectedTagIds.value = tagIds || []
  } catch (error) {
    selectedTagIds.value = []
  }
  tagSelectDialogVisible.value = true
}

// 确认更新标签
const confirmUpdateTags = async () => {
  if (!currentEditJobId.value) return

  // 检查标签数量限制
  if (selectedTagIds.value.length > 5) {
    ElMessage.warning('每个职位最多关联5个标签')
    return
  }

  try {
    await updateJobTags(currentEditJobId.value, selectedTagIds.value)
    ElMessage.success('标签更新成功')
    tagSelectDialogVisible.value = false
    getList()
  } catch (error: any) {
    ElMessage.error(error.message || '更新失败')
  }
}

// 移除单个标签
const handleRemoveTag = async (row: JobRequirement, tagId: number) => {
  if (!row.id || !row.tagIds) return

  const newTagIds = row.tagIds.filter(id => id !== tagId)
  try {
    await updateJobTags(row.id, newTagIds)
    ElMessage.success('标签移除成功')
    getList()
  } catch (error: any) {
    ElMessage.error(error.message || '移除失败')
  }
}

// 打开海报生成对话框
const handleGeneratePoster = (row: JobRequirement) => {
  if (!row.id) {
    ElMessage.warning('职位ID不存在')
    return
  }
  posterGenerateJobId.value = row.id
  posterGenerateJobName.value = row.positionName
  posterGenerateDialogVisible.value = true
}

// 岗位标准化
const handleStandardize = async (row: JobRequirement) => {
  if (!row.id) {
    ElMessage.warning('职位ID不存在')
    return
  }
  try {
    await ElMessageBox.confirm(
      '将调用AI对岗位描述进行标准化处理，生成结构化岗位画像，确认继续？',
      '提示',
      { confirmButtonText: '确认', cancelButtonText: '取消', type: 'info' }
    )
    const standardizeLoading = ElLoading.service({
      lock: true,
      text: '正在调用AI进行岗位标准化，预计需要10-20秒，请稍候...',
      background: 'rgba(0, 0, 0, 0.7)'
    })
    try {
      await standardizePosition(row.id!)
      ElMessage.success('岗位标准化成功')
      getList()
    } finally {
      standardizeLoading.close()
    }
  } catch (error: any) {
    if (error !== 'cancel') {
      ElMessage.error(error.message || '标准化失败')
    }
  }
}

onMounted(() => {
  getList()
  getTagList()
})
</script>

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
          label-width="68px"
        >
          <el-form-item label="公司名称" prop="companyInfoId">
            <el-select
              v-model="queryParams.companyInfoId"
              filterable
              remote
              reserve-keyword
              placeholder="请输入公司名称搜索"
              :remote-method="remoteSearchCompany"
              :loading="companyLoading"
              clearable
              class="!w-240px"
            >
              <el-option label="全部" :value="undefined" />
              <el-option
                v-for="item in companyOptions"
                :key="item.id"
                :label="item.companyName"
                :value="item.id"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="职位名称" prop="positionName">
            <el-input
              v-model="queryParams.positionName"
              placeholder="请输入职位名称"
              clearable
              @keyup.enter="handleFilter"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="职位类型" prop="positionType">
            <el-select
              v-model="queryParams.positionType"
              placeholder="请选择职位类型"
              clearable
              class="!w-240px"
            >
              <el-option label="全部" value="" />
              <el-option
                v-for="item in positionTypeOptions"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="职位状态" prop="publishStatus">
            <el-select
              v-model="queryParams.publishStatus"
              placeholder="请选择职位状态"
              clearable
              class="!w-240px"
            >
              <el-option label="全部" :value="undefined" />
              <el-option
                v-for="item in publishStatusOptions"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="标签筛选" prop="tagId">
            <el-select
              v-model="queryParams.tagId"
              placeholder="请选择标签"
              clearable
              class="!w-240px"
            >
              <el-option label="全部" :value="undefined" />
              <el-option
                v-for="tag in tagList"
                :key="tag.id"
                :label="tag.name"
                :value="tag.id"
              >
                <el-tag :color="tag.color" style="color: #fff;" size="small">{{ tag.name }}</el-tag>
              </el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="发布日期" prop="publishDate">
            <el-date-picker
              v-model="publishDateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="YYYY-MM-DD"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item>
            <el-button @click="handleFilter"><Icon icon="ep:search" />搜索</el-button>
            <el-button @click="handleReset"><Icon icon="ep:refresh" />重置</el-button>
            <el-button
              type="primary"
              plain
              @click="handleCreate"
              v-hasPermi="['recruit:job-requirement:create']"
            >
              <Icon icon="ep:plus" /> 新增
            </el-button>
            <el-button
              type="primary"
              plain
              @click="handleImportExcel"
              v-hasPermi="['recruit:job-requirement:create']"
            >
              <Icon icon="ep:upload" /> 导入
            </el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>
      <ContentWrap>
        <el-table v-loading="loading" :data="list">
          <el-table-column label="ID" align="center" prop="id" min-width="80" />
          <el-table-column label="公司名称" align="center" prop="companyName" min-width="150" :show-overflow-tooltip="true" />
          <el-table-column label="职位名称" align="center" prop="positionName" min-width="120" :show-overflow-tooltip="true" />
          <el-table-column label="招聘人数" align="center" prop="headcount" min-width="80" />
          <el-table-column label="薪资范围" align="center" prop="salaryRange" min-width="120">
            <template #default="{ row }">
              <el-tag v-if="row.salaryRange === '面议'" type="info" size="small">面议</el-tag>
              <span v-else>{{ formatSalaryDisplay(row) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="职位类型" align="center" prop="positionType" min-width="100" />
          <el-table-column label="发布日期" align="center" min-width="100">
            <template #default="{row}">
              {{ row.publishDate ? formatDate(new Date(row.publishDate), 'YYYY-MM-DD') : '-' }}
            </template>
          </el-table-column>
          <el-table-column label="状态" align="center" min-width="80">
            <template #default="{row}">
              <el-tag :type="getPublishStatusType(row.publishStatus)">
                {{ translatePublishStatus(row.publishStatus) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="标签" align="center" min-width="200">
            <template #default="{row}">
              <div class="flex flex-wrap gap-1 items-center">
                <template v-if="row.tagIds && row.tagIds.length > 0">
                  <el-tag
                    v-for="tag in getTagsByIds(row.tagIds)"
                    :key="tag.id"
                    :color="tag.color"
                    closable
                    style="color: #fff;"
                    @close="handleRemoveTag(row, tag.id!)"
                  >
                    {{ tag.name }}
                  </el-tag>
                </template>
                <el-button
                  type="primary"
                  link
                  size="small"
                  @click="handleEditTags(row)"
                  v-hasPermi="['recruit:job-requirement:update']"
                >
                  <Icon icon="ep:plus" /> 添加
                </el-button>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" width="100" fixed="right">
            <template #default="{row}">
              <el-dropdown trigger="click">
                <el-button type="primary" link>
                  更多 <Icon icon="ep:arrow-down" />
                </el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click="handleViewDetail(row)">
                      <Icon icon="ep:view" class="mr-5px" /> 查看详情
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleUpdate(row)" v-hasPermi="['recruit:job-requirement:update']">
                      <Icon icon="ep:edit" class="mr-5px" /> 编辑
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleGeneratePoster(row)">
                      <Icon icon="ep:picture" class="mr-5px" /> 海报
                    </el-dropdown-item>
                    <el-dropdown-item @click="handlePublishClick(row)">
                      <Icon :icon="row.publishStatus === '2' ? 'ep:download' : 'ep:upload'" class="mr-5px" />
                      {{ row.publishStatus === '2' ? '下架' : '发布' }}
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleEditTags(row)" v-hasPermi="['recruit:job-requirement:update']">
                      <Icon icon="ep:price-tag" class="mr-5px" /> 编辑标签
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleStandardize(row)">
                      <Icon icon="ep:document-copy" class="mr-5px" /> 标准化
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleDelete(row)" v-hasPermi="['recruit:job-requirement:delete']" divided>
                      <span class="text-danger"><Icon icon="ep:delete" class="mr-5px" /> 删除</span>
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </template>
          </el-table-column>
        </el-table>
        <Pagination
          :total="total"
          v-model:page="queryParams.page"
          v-model:limit="queryParams.limit"
          @pagination="getList"
        />
      </ContentWrap>
    </el-col>
  </el-row>

    <!-- 职位对话框 -->
    <JobDialog
      v-model:visible="jobDialogVisible"
      :mode="jobDialogMode"
      :job-id="jobDialogId"
      :company-id="jobDialogCompanyId"
      :parsed-data="jobDialogParsedData"
      @success="handleJobDialogSuccess"
    />

    <!-- 岗位详情对话框 -->
    <JobDetailDialog
      :visible="jobDetailDialogVisible"
      :job-id="jobDetailJobId"
      @close="jobDetailDialogVisible = false; jobDetailJobId = undefined"
    />

    <!-- 发布预览对话框 -->
    <PublishPreviewDialog
      v-model:visible="publishPreviewDialogVisible"
      :job-data="currentPreviewJob"
      @success="handlePublishPreviewSuccess"
      @publishToWechat="handlePublishToWechat"
    />

    <!-- 发布到微信公众号对话框 -->
    <el-dialog
      v-model="wechatPublishDialogVisible"
      title="发布到微信公众号"
      width="80%"
      :before-close="handleWechatPublishDialogClose"
      destroy-on-close
    >
      <div>
        <div class="wechat-publish-section">
          <JobWechatPreview
            ref="jobWechatPreviewRef"
            :job-id="currentPublishJobId"
            @success="handleWechatPublishDialogClose"
          />
        </div>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleWechatPublishDialogClose">取消</el-button>
          <el-button
            type="primary"
            @click="confirmPublishToWechat"
          >
            确认发布
          </el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 标签选择对话框 -->
    <el-dialog
      v-model="tagSelectDialogVisible"
      title="选择标签"
      width="500px"
    >
      <div class="mb-4">
        <span class="text-gray-500 text-sm">已选择 {{ selectedTagIds.length }} 个标签（最多5个）</span>
      </div>
      <el-checkbox-group v-model="selectedTagIds" class="flex flex-wrap gap-2">
        <el-checkbox
          v-for="tag in tagList"
          :key="tag.id"
          :label="tag.id"
          :disabled="selectedTagIds.length >= 5 && !selectedTagIds.includes(tag.id!)"
        >
          <el-tag :color="tag.color" style="color: #fff;">{{ tag.name }}</el-tag>
        </el-checkbox>
      </el-checkbox-group>
      <template #footer>
        <el-button @click="tagSelectDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmUpdateTags">确定</el-button>
      </template>
    </el-dialog>

    <!-- 海报生成对话框 -->
    <PosterGenerateDialog
      v-model="posterGenerateDialogVisible"
      :job-id="posterGenerateJobId!"
      :job-name="posterGenerateJobName || ''"
    />

    <!-- Excel批量导入对话框 -->
    <JobImportForm ref="jobImportFormRef" @parsed-batch="handleJobBatchParsed" />

    <!-- 批量导入预览对话框 -->
    <JobBatchPreview
      :visible="batchPreviewVisible"
      :batch-results="batchPreviewResults"
      @close="handleBatchPreviewClose"
      @saved="handleBatchPreviewSaved"
    />
</template>
