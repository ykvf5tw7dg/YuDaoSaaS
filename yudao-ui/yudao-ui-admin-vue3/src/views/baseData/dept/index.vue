<template>
  <ContentWrap>
    <div class="toolbar-header">
      <div>
        <div class="toolbar-title">组织架构管理</div>
        <div class="toolbar-subtitle">部门/车间/班组 | 多级树形架构（定时同步HR数据）</div>
      </div>
      <div class="toolbar-actions">
        <el-dropdown split-button type="primary" @click="handleSync('increment')">
          同步 HR
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="handleSync('increment')">增量同步 HR</el-dropdown-item>
              <el-dropdown-item @click="handleSync('full')">全量覆盖同步</el-dropdown-item>
              <el-dropdown-item @click="syncLogVisible = true">同步日志</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </div>
    <el-form
      ref="queryFormRef"
      class="-mb-15px"
      :model="queryParams"
      :inline="true"
      label-width="82px"
    >
      <el-form-item label="组织编码" prop="orgCode">
        <el-input
          v-model="queryParams.orgCode"
          class="!w-220px"
          clearable
          placeholder="请输入组织编码"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="组织名称" prop="orgName">
        <el-input
          v-model="queryParams.orgName"
          class="!w-220px"
          clearable
          placeholder="请输入组织名称"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="组织层级" prop="orgLevel">
        <el-select
          v-model="queryParams.orgLevel"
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
      <el-form-item label="状态" prop="orgStatus">
        <el-select
          v-model="queryParams.orgStatus"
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
        <el-button type="primary" plain @click="openForm('create')" v-hasPermi="['system:org:create']">
          <Icon icon="ep:plus" class="mr-5px" /> 新增组织
        </el-button>
        <el-button
          type="danger"
          plain
          :disabled="checkedIds.length === 0"
          @click="handleDeleteBatch"
          v-hasPermi="['system:org:delete']"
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
            :props="treeProps"
            node-key="orgId"
            highlight-current
            default-expand-all
            :expand-on-click-node="false"
            @node-click="handleTreeNodeClick"
          >
            <template #default="{ data }">
              <div class="tree-node">
                <span>{{ data.orgName }}</span>
                <el-tag
                  size="small"
                  :type="data.orgStatus === CommonStatusEnum.ENABLE ? 'success' : 'info'"
                >
                  {{ data.orgStatus === CommonStatusEnum.ENABLE ? '启用' : '禁用' }}
                </el-tag>
              </div>
            </template>
          </el-tree>
        </el-scrollbar>
      </div>
      <div class="dept-table-panel">
        <div class="dept-panel-header">
          <div class="dept-panel-title">
            {{ selectedOrgName ? `${selectedOrgName} 及下级组织` : '全部组织' }}
          </div>
          <el-button v-if="selectedOrgId" link type="primary" @click="clearTreeSelection">
            清空树筛选
          </el-button>
        </div>
        <el-table
          v-loading="loading"
          :data="tableList"
          row-key="orgId"
          @selection-change="handleRowCheckboxChange"
        >
          <el-table-column type="selection" width="55" />
          <el-table-column prop="orgCode" label="组织编码" min-width="140" />
          <el-table-column prop="orgName" label="组织名称" min-width="180" />
          <el-table-column prop="orgLevel" label="组织层级" width="130">
            <template #default="scope">
              {{ getLevelLabel(scope.row.orgLevel) }}
            </template>
          </el-table-column>
          <el-table-column prop="orgType" label="组织类型" width="140">
            <template #default="scope">
              {{ getTypeLabel(scope.row.orgType) }}
            </template>
          </el-table-column>
          <el-table-column prop="orgStatus" label="状态" width="100">
            <template #default="scope">
              <dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="scope.row.orgStatus" />
            </template>
          </el-table-column>
          <el-table-column label="状态说明" min-width="230">
            <template #default="scope">
              {{
                scope.row.orgStatus === CommonStatusEnum.ENABLE
                  ? '可新增员工，可作为考勤归属部门'
                  : '历史数据保留，但业务流程中不可用'
              }}
            </template>
          </el-table-column>
          <el-table-column prop="endDate" label="截止日期" width="180">
            <template #default="scope">
              {{ scope.row.endDate || '--' }}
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
                @click="openForm('update', scope.row.orgId)"
                v-hasPermi="['system:org:update']"
              >
                修改
              </el-button>
              <el-button
                link
                :type="scope.row.orgStatus === CommonStatusEnum.ENABLE ? 'warning' : 'success'"
                @click="toggleStatus(scope.row)"
                v-hasPermi="['system:org:update']"
              >
                {{ scope.row.orgStatus === CommonStatusEnum.ENABLE ? '禁用' : '启用' }}
              </el-button>
              <el-button
                link
                type="danger"
                @click="handleDelete(scope.row.orgId)"
                v-hasPermi="['system:org:delete']"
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
import * as EmployeeApi from '@/api/system/employee'
import { CommonStatusEnum } from '@/utils/constants'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import { dateFormatter } from '@/utils/formatTime'
import { handleTree } from '@/utils/tree'
import * as OrgApi from '@/api/system/org'
import DeptForm from './DeptForm.vue'

defineOptions({ name: 'SystemOrg' })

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

type OrgViewRow = OrgApi.OrgVO & {
  children?: OrgViewRow[]
}

const treeProps = {
  label: 'orgName',
  children: 'children'
}

const levelOptions = [
  { label: '集团', value: 1 },
  { label: '工厂/分公司', value: 2 },
  { label: '车间', value: 3 },
  { label: '产线/班组', value: 4 }
]

const typeOptions = [
  { label: '行政/职能部门', value: 1 },
  { label: '生产产线', value: 2 },
  { label: '仓库', value: 3 }
]

const queryParams = reactive({
  orgCode: '',
  orgName: '',
  orgLevel: undefined as number | undefined,
  orgStatus: undefined as number | undefined
})

const message = useMessage()
const { t } = useI18n()

const loading = ref(true)
const treeList = ref<OrgViewRow[]>([])
const tableList = ref<OrgViewRow[]>([])
const queryFormRef = ref()
const treeRef = ref<InstanceType<typeof ElTree>>()
const selectedOrgId = ref<number>()
const selectedOrgName = ref('')
const checkedIds = ref<number[]>([])
const syncLogVisible = ref(false)
const syncLogs = ref<SyncLogItem[]>([])

const getLevelLabel = (value?: number) => {
  return levelOptions.find((item) => item.value === value)?.label || '--'
}

const getTypeLabel = (value?: number) => {
  return typeOptions.find((item) => item.value === value)?.label || '--'
}

const flattenTree = (nodes: OrgViewRow[]): OrgViewRow[] => {
  return nodes.flatMap((node) => [toPlainRow(node), ...flattenTree(node.children || [])])
}

const toPlainRow = (node: OrgViewRow): OrgViewRow => {
  const { children, ...plainNode } = node
  return plainNode
}

const findOrgNode = (nodes: OrgViewRow[], orgId: number): OrgViewRow | undefined => {
  for (const node of nodes) {
    if (node.orgId === orgId) {
      return node
    }
    if (node.children?.length) {
      const target = findOrgNode(node.children, orgId)
      if (target) return target
    }
  }
  return undefined
}

const filterRows = (rows: OrgViewRow[]) => {
  return rows.filter((row) => {
    const matchesCode = !queryParams.orgCode || row.orgCode === queryParams.orgCode.trim()
    const matchesName = !queryParams.orgName || row.orgName?.includes(queryParams.orgName.trim())
    const matchesLevel = !queryParams.orgLevel || row.orgLevel === queryParams.orgLevel
    const matchesStatus =
      queryParams.orgStatus === undefined || row.orgStatus === queryParams.orgStatus
    return matchesCode && matchesName && matchesLevel && matchesStatus
  })
}

const updateTableList = () => {
  const currentNode = selectedOrgId.value ? findOrgNode(treeList.value, selectedOrgId.value) : undefined
  const sourceRows =
    selectedOrgId.value && currentNode ? flattenTree([currentNode]) : flattenTree(treeList.value)
  tableList.value = filterRows(sourceRows)
}

const getList = async () => {
  loading.value = true
  try {
    const data = await OrgApi.getOrgList({ ...queryParams })
    treeList.value = handleTree(
      data as unknown as Tree[],
      'orgId',
      'parentId',
      'children'
    ) as unknown as OrgViewRow[]
    if (selectedOrgId.value && !findOrgNode(treeList.value, selectedOrgId.value)) {
      clearTreeSelection(false)
    }
    updateTableList()
  } finally {
    loading.value = false
  }
}

const handleQuery = async () => {
  await getList()
}

const clearTreeSelection = (refreshTable = true) => {
  selectedOrgId.value = undefined
  selectedOrgName.value = ''
  treeRef.value?.setCurrentKey(undefined)
  checkedIds.value = []
  if (refreshTable) {
    updateTableList()
  }
}

const resetQuery = async () => {
  queryFormRef.value?.resetFields()
  clearTreeSelection(false)
  await getList()
}

const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

const handleRowCheckboxChange = (rows: OrgViewRow[]) => {
  checkedIds.value = rows.map((row) => row.orgId!).filter(Boolean) as number[]
}

const handleTreeNodeClick = (row: OrgViewRow) => {
  if (selectedOrgId.value === row.orgId) {
    clearTreeSelection()
    return
  }
  selectedOrgId.value = row.orgId
  selectedOrgName.value = row.orgName
  checkedIds.value = []
  updateTableList()
}

const handleDeleteBatch = async () => {
  const blockedChecks = await Promise.all(checkedIds.value.map((id) => hasActiveEmployees(id)))
  if (blockedChecks.some(Boolean)) {
    message.warning('所选组织中仍存在在职员工，需先调整员工所属组织后再删除')
    return
  }
  try {
    await message.delConfirm()
    await OrgApi.deleteOrgList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const toggleStatus = async (row: OrgViewRow) => {
  const nextStatus =
    row.orgStatus === CommonStatusEnum.ENABLE ? CommonStatusEnum.DISABLE : CommonStatusEnum.ENABLE
  const actionText = nextStatus === CommonStatusEnum.ENABLE ? '启用' : '禁用'
  if (nextStatus === CommonStatusEnum.DISABLE && await hasActiveEmployees(row.orgId!)) {
    message.warning(`组织“${row.orgName}”下仍存在在职员工，需先调整员工所属组织后再禁用`)
    return
  }
  try {
    await message.confirm(`确认${actionText}组织“${row.orgName}”吗？`)
    await OrgApi.updateOrg({
      ...row,
      orgStatus: nextStatus
    })
    message.success(`${actionText}成功`)
    await getList()
  } catch {}
}

const handleSync = (mode: SyncMode) => {
  const currentNode = selectedOrgId.value ? findOrgNode(treeList.value, selectedOrgId.value) : undefined
  const total =
    selectedOrgId.value && currentNode ? flattenTree([currentNode]).length : flattenTree(treeList.value).length
  const hasConflict = mode === 'full'
  syncLogs.value.unshift({
    id: Date.now(),
    mode,
    time: new Date().toLocaleString('zh-CN', { hour12: false }),
    codeCheck: hasConflict ? '发现编码差异，待人工确认' : '组织编码校验通过',
    created:
      mode === 'full' ? Math.max(1, Math.floor(total * 0.15)) : Math.max(1, Math.floor(total * 0.08)),
    updated: Math.max(1, Math.floor(total * 0.2)),
    disabled: Math.floor(total * 0.05)
  })
  syncLogVisible.value = true
  message.success(
    hasConflict
      ? '检测到 HR 与本系统组织差异，已生成待确认同步日志'
      : mode === 'full'
        ? '已完成一次前端演示版全量同步'
        : '已完成一次前端演示版增量同步'
  )
}

const hasActiveEmployees = async (orgId: number) => {
  const currentNode = findOrgNode(treeList.value, orgId)
  const orgIds = currentNode ? flattenTree([currentNode]).map((item) => item.orgId) : [orgId]
  const employees = await EmployeeApi.getEmployeeList({
    status: 1,
    orgIds: orgIds.join(',')
  })
  return employees.length > 0
}

const handleDelete = async (id: number) => {
  const row = tableList.value.find((item) => item.orgId === id)
  if (await hasActiveEmployees(id)) {
    message.warning(`组织“${row?.orgName || ''}”下仍存在在职员工，禁止删除`)
    return
  }
  try {
    await message.delConfirm()
    await OrgApi.deleteOrg(id)
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

onMounted(async () => {
  await getList()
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
