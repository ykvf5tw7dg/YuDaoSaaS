<template>
  <PageShell
    title="员工信息管理"
    :pinned="pageHeadPinned"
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
      <el-button type="primary" plain @click="openForm('create')">
        <Icon icon="ep:plus" class="mr-5px" /> 新增员工
      </el-button>
      <el-dropdown split-button type="success" @click="handleImport('manual')">
        导入 HR 系统
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item @click="handleImport('manual')">手动同步</el-dropdown-item>
            <el-dropdown-item @click="handleImport('schedule')">模拟定时同步</el-dropdown-item>
            <el-dropdown-item @click="syncLogVisible = true">同步日志</el-dropdown-item>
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
          <el-form-item label="关键字" prop="keyword">
            <el-input
              v-model="queryParams.keyword"
              class="query-field query-field--lg"
              clearable
              placeholder="请输入姓名 / 考勤号 / 手机号"
              @keyup.enter="handleQuery"
            />
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-select
              v-model="queryParams.status"
              class="query-field query-field--sm"
              clearable
              placeholder="请选择状态"
            >
              <el-option label="在职" value="active" />
              <el-option label="离职" value="inactive" />
            </el-select>
          </el-form-item>
      </el-form>
    </template>
  </PageShell>

  <ContentWrap>
    <div class="employee-workspace">
      <transition name="panel-slide">
        <aside v-show="!treeCollapsed" class="employee-tree-panel">
          <div class="panel-head">
            <div class="panel-head__title-group">
              <div class="panel-head__title">组织树</div>
              <el-tooltip
                content="点击左侧组织节点后，右侧列表会切换为当前组织及下级组织的员工数据"
                placement="top"
              >
                <el-icon class="hint-icon"><WarningFilled /></el-icon>
              </el-tooltip>
            </div>
            <el-button text @click="treeCollapsed = true">收起</el-button>
          </div>
          <el-scrollbar class="employee-tree-panel__scroll">
            <el-tree
              ref="treeRef"
              :data="orgTree"
              :props="treeProps"
              node-key="orgId"
              highlight-current
              lazy
              :load="loadTreeNode"
              :expand-on-click-node="false"
              @node-click="handleTreeNodeClick"
            />
          </el-scrollbar>
        </aside>
      </transition>

      <div class="employee-table-panel">
        <div class="table-toolbar">
          <div class="table-toolbar__left">
            <el-button v-if="treeCollapsed" plain @click="treeCollapsed = false">
              <Icon icon="ep:fold" class="mr-5px" /> 展开组织树
            </el-button>
            <div class="table-toolbar__title-group">
              <div class="table-toolbar__title">
                {{ selectedOrgName ? `${selectedOrgName} 员工列表` : '全部员工' }}
              </div>
            </div>
            <el-tooltip
              content="再次点击当前树节点可取消树筛选，也可点击右侧“清空组织筛选”恢复全部数据"
              placement="top"
            >
              <el-icon class="hint-icon"><WarningFilled /></el-icon>
            </el-tooltip>
          </div>
          <div class="table-toolbar__right">
            <el-button v-if="selectedOrgId" link type="primary" @click="clearTreeSelection">
              清空组织筛选
            </el-button>
          </div>
        </div>

        <el-table
          v-loading="loading"
          :data="pageList"
          row-key="id"
          class="employee-table"
          highlight-current-row
        >
          <el-table-column prop="name" label="姓名" min-width="120" />
          <el-table-column prop="attendanceNo" label="考勤号" min-width="120" />
          <el-table-column prop="companyName" label="公司" min-width="150" show-overflow-tooltip />
          <el-table-column prop="deptName" label="部门" min-width="150" show-overflow-tooltip />
          <el-table-column prop="mobile" label="手机号" min-width="140" />
          <el-table-column prop="entryDate" label="入职日期" width="120" />
          <el-table-column label="状态" width="100">
            <template #default="scope">
              <el-tag :type="scope.row.status === 'active' ? 'success' : 'danger'" effect="light">
                {{ scope.row.status === 'active' ? '在职' : '离职' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" min-width="160" fixed="right">
            <template #default="scope">
              <el-button link type="primary" @click="openForm('update', scope.row)">编辑</el-button>
              <el-button link type="danger" @click="handleDelete(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>

        <Pagination
          :total="tableList.length"
          v-model:page="pageNo"
          v-model:limit="pageSize"
          @pagination="handlePagination"
        />
      </div>
    </div>
  </ContentWrap>

  <el-drawer v-model="errorReportVisible" title="导入异常报告" size="520px">
    <el-alert
      title="导入过程中发现 2 条异常数据，可下载修正后重新导入"
      type="warning"
      :closable="false"
      class="mb-16px"
    />
    <el-table :data="errorRows" border>
      <el-table-column prop="jobNumber" label="工号" width="120" />
      <el-table-column prop="reason" label="异常原因" min-width="220" />
    </el-table>
    <div class="drawer-actions">
      <el-button type="primary" plain @click="message.success('已生成错误报告下载任务')">
        下载错误报告
      </el-button>
    </div>
  </el-drawer>

  <el-drawer v-model="syncLogVisible" title="员工 HR 同步日志" size="560px">
    <el-timeline>
      <el-timeline-item
        v-for="item in syncLogs"
        :key="item.id"
        :timestamp="item.time"
        :type="item.hasConflict ? 'warning' : 'success'"
      >
        <div class="sync-log-title">{{ item.mode === 'schedule' ? '定时同步' : '手动同步' }}</div>
        <div class="sync-log-desc">
          同步方向：HR 系统 → 本系统；新增 {{ item.created }} / 更新 {{ item.updated }} / 失效 {{ item.disabled }}
        </div>
        <div class="sync-log-desc">
          {{ item.hasConflict ? '检测到 HR 差异数据，需人工确认后再同步' : '按工号与组织编码校验通过' }}
        </div>
      </el-timeline-item>
    </el-timeline>
    <el-empty v-if="!syncLogs.length" description="暂无同步日志" />
  </el-drawer>

  <EmployeeForm
    ref="formRef"
    :employee-list="employeeList"
    :loading="saveLoading"
    @success="handleSaveEmployee"
  />
</template>

<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import { type Node } from 'element-plus'
import * as EmployeeApi from '@/api/system/employee'
import * as OrgApi from '@/api/system/org'
import PageShell from '@/components/PageShell/index.vue'
import EmployeeForm, { type EmployeeVO } from './EmployeeForm.vue'

type SyncMode = 'manual' | 'schedule'
type OrgTreeNode = OrgApi.OrgVO & { children?: OrgTreeNode[]; leaf?: boolean }
type EmployeeSyncLog = {
  id: number
  mode: SyncMode
  time: string
  created: number
  updated: number
  disabled: number
  hasConflict: boolean
}

const message = useMessage()
const loading = ref(false)
const saveLoading = ref(false)

const treeProps = {
  label: 'orgName',
  children: 'children',
  isLeaf: 'leaf'
}

const queryParams = reactive({
  keyword: '',
  status: ''
})

const orgTree = ref<OrgTreeNode[]>([])
const treeRef = ref()
const queryFormRef = ref()
const formRef = ref()
const selectedOrgId = ref<number>()
const selectedOrgName = ref('')
const pageNo = ref(1)
const pageSize = ref(20)
const employeeList = ref<EmployeeVO[]>([])
const tableList = ref<EmployeeVO[]>([])
const errorReportVisible = ref(false)
const syncLogVisible = ref(false)
const syncLogs = ref<EmployeeSyncLog[]>([])
const queryCollapsed = ref(false)
const treeCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const errorRows = ref([
  { jobNumber: 'E0078', reason: '手机号格式不正确' },
  { jobNumber: 'E0091', reason: '组织编码不存在，无法匹配部门' }
])

const pageList = computed(() => {
  const start = (pageNo.value - 1) * pageSize.value
  return tableList.value.slice(start, start + pageSize.value)
})

const numberToGender = (value?: number) => {
  if (value === 1) return 'male'
  if (value === 2) return 'female'
  return 'unknown'
}

const genderToNumber = (value?: string) => {
  if (value === 'male') return 1
  if (value === 'female') return 2
  return 0
}

const numberToStatus = (value?: number) => (value === 0 ? 'inactive' : 'active')
const statusToNumber = (value?: string) => (value === 'inactive' ? 0 : 1)
const formatYears = (value?: number) => `${Number(value || 0).toFixed(1)} 年`
const parseYears = (value?: string) => Number.parseFloat((value || '0').replace(' 年', '')) || 0

const getCssVarPx = (name: string) => {
  if (typeof window === 'undefined') return 0
  const raw = getComputedStyle(document.documentElement).getPropertyValue(name).trim()
  const parsed = Number.parseFloat(raw.replace('px', ''))
  return Number.isNaN(parsed) ? 0 : parsed
}

const updatePageHeadStickyOffset = () => {
  pageHeadStickyOffset.value =
    getCssVarPx('--top-tool-height') + getCssVarPx('--tags-view-height') + 4
}

const mapApiToView = (item: EmployeeApi.EmployeeVO): EmployeeVO => ({
  id: item.empId,
  jobNumber: item.empNo,
  name: item.realName,
  gender: numberToGender(item.gender),
  idCardNo: item.idCard || '',
  mobile: item.mobile || '',
  wecomId: item.workWechatId || '',
  attendanceNo: item.attendanceNo,
  status: numberToStatus(item.status),
  companyName: item.orgCompany || '',
  deptName: item.orgDept || '',
  deptId: item.orgId,
  orgId: item.orgId,
  orgCode: '',
  orgName: item.orgDept || '',
  defaultShift: item.defaultSchcode || '',
  attendanceLocation: item.attendanceLocation || '',
  entryDate: item.hireDate || '',
  workStartDate: item.socialWorkDate || '',
  socialSeniority: formatYears(item.socialWorkYears),
  leaveDate: item.leaveDate || '',
  companySeniority: formatYears(item.companyWorkYears),
  attendanceStatus: item.status === 0 ? 'inactive' : 'active',
  autoSyncWecom: true
})

const mapViewToApi = (item: EmployeeVO): EmployeeApi.EmployeeVO => ({
  empId: item.id,
  empNo: item.jobNumber,
  realName: item.name,
  gender: genderToNumber(item.gender),
  idCard: item.idCardNo,
  orgId: item.orgId!,
  orgCompany: item.companyName,
  orgDept: item.deptName,
  hireDate: item.entryDate,
  leaveDate: item.leaveDate || undefined,
  attendanceNo: item.attendanceNo,
  defaultSchcode: item.defaultShift,
  mobile: item.mobile,
  workWechatId: item.wecomId,
  attendanceLocation: item.attendanceLocation,
  shiftGroupId: undefined,
  socialWorkYears: parseYears(item.socialSeniority),
  socialWorkDate: item.workStartDate || undefined,
  companyWorkYears: parseYears(item.companySeniority),
  companyWorkDate: item.entryDate || undefined,
  status: statusToNumber(item.status)
})

const resetPage = () => {
  pageNo.value = 1
}

const updateTableList = () => {
  tableList.value = employeeList.value
  resetPage()
}

const normalizeTreeRows = (rows: OrgApi.OrgVO[]): OrgTreeNode[] => {
  return rows.map((item) => ({
    ...item,
    children: undefined,
    leaf: false
  }))
}

const loadOrgTree = async () => {
  orgTree.value = normalizeTreeRows(await OrgApi.getOrgChildren())
}

const loadTreeNode = async (node: Node, resolve: (data: OrgTreeNode[]) => void) => {
  try {
    const parentId = node.level === 0 ? undefined : Number(node.data.orgId)
    const rows = normalizeTreeRows(await OrgApi.getOrgChildren(parentId))
    if (node.level > 0 && node.data) {
      node.data.children = rows
      node.data.leaf = rows.length === 0
    }
    resolve(rows)
  } catch {
    resolve([])
  }
}

const getList = async () => {
  loading.value = true
  try {
    let orgIds: string | undefined
    if (selectedOrgId.value) {
      const subTree = await OrgApi.getOrgSubTree(selectedOrgId.value)
      const ids = [selectedOrgId.value, ...subTree.map((item) => item.orgId)].filter(Boolean)
      orgIds = ids.join(',')
    }
    const data = await EmployeeApi.getEmployeeList({
      keyword: queryParams.keyword.trim() || undefined,
      status: queryParams.status ? statusToNumber(queryParams.status) : undefined,
      orgIds
    })
    employeeList.value = data.map(mapApiToView)
    updateTableList()
  } finally {
    loading.value = false
  }
}

const handleQuery = async () => {
  resetPage()
  await getList()
}

const resetQuery = async () => {
  queryFormRef.value?.resetFields()
  clearTreeSelection(false)
  resetPage()
  await getList()
}

const clearTreeSelection = async (refresh = true) => {
  selectedOrgId.value = undefined
  selectedOrgName.value = ''
  treeRef.value?.setCurrentKey(undefined)
  if (refresh) {
    await getList()
  }
}

const handleTreeNodeClick = async (row: OrgTreeNode) => {
  if (selectedOrgId.value === row.orgId) {
    await clearTreeSelection()
    return
  }
  selectedOrgId.value = row.orgId
  selectedOrgName.value = row.orgName || ''
  resetPage()
  await getList()
}

const handleImport = (mode: SyncMode) => {
  message
    .confirm('确定要从HR系统导入/更新员工数据吗?此操作将计算并更新社会工龄和司龄。')
    .then(() => {
      const hasConflict = employeeList.value.some((item) => !item.orgCode || !item.companyName)
      employeeList.value = employeeList.value.map((item) => ({
        ...item,
        socialSeniority: item.socialSeniority || '1.0 年',
        companySeniority: item.companySeniority || '1.0 年',
        attendanceStatus: item.status === 'inactive' ? 'inactive' : 'active'
      }))
      syncLogs.value.unshift({
        id: Date.now(),
        mode,
        time: new Date().toLocaleString('zh-CN', { hour12: false }),
        created: 1,
        updated: employeeList.value.length,
        disabled: employeeList.value.filter((item) => item.status === 'inactive').length,
        hasConflict
      })
      errorReportVisible.value = true
      syncLogVisible.value = true
      updateTableList()
      message.success(mode === 'schedule' ? '已模拟一次定时 HR 同步' : '已触发 HR 系统手动同步')
    })
    .catch(() => {})
}

const openForm = (type: string, row?: EmployeeVO) => {
  formRef.value.open(type, row)
}

const handleSaveEmployee = async (employee: EmployeeVO, type: string) => {
  employee.attendanceStatus = employee.status === 'inactive' ? 'inactive' : 'active'
  if (employee.autoSyncWecom && employee.mobile) {
    employee.wecomId = employee.mobile
  }
  saveLoading.value = true
  try {
    const payload = mapViewToApi(employee)
    if (type === 'create') {
      await EmployeeApi.createEmployee(payload)
    } else {
      await EmployeeApi.updateEmployee(payload)
    }
    await getList()
    message.success(type === 'create' ? '员工新增成功' : '员工更新成功')
  } finally {
    saveLoading.value = false
  }
}

const handleDelete = (row: EmployeeVO) => {
  message
    .confirm(`确认删除员工“${row.name}”吗？`)
    .then(async () => {
      await EmployeeApi.deleteEmployee(row.id!)
      await getList()
      message.success('删除成功')
    })
    .catch(() => {})
}

const handlePagination = () => {}

onMounted(async () => {
  updatePageHeadStickyOffset()
  window.addEventListener('resize', updatePageHeadStickyOffset)
  await loadOrgTree()
  await getList()
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', updatePageHeadStickyOffset)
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

.query-field--lg {
  width: 260px;
}

.query-field--sm {
  width: 180px;
}

.employee-workspace {
  display: flex;
  gap: 16px;
  min-height: 620px;
}

.employee-tree-panel {
  width: 300px;
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  border: 1px solid #e6edf5;
  border-radius: 4px;
  background: #fff;
}

.employee-tree-panel__scroll {
  flex: 1;
  padding: 12px;
}

.employee-table-panel {
  flex: 1;
  min-width: 0;
  border: 1px solid #e6edf5;
  border-radius: 4px;
  overflow: hidden;
  display: flex;
  flex-direction: column;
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

.hint-icon {
  font-size: 14px;
  color: #9aa9bc;
  cursor: pointer;
}

.employee-table :deep(.el-table__header-wrapper th) {
  background: #f8fbfe;
}

.drawer-actions {
  margin-top: 16px;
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
  .employee-workspace {
    flex-direction: column;
  }

  .page-head__actions,
  .employee-tree-panel,
  .employee-table-panel {
    width: 100%;
  }

  .employee-workspace {
    min-height: auto;
  }
}
</style>
