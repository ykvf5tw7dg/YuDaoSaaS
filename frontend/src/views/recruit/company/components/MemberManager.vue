<template>
  <div class="member-manager">
    <!-- 操作栏 -->
    <div class="toolbar">
      <el-button type="primary" @click="handleAddMember">
        <el-icon><Plus /></el-icon>
        添加成员
      </el-button>
    </div>

    <!-- 成员列表 -->
    <el-table
      v-loading="loading"
      :data="memberList"
      stripe
      border
      style="width: 100%"
      empty-text="暂无成员数据"
    >
      <el-table-column label="用户ID" prop="userId" align="center" width="80" />
      <el-table-column label="用户名" prop="username" align="center" min-width="120">
        <template #default="scope">
          <div class="user-info">
            <el-avatar v-if="scope.row.avatar" :src="scope.row.avatar" :size="24" />
            <span class="username">{{ scope.row.username }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="手机号" prop="phone" align="center" min-width="120" />
      <el-table-column label="邮箱" prop="email" align="center" min-width="180" />
      <el-table-column label="角色" prop="roleName" align="center" width="120">
        <template #default="scope">
          <el-tag :type="getRoleTagType(scope.row.role)">
            {{ scope.row.roleName || getRoleName(scope.row.role) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="是否默认" prop="isDefault" align="center" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.isDefault ? 'success' : 'info'">
            {{ scope.row.isDefault ? '是' : '否' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="用户状态" prop="userStatus" align="center" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.userStatus === 1 ? 'success' : 'danger'">
            {{ scope.row.userStatus === 1 ? '正常' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="加入时间" prop="createTime" align="center" width="180">
        <template #default="scope">
          {{ formatDate(scope.row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="120" fixed="right">
        <template #default="scope">
          <el-button
            type="danger"
            link
            @click="handleRemoveMember(scope.row)"
            :disabled="scope.row.role === 'owner'"
          >
            <el-icon><Delete /></el-icon>
            解除绑定
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="pagination-container">
      <el-pagination
        v-model:current-page="queryParams.pageNo"
        v-model:page-size="queryParams.pageSize"
        :page-sizes="[10, 20, 50, 100]"
        :total="total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </div>

    <!-- 添加成员对话框 -->
    <AddMemberDialog
      v-model:visible="addMemberDialogVisible"
      :company-id="companyId"
      @success="handleAddMemberSuccess"
    />
  </div>
</template>

<script lang="ts">
import { defineComponent, ref, reactive, watch, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Delete } from '@element-plus/icons-vue'
import { getCompanyMembers, removeMember } from '@/api/recruit/company'
import type { UserCompanyMember } from '@/api/recruit/company'
import AddMemberDialog from './AddMemberDialog.vue'

export default defineComponent({
  name: 'MemberManager',
  components: {
    Plus,
    Delete,
    AddMemberDialog
  },
  props: {
    companyId: {
      type: Number,
      required: true
    }
  },
  setup(props) {
    const loading = ref(false)
    const memberList = ref<UserCompanyMember[]>([])
    const total = ref(0)
    const addMemberDialogVisible = ref(false)

    const queryParams = reactive({
      pageNo: 1,
      pageSize: 10
    })

    // 获取成员列表
    const fetchMemberList = async () => {
      if (!props.companyId) return

      loading.value = true
      try {
        const response = await getCompanyMembers(props.companyId, queryParams)
        memberList.value = response.list || []
        total.value = response.total || 0
      } catch (error: any) {
        console.error('获取成员列表失败:', error)
        ElMessage.error(error.message || '获取成员列表失败')
      } finally {
        loading.value = false
      }
    }

    // 监听companyId变化
    watch(() => props.companyId, (newVal) => {
      if (newVal) {
        queryParams.pageNo = 1
        fetchMemberList()
      }
    }, { immediate: true })

    // 添加成员
    const handleAddMember = () => {
      addMemberDialogVisible.value = true
    }

    // 添加成员成功回调
    const handleAddMemberSuccess = () => {
      ElMessage.success('添加成员成功')
      fetchMemberList()
    }

    // 解除绑定
    const handleRemoveMember = (row: UserCompanyMember) => {
      if (row.role === 'owner') {
        ElMessage.warning('企业所有者不能解除绑定')
        return
      }

      ElMessageBox.confirm(
        `确定要解除用户"${row.username}"与该公司的绑定关系吗？`,
        '解除绑定确认',
        {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }
      ).then(async () => {
        try {
          await removeMember(row.userId, row.companyId)
          ElMessage.success('解除绑定成功')
          fetchMemberList()
        } catch (error: any) {
          console.error('解除绑定失败:', error)
          ElMessage.error(error.message || '解除绑定失败')
        }
      }).catch(() => {
        // 用户取消
      })
    }

    // 分页大小变化
    const handleSizeChange = (size: number) => {
      queryParams.pageSize = size
      queryParams.pageNo = 1
      fetchMemberList()
    }

    // 当前页变化
    const handleCurrentChange = (page: number) => {
      queryParams.pageNo = page
      fetchMemberList()
    }

    // 获取角色名称
    const getRoleName = (role: string): string => {
      const roleMap: Record<string, string> = {
        owner: '企业所有者',
        hr: 'HR',
        employee: '普通员工'
      }
      return roleMap[role] || role
    }

    // 获取角色标签类型
    const getRoleTagType = (role: string): string => {
      const typeMap: Record<string, string> = {
        owner: 'danger',
        hr: 'warning',
        employee: ''
      }
      return typeMap[role] || ''
    }

    // 格式化日期
    const formatDate = (dateStr: string): string => {
      if (!dateStr) return ''
      return dateStr.replace('T', ' ').substring(0, 19)
    }

    return {
      loading,
      memberList,
      total,
      queryParams,
      addMemberDialogVisible,
      handleAddMember,
      handleAddMemberSuccess,
      handleRemoveMember,
      handleSizeChange,
      handleCurrentChange,
      getRoleName,
      getRoleTagType,
      formatDate
    }
  }
})
</script>

<style scoped>
.member-manager {
  padding: 0;
}

.toolbar {
  margin-bottom: 16px;
  display: flex;
  justify-content: flex-end;
}

.user-info {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
}

.username {
  white-space: nowrap;
}

.pagination-container {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}
</style>
