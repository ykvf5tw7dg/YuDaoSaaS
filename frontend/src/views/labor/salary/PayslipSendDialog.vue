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
              <el-input v-model="mailConfig.from_address" placeholder="your_email@example.com"/>
            </el-form-item>
          </div>
        </el-card>
      </div>

      <!-- 右侧列：服务器返回的日志 -->
      <div class="h-full">
        <el-card class="h-full">
          <div class="mb-2">
            <span class="font-medium">连接状态: </span>
            <el-tag
              :type="websocketStatus === 'CONNECTED' ? 'success' : websocketStatus === 'CONNECTING' ? 'warning' : 'danger'">
              {{ websocketStatus === 'CONNECTED' ? '已连接' : websocketStatus === 'CONNECTING' ? '连接中' : '已断开' }}
            </el-tag>
          </div>

          <div v-if="processingStatus" class="mb-2">
            <span class="font-medium">当前状态: </span>
            <span>{{ processingStatus }}</span>
          </div>

          <div
v-if="progressMessages.length > 0" class="overflow-y-auto border rounded p-2 progress-messages-container"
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
import {ref, reactive, computed, onUnmounted} from 'vue'
import {propTypes} from '@/utils/propTypes'
import type {UploadFile, UploadUserFile} from 'element-plus/es/components/upload/src/upload'
import {ElMessage} from 'element-plus'
import Dialog from '@/components/Dialog/src/Dialog.vue'
import {sendPayslip, loadMailConfig, saveMailConfig} from '@/api/labor/salary'
import {io, Socket} from 'socket.io-client'

const dialogVisible = ref(false)
const loading = ref(false)
const employeeFileName = ref('未选择文件')
const salaryFileName = ref('未选择文件')
const employeeFileList = ref<UploadUserFile[]>([])
const salaryFileList = ref<UploadUserFile[]>([])
const websocketStatus = ref<'DISCONNECTED' | 'CONNECTING' | 'CONNECTED'>('DISCONNECTED')
const processingStatus = ref('')
const progressMessages = ref<Array<{ status: string, message: string, timestamp: string }>>([])
const socket = ref<Socket | null>(null)

const mailConfig = reactive({
  server: 'smtp.exmail.qq.com',
  port: 465,
  username: 'yangqiongna@joyangconsulting.com',
  password: '',
  from_address: 'yangqiongna@joyangconsulting.com'
})

const canProcess = computed(() => {
  return employeeFileList.value.length > 0 &&
    salaryFileList.value.length > 0 &&
    mailConfig.server &&
    mailConfig.username &&
    mailConfig.password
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
  // 清除已选择的文件并用新文件替换
  employeeFileList.value = []
  // 使用 setTimeout 确保 DOM 更新后再设置新文件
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
  // 清除已选择的文件并用新文件替换
  salaryFileList.value = []
  // 使用 setTimeout 确保 DOM 更新后再设置新文件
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

// 建立 Socket.IO 连接
const connectSocketIO = () => {
  // 使用环境变量配置 WebSocket 地址
  const socketUrl = import.meta.env.VITE_QA_API_BASE_URL
  socket.value = io(socketUrl, {
    transports: ['websocket', 'polling'], // 优先尝试 WebSocket
    upgrade: true,
    forceNew: false,
    reconnection: true,
    reconnectionAttempts: Infinity,
    reconnectionDelay: 1000,
    reconnectionDelayMax: 5000,
    timeout: 20000,
    autoConnect: true
  });

  // 连接事件
  socket.value?.on('connect', () => {
    console.log('✅ 连接成功, ID:', socket.value?.id);
    websocketStatus.value = 'CONNECTED'
  });

  // 连接错误事件 - 详细错误信息
  socket.value?.on('connect_error', (error) => {
    console.error('❌ 连接错误:', error);

    // 如果是 WebSocket 错误，显示详细原因
    if (error.message.includes('websocket')) {
      console.log('提示: 可能服务器未正确配置 WebSocket 支持');
    }
  });

  // 断开连接事件
  socket.value?.on('disconnect', (reason) => {
    console.log('⚠️ 断开连接:', reason);
    websocketStatus.value = 'DISCONNECTED'
  });

  // 重连尝试事件
  socket.value?.on('reconnect_attempt', (attempt) => {
    console.log('尝试重新连接 (' + attempt + ')');
    websocketStatus.value = 'CONNECTING'
  });

  socket.value?.on('reconnect', (attempt) => {
    console.log('重新连接成功 (尝试次数: ' + attempt + ')');
    websocketStatus.value = 'CONNECTED'
  });

  // 监听服务器消息
  socket.value?.on('process_update', (data) => {
    console.log('服务器: ' + JSON.stringify(data));
    handleSocketMessage(data.message);
  });

  socket.value?.on('log', (data) => {
    console.log('响应: ' + JSON.stringify(data));
  });
}

// 处理 Socket.IO 消息
const handleSocketMessage = (messageData: any) => {
  // 根据不同的 status 设置不同的颜色和显示
  const messageObj = {
    status: messageData.status,
    message: messageData.message,
    timestamp: messageData.timestamp
  }

  progressMessages.value.push(messageObj)
  processingStatus.value = messageData.message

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
      return 'text-purple-500'
    case 'completed':
      return 'text-green-500'
    case 'failed':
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
      // 逐个赋值以确保响应式更新
      mailConfig.server = response.server || ''
      mailConfig.port = response.port || 465
      mailConfig.username = response.username || ''
      mailConfig.password = response.password || ''
      mailConfig.from_address = response.from_address || ''
    }
  } catch (error) {
    console.error('加载邮件配置失败:', error)
    // 失败时使用默认配置
  }
}

// 组件卸载时关闭连接
onUnmounted(() => {
  if (socket.value) {
    socket.value.disconnect()
    socket.value = null
  }
})

const processFiles = async () => {
  loading.value = true
  // 清空处理状态和消息
  processingStatus.value = ''
  progressMessages.value = []
  try {
    // 检查是否选择了文件
    if (employeeFileList.value.length === 0 || salaryFileList.value.length === 0) {
      ElMessage.error('请选择员工花名册文件和工资明细文件')
      return
    }

    // 创建FormData对象
    const formData = new FormData()

    // 添加文件
    formData.append('employee-file', employeeFileList.value[0].raw!)
    formData.append('salary-file', salaryFileList.value[0].raw!)

    // 添加邮件配置（转换为JSON字符串）
    formData.append('mail-config', JSON.stringify(mailConfig))

    // 保存邮件配置到服务器，使用解构创建普通对象避免传递 proxy
    await saveMailConfig({...mailConfig})

    // 调用API发送文件
    const response = await sendPayslip(formData)

    // 获取 sessionId 并建立 Socket.IO 连接
    if (response && response.sessionId) {
      socket.value?.emit("register_client", {"session_id": response.sessionId})
      ElMessage.success('文件上传成功，开始处理工资条')
    } else {
      ElMessage.error('服务器返回数据异常，无法建立实时连接')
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
  // 重置表单和Socket.IO状态
  employeeFileList.value = []
  salaryFileList.value = []
  employeeFileName.value = '未选择文件'
  salaryFileName.value = '未选择文件'
  websocketStatus.value = 'DISCONNECTED'
  processingStatus.value = ''
  progressMessages.value = []

  // 关闭现有的Socket.IO连接
  if (!socket.value) {
    connectSocketIO()
  } else {
    websocketStatus.value = 'CONNECTED'
  }

  // 加载邮件配置
  loadMailConfigFromServer()
}

const emit = defineEmits(['success'])

defineProps({
  title: propTypes.string.def('工资条生成与发送'),
  width: propTypes.oneOfType([String, Number]).def('1000px')
})

defineExpose({open})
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
