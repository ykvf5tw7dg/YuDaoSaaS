<template>
  <PageShell
    title="工作计划"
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
      <el-button @click="rebuildMonthRows"><Icon icon="ep:search" class="mr-5px" /> 查询</el-button>
      <el-button @click="changeMonth(-1)">上月</el-button>
      <el-button @click="changeMonth(1)">下月</el-button>
      <el-button v-hasPermi="['system:work-plan:generate']" type="primary" @click="generatePlan"
        >生成计划</el-button
      >
      <el-button
        v-hasPermi="['system:work-plan:import']"
        type="success"
        @click="message.success('导入计划成功（mock）')"
        >导入计划</el-button
      >
      <el-button v-hasPermi="['system:work-plan:update']" type="warning" @click="savePlan"
        >保存修改</el-button
      >
    </template>
    <template #query>
      <el-form :inline="true" label-width="82px" class="query-form">
        <el-form-item label="年份"
          ><el-select v-model="year" class="query-field query-field--sm"
            ><el-option
              v-for="item in yearOptions"
              :key="item"
              :label="`${item} 年`"
              :value="item" /></el-select
        ></el-form-item>
        <el-form-item label="月份"
          ><el-select v-model="monthNum" class="query-field query-field--sm"
            ><el-option
              v-for="item in monthOptions"
              :key="item"
              :label="`${item} 月`"
              :value="item" /></el-select
        ></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <div class="page-workspace">
      <transition name="panel-slide">
        <aside v-show="!treeCollapsed" class="page-tree-panel">
          <div class="panel-head">
            <div class="panel-head__title-group">
              <div class="panel-head__title">组织树</div>
              <el-tooltip
                content="点击组织后，右侧计划卡片会切换为当前组织的月度计划"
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

      <div class="page-card-panel calendar-panel">
        <div class="table-toolbar">
          <div class="table-toolbar__left">
            <el-button v-if="treeCollapsed" plain @click="treeCollapsed = false">
              <Icon icon="ep:fold" class="mr-5px" /> 展开组织树
            </el-button>
            <div class="table-toolbar__title">
              {{ selectedOrgName || '全部组织' }} {{ month }} 出勤计划
            </div>
          </div>
        </div>

        <div class="month-calendar">
          <div class="week-header">
            <div v-for="item in weekHeaders" :key="item" class="week-header__cell">
              {{ item }}
            </div>
          </div>

          <div class="calendar-grid">
            <div
              v-for="item in calendarCells"
              :key="item.fullDate"
              class="calendar-cell"
              :class="{ 'calendar-cell--muted': !item.currentMonth }"
              @dblclick="item.currentMonth && openDayDialog(item)"
            >
              <div class="calendar-cell__head">
                <div class="calendar-cell__date">{{ item.dayOfMonth }}</div>
                <el-tag size="small" :type="item.isWork === 1 ? 'success' : 'info'">
                  {{ item.isWork === 1 ? '出勤' : '休息' }}
                </el-tag>
              </div>
              <div class="calendar-cell__sub">{{ item.fullDate }}</div>
              <div class="calendar-cell__meta">{{ getDayTypeText(item.dayType) }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </ContentWrap>

  <Dialog v-model="dayDialogVisible" title="编辑单日出勤计划" width="520px">
    <el-form :model="activeDay" label-width="100px">
      <el-form-item label="日期">
        <el-input :model-value="activeDay?.fullDate || ''" disabled />
      </el-form-item>
      <el-form-item label="日期类型">
        <el-select v-model="activeDay!.dayType">
          <el-option label="工作日" :value="1" />
          <el-option label="休息日" :value="2" />
          <el-option label="法定假日" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="是否出勤">
        <el-select v-model="activeDay!.isWork">
          <el-option label="出勤" :value="1" />
          <el-option label="不出勤" :value="0" />
        </el-select>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dayDialogVisible = false">关闭</el-button>
      <el-button type="primary" @click="dayDialogVisible = false">确定</el-button>
    </template>
  </Dialog>
</template>
<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import { type Node } from 'element-plus'
import dayjs from 'dayjs'
import * as OrgApi from '@/api/system/org'
import PageShell from '@/components/PageShell/index.vue'
import '@/views/phams/phams-page.css'

defineOptions({ name: 'BaseWorkPlan' })

type WorkPlanDay = {
  date: string
  fullDate: string
  dayOfMonth: string
  dayType: number
  isWork: number
  currentMonth: boolean
}
type OrgTreeNode = OrgApi.OrgVO & { children?: OrgTreeNode[]; leaf?: boolean }

const message = useMessage()
const treeProps = { label: 'orgName', children: 'children', isLeaf: 'leaf' }

const current = dayjs()
const month = ref(current.format('YYYY-MM'))
const year = ref<number>(current.year())
const monthNum = ref<number>(current.month() + 1)
const yearOptions = Array.from({ length: 16 }, (_, index) => 2020 + index)
const monthOptions = Array.from({ length: 12 }, (_, index) => index + 1)

const selectedOrgName = ref('')
const selectedOrgId = ref<number>(0)
const orgTree = ref<OrgTreeNode[]>([])
const treeRef = ref()
const monthRows = ref<WorkPlanDay[]>([])

const queryCollapsed = ref(false)
const treeCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const weekHeaders = ['周一', '周二', '周三', '周四', '周五', '周六', '周日']

const dayDialogVisible = ref(false)
const activeDay = ref<WorkPlanDay>()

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

const syncMonthText = () => {
  month.value = `${year.value}-${String(monthNum.value).padStart(2, '0')}`
}

const rebuildMonthRows = () => {
  syncMonthText()
  const start = dayjs(`${month.value}-01`)
  const weekOffset = start.day() === 0 ? 6 : start.day() - 1
  const gridStart = start.subtract(weekOffset, 'day')
  monthRows.value = Array.from({ length: 42 }, (_, index) => {
    const date = gridStart.add(index, 'day')
    const weekend = date.day() === 0 || date.day() === 6
    return {
      date: date.format('MM-DD ddd'),
      fullDate: date.format('YYYY-MM-DD'),
      dayOfMonth: date.format('D'),
      dayType: weekend ? 2 : 1,
      isWork: weekend ? 0 : 1,
      currentMonth: date.month() === start.month()
    }
  })
}

const openDayDialog = (row: WorkPlanDay) => {
  activeDay.value = row
  dayDialogVisible.value = true
}

const calendarCells = computed(() => monthRows.value)

const getDayTypeText = (value: number) => {
  return (
    {
      1: '工作日',
      2: '休息日',
      3: '法定假日'
    }[value] || '--'
  )
}

const savePlan = () => {
  message.success(`已保存 ${selectedOrgName.value || '全公司'} ${month.value} 月度出勤计划（mock）`)
}

const handleOrgClick = (row: OrgTreeNode) => {
  if (selectedOrgId.value === row.orgId) {
    selectedOrgId.value = 0
    selectedOrgName.value = ''
    treeRef.value?.setCurrentKey(undefined)
    return
  }
  selectedOrgId.value = row.orgId || 0
  selectedOrgName.value = row.orgName
}

const changeMonth = (step: number) => {
  const next = dayjs(`${month.value}-01`).add(step, 'month')
  year.value = next.year()
  monthNum.value = next.month() + 1
  rebuildMonthRows()
}

const generatePlan = () => {
  rebuildMonthRows()
  message.success(`已为 ${selectedOrgName.value || '全公司'} 生成 ${month.value} 月度计划（mock）`)
}

watch([year, monthNum], rebuildMonthRows)

onMounted(async () => {
  syncMonthText()
  updatePageHeadStickyOffset()
  window.addEventListener('resize', updatePageHeadStickyOffset)
  await loadOrgTree()
  rebuildMonthRows()
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', updatePageHeadStickyOffset)
})
</script>
<style scoped>
.query-form,
.table-toolbar,
.table-toolbar__left,
.panel-head,
.panel-head__title-group {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.query-field--sm {
  width: 160px;
}

.query-field--md {
  width: 220px;
}

:deep(.page-workspace) {
  height: auto;
  max-height: none;
}

.calendar-panel {
  min-height: 0;
  padding: 0 0 16px;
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

.month-calendar {
  flex: 1;
  min-height: 0;
  overflow: auto;
  padding: 16px;
}

.week-header {
  display: grid;
  grid-template-columns: repeat(7, minmax(0, 1fr));
  border: 1px solid #e6edf5;
  border-bottom: 0;
  border-radius: 4px 4px 0 0;
  overflow: hidden;
}

.week-header__cell {
  padding: 12px 10px;
  background: #f8fbfe;
  border-right: 1px solid #eff3f8;
  text-align: center;
  font-weight: 600;
  color: #344054;
}

.week-header__cell:last-child {
  border-right: 0;
}

.calendar-grid {
  display: grid;
  grid-template-columns: repeat(7, minmax(0, 1fr));
  border-left: 1px solid #e6edf5;
  border-top: 1px solid #e6edf5;
}

.calendar-cell {
  min-height: 140px;
  padding: 10px;
  border-right: 1px solid #e6edf5;
  border-bottom: 1px solid #e6edf5;
  background: #fff;
  display: flex;
  flex-direction: column;
  gap: 8px;
  cursor: pointer;
}

.calendar-cell--muted {
  background: #f8fafc;
  color: #98a2b3;
}

.calendar-cell__head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 8px;
}

.calendar-cell__date {
  font-size: 16px;
  font-weight: 700;
  color: #101828;
}

.calendar-cell--muted .calendar-cell__date {
  color: #98a2b3;
}

.calendar-cell__sub {
  font-size: 12px;
  color: #667085;
}

.calendar-cell__meta {
  font-size: 12px;
  color: #475467;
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
  .calendar-panel {
    width: 100%;
  }

  .week-header,
  .calendar-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }

  .calendar-cell {
    min-height: 120px;
  }
}
</style>
