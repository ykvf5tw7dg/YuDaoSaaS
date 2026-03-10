<script setup lang="ts">
import {ref, reactive, onMounted} from 'vue'
import {ElMessage} from 'element-plus'
import {getJobRequirementPage} from '@/api/recruit/job_requirement'
import type {JobRequirement, JobRequirementPageReqVO} from '@/api/recruit/job_requirement/types'
import JobDialog from './components/JobDialog.vue'
import JobWechatPreview from './components/JobWechatPreview.vue'
import PublishPreviewDialog from './components/PublishPreviewDialog.vue'

const loading = ref(false)
const list = ref<JobRequirement[]>([])
const total = ref(0)
const queryParams = reactive<JobRequirementPageReqVO>({
  page: 1,
  limit: 20,
  positionName: '',
  positionType: '',
  companyInfoId: undefined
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

// 对话框相关状态
const jobDialogVisible = ref(false)
const jobDialogMode = ref<'create' | 'edit' | 'import'>('create')
const jobDialogId = ref<number>()
const jobDialogCompanyId = ref<number>()
const jobDialogParsedData = ref<any>()

// 发布预览对话框相关状态
const publishPreviewDialogVisible = ref(false)
const currentPreviewJob = ref<JobRequirement>()

// 微信公众号发布相关状态
const wechatPublishDialogVisible = ref(false)
const currentPublishJobId = ref<number>()

// 子组件引用
const jobWechatPreviewRef = ref()

const getList = async () => {
  loading.value = true
  try {
    const res = await getJobRequirementPage(queryParams)
    list.value = res.list
    total.value = res.total
  } catch (error) {
    console.error('获取职位需求列表失败:', error)
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

const handleFilter = () => {
  queryParams.page = 1
  getList()
}

const handleReset = () => {
  queryParams.positionName = ''
  queryParams.positionType = ''
  queryParams.companyInfoId = undefined
  queryParams.page = 1
  getList()
}

const handleCreate = () => {
  jobDialogMode.value = 'create'
  jobDialogId.value = undefined
  jobDialogCompanyId.value = undefined
  jobDialogParsedData.value = undefined
  jobDialogVisible.value = true
}

const handleUpdate = (row: JobRequirement) => {
  jobDialogMode.value = 'edit'
  jobDialogId.value = row.id
  jobDialogCompanyId.value = row.company_info_id
  jobDialogParsedData.value = undefined
  jobDialogVisible.value = true
}

// 处理发布按钮点击（打开预览对话框）
const handlePublishClick = (row: JobRequirement) => {
  currentPreviewJob.value = row
  publishPreviewDialogVisible.value = true
}

// 发布预览对话框成功回调
const handlePublishPreviewSuccess = () => {
  // 刷新列表
  getList()
}

// 关闭微信公众号发布对话框
const handleWechatPublishDialogClose = () => {
  wechatPublishDialogVisible.value = false
  currentPublishJobId.value = undefined
}

// 确认发布到微信公众号（调用子组件的方法）
const confirmPublishToWechat = async () => {
  try {
    // 检查子组件引用是否存在
    if (!jobWechatPreviewRef.value) {
      ElMessage.error('预览组件未初始化')
      return
    }

    // 直接调用子组件的 confirmPublishToWechat 方法
    const success = await jobWechatPreviewRef.value.confirmPublishToWechat()
    
    if (success) {
      wechatPublishDialogVisible.value = false
      ElMessage.success('发布到微信公众号成功')
    }
  } catch (error: any) {
    console.error('发布到微信公众号失败:', error)
    if (error !== 'cancel') {
      ElMessage.error('发布失败: ' + (error.message || '未知错误'))
    }
  }
}

const handlePublishToWechat = (row: JobRequirement) => {
  if (!row.id) return

  currentPublishJobId.value = row.id
  wechatPublishDialogVisible.value = true
}

// 导入职位相关方法
const handleImportJob = () => {
  jobDialogMode.value = 'import'
  jobDialogId.value = undefined
  jobDialogCompanyId.value = undefined
  jobDialogParsedData.value = undefined
  jobDialogVisible.value = true
}

// 对话框成功回调
const handleJobDialogSuccess = () => {
  // 刷新列表
  getList()
}

onMounted(() => {
  getList()
})
</script>

<template>
  <div class="app-container">
    <!-- 搜索区域 -->
    <div class="filter-container">
      <el-input
        v-model="queryParams.positionName"
        placeholder="职位名称"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleFilter"
      />
      <el-input
        v-model="queryParams.positionType"
        placeholder="职位类型"
        style="width: 200px;"
        class="filter-item"
        @keyup.enter="handleFilter"
      />
      <el-button class="filter-item" type="primary" @click="handleFilter">
        搜索
      </el-button>
      <el-button class="filter-item" @click="handleReset">
        重置
      </el-button>
      <el-button class="filter-item" type="success" @click="handleCreate">
        新增职位需求
      </el-button>
      <el-button class="filter-item" type="primary" @click="handleImportJob">
        导入职位
      </el-button>
    </div>

    <!-- 表格区域 -->
    <el-table
      v-loading="loading"
      :data="list"
      border
      fit
      highlight-current-row
      style="width: 100%;"
    >
      <el-table-column label="ID" prop="id" align="center" width="80"/>
      <el-table-column label="公司名称" align="center" width="200">
        <template #default="{row}">
          <span>{{ row.companyName || '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="职位名称" prop="positionName" align="center"/>
      <el-table-column label="招聘人数" prop="headcount" align="center"/>
      <el-table-column label="薪资范围" prop="salaryRange" align="center"/>
      <el-table-column label="优先级" prop="priority" align="center"/>
      <el-table-column label="职位类型" prop="positionType" align="center"/>
      <el-table-column label="状态" align="center">
        <template #default="{row}">
          <span>{{ translatePublishStatus(row.publishStatus) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="300">
        <template #default="{row}">
          <el-button size="small" @click="handleUpdate(row)">
            编辑
          </el-button>
          <el-button 
            size="small" 
            :type="row.publishStatus === '2' ? 'warning' : 'success'" 
            @click="handlePublishClick(row)"
          >
            {{ row.publishStatus === '2' ? '取消发布' : '发布' }}
          </el-button>
          <el-button size="small" type="warning" @click="handlePublishToWechat(row)">
            发布到公众号
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="pagination-container" v-show="total>0">
      <el-pagination
        :total="total"
        :current-page="queryParams.page"
        :page-size="queryParams.limit"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="(val: number) => { queryParams.limit = val; getList() }"
        @current-change="(val: number) => { queryParams.page = val; getList() }"
      />
    </div>

    <!-- 职位对话框 -->
    <JobDialog
      v-model:visible="jobDialogVisible"
      :mode="jobDialogMode"
      :job-id="jobDialogId"
      :company-id="jobDialogCompanyId"
      :parsed-data="jobDialogParsedData"
      @success="handleJobDialogSuccess"
    />

    <!-- 发布预览对话框 -->
    <PublishPreviewDialog
      v-model:visible="publishPreviewDialogVisible"
      :job-data="currentPreviewJob"
      @success="handlePublishPreviewSuccess"
    />

    <!-- 发布到微信公众号对话框 -->
    <el-dialog
      v-model="wechatPublishDialogVisible"
      title="发布到微信公众号"
      width="80%"
      :before-close="handleWechatPublishDialogClose"
      destroy-on-close
    >
      <div>
        <div class="wechat-publish-section">
          <JobWechatPreview 
            ref="jobWechatPreviewRef" 
            :job-id="currentPublishJobId"
            @success="handleWechatPublishDialogClose"
          />
        </div>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleWechatPublishDialogClose">取消</el-button>
          <el-button
            type="primary"
            @click="confirmPublishToWechat"
          >
            确认发布
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.filter-container {
  margin-bottom: 20px;
}

.filter-item {
  margin-right: 10px;
}

.pagination-container {
  margin-top: 20px;
  text-align: center;
}

</style>
