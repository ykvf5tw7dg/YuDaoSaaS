<template>
  <div class="app-container">
    <!-- 搜索表单 -->
    <el-form :model="queryParams" ref="queryForm" :inline="true" label-width="68px">
      <el-form-item label="用户名" prop="username">
        <el-input
          v-model="queryParams.username"
          placeholder="请输入用户名"
          clearable
          style="width: 200px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="手机号" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="请输入手机号"
          clearable
          style="width: 200px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 200px">
          <el-option label="正常" :value="1" />
          <el-option label="禁用" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作按钮 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleSendMessage"
          v-hasPermi="['recruit:user:send-message']"
        >
          发送消息
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Check"
          @click="handleEnable"
          v-hasPermi="['recruit:user:update']"
        >
          启用
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Close"
          @click="handleDisable"
          v-hasPermi="['recruit:user:update']"
        >
          禁用
        </el-button>
      </el-col>
    </el-row>

    <!-- 数据表格 -->
    <el-table v-loading="loading" :data="userList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="80" />
      <el-table-column label="用户名" align="center" prop="username" width="120" />
      <el-table-column label="手机号" align="center" prop="phone" width="120" />
      <el-table-column label="邮箱" align="center" prop="email" width="180" />
      <el-table-column label="状态" align="center" prop="status" width="80">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
            {{ scope.row.status === 1 ? '正常' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
        <template #default="scope">
          <el-button
            type="primary"
            link
            icon="View"
            @click="handleView(scope.row)"
            v-hasPermi="['recruit:user:query']"
          >
            详情
          </el-button>
          <el-button
            type="success"
            link
            icon="Message"
            @click="handleSendMessage(scope.row)"
            v-hasPermi="['recruit:user:send-message']"
          >
            发消息
          </el-button>
          <el-button
            v-if="scope.row.status === 0"
            type="success"
            link
            icon="Check"
            @click="handleEnable(scope.row)"
            v-hasPermi="['recruit:user:update']"
          >
            启用
          </el-button>
          <el-button
            v-if="scope.row.status === 1"
            type="warning"
            link
            icon="Close"
            @click="handleDisable(scope.row)"
            v-hasPermi="['recruit:user:update']"
          >
            禁用
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <pagination
      v-show="total > 0"
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 发送消息对话框 -->
    <el-dialog title="发送消息" v-model="sendMessageOpen" width="500px" append-to-body>
      <el-form ref="sendMessageForm" :model="sendMessageForm" :rules="sendMessageRules" label-width="80px">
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
      <el-descriptions :column="2" border>
        <el-descriptions-item label="用户ID">{{ userDetail.id }}</el-descriptions-item>
        <el-descriptions-item label="用户名">{{ userDetail.username }}</el-descriptions-item>
        <el-descriptions-item label="手机号">{{ userDetail.phone }}</el-descriptions-item>
        <el-descriptions-item label="邮箱">{{ userDetail.email }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="userDetail.status === 1 ? 'success' : 'danger'">
            {{ userDetail.statusDesc }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="创建人">{{ userDetail.creator }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ parseTime(userDetail.createTime) }}</el-descriptions-item>
        <el-descriptions-item label="更新人">{{ userDetail.updater }}</el-descriptions-item>
        <el-descriptions-item label="更新时间">{{ parseTime(userDetail.updateTime) }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup name="RecruitUser">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { listUser, getUserDetail, sendMessage, enableUser, disableUser } from '@/api/recruit/user'

// 查询参数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  username: undefined,
  phone: undefined,
  email: undefined,
  status: undefined
})

// 数据
const loading = ref(false)
const userList = ref([])
const total = ref(0)
const ids = ref([]) // 选中行

// 发送消息相关
const sendMessageOpen = ref(false)
const sendMessageForm = reactive({
  userId: undefined,
  title: '',
  content: '',
  messageType: 'ADMIN',
  relatedId: undefined
})
const sendMessageRules = {
  title: [{ required: true, message: '消息标题不能为空', trigger: 'blur' }],
  content: [{ required: true, message: '消息内容不能为空', trigger: 'blur' }]
}

// 用户详情相关
const detailOpen = ref(false)
const userDetail = ref({})

// 获取用户列表
function getList() {
  loading.value = true
  listUser(queryParams).then(response => {
    userList.value = response.data.list
    total.value = response.data.total
    loading.value = false
  }).catch(() => {
    loading.value = false
  })
}

// 搜索
function handleQuery() {
  queryParams.pageNo = 1
  getList()
}

// 重置
function resetQuery() {
  queryParams.pageNo = 1
  queryParams.username = undefined
  queryParams.phone = undefined
  queryParams.email = undefined
  queryParams.status = undefined
  getList()
}

// 多选
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id)
}

// 查看详情
function handleView(row) {
  getUserDetail(row.id).then(response => {
    userDetail.value = response.data
    detailOpen.value = true
  })
}

// 发送消息
function handleSendMessage(row) {
  if (row) {
    sendMessageForm.userId = row.id
  } else if (ids.value.length === 0) {
    ElMessage.warning('请选择要发送消息的用户')
    return
  } else if (ids.value.length > 1) {
    ElMessage.warning('只能选择一个用户发送消息')
    return
  } else {
    sendMessageForm.userId = ids.value[0]
  }
  sendMessageOpen.value = true
}

// 提交发送消息
function submitSendMessage() {
  sendMessage(sendMessageForm).then(() => {
    ElMessage.success('发送成功')
    sendMessageOpen.value = false
    resetForm()
  })
}

// 启用用户
function handleEnable(row) {
  const userIds = row ? [row.id] : ids.value
  if (userIds.length === 0) {
    ElMessage.warning('请选择要启用的用户')
    return
  }
  ElMessageBox.confirm('确认启用选中的用户吗？', '提示', {
    type: 'warning'
  }).then(() => {
    return enableUser(userIds[0])
  }).then(() => {
    ElMessage.success('启用成功')
    getList()
  })
}

// 禁用用户
function handleDisable(row) {
  const userIds = row ? [row.id] : ids.value
  if (userIds.length === 0) {
    ElMessage.warning('请选择要禁用的用户')
    return
  }
  ElMessageBox.confirm('确认禁用选中的用户吗？', '提示', {
    type: 'warning'
  }).then(() => {
    return disableUser(userIds[0])
  }).then(() => {
    ElMessage.success('禁用成功')
    getList()
  })
}

// 重置表单
function resetForm() {
  sendMessageForm.userId = undefined
  sendMessageForm.title = ''
  sendMessageForm.content = ''
  sendMessageForm.messageType = 'ADMIN'
  sendMessageForm.relatedId = undefined
}

// 时间格式化
function parseTime(time) {
  if (!time) return ''
  return new Date(time).toLocaleString()
}

// 初始化
onMounted(() => {
  getList()
})
</script>

<style scoped>
.app-container {
  padding: 20px;
}
</style>
