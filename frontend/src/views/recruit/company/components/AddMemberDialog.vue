<template>
  <el-dialog
    :model-value="visible"
    title="添加成员"
    width="800px"
    :close-on-click-modal="false"
    @update:model-value="handleVisibleChange"
    @close="handleClose"
  >
    <!-- 搜索区域 -->
    <div class="search-area">
      <el-input
        v-model="searchKeyword"
        placeholder="请输入用户名、手机号或邮箱搜索"
        clearable
        @keyup.enter="handleSearch"
        style="width: 300px;"
      >
        <template #prefix>
          <el-icon><Search /></el-icon>
        </template>
      </el-input>
      <el-button type="primary" @click="handleSearch" :loading="searching">
        搜索
      </el-button>
    </div>

    <!-- 用户列表 -->
    <el-table
      v-loading="searching"
      :data="userList"
      stripe
      border
      style="width: 100%; margin-top: 16px;"
      empty-text="请搜索用户"
      max-height="400px"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="用户ID" prop="id" align="center" width="80" />
      <el-table-column label="用户名" prop="username" align="center" min-width="120" />
      <el-table-column label="手机号" prop="phone" align="center" min-width="120" />
      <el-table-column label="邮箱" prop="email" align="center" min-width="180" />
      <el-table-column label="状态" prop="status" align="center" width="80">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
            {{ scope.row.status === 1 ? '正常' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="pagination-container" v-if="userTotal > 0">
      <el-pagination
        v-model:current-page="userQueryParams.pageNo"
        v-model:page-size="userQueryParams.pageSize"
        :page-sizes="[10, 20, 50]"
        :total="userTotal"
        layout="total, sizes, prev, pager, next"
        @size-change="handleUserSizeChange"
        @current-change="handleUserCurrentChange"
      />
    </div>

    <!-- 角色选择 -->
    <div class="role-select-area" v-if="selectedUsers.length > 0">
      <span class="role-label">选择角色：</span>
      <el-select v-model="selectedRole" placeholder="请选择角色" style="width: 150px;">
        <el-option label="普通员工" value="employee" />
        <el-option label="HR" value="hr" />
        <el-option label="企业所有者" value="owner" />
      </el-select>
      <span class="selected-count">
        已选择 {{ selectedUsers.length }} 个用户
      </span>
    </div>

    <template #footer>
      <span class="dialog-footer">
        <el-button @click="handleClose">取消</el-button>
        <el-button
          type="primary"
          @click="handleSubmit"
          :loading="submitting"
          :disabled="selectedUsers.length === 0"
        >
          确定添加
        </el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script lang="ts">
import { defineComponent, ref, reactive, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { Search } from '@element-plus/icons-vue'
import { searchUsers, addMember } from '@/api/recruit/company'
import type { JobSeekerUser } from '@/api/recruit/company'

export default defineComponent({
  name: 'AddMemberDialog',
  components: {
    Search
  },
  props: {
    visible: {
      type: Boolean,
      required: true
    },
    companyId: {
      type: Number,
      required: true
    }
  },
  emits: ['update:visible', 'success'],
  setup(props, { emit }) {
    const searchKeyword = ref('')
    const searching = ref(false)
    const submitting = ref(false)
    const userList = ref<JobSeekerUser[]>([])
    const userTotal = ref(0)
    const selectedUsers = ref<JobSeekerUser[]>([])
    const selectedRole = ref('employee')

    const userQueryParams = reactive({
      pageNo: 1,
      pageSize: 10
    })

    // 监听对话框打开，重置状态
    watch(() => props.visible, (newVal) => {
      if (newVal) {
        searchKeyword.value = ''
        userList.value = []
        userTotal.value = 0
        selectedUsers.value = []
        selectedRole.value = 'employee'
        userQueryParams.pageNo = 1
      }
    })

    // 搜索用户
    const handleSearch = async () => {
      if (!searchKeyword.value.trim()) {
        ElMessage.warning('请输入搜索关键词')
        return
      }

      searching.value = true
      try {
        const response = await searchUsers(
          searchKeyword.value.trim(),
          props.companyId,
          userQueryParams
        )
        userList.value = response.list || []
        userTotal.value = response.total || 0
      } catch (error: any) {
        console.error('搜索用户失败:', error)
        ElMessage.error(error.message || '搜索用户失败')
      } finally {
        searching.value = false
      }
    }

    // 选择变化
    const handleSelectionChange = (selection: JobSeekerUser[]) => {
      selectedUsers.value = selection
    }

    // 分页大小变化
    const handleUserSizeChange = (size: number) => {
      userQueryParams.pageSize = size
      userQueryParams.pageNo = 1
      handleSearch()
    }

    // 当前页变化
    const handleUserCurrentChange = (page: number) => {
      userQueryParams.pageNo = page
      handleSearch()
    }

    // 提交添加
    const handleSubmit = async () => {
      if (selectedUsers.value.length === 0) {
        ElMessage.warning('请选择要添加的用户')
        return
      }

      submitting.value = true
      try {
        // 批量添加成员
        const promises = selectedUsers.value.map(user => 
          addMember({
            userId: user.id,
            companyId: props.companyId,
            role: selectedRole.value,
            isDefault: false
          })
        )

        await Promise.all(promises)
        ElMessage.success(`成功添加 ${selectedUsers.value.length} 个成员`)
        emit('success')
        handleClose()
      } catch (error: any) {
        console.error('添加成员失败:', error)
        ElMessage.error(error.message || '添加成员失败')
      } finally {
        submitting.value = false
      }
    }

    // 处理visible变化
    const handleVisibleChange = (value: boolean) => {
      emit('update:visible', value)
    }

    // 关闭对话框
    const handleClose = () => {
      emit('update:visible', false)
    }

    return {
      searchKeyword,
      searching,
      submitting,
      userList,
      userTotal,
      selectedUsers,
      selectedRole,
      userQueryParams,
      handleSearch,
      handleSelectionChange,
      handleUserSizeChange,
      handleUserCurrentChange,
      handleSubmit,
      handleVisibleChange,
      handleClose
    }
  }
})
</script>

<style scoped>
.search-area {
  display: flex;
  gap: 12px;
  align-items: center;
}

.pagination-container {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}

.role-select-area {
  margin-top: 16px;
  padding: 12px;
  background-color: #f5f7fa;
  border-radius: 4px;
  display: flex;
  align-items: center;
  gap: 12px;
}

.role-label {
  font-weight: 500;
  color: #606266;
}

.selected-count {
  color: #909399;
  font-size: 14px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>