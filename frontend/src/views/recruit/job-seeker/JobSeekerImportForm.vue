<template>
  <Dialog v-model="dialogVisible" title="导入求职者" width="500px">
    <el-upload
      ref="uploadRef"
      :auto-upload="false"
      :limit="1"
      accept=".xlsx,.xls"
      :on-change="handleFileChange"
      :file-list="fileList"
      drag
    >
      <el-icon class="el-icon--upload"><upload-filled /></el-icon>
      <div class="el-upload__text">
        将文件拖到此处，或<em>点击上传</em>
      </div>
      <template #tip>
        <div class="el-upload__tip">
          请上传Excel文件，文件大小不超过10MB
        </div>
      </template>
    </el-upload>
    <div class="flex justify-between mt-4">
      <el-button type="primary" link @click="downloadTemplate">
        <el-icon><Download /></el-icon>
        下载导入模板
      </el-button>
      <div>
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitForm" :loading="loading">
          确 定
        </el-button>
      </div>
    </div>
  </Dialog>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { UploadFilled, Download } from '@element-plus/icons-vue'
import { ElMessage, ElUpload } from 'element-plus'
import type { UploadFile, UploadFiles, UploadUserFile } from 'element-plus/es/components/upload/src/upload'
import * as JobSeekerApi from '@/api/recruit/job-seeker'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

const dialogVisible = ref(false)
const loading = ref(false)
const fileList = ref<UploadUserFile[]>([])
const uploadRef = ref<InstanceType<typeof ElUpload>>()

const handleFileChange = (uploadFile: UploadFile, uploadFiles: UploadFiles) => {
  const file = uploadFile as UploadUserFile
  fileList.value = [file]
}

const open = () => {
  dialogVisible.value = true
  fileList.value = []
}

const emit = defineEmits(['success'])

const downloadTemplate = async () => {
  try {
    const response = await EmployeeApi.downloadTemplate()
    if (!response) {
      throw new Error('服务器返回空响应')
    }
    if (!(response instanceof Blob)) {
      throw new Error('无效的响应类型')
    }
    
    // Create blob from response
    const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
    const url = window.URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.setAttribute('download', '员工导入模板.xlsx')
    document.body.appendChild(link)
    link.click()
    
    // Cleanup
    setTimeout(() => {
      document.body.removeChild(link)
      window.URL.revokeObjectURL(url)
    }, 100)
  } catch (err) {
    console.error('模板下载失败:', err)
    ElMessage.error('模板下载失败: ' + (err instanceof Error ? err.message : '服务器错误'))
  }
}

const submitForm = async () => {
  if (fileList.value.length === 0) {
    ElMessage.warning('请先上传文件')
    return
  }

  const formData = new FormData()
  const file = fileList.value[0]
  if (file.raw instanceof Blob) {
    formData.append('file', file.raw, file.name)
  } else {
    ElMessage.error('无效的文件格式')
    return
  }

  loading.value = true
  try {
    await EmployeeApi.importEmployee(formData)
    ElMessage.success(t('common.importSuccess'))
    dialogVisible.value = false
    emit('success')
  } finally {
    loading.value = false
  }
}

defineExpose({ open })
</script>
