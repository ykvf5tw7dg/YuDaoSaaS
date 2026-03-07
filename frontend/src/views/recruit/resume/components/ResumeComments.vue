<template>
  <div class="resume-comments-container">
    <!-- 点评标题 -->
    <div class="comments-header">
      <h3 class="comments-title">简历点评</h3>
      <el-button type="primary" size="small" @click="showAddCommentDialog = true">
        <Icon icon="ep:edit" />
        添加点评
      </el-button>
    </div>

    <!-- 点评列表 -->
    <div class="comments-list">
      <div v-if="comments.length === 0" class="empty-comments">
        <el-empty description="暂无点评记录" :image-size="80" />
      </div>
      
      <div v-else class="comments-items">
        <div v-for="(comment, index) in comments" :key="index" class="comment-item">
          <div class="comment-header">
            <span class="comment-author">{{ comment.author }}</span>
            <span class="comment-time">{{ formatTime(comment.createTime) }}</span>
            <el-button 
              type="danger" 
              size="small" 
              link 
              @click="deleteComment(index)"
            >
              <Icon icon="ep:delete" />
            </el-button>
          </div>
          <div class="comment-content">{{ comment.content }}</div>
        </div>
      </div>
    </div>

    <!-- 添加点评对话框 -->
    <el-dialog
      v-model="showAddCommentDialog"
      title="添加简历点评"
      width="500px"
      :before-close="handleCloseDialog"
    >
      <el-form :model="newComment" label-width="80px">
        <el-form-item label="点评内容">
          <el-input
            v-model="newComment.content"
            type="textarea"
            :rows="4"
            placeholder="请输入点评内容..."
            maxlength="500"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="handleCloseDialog">取消</el-button>
        <el-button type="primary" @click="addComment" :disabled="!newComment.content.trim()">
          确定
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'

interface Comment {
  id?: number
  author: string
  content: string
  createTime: string
}

// 点评数据
const comments = ref<Comment[]>([
  {
    id: 1,
    author: '招聘经理',
    content: '简历结构清晰，工作经历描述详细，但建议增加项目成果的具体数据支撑。',
    createTime: '2025-11-24 10:30:00'
  },
  {
    id: 2,
    author: '技术面试官',
    content: '技术栈完整，项目经验丰富，建议在专业技能部分突出核心技术的掌握程度。',
    createTime: '2025-11-24 11:15:00'
  }
])

// 新点评数据
const newComment = reactive({
  content: ''
})

// 对话框状态
const showAddCommentDialog = ref(false)

// 添加点评
const addComment = () => {
  if (!newComment.content.trim()) {
    ElMessage.warning('请输入点评内容')
    return
  }

  const comment: Comment = {
    id: Date.now(),
    author: '当前用户', // 实际项目中应该从用户信息获取
    content: newComment.content.trim(),
    createTime: new Date().toLocaleString('zh-CN')
  }

  comments.value.unshift(comment)
  newComment.content = ''
  showAddCommentDialog.value = false
  
  ElMessage.success('点评添加成功')
}

// 删除点评
const deleteComment = (index: number) => {
  comments.value.splice(index, 1)
  ElMessage.success('点评删除成功')
}

// 关闭对话框
const handleCloseDialog = () => {
  showAddCommentDialog.value = false
  newComment.content = ''
}

// 格式化时间
const formatTime = (time: string) => {
  return time
}
</script>

<style scoped>
.resume-comments-container {
  width: 300px;
  height: 100%;
  background: #f8f9fa;
  border-left: 1px solid #e4e7ed;
  display: flex;
  flex-direction: column;
}

.comments-header {
  padding: 16px;
  border-bottom: 1px solid #e4e7ed;
  background: white;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.comments-title {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.comments-list {
  flex: 1;
  overflow-y: auto;
  padding: 16px;
}

.empty-comments {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 200px;
}

.comments-items {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.comment-item {
  background: white;
  border-radius: 8px;
  padding: 16px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  border: 1px solid #e4e7ed;
}

.comment-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.comment-author {
  font-weight: 600;
  color: #409eff;
  font-size: 14px;
}

.comment-time {
  font-size: 12px;
  color: #909399;
}

.comment-content {
  color: #606266;
  line-height: 1.5;
  font-size: 14px;
  word-break: break-word;
}

/* 滚动条样式 */
.comments-list::-webkit-scrollbar {
  width: 6px;
}

.comments-list::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

.comments-list::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 3px;
}

.comments-list::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}
</style>
