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
      <!-- 工具栏 -->
      <div class="toolbar">
        <el-button type="primary" @click="handleDownload" :loading="downloadLoading">
          <Icon icon="ep:download" class="mr-5px" />
          下载简历
        </el-button>
      </div>
      
      <!-- PDF 预览区域 -->
      <div class="preview-area" ref="previewContainer">
        <div v-if="loading" class="loading-container">
          <el-icon class="is-loading"><Loading /></el-icon>
          <span>正在加载PDF文件...</span>
        </div>
        <div v-else-if="error" class="error-container">
          <el-icon color="#F56C6C"><Warning /></el-icon>
          <span>{{ error }}</span>
        </div>
        <div v-else-if="pdfUrl" class="pdf-wrapper">
          <iframe :src="pdfUrl" class="pdf-iframe"></iframe>
        </div>
        <div v-else class="empty-container">
          <el-icon color="#909399"><Document /></el-icon>
          <span>暂无文件可预览</span>
        </div>
      </div>
    </div>

    <template #footer>
      <span class="dialog-footer">
        <el-button @click="handleClose">关闭</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, watch, computed, onUnmounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Loading, Warning, Document } from '@element-plus/icons-vue'
import { previewResumeAttachment, downloadResumeAttachment } from '@/api/recruit/resume'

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

// 状态
const loading = ref(false)
const error = ref<string>('')
const downloadLoading = ref(false)
const pdfUrl = ref<string>('')

// 计算属性
const dialogTitle = computed(() => {
  const date = new Date().toISOString().slice(0, 10).replace(/-/g, '')
  const name = props.name || '未知'
  const position = props.appliedPosition || '未指定职位'
  return `${position}-${name}-${date}-JY推荐`
})

// 加载 PDF 文件
const loadPdf = async () => {
  if (!props.resumeId) {
    error.value = '未指定简历ID'
    return
  }

  loading.value = true
  error.value = ''

  try {
    const response = await previewResumeAttachment(props.resumeId)
    
    let blob: Blob
    if (response instanceof Blob) {
      console.log('PDF response type:', response.type, 'size:', response.size)
      if (response.type === 'application/octet-stream' || response.type === '') {
        const arrayBuffer = await response.arrayBuffer()
        blob = new Blob([arrayBuffer], { type: 'application/pdf' })
      } else {
        blob = response
      }
    } else {
      blob = new Blob([response], { type: 'application/pdf' })
    }
    
    // 创建 blob URL
    if (pdfUrl.value) {
      URL.revokeObjectURL(pdfUrl.value)
    }
    pdfUrl.value = URL.createObjectURL(blob)
    console.log('PDF blob URL:', pdfUrl.value)
    
  } catch (err) {
    console.error('加载PDF失败:', err)
    error.value = '加载PDF文件失败，请稍后重试'
    ElMessage.error('加载PDF文件失败')
  } finally {
    loading.value = false
  }
}

// 下载简历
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
  } catch (err) {
    ElMessage.error('下载失败')
  } finally {
    downloadLoading.value = false
  }
}

// 处理对话框可见性变化
const handleDialogVisibleChange = (value: boolean) => {
  emit('update:visible', value)
  if (!value) {
    emit('close')
  }
}

// 关闭对话框
const handleClose = () => {
  emit('update:visible', false)
  emit('close')
}

// 清理资源
const cleanup = () => {
  if (pdfUrl.value) {
    URL.revokeObjectURL(pdfUrl.value)
    pdfUrl.value = ''
  }
  error.value = ''
  loading.value = false
}

// 监听 visible 和 resumeId 变化
watch(() => [props.visible, props.resumeId], ([newVisible, newId]) => {
  if (newVisible && newId) {
    loadPdf()
  } else if (!newVisible) {
    cleanup()
  }
}, { immediate: true })

// 组件卸载时清理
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

.toolbar {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 0;
  border-bottom: 1px solid #e4e7ed;
  margin-bottom: 10px;
}

.preview-area {
  flex: 1;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  overflow: hidden;
  background: #f5f5f5;
}

.pdf-wrapper {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
}

.pdf-iframe {
  width: 100%;
  height: 100%;
  border: none;
}

.loading-container,
.error-container,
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

.error-container .el-icon {
  font-size: 32px;
  color: #f56c6c;
}

.empty-container .el-icon {
  font-size: 32px;
  color: #909399;
}

.error-container {
  color: #f56c6c;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
}
</style>
