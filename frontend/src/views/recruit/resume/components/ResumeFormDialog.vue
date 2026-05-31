<template>
  <el-dialog
    :model-value="visible"
    :title="title"
    width="1400px"
    :before-close="handleBeforeClose"
    @update:model-value="handleDialogVisibleChange"
    @close="handleClose"
  >
    <!-- Tab切换 -->
    <el-tabs v-model="activeTab" class="form-tabs">
      <!-- Tab 1: 基本信息（包含教育背景） -->
      <el-tab-pane label="基本信息" name="basic">
        <div class="tab-form">
          <el-form
            ref="basicFormRef"
            :model="formData"
            :rules="rules"
            label-width="120px"
            v-loading="loading"
          >
            <el-row :gutter="20">
              <el-col :span="8">
                <el-form-item label="姓名" prop="name">
                  <el-input v-model="formData.name" placeholder="请输入姓名" maxlength="50" show-word-limit />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="性别" prop="gender">
                  <el-select v-model="formData.gender" placeholder="请选择性别" clearable style="width: 100%;">
                    <el-option label="男" value="男" />
                    <el-option label="女" value="女" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="出生日期" prop="birthDate">
                  <el-date-picker
                    v-model="formData.birthDate"
                    type="date"
                    placeholder="请选择出生日期"
                    value-format="YYYY-MM-DD"
                    style="width: 100%;"
                  />
                </el-form-item>
              </el-col>
            </el-row>

            <el-row :gutter="20">
              <el-col :span="8">
                <el-form-item label="联系电话" prop="phone">
                  <el-input v-model="formData.phone" placeholder="请输入联系电话" maxlength="20" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="邮箱" prop="email">
                  <el-input v-model="formData.email" placeholder="请输入邮箱" maxlength="100" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="人才类别" prop="appliedPosition">
                  <el-input v-model="formData.appliedPosition" placeholder="请输入人才类别" maxlength="100" />
                </el-form-item>
              </el-col>
            </el-row>

            <!-- 教育信息部分 -->
            <el-row :gutter="20">
              <el-col :span="8">
                <el-form-item label="毕业院校" prop="graduateSchool">
                  <el-input v-model="formData.graduateSchool" placeholder="请输入毕业院校" maxlength="100" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="毕业日期" prop="graduationDate">
                  <el-date-picker
                    v-model="formData.graduationDate"
                    type="date"
                    placeholder="请选择毕业日期"
                    value-format="YYYY-MM-DD"
                    style="width: 100%;"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="学历" prop="educationLevel">
                  <el-select v-model="formData.educationLevel" placeholder="请选择学历" clearable style="width: 100%;">
                    <el-option label="大专" value="大专" />
                    <el-option label="本科" value="本科" />
                    <el-option label="硕士" value="硕士" />
                    <el-option label="博士" value="博士" />
                    <el-option label="其他" value="其他" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>

            <el-row :gutter="20">
              <el-col :span="8">
                <el-form-item label="专业" prop="major">
                  <el-input v-model="formData.major" placeholder="请输入专业" maxlength="100" />
                </el-form-item>
              </el-col>
              <el-col :span="8"/>
            </el-row>

            <!-- 教育背景列表 -->
            <el-divider content-position="left">教育背景</el-divider>
            <div class="table-header">
              <span>教育经历</span>
              <el-button type="primary" size="small" @click="openEducationDialog()">添加教育经历</el-button>
            </div>
            <el-table :data="educations" border style="width: 100%; margin-top: 10px;">
              <el-table-column prop="school" label="学校名称" min-width="120" />
              <el-table-column prop="degree" label="学历" min-width="80" />
              <el-table-column prop="major" label="专业" min-width="120" />
              <el-table-column prop="start_date" label="入学时间" min-width="100" />
              <el-table-column prop="end_date" label="毕业时间" min-width="100" />
              <el-table-column prop="description" label="学院/描述" min-width="150" show-overflow-tooltip />
              <el-table-column label="操作" width="120" align="center">
                <template #default="{ $index }">
                  <el-link type="primary" @click="openEducationDialog($index)">编辑</el-link>
                  <el-divider direction="vertical" />
                  <el-link type="danger" @click="removeEducation($index)">删除</el-link>
                </template>
              </el-table-column>
            </el-table>
          </el-form>
        </div>
      </el-tab-pane>

      <!-- Tab 2: 工作经历 -->
      <el-tab-pane label="工作经历" name="workExperience">
        <div class="tab-content">
          <div class="table-header">
            <span>工作经历</span>
            <el-button type="primary" size="small" @click="openWorkExperienceDialog()">添加工作经历</el-button>
          </div>
          <el-table :data="workExperiences" border style="width: 100%">
            <el-table-column prop="company" label="公司名称" min-width="120" />
            <el-table-column prop="position" label="职位" min-width="100" />
            <el-table-column prop="duration" label="工作年限" min-width="100" />
            <el-table-column prop="description" label="工作描述" min-width="200" show-overflow-tooltip />
            <el-table-column label="操作" width="120" align="center">
              <template #default="{ $index }">
                <el-link type="primary" @click="openWorkExperienceDialog($index)">编辑</el-link>
                <el-divider direction="vertical" />
                <el-link type="danger" @click="removeWorkExperience($index)">删除</el-link>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-tab-pane>

      <!-- Tab 3: 项目经历 -->
      <el-tab-pane label="项目经历" name="projectExperience">
        <div class="tab-content">
          <div class="table-header">
            <span>项目经历</span>
            <el-button type="primary" size="small" @click="openProjectExperienceDialog()">添加项目经历</el-button>
          </div>
          <el-table :data="projectExperiences" border style="width: 100%">
            <el-table-column prop="name" label="项目名称" min-width="150" show-overflow-tooltip />
            <el-table-column prop="role" label="担任角色" min-width="100" />
            <el-table-column prop="start_date" label="开始时间" min-width="100" />
            <el-table-column prop="end_date" label="结束时间" min-width="100" />
            <el-table-column prop="technologies" label="使用技术" min-width="120" show-overflow-tooltip />
            <el-table-column prop="description" label="项目描述" min-width="200" show-overflow-tooltip />
            <el-table-column label="操作" width="120" align="center">
              <template #default="{ $index }">
                <el-link type="primary" @click="openProjectExperienceDialog($index)">编辑</el-link>
                <el-divider direction="vertical" />
                <el-link type="danger" @click="removeProjectExperience($index)">删除</el-link>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-tab-pane>

      <!-- Tab 4: 其他信息 -->
      <el-tab-pane label="其他信息" name="otherInfo">
        <div class="tab-content">
          <!-- 专业技能 -->
          <div class="section">
            <div class="section-header">
              <span>专业技能</span>
            </div>
            <div class="list-container">
              <el-input
                v-model="skillsText"
                type="textarea"
                :rows="4"
                placeholder='请输入专业技能，每行一个技能，例如：
Java
Python
Spring Boot
MySQL
Redis'
                maxlength="1000"
                show-word-limit
              />
            </div>
          </div>

          <!-- 荣誉与奖励 -->
          <div class="section" style="margin-top: 20px;">
            <div class="section-header">
              <span>荣誉与奖励</span>
            </div>
            <div class="list-container">
              <el-input
                v-model="certificationsText"
                type="textarea"
                :rows="4"
                placeholder='请输入荣誉与奖励，每行一个荣誉，例如：
优秀员工奖
腾讯技术专家认证
年度最佳新人'
                maxlength="1000"
                show-word-limit
              />
            </div>
          </div>

          <!-- 科研成果 -->
          <div class="section" style="margin-top: 20px;">
            <div class="section-header">
              <span>科研成果</span>
            </div>
            <div class="list-container">
              <el-input
                v-model="researchAchievementsText"
                type="textarea"
                :rows="4"
                placeholder='请输入科研成果，每行一个成果，例如：
发表SCI论文3篇
申请发明专利2项
参与国家级科研项目1项'
                maxlength="1000"
                show-word-limit
              />
            </div>
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>

    <!-- 子对话框 -->
    
    <!-- 工作经历对话框 -->
    <el-dialog
      v-model="workExperienceDialog.visible"
      :title="workExperienceDialog.isEdit ? '编辑工作经历' : '添加工作经历'"
      width="700px"
    >
      <el-form :model="workExperienceDialog.form" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="公司名称">
              <el-input v-model="workExperienceDialog.form.company" placeholder="请输入公司名称" maxlength="100" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="职位">
              <el-input v-model="workExperienceDialog.form.position" placeholder="请输入职位" maxlength="100" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开始时间">
              <el-input v-model="workExperienceDialog.form.start_date" placeholder="如：2023-01" maxlength="20" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束时间">
              <el-input v-model="workExperienceDialog.form.end_date" placeholder="如：2023-12" maxlength="20" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="工作描述">
          <el-input
            v-model="workExperienceDialog.form.description"
            type="textarea"
            :rows="3"
            placeholder="请输入工作描述"
            maxlength="500"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="workExperienceDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="saveWorkExperience">确定</el-button>
      </template>
    </el-dialog>

    <!-- 教育背景对话框 -->
    <el-dialog
      v-model="educationDialog.visible"
      :title="educationDialog.isEdit ? '编辑教育背景' : '添加教育背景'"
      width="700px"
    >
      <el-form :model="educationDialog.form" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="学校名称">
              <el-input v-model="educationDialog.form.school" placeholder="请输入学校名称" maxlength="100" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学历">
              <el-input v-model="educationDialog.form.degree" placeholder="请输入学历" maxlength="50" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="专业">
              <el-input v-model="educationDialog.form.major" placeholder="请输入专业" maxlength="100" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="入学时间">
              <el-input v-model="educationDialog.form.start_date" placeholder="如：2016-09" maxlength="20" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="毕业时间">
              <el-input v-model="educationDialog.form.end_date" placeholder="如：2020-06" maxlength="20" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学院/描述">
              <el-input v-model="educationDialog.form.description" placeholder="请输入学院或描述信息" maxlength="200" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <el-button @click="educationDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="saveEducation">确定</el-button>
      </template>
    </el-dialog>

    <!-- 项目经历对话框 -->
    <el-dialog
      v-model="projectExperienceDialog.visible"
      :title="projectExperienceDialog.isEdit ? '编辑项目经历' : '添加项目经历'"
      width="800px"
    >
      <el-form :model="projectExperienceDialog.form" label-width="100px">
        <el-form-item label="项目名称">
          <el-input v-model="projectExperienceDialog.form.name" placeholder="请输入项目名称" maxlength="100" />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="担任角色">
              <el-input v-model="projectExperienceDialog.form.role" placeholder="请输入担任角色" maxlength="100" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="使用技术">
              <el-input v-model="projectExperienceDialog.form.technologies" placeholder="请输入使用的技术，用逗号分隔" maxlength="200" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开始时间">
              <el-input v-model="projectExperienceDialog.form.start_date" placeholder="如：2023-01" maxlength="20" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束时间">
              <el-input v-model="projectExperienceDialog.form.end_date" placeholder="如：2023-12" maxlength="20" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="项目描述">
          <el-input 
            v-model="projectExperienceDialog.form.description" 
            type="textarea" 
            :rows="3" 
            placeholder="请输入详细的项目描述" 
            maxlength="500" 
            show-word-limit 
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="projectExperienceDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="saveProjectExperience">确定</el-button>
      </template>
    </el-dialog>

    <!-- 专业技能对话框 -->
    <el-dialog v-model="skillsDialog.visible" title="编辑专业技能" width="600px">
      <el-input
        v-model="skillsDialog.text"
        type="textarea"
        :rows="6"
        placeholder='请输入专业技能，每行一个技能，例如：
Java
Python
Spring Boot
MySQL
Redis'
        maxlength="1000"
        show-word-limit
      />
      <template #footer>
        <el-button @click="skillsDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="saveSkills">确定</el-button>
      </template>
    </el-dialog>

    <!-- 荣誉与奖励对话框 -->
    <el-dialog v-model="certificationsDialog.visible" title="编辑荣誉与奖励" width="600px">
      <el-input
        v-model="certificationsDialog.text"
        type="textarea"
        :rows="6"
        placeholder='请输入荣誉与奖励，每行一个荣誉，例如：
优秀员工奖
腾讯技术专家认证
年度最佳新人'
        maxlength="1000"
        show-word-limit
      />
      <template #footer>
        <el-button @click="certificationsDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="saveCertifications">确定</el-button>
      </template>
    </el-dialog>

    <!-- 科研成果对话框 -->
    <el-dialog v-model="researchAchievementsDialog.visible" title="编辑科研成果" width="600px">
      <el-input
        v-model="researchAchievementsDialog.text"
        type="textarea"
        :rows="6"
        placeholder='请输入科研成果，每行一个成果，例如：
发表SCI论文3篇
申请发明专利2项
参与国家级科研项目1项'
        maxlength="1000"
        show-word-limit
      />
      <template #footer>
        <el-button @click="researchAchievementsDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="saveResearchAchievements">确定</el-button>
      </template>
    </el-dialog>

    <!-- 上传简历对话框 -->
    <el-dialog v-model="uploadDialog.visible" title="上传简历文件" width="500px">
      <el-upload
        ref="uploadRef"
        :auto-upload="false"
        :limit="1"
        accept=".pdf,.doc,.docx"
        :on-change="handleFileChange"
        :before-upload="beforeUpload"
        :file-list="uploadDialog.fileList"
      >
        <el-button type="primary">
          <el-icon><upload-filled /></el-icon>
          选择文件
        </el-button>
        <template #tip>
          <div class="el-upload__tip">
            支持上传 PDF、DOC、DOCX 格式的简历文件，文件大小不超过10MB
          </div>
        </template>
      </el-upload>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="uploadDialog.visible = false">取消</el-button>
          <el-button type="warning" @click="handleUpload">上传不解析</el-button>
          <el-button type="primary" @click="handleUploadSubmit" :loading="uploadDialog.loading">
            上传并解析
          </el-button>
        </div>
      </template>
    </el-dialog>

    <template #footer>
      <span class="dialog-footer">
        <!-- 简历附件显示区域 -->
        <!-- 显示导入的文件或已暂存的文件或已有的附件 -->
        <div class="attachment-display" v-if="props.parsedFile || uploadDialog.storedFile || formData.resumeAttachment">
          <span class="attachment-label">简历附件：</span>
          <span class="file-name" @click="handlePreviewAttachment">
            <!-- 优先显示导入文件名，其次暂存文件名，最后已有附件名 -->
            {{ props.parsedFile?.name || uploadDialog.storedFileName || getFileName(formData.resumeAttachment) }}
          </span>
          <!-- 导入文件状态提示 -->
          <span class="file-status" v-if="props.parsedFile" style="color: #67c23a;">
            （导入文件，保存时上传）
          </span>
          <!-- 暂存文件状态提示 -->
          <span class="file-status" v-else-if="uploadDialog.storedFile">
            （已暂存，保存时上传）
          </span>
          <el-button
            class="remove-btn"
            type="text"
            @click="handleRemoveAttachment"
            title="删除附件"
          >
            ×
          </el-button>
        </div>

        <el-button @click="openUploadDialog">
          {{ formData.resumeAttachment || props.parsedFile || uploadDialog.storedFile ? '重新上传' : '上传简历' }}
        </el-button>
        <el-button @click="handleCancel">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">
          保存
        </el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, reactive, watch, nextTick, computed } from 'vue'
import { ElMessage, ElMessageBox, ElLoading } from 'element-plus'
import { UploadFilled } from '@element-plus/icons-vue'
import { createResume, updateResume, getResume, parseResumeFile, createResumeWithFile, updateResumeWithFile } from '@/api/recruit/resume'
import { RESUME_REQUIRED_FIELDS } from '@/views/recruit/resume/utils/validation'

const props = defineProps<{
  // 对话框模式属性
  visible?: boolean
  title?: string
  resumeId?: number
  isEdit?: boolean
  // 本地编辑模式：不调用API，仅通过emit返回表单数据（用于批量预览等场景）
  localMode?: boolean
  // 解析的简历数据（用于从文件导入）
  parsedData?: any
  // 解析时上传的文件（用于保存时一并提交）
  parsedFile?: File | null
  // 导入时关联的岗位信息
  selectedJobId?: number
  selectedPositionName?: string
}>()

const emit = defineEmits<{
  (e: 'close'): void
  (e: 'success'): void
  (e: 'local-saved', formData: Record<string, any>): void
  (e: 'preview-attachment', resumeId: number, fileName: string): void
}>()

const basicFormRef = ref()
const educationFormRef = ref()
const loading = ref(false)
const submitting = ref(false)
const hasUnsavedChanges = ref(false)
const activeTab = ref('basic')

// 表单数据
interface FormData {
  id?: number
  name: string
  gender: string
  birthDate: string
  appliedPosition: string
  graduateSchool: string
  graduationDate: string
  educationLevel: string
  major: string
  resumeAttachment: string
  phone: string
  email: string
  inviterId?: number
}

// 初始化表单数据
const initFormData = (): FormData => ({
  id: undefined,
  name: '',
  gender: '',
  birthDate: '',
  appliedPosition: '',
  graduateSchool: '',
  graduationDate: '',
  educationLevel: '',
  major: '',
  resumeAttachment: '',
  phone: '',
  email: '',
  inviterId: undefined
})

const formData = reactive<FormData>(initFormData())

// 数组数据
const workExperiences = ref<Array<{company: string; position: string; duration: string; start_date: string; end_date: string; description: string}>>([])
const educations = ref<Array<{school: string; degree: string; major: string; start_date: string; end_date: string; description: string}>>([])

/**
 * 将后端返回的日期格式转换为字符串格式
 * 后端返回: [2026, 7, 1] 或 "2026-07-01"
 * 前端期望: "2026-07-01" (el-date-picker value-format)
 */
const formatDateValue = (date: any): string | null => {
  if (!date) return null
  if (typeof date === 'string') return date
  if (Array.isArray(date) && date.length >= 3) {
    const [year, month, day] = date
    return `${year}-${String(month).padStart(2, '0')}-${String(day).padStart(2, '0')}`
  }
  return null
}
const projectExperiences = ref<Array<{name: string; role: string; description: string; start_date: string; end_date: string; technologies: string}>>([])
const skillsList = ref<string[]>([])
const certificationsList = ref<string[]>([])
const researchAchievementsList = ref<string[]>([])

// 计算属性用于textarea绑定
const skillsText = computed({
  get: () => skillsList.value.join('\n'),
  set: (value) => {
    skillsList.value = value.split('\n').filter(skill => skill.trim())
  }
})

const certificationsText = computed({
  get: () => certificationsList.value.join('\n'),
  set: (value) => {
    certificationsList.value = value.split('\n').filter(cert => cert.trim())
  }
})

const researchAchievementsText = computed({
  get: () => researchAchievementsList.value.join('\n'),
  set: (value) => {
    researchAchievementsList.value = value.split('\n').filter(achievement => achievement.trim())
  }
})

// 表单验证规则
const rules = Object.fromEntries(
  RESUME_REQUIRED_FIELDS.map(field => [
    field.key,
    [{
      required: true,
      message: `请${field.key === 'gender' ? '选择' : '输入'}${field.label}`,
      trigger: field.key === 'gender' ? 'change' : 'blur'
    }]
  ])
)

// 子对话框状态
const workExperienceDialog = reactive({
  visible: false,
  isEdit: false,
  editIndex: -1,
  form: {
    company: '',
    position: '',
    duration: '',
    start_date: '',
    end_date: '',
    description: ''
  }
})

const educationDialog = reactive({
  visible: false,
  isEdit: false,
  editIndex: -1,
  form: {
    school: '',
    degree: '',
    major: '',
    start_date: '',
    end_date: '',
    description: ''
  }
})

const projectExperienceDialog = reactive({
  visible: false,
  isEdit: false,
  editIndex: -1,
  form: {
    name: '',
    role: '',
    description: '',
    start_date: '',
    end_date: '',
    technologies: ''
  }
})

const skillsDialog = reactive({
  visible: false,
  text: ''
})

const certificationsDialog = reactive({
  visible: false,
  text: ''
})

const researchAchievementsDialog = reactive({
  visible: false,
  text: ''
})

// 上传对话框状态
const uploadDialog = reactive({
  visible: false,
  loading: false,
  file: null as File | null,
  fileList: [] as any[],
  storedFile: null as File | null, // 暂存"上传不解析"的文件
  storedFileName: '' // 暂存文件名
})

const uploadRef = ref()

// 文件选择处理
const handleFileChange = (uploadFile: any) => {
  const file = uploadFile as any
  uploadDialog.file = file.raw
  uploadDialog.fileList = [file]
}

// 文件上传前验证
const beforeUpload = (file: File) => {
  const isPDF = file.type === 'application/pdf'
  const isDOC = file.type === 'application/msword'
  const isDOCX = file.type === 'application/vnd.openxmlformats-officedocument.wordprocessingml.document'
  const isLt10M = file.size / 1024 / 1024 < 10

  if (!isPDF && !isDOC && !isDOCX) {
    ElMessage.error('只能上传 PDF、DOC、DOCX 格式的文件!')
    return false
  }
  if (!isLt10M) {
    ElMessage.error('文件大小不能超过 10MB!')
    return false
  }
  return true
}

// 打开上传对话框
const openUploadDialog = () => {
  uploadDialog.visible = true
  uploadDialog.file = null
  uploadDialog.fileList = []
  if (uploadRef.value) {
    uploadRef.value.clearFiles()
  }
}

// 处理上传提交
const handleUploadSubmit = async () => {
  if (!uploadDialog.file) {
    ElMessage.warning('请先选择文件')
    return
  }

  // 显示等待对话框
  const loadingInstance = ElLoading.service({
    lock: true,
    text: '正在解析简历文件，请稍候...',
    background: 'rgba(0, 0, 0, 0.7)'
  })

  try {
    const formData = new FormData()
    formData.append('resumeFile', uploadDialog.file)
    
    const response = await parseResumeFile(formData)
    
    // 解析并填充数据
    parseResumeResponse(response.data)
    
    // 关闭上传对话框
    uploadDialog.visible = false
    
    ElMessage.success('简历解析成功，数据已自动填充')
  } catch (error: any) {
    console.error('简历解析失败:', error)
    ElMessage.error('简历解析失败：' + (error.message || '未知错误'))
  } finally {
    // 关闭等待对话框
    loadingInstance.close()
  }
}

// 处理"上传不解析"
const handleUpload = () => {
  if (!uploadDialog.file) {
    ElMessage.warning('请先选择文件')
    return
  }

  // 验证文件
  if (!beforeUpload(uploadDialog.file)) {
    return
  }

  // 暂存文件
  uploadDialog.storedFile = uploadDialog.file
  uploadDialog.storedFileName = uploadDialog.file.name
  
  // 更新表单中的附件字段（用于UI显示）
  formData.resumeAttachment = uploadDialog.file.name
  
  // 关闭上传对话框
  uploadDialog.visible = false
  
  // 清空上传状态
  uploadDialog.file = null
  uploadDialog.fileList = []
  if (uploadRef.value) {
    uploadRef.value.clearFiles()
  }
  
  ElMessage.success('文件已暂存，保存时将一起提交')
}

// 解析简历响应数据并填充表单
const parseResumeResponse = (data: any) => {
  if (!data) return

  // 支持后端返回的下划线命名格式，转换为驼峰命名
  const mappedData = {
    name: data.name || data.name,
    gender: data.gender,
    birthDate: formatDateValue(data.birthDate || data.birth_date),
    phone: data.phone,
    email: data.email,
    appliedPosition: data.appliedPosition || data.applied_position,
    graduateSchool: data.graduateSchool || data.graduate_school,
    graduationDate: formatDateValue(data.graduationDate || data.graduation_date),
    educationLevel: data.educationLevel || data.education_level,
    major: data.major,
    resumeAttachment: data.resumeAttachment || data.resume_attachment
  }

  // 填充基本信息
  Object.assign(formData, mappedData)

  // 解析并填充工作经历 - 后端返回 work_experience 字段
  const workExpData = data.workExperience || data.work_experience
  if (workExpData && Array.isArray(workExpData)) {
    workExperiences.value = workExpData.map((item: any) => ({
      company: item.company || '',
      position: item.position || '',
      duration: `${item.start_date || item.startDate || ''} ~ ${item.end_date || item.endDate || ''}`.trim(),
      start_date: item.start_date || item.startDate || '',
      end_date: item.end_date || item.endDate || '',
      description: item.description || ''
    }))
  } else if (typeof workExpData === 'string') {
    // 如果是字符串格式，使用原来的解析方法
    workExperiences.value = parseWorkExperienceArray(workExpData)
  }

  // 解析并填充教育背景 - 后端返回 education 字段
  const eduData = data.education
  if (eduData && Array.isArray(eduData)) {
    educations.value = eduData.map((item: any) => ({
      school: item.school || '',
      degree: item.degree || '',
      major: item.major || '',
      start_date: item.start_date || item.startDate || '',
      end_date: item.end_date || item.endDate || '',
      description: item.description || ''
    }))
  } else if (typeof eduData === 'string') {
    educations.value = parseEducationArray(eduData)
  }

  // 解析并填充项目经历 - 后端返回 project_experience 字段
  const projExpData = data.projectExperience || data.project_experience
  if (projExpData && Array.isArray(projExpData)) {
    projectExperiences.value = projExpData.map((item: any) => ({
      name: item.name || '',
      role: item.role || '',
      description: item.description || '',
      start_date: item.start_date || item.startDate || '',
      end_date: item.end_date || item.endDate || '',
      technologies: Array.isArray(item.technologies) ? item.technologies.join(', ') : (item.technologies || '')
    }))
  } else if (typeof projExpData === 'string') {
    projectExperiences.value = parseProjectExperienceArray(projExpData)
  }

  // 解析并填充专业技能 - 后端返回 skills 字段
  const skillsData = data.skills
  if (skillsData && Array.isArray(skillsData)) {
    skillsList.value = skillsData
  } else if (typeof skillsData === 'string') {
    skillsList.value = parseArrayField(skillsData)
  }

  // 解析并填充荣誉与奖励 - 后端返回 certifications 字段
  const certsData = data.certifications
  if (certsData && Array.isArray(certsData)) {
    certificationsList.value = certsData
  } else if (typeof certsData === 'string') {
    certificationsList.value = parseArrayField(certsData)
  }

  // 解析并填充科研成果 - 后端返回 research_achievements 字段
  const researchData = data.researchAchievements || data.research_achievements
  if (researchData && Array.isArray(researchData)) {
    researchAchievementsList.value = researchData
  } else if (typeof researchData === 'string') {
    researchAchievementsList.value = parseArrayField(researchData)
  }

  // 更新初始状态
  updateInitialState()

  // 自动切换到基本信息标签页
  activeTab.value = 'basic'
}

// 解析JSON数组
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

// 加载简历数据
const loadResumeData = async () => {
  if (props.isEdit && props.resumeId) {
    loading.value = true
    try {
      const res = await getResume(props.resumeId)
      // 将下划线字段转换为驼峰字段
      const mappedData = {
        id: res.id,
        name: res.name,
        gender: res.gender,
        birthDate: formatDateValue(res.birthDate),
        appliedPosition: res.appliedPosition,
        graduateSchool: res.graduateSchool,
        graduationDate: formatDateValue(res.graduationDate),
        educationLevel: res.educationLevel,
        major: res.major,
        resumeAttachment: res.resumeAttachment,
        phone: res.phone,
        email: res.email,
        inviterId: res.inviter_id
      }
      Object.assign(formData, mappedData)
      
      // 解析JSON数组字段
      workExperiences.value = parseWorkExperienceArray(res.workExperience)
      educations.value = parseEducationArray(res.education)
      projectExperiences.value = parseProjectExperienceArray(res.projectExperience)
      skillsList.value = parseArrayField(res.skills)
      certificationsList.value = parseArrayField(res.certifications)
      researchAchievementsList.value = parseArrayField(res.researchAchievements)
      
      // 数据加载完成后更新初始状态
      updateInitialState()
    } catch (error: any) {
      ElMessage.error('获取简历详情失败: ' + (error.message || String(error)))
      // emit('close')
    } finally {
      loading.value = false
    }
  }
}

// 保存初始数据状态用于比较
let initialFormData: FormData = initFormData()
let initialWorkExperiences: Array<{company: string; position: string; duration: string; start_date: string; end_date: string; description: string}> = []
let initialEducations: Array<{school: string; degree: string; major: string; start_date: string; end_date: string; description: string}> = []
let initialProjectExperiences: Array<{name: string; role: string; description: string; start_date: string; end_date: string; technologies: string}> = []
let initialSkillsList: string[] = []
let initialCertificationsList: string[] = []
let initialResearchAchievementsList: string[] = []

// 检查数据是否有变化
const checkForChanges = () => {
  // 检查表单数据
  const formChanged = JSON.stringify(formData) !== JSON.stringify(initialFormData)
  
  // 检查数组数据
  const workExpChanged = JSON.stringify(workExperiences.value) !== JSON.stringify(initialWorkExperiences)
  const educationsChanged = JSON.stringify(educations.value) !== JSON.stringify(initialEducations)
  const projectExpChanged = JSON.stringify(projectExperiences.value) !== JSON.stringify(initialProjectExperiences)
  const skillsChanged = JSON.stringify(skillsList.value) !== JSON.stringify(initialSkillsList)
  const certificationsChanged = JSON.stringify(certificationsList.value) !== JSON.stringify(initialCertificationsList)
  const researchChanged = JSON.stringify(researchAchievementsList.value) !== JSON.stringify(initialResearchAchievementsList)
  
  hasUnsavedChanges.value = formChanged || workExpChanged || educationsChanged || projectExpChanged || 
                           skillsChanged || certificationsChanged || researchChanged
}

// 初始化数据
const initData = () => {
  hasUnsavedChanges.value = false
  activeTab.value = 'basic'
  
  // 重置表单
  Object.assign(formData, initFormData())
  workExperiences.value = []
  educations.value = []
  projectExperiences.value = []
  skillsList.value = []
  certificationsList.value = []
  researchAchievementsList.value = []
  
  // 保存初始状态
  initialFormData = { ...initFormData() }
  initialWorkExperiences = []
  initialEducations = []
  initialProjectExperiences = []
  initialSkillsList = []
  initialCertificationsList = []
  initialResearchAchievementsList = []
  
  // 检查是否有解析数据（用于从文件导入）
  if (props.parsedData) {
    parseResumeResponse(props.parsedData)
    // 如果有导入时选择的岗位名称，预填充应聘岗位
    if (props.selectedPositionName && !props.isEdit) {
      formData.appliedPosition = props.selectedPositionName
    }
  } else {
    // 加载编辑模式的数据
    loadResumeData()
  }
  
  // 重置表单验证
  nextTick(() => {
    if (basicFormRef.value) {
      basicFormRef.value.clearValidate()
    }
    if (educationFormRef.value) {
      educationFormRef.value.clearValidate()
    }
  })
}

// 监听visible变化（immediate: true 确保 v-if 创建时可见状态也能触发初始化）
watch(() => props.visible, async (newVal) => {
  if (newVal) {
    initData()
  }
}, { immediate: true })

// 监听表单变化
watch(formData, () => {
  checkForChanges()
}, { deep: true })

// 监听数组数据变化
watch([workExperiences, educations, projectExperiences, skillsList, certificationsList, researchAchievementsList], () => {
  checkForChanges()
}, { deep: true })

// 在数据加载后更新初始状态
const updateInitialState = () => {
  initialFormData = { ...formData }
  initialWorkExperiences = [...workExperiences.value]
  initialEducations = [...educations.value]
  initialProjectExperiences = [...projectExperiences.value]
  initialSkillsList = [...skillsList.value]
  initialCertificationsList = [...certificationsList.value]
  initialResearchAchievementsList = [...researchAchievementsList.value]
  hasUnsavedChanges.value = false
}

// 关闭前的确认
const handleBeforeClose = (done: () => void) => {
  if (hasUnsavedChanges.value) {
    ElMessageBox.confirm(
      '表单有未保存的更改，确定要关闭吗？',
      '确认关闭',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    ).then(() => {
      hasUnsavedChanges.value = false
      done()
    }).catch(() => {
      // 用户取消关闭
    })
  } else {
    done()
  }
}

const handleDialogVisibleChange = (value: boolean) => {
  if (!value) {
    // 对话框正在关闭，检查是否有未保存的更改
    if (hasUnsavedChanges.value) {
      ElMessageBox.confirm(
        '表单有未保存的更改，确定要关闭吗？',
        '确认关闭',
        {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }
      ).then(() => {
        hasUnsavedChanges.value = false
        emit('close')
      }).catch(() => {
        // 用户取消关闭，不执行任何操作
      })
    } else {
      emit('close')
    }
  }
}

const handleClose = () => {
  emit('close')
}

const handleCancel = () => {
  if (hasUnsavedChanges.value) {
    ElMessageBox.confirm(
      '表单有未保存的更改，确定要取消吗？',
      '确认取消',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    ).then(() => {
      hasUnsavedChanges.value = false
      emit('close')
    })
  } else {
    emit('close')
  }
}

// 打开对话框方法
const openWorkExperienceDialog = (index = -1) => {
  workExperienceDialog.isEdit = index >= 0
  workExperienceDialog.editIndex = index
  if (index >= 0) {
    Object.assign(workExperienceDialog.form, workExperiences.value[index])
  } else {
    workExperienceDialog.form = { company: '', position: '', duration: '', start_date: '', end_date: '', description: '' }
  }
  workExperienceDialog.visible = true
}

const openEducationDialog = (index = -1) => {
  educationDialog.isEdit = index >= 0
  educationDialog.editIndex = index
  if (index >= 0) {
    Object.assign(educationDialog.form, educations.value[index])
  } else {
    educationDialog.form = { school: '', degree: '', major: '', start_date: '', end_date: '', description: '' }
  }
  educationDialog.visible = true
}

const openProjectExperienceDialog = (index = -1) => {
  projectExperienceDialog.isEdit = index >= 0
  projectExperienceDialog.editIndex = index
  if (index >= 0) {
    Object.assign(projectExperienceDialog.form, projectExperiences.value[index])
  } else {
    projectExperienceDialog.form = { name: '', role: '', description: '', start_date: '', end_date: '', technologies: '' }
  }
  projectExperienceDialog.visible = true
}

const openSkillsDialog = () => {
  skillsDialog.text = skillsList.value.join('\n')
  skillsDialog.visible = true
}

const openCertificationsDialog = () => {
  certificationsDialog.text = certificationsList.value.join('\n')
  certificationsDialog.visible = true
}

const openResearchAchievementsDialog = () => {
  researchAchievementsDialog.text = researchAchievementsList.value.join('\n')
  researchAchievementsDialog.visible = true
}

// 保存数据方法
const saveWorkExperience = () => {
  const form = { ...workExperienceDialog.form }
  // 根据 start_date 和 end_date 自动计算 duration
  form.duration = `${form.start_date || ''} ~ ${form.end_date || ''}`.trim()
  if (workExperienceDialog.isEdit && workExperienceDialog.editIndex >= 0) {
    workExperiences.value[workExperienceDialog.editIndex] = form
  } else {
    workExperiences.value.push(form)
  }
  workExperienceDialog.visible = false
}

const saveEducation = () => {
  if (educationDialog.isEdit && educationDialog.editIndex >= 0) {
    educations.value[educationDialog.editIndex] = { ...educationDialog.form }
  } else {
    educations.value.push({ ...educationDialog.form })
  }
  educationDialog.visible = false
}

const saveProjectExperience = () => {
  if (projectExperienceDialog.isEdit && projectExperienceDialog.editIndex >= 0) {
    projectExperiences.value[projectExperienceDialog.editIndex] = { ...projectExperienceDialog.form }
  } else {
    projectExperiences.value.push({ ...projectExperienceDialog.form })
  }
  projectExperienceDialog.visible = false
}

const saveSkills = () => {
  skillsList.value = skillsDialog.text.split('\n').filter(skill => skill.trim())
  skillsDialog.visible = false
}

const saveCertifications = () => {
  certificationsList.value = certificationsDialog.text.split('\n').filter(cert => cert.trim())
  certificationsDialog.visible = false
}

const saveResearchAchievements = () => {
  researchAchievementsList.value = researchAchievementsDialog.text.split('\n').filter(achievement => achievement.trim())
  researchAchievementsDialog.visible = false
}

// 删除方法
const removeWorkExperience = (index: number) => {
  workExperiences.value.splice(index, 1)
}

const removeEducation = (index: number) => {
  educations.value.splice(index, 1)
}

const removeProjectExperience = (index: number) => {
  projectExperiences.value.splice(index, 1)
}

// 从文件路径中提取文件名
const getFileName = (path: string): string => {
  if (!path) return ''
  // 处理可能包含路径分隔符的文件名
  const parts = path.split(/[\\/]/)
  return parts[parts.length - 1]
}

// 预览简历附件
const handlePreviewAttachment = () => {
  if (!formData.resumeAttachment) {
    ElMessage.warning('没有可预览的简历附件')
    return
  }
  
  // 如果有简历ID，可以打开预览对话框
  if (props.resumeId) {
    // 触发预览事件，让父组件打开预览对话框
    emit('preview-attachment', props.resumeId, formData.resumeAttachment, formData.name, formData.appliedPosition)
  } else {
    // 对于新建的简历，可能还没有ID，无法预览
    ElMessage.info('请先保存简历，然后才能预览附件')
  }
}

// 删除简历附件
const handleRemoveAttachment = () => {
  ElMessageBox.confirm(
    '确定要删除简历附件吗？',
    '确认删除',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    // 清空简历附件字段
    formData.resumeAttachment = ''
    ElMessage.success('简历附件已删除')
  }).catch(() => {
    // 用户取消删除
  })
}

// 表单验证
const validate = (callback: (valid: boolean) => void) => {
  basicFormRef.value?.validate((valid: boolean) => {
    callback(valid)
  })
}

const clearValidate = () => {
  if (basicFormRef.value) {
    basicFormRef.value.clearValidate()
  }
  if (educationFormRef.value) {
    educationFormRef.value.clearValidate()
  }
}

// 提交表单
const handleSubmit = () => {
  validate((valid: boolean) => {
    if (valid) {
      submitting.value = true

      // 将数组字段转换为JSON字符串
      const workExperienceJson = JSON.stringify(workExperiences.value.filter(item =>
        item.company || item.position
      ).map(item => ({
        company: item.company,
        position: item.position,
        startDate: item.start_date,
        endDate: item.end_date,
        description: item.description
      })))
      const educationJson = JSON.stringify(educations.value.filter(item =>
        item.school || item.degree || item.major
      ).map(item => ({
        school: item.school,
        degree: item.degree,
        major: item.major,
        startDate: item.start_date,
        endDate: item.end_date,
        description: item.description
      })))
      const projectExperienceJson = JSON.stringify(projectExperiences.value.filter(item =>
        item.name || item.role || item.description
      ).map(item => ({
        name: item.name,
        role: item.role,
        description: item.description,
        startDate: item.start_date,
        endDate: item.end_date,
        technologies: item.technologies ? item.technologies.split(',').map(tech => tech.trim()).filter(tech => tech) : []
      })))
      const skillsJson = JSON.stringify(skillsList.value)
      const certificationsJson = JSON.stringify(certificationsList.value)
      const researchAchievementsJson = JSON.stringify(researchAchievementsList.value)

      // 提交数据使用驼峰命名（与前端类型定义一致）
      // 确保日期字段为字符串格式
      const formatDate = (date: any): string | null => {
        if (!date) return null
        if (typeof date === 'string') return date
        if (date instanceof Date) {
          const year = date.getFullYear()
          const month = String(date.getMonth() + 1).padStart(2, '0')
          const day = String(date.getDate()).padStart(2, '0')
          return `${year}-${month}-${day}`
        }
        return null
      }

      const submitData = {
        id: formData.id,
        name: formData.name,
        gender: formData.gender,
        birthDate: formatDate(formData.birthDate),
        appliedPosition: formData.appliedPosition,
        graduateSchool: formData.graduateSchool,
        graduationDate: formatDate(formData.graduationDate),
        educationLevel: formData.educationLevel,
        major: formData.major,
        resumeAttachment: formData.resumeAttachment,
        phone: formData.phone,
        email: formData.email,
        inviterId: formData.inviterId,
        workExperience: workExperienceJson,
        education: educationJson,
        projectExperience: projectExperienceJson,
        certifications: certificationsJson,
        skills: skillsJson,
        researchAchievements: researchAchievementsJson
      }

      // 本地模式：仅通过emit返回表单数据，不调用API
      if (props.localMode) {
        ElMessage.success('编辑已保存')
        hasUnsavedChanges.value = false
        emit('local-saved', submitData)
        emit('close')
        submitting.value = false
        return
      }

      // 检查是否有暂存的文件需要上传
      const isEditMode = formData.id !== undefined

      if (!isEditMode) {
        // 新建简历：使用文件上传方式
        const formDataObj = new FormData()

        // 添加data部分（JSON字符串）
        formDataObj.append('data', JSON.stringify(submitData))

        // 添加resumeFile部分（优先使用导入的文件，其次使用暂存文件）
        if (props.parsedFile) {
          formDataObj.append('resumeFile', props.parsedFile)
        } else if (uploadDialog.storedFile) {
          formDataObj.append('resumeFile', uploadDialog.storedFile)
        }

        // 使用支持文件上传的API
        createResumeWithFile(formDataObj).then(() => {
          ElMessage.success('保存成功')
          hasUnsavedChanges.value = false
          // 清空暂存文件
          uploadDialog.storedFile = null
          uploadDialog.storedFileName = ''
          emit('success')
          emit('close')
        }).catch((error) => {
          console.error('保存失败:', error)
          ElMessage.error('保存失败: ' + (error.message || '未知错误'))
        }).finally(() => {
          submitting.value = false
        })
      } else {
        // 编辑模式：使用 multipart 格式（支持附件重新上传）
        const formDataObj = new FormData()
        formDataObj.append('data', JSON.stringify(submitData))

        // 如果有暂存文件，添加到FormData
        if (uploadDialog.storedFile) {
          formDataObj.append('resumeFile', uploadDialog.storedFile)
        }

        updateResumeWithFile(formData.id!, formDataObj).then(() => {
          ElMessage.success('保存成功')
          hasUnsavedChanges.value = false
          // 清空暂存文件（如果有）
          uploadDialog.storedFile = null
          uploadDialog.storedFileName = ''
          emit('success')
          emit('close')
        }).catch((error) => {
          console.error('保存失败:', error)
          ElMessage.error('保存失败')
        }).finally(() => {
          submitting.value = false
        })
      }
    }
  })
}

// 暴露方法给父组件
defineExpose({
  validate,
  clearValidate,
  openWorkExperienceDialog,
  openEducationDialog,
  openProjectExperienceDialog,
  openSkillsDialog,
  openCertificationsDialog,
  openResearchAchievementsDialog,
  saveWorkExperience,
  saveEducation,
  saveProjectExperience,
  saveSkills,
  saveCertifications,
  saveResearchAchievements,
  getFileName,
  handlePreviewAttachment,
  handleRemoveAttachment
})
</script>

<style scoped>
.form-tabs {
  margin-top: 0px;
}

.form-tabs :deep(.el-tabs__header) {
  margin-bottom: 20px;
}

.form-tabs :deep(.el-tabs__item) {
  font-size: 14px;
  font-weight: 500;
}

.tab-form {
  height: 500px;
  overflow-y: auto;
  padding-right: 10px;
}

.tab-content {
  height: 500px;
  overflow-y: auto;
  padding-right: 10px;
}

.tab-form::-webkit-scrollbar,
.tab-content::-webkit-scrollbar {
  width: 6px;
}

.tab-form::-webkit-scrollbar-track,
.tab-content::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

.tab-form::-webkit-scrollbar-thumb,
.tab-content::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 3px;
}

.tab-form::-webkit-scrollbar-thumb:hover,
.tab-content::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}

.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.list-container {
  padding: 10px;
}

.list-item {
  padding: 8px 12px;
  margin-bottom: 8px;
  border-radius: 4px;
  border-left: 4px solid #409eff;
  background-color: #f5f7fa;
}

.empty-text {
  text-align: center;
  color: #909399;
  padding: 20px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  gap: 10px;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #e8e8e8;
}

/* 附件显示区域样式 */
.attachment-display {
  display: flex;
  align-items: center;
  margin-right: 10px;
  padding: 6px 10px;
  background-color: #f5f7fa;
  border-radius: 4px;
  border: 1px solid #e4e7ed;
}

.attachment-label {
  font-size: 14px;
  color: #606266;
  margin-right: 6px;
}

.file-name {
  font-size: 14px;
  color: #409eff;
  cursor: pointer;
  text-decoration: underline;
  margin-right: 8px;
  max-width: 200px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.file-name:hover {
  color: #66b1ff;
}

.file-status {
  font-size: 12px;
  color: #e6a23c;
  margin-right: 8px;
  font-style: italic;
}

.remove-btn {
  padding: 0;
  min-width: 20px;
  height: 20px;
  font-size: 16px;
  color: #f56c6c;
  margin-left: 4px;
}

.remove-btn:hover {
  color: #f78989;
  background-color: transparent;
}
</style>
