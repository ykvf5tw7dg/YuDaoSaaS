<template>
  <el-dialog
    :title="dialogTitle"
    v-model="dialogVisible"
    width="80%"
    :before-close="handleClose"
    destroy-on-close
    class="job-dialog"
  >
    <div v-loading="loading">
      <el-tabs v-model="activeTab" class="dialog-tabs">

        <!-- 职位信息标签页 -->
        <el-tab-pane label="职位信息" name="position">
          <el-card shadow="never" class="section-card">
            <template #header>
              <div class="section-header">
                <span class="section-title">职位基本信息</span>
              </div>
            </template>

            <div class="form-grid">
              <div class="form-item">
                <div class="form-label">职位名称</div>
                <div class="form-value">{{ jobData.positionName || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">招聘人数</div>
                <div class="form-value">{{ jobData.headcount || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">薪资范围</div>
                <div class="form-value">{{ jobData.salaryRange || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">优先级</div>
                <div class="form-value">{{ jobData.priority || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">职位类型</div>
                <div class="form-value">{{ jobData.positionType || '-' }}</div>
              </div>
              
              <div class="form-item">
                <div class="form-label">上班时间</div>
                <div class="form-value">{{ jobData.workTime || '-' }}</div>
              </div>
              
              <div class="form-item span-two">
                <div class="form-label">工作地点</div>
                <div class="form-value">{{ jobData.workLocation || '-' }}</div>
              </div>
            </div>

            <div class="form-column">
              <div class="form-item">
                <div class="form-label">职位亮点</div>
                <div class="form-value text-area">{{ jobData.jobHighlights || '-' }}</div>
              </div>
              
              <div class="form-item">
                <div class="form-label">职位描述</div>
                <div class="form-value text-area">{{ jobData.jobDescription || '-' }}</div>
              </div>
            </div>
          </el-card>
        </el-tab-pane>

        <!-- 任职要求标签页 -->
        <el-tab-pane label="任职要求" name="requirements">
          <el-card shadow="never" class="section-card">
            <template #header>
              <div class="section-header">
                <span class="section-title">职位任职信息</span>
              </div>
            </template>

            <div class="form-grid">
              <div class="form-item">
                <div class="form-label">工作年限</div>
                <div class="form-value">{{ jobData.workExperience || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">学历要求</div>
                <div class="form-value">{{ jobData.educationRequirement || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">专业要求</div>
                <div class="form-value">{{ jobData.majorRequirement || '-' }}</div>
              </div>
            </div>
            
            <div class="form-column">
              <div class="form-item">
                <div class="form-label">任职要求</div>
                <div class="form-value text-area">{{ jobData.jobRequirements || '-' }}</div>
              </div>
              
              <div class="form-item">
                <div class="form-label">岗位职责</div>
                <div class="form-value text-area">{{ jobData.jobResponsibilities || '-' }}</div>
              </div>
              
              <div class="form-item">
                <div class="form-label">其他要求</div>
                <div class="form-value text-area">{{ jobData.otherRequirements || '-' }}</div>
              </div>
            </div>
          </el-card>
        </el-tab-pane>

        <!-- 公司信息标签页 -->
        <el-tab-pane label="公司信息" name="company">
          <el-card shadow="never" class="section-card">
            <template #header>
              <div class="section-header">
                <span class="section-title">公司信息</span>
              </div>
            </template>

            <div class="form-grid">
              <div class="form-item">
                <div class="form-label">公司名称</div>
                <div class="form-value">{{ jobData.companyInfo?.companyName || jobData.companyName || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">成立时间</div>
                <div class="form-value">{{ jobData.companyInfo?.establishedDate || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">公司规模</div>
                <div class="form-value">{{ jobData.companyInfo?.companySize || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">简历邮箱</div>
                <div class="form-value">{{ jobData.companyInfo?.resumeEmail || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">联系方式</div>
                <div class="form-value">{{ jobData.companyInfo?.contactInfo || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">所在行业</div>
                <div class="form-value">{{ jobData.companyInfo?.industry || '-' }}</div>
              </div>

              <div class="form-item span-two">
                <div class="form-label">公司地址</div>
                <div class="form-value">{{ jobData.companyInfo?.address || '-' }}</div>
              </div>
            </div>

            <div class="form-column">
              <div class="form-item">
                <div class="form-label">核心优势</div>
                <div class="form-value text-area">{{ jobData.companyInfo?.coreAdvantages || '-' }}</div>
              </div>

              <div class="form-item">
                <div class="form-label">公司简介</div>
                <div class="form-value text-area">{{ jobData.companyInfo?.companyIntro || '-' }}</div>
              </div>
            </div>
          </el-card>
        </el-tab-pane>
      </el-tabs>

      <!-- 状态和操作按钮 -->
      <div class="status-section">
        <div class="current-status">
          <span class="status-label">当前状态：</span>
          <el-tag :type="jobData.publishStatus == '1' ? 'success' : 'info'">
            {{ translatePublishStatus(jobData.publishStatus) }}
          </el-tag>
        </div>

        <div class="publish-options">
          <el-checkbox v-model="hideCompanyNameLocal" label="隐藏公司名称" />
          <div class="text-gray-400 text-xs">勾选后，发布时将不显示公司名称</div>
        </div>

        <div class="action-buttons">
          <el-button
            v-if="jobData.publishStatus == '0'"
            type="primary"
            @click="handlePublish"
            :loading="publishing"
          >
            提交审核
          </el-button>
          <el-button
            v-if="jobData.publishStatus == '2'"
            type="warning"
            @click="handleUnpublish"
            :loading="publishing"
          >
            小程序下架 
          </el-button>
          <el-button
            v-if="jobData.publishStatus == '1'"
            type="success"
            @click="handlePublishToWebsite"
            :loading="publishingToWebsite"
          >
            发布到官网
          </el-button>
          <el-button
            v-if="jobData.publishStatus == '1'"
            type="warning"
            @click="handlePublishToMiniProgram"
            :loading="publishingToMiniProgram"
          >
            发布到小程序
          </el-button>
          <el-button
            v-if="jobData.publishStatus == '1'"
            type="warning"
            @click="handlePublishToWechatBtn"
            :loading="publishingToWechat"
          >
            发布到公众号
          </el-button>
          <el-button @click="handleClose">取消</el-button>
        </div>
      </div>
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, computed, watch } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { publishJobRequirement, unpublishJobRequirement, updateJobRequirement } from '@/api/recruit/job_requirement'
import type { JobRequirement } from '@/api/recruit/job_requirement/types'

interface Props {
  visible: boolean
  jobData: JobRequirement
}

const props = withDefaults(defineProps<Props>(), {
  visible: false,
  jobData: () => ({
    positionName: '',
    publishStatus: '0'
  } as JobRequirement)
})

const emit = defineEmits<{
  (e: 'update:visible', value: boolean): void
  (e: 'success'): void
  (e: 'close'): void
  (e: 'publishToWechat', jobId: number): void
}>()

// 对话框可见性
const dialogVisible = computed({
  get() {
    return props.visible
  },
  set(value) {
    emit('update:visible', value)
  }
})

// 对话框标题
const dialogTitle = computed(() => {
  return '发布预览 - ' + props.jobData.positionName
})

// 当前激活的标签页
const activeTab = ref('position')

const loading = ref(false)
const publishing = ref(false)
const publishingToWebsite = ref(false)
const publishingToMiniProgram = ref(false)
const publishingToWechat = ref(false)

// 隐藏公司名称（本地状态，可临时修改）
const hideCompanyNameLocal = ref(false)

// 初始化隐藏公司名称状态
const initHideCompanyName = () => {
  hideCompanyNameLocal.value = props.jobData.hideCompanyName || false
}
// 监听对话框打开，初始化状态
watch(() => props.visible, (visible) => {
  if (visible) {
    initHideCompanyName()
  }
})

// 翻译 publishStatus
const translatePublishStatus = (status: string | number) => {
  if (status === 0 || status === '0') {
    return '待发布'
  } else if (status === 1 || status === '1') {
    return '待审核'
  } else if (status === 2 || status === '2') {
    return '已发布'
  }
  return status
}

// 处理发布
const handlePublish = async () => {
  if (!props.jobData.id) return

  try {
    await ElMessageBox.confirm('确认要发布该职位需求?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    publishing.value = true
    // 如果隐藏公司名称状态有变化，先更新
    if (hideCompanyNameLocal.value !== props.jobData.hideCompanyName) {
      await updateJobRequirement(props.jobData.id, {
        ...props.jobData,
        hideCompanyName: hideCompanyNameLocal.value
      })
    }
    // 普通发布，使用 type "0" 或其他默认值
    await publishJobRequirement(props.jobData.id, "1")
    ElMessage.success('发布成功')
    emit('success')
    dialogVisible.value = false
  } catch (error) {
    console.error('发布失败:', error)
    if (error !== 'cancel') {
      ElMessage.error('发布失败，请稍后重试')
    }
  } finally {
    publishing.value = false
  }
}

// 处理取消发布
const handleUnpublish = async () => {
  if (!props.jobData.id) return

  try {
    await ElMessageBox.confirm('确认要取消发布该职位需求?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    publishing.value = true
    // 使用新的取消发布 API
    await unpublishJobRequirement(props.jobData.id)
    ElMessage.success('取消发布成功')
    emit('success')
    dialogVisible.value = false
  } catch (error) {
    console.error('取消发布失败:', error)
    if (error !== 'cancel') {
      ElMessage.error('取消发布失败，请稍后重试')
    }
  } finally {
    publishing.value = false
  }
}

// 处理发布到官网
const handlePublishToWebsite = async () => {
  if (!props.jobData.id) return

  try {
    await ElMessageBox.confirm('确认要发布该职位需求到官网吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    publishingToWebsite.value = true
    // 如果隐藏公司名称状态有变化，先更新
    if (hideCompanyNameLocal.value !== props.jobData.hideCompanyName) {
      await updateJobRequirement(props.jobData.id, {
        ...props.jobData,
        hideCompanyName: hideCompanyNameLocal.value
      })
    }
    await publishJobRequirement(props.jobData.id, "2")
    ElMessage.success('发布到官网成功')
    emit('success')
    dialogVisible.value = false
  } catch (error) {
    console.error('发布到官网失败:', error)
    if (error !== 'cancel') {
      ElMessage.error('发布失败，请稍后重试')
    }
  } finally {
    publishingToWebsite.value = false
  }
}

// 处理发布到小程序
const handlePublishToMiniProgram = async () => {
  if (!props.jobData.id) return

  try {
    await ElMessageBox.confirm('确认要发布该职位需求到小程序吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    publishingToMiniProgram.value = true
    // 如果隐藏公司名称状态有变化，先更新
    if (hideCompanyNameLocal.value !== props.jobData.hideCompanyName) {
      await updateJobRequirement(props.jobData.id, {
        ...props.jobData,
        hideCompanyName: hideCompanyNameLocal.value
      })
    }
    await publishJobRequirement(props.jobData.id, "1")
    ElMessage.success('发布到小程序成功')
    emit('success')
    dialogVisible.value = false
  } catch (error) {
    console.error('发布到小程序失败:', error)
    if (error !== 'cancel') {
      ElMessage.error('发布到小程序失败，请稍后重试')
    }
  } finally {
    publishingToMiniProgram.value = false
  }
}

// 处理发布到公众号
const handlePublishToWechatBtn = () => {
  if (!props.jobData.id) {
    ElMessage.warning('职位ID不存在')
    return
  }
  emit('publishToWechat', props.jobData.id)
}

// 关闭对话框
const handleClose = () => {
  dialogVisible.value = false
  emit('close')
}
</script>

<style scoped>
.dialog-tabs {
  margin-bottom: 16px;
}

.section-card {
  margin-bottom: 10px;
}

.section-header {
  font-weight: 600;
  font-size: 14px;
}

.section-title {
  font-size: 15px;
  font-weight: 600;
}

.form-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  row-gap: 20px;
  margin-bottom: 20px;
}

.form-item {
  display: flex;
  flex-direction: column;
}

.form-label {
  font-weight: 500;
  color: #606266;
  margin-bottom: 8px;
  font-size: 14px;
}

.form-value {
  color: #303133;
  font-size: 14px;
  line-height: 1.5;
  min-height: 20px;
}

.form-value.text-area {
  white-space: pre-wrap;
  background-color: #f8f9fa;
  padding: 12px;
  border-radius: 4px;
  border: 1px solid #e4e7ed;
  min-height: 60px;
}

/* 让元素跨越两列 */
.span-two {
  grid-column: span 2;
}

.form-column {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.status-section {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #f0f0f0;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.current-status {
  display: flex;
  align-items: center;
  gap: 10px;
}

.status-label {
  font-weight: 500;
  color: #606266;
}

.publish-options {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 4px;
}

.action-buttons {
  display: flex;
  gap: 10px;
}
</style>
