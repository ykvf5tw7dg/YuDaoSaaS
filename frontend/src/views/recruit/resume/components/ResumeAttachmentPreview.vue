<template>
  <el-dialog
    :model-value="visible"
    :title="dialogTitle"
    width="80%"
    :before-close="handleClose"
    destroy-on-close
    @update:model-value="handleDialogVisibleChange"
  >
    <div class="attachment-preview-container">
      <!-- 预览区域 -->
      <div class="preview-area">
        <iframe
          v-if="pdfUrl"
          ref="iframeRef"
          :src="pdfUrl"
          width="100%"
          height="100%"
          frameborder="0"
          class="pdf-iframe"
        >
          您的浏览器不支持 iframe，请升级浏览器或使用其他方式查看 PDF。
        </iframe>
        
        <div v-else-if="loading" class="loading-container">
          <el-icon class="is-loading">
            <Loading />
          </el-icon>
          <span>正在加载PDF文件...</span>
        </div>
        <div v-else-if="error" class="error-container">
          <el-icon color="#F56C6C">
            <Warning />
          </el-icon>
          <span>{{ error }}</span>
        </div>
        <div v-else class="empty-container">
          <el-icon color="#909399">
            <Document />
          </el-icon>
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
import {previewResumeAttachment} from '@/api/recruit/resume'

interface Props {
  visible: boolean
  resumeId: number
  fileName?: string
}

const props = defineProps<Props>()
const emit = defineEmits<{
  'update:visible': [value: boolean]
  close: []
}>()

// 状态
const pdfUrl = ref<string>('')
const loading = ref(false)
const error = ref<string>('')
const iframeRef = ref<HTMLIFrameElement | null>(null)

// 计算属性
const dialogTitle = computed(() => {
  return props.fileName ? `预览简历附件 - ${props.fileName}` : '预览简历附件'
})

// 创建 blob URL
const createBlobUrl = (blob: Blob): string => {
  return URL.createObjectURL(blob)
}

// 清理 blob URL
const revokeBlobUrl = (url: string) => {
  URL.revokeObjectURL(url)
}

// 清理资源
const cleanup = () => {
  if (pdfUrl.value) {
    revokeBlobUrl(pdfUrl.value)
    pdfUrl.value = ''
  }
  loading.value = false
  error.value = ''
}

// 加载 PDF 文件
const loadPdf = async () => {
  if (!props.resumeId) {
    error.value = '未指定简历ID'
    return
  }

  // 清理之前的 blob URL
  if (pdfUrl.value) {
    revokeBlobUrl(pdfUrl.value)
    pdfUrl.value = ''
  }

  loading.value = true
  error.value = ''

  try {
    const response = await previewResumeAttachment(props.resumeId)
    
    let blob: Blob
    
    // 确保响应是 Blob 类型
    if (response instanceof Blob) {
      // 如果类型是 application/octet-stream，转换为 application/pdf
      if (response.type === 'application/octet-stream' || response.type === '') {
        // 重新创建Blob，指定正确的MIME类型
        const arrayBuffer = await response.arrayBuffer()
        blob = new Blob([arrayBuffer], { type: 'application/pdf' })
      } else {
        blob = response
      }
    } else {
      // 如果不是 Blob，尝试转换为 Blob
      blob = new Blob([response], { type: 'application/pdf' })
    }
    
    // 创建 blob URL
    pdfUrl.value = createBlobUrl(blob)
    
  } catch (err) {
    error.value = '加载PDF文件失败，请稍后重试'
    ElMessage.error('加载PDF文件失败')
  } finally {
    loading.value = false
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

// 监听 visible 和 resumeId 变化，加载 PDF
watch(() => [props.visible, props.resumeId], ([newVisible, newId]) => {
  if (newVisible && newId) {
    // 只有当对话框可见且有简历ID时才加载
    loadPdf()
  } else if (!newVisible) {
    // 对话框不可见时清理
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
  height: 70vh;
}

.preview-area {
  flex: 1;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  overflow: hidden;
  background: #fafafa;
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
  gap: 12px;
}
</style>
