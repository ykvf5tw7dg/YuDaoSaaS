<template>
  <PageShell
    title="排班管理"
    :pinned="pageHeadPinned"
    :sticky-offset="pageHeadStickyOffset"
    :query-collapsed="queryCollapsed"
    @update:pinned="pageHeadPinned = $event"
  >
    <template #actions>
      <el-button @click="queryCollapsed = !queryCollapsed"
        ><Icon
          :icon="queryCollapsed ? 'ep:arrow-down-bold' : 'ep:arrow-up-bold'"
          class="mr-5px"
        />{{ queryCollapsed ? '展开筛选' : '收起筛选' }}</el-button
      >
      <el-button
        v-hasPermi="['system:schedule:load']"
        type="primary"
        @click="message.success(`加载成功，共 ${tableList.length} 名员工（mock）`)"
        >加载排班</el-button
      >
      <el-button @click="toggleCheckAll(true)">全选</el-button>
      <el-button @click="toggleCheckAll(false)">反选</el-button>
      <el-button
        v-hasPermi="['system:schedule:delete']"
        type="danger"
        @click="clearSelectedSchedules"
        >删除排班</el-button
      >
      <el-button
        v-hasPermi="['system:schedule:import']"
        type="warning"
        @click="message.success('导入排班成功（mock）')"
        >导入排班</el-button
      >
      <el-button
        v-hasPermi="['system:schedule:update']"
        type="success"
        @click="message.success('所有排班修改已保存（mock）')"
        >保存所有修改</el-button
      >
    </template>
    <template #query>
      <el-form :inline="true" label-width="82px" class="query-form"
        ><el-form-item label="月份"
          ><el-date-picker
            v-model="month"
            type="month"
            value-format="YYYY-MM"
            class="query-field query-field--md" /></el-form-item
      ></el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <div class="page-workspace">
      <transition name="panel-slide">
        <aside v-show="!treeCollapsed" class="page-tree-panel">
          <div class="panel-head">
            <div class="panel-head__title-group">
              <div class="panel-head__title">组织树</div>
              <el-tooltip content="点击组织后，右侧仅展示当前组织员工的当月排班" placement="top">
                <el-icon class="hint-icon"><WarningFilled /></el-icon>
              </el-tooltip>
            </div>
            <el-button text @click="treeCollapsed = true">收起</el-button>
          </div>
          <el-scrollbar class="page-tree-panel__scroll">
            <el-tree
              ref="treeRef"
              :data="orgTree"
              node-key="orgId"
              :props="treeProps"
              highlight-current
              lazy
              :load="loadTreeNode"
              :expand-on-click-node="false"
              @node-click="handleOrgClick"
            />
          </el-scrollbar>
        </aside>
      </transition>
      <div class="page-card-panel schedule-table-panel">
        <div class="table-toolbar">
          <div class="table-toolbar__left">
            <el-button v-if="treeCollapsed" plain @click="treeCollapsed = false">
              <Icon icon="ep:fold" class="mr-5px" /> 展开组织树
            </el-button>
            <div class="table-toolbar__title">{{
              selectedOrgId ? '当前组织排班' : '全部员工排班'
            }}</div>
          </div>
          <div class="table-toolbar__right">
            <el-tag effect="light" type="primary"
              >{{ month }} 共 {{ filteredTableList.length }} 人</el-tag
            >
          </div>
        </div>
        <div class="page-table-body schedule-table-body">
          <el-table :data="pagedTableList" height="100%" class="content-table page-table">
            <el-table-column width="60">
              <template #default="{ row }"><el-checkbox v-model="row.checked" /></template>
            </el-table-column>
            <el-table-column prop="attendanceNo" label="考勤号" width="120" fixed="left" />
            <el-table-column prop="name" label="员工姓名" width="120" fixed="left" />
            <el-table-column label="年月" width="100" fixed="left">
              <template #default>{{ month }}</template>
            </el-table-column>
            <el-table-column
              v-for="day in dayColumns"
              :key="day.value"
              :label="day.label"
              min-width="140"
            >
              <template #header>
                <div class="day-header">
                  <div>{{ day.label }}</div>
                  <div class="day-header__tag">{{ day.tag }}</div>
                </div>
              </template>
              <template #default="{ row }">
                <div class="schedule-cell">
                  <el-select v-model="row.scheduleMap[day.value]" size="small">
                    <el-option
                      v-for="item in shiftOptions"
                      :key="item"
                      :label="item"
                      :value="item"
                    />
                  </el-select>
                  <el-select v-model="row.workMap[day.value]" size="small" class="adjust-select">
                    <el-option label="默认" :value="9" />
                    <el-option label="▲ 需出勤" :value="1" />
                    <el-option label="■ 不出勤" :value="0" />
                  </el-select>
                </div>
              </template>
            </el-table-column>
          </el-table>
        </div>
        <div class="pagination-wrap">
          <Pagination
            :total="filteredTableList.length"
            v-model:page="pageNo"
            v-model:limit="pageSize"
          />
        </div>
      </div>
    </div>
  </ContentWrap>
</template>
<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import { type Node } from 'element-plus'
import dayjs from 'dayjs'
import * as OrgApi from '@/api/system/org'
import PageShell from '@/components/PageShell/index.vue'
import '@/views/phams/phams-page.css'
defineOptions({ name: 'BaseSchedule' })
const message = useMessage()
type OrgTreeNode = OrgApi.OrgVO & { children?: OrgTreeNode[]; leaf?: boolean }
const treeProps = { label: 'orgName', children: 'children', isLeaf: 'leaf' }
const month = ref(dayjs().format('YYYY-MM'))
const orgTree = ref<OrgTreeNode[]>([])
const treeRef = ref()
const selectedOrgId = ref<number>()
const shiftOptions = ['D1', 'N1', 'FLEX', 'REST', 'OT']
const queryCollapsed = ref(false)
const treeCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const pageNo = ref(1)
const pageSize = ref(20)
type ScheduleRow = {
  id: number
  orgId: number
  checked: boolean
  attendanceNo: string
  name: string
  scheduleMap: Record<string, string>
  workMap: Record<string, number>
}
const sourceList = ref<ScheduleRow[]>([
  {
    id: 1,
    orgId: 101,
    checked: false,
    attendanceNo: '1001',
    name: '张敏',
    scheduleMap: {},
    workMap: {}
  },
  {
    id: 2,
    orgId: 102,
    checked: false,
    attendanceNo: '1002',
    name: '李浩',
    scheduleMap: {},
    workMap: {}
  }
])
const dayColumns = computed(() => {
  const start = dayjs(`${month.value}-01`)
  return Array.from({ length: start.daysInMonth() }, (_, index) => {
    const date = start.add(index, 'day')
    const weekend = date.day() === 0 || date.day() === 6
    return {
      value: date.format('YYYY-MM-DD'),
      label: date.format('D'),
      tag: weekend ? '休息日' : '工作日'
    }
  })
})
const filteredTableList = computed(() =>
  !selectedOrgId.value
    ? sourceList.value
    : sourceList.value.filter((item) => item.orgId === selectedOrgId.value)
)
const pagedTableList = computed(() =>
  filteredTableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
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
const normalizeTreeRows = (rows: OrgApi.OrgVO[]): OrgTreeNode[] =>
  rows.map((item) => ({ ...item, children: undefined, leaf: false }))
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
const initSchedules = () => {
  for (const employee of sourceList.value) {
    for (const day of dayColumns.value) {
      if (!employee.scheduleMap[day.value]) employee.scheduleMap[day.value] = 'D1'
      if (employee.workMap[day.value] === undefined) employee.workMap[day.value] = 9
    }
  }
}
const handleOrgClick = (row: OrgTreeNode) => {
  if (selectedOrgId.value === row.orgId) {
    selectedOrgId.value = undefined
    treeRef.value?.setCurrentKey(undefined)
  } else {
    selectedOrgId.value = row.orgId
  }
  pageNo.value = 1
}
const toggleCheckAll = (checked: boolean) => {
  filteredTableList.value.forEach((item) => {
    item.checked = checked ? true : !item.checked
  })
}
const clearSelectedSchedules = () => {
  filteredTableList.value
    .filter((item) => item.checked)
    .forEach((item) => {
      for (const day of Object.keys(item.scheduleMap)) item.scheduleMap[day] = ''
    })
  message.success('已清空所选员工当月排班（mock）')
}
watch(month, initSchedules)
onMounted(async () => {
  updatePageHeadStickyOffset()
  window.addEventListener('resize', updatePageHeadStickyOffset)
  await loadOrgTree()
  initSchedules()
})
onBeforeUnmount(() => window.removeEventListener('resize', updatePageHeadStickyOffset))
</script>
<style scoped>
.query-form,
.table-toolbar,
.table-toolbar__left,
.table-toolbar__right,
.panel-head,
.panel-head__title-group {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.query-field--md {
  width: 220px;
}

.panel-head,
.table-toolbar {
  justify-content: space-between;
  padding: 16px 18px 10px;
  border-bottom: 1px solid #eff3f8;
}

.table-toolbar__title,
.panel-head__title {
  font-weight: 700;
}

.hint-icon {
  font-size: 14px;
  color: #9aa9bc;
  cursor: pointer;
}

.schedule-table-body {
  min-height: 0;
  overflow: hidden;
}

.day-header {
  display: flex;
  flex-direction: column;
  line-height: 1.2;
}

.day-header__tag {
  font-size: 11px;
  color: #98a2b3;
}

.schedule-cell {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.adjust-select :deep(.el-input__wrapper) {
  background: #fafbfc;
}

.panel-slide-enter-active,
.panel-slide-leave-active {
  transition: all 0.24s ease;
}

.panel-slide-enter-from,
.panel-slide-leave-to {
  opacity: 0;
  transform: translateX(-12px);
}

@media (max-width: 992px) {
  .schedule-table-body {
    max-height: none;
    min-height: 420px;
  }
}
</style>
