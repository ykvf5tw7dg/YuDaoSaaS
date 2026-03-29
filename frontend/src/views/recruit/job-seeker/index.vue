<template>
  <el-row :gutter="24">
    <el-col :span="24" :xs="24">
      <!-- 搜索 -->
      <ContentWrap>
        <el-form
          class="-mb-15px"
          :model="queryParams"
          ref="queryFormRef"
          :inline="true"
          label-width="68px"
        >
          <el-form-item label="昵称" prop="nickname">
            <el-input
              v-model="queryParams.nickname"
              placeholder="请输入昵称"
              clearable
              @keyup.enter="handleQuery"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="手机号" prop="phone">
            <el-input
              v-model="queryParams.phone"
              placeholder="请输入手机号"
              clearable
              @keyup.enter="handleQuery"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-select
              v-model="queryParams.status"
              placeholder="请选择状态"
              clearable
              class="!w-240px"
            >
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.COMMON_STATUS)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button @click="handleQuery"><Icon icon="ep:search" />搜索</el-button>
            <el-button @click="resetQuery"><Icon icon="ep:refresh" />重置</el-button>
            <el-button
              type="primary"
              plain
              @click="openForm('create')"
              v-hasPermi="['recruit:user:create']"
            >
              <Icon icon="ep:plus" /> 新增
            </el-button>
            <el-button
              type="warning"
              plain
              @click="handleImport"
              v-hasPermi="['recruit:user:import']"
            >
              <Icon icon="ep:upload" /> 导入
            </el-button>
            <el-button
              type="success"
              plain
              @click="handleExport"
              :loading="exportLoading"
              v-hasPermi="['recruit:user:export']"
            >
              <Icon icon="ep:download" /> 导出
            </el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>
      <ContentWrap>
        <el-table v-loading="loading" :data="list">
          <el-table-column label="编号" align="center" prop="id" min-width="60" />
          <el-table-column label="用户名" align="center" prop="username" min-width="100" :show-overflow-tooltip="true"/>
          <el-table-column label="手机号" align="center" prop="phone" min-width="120" />
          <el-table-column label="邮箱" align="center" prop="email" min-width="150" :show-overflow-tooltip="true"/>
          <el-table-column label="申请职位" align="center" prop="appliedPosition" min-width="120" :show-overflow-tooltip="true"/>
          <el-table-column label="学历" align="center" prop="educationLevel" min-width="80" />
          <el-table-column label="毕业院校" align="center" prop="graduateSchool" min-width="150" :show-overflow-tooltip="true"/>
          <el-table-column label="状态" align="center" prop="status" min-width="80">
            <template #default="scope">
              <dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="scope.row.status" />
            </template>
          </el-table-column>
          <el-table-column label="简历附件" align="center" min-width="80">
            <template #default="scope">
              <el-button
                v-if="scope.row.resumeAttachment"
                type="primary"
                link
                @click="handlePreviewAttachment(scope.row)"
              >
                预览
              </el-button>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column label="创建时间" align="center" prop="createTime" :formatter="dateFormatter" min-width="160" />
          <el-table-column label="更新时间" align="center" prop="updateTime" :formatter="dateFormatter" min-width="160" />
          <el-table-column label="操作" align="center" width="100" fixed="right">
            <template #default="scope">
              <el-dropdown trigger="click">
                <el-button type="primary" link>
                  更多 <Icon icon="ep:arrow-down" />
                </el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click="handleView(scope.row.id)" v-hasPermi="['recruit:user:query']">
                      <Icon icon="ep:view" class="mr-5px" /> 详情
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleSendMessage(scope.row)" v-hasPermi="['recruit:user:send-message']">
                      <Icon icon="ep:message" class="mr-5px" /> 发消息
                    </el-dropdown-item>
                    <el-dropdown-item
                      v-if="scope.row.status === 0"
                      @click="handleEnable(scope.row.id)"
                      v-hasPermi="['recruit:user:update']"
                    >
                      <Icon icon="ep:check" class="mr-5px text-success" /> 启用
                    </el-dropdown-item>
                    <el-dropdown-item
                      v-if="scope.row.status === 1"
                      @click="handleDisable(scope.row.id)"
                      v-hasPermi="['recruit:user:update']"
                    >
                      <Icon icon="ep:close" class="mr-5px text-warning" /> 禁用
                    </el-dropdown-item>
                    <el-dropdown-item
                      @click="handleDelete(scope.row.id)"
                      v-hasPermi="['recruit:user:delete']"
                      divided
                    >
                      <span class="text-danger"><Icon icon="ep:delete" class="mr-5px" /> 删除</span>
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </template>
          </el-table-column>
        </el-table>
        <Pagination
          v-model:limit="queryParams.pageSize"
          v-model:page="queryParams.pageNo"
          :total="total"
          @pagination="getList"
        />
      </ContentWrap>
    </el-col>
  </el-row>

  <!-- 表单弹窗 -->
  <JobSeekerForm ref="formRef" @success="getList" />
  <JobSeekerImportForm ref="importFormRef" @success="getList" />

  <!-- 发送消息对话框 -->
  <el-dialog title="发送消息" v-model="sendMessageOpen" width="500px" append-to-body>
    <el-form ref="sendMessageFormRef" :model="sendMessageForm" :rules="sendMessageRules" label-width="80px">
      <el-form-item label="消息标题" prop="title">
        <el-input v-model="sendMessageForm.title" placeholder="请输入消息标题" />
      </el-form-item>
      <el-form-item label="消息内容" prop="content">
        <el-input
          v-model="sendMessageForm.content"
          type="textarea"
          placeholder="请输入消息内容"
          :rows="4"
        />
      </el-form-item>
      <el-form-item label="消息类型" prop="messageType">
        <el-select v-model="sendMessageForm.messageType" placeholder="请选择消息类型">
          <el-option label="系统通知" value="SYSTEM" />
          <el-option label="投递反馈" value="APPLICATION" />
          <el-option label="面试通知" value="INTERVIEW" />
          <el-option label="提醒消息" value="REMINDER" />
          <el-option label="管理员消息" value="ADMIN" />
        </el-select>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button type="primary" @click="submitSendMessage">确 定</el-button>
        <el-button @click="sendMessageOpen = false">取 消</el-button>
      </div>
    </template>
  </el-dialog>

  <!-- 用户详情对话框 -->
  <el-dialog title="用户详情" v-model="detailOpen" width="700px" append-to-body>
    <el-descriptions :column="2" border v-if="userDetail">
      <el-descriptions-item label="用户ID">{{ userDetail.id }}</el-descriptions-item>
      <el-descriptions-item label="昵称">{{ userDetail.nickname }}</el-descriptions-item>
      <el-descriptions-item label="手机号">{{ userDetail.phone }}</el-descriptions-item>
      <el-descriptions-item label="邮箱">{{ userDetail.email }}</el-descriptions-item>
      <el-descriptions-item label="状态">
        <dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="userDetail.status" />
      </el-descriptions-item>
      <el-descriptions-item label="创建人">{{ userDetail.creator }}</el-descriptions-item>
      <el-descriptions-item label="创建时间">{{ userDetail.createTime }}</el-descriptions-item>
      <el-descriptions-item label="更新人">{{ userDetail.updater }}</el-descriptions-item>
      <el-descriptions-item label="更新时间">{{ userDetail.updateTime }}</el-descriptions-item>
    </el-descriptions>
  </el-dialog>

  <!-- 简历附件预览对话框 -->
  <ResumeAttachmentPreview
    v-model:visible="attachmentPreviewVisible"
    :resume-id="attachmentResumeId"
    :file-name="currentFileName"
    :name="currentUserName"
    :applied-position="currentUserAppliedPosition"
    @close="handleCloseAttachmentPreview"
  />
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { useMessage } from '@/hooks/web/useMessage'
import { useI18n } from '@/hooks/web/useI18n'
import * as JobSeekerApi from '@/api/recruit/job-seeker'
import JobSeekerForm from './form.vue'
import JobSeekerImportForm from './JobSeekerImportForm.vue'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import download from '@/utils/download'
import {dateFormatter} from "@/utils/formatTime";
import ResumeAttachmentPreview from '@/views/recruit/resume/components/ResumeAttachmentPreview.vue'

defineOptions({ name: 'RecruitJobSeeker' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref([]) // 列表的数据
const total = ref(0) // 列表的总页数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  nickname: undefined,
  phone: undefined,
  status: undefined
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

// 多选相关
const ids = ref<number[]>([]) // 选中行ID数组

// 发送消息相关
const sendMessageOpen = ref(false)
const sendMessageFormRef = ref()
const sendMessageForm = reactive({
  userId: undefined as number | undefined,
  title: '',
  content: '',
  messageType: 'ADMIN'
})
const sendMessageRules = {
  title: [{ required: true, message: '消息标题不能为空', trigger: 'blur' }],
  content: [{ required: true, message: '消息内容不能为空', trigger: 'blur' }]
}

// 用户详情相关
const detailOpen = ref(false)
const userDetail = ref<any>(null)

// 简历附件预览相关状态
const attachmentPreviewVisible = ref(false)
const attachmentResumeId = ref<number>(0)
const currentFileName = ref<string>('')
const currentUserName = ref<string>('')
const currentUserAppliedPosition = ref<string>('')

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await JobSeekerApi.getJobSeekerPage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value.resetFields()
  handleQuery()
}

/** 新增/修改操作 */
const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    // 发起删除
    await JobSeekerApi.deleteJobSeeker(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 预览简历附件 */
const handlePreviewAttachment = async (row: any) => {
  if (!row.resumeAttachment) {
    message.warning('该用户没有简历附件')
    return
  }

  // 使用真实的简历ID
  if (!row.resumeId) {
    message.error('无法获取简历ID，请稍后重试')
    return
  }

  attachmentResumeId.value = row.resumeId
  currentFileName.value = row.resumeAttachment
  currentUserName.value = row.username
  currentUserAppliedPosition.value = row.appliedPosition
  attachmentPreviewVisible.value = true
}

/** 关闭简历附件预览对话框 */
const handleCloseAttachmentPreview = () => {
  attachmentPreviewVisible.value = false
  attachmentResumeId.value = 0
  currentFileName.value = ''
  currentUserName.value = ''
  currentUserAppliedPosition.value = ''
}

const importFormRef = ref()
const handleImport = () => {
  importFormRef.value.open()
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await JobSeekerApi.exportJobSeeker(queryParams)
    download.excel(data, '求职者.xlsx')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

/** 多选操作 */
const handleSelectionChange = (selection: any[]) => {
  ids.value = selection.map(item => item.id)
}

/** 查看详情 */
const handleView = async (id: number) => {
  try {
    const data = await JobSeekerApi.getJobSeekerDetail(id)
    userDetail.value = data
    detailOpen.value = true
  } catch {}
}

/** 发送消息 */
const handleSendMessage = (row?: any) => {
  if (row) {
    sendMessageForm.userId = row.id
  } else if (ids.value.length === 0) {
    message.warning('请选择要发送消息的用户')
    return
  } else if (ids.value.length > 1) {
    message.warning('只能选择一个用户发送消息')
    return
  } else {
    sendMessageForm.userId = ids.value[0]
  }
  sendMessageOpen.value = true
}

/** 提交发送消息 */
const submitSendMessage = async () => {
  try {
    await sendMessageFormRef.value.validate()
    await JobSeekerApi.sendMessage(sendMessageForm)
    message.success('发送成功')
    sendMessageOpen.value = false
    resetSendMessageForm()
  } catch {}
}

/** 启用用户 */
const handleEnable = async (id?: number) => {
  const userIds = id ? [id] : ids.value
  if (userIds.length === 0) {
    message.warning('请选择要启用的用户')
    return
  }
  try {
    await message.confirm('确认启用选中的用户吗？')
    await JobSeekerApi.enableJobSeeker(userIds[0])
    message.success('启用成功')
    getList()
  } catch {}
}

/** 禁用用户 */
const handleDisable = async (id?: number) => {
  const userIds = id ? [id] : ids.value
  if (userIds.length === 0) {
    message.warning('请选择要禁用的用户')
    return
  }
  try {
    await message.confirm('确认禁用选中的用户吗？')
    await JobSeekerApi.disableJobSeeker(userIds[0])
    message.success('禁用成功')
    getList()
  } catch {}
}

/** 重置发送消息表单 */
const resetSendMessageForm = () => {
  sendMessageForm.userId = undefined
  sendMessageForm.title = ''
  sendMessageForm.content = ''
  sendMessageForm.messageType = 'ADMIN'
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>

<style scoped>
.text-danger {
  color: var(--el-color-danger);
}

.text-success {
  color: var(--el-color-success);
}

.text-warning {
  color: var(--el-color-warning);
}
</style>
