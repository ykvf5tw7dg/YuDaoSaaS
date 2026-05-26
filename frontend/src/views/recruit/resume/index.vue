<template>
  <el-row :gutter="24">
    <el-col :span="24" :xs="24">
      <!-- 搜索 -->
      <ContentWrap>
        <el-form
          class="-mb-15px"
          :model="listQuery"
          ref="queryFormRef"
          :inline="true"
          label-width="68px"
        >
          <el-form-item label="姓名" prop="name">
            <el-input
              v-model="listQuery.name"
              placeholder="请输入姓名"
              clearable
              @keyup.enter="handleFilter"
              class="!w-180px"
            />
          </el-form-item>
          <el-form-item label="人才类别" prop="appliedPosition">
            <el-input
              v-model="listQuery.appliedPosition"
              placeholder="请输入人才类别"
              clearable
              @keyup.enter="handleFilter"
              class="!w-180px"
            />
          </el-form-item>
          <el-form-item label="毕业院校" prop="graduateSchool">
            <el-input
              v-model="listQuery.graduateSchool"
              placeholder="请输入毕业院校"
              clearable
              @keyup.enter="handleFilter"
              class="!w-180px"
            />
          </el-form-item>
          <el-form-item label="学历" prop="educationLevel">
            <el-select
              v-model="listQuery.educationLevel"
              placeholder="请选择学历"
              clearable
              class="!w-180px"
            >
              <el-option label="高中" value="高中" />
              <el-option label="大专" value="大专" />
              <el-option label="本科" value="本科" />
              <el-option label="硕士" value="硕士" />
              <el-option label="博士" value="博士" />
            </el-select>
          </el-form-item>
          <el-form-item label="专业" prop="major">
            <el-input
              v-model="listQuery.major"
              placeholder="请输入专业"
              clearable
              @keyup.enter="handleFilter"
              class="!w-180px"
            />
          </el-form-item>
          <el-form-item label="创建日期" prop="createTime">
            <el-date-picker
              v-model="createTimeRange"
              type="daterange"
              range-separator="-"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="YYYY-MM-DD"
              class="!w-220px"
              @change="handleCreateTimeChange"
            />
          </el-form-item>
          <el-form-item>
            <el-button @click="handleFilter"><Icon icon="ep:search" />搜索</el-button>
            <el-button @click="resetQuery"><Icon icon="ep:refresh" />重置</el-button>
            <el-button
              type="primary"
              plain
              @click="handleCreate"
              v-hasPermi="['recruit:resume:create']"
            >
              <Icon icon="ep:plus" /> 新增
            </el-button>
            <el-button
              type="warning"
              plain
              @click="handleImport"
              v-hasPermi="['recruit:resume:import']"
            >
              <Icon icon="ep:upload" /> 导入
            </el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>
      <ContentWrap>
        <el-table v-loading="listLoading" :data="list">
          <el-table-column label="ID" prop="id" align="center" min-width="60"/>
          <el-table-column label="姓名" prop="name" align="center" min-width="80"/>
          <el-table-column label="性别" prop="gender" align="center" min-width="60"/>
          <el-table-column label="联系电话" prop="phone" align="center" min-width="120"/>
          <el-table-column label="邮箱" prop="email" align="center" min-width="150" :show-overflow-tooltip="true"/>
          <el-table-column label="人才类别" prop="appliedPosition" align="center" min-width="120" :show-overflow-tooltip="true"/>
          <el-table-column label="毕业院校" prop="graduateSchool" align="center" min-width="150" :show-overflow-tooltip="true"/>
          <el-table-column label="学历" prop="educationLevel" align="center" min-width="80"/>
          <el-table-column label="专业" prop="major" align="center" min-width="100" :show-overflow-tooltip="true"/>
          <el-table-column label="附件" align="center" min-width="60">
            <template #default="{row}">
              <el-button
                v-if="row.resumeAttachment"
                type="primary"
                link
                @click="handlePreviewAttachment(row)"
              >
                预览
              </el-button>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column label="创建时间" prop="createTime" :formatter="dateFormatter" align="center" min-width="160"/>
          <el-table-column label="操作" align="center" width="100" fixed="right">
            <template #default="{row}">
              <el-dropdown trigger="click">
                <el-button type="primary" link>
                  更多 <Icon icon="ep:arrow-down" />
                </el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click="handleUpdate(row)">
                      <Icon icon="ep:edit" class="mr-5px" /> 编辑
                    </el-dropdown-item>
                    <el-dropdown-item @click="handlePreview(row)">
                      <Icon icon="ep:view" class="mr-5px" /> 预览
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleAnalyzeResume(row)">
                      <Icon icon="ep:cpu" class="mr-5px" /> AI解读
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleRecommendCompany(row)">
                      <Icon icon="ep:promotion" class="mr-5px" /> 推荐公司
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleRecommendPositions(row)">
                      <Icon icon="ep:star" class="mr-5px" /> 推荐岗位
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleStandardize(row)">
                      <Icon icon="ep:document-copy" class="mr-5px" /> 生成中英双语
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleDelete(row)" v-hasPermi="['recruit:resume:delete']" divided>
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
          v-model:page="listQuery.pageNo"
          v-model:limit="listQuery.pageSize"
          @pagination="getList"
        />
      </ContentWrap>
    </el-col>
  </el-row>
  <ResumeImportForm ref="importFormRef" @success="getList" @parsed="handleResumeParsed" @parsed-batch="handleResumeBatchParsed"/>
  
  <!-- 简历表单对话框 -->
  <ResumeFormDialog
    :visible="resumeFormDialogVisible"
    :title="resumeFormDialogTitle"
    :resume-id="currentResumeId"
    :is-edit="isEditMode"
    :parsed-data="parsedResumeData"
    :parsed-file="parsedResumeFile"
    :selected-job-id="selectedJobId"
    :selected-position-name="selectedPositionName"
    @close="handleResumeFormDialogClose"
    @success="handleResumeFormSuccess"
    @preview-attachment="handleFormDialogPreviewAttachment"
  />
  
  <!-- AI解读对话框 -->
  <ResumeAnalysisDialog
    :visible="analysisDialogVisible"
    :loading="analysisLoading"
    :resume-name="currentResume?.name || ''"
    :analysis-data="analysisData"
    @close="handleCloseAnalysisDialog"
  />
  
  <!-- 简历附件预览对话框 -->
  <ResumeAttachmentPreview
    v-model:visible="attachmentPreviewVisible"
    :resume-id="attachmentResumeId"
    :file-name="currentFileName"
    :name="currentResumeName"
    :applied-position="currentAppliedPosition"
    @close="handleCloseAttachmentPreview"
  />
  
  <!-- 简历预览对话框 -->
  <ResumePreview
    v-if="previewDialogVisible"
    :resume-data="previewResumeData"
    :resume-en="previewEnglishData"
    @close="handleClosePreviewDialog"
  />

  <!-- 推荐公司对话框 -->
  <CompanyRecommendDialog
    :visible="companyRecommendDialogVisible"
    :resume-id="currentRecommendResumeId"
    @close="companyRecommendDialogVisible = false; currentRecommendResumeId = undefined"
    @success="handleRecommendCompanySuccess"
  />

  <!-- 推荐岗位对话框 -->
  <PositionRecommendDialog
    :visible="positionRecommendDialogVisible"
    :resume-id="currentPositionRecommendResumeId"
    @close="positionRecommendDialogVisible = false; currentPositionRecommendResumeId = undefined"
  />
</template>

<script lang="ts" setup>
import {ref, reactive, onMounted} from 'vue'
import { useRoute } from 'vue-router'
import { dateFormatter } from '@/utils/formatTime'
import { ElMessage, ElLoading, ElMessageBox } from 'element-plus'
import Pagination from '@/components/Pagination/index.vue'
import ResumeImportForm from './ResumeImportForm.vue'
import ResumeAnalysisDialog from './components/ResumeAnalysisDialog.vue'
import ResumeAttachmentPreview from './components/ResumeAttachmentPreview.vue'
import ResumePreview from './components/ResumePreview.vue'
import ResumeFormDialog from './components/ResumeFormDialog.vue'
import CompanyRecommendDialog from './components/CompanyRecommendDialog.vue'
import PositionRecommendDialog from './components/PositionRecommendDialog.vue'
import {getResumePage, analyzeResume, getResume, deleteResume} from '@/api/recruit/resume'
import {getEnglishResume, standardizeResume} from '@/api/recruit/resume_en'
import type { ResumeAnalysisResponse } from '@/api/recruit/company/types'

const route = useRoute()
const list = ref([])
const total = ref(0)
const listLoading = ref(true)
const listQuery = reactive({
  pageNo: 1,
  pageSize: 20,
  name: undefined as string | undefined,
  appliedPosition: undefined as string | undefined,
  graduateSchool: undefined as string | undefined,
  educationLevel: undefined as string | undefined,
  major: undefined as string | undefined,
  createTimeStart: undefined as string | undefined,
  createTimeEnd: undefined as string | undefined
})

// 创建日期区间选择器的值
const createTimeRange = ref<[string, string] | null>(null)

// 处理创建日期区间变化
const handleCreateTimeChange = (val: [string, string] | null) => {
  if (val && val.length === 2) {
    listQuery.createTimeStart = val[0]
    listQuery.createTimeEnd = val[1]
  } else {
    listQuery.createTimeStart = undefined
    listQuery.createTimeEnd = undefined
  }
}

// 简历表单对话框相关状态
const resumeFormDialogVisible = ref(false)
const resumeFormDialogTitle = ref('')
const currentResumeId = ref<number | undefined>(undefined)
const isEditMode = ref(false)
const parsedResumeData = ref<any>(null)
const parsedResumeFile = ref<File | null>(null)  // 暂存导入的文件

// AI解读相关状态
const analysisDialogVisible = ref(false)
const analysisData = ref<ResumeAnalysisResponse | null>(null)
const analysisLoading = ref(false)
const currentResume = ref<any>(null)
const loadingInstance = ref<any>(null)

// 简历附件预览相关状态
const attachmentPreviewVisible = ref(false)
const attachmentResumeId = ref<number>(0)
const currentFileName = ref<string>('')
const currentResumeName = ref<string>('')
const currentAppliedPosition = ref<string>('')

// 简历预览对话框相关状态
const previewDialogVisible = ref(false)
const previewResumeData = ref<any>(null)
const previewEnglishData = ref<any>(null)
const previewLoading = ref(false)
const currentPreviewResumeId = ref<number>(0)

// 推荐公司相关状态
const companyRecommendDialogVisible = ref(false)
const currentRecommendResumeId = ref<number | undefined>(undefined)

// 推荐岗位相关状态
const positionRecommendDialogVisible = ref(false)
const currentPositionRecommendResumeId = ref<number | undefined>(undefined)

// 导入时关联的岗位信息
const selectedJobId = ref<number | undefined>(undefined)
const selectedPositionName = ref<string | undefined>(undefined)

const getList = () => {
  listLoading.value = true
  getResumePage(listQuery)
    .then(response => {
      if (response) {
        list.value = response.list || response.items || []
        total.value = response.total || 0
      } else {
        ElMessage.error('获取数据失败')
        list.value = []
        total.value = 0
      }
    })
    .catch(() => {
      ElMessage.error('获取数据失败')
      list.value = []
      total.value = 0
    })
    .finally(() => {
      listLoading.value = false
    })
}

const handleFilter = () => {
  listQuery.pageNo = 1
  getList()
}

/** 重置查询 */
const resetQuery = () => {
  listQuery.name = undefined
  listQuery.appliedPosition = undefined
  listQuery.graduateSchool = undefined
  listQuery.educationLevel = undefined
  listQuery.major = undefined
  listQuery.createTimeStart = undefined
  listQuery.createTimeEnd = undefined
  createTimeRange.value = null
  listQuery.pageNo = 1
  getList()
}

const handleCreate = () => {
  resumeFormDialogTitle.value = '新增简历'
  currentResumeId.value = undefined
  isEditMode.value = false
  resumeFormDialogVisible.value = true
}

/** 简历导入 */
const importFormRef = ref()
const handleImport = () => {
  importFormRef.value.open()
}

/** 处理简历解析结果（单文件，兼容旧逻辑） */
const handleResumeParsed = (parsedData: any, file?: File) => {
  // 解压三合一结构，只取中文部分给表单使用
  const dataToUse = parsedData?.chinese ? parsedData.chinese : parsedData
  // 打开ResumeFormDialog
  resumeFormDialogTitle.value = '新增简历（从文件导入）'
  currentResumeId.value = undefined
  isEditMode.value = false
  // 保存解析数据到临时变量，ResumeFormDialog会监听这个变化
  parsedResumeData.value = dataToUse
  parsedResumeFile.value = file || null  // 暂存导入的文件
  resumeFormDialogVisible.value = true
}

/**
 * 处理批量简历解析结果
 * 成功的文件依次打开表单让用户确认，失败的文件提示错误
 */
const handleResumeBatchParsed = (batchResults: any[]) => {
  if (!batchResults || batchResults.length === 0) return

  const successResults = batchResults.filter((r: any) => r.success)
  const failedResults = batchResults.filter((r: any) => !r.success)

  // 失败的文件通过 ElMessage 提示（已在 ResumeImportForm 中处理）

  // 成功的文件：打开第一个，其余存储到队列中
  if (successResults.length > 0) {
    // 将成功结果转换为可处理的格式
    batchQueue.value = successResults.map((r: any) => ({
      fileName: r.fileName,
      data: r.data?.chinese ? r.data.chinese : r.data,  // 解压三合一结构
      rawData: r.data,
      size: r.size,
      jobId: r.jobId,           // 关联岗位ID
      positionName: r.positionName  // 关联岗位名称
    }))

    currentBatchIndex.value = 0
    // 打开第一个成功的结果
    openNextBatchResult()
  }
}

/** 批量处理队列 */
const batchQueue = ref<any[]>([])
const currentBatchIndex = ref(0)
/** 批量保存中标记，防止关闭事件误触发批量跳过逻辑 */
const isBatchSaving = ref(false)

/** 打开队列中下一个成功的解析结果 */
const openNextBatchResult = () => {
  if (currentBatchIndex.value >= batchQueue.value.length) {
    // 全部处理完毕
    ElMessage.success(`全部 ${batchQueue.value.length} 份简历已处理完毕`)
    batchQueue.value = []
    return
  }

  const item = batchQueue.value[currentBatchIndex.value]
  resumeFormDialogTitle.value = `新增简历 - ${item.fileName}（${currentBatchIndex.value + 1}/${batchQueue.value.length}）`
  currentResumeId.value = undefined
  isEditMode.value = false
  parsedResumeData.value = item.data
  parsedResumeFile.value = null  // 批量模式暂不传递原始文件
  selectedJobId.value = item.jobId
  selectedPositionName.value = item.positionName
  resumeFormDialogVisible.value = true
}

const handleUpdate = (row: any) => {
  resumeFormDialogTitle.value = '编辑简历'
  currentResumeId.value = row.id
  isEditMode.value = true
  resumeFormDialogVisible.value = true
}

/** 简历表单对话框关闭 */
const handleResumeFormDialogClose = () => {
  // 清理解析数据和文件
  parsedResumeData.value = null
  parsedResumeFile.value = null

  // 如果是批量保存触发的关闭，不处理跳过逻辑
  if (isBatchSaving.value) {
    isBatchSaving.value = false
    resumeFormDialogVisible.value = false
    return
  }

  // 如果是在批量队列中且用户手动关闭，跳过当前并继续下一个
  if (batchQueue.value.length > 0 && currentBatchIndex.value < batchQueue.value.length) {
    ElMessage.info(`已跳过 "${batchQueue.value[currentBatchIndex.value]?.fileName}"`)
    currentBatchIndex.value++
    resumeFormDialogVisible.value = false
    // 使用 setTimeout 确保对话框完全关闭后再打开下一个
    setTimeout(() => {
      openNextBatchResult()
    }, 300)
  } else {
    resumeFormDialogVisible.value = false
  }
}

/** 简历表单对话框保存成功 */
const handleResumeFormSuccess = () => {
  // 清理解析数据和文件
  parsedResumeData.value = null
  parsedResumeFile.value = null

  // 如果是在批量处理队列中，移到下一个
  if (batchQueue.value.length > 0) {
    currentBatchIndex.value++
    // 标记为批量保存中，防止关闭事件误触发跳过逻辑
    isBatchSaving.value = true
    // 先关闭对话框，稍后在 openNextBatchResult 中重新打开
    resumeFormDialogVisible.value = false
    // 使用 setTimeout 确保对话框完全关闭后再打开下一个
    setTimeout(() => {
      isBatchSaving.value = false
      openNextBatchResult()
    }, 300)
  }

  getList()
}

/** 推荐公司 */
const handleRecommendCompany = (row: any) => {
  currentRecommendResumeId.value = row.id
  companyRecommendDialogVisible.value = true
}

/** 推荐公司成功 */
const handleRecommendCompanySuccess = () => {
  // 成功后可选刷新列表
}

/** 推荐岗位 */
const handleRecommendPositions = (row: any) => {
  currentPositionRecommendResumeId.value = row.id
  positionRecommendDialogVisible.value = true
}

/** 删除简历 */
const handleDelete = (row: any) => {
  if (!row.id) {
    ElMessage.warning('简历ID不存在')
    return
  }
  ElMessageBox.confirm(
    `确定要删除简历"${row.name}"吗？删除后将无法恢复。`,
    '删除确认',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    try {
      await deleteResume(row.id)
      ElMessage.success('删除成功')
      getList() // 刷新列表
    } catch (error: any) {
      ElMessage.error(error.message || '删除失败')
    }
  }).catch(() => {
    // 用户取消删除
  })
}

/** 预览简历 */
const handlePreview = async (row: any) => {
  previewLoading.value = true
  currentPreviewResumeId.value = row.id
  previewDialogVisible.value = true

  try {
    // 并行加载中文和英文简历
    const [zhRes, enRes] = await Promise.allSettled([
      getResume(row.id),
      getEnglishResume(row.id)
    ])

    if (zhRes.status === 'rejected') {
      ElMessage.error('获取简历详情失败')
      return
    }
    const res = zhRes.value

    // 解析JSON数组（重用preview.vue中的解析函数）
    const parseWorkExperienceArray = (workExperience: string) => {
      if (!workExperience) return []
      try {
        const parsed = JSON.parse(workExperience)
        if (Array.isArray(parsed)) {
          return parsed.map(item => ({
            company: item.company || '',
            position: item.position || '',
            duration: item.duration || ''
          }))
        }
        return []
      } catch {
        return []
      }
    }

    const parseEducationArray = (education: string) => {
      if (!education) return []
      try {
        const parsed = JSON.parse(education)
        if (Array.isArray(parsed)) {
          return parsed.map(item => ({
            school: item.school || '',
            degree: item.degree || '',
            major: item.major || '',
            start_date: item.start_date || '',
            end_date: item.end_date || '',
            description: item.description || ''
          }))
        }
        return []
      } catch {
        return []
      }
    }

    const parseProjectExperienceArray = (projectExperience: string) => {
      if (!projectExperience) return []
      try {
        const parsed = JSON.parse(projectExperience)
        if (Array.isArray(parsed)) {
          return parsed.map(item => ({
            name: item.name || '',
            role: item.role || '',
            description: item.description || '',
            start_date: item.start_date || '',
            end_date: item.end_date || '',
            technologies: Array.isArray(item.technologies) ? item.technologies.join(', ') : ''
          }))
        }
        return []
      } catch {
        return []
      }
    }

    const parseArrayField = (field: string) => {
      if (!field) return []
      try {
        const parsed = JSON.parse(field)
        if (Array.isArray(parsed)) {
          return parsed
        }
        return []
      } catch {
        return []
      }
    }

    // 将API返回的数据转换为ResumePreview组件需要的格式
    previewResumeData.value = {
      id: res.id,
      name: res.name || '',
      gender: res.gender || '',
      birthDate: res.birthDate || '',
      appliedPosition: res.appliedPosition || '',
      graduateSchool: res.graduateSchool || '',
      graduationDate: res.graduationDate || '',
      educationLevel: res.educationLevel || '',
      major: res.major || '',
      phone: res.phone || '',
      email: res.email || '',
      workExperiences: parseWorkExperienceArray(res.workExperience),
      educations: parseEducationArray(res.education),
      projectExperiences: parseProjectExperienceArray(res.projectExperience),
      skillsList: parseArrayField(res.skills),
      certificationsList: parseArrayField(res.certifications),
      researchAchievementsList: parseArrayField(res.researchAchievements)
    }

    // 加载英文数据
    if (enRes.status === 'fulfilled' && enRes.value) {
      previewEnglishData.value = enRes.value
    } else {
      previewEnglishData.value = null
    }
  } catch (error) {
    ElMessage.error('获取简历详情失败')
  } finally {
    previewLoading.value = false
  }
}

/** AI解读简历 */
const handleAnalyzeResume = (row: any) => {
  // 显示全屏加载对话框
  loadingInstance.value = ElLoading.service({
    lock: true,
    text: '正在分析简历，预计需要3分钟，请稍候...',
    background: 'rgba(0, 0, 0, 0.7)'
  })
  
  analysisLoading.value = true
  currentResume.value = row
  analyzeResume(row.id)
    .then(response => {
      analysisData.value = response
      analysisDialogVisible.value = true
    })
    .catch(() => {
      ElMessage.error('AI解读失败')
    })
    .finally(() => {
      // 关闭全屏加载对话框
      if (loadingInstance.value) {
        loadingInstance.value.close()
        loadingInstance.value = null
      }
      analysisLoading.value = false
    })
}

/** 关闭AI解读对话框 */
const handleCloseAnalysisDialog = () => {
  analysisDialogVisible.value = false
  analysisData.value = null
  currentResume.value = null
}

/** 预览简历附件 */
const handlePreviewAttachment = async (row: any) => {
  if (!row.resumeAttachment) {
    ElMessage.warning('该简历没有附件')
    return
  }

  const fileName = `${row.resumeAttachment}`
  const ext = fileName.split('.').pop()?.toLowerCase()
  
  // 只支持 PDF 文件预览
  if (ext === 'pdf' || ext === 'doc' || ext === 'docx') {
    attachmentResumeId.value = row.id
    currentFileName.value = fileName
    currentResumeName.value = row.name
    currentAppliedPosition.value = row.appliedPosition
    attachmentPreviewVisible.value = true
  } else {
    // 非 PDF 文件提示不支持预览
    ElMessage.warning('仅支持 PDF、DOC、DOCX 文件预览，该文件格式不支持在线预览')
  }
}

/** 关闭简历附件预览对话框 */
const handleCloseAttachmentPreview = () => {
  attachmentPreviewVisible.value = false
  attachmentResumeId.value = 0
  currentFileName.value = ''
  currentResumeName.value = ''
  currentAppliedPosition.value = ''
}

/** 处理简历表单对话框中的附件预览请求 */
const handleFormDialogPreviewAttachment = (resumeId: number, fileName: string, name?: string, appliedPosition?: string) => {
  if (!fileName) {
    ElMessage.warning('该简历没有附件')
    return
  }

  const ext = fileName.split('.').pop()?.toLowerCase()

  // 只支持 PDF 文件预览
  if (ext === 'pdf' || ext === 'doc' || ext === 'docx') {
    attachmentResumeId.value = resumeId
    currentFileName.value = fileName
    currentResumeName.value = name || ''
    currentAppliedPosition.value = appliedPosition || ''
    attachmentPreviewVisible.value = true
  } else {
    // 非 PDF 文件提示不支持预览
    ElMessage.warning('仅支持 PDF、DOC、DOCX 文件预览，该文件格式不支持在线预览')
  }
}

/** 关闭简历预览对话框 */
const handleClosePreviewDialog = () => {
  previewDialogVisible.value = false
  previewResumeData.value = null
  previewEnglishData.value = null
  currentPreviewResumeId.value = 0
}

/** 生成中英双语（旧简历按需转换） */
const handleStandardize = async (row: any) => {
  try {
    await ElMessageBox.confirm(
      '将调用AI对简历进行中英双语标准化处理，确认继续？',
      '提示',
      { confirmButtonText: '确认', cancelButtonText: '取消', type: 'info' }
    )
    // 显示全屏加载提示
    const standardizeLoading = ElLoading.service({
      lock: true,
      text: '正在生成简历，请稍候...',
      background: 'rgba(0, 0, 0, 0.7)'
    })
    try {
      await standardizeResume(row.id)
      ElMessage.success('标准化完成')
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

onMounted(async () => {
  await getList()
  // 处理路由参数中的 resumeId，自动打开简历详情
  const resumeId = route.query.resumeId
  if (resumeId) {
    // 等待列表加载完成后，查找并打开对应的简历详情
    const id = Number(resumeId)
    if (!isNaN(id)) {
      handlePreview({ id })
    }
  }
})
</script>

<style scoped>
.app-container{
  padding: 0px;
}
.filter-container {
  margin-bottom: 20px;
}

.filter-item {
  margin-right: 10px;
}

.text-danger {
  color: var(--el-color-danger);
}
</style>
