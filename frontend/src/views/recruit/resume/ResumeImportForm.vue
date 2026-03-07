<template>
  <Dialog v-model="dialogVisible" title="导入简历" width="500px">
    <el-upload
      ref="uploadRef"
      :auto-upload="false"
      :limit="1"
      accept=".pdf,.doc,.docx"
      :on-change="handleFileChange"
      :before-upload="beforeUpload"
      :file-list="fileList"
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
    <div class="flex justify-end mt-4">
      <el-button @click="dialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="submitForm" :loading="loading">
        确 定
      </el-button>
    </div>
  </Dialog>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { UploadFilled } from '@element-plus/icons-vue'
import { ElMessage, ElUpload, ElLoading } from 'element-plus'
import type { UploadFile, UploadUserFile } from 'element-plus/es/components/upload/src/upload'
import * as ResumeApi from '@/api/recruit/resume'

const dialogVisible = ref(false)
const loading = ref(false)
const fileList = ref<UploadUserFile[]>([])

const handleFileChange = (uploadFile: UploadFile) => {
  const file = uploadFile as UploadUserFile
  fileList.value = [file]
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
}

const emit = defineEmits(['success', 'parsed'])

const submitForm = async () => {
  if (fileList.value.length === 0) {
    ElMessage.warning('请先上传文件')
    return
  }

  const formData = new FormData()
  const file = fileList.value[0]
  if (file.raw instanceof Blob) {
    formData.append('resumeFile', file.raw, file.name)  // 注意参数名改为'file'以匹配parseResumeFile API
  } else {
    ElMessage.error('无效的文件格式')
    return
  }

  loading.value = true
  
  // 显示全屏等待对话框
  const loadingInstance = ElLoading.service({
    lock: true,
    text: '正在解析简历文件，请稍候...',
    background: 'rgba(0, 0, 0, 0.7)'
  })

  try {
    // 调用parseResumeFile而不是uploadResume
    const response = await ResumeApi.parseResumeFile(formData)
    
    // 关闭等待对话框
    loadingInstance.close()
    
    ElMessage.success('简历解析成功')
    dialogVisible.value = false
    
    // 触发新的事件，传递解析结果
    emit('parsed', response.data)
  } catch (error: any) {
    // 关闭等待对话框
    loadingInstance.close()
    
    console.error('简历解析失败:', error)
    ElMessage.error('简历解析失败：' + (error.message || '请稍后重试'))
  } finally {
    loading.value = false
  }
}

defineExpose({ open })
</script>
