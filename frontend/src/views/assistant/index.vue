<template>
  <ContentWrap>
    <div class="assistant-container">
      <div class="chat-container">
        <div class="message-list" ref="messageList">
          <div v-for="(message, index) in messages" :key="index" class="message" :class="message.role">
            <div class="avatar">
              <el-icon v-if="message.role === 'user'"><User /></el-icon>
              <el-icon v-else><ChatDotRound /></el-icon>
            </div>
            <div class="content">
              <div v-html="marked(message.content)"></div>
              <div v-if="message.referenced_files?.length" class="file-links">
                <span>参考文件：</span>
                <template v-for="(file, i) in message.referenced_files" :key="i">
                  <a 
                    :href="file.url" 
                    target="_blank"
                    class="file-link"
                  >
                    {{ file.file_name }}
                  </a>
                  <span v-if="i < message.referenced_files.length - 1">&nbsp;</span>
                </template>
              </div>
            </div>
          </div>
        </div>
        
        <div class="input-area">
          <el-input
            v-model="inputMessage"
            type="textarea"
            :rows="3"
            placeholder="请输入您的问题..."
            @keyup.enter="handleSend"
          />
          <el-button type="primary" @click="handleSend" :loading="loading">
            发送
          </el-button>
        </div>
      </div>
    </div>
  </ContentWrap>
</template>

<script lang="ts" setup>
import { ref, nextTick, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { ChatDotRound, User } from '@element-plus/icons-vue'
import { useI18n } from '@/hooks/web/useI18n'
import { ContentWrap } from '@/components/ContentWrap'
import { submitQuestion, loadConversationHistory } from '@/api/assistant'
import { marked } from 'marked'

useI18n()

const inputMessage = ref('')
const loading = ref(false)
const messages = ref<Array<{
  role: string
  content: string
  referenced_files?: Array<{
    file_name: string
    url: string
  }>
}>>([])

onMounted(async () => {
  try {
    const data = await loadConversationHistory()
    if (data?.length > 0) {
      // 调试日志
      // 处理可能的数据结构
      messages.value = data
        .sort((a, b) => (a.createTime || '').localeCompare(b.createTime || ''))
        .flatMap(item => {
          const question = item.question || item.content || ''
          let answerContent = ''
          let referencedFiles: Array<{file_name: string; url: string}> = []
          try {
            const answerObj = item.answer ? JSON.parse(item.answer) : {}
            answerContent = answerObj.answer || item.reply || ''
            referencedFiles = answerObj.referenced_files || []
          } catch (e) {
            console.warn('解析answer JSON失败:', e)
            answerContent = item.answer || item.reply || ''
          }
          return [
            { role: 'user', content: question },
            { role: 'assistant', content: answerContent,referenced_files: referencedFiles}
          ]
        })
        .filter(msg => msg.content.trim())
    } else {
      messages.value = [{
        role: 'assistant',
        content: '您好！我是小乔，请问有什么可以帮您？'
      }]
    }
  } catch (error) {
    console.error('加载历史记录失败:', error)
    ElMessage.error('加载历史记录失败')
    messages.value = [{
      role: 'assistant',
      content: '您好！我是小乔，请问有什么可以帮您？'
    }]
  }
})

const messageList = ref()

const handleSend = async () => {
  if (!inputMessage.value.trim()) {
    ElMessage.warning('请输入问题内容')
    return
  }

  const userMessage = inputMessage.value
  messages.value.push({
    role: 'user',
    content: userMessage
  })
  inputMessage.value = ''
  
  loading.value = true
  messages.value.push({
    role: 'assistant',
    content: '思考中...'
  })

  await nextTick()
  scrollToBottom()

  try {
    console.log('发送请求到服务器...', userMessage)
    const res = await submitQuestion({ question: userMessage })
    console.log('完整服务器响应:', res)
    
    if (!res) {
      throw new Error('服务器返回空响应')
    }
    messages.value.pop() // 移除"思考中"消息
    
    // 构建回复内容
    let replyContent = '未获取到有效回答'
    let referencedFiles: Array<{file_name: string; url: string}> = []
    try {
      const answerObj = res.answer ? JSON.parse(res.answer) : {}
      replyContent = answerObj.answer || res.answer || '未获取到有效回答'
      referencedFiles = answerObj.referenced_files || []
    } catch (e) {
      console.warn('解析answer JSON失败:', e)
      replyContent = res.answer || '未获取到有效回答'
    }
    
    messages.value.push({
      role: 'assistant',
      content: replyContent,
      referenced_files: referencedFiles
    })
  } catch (err) {
    const error = err as Error
    console.error('请求错误详情:', {
      message: error.message,
      stack: error.stack
    })
    messages.value.pop() // 移除"思考中"消息
    ElMessage.error(`请求失败: ${error.message || '请检查服务器连接'}`)
  } finally {
    loading.value = false
    await nextTick()
    scrollToBottom()
  }
}

const scrollToBottom = () => {
  if (messageList.value) {
    messageList.value.scrollTop = messageList.value.scrollHeight
  }
}
</script>

<style lang="scss" scoped>
.assistant-container {
  height: calc(100vh - 120px);
  display: flex;
  flex-direction: column;
  
  .chat-container {
    flex: 1;
    display: flex;
    flex-direction: column;
    border: 1px solid var(--el-border-color);
    border-radius: 4px;
    overflow: hidden;
    
    .message-list {
      flex: 1;
      padding: 20px;
      overflow-y: auto;
      
      .message {
        display: flex;
        margin-bottom: 20px;
        
        .avatar {
          width: 40px;
          height: 40px;
          border-radius: 50%;
          background-color: var(--el-color-primary-light-9);
          display: flex;
          align-items: center;
          justify-content: center;
          margin-right: 12px;
          flex-shrink: 0;
          
          .el-icon {
            font-size: 20px;
            color: var(--el-color-primary);
          }
        }
        
        .content {
          padding: 12px 16px;
          border-radius: 4px;
          max-width: 80%;
          line-height: 1.6;
        }
        
        &.user {
          flex-direction: row-reverse;
          
          .avatar {
            margin-right: 0;
            margin-left: 12px;
            background-color: var(--el-color-success-light-9);
            
            .el-icon {
              color: var(--el-color-success);
            }
          }
          
          .content {
            background-color: var(--el-color-primary-light-9);
            color: var(--el-color-primary);
          }
        }
        
        &.assistant .content {
          background-color: var(--el-bg-color-page);
          border: 1px solid var(--el-border-color);
        }

        .file-links {
          margin-top: 8px;
          font-size: 12px;
          color: var(--el-text-color-secondary);
          
          .file-link {
            color: var(--el-color-primary);
            text-decoration: none;
            margin-right: 4px;
            
            &:hover {
              text-decoration: underline;
            }
          }
        }
      }
    }
    
    .input-area {
      padding: 12px;
      border-top: 1px solid var(--el-border-color);
      background-color: var(--el-bg-color-page);
      
      .el-button {
        margin-top: 12px;
        width: 100%;
      }
    }
  }
}
</style>
