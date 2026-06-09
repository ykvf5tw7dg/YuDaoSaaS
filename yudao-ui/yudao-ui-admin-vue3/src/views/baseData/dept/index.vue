<template>
  <div ref="pageShellRef">
    <PageShell
      title="组织架构管理"
      :pinned="pageHeadPinned"
      :pin-enabled="false"
      :sticky-offset="pageHeadStickyOffset"
      :query-collapsed="queryCollapsed"
      @update:pinned="pageHeadPinned = $event"
    >
      <template #actions>
        <el-button @click="queryCollapsed = !queryCollapsed">
          <Icon :icon="queryCollapsed ? 'ep:arrow-down-bold' : 'ep:arrow-up-bold'" class="mr-5px" />
          {{ queryCollapsed ? '展开筛选' : '收起筛选' }}
        </el-button>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="primary"
          plain
          @click="openForm('create')"
          v-hasPermi="['system:org:create']"
        >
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
        <el-dropdown split-button type="primary"  trigger="click">
          同步 HR
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item disabled @click="handleSync('increment')">增量同步 HR</el-dropdown-item>
              <el-dropdown-item disabled @click="handleSync('full')">全量覆盖同步</el-dropdown-item>
              <el-dropdown-item @click="openSyncLogs">同步日志</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </template>
      <template #query>
        <el-form
          ref="queryFormRef"
          :model="queryParams"
          :inline="true"
          label-width="82px"
          class="query-form"
        >
          <el-form-item label="组织编码" prop="orgCode">
            <el-input
              v-model="queryParams.orgCode"
              class="query-field query-field--md"
              clearable
              placeholder="请输入组织编码"
              @keyup.enter="handleQuery"
            />
          </el-form-item>
          <el-form-item label="组织名称" prop="orgName">
            <el-input
              v-model="queryParams.orgName"
              class="query-field query-field--md"
              clearable
              placeholder="请输入组织名称"
              @keyup.enter="handleQuery"
            />
          </el-form-item>
          <el-form-item label="组织层级" prop="orgLevel">
            <el-select
              v-model="queryParams.orgLevel"
              class="query-field query-field--sm"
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
              class="query-field query-field--sm"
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
        </el-form>
      </template>
    </PageShell>
  </div>

  <ContentWrap>
    <div ref="workspaceRef" class="org-workspace" :style="workspaceStyle">
      <transition name="panel-slide">
        <aside v-show="!treeCollapsed" class="org-tree-panel" v-loading="loading">
          <div class="panel-head">
            <div class="panel-head__title-group">
              <div class="panel-head__title">组织树</div>
              <el-tooltip
                content="点击左侧节点后，右侧列表会自动切换为当前组织及其下级数据"
                placement="top"
              >
                <el-icon class="hint-icon"><WarningFilled /></el-icon>
              </el-tooltip>
            </div>
            <el-button text @click="treeCollapsed = true">收起</el-button>
          </div>
          <el-scrollbar class="org-tree-panel__scroll">
            <el-tree
              ref="treeRef"
              :data="treeList"
              :props="treeProps"
              node-key="orgId"
              highlight-current
              lazy
              :load="loadTreeNode"
              :expand-on-click-node="false"
              @node-click="handleTreeNodeClick"
            >
              <template #default="{ data }">
                <div class="tree-node">
                  <span class="tree-node__name">{{ data.orgName }}</span>
                  <el-tag
                    size="small"
                    effect="light"
                    :type="getStatusTagType(data.orgStatus)"
                  >
                    {{ getStatusLabel(data.orgStatus) }}
                  </el-tag>
                </div>
              </template>
            </el-tree>
          </el-scrollbar>
        </aside>
      </transition>

      <div class="org-table-panel">
        <div class="table-toolbar">
          <div class="table-toolbar__left">
            <el-button v-if="treeCollapsed" plain @click="treeCollapsed = false">
              <Icon icon="ep:fold" class="mr-5px" /> 展开组织树
            </el-button>
            <div class="table-toolbar__title-group">
              <div class="table-toolbar__title">
                {{ selectedOrgName ? `${selectedOrgName} 直属组织` : '全部组织' }}
              </div>
            </div>
            <el-tooltip
              content="再次点击当前树节点可取消树筛选，右侧列表默认展示当前节点的直属组织"
              placement="top"
            >
              <el-icon class="hint-icon"><WarningFilled /></el-icon>
            </el-tooltip>
          </div>
          <div class="table-toolbar__right">
            <el-button v-if="selectedOrgId" link type="primary" @click="clearTreeSelection">
              清空树筛选
            </el-button>
          </div>
        </div>

        <div class="org-table-body">
          <el-table
            v-loading="loading"
            :data="pagedTableList"
            row-key="orgId"
            class="org-table"
            height="100%"
          @selection-change="handleRowCheckboxChange"
          >
          <el-table-column label="序号" width="70" align="center" fixed="left">
            <template #default="scope">
              {{ (pageNo - 1) * pageSize + scope.$index + 1 }}
            </template>
          </el-table-column>
          <el-table-column type="selection" width="55" fixed="left" />
          <el-table-column prop="orgId" label="ID" width="90" />
          <el-table-column prop="orgCode" label="组织编码" min-width="140" />
          <el-table-column prop="orgName" label="组织名称" min-width="200" />
          <el-table-column prop="parentId" label="上级 ID" width="100">
            <template #default="scope">
              {{ scope.row.parentId ?? '--' }}
            </template>
          </el-table-column>
          <el-table-column prop="parentCode" label="上级编码" min-width="140">
            <template #default="scope">
              {{ scope.row.parentCode || '--' }}
            </template>
          </el-table-column>
          <el-table-column prop="orgLevel" label="组织层级" width="120">
            <template #default="scope">
              <el-tag size="small" effect="light" type="primary">
                {{ getLevelLabel(scope.row.orgLevel) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="orgStatus" label="状态" width="100">
            <template #default="scope">
              <dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="scope.row.orgStatus" />
            </template>
          </el-table-column>
          <!-- <el-table-column label="状态说明" min-width="220" show-overflow-tooltip>
            <template #default="scope">
              {{
                isEnableStatus(scope.row.orgStatus)
                  ? '可新增员工，可作为考勤归属部门'
                  : '历史数据保留，但业务流程中不可用'
              }}
            </template>
          </el-table-column> -->
          <el-table-column
            label="截止日期"
            align="center"
            prop="endDate"
            width="180"
            :formatter="dateFormatter"
          />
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
                :type="isEnableStatus(scope.row.orgStatus) ? 'warning' : 'success'"
                @click="toggleStatus(scope.row)"
                v-hasPermi="['system:org:update']"
              >
                {{ isEnableStatus(scope.row.orgStatus) ? getDisableActionText() : getEnableActionText() }}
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

        <div class="pagination-wrap">
          <Pagination
            :total="tableTotal"
            v-model:page="pageNo"
            v-model:limit="pageSize"
            @pagination="handlePagination"
          />
        </div>
      </div>
    </div>
  </ContentWrap>

  <el-drawer v-model="syncLogVisible" title="HR 同步日志" size="860px">
    <div v-if="syncLogs.length" class="sync-log-drawer">
      <el-collapse>
        <el-collapse-item v-for="item in syncLogs" :key="item.id" :name="item.id">
          <template #title>
            <div class="sync-log-head">
              <div class="sync-log-head__title">
                {{ item.mode === 'full' ? '全量覆盖同步' : '增量同步' }}
              </div>
              <div class="sync-log-head__meta">
                <el-tag size="small" :type="item.mode === 'full' ? 'warning' : 'primary'">
                  {{ item.time }}
                </el-tag>
                <el-tag size="small" type="success">新增 {{ item.created }}</el-tag>
                <el-tag size="small" type="primary">修改 {{ item.updated }}</el-tag>
                <el-tag size="small" type="info">失效 {{ item.disabled }}</el-tag>
              </div>
            </div>
          </template>
          <div class="sync-log-card">
            <div class="sync-log-desc">编码校验：{{ item.codeCheck }}</div>
            <el-table :data="item.details" border class="sync-log-table" max-height="420">
              <el-table-column label="动作" width="90">
                <template #default="scope">
                  <el-tag size="small" :type="getSyncActionTag(scope.row.actionType)">
                    {{ getSyncActionLabel(scope.row.actionType) }}
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="orgCode" label="组织编码" min-width="140" />
              <el-table-column prop="orgName" label="组织名称" min-width="180" />
              <el-table-column prop="parentCode" label="上级编码" min-width="120">
                <template #default="scope">
                  {{ scope.row.parentCode || '--' }}
                </template>
              </el-table-column>
              <el-table-column prop="orgLevel" label="层级" width="110">
                <template #default="scope">
                  {{ getLevelLabel(scope.row.orgLevel) }}
                </template>
              </el-table-column>
              <el-table-column prop="orgStatus" label="状态" width="90">
                <template #default="scope">
                  <dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="scope.row.orgStatus" />
                </template>
              </el-table-column>
              <el-table-column prop="changeSummary" label="变更说明" min-width="300" show-overflow-tooltip />
            </el-table>
            <el-empty v-if="!item.details.length" description="本次同步没有节点变更明细" />
          </div>
        </el-collapse-item>
      </el-collapse>
    </div>
    <el-empty v-else description="暂无同步日志" />
  </el-drawer>

  <DeptForm ref="formRef" @success="getList" />
</template>

<script lang="ts" setup>
import { WarningFilled } from '@element-plus/icons-vue'
import { ElTree, type Node } from 'element-plus'
import * as EmployeeApi from '@/api/system/employee'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import { dateFormatter } from '@/utils/formatTime'
import * as OrgApi from '@/api/system/org'
import PageShell from '@/components/PageShell/index.vue'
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
  details: OrgApi.OrgSyncLogDetailVO[]
}

type OrgViewRow = OrgApi.OrgVO & {
  children?: OrgViewRow[]
  leaf?: boolean
}

const treeProps = {
  label: 'orgName',
  children: 'children',
  isLeaf: 'leaf'
}

const levelOptions = [
  { label: '集团', value: 1 },
  { label: '工厂/分公司', value: 2 },
  { label: '车间', value: 3 },
  { label: '产线/班组', value: 4 }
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
const tableTotal = ref(0)
const queryFormRef = ref()
const treeRef = ref<InstanceType<typeof ElTree>>()
const selectedOrgId = ref<number>()
const selectedOrgName = ref('')
const checkedIds = ref<number[]>([])
const syncLogVisible = ref(false)
const syncLogs = ref<SyncLogItem[]>([])
const queryCollapsed = ref(false)
const treeCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const pageNo = ref(1)
const pageSize = ref(20)
const pageShellRef = ref<HTMLElement>()
const workspaceRef = ref<HTMLElement>()
const workspaceHeight = ref('')
let workspaceResizeObserver: ResizeObserver | undefined
const layoutBaseline = reactive({
  shellHeight: 0,
  viewportHeight: 0,
  workspaceHeight: 0
})
const commonStatusOptions = computed(() => getIntDictOptions(DICT_TYPE.COMMON_STATUS))
const enableStatusOption = computed(() => {
  return commonStatusOptions.value[0]
})
const disableStatusOption = computed(() => {
  return commonStatusOptions.value.find((item) => item.value !== enableStatusOption.value?.value)
})

const getStatusOption = (value?: number) => {
  return commonStatusOptions.value.find((item) => item.value === value)
}

const isEnableStatus = (value?: number) => {
  return value !== undefined && value === enableStatusOption.value?.value
}

const getStatusLabel = (value?: number) => {
  return getStatusOption(value)?.label || '--'
}

const getStatusTagType = (value?: number) => {
  return getStatusOption(value)?.colorType || ''
}

const getEnableActionText = () => {
  return enableStatusOption.value?.label || '切换状态'
}

const getDisableActionText = () => {
  return disableStatusOption.value?.label || '切换状态'
}

const getLevelLabel = (value?: number) => {
  return levelOptions.find((item) => item.value === value)?.label || '--'
}

const getSyncActionLabel = (value: OrgApi.OrgSyncLogDetailVO['actionType']) => {
  const actionMap = {
    created: '新增',
    updated: '修改',
    disabled: '失效'
  }
  return actionMap[value] || value
}

const getSyncActionTag = (value: OrgApi.OrgSyncLogDetailVO['actionType']) => {
  const tagMap = {
    created: 'success',
    updated: 'primary',
    disabled: 'info'
  } as const
  return tagMap[value] || 'info'
}

const getCssVarPx = (name: string) => {
  if (typeof window === 'undefined') return 0
  const raw = getComputedStyle(document.documentElement).getPropertyValue(name).trim()
  const parsed = Number.parseFloat(raw.replace('px', ''))
  return Number.isNaN(parsed) ? 0 : parsed
}

const workspaceStyle = computed(() => {
  if (!workspaceHeight.value) {
    return {}
  }
  return {
    '--org-workspace-height': workspaceHeight.value
  }
})

const updatePageHeadStickyOffset = () => {
  pageHeadStickyOffset.value =
    getCssVarPx('--top-tool-height') + getCssVarPx('--tags-view-height') + 4
}

const updateWorkspaceHeight = () => {
  if (typeof window === 'undefined') return
  const pageShellEl = pageShellRef.value
  const workspaceEl = workspaceRef.value
  if (!workspaceEl || !pageShellEl) return
  const shellHeight = pageShellEl.getBoundingClientRect().height
  const rect = workspaceEl.getBoundingClientRect()
  const bottomGap = 20
  if (!layoutBaseline.workspaceHeight || !layoutBaseline.shellHeight) {
    layoutBaseline.shellHeight = shellHeight
    layoutBaseline.viewportHeight = window.innerHeight
    layoutBaseline.workspaceHeight = Math.max(window.innerHeight - rect.top - bottomGap, 360)
  }
  const shellHeightDelta = shellHeight - layoutBaseline.shellHeight
  const viewportHeightDelta = window.innerHeight - layoutBaseline.viewportHeight
  const nextHeight = Math.max(
    layoutBaseline.workspaceHeight + viewportHeightDelta - shellHeightDelta,
    360
  )
  workspaceHeight.value = `${nextHeight}px`
}

const resetWorkspaceBaseline = async () => {
  layoutBaseline.shellHeight = 0
  layoutBaseline.viewportHeight = 0
  layoutBaseline.workspaceHeight = 0
  await nextTick()
  updateWorkspaceHeight()
}

const normalizeTreeRows = (rows: OrgApi.OrgVO[]): OrgViewRow[] => {
  return rows.map((row) => ({
    ...row,
    children: undefined,
    leaf: false
  }))
}

const resetPage = () => {
  pageNo.value = 1
}

const pagedTableList = computed(() => tableList.value)

const updateTableList = async () => {
  const data = await OrgApi.getOrgPage({
    pageNo: pageNo.value,
    pageSize: pageSize.value,
    orgCode: queryParams.orgCode || undefined,
    orgName: queryParams.orgName || undefined,
    orgLevel: queryParams.orgLevel,
    orgStatus: queryParams.orgStatus,
    parentId: selectedOrgId.value
  })
  tableList.value = data.list
  tableTotal.value = data.total
}

const loadTreeNode = async (node: Node, resolve: (data: OrgViewRow[]) => void) => {
  try {
    // 根节点已经由 treeList 直接提供，避免 lazy 在首屏再次加载一遍导致重复
    if (node.level === 0) {
      resolve([])
      return
    }
    const parentId = Number(node.data.orgId)
    const data = await OrgApi.getOrgChildren(parentId)
    const rows = normalizeTreeRows(data)
    if (node.data) {
      node.data.children = rows
      node.data.leaf = rows.length === 0
    }
    resolve(rows)
  } catch {
    resolve([])
  }
}

const loadSyncLogs = async () => {
  const data = await OrgApi.getOrgSyncLogs()
  syncLogs.value = data.map((item) => ({
    id: item.id,
    mode: item.mode,
    time: item.createTime,
    codeCheck: item.codeCheck,
    created: item.created,
    updated: item.updated,
    disabled: item.disabled,
    details: item.details || []
  }))
}

const getList = async () => {
  loading.value = true
  try {
    treeList.value = normalizeTreeRows(await OrgApi.getOrgChildren())
    await updateTableList()
  } finally {
    loading.value = false
  }
}

const handleQuery = async () => {
  resetPage()
  await getList()
}

const clearTreeSelection = (refreshTable = true) => {
  selectedOrgId.value = undefined
  selectedOrgName.value = ''
  treeRef.value?.setCurrentKey(undefined)
  checkedIds.value = []
  if (refreshTable) {
    resetPage()
    updateTableList()
  }
}

const resetQuery = async () => {
  queryFormRef.value?.resetFields()
  clearTreeSelection(false)
  checkedIds.value = []
  resetPage()
  await getList()
}

const handlePagination = async () => {
  checkedIds.value = []
  await updateTableList()
}

const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

const handleRowCheckboxChange = (rows: OrgViewRow[]) => {
  checkedIds.value = rows.map((row) => row.orgId!).filter(Boolean) as number[]
}

const handleTreeNodeClick = async (row: OrgViewRow) => {
  if (selectedOrgId.value === row.orgId) {
    clearTreeSelection()
    return
  }
  selectedOrgId.value = row.orgId
  selectedOrgName.value = row.orgName
  checkedIds.value = []
  resetPage()
  await updateTableList()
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
  const nextStatusOption = isEnableStatus(row.orgStatus)
    ? disableStatusOption.value
    : enableStatusOption.value
  if (!nextStatusOption) {
    message.warning('未获取到组织状态字典，请检查 common_status 字典配置')
    return
  }
  const nextStatus = nextStatusOption.value
  const actionText = nextStatusOption.label
  if (!isEnableStatus(nextStatus) && (await hasActiveEmployees(row.orgId!))) {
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

const handleSync = async (mode: SyncMode) => {
  try {
    loading.value = true
    const resp = mode === 'full' ? await OrgApi.syncHrFull() : await OrgApi.syncHrIncrement()
    await loadSyncLogs()
    syncLogVisible.value = true
    message.success(resp.message)
    await getList()
  } finally {
    loading.value = false
  }
}

const openSyncLogs = async () => {
  await loadSyncLogs()
  syncLogVisible.value = true
}

const hasActiveEmployees = async (orgId: number) => {
  const subTree = await OrgApi.getOrgSubTree(orgId)
  const orgIds = [orgId, ...subTree.map((item) => item.orgId)].filter(Boolean)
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
  updatePageHeadStickyOffset()
  await nextTick()
  updateWorkspaceHeight()
  if (typeof ResizeObserver !== 'undefined') {
    workspaceResizeObserver = new ResizeObserver(() => {
      updateWorkspaceHeight()
    })
    if (pageShellRef.value) {
      workspaceResizeObserver.observe(pageShellRef.value)
    }
    const parentElement = workspaceRef.value?.parentElement
    if (parentElement) {
      workspaceResizeObserver.observe(parentElement)
    }
  }
  window.addEventListener('resize', updatePageHeadStickyOffset)
  window.addEventListener('resize', updateWorkspaceHeight)
  await getList()
  await loadSyncLogs()
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', updatePageHeadStickyOffset)
  window.removeEventListener('resize', updateWorkspaceHeight)
  workspaceResizeObserver?.disconnect()
  workspaceResizeObserver = undefined
})

watch([queryCollapsed, pageHeadPinned], async () => {
  await resetWorkspaceBaseline()
  requestAnimationFrame(updateWorkspaceHeight)
})
</script>

<style scoped>
.page-head-anchor {
  margin-bottom: 18px;
}

.page-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  flex-wrap: wrap;
  border-radius: 4px;
}

.page-head--pinned {
  padding: 12px 16px;
  border: 1px solid #e6edf5;
  background: rgb(255 255 255 / 96%);
  box-shadow: 0 8px 24px rgb(15 23 42 / 8%);
  backdrop-filter: blur(8px);
}

:deep(.page-head-sticky-shell) {
  margin-bottom: 18px;
}

.page-head__title {
  font-size: 22px;
  font-weight: 700;
  line-height: 1.2;
  color: var(--el-text-color-primary);
}

.page-head__actions {
  display: flex;
  align-items: center;
  justify-content: flex-end;
  gap: 12px;
  flex-wrap: wrap;
}

.query-panel {
  padding: 18px 18px 4px;
  border: 1px solid #e6edf5;
  border-radius: 4px;
  background: #fff;
}

.query-form {
  margin-bottom: 0;
}

.query-field {
  width: 100%;
}

.query-field--md {
  width: 220px;
}

.query-field--sm {
  width: 180px;
}

.org-workspace {
  display: flex;
  gap: 16px;
  min-height: 360px;
  height: var(--org-workspace-height, calc(100vh - var(--top-tool-height) - var(--tags-view-height) - 220px));
  max-height: var(--org-workspace-height, calc(100vh - var(--top-tool-height) - var(--tags-view-height) - 220px));
  align-items: stretch;
}

.org-tree-panel {
  width: 300px;
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  min-height: 0;
  height: 100%;
  max-height: 100%;
  border: 1px solid #e6edf5;
  border-radius: 4px;
  background: #fff;
}

.panel-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  padding: 16px 18px 10px;
  border-bottom: 1px solid #eff3f8;
}

.panel-head__title-group {
  display: flex;
  align-items: center;
  gap: 8px;
}

.panel-head__title {
  font-size: 15px;
  font-weight: 700;
  color: var(--el-text-color-primary);
}

.hint-icon {
  font-size: 14px;
  color: #9aa9bc;
  cursor: pointer;
}

.org-tree-panel__scroll {
  flex: 1;
  min-height: 0;
  padding: 12px;
}

.org-table-panel {
  flex: 1;
  min-width: 0;
  min-height: 0;
  height: 100%;
  max-height: 100%;
  border: 1px solid #e6edf5;
  border-radius: 4px;
  overflow: hidden;
  background: #fff;
  display: flex;
  flex-direction: column;
}

.table-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  flex-wrap: wrap;
  padding: 16px 20px 12px;
  border-bottom: 1px solid #eff3f8;
}

.table-toolbar__left {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
  min-width: 0;
}

.table-toolbar__title-group {
  min-width: 0;
}

.table-toolbar__title {
  font-size: 16px;
  font-weight: 700;
  color: var(--el-text-color-primary);
}

.org-table-body {
  flex: 1;
  min-height: 0;
}

.org-table :deep(.el-table__header-wrapper th) {
  background: #f8fbfe;
}

.pagination-wrap {
  display: flex;
  justify-content: flex-end;
  flex-shrink: 0;
  padding: 8px 16px 0;
}

.pagination-wrap :deep(.el-pagination) {
  float: none;
  margin: 0;
}

.tree-node {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
  width: 100%;
  padding: 2px 8px 2px 0;
}

.tree-node__name {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.sync-log-title {
  margin-bottom: 6px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.sync-log-drawer {
  padding-right: 4px;
}

.sync-log-head {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding-right: 12px;
}

.sync-log-head__title {
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.sync-log-head__meta {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
}

.sync-log-card {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.sync-log-table {
  width: 100%;
}

.sync-log-desc {
  margin-top: 4px;
  color: var(--el-text-color-regular);
}

.query-slide-enter-active,
.query-slide-leave-active,
.panel-slide-enter-active,
.panel-slide-leave-active {
  transition: all 0.24s ease;
}

.query-slide-enter-from,
.query-slide-leave-to {
  opacity: 0;
  transform: translateY(-8px);
}

.panel-slide-enter-from,
.panel-slide-leave-to {
  opacity: 0;
  transform: translateX(-12px);
}

@media (max-width: 992px) {
  .page-head,
  .org-workspace {
    flex-direction: column;
  }

  .page-head__actions,
  .org-tree-panel,
  .org-table-panel {
    width: 100%;
  }

  .org-workspace {
    min-height: auto;
  }

  .org-tree-panel {
    height: auto;
    max-height: none;
  }

  .org-table-panel {
    height: auto;
    max-height: none;
  }

  .org-table-body {
    height: 420px;
    max-height: none;
  }

  .sync-log-head {
    align-items: flex-start;
    flex-direction: column;
  }
}
</style>
