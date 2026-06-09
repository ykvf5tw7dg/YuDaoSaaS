<template>
  <div ref="pageShellRef">
    <PageShell
      title="员工信息管理"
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
        <el-button type="primary" plain @click="openForm('create')">
          <Icon icon="ep:plus" class="mr-5px" /> 新增员工
        </el-button>
        <el-dropdown split-button type="primary" trigger="click">
          员工信息导入 / 同步
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item disabled @click="handleImport('manual')">手动同步</el-dropdown-item>
              <el-dropdown-item disabled @click="openImportDialog">导入数据</el-dropdown-item>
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
                <el-option
                  v-for="dict in statusOptions"
                  :key="dict.value"
                  :label="dict.label"
                  :value="getStatusValue(dict.label)"
                />
              </el-select>
            </el-form-item>
        </el-form>
      </template>
    </PageShell>
  </div>

  <ContentWrap>
    <div ref="workspaceRef" class="page-workspace employee-workspace" :style="workspaceStyle">
      <transition name="panel-slide">
        <aside v-show="!treeCollapsed" class="page-tree-panel">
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
          <el-scrollbar class="page-tree-panel__scroll">
            <el-tree
              ref="treeRef"
              :data="orgTree"
              :props="treeProps"
              node-key="orgId"
              highlight-current
              :expand-on-click-node="false"
              @node-click="handleTreeNodeClick"
            />
          </el-scrollbar>
        </aside>
      </transition>

      <div class="page-card-panel">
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

        <div class="page-table-body">
          <el-table
            v-loading="loading"
            :data="employeeList"
            row-key="id"
            class="employee-table page-table"
            height="100%"
            highlight-current-row
          >
            <el-table-column prop="name" label="姓名" min-width="120" />
            <el-table-column prop="attendanceNo" label="考勤号" min-width="120" />
            <el-table-column prop="companyName" label="公司" min-width="150" show-overflow-tooltip />
            <el-table-column prop="deptName" label="部门" min-width="150" show-overflow-tooltip />
            <el-table-column prop="mobile" label="手机号" min-width="140" />
            <el-table-column prop="entryDate" label="入职日期" width="120">
              <template #default="scope">
                {{ formatLocalDate(scope.row.entryDate) }}
              </template>
            </el-table-column>
            <el-table-column label="状态" width="100">
              <template #default="scope">
                <el-tag :type="getStatusTagType(scope.row.status)" effect="light">
                  {{ getStatusLabel(scope.row.status) }}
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
        </div>

        <div class="pagination-wrap">
          <Pagination
            :total="total"
            v-model:page="pageNo"
            v-model:limit="pageSize"
            @pagination="handlePagination"
          />
        </div>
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

  <Dialog v-model="importDialogVisible" title="员工信息导入" width="1240px">
    <div class="employee-import">
      <div class="employee-import__toolbar">
        <div class="employee-import__toolbar-left">
          <span class="employee-import__label">组织架构</span>
          <el-select
            v-model="importForm.orgId"
            class="employee-import__org-select"
            clearable
            placeholder="请选择组织架构"
          >
            <el-option
              v-for="item in importOrgOptions"
              :key="item.orgId"
              :label="item.orgName"
              :value="item.orgId"
            />
          </el-select>
        </div>

        <div class="employee-import__toolbar-right">
          <input
            ref="fileInputRef"
            type="file"
            class="employee-import__file-input"
            accept=".xls,.xlsx,.csv"
            @change="handleFileChange"
          />
          <div class="employee-import__file-name">
            {{ selectedImportFileName || '请选择文件...' }}
          </div>
          <el-button plain @click="handleDownloadTemplate">下载模版</el-button>
          <el-button type="primary" plain @click="triggerFileSelect">选择文件</el-button>
          <el-button type="primary" :disabled="!selectedImportFileName" @click="handleImportData">
            导入
          </el-button>
          <el-button @click="importDialogVisible = false">取消</el-button>
        </div>
      </div>

      <div class="employee-import__tables">
        <div class="employee-import__section">
          <div class="employee-import__section-title">导入内容</div>
          <el-table :data="importPreviewRows" border height="100%">
            <el-table-column prop="jobNumber" label="工号" min-width="120" />
            <el-table-column prop="name" label="姓名" min-width="120" />
            <el-table-column prop="mobile" label="手机号" min-width="140" />
            <el-table-column prop="orgCode" label="组织编码" min-width="140" />
            <el-table-column prop="orgName" label="组织名称" min-width="180" show-overflow-tooltip />
            <el-table-column prop="statusText" label="状态" width="100" />
            <el-table-column prop="checkResult" label="校验结果" min-width="260" show-overflow-tooltip />
          </el-table>
        </div>

        <div class="employee-import__section employee-import__section--result">
          <div class="employee-import__section-title">导入结果</div>
          <el-table :data="importResultRows" border height="100%">
            <el-table-column label="结果" width="100">
              <template #default="scope">
                <el-tag :type="scope.row.level === 'success' ? 'success' : 'danger'" effect="light">
                  {{ scope.row.level === 'success' ? '成功' : '失败' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="code" label="消息编号" min-width="180" />
            <el-table-column prop="message" label="消息内容" min-width="520" show-overflow-tooltip />
          </el-table>
        </div>
      </div>
    </div>
  </Dialog>

  <EmployeeForm
    ref="formRef"
    :employee-list="employeeList"
    :org-list="orgTree"
    :all-org-list="allOrgList"
    :company-options="companyOptions"
    :loading="saveLoading"
    @success="handleSaveEmployee"
  />
</template>

<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import * as EmployeeApi from '@/api/system/employee'
import * as OrgApi from '@/api/system/org'
import PageShell from '@/components/PageShell/index.vue'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import { handleTree } from '@/utils/tree'
import '@/views/phams/phams-page.css'
import EmployeeForm, { type EmployeeVO } from './EmployeeForm.vue'

type SyncMode = 'manual'
type OrgTreeNode = OrgApi.OrgVO & { children?: OrgTreeNode[]; leaf?: boolean }
type CompanyOption = {
  orgCode: string
  orgName: string
}
type EmployeeSyncLog = {
  id: number
  mode: SyncMode
  time: string
  created: number
  updated: number
  disabled: number
  hasConflict: boolean
}
type ImportPreviewRow = {
  jobNumber: string
  name: string
  mobile: string
  orgCode: string
  orgName: string
  statusText: string
  checkResult: string
}
type ImportResultRow = {
  code: string
  message: string
  level: 'success' | 'error'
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
const allOrgList = ref<OrgApi.OrgVO[]>([])
const treeRef = ref()
const queryFormRef = ref()
const formRef = ref()
const selectedOrgId = ref<number>()
const selectedOrgName = ref('')
const pageNo = ref(1)
const pageSize = ref(20)
const total = ref(0)
const employeeList = ref<EmployeeVO[]>([])
const errorReportVisible = ref(false)
const syncLogVisible = ref(false)
const syncLogs = ref<EmployeeSyncLog[]>([])
const importDialogVisible = ref(false)
const queryCollapsed = ref(false)
const treeCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const pageShellRef = ref<HTMLElement>()
const workspaceRef = ref<HTMLElement>()
const workspaceHeight = ref('')
let workspaceResizeObserver: ResizeObserver | undefined
const layoutBaseline = reactive({
  shellHeight: 0,
  viewportHeight: 0,
  workspaceHeight: 0
})
const errorRows = ref([
  { jobNumber: 'E0078', reason: '手机号格式不正确' },
  { jobNumber: 'E0091', reason: '组织编码不存在，无法匹配部门' }
])
const fileInputRef = ref<HTMLInputElement>()
const selectedImportFileName = ref('')
const importForm = reactive({
  orgId: undefined as number | undefined
})
const importPreviewRows = ref<ImportPreviewRow[]>([])
const importResultRows = ref<ImportResultRow[]>([])
const statusOptions = computed(() => getIntDictOptions(DICT_TYPE.EMP_STATUS))
const genderOptions = computed(() => getIntDictOptions(DICT_TYPE.GENDER))
const companyOptions = computed<CompanyOption[]>(() =>
  allOrgList.value
    .filter((item) => item.orgLevel === 2 && item.orgCode && item.orgName)
    .map((item) => ({
      orgCode: item.orgCode!,
      orgName: item.orgName
    }))
    .sort((left, right) => right.orgCode.length - left.orgCode.length)
)
const companyOrgList = computed(() =>
  companyOptions.value
)

const importOrgOptions = computed(() => {
  const rows: Array<{ orgId: number; orgName: string }> = []
  const walk = (nodes: OrgTreeNode[]) => {
    nodes.forEach((node) => {
      if (node.orgId && node.orgName) {
        rows.push({ orgId: node.orgId, orgName: node.orgName })
      }
      if (node.children?.length) {
        walk(node.children)
      }
    })
  }
  walk(orgTree.value)
  return rows
})

const formatLocalDate = (value?: string | number[] | null) => {
  if (!value) return ''
  if (Array.isArray(value)) {
    const [year, month, day] = value
    if ([year, month, day].some((item) => typeof item !== 'number')) return ''
    return `${year}-${String(month).padStart(2, '0')}-${String(day).padStart(2, '0')}`
  }
  return value
}

const findOrgById = (orgId?: number) => {
  if (!orgId) return undefined
  return allOrgList.value.find((item) => item.orgId === orgId)
}

const findCompanyByOrgCode = (orgCode?: string) => {
  if (!orgCode) return undefined
  return companyOrgList.value.find((item) => orgCode.startsWith(item.orgCode || ''))
}

const resolveEmployeeOrgInfo = (item: EmployeeApi.EmployeeVO) => {
  const org = findOrgById(item.orgId)
  const orgCode = org?.orgCode || ''
  const deptName = org?.orgName || item.orgDept || ''
  const company = findCompanyByOrgCode(orgCode)
  return {
    orgId: item.orgId,
    orgCode,
    orgName: deptName,
    deptName,
    companyName: company?.orgName || item.orgCompany || ''
  }
}

const numberToGender = (value?: number) => {
  const label = genderOptions.value.find((item) => item.value === value)?.label
  if (label?.includes('男')) return 'male'
  if (label?.includes('女')) return 'female'
  return 'unknown'
}

const genderToNumber = (value?: string) => {
  if (value === 'male') {
    return genderOptions.value.find((item) => item.label.includes('男'))?.value ?? 1
  }
  if (value === 'female') {
    return genderOptions.value.find((item) => item.label.includes('女'))?.value ?? 2
  }
  return genderOptions.value.find((item) => item.label.includes('未知'))?.value ?? 0
}

const numberToStatus = (value?: number) => {
  const label = statusOptions.value.find((item) => item.value === value)?.label
  if (label?.includes('离')) return 'inactive'
  return 'active'
}
const getStatusValue = (label?: string) => {
  if (label?.includes('离')) return 'inactive'
  return 'active'
}
const statusToNumber = (value?: string) => {
  if (value === 'inactive') {
    return statusOptions.value.find((item) => item.label.includes('离'))?.value ?? 0
  }
  return statusOptions.value.find((item) => item.label.includes('在'))?.value ?? 1
}
const getStatusDict = (value?: string) => {
  const statusValue = statusToNumber(value)
  return statusOptions.value.find((item) => item.value === statusValue)
}
const getStatusLabel = (value?: string) => getStatusDict(value)?.label || '--'
const getStatusTagType = (value?: string) => getStatusDict(value)?.colorType || 'info'
const formatYears = (value?: number) => `${Number(value || 0).toFixed(1)} 年`
const parseYears = (value?: string) => Number.parseFloat((value || '0').replace(' 年', '')) || 0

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
    '--employee-workspace-height': workspaceHeight.value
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

const mapApiToView = (item: EmployeeApi.EmployeeVO): EmployeeVO => ({
  ...resolveEmployeeOrgInfo(item),
  id: item.empId,
  jobNumber: item.empNo,
  name: item.realName,
  gender: numberToGender(item.gender),
  idCardNo: item.idCard || '',
  mobile: item.mobile || '',
  wecomId: item.workWechatId || '',
  attendanceNo: item.attendanceNo,
  status: numberToStatus(item.status),
  deptId: item.orgId,
  defaultShift: item.defaultSchcode || '',
  attendanceLocation: item.attendanceLocation || '',
  entryDate: formatLocalDate(item.hireDate),
  workStartDate: formatLocalDate(item.socialWorkDate),
  socialSeniority: formatYears(item.socialWorkYears),
  leaveDate: formatLocalDate(item.leaveDate),
  companySeniority: formatYears(item.companyWorkYears),
  attendanceStatus: numberToStatus(item.status),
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

const normalizeTreeRows = (rows: OrgApi.OrgVO[]): OrgTreeNode[] => {
  return rows.map((item) => ({
    ...item,
    children: undefined,
    leaf: false
  }))
}

const loadOrgTree = async () => {
  allOrgList.value = await OrgApi.getOrgList({ orgStatus: 1 })
  orgTree.value = handleTree(
    normalizeTreeRows(allOrgList.value) as unknown as Tree[],
    'orgId',
    'parentId',
    'children'
  ) as unknown as OrgTreeNode[]
  treeRef.value?.setCurrentKey(undefined)
}

const getList = async () => {
  loading.value = true
  try {
    if (!allOrgList.value.length) {
      allOrgList.value = await OrgApi.getOrgList({ orgStatus: 1 })
    }
    const data = await EmployeeApi.getEmployeePage({
      pageNo: pageNo.value,
      pageSize: pageSize.value,
      keyword: queryParams.keyword.trim() || undefined,
      status: queryParams.status ? statusToNumber(queryParams.status) : undefined,
      orgId: selectedOrgId.value || undefined
    })
    employeeList.value = data.list.map(mapApiToView)
    total.value = data.total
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
      message.success('已触发 HR 系统手动同步')
    })
    .catch(() => {})
}

const openImportDialog = () => {
  importDialogVisible.value = true
  importResultRows.value = []
  if (!importPreviewRows.value.length) {
    importPreviewRows.value = [
      {
        jobNumber: 'E1001',
        name: '张敏',
        mobile: '13800138000',
        orgCode: 'PH0205',
        orgName: '品质保障部',
        statusText: '在职',
        checkResult: '待导入'
      },
      {
        jobNumber: 'E1002',
        name: '李浩',
        mobile: '13800138001',
        orgCode: 'PH0208',
        orgName: '仪器事业部',
        statusText: '在职',
        checkResult: '待导入'
      }
    ]
  }
}

const triggerFileSelect = () => {
  fileInputRef.value?.click()
}

const handleFileChange = (event: Event) => {
  const input = event.target as HTMLInputElement
  const file = input.files?.[0]
  selectedImportFileName.value = file?.name || ''
  if (!file) return
  importPreviewRows.value = [
    {
      jobNumber: 'E2001',
      name: '王悦',
      mobile: '13800138009',
      orgCode: 'PH021F',
      orgName: '零部件事业部',
      statusText: '在职',
      checkResult: '校验通过，可新增/更新'
    },
    {
      jobNumber: 'E2002',
      name: '赵宁',
      mobile: '13800138ABC',
      orgCode: 'PH9999',
      orgName: '未知组织',
      statusText: '在职',
      checkResult: '手机号格式错误；组织编码无效'
    }
  ]
  importResultRows.value = []
}

const handleDownloadTemplate = () => {
  message.success('已生成员工导入模板下载任务')
}

const handleImportData = () => {
  const invalidRows = importPreviewRows.value.filter(
    (item) => item.checkResult.includes('错误') || item.checkResult.includes('无效')
  )
  const successCount = importPreviewRows.value.length - invalidRows.length
  importResultRows.value = [
    {
      code: 'EMP-IMPORT-001',
      message: `本次共处理 ${importPreviewRows.value.length} 条，成功 ${successCount} 条，失败 ${invalidRows.length} 条`,
      level: invalidRows.length > 0 ? 'error' : 'success'
    },
    ...invalidRows.map((item, index) => ({
      code: `EMP-IMPORT-ERR-${index + 1}`,
      message: `工号 ${item.jobNumber}：${item.checkResult}`,
      level: 'error' as const
    })),
    ...(successCount > 0
      ? [
          {
            code: 'EMP-IMPORT-SUCCESS',
            message: '已按工号、组织编码完成员工信息新增/更新同步',
            level: 'success' as const
          }
        ]
      : [])
  ]
  message.success('员工导入校验完成')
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

const handlePagination = async () => {
  await getList()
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
  await loadOrgTree()
  await getList()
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
.employee-workspace {
  min-height: 360px;
  height: var(--employee-workspace-height, calc(100vh - var(--top-tool-height) - var(--tags-view-height) - 220px));
  max-height: var(--employee-workspace-height, calc(100vh - var(--top-tool-height) - var(--tags-view-height) - 220px));
  align-items: stretch;
}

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

.employee-import {
  display: flex;
  flex-direction: column;
  gap: 16px;
  min-height: 68vh;
}

.employee-import__toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  flex-wrap: wrap;
}

.employee-import__toolbar-left,
.employee-import__toolbar-right {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.employee-import__label {
  color: #344054;
  font-weight: 600;
}

.employee-import__org-select {
  width: 240px;
}

.employee-import__file-input {
  display: none;
}

.employee-import__file-name {
  min-width: 180px;
  max-width: 220px;
  padding: 0 12px;
  line-height: 32px;
  color: #667085;
  border: 1px solid #d0d5dd;
  border-radius: 4px;
  background: #fff;
}

.employee-import__tables {
  flex: 1;
  min-height: 0;
  display: grid;
  grid-template-rows: minmax(0, 1.3fr) minmax(0, 1fr);
  gap: 16px;
}

.employee-import__section {
  min-height: 0;
  display: flex;
  flex-direction: column;
  border: 1px solid #e4e7ec;
  border-radius: 6px;
  overflow: hidden;
  background: #fff;
}

.employee-import__section-title {
  padding: 12px 16px;
  font-size: 14px;
  font-weight: 700;
  color: #101828;
  background: #f8fafc;
  border-bottom: 1px solid #e4e7ec;
}

.employee-import__section :deep(.el-table) {
  flex: 1;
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
  .page-workspace {
    flex-direction: column;
  }

  .page-head__actions,
  .page-tree-panel,
  .page-card-panel {
    width: 100%;
  }

  .employee-import__tables {
    grid-template-rows: repeat(2, minmax(260px, 1fr));
  }
}
</style>
