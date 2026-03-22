<template>
  <Dialog v-model="dialogVisible" :title="title" :width="width">
    <div class="grid grid-cols-1 lg:grid-cols-2 gap-4 h-full">
      <!-- 左侧列：文件上传和邮件服务器配置 -->
      <div class="space-y-4">
        <el-card style="min-height: 160px;">
          <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">员工花名册文件:</label>
              <el-upload
                :auto-upload="false" :limit="1" accept=".xlsx,.xls" @change="handleEmployeeFileChange"
                :on-remove="handleEmployeeFileRemove" :on-exceed="handleEmployeeFileExceed" :file-list="employeeFileList">
                <el-button type="primary">选择文件</el-button>
                <template #tip>
                  <div class="el-upload__tip text-xs text-gray-500 mt-1">
                    支持 .xlsx, .xls 格式
                  </div>
                </template>
              </el-upload>
            </div>

            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">工资明细文件:</label>
              <el-upload
                :auto-upload="false" :limit="1" accept=".xlsx,.xls" @change="handleSalaryFileChange"
                :on-remove="handleSalaryFileRemove" :on-exceed="handleSalaryFileExceed" :file-list="salaryFileList">
                <el-button type="primary">选择文件</el-button>
                <template #tip>
                  <div class="el-upload__tip text-xs text-gray-500 mt-1">
                    支持 .xlsx, .xls 格式
                  </div>
                </template>
              </el-upload>
            </div>
          </div>
        </el-card>

        <el-card>
          <div class="grid grid-cols-1">
            <el-form-item label="SMTP服务器:">
              <el-input v-model="mailConfig.server" placeholder="smtp.example.com"/>
            </el-form-item>

            <el-form-item label="端　口:">
              <el-input v-model="mailConfig.port" type="number" placeholder="587"/>
            </el-form-item>

            <el-form-item label="用户名:">
              <el-input v-model="mailConfig.username" placeholder="your_email@example.com"/>
            </el-form-item>

            <el-form-item label="密　码:">
              <el-input v-model="mailConfig.password" type="password" placeholder="邮箱密码或授权码" show-password/>
            </el-form-item>

            <el-form-item label="发件人:">
              <el-input v-model="mailConfig.fromAddress" placeholder="your_email@example.com"/>
            </el-form-item>
          </div>
        </el-card>
      </div>

      <!-- 右侧列：服务器返回的日志 -->
      <div class="h-full">
        <el-card class="h-full">
          <div class="mb-2 flex items-center justify-between">
            <div>
              <span class="font-medium">连接状态: </span>
              <el-tag :type="getStatusTagType">
                {{ getStatusText }}
              </el-tag>
            </div>
            <!-- 手动重连按钮 -->
            <el-button
              v-if="websocketStatus === 'DISCONNECTED'"
              type="primary"
              size="small"
              @click="handleManualReconnect"
              :loading="reconnecting">
              重新连接
            </el-button>
          </div>

          <div v-if="processingStatus" class="mb-2">
            <span class="font-medium">当前状态: </span>
            <span>{{ processingStatus }}</span>
          </div>

          <div
            v-if="progressMessages.length > 0"
            class="overflow-y-auto border rounded p-2 progress-messages-container"
            style="max-height: 340px;">
            <div v-for="(msg, index) in progressMessages" :key="index" class="text-sm py-1 border-b border-gray-100 last:border-b-0">
              <div class="flex items-start">
                <span :class="getMessageColorClass(msg.status) + ' mr-2'">▶</span>
                <div class="flex-1">
                  <div class="flex justify-between items-start">
                    <span :class="getMessageColorClass(msg.status)">{{ msg.message }}</span>
                    <span class="text-xs text-gray-400 ml-2 whitespace-nowrap">{{ formatTimestamp(msg.timestamp) }}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </el-card>
      </div>
    </div>

    <template #footer>
      <div class="flex justify-end space-x-3">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="processFiles" :loading="loading" :disabled="!canProcess">
          开始处理
        </el-button>
      </div>
    </template>
  </Dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, computed, onUnmounted } from 'vue'
import { propTypes } from '@/utils/propTypes'
import type { UploadFile, UploadUserFile } from 'element-plus/es/components/upload/src/upload'
import { ElMessage } from 'element-plus'
import Dialog from '@/components/Dialog/src/Dialog.vue'
import { sendPayslip, loadMailConfig, saveMailConfig } from '@/api/labor/salary'
import { getAccessToken } from '@/utils/auth'
import { WebSocketManager, WebSocketStatus } from '@/utils/websocket'

const dialogVisible = ref(false)
const loading = ref(false)
const employeeFileName = ref('未选择文件')
const salaryFileName = ref('未选择文件')
const employeeFileList = ref<UploadUserFile[]>([])
const salaryFileList = ref<UploadUserFile[]>([])
const websocketStatus = ref<WebSocketStatus>('DISCONNECTED')
const processingStatus = ref('')
const progressMessages = ref<Array<{ status: string, message: string, timestamp: string }>>([])
const reconnecting = ref(false)
const retryCount = ref(0)

// WebSocket 管理器实例
let wsManager: WebSocketManager | null = null
// 状态同步定时器
let statusSyncTimer: ReturnType<typeof setInterval> | null = null

const mailConfig = reactive({
  server: 'smtp.exmail.qq.com',
  port: 465,
  username: 'yangqiongna@joyangconsulting.com',
  password: '',
  fromAddress: 'yangqiongna@joyangconsulting.com'
})

const canProcess = computed(() => {
  return employeeFileList.value.length > 0 &&
    salaryFileList.value.length > 0 &&
    mailConfig.server &&
    mailConfig.username &&
    mailConfig.password
})

// 状态标签类型
const getStatusTagType = computed(() => {
  switch (websocketStatus.value) {
    case 'CONNECTED':
      return 'success'
    case 'CONNECTING':
    case 'RECONNECTING':
      return 'warning'
    case 'DISCONNECTED':
    default:
      return 'danger'
  }
})

// 状态文本
const getStatusText = computed(() => {
  switch (websocketStatus.value) {
    case 'CONNECTED':
      return '已连接'
    case 'CONNECTING':
      return '连接中...'
    case 'RECONNECTING':
      return `重连中(${retryCount.value}次)...`
    case 'DISCONNECTED':
    default:
      return '已断开'
  }
})

const handleEmployeeFileChange = (uploadFile: UploadFile) => {
  console.log('员工文件change事件触发:', uploadFile)
  const file = uploadFile as UploadUserFile
  employeeFileList.value = [file]
  employeeFileName.value = file.name
}

const handleEmployeeFileRemove = () => {
  employeeFileList.value = []
  employeeFileName.value = '未选择文件'
}

const handleSalaryFileRemove = () => {
  salaryFileList.value = []
  salaryFileName.value = '未选择文件'
}

const handleEmployeeFileExceed = (files: FileList) => {
  employeeFileList.value = []
  setTimeout(() => {
    const file = files[0]
    employeeFileList.value = [{
      name: file.name,
      raw: file
    } as UploadUserFile]
    employeeFileName.value = file.name
  }, 0)
}

const handleSalaryFileExceed = (files: FileList) => {
  salaryFileList.value = []
  setTimeout(() => {
    const file = files[0]
    salaryFileList.value = [{
      name: file.name,
      raw: file
    } as UploadUserFile]
    salaryFileName.value = file.name
  }, 0)
}

const handleSalaryFileChange = (uploadFile: UploadFile) => {
  console.log('工资文件change事件触发:', uploadFile)
  const file = uploadFile as UploadUserFile
  salaryFileList.value = [file]
  salaryFileName.value = file.name
}

// 初始化 WebSocket 管理器
const initWebSocketManager = () => {
  if (wsManager) {
    return wsManager
  }
  
  wsManager = new WebSocketManager({
    maxRetries: 10,
    initialDelay: 1000,
    maxDelay: 30000,
    heartbeatInterval: 30000,
    heartbeatTimeout: 10000
  })
  
  // 监听状态变化
  wsManager.onStatus((status, count) => {
    websocketStatus.value = status
    if (count !== undefined) {
      retryCount.value = count
    }
  })
  
  // 监听消息
  wsManager.onMessage((data) => {
    handleSocketMessage(data)
  })
  
  // 重连成功后提示用户
  wsManager.onReconnectSuccess(() => {
    console.log('[PayslipSendDialog] WebSocket 重连成功')
    ElMessage.success('WebSocket 重连成功，连接已恢复')
    // 注意：由于 WebSocket 是实时推送，断线期间的消息无法恢复
    // 如果正在处理工资条，建议用户检查处理结果或重新提交
    if (processingStatus.value && !progressMessages.value.some(m => m.status === 'completed')) {
      ElMessage.warning('断线期间可能丢失了部分处理消息，建议检查处理结果')
    }
  })
  
  // 定期同步状态（每5秒检查一次实际连接状态）
  statusSyncTimer = setInterval(() => {
    if (wsManager) {
      const actualState = wsManager.getActualState()
      if (actualState !== websocketStatus.value) {
        console.log('[PayslipSendDialog] 状态不同步，修正:', websocketStatus.value, '->', actualState)
        websocketStatus.value = actualState
      }
    }
  }, 5000)
  
  return wsManager
}

// 连接 WebSocket
const connectWebSocket = () => {
  const manager = initWebSocketManager()
  
  // 使用环境变量配置 WebSocket 地址
  const baseUrl = import.meta.env.VITE_BASE_URL || ''
  const token = getAccessToken()
  const wsUrl = baseUrl.replace(/^http/, 'ws') + '/infra/ws?token=' + token
  
  console.log('正在连接 WebSocket:', wsUrl)
  manager.connect(wsUrl)
}

// 处理 WebSocket 消息
const handleSocketMessage = (data: any) => {
  let messageObj = {
    status: 'info',
    message: '',
    timestamp: new Date().toISOString()
  }
  
  // 处理框架消息格式
  if (data.type === 'process_update' && data.content) {
    try {
      const content = typeof data.content === 'string' ? JSON.parse(data.content) : data.content
      const messageType = content.type || 'info'
      messageObj = {
        status: messageType,
        message: content.message || '',
        timestamp: content.timestamp ? new Date(content.timestamp).toISOString() : new Date().toISOString()
      }
    } catch (e) {
      console.error('解析 content 失败:', e)
      messageObj.message = data.content
    }
  } else if (data.type) {
    messageObj.message = data.content || data.type
  } else if (data.status) {
    messageObj = {
      status: data.status,
      message: data.message || '',
      timestamp: data.timestamp || new Date().toISOString()
    }
  } else if (typeof data === 'string') {
    messageObj.message = data
  }

  progressMessages.value.push(messageObj)
  processingStatus.value = messageObj.message

  // 自动滚动到最新的消息
  setTimeout(() => {
    const messageContainer = document.querySelector('.progress-messages-container')
    if (messageContainer) {
      messageContainer.scrollTop = messageContainer.scrollHeight
    }
  }, 100)
}

// 获取消息颜色类名
const getMessageColorClass = (status: string) => {
  switch (status) {
    case 'started':
      return 'text-blue-500'
    case 'validating':
      return 'text-yellow-500'
    case 'processing':
    case 'progress':
      return 'text-purple-500'
    case 'completed':
    case 'success':
      return 'text-green-500'
    case 'failed':
    case 'error':
      return 'text-red-500'
    case 'warning':
      return 'text-orange-500'
    case 'info':
      return 'text-gray-500'
    default:
      return 'text-gray-500'
  }
}

// 格式化时间戳
const formatTimestamp = (timestamp: string) => {
  if (!timestamp) return ''
  try {
    const date = new Date(timestamp)
    return date.toLocaleTimeString('zh-CN', {
      hour: '2-digit',
      minute: '2-digit',
      second: '2-digit'
    })
  } catch (error) {
    return timestamp
  }
}

// 加载邮件配置
const loadMailConfigFromServer = async () => {
  try {
    const response = await loadMailConfig()
    if (response) {
      mailConfig.server = response.server || ''
      mailConfig.port = response.port || 465
      mailConfig.username = response.username || ''
      mailConfig.password = response.password || ''
      mailConfig.fromAddress = response.fromAddress || ''
    }
  } catch (error) {
    console.error('加载邮件配置失败:', error)
  }
}

// 手动重连
const handleManualReconnect = () => {
  if (wsManager) {
    reconnecting.value = true
    wsManager.reconnect()
    
    // 短暂延迟后重置状态
    setTimeout(() => {
      reconnecting.value = false
    }, 1000)
  }
}

// 组件卸载时关闭连接
onUnmounted(() => {
  // 清理状态同步定时器
  if (statusSyncTimer) {
    clearInterval(statusSyncTimer)
    statusSyncTimer = null
  }
  // 关闭WebSocket连接
  if (wsManager) {
    wsManager.close()
    wsManager = null
  }
})

const processFiles = async () => {
  loading.value = true
  processingStatus.value = ''
  progressMessages.value = []
  
  try {
    if (employeeFileList.value.length === 0 || salaryFileList.value.length === 0) {
      ElMessage.error('请选择员工花名册文件和工资明细文件')
      return
    }

    const formData = new FormData()
    formData.append('employee-file', employeeFileList.value[0].raw!)
    formData.append('salary-file', salaryFileList.value[0].raw!)
    formData.append('mail-config', JSON.stringify(mailConfig))

    await saveMailConfig({ ...mailConfig })
    const response = await sendPayslip(formData)

    if (response && response.data.status === 'processing_started') {
      if (wsManager && wsManager.isConnected()) {
        ElMessage.success('文件上传成功，开始处理工资条')
      } else {
        ElMessage.warning('WebSocket 连接未就绪，但处理已开始')
      }
    } else {
      ElMessage.error('服务器返回数据异常')
    }
  } catch (error) {
    console.error('处理文件失败:', error)
    ElMessage.error('文件处理失败，请重试')
  } finally {
    loading.value = false
  }
}

const open = () => {
  dialogVisible.value = true
  employeeFileList.value = []
  salaryFileList.value = []
  employeeFileName.value = '未选择文件'
  salaryFileName.value = '未选择文件'
  websocketStatus.value = 'DISCONNECTED'
  processingStatus.value = ''
  progressMessages.value = []
  retryCount.value = 0

  // 初始化并连接 WebSocket
  connectWebSocket()

  // 加载邮件配置
  loadMailConfigFromServer()
}

const emit = defineEmits(['success'])

defineProps({
  title: propTypes.string.def('工资条生成与发送'),
  width: propTypes.oneOfType([String, Number]).def('1000px')
})

defineExpose({ open })
</script>

<style scoped>
.payslip-send-dialog {
  height: 600px;
  overflow-y: auto;
}

.progress-messages-container {
  min-height: 200px;
  max-height: 400px;
}
</style>
