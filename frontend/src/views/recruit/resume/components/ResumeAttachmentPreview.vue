<template>
  <el-dialog
    :model-value="visible"
    :title="dialogTitle"
    width="85%"
    :before-close="handleClose"
    destroy-on-close
    @update:model-value="handleDialogVisibleChange"
  >
    <div class="attachment-preview-container">
      <!-- PDF 预览区域 -->
      <div class="preview-area">
        <iframe
          v-if="pdfUrl"
          :src="pdfUrl"
          class="pdf-iframe"
        ></iframe>
        <div v-else-if="loading" class="loading-container">
          <el-icon class="is-loading"><Loading /></el-icon>
          <span>正在加载PDF文件...</span>
        </div>
        <div v-else class="empty-container">
          <el-icon color="#909399"><Document /></el-icon>
          <span>暂无文件可预览</span>
        </div>
      </div>
    </div>

    <template #footer>
      <span class="dialog-footer">
        <el-button type="primary" @click="handleDownload" :loading="downloadLoading">
          <Icon icon="ep:download" class="mr-5px" />
          下载简历
        </el-button>
        <el-checkbox v-model="maskContact" style="line-height: 32px;">
          隐藏联系方式
        </el-checkbox>
        <el-button type="success" @click="handleDownloadStandardized" :loading="standardizeLoading">
          <Icon icon="ep:document-copy" class="mr-5px" />
          下载格式化简历
        </el-button>
        <el-button @click="handleClose">关闭</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, watch, computed, onUnmounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Loading, Document } from '@element-plus/icons-vue'
import { previewResumeAttachment, downloadResumeAttachment, downloadStandardizedResume } from '@/api/recruit/resume'

interface Props {
  visible: boolean
  resumeId: number
  fileName?: string
  name?: string
  appliedPosition?: string
}

const props = defineProps<Props>()
const emit = defineEmits<{
  'update:visible': [value: boolean]
  close: []
}>()

const loading = ref(false)
const downloadLoading = ref(false)
const standardizeLoading = ref(false)
const maskContact = ref(false)
const pdfUrl = ref<string>('')

const dialogTitle = computed(() => {
  const date = new Date().toISOString().slice(0, 10).replace(/-/g, '')
  const name = props.name || '未知'
  const position = props.appliedPosition || '未指定职位'
  return `${position}-${name}-${date}-JY推荐`
})

const loadPdf = async () => {
  if (!props.resumeId) return

  loading.value = true

  try {
    const response = await previewResumeAttachment(props.resumeId)
    
    let blob: Blob
    if (response instanceof Blob) {
      if (response.type === 'application/octet-stream' || response.type === '') {
        const arrayBuffer = await response.arrayBuffer()
        blob = new Blob([arrayBuffer], { type: 'application/pdf' })
      } else {
        blob = response
      }
    } else {
      blob = new Blob([response], { type: 'application/pdf' })
    }
    
    if (pdfUrl.value) {
      URL.revokeObjectURL(pdfUrl.value)
    }
    pdfUrl.value = URL.createObjectURL(blob) + '#toolbar=0'
    
  } catch {
    ElMessage.error('加载PDF文件失败')
  } finally {
    loading.value = false
  }
}

const handleDownload = async () => {
  if (!props.resumeId) {
    ElMessage.warning('简历ID不存在')
    return
  }
  
  const downloadName = props.name || '未知'
  const downloadPosition = props.appliedPosition || '未指定职位'

  downloadLoading.value = true
  try {
    await downloadResumeAttachment(props.resumeId, downloadPosition, downloadName)
    ElMessage.success('下载成功')
  } catch {
    ElMessage.error('下载失败')
  } finally {
    downloadLoading.value = false
  }
}

const handleDownloadStandardized = async () => {
  if (!props.resumeId) {
    ElMessage.warning('简历ID不存在')
    return
  }

  standardizeLoading.value = true
  try {
    await downloadStandardizedResume(props.resumeId, props.name || '未知', maskContact.value)
    ElMessage.success('格式化简历下载成功')
  } catch {
    ElMessage.error('格式化简历下载失败，请确保简历附件存在且可解析')
  } finally {
    standardizeLoading.value = false
  }
}

const handleDialogVisibleChange = (value: boolean) => {
  emit('update:visible', value)
  if (!value) {
    emit('close')
  }
}

const handleClose = () => {
  emit('update:visible', false)
  emit('close')
}

const cleanup = () => {
  if (pdfUrl.value) {
    URL.revokeObjectURL(pdfUrl.value.replace('#toolbar=0', ''))
    pdfUrl.value = ''
  }
  loading.value = false
}

watch(() => [props.visible, props.resumeId], ([newVisible, newId]) => {
  if (newVisible && newId) {
    loadPdf()
  } else if (!newVisible) {
    cleanup()
  }
}, { immediate: true })

onUnmounted(() => {
  cleanup()
})
</script>

<style scoped>
.attachment-preview-container {
  display: flex;
  flex-direction: column;
  height: 75vh;
}

.preview-area {
  flex: 1;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  overflow: hidden;
  background: #f5f5f5;
}

.pdf-iframe {
  width: 100%;
  height: 100%;
  border: none;
}

.loading-container,
.empty-container {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  height: 100%;
  gap: 12px;
  color: #909399;
}

.loading-container .el-icon {
  font-size: 32px;
  color: #409eff;
}

.empty-container .el-icon {
  font-size: 32px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}
</style>