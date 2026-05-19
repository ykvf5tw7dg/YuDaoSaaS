<template>
  <ContentWrap>
    <div class="toolbar-header">
      <div>
        <div class="toolbar-title">组织架构管理</div>
        <div class="toolbar-subtitle">统一维护组织树、状态启停和 HR 同步记录</div>
      </div>
      <div class="toolbar-actions">
        <el-button type="primary" plain @click="handleSync('increment')">
          <Icon icon="ep:refresh-right" class="mr-5px" />
          增量同步 HR
        </el-button>
        <el-button type="warning" plain @click="handleSync('full')">
          <Icon icon="ep:sort" class="mr-5px" />
          全量覆盖同步
        </el-button>
        <el-button plain @click="syncLogVisible = true">
          <Icon icon="ep:document" class="mr-5px" />
          同步日志
        </el-button>
      </div>
    </div>
    <el-form
      ref="queryFormRef"
      class="-mb-15px"
      :model="queryParams"
      :inline="true"
      label-width="82px"
    >
      <el-form-item label="组织编码" prop="code">
        <el-input
          v-model="queryParams.code"
          class="!w-220px"
          clearable
          placeholder="请输入组织编码"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="组织名称" prop="name">
        <el-input
          v-model="queryParams.name"
          class="!w-220px"
          clearable
          placeholder="请输入组织名称"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="组织层级" prop="levelType">
        <el-select
          v-model="queryParams.levelType"
          class="!w-180px"
          clearable
          placeholder="请选择组织层级"
        >
          <el-option
            v-for="item in levelOptions"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select
          v-model="queryParams.status"
          class="!w-160px"
          clearable
          placeholder="请选择状态"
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

  <ContentWrap>
    <div class="dept-page">
      <div class="dept-tree-panel" v-loading="loading">
        <div class="dept-panel-title">组织架构树</div>
        <div class="dept-tree-tip">点击左侧节点，右侧自动联动显示当前组织及其子组织</div>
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
          >
            <template #default="{ data }">
              <div class="tree-node">
                <span>{{ data.name }}</span>
                <el-tag
                  size="small"
                  :type="data.status === CommonStatusEnum.ENABLE ? 'success' : 'info'"
                >
                  {{ data.status === CommonStatusEnum.ENABLE ? '启用' : '禁用' }}
                </el-tag>
              </div>
            </template>
          </el-tree>
        </el-scrollbar>
      </div>
      <div class="dept-table-panel">
        <div class="dept-panel-header">
          <div class="dept-panel-title">
            {{ selectedNodeName ? `${selectedNodeName} 及下级组织` : '全部组织' }}
          </div>
          <el-button v-if="selectedDeptId" link type="primary" @click="clearTreeSelection">
            清空树筛选
          </el-button>
        </div>
        <el-table
          v-loading="loading"
          :data="tableList"
          row-key="id"
          @selection-change="handleRowCheckboxChange"
        >
          <el-table-column type="selection" width="55" />
          <el-table-column prop="code" label="组织编码" min-width="130">
            <template #default="scope">
              {{ getDeptCode(scope.row) }}
            </template>
          </el-table-column>
          <el-table-column prop="name" label="组织名称" min-width="180" />
          <el-table-column prop="levelType" label="组织层级" width="120">
            <template #default="scope">
              {{ getDeptLevelLabel(scope.row) }}
            </template>
          </el-table-column>
          <el-table-column prop="leader" label="负责人" min-width="120">
            <template #default="scope">
              {{ userList.find((user) => user.id === scope.row.leaderUserId)?.nickname || '--' }}
            </template>
          </el-table-column>
          <el-table-column prop="sort" label="排序" width="90" />
          <el-table-column prop="status" label="状态" width="100">
            <template #default="scope">
              <dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="scope.row.status" />
            </template>
          </el-table-column>
          <el-table-column label="状态说明" min-width="230">
            <template #default="scope">
              {{
                scope.row.status === CommonStatusEnum.ENABLE
                  ? '可新增员工，可作为考勤归属部门'
                  : '历史数据保留，但业务流程中不可用'
              }}
            </template>
          </el-table-column>
          <el-table-column
            label="创建时间"
            align="center"
            prop="createTime"
            width="180"
            :formatter="dateFormatter"
          />
          <el-table-column label="操作" align="center" min-width="220" fixed="right">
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
                :type="scope.row.status === CommonStatusEnum.ENABLE ? 'warning' : 'success'"
                @click="toggleStatus(scope.row)"
                v-hasPermi="['system:dept:update']"
              >
                {{ scope.row.status === CommonStatusEnum.ENABLE ? '禁用' : '启用' }}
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

  <el-drawer v-model="syncLogVisible" title="HR 同步日志" size="520px">
    <el-timeline>
      <el-timeline-item
        v-for="item in syncLogs"
        :key="item.id"
        :timestamp="item.time"
        :type="item.mode === 'full' ? 'warning' : 'primary'"
      >
        <div class="sync-log-title">
          {{ item.mode === 'full' ? '全量覆盖同步' : '增量同步' }}
        </div>
        <div class="sync-log-desc">编码校验：{{ item.codeCheck }}</div>
        <div class="sync-log-desc">
          新增 {{ item.created }} / 修改 {{ item.updated }} / 失效 {{ item.disabled }}
        </div>
      </el-timeline-item>
    </el-timeline>
    <el-empty v-if="!syncLogs.length" description="暂无同步日志" />
  </el-drawer>

  <DeptForm ref="formRef" @success="getList" />
</template>

<script lang="ts" setup>
import { ElTree } from 'element-plus'
import { CommonStatusEnum } from '@/utils/constants'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import { dateFormatter } from '@/utils/formatTime'
import { defaultProps, handleTree } from '@/utils/tree'
import * as DeptApi from '@/api/system/dept'
import DeptForm from './DeptForm.vue'
import * as UserApi from '@/api/system/user'

defineOptions({ name: 'SystemDept' })

type LevelType = 'company' | 'branch' | 'custom'

type SyncMode = 'increment' | 'full'

type SyncLogItem = {
  id: number
  mode: SyncMode
  time: string
  codeCheck: string
  created: number
  updated: number
  disabled: number
}

type DeptQueryParams = {
  pageNo: number
  pageSize: number
  code: string
  name: string
  levelType?: LevelType
  status?: number
}

type DeptViewRow = DeptApi.DeptVO & {
  level: number
  levelType: LevelType
  children?: DeptViewRow[]
}

const message = useMessage()
const { t } = useI18n()

const loading = ref(true)
const treeList = ref<DeptViewRow[]>([])
const tableList = ref<DeptViewRow[]>([])
const queryParams = reactive<DeptQueryParams>({
  pageNo: 1,
  pageSize: 100,
  code: '',
  name: '',
  levelType: undefined,
  status: undefined
})
const levelOptions = [
  { label: '公司', value: 'company' },
  { label: '分部门', value: 'branch' },
  { label: '自定义层级', value: 'custom' }
]
const queryFormRef = ref()
const userList = ref<UserApi.UserVO[]>([])
const treeRef = ref<InstanceType<typeof ElTree>>()
const selectedDeptId = ref<number>()
const selectedNodeName = ref('')
const checkedIds = ref<number[]>([])
const syncLogVisible = ref(false)
const syncLogs = ref<SyncLogItem[]>([])

const getDeptCode = (row: Partial<DeptApi.DeptVO>) => {
  const rawCode = (row as Record<string, any>).code || (row as Record<string, any>).deptCode
  return rawCode || `ORG-${String(row.id || '').padStart(4, '0')}`
}

const getDeptLevelType = (level: number): LevelType => {
  if (level === 1) return 'company'
  if (level === 2) return 'branch'
  return 'custom'
}

const getDeptLevelLabel = (row: { levelType?: LevelType; level?: number }) => {
  const current = row.levelType || getDeptLevelType(row.level || 1)
  return levelOptions.find((item) => item.value === current)?.label || '自定义层级'
}

const buildViewTree = (nodes: DeptApi.DeptVO[], level = 1): DeptViewRow[] => {
  return nodes.map((node) => ({
    ...node,
    level,
    levelType: getDeptLevelType(level),
    children: buildViewTree(node.children || [], level + 1)
  }))
}

const flattenTree = (nodes: DeptViewRow[]): DeptViewRow[] => {
  return nodes.flatMap((node) => [toPlainRow(node), ...flattenTree(node.children || [])])
}

const toPlainRow = (node: DeptViewRow): DeptViewRow => {
  const { children, ...plainNode } = node
  return plainNode
}

const findDeptNode = (nodes: DeptViewRow[], deptId: number): DeptViewRow | undefined => {
  for (const node of nodes) {
    if (node.id === deptId) {
      return node
    }
    if (node.children?.length) {
      const target = findDeptNode(node.children, deptId)
      if (target) return target
    }
  }
  return undefined
}

const filterRows = (rows: DeptViewRow[]) => {
  return rows.filter((row) => {
    const matchesCode = !queryParams.code || getDeptCode(row) === queryParams.code.trim()
    const matchesName = !queryParams.name || row.name?.includes(queryParams.name.trim())
    const matchesLevel = !queryParams.levelType || row.levelType === queryParams.levelType
    const matchesStatus = queryParams.status === undefined || row.status === queryParams.status
    return matchesCode && matchesName && matchesLevel && matchesStatus
  })
}

const updateTableList = () => {
  const currentNode = selectedDeptId.value ? findDeptNode(treeList.value, selectedDeptId.value) : undefined
  const sourceRows =
    selectedDeptId.value && currentNode ? flattenTree([currentNode]) : flattenTree(treeList.value)
  tableList.value = filterRows(sourceRows)
}

const getList = async () => {
  loading.value = true
  try {
    const data = await DeptApi.getDeptList({
      pageNo: queryParams.pageNo,
      pageSize: queryParams.pageSize
    })
    treeList.value = buildViewTree(handleTree(data) as DeptApi.DeptVO[])
    if (selectedDeptId.value && !findDeptNode(treeList.value, selectedDeptId.value)) {
      clearTreeSelection(false)
    }
    updateTableList()
  } finally {
    loading.value = false
  }
}

const handleQuery = () => {
  updateTableList()
}

const clearTreeSelection = (refreshTable = true) => {
  selectedDeptId.value = undefined
  selectedNodeName.value = ''
  treeRef.value?.setCurrentKey(undefined)
  checkedIds.value = []
  if (refreshTable) {
    updateTableList()
  }
}

const resetQuery = async () => {
  queryParams.pageNo = 1
  queryFormRef.value?.resetFields()
  clearTreeSelection(false)
  await getList()
}

const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

const handleDelete = async (id: number) => {
  try {
    await message.delConfirm()
    await DeptApi.deleteDept(id)
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const handleRowCheckboxChange = (rows: DeptViewRow[]) => {
  checkedIds.value = rows.map((row) => row.id)
}

const handleTreeNodeClick = (row: DeptViewRow) => {
  if (selectedDeptId.value === row.id) {
    clearTreeSelection()
    return
  }
  selectedDeptId.value = row.id
  selectedNodeName.value = row.name
  checkedIds.value = []
  updateTableList()
}

const handleDeleteBatch = async () => {
  try {
    await message.delConfirm()
    await DeptApi.deleteDeptList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const toggleStatus = async (row: DeptViewRow) => {
  const nextStatus =
    row.status === CommonStatusEnum.ENABLE ? CommonStatusEnum.DISABLE : CommonStatusEnum.ENABLE
  const actionText = nextStatus === CommonStatusEnum.ENABLE ? '启用' : '禁用'
  try {
    await message.confirm(`确认${actionText}组织“${row.name}”吗？`)
    await DeptApi.updateDept({
      ...row,
      status: nextStatus
    })
    message.success(`${actionText}成功`)
    await getList()
  } catch {}
}

const handleSync = (mode: SyncMode) => {
  const currentNode = selectedDeptId.value ? findDeptNode(treeList.value, selectedDeptId.value) : undefined
  const total =
    selectedDeptId.value && currentNode ? flattenTree([currentNode]).length : flattenTree(treeList.value).length
  syncLogs.value.unshift({
    id: Date.now(),
    mode,
    time: new Date().toLocaleString('zh-CN', { hour12: false }),
    codeCheck: '组织编码校验通过',
    created: mode === 'full' ? Math.max(1, Math.floor(total * 0.15)) : Math.max(1, Math.floor(total * 0.08)),
    updated: Math.max(1, Math.floor(total * 0.2)),
    disabled: Math.floor(total * 0.05)
  })
  syncLogVisible.value = true
  message.success(mode === 'full' ? '已完成一次前端演示版全量同步' : '已完成一次前端演示版增量同步')
}

onMounted(async () => {
  await getList()
  userList.value = await UserApi.getSimpleUserList()
})
</script>

<style scoped>
.toolbar-header {
  display: flex;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 18px;
}

.toolbar-title {
  font-size: 18px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.toolbar-subtitle {
  margin-top: 6px;
  font-size: 13px;
  color: var(--el-text-color-secondary);
}

.toolbar-actions {
  display: flex;
  gap: 12px;
  align-items: flex-start;
  flex-wrap: wrap;
}

.dept-page {
  display: flex;
  gap: 16px;
  min-height: 560px;
}

.dept-tree-panel {
  width: 300px;
  flex-shrink: 0;
  border: 1px solid var(--el-border-color-light);
  border-radius: 10px;
  background: linear-gradient(180deg, #f8fbff 0%, #ffffff 100%);
}

.dept-table-panel {
  flex: 1;
  min-width: 0;
  border: 1px solid var(--el-border-color-light);
  border-radius: 10px;
  overflow: hidden;
}

.dept-panel-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-right: 16px;
  border-bottom: 1px solid var(--el-border-color-light);
}

.dept-panel-title {
  padding: 14px 16px;
  font-size: 14px;
  font-weight: 600;
}

.dept-tree-tip {
  padding: 0 16px 12px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.dept-tree-scroll {
  height: calc(100% - 72px);
  padding: 0 12px 12px;
}

.tree-node {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  gap: 12px;
  padding-right: 8px;
}

.sync-log-title {
  margin-bottom: 6px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.sync-log-desc {
  margin-top: 4px;
  color: var(--el-text-color-regular);
}
</style>
