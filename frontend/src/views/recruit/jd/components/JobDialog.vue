<template>
  <el-dialog
    :title="dialogTitle"
    v-model="dialogVisible"
    width="80%"
    :before-close="handleClose"
    destroy-on-close
    class="job-dialog"
  >
    <div v-loading="loading">
      <el-tabs v-model="activeTab" class="dialog-tabs">

        <!-- 职位信息标签页 -->
        <el-tab-pane label="职位信息" name="position">
          <el-form ref="positionFormRef" :model="jdData" :rules="rules" label-width="120px">
            <el-card shadow="never" class="section-card">
              <template #header>
                <div class="section-header">
                  <span class="section-title">职位基本信息</span>
                </div>
              </template>

              <div class="form-grid">
                <el-form-item label="职位名称" prop="positionName">
                  <el-input v-model="jdData.positionName" placeholder="请输入职位名称"/>
                </el-form-item>

                <el-form-item label="招聘人数" prop="headcount">
                  <el-input v-model="jdData.headcount" placeholder="请输入招聘人数"/>
                </el-form-item>

                <el-form-item label="薪资范围" prop="salaryRange" class="span-two">
                  <el-checkbox v-model="isNegotiable" label="面议" @change="onNegotiableChange" />
                  <div v-if="!isNegotiable" class="salary-input-group" style="display: flex; align-items: center; gap: 8px; margin-top: 8px;">
                    <el-select v-model="jdData.salaryMin" placeholder="最低薪资" style="width: 120px" clearable @change="onSalaryMinChange">
                      <el-option v-for="item in salaryOptions" :key="item" :label="`${item}K`" :value="item"/>
                    </el-select>
                    <span>-</span>
                    <el-select v-model="jdData.salaryMax" placeholder="最高薪资" style="width: 120px" clearable @change="onSalaryMaxChange">
                      <el-option v-for="item in salaryOptions" :key="item" :label="`${item}K`" :value="item"/>
                    </el-select>
                    <el-select v-model="jdData.salaryMonths" placeholder="薪期" style="width: 100px" clearable>
                      <el-option v-for="m in monthsOptions" :key="m" :label="`${m}薪`" :value="m"/>
                    </el-select>
                  </div>
                </el-form-item>

                <el-form-item label="优先级" prop="priority">
                  <el-input v-model="jdData.priority" placeholder="请输入优先级"/>
                </el-form-item>

                <el-form-item label="职位类型" prop="positionType">
                  <el-input v-model="jdData.positionType" placeholder="请输入职位类型"/>
                </el-form-item>
                <el-form-item label="上班时间">
                  <el-input v-model="jdData.workTime" placeholder="请输入上班时间"/>
                </el-form-item>
                <el-form-item label="工作地点" class="span-two">
                  <el-input v-model="jdData.workLocation" placeholder="请输入工作地点"/>
                </el-form-item>
              </div>

              <div class="form-column">
                <el-form-item label="职位亮点">
                  <el-input
                    type="textarea"
                    v-model="jdData.jobHighlights"
                    placeholder="请输入职位亮点"
                    :rows="4"
                  />
                </el-form-item>
                <el-form-item label="职位描述">
                  <el-input
                    type="textarea"
                    v-model="jdData.jobDescription"
                    placeholder="请输入职位描述"
                    :rows="6"
                  />
                </el-form-item>

                <el-form-item label="职位标签">
                  <div class="flex flex-wrap gap-2 items-center">
                    <el-tag
                      v-for="tag in tagList.filter(t => selectedTagIds.includes(t.id!))"
                      :key="tag.id"
                      :color="tag.color"
                      closable
                      style="color: #fff;"
                      @close="selectedTagIds = selectedTagIds.filter(id => id !== tag.id)"
                    >
                      {{ tag.name }}
                    </el-tag>
                    <el-select
                      v-model="selectedTagIds"
                      multiple
                      placeholder="选择标签"
                      class="!w-48"
                      :disabled="selectedTagIds.length >= 5"
                    >
                      <el-option
                        v-for="tag in tagList.filter(t => !selectedTagIds.includes(t.id!))"
                        :key="tag.id"
                        :label="tag.name"
                        :value="tag.id!"
                      >
                        <el-tag :color="tag.color" style="color: #fff;" size="small">{{ tag.name }}</el-tag>
                      </el-option>
                    </el-select>
                    <span class="text-gray-400 text-sm">{{ selectedTagIds.length }}/5</span>
                  </div>
                </el-form-item>

              </div>
            </el-card>
          </el-form>
        </el-tab-pane>

        <!-- 任职要求标签页 -->
        <el-tab-pane label="任职要求" name="requirements">
          <el-form ref="requirementsFormRef" :model="jdData" :rules="rules" label-width="120px">
            <el-card shadow="never" class="section-card">
              <template #header>
                <div class="section-header">
                  <span class="section-title">职位任职信息</span>
                </div>
              </template>

              <div class="form-grid">
                <el-form-item label="工作年限" prop="workExperience">
                  <el-select v-model="jdData.workExperience" placeholder="请选择工作年限" style="width: 100%">
                    <el-option
                      v-for="option in experienceOptions"
                      :key="option.value"
                      :label="option.label"
                      :value="option.value"
                    />
                  </el-select>
                </el-form-item>

                <el-form-item label="学历要求" prop="educationRequirement">
                  <el-select v-model="jdData.educationRequirement" placeholder="请选择学历要求" style="width: 100%">
                    <el-option
                      v-for="option in educationOptions"
                      :key="option.value"
                      :label="option.label"
                      :value="option.value"
                    />
                  </el-select>
                </el-form-item>

                <el-form-item label="专业要求">
                  <el-input v-model="jdData.majorRequirement" placeholder="请输入专业要求"/>
                </el-form-item>
              </div>
              <div class="form-column">
                <el-form-item label="任职要求" prop="jobRequirements">
                  <el-input
                    type="textarea"
                    v-model="jdData.jobRequirements"
                    placeholder="请输入任职要求"
                    :rows="4"
                  />
                </el-form-item>
                <el-form-item label="岗位职责">
                  <el-input
                    type="textarea"
                    v-model="jdData.jobResponsibilities"
                    placeholder="请输入岗位职责"
                    :rows="4"
                  />
                </el-form-item>
                <el-form-item label="其他要求">
                  <el-input
                    type="textarea"
                    v-model="jdData.otherRequirements"
                    placeholder="请输入其他要求"
                    :rows="3"
                  />
                </el-form-item>
              </div>
            </el-card>
          </el-form>
        </el-tab-pane>

        <!-- 公司信息标签页（localMode下隐藏） -->
        <el-tab-pane v-if="!props.localMode" label="公司信息" name="company">
          <el-form ref="companyFormRef" :model="companyData" :rules="companyRules" label-width="120px">
            <el-card shadow="never" class="section-card">
              <template #header>
                <div class="section-header">
                  <span class="section-title">公司信息</span>
                </div>
              </template>

              <div class="form-grid">
                <el-form-item label="公司名称" prop="companyName">
                  <el-input
                    v-model="companyData.companyName"
                    placeholder="请输入公司名称，按回车或点击查询图标搜索"
                    @keyup.enter="handleCompanySearch"
                    clearable
                    :disabled="companySearchLoading"
                  >
                    <template #append>
                      <el-button
                        :icon="Search"
                        @click="handleCompanySearch"
                        :loading="companySearchLoading"
                      />
                    </template>
                  </el-input>
                </el-form-item>

                <el-form-item label="隐藏公司名称">
                  <el-switch
                    v-model="jdData.hideCompanyName"
                    active-text="隐藏"
                    inactive-text="显示"
                  />
                  <div class="text-gray-400 text-xs mt-1">启用后，发布时将不显示公司名称</div>
                </el-form-item>

                <el-form-item label="成立时间">
                  <el-input v-model="companyData.establishedDate" placeholder="请输入成立时间"/>
                </el-form-item>

                <el-form-item label="公司规模" prop="companySizeId">
                  <el-select v-model="companyData.companySizeId" placeholder="请选择公司规模" style="width: 100%">
                    <el-option
                      v-for="dict in getIntDictOptions(DICT_TYPE.RECRUIT_COMPANY_SIZE)"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    />
                  </el-select>
                </el-form-item>

                <el-form-item label="简历邮箱">
                  <el-input v-model="companyData.resumeEmail" placeholder="请输入简历邮箱"/>
                </el-form-item>

                <el-form-item label="联系方式">
                  <el-input v-model="companyData.contactInfo" placeholder="请输入联系方式"/>
                </el-form-item>

                <el-form-item label="所在行业" prop="industryId">
                  <el-select v-model="companyData.industryId" placeholder="请选择所在行业" style="width: 100%">
                    <el-option
                      v-for="dict in getIntDictOptions(DICT_TYPE.RECRUIT_COMPANY_INDUSTRY)"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    />
                  </el-select>
                </el-form-item>

                <el-form-item label="公司地址" class="span-two">
                  <el-input v-model="companyData.address" placeholder="请输入公司地址" style="width: 200%"/>
                </el-form-item>
              </div>

              <div class="form-column">
                <el-form-item label="核心优势">
                  <el-input
                    type="textarea"
                    v-model="companyData.coreAdvantages"
                    placeholder="请输入核心优势"
                    :rows="3"
                  />
                </el-form-item>

                <el-form-item label="公司简介">
                  <el-input
                    type="textarea"
                    v-model="companyData.companyIntro"
                    placeholder="请输入公司简介"
                    :rows="4"
                  />
                </el-form-item>
              </div>
            </el-card>
          </el-form>
        </el-tab-pane>
      </el-tabs>

      <!-- 操作按钮 -->
      <div class="action-buttons">
        <el-button type="primary" @click="submit" :loading="loading">
          {{ props.localMode ? '保存' : (isEdit ? '更新职位' : '创建职位') }}
        </el-button>
        <el-button v-if="!props.localMode" @click="handleSaveDraft">暂存</el-button>
        <el-button @click="handleClose">取消</el-button>
      </div>
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import {ref, computed, onMounted, watch, nextTick} from 'vue'
import {ElMessage, ElMessageBox} from 'element-plus'
import {Search} from '@element-plus/icons-vue'
import {
  createJobRequirement,
  getJobRequirement,
  updateJobRequirement,
  createJob,
  getJobTagIds,
  updateJobTags
} from '@/api/recruit/job_requirement'
import {getJobTagSimpleList} from '@/api/recruit/job-tag'
import {CompanyVO, getCompany, updateCompany, searchCompany} from '@/api/recruit/company'
import type {JobRequirement} from '@/api/recruit/job_requirement/types'
import type {JobTag} from '@/api/recruit/job-tag/types'
import {getDictOptions, DICT_TYPE, getIntDictOptions} from '@/utils/dict'

interface Props {
  visible: boolean
  mode?: 'create' | 'edit' | 'import'
  jobId?: number
  companyId?: number
  parsedData?: any
  localMode?: boolean
  localFormData?: any
}

const props = withDefaults(defineProps<Props>(), {
  mode: 'create',
  visible: false,
  localMode: false
})

const emit = defineEmits<{
  (e: 'update:visible', value: boolean): void
  (e: 'success'): void
  (e: 'close'): void
  (e: 'local-saved', data: any): void
}>()

// 对话框可见性
const dialogVisible = computed({
  get() {
    return props.visible
  },
  set(value) {
    emit('update:visible', value)
  }
})

// 对话框标题
const dialogTitle = computed(() => {
  if (props.localMode) {
    return `编辑岗位 - ${jdData.value.positionName || '未命名'}`
  }
  switch (props.mode) {
    case 'edit':
      return '编辑职位需求'
    case 'import':
      return '导入职位'
    default:
      return '新增职位需求'
  }
})

// 是否是编辑模式
const isEdit = computed(() => props.mode === 'edit')

const loading = ref(false)

// 公司查询加载状态
const companySearchLoading = ref(false)

// 薪资档位预设（单位：K/月）
const salaryOptions = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 25, 30, 35, 40, 45, 50, 60, 70, 80, 90, 100]

// 薪期选项
const monthsOptions = [12, 13, 14, 15, 16, 17, 18]

// 面议 checkbox 状态
const isNegotiable = ref(false)

// 当前激活的标签页
const activeTab = ref('position')

// 表单引用
const companyFormRef = ref()
const positionFormRef = ref()
const requirementsFormRef = ref()

const companyData = ref<CompanyVO>({
  companyIntro: "",
  companyName: "",
  companySizeId: undefined,
  contactInfo: "",
  coreAdvantages: "",
  establishedDate: "",
  id: 0,
  industryId: undefined,
  resumeEmail: "",
  address: ""
})

const jdData = ref<JobRequirement>({
  positionName: '',
  headcount: '',
  salaryRange: '',
  salaryMin: null,
  salaryMax: null,
  salaryMonths: 12,
  priority: '',
  jobDescription: '',
  positionType: '',
  companyInfoId: undefined,
  // 岗位任职信息字段
  workExperience: '',
  educationRequirement: '',
  majorRequirement: '',
  jobRequirements: '',
  jobResponsibilities: '',
  otherRequirements: '',
  // 职位亮点/安排字段
  jobHighlights: '',
  workTime: '',
  workLocation: ''
})

// 表单验证规则
const validateSalaryRange = (_rule: any, _value: any, callback: any) => {
  const { salaryMin, salaryMax, salaryRange } = jdData.value
  if (salaryRange === '面议') return callback()
  if (!salaryMin || !salaryMax) return callback(new Error('请选择薪资范围'))
  if (salaryMin > salaryMax) return callback(new Error('最低薪资不能大于最高薪资'))
  if (salaryMax > salaryMin * 2) return callback(new Error('最高薪资不能超过最低薪资的2倍'))
  callback()
}

// 选最低薪资时，自动调整最高薪资为高一档
const onSalaryMinChange = (val: number | null) => {
  if (val == null) return
  if (jdData.value.salaryMax == null || jdData.value.salaryMax < val) {
    const idx = salaryOptions.indexOf(val)
    if (idx >= 0 && idx < salaryOptions.length - 1) {
      jdData.value.salaryMax = salaryOptions[idx + 1]
    } else if (idx >= 0) {
      jdData.value.salaryMax = val
    }
  }
  positionFormRef.value?.validateField('salaryRange')
}

// 选最高薪资时，自动调整最低薪资为低一档
const onSalaryMaxChange = (val: number | null) => {
  if (val == null) return
  if (jdData.value.salaryMin == null || jdData.value.salaryMin > val) {
    const idx = salaryOptions.indexOf(val)
    if (idx > 0) {
      jdData.value.salaryMin = salaryOptions[idx - 1]
    } else {
      jdData.value.salaryMin = val
    }
  }
  positionFormRef.value?.validateField('salaryRange')
}

// 面议 checkbox 变化处理
const onNegotiableChange = (val: boolean) => {
  if (val) {
    // 选中面议：清空结构化字段，设 salaryRange 为"面议"
    jdData.value.salaryMin = null
    jdData.value.salaryMax = null
    jdData.value.salaryMonths = null
    jdData.value.salaryRange = '面议'
  } else {
    // 取消面议：恢复默认
    jdData.value.salaryMin = null
    jdData.value.salaryMax = null
    jdData.value.salaryMonths = 12
    jdData.value.salaryRange = ''
  }
  positionFormRef.value?.validateField('salaryRange')
}

// 解析 salaryRange 字符串为结构化数据
const parseSalaryRangeString = (str: string) => {
  if (!str || str === '面议') return null
  const match = str.match(/^(\d+)(?:-(\d+))?[Kk]?(?:·(\d+)薪)?$/)
  if (match) {
    return {
      min: parseInt(match[1], 10),
      max: match[2] ? parseInt(match[2], 10) : null,
      months: match[3] ? parseInt(match[3], 10) : 12
    }
  }
  return null
}

// 表单验证规则
const rules = {
  positionName: [{required: true, message: '请输入职位名称', trigger: 'blur'}],
  headcount: [{required: true, message: '请输入招聘人数', trigger: 'blur'}],
  salaryRange: [{ validator: validateSalaryRange, trigger: 'change' }],
  priority: [{required: true, message: '请输入优先级', trigger: 'blur'}],
  positionType: [{required: true, message: '请输入职位类型', trigger: 'blur'}],
  workExperience: [{required: true, message: '请选择工作年限', trigger: 'change'}],
  educationRequirement: [{required: true, message: '请选择学历要求', trigger: 'change'}],
  jobRequirements: [{required: true, message: '请输入任职要求', trigger: 'blur'}]
}

// 公司信息验证规则
const companyRules = {
  companyName: [{required: true, message: '请输入公司名称', trigger: 'blur'}],
  industryId: [{required: true, message: '请选择所在行业', trigger: 'change'}],
  companySizeId: [{required: true, message: '请选择公司规模', trigger: 'change'}]
}

// 下拉选项
const experienceOptions = [
  {label: '不限', value: '不限'},
  {label: '1年以内', value: '1年以内'},
  {label: '1-3年', value: '1-3年'},
  {label: '3-5年', value: '3-5年'},
  {label: '5年以上', value: '5年以上'}
]

// 学历选项 - 从系统字典 education_level 加载
const educationOptions = ref<Array<{ label: string, value: string }>>([])

// 标签相关
const tagList = ref<JobTag[]>([])
const selectedTagIds = ref<number[]>([])

// 加载学历字典
const loadEducationDict = async () => {
  const dictOptions = getDictOptions('education_level')
  // 转换字典格式为 Element Plus 需要的格式
  educationOptions.value = dictOptions.map(item => ({
    label: item.label,
    value: item.value
  }))
}

// 加载标签列表
const loadTagList = async () => {
  try {
    tagList.value = await getJobTagSimpleList()
  } catch (error) {
    console.error('加载标签列表失败:', error)
  }
}

// 提交表单
const submit = async () => {
  // localMode: only emit form data, no API calls
  if (props.localMode) {
    // Validate position form
    const positionFormValid = await positionFormRef.value?.validate().catch(() => false)
    const requirementsFormValid = await requirementsFormRef.value?.validate().catch(() => false)
    if (!positionFormValid || !requirementsFormValid) {
      ElMessage.error('请完善职位需求信息')
      return
    }
    emit('local-saved', jdData.value)
    dialogVisible.value = false
    return
  }
  // 验证公司信息表单
  const companyFormValid = await companyFormRef.value?.validate().catch(() => false)
  if (isEdit.value && !companyFormValid) {
    ElMessage.error('请完善公司信息')
    return
  }

  // 验证职位信息表单
  const positionFormValid = await positionFormRef.value?.validate().catch(() => false)
  // 验证任职要求表单
  const requirementsFormValid = await requirementsFormRef.value?.validate().catch(() => false)

  if (!positionFormValid || !requirementsFormValid) {
    ElMessage.error('请完善职位需求信息')
    return
  }

  // 验证标签数量
  if (selectedTagIds.value.length > 5) {
    ElMessage.error('每个职位最多关联5个标签')
    return
  }

  loading.value = true
  try {
    let jobId: number | undefined
    if (isEdit.value && props.jobId) {
      // 更新职位需求
      const updateData = {
        ...jdData.value,
        id: props.jobId
      }
      await updateJobRequirement(props.jobId, updateData)
      jobId = props.jobId

      // 如果存在公司信息ID，更新公司信息
      if (jdData.value.companyInfoId) {
        const companyUpdateData: CompanyVO = {
          ...companyData.value,
          id: companyData.value.id,
        }
        await updateCompany(companyUpdateData, jdData.value.companyInfoId)
      }

      // 更新标签
      await updateJobTags(props.jobId, selectedTagIds.value)

      // 提交成功后清除暂存数据
      localStorage.removeItem(getDraftKey())
      ElMessage.success('更新成功')
      emit('success')
      dialogVisible.value = false
    } else {
      // 创建新职位
      if (!jdData.value.companyInfoId) {
        // 创建新公司和职位
        const jobData = {
          jobRequirements: [jdData.value],
          companyInfo: companyData.value
        }
        const res = await createJob(jobData)
        jobId = res?.id
        ElMessage.success('创建职位成功')
      } else {
        // 使用现有公司创建职位需求
        const res = await createJobRequirement(jdData.value)
        jobId = res?.id
        ElMessage.success('创建职位需求成功')
      }

      // 创建成功后更新标签
      if (jobId && selectedTagIds.value.length > 0) {
        await updateJobTags(jobId, selectedTagIds.value)
      }

      // 提交成功后清除暂存数据
      localStorage.removeItem(getDraftKey())
      emit('success')
      dialogVisible.value = false
    }
  } catch (error) {
    console.error('提交职位需求失败:', error)
    ElMessage.error('提交失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

// 检查公司名称是否存在
const checkCompanyExists = async (companyName: string) => {
  try {
    let companies = await searchCompany(companyName)
    if (companies.list) {
      companies = companies.list
    }
    return companies || []
  } catch (error) {
    console.error('查询公司失败:', error)
    return []
  }
}

// 填充公司信息
const fillCompanyData = (company: CompanyVO) => {
  // 填充公司信息
  companyData.value = {
    ...companyData.value, // 保留当前表单中可能已填写的其他字段
    ...company, // 用查询到的公司信息覆盖
    id: company.id // 确保ID正确
  }

  // 设置公司ID到职位数据中
  jdData.value.companyInfoId = company.id
}

// 处理公司查询
const handleCompanySearch = async () => {
  const companyName = companyData.value.companyName?.trim()

  if (!companyName) {
    ElMessage.warning('请输入公司名称')
    return
  }

  // 防止重复查询
  if (companySearchLoading.value) {
    return
  }

  companySearchLoading.value = true

  try {
    const companies = await checkCompanyExists(companyName)

    if (companies.length === 0) {
      ElMessage.info(`未找到与"${companyName}"匹配的公司，请创建新公司`)
    } else if (companies.length === 1) {
      // 只有一家公司，自动填充
      const company = companies[0]
      fillCompanyData(company)
      ElMessage.success(`已自动填充公司信息: ${company.companyName}`)
    } else {
      // 多家公司，显示选择对话框
      await ElMessageBox.confirm(
        `发现 ${companies.length} 个同名公司，是否选择其中一个？`,
        '发现同名公司',
        {
          confirmButtonText: '选择公司',
          cancelButtonText: '创建新公司',
          type: 'warning',
          distinguishCancelAndClose: true
        }
      )

      // 这里可以扩展为显示公司选择列表
      ElMessage.info('公司选择功能待扩展')
    }
  } catch (error) {
    console.error('查询公司失败:', error)
    ElMessage.error('查询公司失败，请稍后重试')
  } finally {
    companySearchLoading.value = false
  }
}

// 关闭对话框
const handleClose = () => {
  dialogVisible.value = false
  emit('close')
}

// 获取暂存数据的 localStorage key
const getDraftKey = () => {
  return isEdit.value && props.jobId ? `job_draft_${props.jobId}` : 'job_draft_new'
}

// 暂存表单数据
const handleSaveDraft = () => {
  const draftKey = getDraftKey()
  const draftData = {
    timestamp: Date.now(),
    jdData: jdData.value,
    companyData: companyData.value,
    selectedTagIds: selectedTagIds.value
  }
  localStorage.setItem(draftKey, JSON.stringify(draftData))
  ElMessage.success('已暂存')
}

// 检查并恢复暂存数据
const checkAndRestoreDraft = async (serverUpdateTime?: string) => {
  const draftKey = getDraftKey()
  const draftStr = localStorage.getItem(draftKey)
  
  if (!draftStr) return
  
  try {
    const draftData = JSON.parse(draftStr)
    
    // 编辑模式：比较暂存数据的 timestamp 和服务器返回的 updateTime
    if (isEdit.value && serverUpdateTime) {
      const serverTime = new Date(serverUpdateTime).getTime()
      // 只有当本地暂存数据比服务器更新时间更新时才提示
      if (draftData.timestamp <= serverTime) {
        // 服务器数据更新，不提示恢复
        return
      }
    }
    
    // 询问用户是否加载暂存数据
    await ElMessageBox.confirm(
      '发现本地有较新的暂存数据，是否加载？',
      '提示',
      {
        confirmButtonText: '加载',
        cancelButtonText: '取消',
        type: 'info'
      }
    )
    
    // 用户确认后恢复数据
    if (draftData.jdData) {
      jdData.value = draftData.jdData
      // 恢复面议 checkbox 状态
      isNegotiable.value = jdData.value.salaryRange === '面议'
    }
    if (draftData.companyData) {
      companyData.value = draftData.companyData
    }
    if (draftData.selectedTagIds) {
      selectedTagIds.value = draftData.selectedTagIds
    }
    
    ElMessage.success('已加载暂存数据')
  } catch (error) {
    // 用户取消或其他错误，不做处理
    if (error !== 'cancel') {
      console.error('恢复暂存数据失败:', error)
    }
  }
}

// 重置表单数据
const resetFormData = () => {
  companyData.value = {
    companyIntro: "",
    companyName: "",
    companySizeId: undefined,
    contactInfo: "",
    coreAdvantages: "",
    establishedDate: "",
    id: 0,
    industryId: undefined,
    resumeEmail: "",
    address: ""
  }

  jdData.value = {
    positionName: '',
    headcount: '',
    salaryRange: '',
    salaryMin: null,
    salaryMax: null,
    salaryMonths: 12,
    priority: '',
    jobDescription: '',
    positionType: '',
    companyInfoId: undefined,
    // 岗位任职信息字段
    workExperience: '',
    educationRequirement: '',
    majorRequirement: '',
    jobRequirements: '',
    jobResponsibilities: '',
    otherRequirements: '',
    // 职位亮点/安排字段
    jobHighlights: '',
    workTime: '',
    workLocation: ''
  }

  // 重置面议 checkbox
  isNegotiable.value = false
}

// 加载职位数据
const loadJobData = async (): Promise<{ updateTime?: string } | undefined> => {
  if (!props.jobId) return

  loading.value = true
  try {
    const jobRes = await getJobRequirement(props.jobId)
    jdData.value = jobRes as JobRequirement

    // 兼容解析：如果旧数据只有 salaryRange 字符串没有结构化字段
    if (jdData.value.salaryRange && jdData.value.salaryMin == null && jdData.value.salaryMax == null) {
      const parsed = parseSalaryRangeString(jdData.value.salaryRange)
      if (parsed) {
        jdData.value.salaryMin = parsed.min
        jdData.value.salaryMax = parsed.max
        jdData.value.salaryMonths = parsed.months
      }
    }

    // 初始化面议 checkbox 状态
    isNegotiable.value = jdData.value.salaryRange === '面议'

    // 加载职位的标签
    try {
      const tagIds = await getJobTagIds(props.jobId)
      selectedTagIds.value = tagIds || []
    } catch (error) {
      selectedTagIds.value = []
    }

    // 如果存在公司信息ID，加载公司信息
    if (jobRes.companyInfoId) {
      companyData.value = await getCompany(jobRes.companyInfoId)
    }

    // 返回 jobRes 以便获取 updateTime
    return jobRes as { updateTime?: string }
  } catch (error) {
    console.error('获取职位需求详情失败:', error)
    ElMessage.error('获取详情失败')
  } finally {
    loading.value = false
  }
}

// 加载公司数据
const loadCompanyData = async () => {
  if (!props.companyId) return

  loading.value = true
  try {
    companyData.value = await getCompany(props.companyId)
    jdData.value.companyInfoId = props.companyId
  } catch (error) {
    console.error('获取公司信息失败:', error)
    ElMessage.error('获取公司信息失败')
  } finally {
    loading.value = false
  }
}

// 处理解析的数据
const handleParsedData = () => {
  if (props.parsedData) {
    // 这里可以添加填充解析数据的逻辑
    console.log('解析的数据:', props.parsedData)
  }
}

// 初始化数据
const initData = async () => {
  // 每次打开对话框时重置表单
  resetFormData()

  // 重置标签选择
  selectedTagIds.value = []

  // 加载学历字典（只需要加载一次）
  if (educationOptions.value.length === 0) {
    await loadEducationDict()
  }

  // 加载标签列表（只需要加载一次）
  if (tagList.value.length === 0) {
    await loadTagList()
  }

  // 根据不同的模式加载数据
  if (isEdit.value) {
    // 编辑模式：加载职位数据
    const jobRes = await loadJobData()
    // 检查并恢复暂存数据
    await checkAndRestoreDraft(jobRes?.updateTime)
  } else if (props.companyId) {
    // 创建模式但有公司ID：加载公司数据
    await loadCompanyData()
    // 检查并恢复暂存数据（新建模式）
    await checkAndRestoreDraft()
  } else {
    // 新建模式：检查并恢复暂存数据
    await checkAndRestoreDraft()
  }

  // 处理解析的数据
  handleParsedData()
}

// 监听对话框可见性变化
watch(() => props.visible, async (newVisible) => {
  if (newVisible) {
    if (props.localMode) {
      // localMode: reset then populate from localFormData
      resetFormData()
      if (props.localFormData) {
        jdData.value = { ...jdData.value, ...props.localFormData }
        // Initialize negotiable state
        isNegotiable.value = jdData.value.salaryRange === '面议'
      }
    } else {
      // 对话框打开时初始化数据
      await initData()
    }
  } else {
    // 对话框关闭时重置表单
    resetFormData()
  }
}, { immediate: true })

// 监听职位ID变化（用于编辑不同的职位）
watch(() => props.jobId, async (newJobId, oldJobId) => {
  if (props.visible && newJobId && newJobId !== oldJobId) {
    // 对话框打开且职位ID变化时重新加载数据
    await loadJobData()
  }
})

// 组件挂载时加载学历字典
onMounted(() => {
  loadEducationDict()
})
</script>

<style scoped>
.dialog-tabs {
  margin-bottom: 16px;
}

.section-card {
  margin-bottom: 10px;
}

.section-header {
  font-weight: 600;
  font-size: 14px;
}

.section-title {
  font-size: 15px;
  font-weight: 600;
}

.form-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  row-gap: 0px;
}

/* 让元素跨越两列 */
.span-two {
  grid-column: span 2; /* 简写方式 */
  /* 或明确指定起始和结束线： */
  /* grid-column: 1 / 3; */
}

.form-column {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.action-buttons {
  margin-top: 20px;
  text-align: center;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}
</style>
