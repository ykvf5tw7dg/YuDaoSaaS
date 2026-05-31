<template>
  <Dialog v-model="dialogVisible" title="导入简历" width="500px">
    <!-- 岗位选择 -->
    <div class="mb-4">
      <label class="block text-sm font-medium text-gray-700 mb-1">关联岗位（可选）</label>
      <el-select
        v-model="selectedJobId"
        placeholder="请选择关联岗位"
        clearable
        filterable
        class="w-full"
        :loading="jobListLoading"
      >
        <el-option
          v-for="job in jobList"
          :key="job.id"
          :label="job.positionName"
          :value="job.id"
        />
      </el-select>
    </div>
    <el-upload
      ref="uploadRef"
      :auto-upload="false"
      multiple
      accept=".pdf,.doc,.docx"
      :on-change="handleFileChange"
      :before-upload="beforeUpload"
      :file-list="fileList"
    >
      <el-button type="primary">
        <el-icon><upload-filled /></el-icon>
        选择文件（支持多选）
      </el-button>
      <template #tip>
        <div class="el-upload__tip">
          支持上传 PDF、DOC、DOCX 格式的简历文件，文件大小不超过10MB。可一次选择多个文件批量导入。
        </div>
      </template>
    </el-upload>
    <!-- 批量解析进度提示 -->
    <div v-if="parsing && parseProgress.total > 0" class="mt-3 text-sm text-gray-500">
      <el-progress :percentage="parseProgress.percent" :text-inside="true" :stroke-width="20">
        <span>{{ parseProgress.text }}</span>
      </el-progress>
    </div>
    <div class="flex justify-end mt-4">
      <el-button @click="dialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="submitForm" :loading="loading" :disabled="fileList.length === 0">
        确 定（{{ fileList.length }} 个文件）
      </el-button>
    </div>
  </Dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { UploadFilled } from '@element-plus/icons-vue'
import { ElMessage, ElLoading } from 'element-plus'
import type { UploadFile, UploadUserFile } from 'element-plus/es/components/upload/src/upload'
import * as ResumeApi from '@/api/recruit/resume'

const dialogVisible = ref(false)
const loading = ref(false)
const parsing = ref(false)
const fileList = ref<UploadUserFile[]>([])
/** 独立保存原始 File 对象，避免 el-upload :file-list 双向绑定洗掉 raw */
const rawFiles = ref<File[]>([])

// 岗位选择
const selectedJobId = ref<number | undefined>(undefined)
const jobList = ref<{ id: number; positionName: string }[]>([])
const jobListLoading = ref(false)

// 批量解析进度
const parseProgress = reactive({
  total: 0,
  completed: 0,
  percent: 0,
  text: ''
})

/**
 * 处理文件变更 - 多文件追加模式
 * 不替换已有文件，支持追加新的文件
 */
const handleFileChange = (uploadFile: UploadFile, uploadFiles: UploadUserFile[]) => {
  // 直接使用 el-upload 管理的完整文件列表
  fileList.value = uploadFiles
  // 提取原始 File 对象，避免 :file-list 双向绑定后 raw 丢失
  rawFiles.value = (uploadFiles as any[]).filter((f: any) => f.raw instanceof File).map((f: any) => f.raw)
}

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

const open = () => {
  dialogVisible.value = true
  fileList.value = []
  rawFiles.value = []
  parseProgress.total = 0
  parseProgress.completed = 0
  parseProgress.percent = 0
  parseProgress.text = ''
  selectedJobId.value = undefined
  // 每次打开重新加载岗位列表（确保数据是最新的）
  fetchJobList()
}

const fetchJobList = async () => {
  jobListLoading.value = true
  try {
    const response = await ResumeApi.getJobListSimple()
    jobList.value = response?.data || response || []
  } catch (error) {
    console.error('获取岗位列表失败:', error)
    jobList.value = []
  } finally {
    jobListLoading.value = false
  }
}

const emit = defineEmits(['success', 'parsed', 'parsed-batch'])

/**
 * 提交表单 - 批量上传并解析多个文件
 */
const submitForm = async () => {
  if (fileList.value.length === 0) {
    ElMessage.warning('请先选择文件')
    return
  }

  const totalFiles = rawFiles.value.length

  // 构建 FormData，将所有文件添加到 "files" 字段
  const formData = new FormData()
  for (const rawFile of rawFiles.value) {
    formData.append('files', rawFile, rawFile.name)
  }

  if (rawFiles.value.length === 0) {
    ElMessage.error('没有有效的文件')
    return
  }

  loading.value = true
  parsing.value = true

  // 初始化进度
  parseProgress.total = totalFiles
  parseProgress.completed = 0
  parseProgress.percent = 0
  parseProgress.text = `正在解析 ${totalFiles} 份简历（0/${totalFiles}）...`

  // 显示全屏等待对话框
  const loadingInstance = ElLoading.service({
    lock: true,
    text: `正在并发解析 ${totalFiles} 份简历，请稍候...`,
    background: 'rgba(0, 0, 0, 0.7)'
  })

  try {
    // 调用批量解析接口
    const response = await ResumeApi.parseResumeFilesBatch(formData, selectedJobId.value)

    // 关闭等待对话框
    loadingInstance.close()

    // response.data 是 ParseBatchResult[] 数组
    const batchResults = response?.data || response || []
    const successResults = batchResults.filter((r: any) => r.success)
    const failedResults = batchResults.filter((r: any) => !r.success)

    // 更新进度为完成
    parseProgress.completed = totalFiles
    parseProgress.percent = 100
    parseProgress.text = `解析完成 - 成功: ${successResults.length}，失败: ${failedResults.length}`

    if (successResults.length === 0) {
      // 全部失败
      const errorList = failedResults.map((r: any) => `${r.fileName}: ${r.error}`).join('\n')
      ElMessage.error(`所有简历解析失败:\n${errorList}`)
      return
    }

    if (failedResults.length > 0) {
      // 部分失败 - 显示警告，列出失败的文件
      const failedNames = failedResults.map((r: any) => r.fileName).join(', ')
      ElMessage.warning(
        `${failedResults.length} 份简历解析失败（${failedNames}），${successResults.length} 份解析成功`
      )
    } else {
      ElMessage.success(`${successResults.length} 份简历全部解析成功`)
    }

    dialogVisible.value = false

    // 触发批量解析事件，传递所有结果
    emit('parsed-batch', batchResults)

    // 兼容旧版单文件事件：如果只有1个文件成功，也触发 parsed 事件
    if (successResults.length === 1) {
      const first = successResults[0]
      // 解压三合一结构，只取中文部分
      const dataToUse = first.data?.chinese ? first.data.chinese : first.data
      emit('parsed', dataToUse)
    }

  } catch (error: any) {
    // 关闭等待对话框
    loadingInstance.close()

    console.error('批量简历解析失败:', error)
    ElMessage.error('批量简历解析失败：' + (error.message || '请稍后重试'))
  } finally {
    loading.value = false
    parsing.value = false
  }
}

defineExpose({ open })
</script>
