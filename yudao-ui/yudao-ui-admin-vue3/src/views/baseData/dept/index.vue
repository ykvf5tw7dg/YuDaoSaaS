<template>
  <!-- 搜索工作栏 -->
  <ContentWrap>
    <el-form
      class="-mb-15px"
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="68px"
    >
      <el-form-item label="部门名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入部门名称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="部门状态" prop="status">
        <el-select
          v-model="queryParams.status"
          placeholder="请选择部门状态"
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
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="primary"
          plain
          @click="openForm('create')"
          v-hasPermi="['system:dept:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="danger"
          plain
          :disabled="checkedIds.length === 0"
          @click="handleDeleteBatch"
          v-hasPermi="['system:dept:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <div class="dept-page">
      <div class="dept-tree-panel" v-loading="loading">
        <div class="dept-panel-title">部门树</div>
        <el-scrollbar class="dept-tree-scroll">
          <el-tree
            ref="treeRef"
            :data="treeList"
            :props="defaultProps"
            node-key="id"
            highlight-current
            default-expand-all
            :expand-on-click-node="false"
            @node-click="handleTreeNodeClick"
          />
        </el-scrollbar>
      </div>
      <div class="dept-table-panel">
        <div class="dept-panel-title">
          {{ selectedNodeName ? `${selectedNodeName} 的下级部门` : '顶级部门' }}
        </div>
        <el-table
          v-loading="loading"
          :data="tableList"
          row-key="id"
          @selection-change="handleRowCheckboxChange"
        >
          <el-table-column type="selection" width="55" />
          <el-table-column prop="name" label="部门名称" />
          <el-table-column prop="leader" label="负责人">
            <template #default="scope">
              {{ userList.find((user) => user.id === scope.row.leaderUserId)?.nickname }}
            </template>
          </el-table-column>
          <el-table-column prop="sort" label="排序" />
          <el-table-column prop="status" label="状态">
            <template #default="scope">
              <dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="scope.row.status" />
            </template>
          </el-table-column>
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="180"
            :formatter="dateFormatter"
          />
          <el-table-column label="操作" align="center">
            <template #default="scope">
              <el-button
                link
                type="primary"
                @click="openForm('update', scope.row.id)"
                v-hasPermi="['system:dept:update']"
              >
                修改
              </el-button>
              <el-button
                link
                type="danger"
                @click="handleDelete(scope.row.id)"
                v-hasPermi="['system:dept:delete']"
              >
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
  </ContentWrap>

  <!-- 表单弹窗：添加/修改 -->
  <DeptForm ref="formRef" @success="getList" />
</template>
<script lang="ts" setup>
import { ElTree } from 'element-plus'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import { dateFormatter } from '@/utils/formatTime'
import { defaultProps, handleTree } from '@/utils/tree'
import * as DeptApi from '@/api/system/dept'
import DeptForm from './DeptForm.vue'
import * as UserApi from '@/api/system/user'

defineOptions({ name: 'SystemDept' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const treeList = ref<DeptApi.DeptVO[]>([]) // 树数据
const tableList = ref<DeptApi.DeptVO[]>([]) // 右侧表格数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 100,
  name: undefined,
  status: undefined
})
const queryFormRef = ref() // 搜索的表单
const userList = ref<UserApi.UserVO[]>([]) // 用户列表
const treeRef = ref<InstanceType<typeof ElTree>>()
const selectedDeptId = ref<number>()
const selectedNodeName = ref('')

const updateTableList = () => {
  if (!selectedDeptId.value) {
    tableList.value = treeList.value
    return
  }
  const currentNode = findDeptNode(treeList.value, selectedDeptId.value)
  tableList.value = currentNode?.children || []
}

const findDeptNode = (nodes: DeptApi.DeptVO[], deptId: number): DeptApi.DeptVO | undefined => {
  for (const node of nodes) {
    if (node.id === deptId) {
      return node
    }
    if (node.children?.length) {
      const target = findDeptNode(node.children, deptId)
      if (target) {
        return target
      }
    }
  }
  return undefined
}

/** 查询部门列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await DeptApi.getDeptList(queryParams)
    treeList.value = handleTree(data)
    if (selectedDeptId.value && !findDeptNode(treeList.value, selectedDeptId.value)) {
      selectedDeptId.value = undefined
      selectedNodeName.value = ''
      treeRef.value?.setCurrentKey(undefined)
    }
    updateTableList()
  } finally {
    loading.value = false
  }
}

/** 搜索按钮操作 */
const handleQuery = () => {
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryParams.pageNo = 1
  queryFormRef.value.resetFields()
  selectedDeptId.value = undefined
  selectedNodeName.value = ''
  treeRef.value?.setCurrentKey(undefined)
  handleQuery()
}

/** 添加/修改操作 */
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
    await DeptApi.deleteDept(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除按钮操作 */
const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (rows: DeptApi.DeptVO[]) => {
  checkedIds.value = rows.map((row) => row.id)
}

const handleTreeNodeClick = (row: DeptApi.DeptVO) => {
  selectedDeptId.value = row.id
  selectedNodeName.value = row.name
  tableList.value = row.children || []
  checkedIds.value = []
}

const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    // 发起批量删除
    await DeptApi.deleteDeptList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 初始化 **/
onMounted(async () => {
  await getList()
  // 获取用户列表
  userList.value = await UserApi.getSimpleUserList()
})
</script>

<style scoped>
.dept-page {
  display: flex;
  gap: 16px;
  min-height: 520px;
}

.dept-tree-panel {
  width: 280px;
  flex-shrink: 0;
  border: 1px solid var(--el-border-color-light);
  border-radius: 4px;
}

.dept-table-panel {
  flex: 1;
  min-width: 0;
}

.dept-panel-title {
  padding: 14px 16px;
  font-size: 14px;
  font-weight: 600;
  border-bottom: 1px solid var(--el-border-color-light);
}

.dept-tree-scroll {
  height: calc(100% - 49px);
  padding: 12px;
}
</style>
