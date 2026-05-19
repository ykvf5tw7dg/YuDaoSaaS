<template>
  <ContentWrap>
    <div class="toolbar-header">
      <div>
        <div class="toolbar-title">员工信息管理</div>
        <div class="toolbar-subtitle">员工档案 | 考勤关联</div>
      </div>
      <div class="toolbar-actions">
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
      </div>
    </div>
    <el-form ref="queryFormRef" class="-mb-15px" :model="queryParams" :inline="true" label-width="82px">
      <el-form-item label="关键字" prop="keyword">
        <el-input
          v-model="queryParams.keyword"
          class="!w-260px"
          clearable
          placeholder="请输入姓名 / 考勤号 / 手机号"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" class="!w-160px" clearable placeholder="请选择状态">
          <el-option label="全部" value="" />
          <el-option label="在职" value="active" />
          <el-option label="离职" value="inactive" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button type="primary" plain @click="openForm('create')">
          <Icon icon="ep:plus" class="mr-5px" /> 新增员工
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <ContentWrap>
    <div class="employee-page">
      <div class="employee-tree-panel">
        <div class="panel-title">组织架构树</div>
        <div class="panel-tip">点击左侧部门节点，右侧自动展示该部门及下属部门员工</div>
        <el-scrollbar class="tree-scroll">
          <el-tree
            ref="treeRef"
            :data="orgTree"
            :props="treeProps"
            node-key="orgId"
            default-expand-all
            highlight-current
            :expand-on-click-node="false"
            @node-click="handleTreeNodeClick"
          />
        </el-scrollbar>
      </div>
      <div class="employee-table-panel">
        <div class="panel-header">
          <div class="panel-title">
            {{ selectedOrgName ? `${selectedOrgName} 员工列表` : '全部员工' }}
          </div>
          <el-button v-if="selectedOrgId" link type="primary" @click="clearTreeSelection">
            清空组织筛选
          </el-button>
        </div>
        <el-table v-loading="loading" :data="pageList" row-key="id" highlight-current-row height="100%">
          <el-table-column prop="name" label="姓名" min-width="120" />
          <el-table-column prop="attendanceNo" label="考勤号" min-width="120" />
          <el-table-column prop="companyName" label="公司" min-width="150" />
          <el-table-column prop="deptName" label="部门" min-width="150" />
          <el-table-column prop="mobile" label="手机号" min-width="140" />
          <el-table-column prop="entryDate" label="入职日期" width="120" />
          <el-table-column label="状态" width="100">
            <template #default="scope">
              <el-tag :type="scope.row.status === 'active' ? 'success' : 'danger'">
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
        <div class="pagination-bar">
          <div class="pagination-total">共 {{ tableList.length }} 条记录</div>
          <div class="pagination-controls">
            <div class="pagination-page-text">第 {{ pageNo }}/{{ totalPages }} 页</div>
            <div class="pagination-jump">
              <el-button text @click="goFirstPage" :disabled="pageNo === 1">首页</el-button>
              <el-button text @click="goPrevPage" :disabled="pageNo === 1">上一页</el-button>
            </div>
            <el-pagination
              small
              layout="pager"
              :current-page="pageNo"
              :page-size="pageSize"
              :total="tableList.length"
              @current-change="handlePageChange"
            />
            <div class="pagination-jump">
              <el-button text @click="goNextPage" :disabled="pageNo === totalPages">下一页</el-button>
              <el-button text @click="goLastPage" :disabled="pageNo === totalPages">末页</el-button>
            </div>
            <el-select v-model="pageSize" class="!w-110px" @change="handlePageSizeChange">
              <el-option :value="20" label="20 条/页" />
              <el-option :value="50" label="50 条/页" />
              <el-option :value="100" label="100 条/页" />
            </el-select>
          </div>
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

  <EmployeeForm
    ref="formRef"
    :employee-list="employeeList"
    :loading="saveLoading"
    @success="handleSaveEmployee"
  />
</template>

<script setup lang="ts">
import * as EmployeeApi from '@/api/system/employee'
import * as OrgApi from '@/api/system/org'
import { handleTree } from '@/utils/tree'
import EmployeeForm, { type EmployeeVO } from './EmployeeForm.vue'

type SyncMode = 'manual' | 'schedule'
type OrgTreeNode = OrgApi.OrgVO & { children?: OrgTreeNode[] }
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
  children: 'children'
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
const pageList = computed(() => {
  const start = (pageNo.value - 1) * pageSize.value
  return tableList.value.slice(start, start + pageSize.value)
})
const totalPages = computed(() => Math.max(1, Math.ceil(tableList.value.length / pageSize.value)))
const errorReportVisible = ref(false)
const syncLogVisible = ref(false)
const syncLogs = ref<EmployeeSyncLog[]>([])
const errorRows = ref([
  { jobNumber: 'E0078', reason: '手机号格式不正确' },
  { jobNumber: 'E0091', reason: '组织编码不存在，无法匹配部门' }
])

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

const flattenTree = (nodes: OrgTreeNode[]): OrgTreeNode[] => {
  return nodes.flatMap((node) => [node, ...(node.children ? flattenTree(node.children) : [])])
}

const findOrgNode = (nodes: OrgTreeNode[], orgId: number): OrgTreeNode | undefined => {
  for (const node of nodes) {
    if (node.orgId === orgId) return node
    if (node.children?.length) {
      const target = findOrgNode(node.children, orgId)
      if (target) return target
    }
  }
  return undefined
}

const collectOrgIds = (node?: OrgTreeNode): number[] => {
  if (!node) return []
  return [node.orgId!, ...(node.children ? node.children.flatMap((item) => collectOrgIds(item)) : [])]
}

const updateTableList = () => {
  tableList.value = employeeList.value
  pageNo.value = Math.min(pageNo.value, totalPages.value)
}

const loadOrgTree = async () => {
  const data = await OrgApi.getSimpleOrgList()
  orgTree.value = handleTree(
    data as unknown as Tree[],
    'orgId',
    'parentId',
    'children'
  ) as unknown as OrgTreeNode[]
  updateTableList()
}

const getList = async () => {
  loading.value = true
  try {
    const currentNode = selectedOrgId.value ? findOrgNode(orgTree.value, selectedOrgId.value) : undefined
    const orgIds = currentNode ? collectOrgIds(currentNode) : []
    const data = await EmployeeApi.getEmployeeList({
      keyword: queryParams.keyword.trim() || undefined,
      status: queryParams.status ? statusToNumber(queryParams.status) : undefined,
      orgIds: orgIds.length ? orgIds.join(',') : undefined
    })
    employeeList.value = data.map(mapApiToView)
    updateTableList()
  } finally {
    loading.value = false
  }
}

const handleQuery = async () => {
  pageNo.value = 1
  await getList()
}

const resetQuery = () => {
  queryFormRef.value?.resetFields()
  clearTreeSelection(false)
  pageNo.value = 1
  getList()
}

const clearTreeSelection = (refresh = true) => {
  selectedOrgId.value = undefined
  selectedOrgName.value = ''
  treeRef.value?.setCurrentKey(undefined)
  if (refresh) getList()
}

const handleTreeNodeClick = (row: OrgTreeNode) => {
  if (selectedOrgId.value === row.orgId) {
    clearTreeSelection()
    return
  }
  selectedOrgId.value = row.orgId
  selectedOrgName.value = row.orgName || ''
  getList()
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

const handlePageChange = (page: number) => {
  pageNo.value = page
}

const handlePageSizeChange = (size: number) => {
  pageSize.value = size
  pageNo.value = 1
}

const goFirstPage = () => {
  pageNo.value = 1
}

const goPrevPage = () => {
  if (pageNo.value > 1) {
    pageNo.value -= 1
  }
}

const goNextPage = () => {
  if (pageNo.value < totalPages.value) {
    pageNo.value += 1
  }
}

const goLastPage = () => {
  pageNo.value = totalPages.value
}

onMounted(async () => {
  await loadOrgTree()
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

.employee-page {
  display: flex;
  gap: 16px;
  min-height: 580px;
}

.employee-tree-panel {
  width: 300px;
  flex-shrink: 0;
  border: 1px solid var(--el-border-color-light);
  border-radius: 10px;
  background: linear-gradient(180deg, #f8fbff 0%, #ffffff 100%);
}

.employee-table-panel {
  flex: 1;
  min-width: 0;
  border: 1px solid var(--el-border-color-light);
  border-radius: 10px;
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.panel-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-right: 16px;
  border-bottom: 1px solid var(--el-border-color-light);
}

.panel-title {
  padding: 14px 16px;
  font-size: 14px;
  font-weight: 600;
}

.panel-tip {
  padding: 0 16px 12px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.tree-scroll {
  height: calc(100% - 72px);
  padding: 0 12px 12px;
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

.pagination-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 16px;
  padding: 14px 16px;
  border-top: 1px solid var(--el-border-color-light);
}

.pagination-total,
.pagination-page-text {
  font-size: 13px;
  color: var(--el-text-color-secondary);
}

.pagination-controls {
  display: flex;
  align-items: center;
  justify-content: flex-end;
  gap: 12px;
  flex-wrap: wrap;
}

.pagination-jump {
  display: flex;
  align-items: center;
  gap: 4px;
}
</style>
