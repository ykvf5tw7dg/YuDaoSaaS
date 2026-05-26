<template>
  <PageShell
    title="排班管理"
    :pinned="pageHeadPinned"
    :sticky-offset="pageHeadStickyOffset"
    :query-collapsed="queryCollapsed"
    @update:pinned="pageHeadPinned = $event"
  >
    <template #actions>
      <el-button @click="queryCollapsed = !queryCollapsed"><Icon :icon="queryCollapsed ? 'ep:arrow-down-bold' : 'ep:arrow-up-bold'" class="mr-5px" />{{ queryCollapsed ? '展开筛选' : '收起筛选' }}</el-button>
      <el-button type="primary" @click="message.success(`加载成功，共 ${tableList.length} 名员工（mock）`)">加载排班</el-button>
      <el-button @click="toggleCheckAll(true)">全选</el-button>
      <el-button @click="toggleCheckAll(false)">反选</el-button>
      <el-button type="danger" @click="clearSelectedSchedules">删除排班</el-button>
      <el-button type="warning" @click="message.success('导入排班成功（mock）')">导入排班</el-button>
      <el-button type="success" @click="message.success('所有排班修改已保存（mock）')">保存所有修改</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="82px" class="query-form"><el-form-item label="月份"><el-date-picker v-model="month" type="month" value-format="YYYY-MM" class="query-field query-field--md" /></el-form-item></el-form>
    </template>
  </PageShell>
  <ContentWrap><div class="workspace"><transition name="panel-slide"><aside v-show="!treeCollapsed" class="side-panel"><div class="panel-head"><div class="panel-head__title-group"><div class="panel-head__title">组织树</div><el-tooltip content="点击组织后，右侧仅展示当前组织员工的当月排班" placement="top"><el-icon class="hint-icon"><WarningFilled /></el-icon></el-tooltip></div><el-button text @click="treeCollapsed = true">收起</el-button></div><el-scrollbar class="side-panel__scroll"><el-tree :data="orgTree" node-key="orgId" :props="{ label: 'orgName', children: 'children' }" default-expand-all @node-click="handleOrgClick" /></el-scrollbar></aside></transition><div class="table-panel"><div class="table-toolbar"><div class="table-toolbar__left"><el-button v-if="treeCollapsed" plain @click="treeCollapsed = false"><Icon icon="ep:fold" class="mr-5px" /> 展开组织树</el-button><div class="table-toolbar__title">{{ selectedOrgId ? '当前组织排班' : '全部员工排班' }}</div></div></div><div class="table-body"><el-table :data="tableList" height="100%" class="content-table"><el-table-column width="60"><template #default="{ row }"><el-checkbox v-model="row.checked" /></template></el-table-column><el-table-column prop="attendanceNo" label="考勤号" width="120" fixed="left" /><el-table-column prop="name" label="员工姓名" width="120" fixed="left" /><el-table-column v-for="day in dayColumns" :key="day.value" :label="day.label" min-width="110"><template #default="{ row }"><el-select v-model="row.scheduleMap[day.value]" size="small"><el-option v-for="item in shiftOptions" :key="item" :label="item" :value="item" /></el-select></template></el-table-column></el-table></div></div></div></ContentWrap>
</template>
<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import * as OrgApi from '@/api/system/org'
import { handleTree } from '@/utils/tree'
import PageShell from '@/components/PageShell/index.vue'
defineOptions({ name: 'BaseSchedule' })
const message = useMessage()
const month = ref(dayjs().format('YYYY-MM')); const orgTree = ref<OrgApi.OrgVO[]>([]); const selectedOrgId = ref<number>(); const shiftOptions = ['D1', 'N1', 'FLEX', 'REST', 'OT']; const queryCollapsed = ref(false); const treeCollapsed = ref(false); const pageHeadPinned = ref(false); const pageHeadStickyOffset = ref(0)
type ScheduleRow = { id: number; orgId: number; checked: boolean; attendanceNo: string; name: string; scheduleMap: Record<string, string> }
const sourceList = ref<ScheduleRow[]>([{ id: 1, orgId: 101, checked: false, attendanceNo: '1001', name: '张敏', scheduleMap: {} }, { id: 2, orgId: 102, checked: false, attendanceNo: '1002', name: '李浩', scheduleMap: {} }])
const dayColumns = computed(() => { const start = dayjs(`${month.value}-01`); return Array.from({ length: start.daysInMonth() }, (_, index) => { const date = start.add(index, 'day'); return { value: date.format('YYYY-MM-DD'), label: date.format('D') } }) })
const tableList = computed(() => !selectedOrgId.value ? sourceList.value : sourceList.value.filter((item) => item.orgId === selectedOrgId.value))
const getCssVarPx = (name: string) => { if (typeof window === 'undefined') return 0; const raw = getComputedStyle(document.documentElement).getPropertyValue(name).trim(); const parsed = Number.parseFloat(raw.replace('px', '')); return Number.isNaN(parsed) ? 0 : parsed }
const updatePageHeadStickyOffset = () => { pageHeadStickyOffset.value = getCssVarPx('--top-tool-height') + getCssVarPx('--tags-view-height') + 4 }
const initSchedules = () => { for (const employee of sourceList.value) { for (const day of dayColumns.value) { if (!employee.scheduleMap[day.value]) employee.scheduleMap[day.value] = 'D1' } } }
const handleOrgClick = (row: OrgApi.OrgVO) => { selectedOrgId.value = row.orgId }
const toggleCheckAll = (checked: boolean) => { tableList.value.forEach((item) => { item.checked = checked ? true : !item.checked }) }
const clearSelectedSchedules = () => { tableList.value.filter((item) => item.checked).forEach((item) => { for (const day of Object.keys(item.scheduleMap)) item.scheduleMap[day] = '' }); message.success('已清空所选员工当月排班（mock）') }
watch(month, initSchedules)
onMounted(async () => { updatePageHeadStickyOffset(); window.addEventListener('resize', updatePageHeadStickyOffset); orgTree.value = handleTree(await OrgApi.getSimpleOrgList() as unknown as Tree[], 'orgId', 'parentId', 'children') as unknown as OrgApi.OrgVO[]; initSchedules() })
onBeforeUnmount(() => window.removeEventListener('resize', updatePageHeadStickyOffset))
</script>
<style scoped>
.query-form,.table-toolbar,.table-toolbar__left,.panel-head,.panel-head__title-group{display:flex;align-items:center;gap:12px;flex-wrap:wrap}.query-field--md{width:220px}.workspace{display:flex;gap:16px;min-height:720px}.side-panel{width:300px;display:flex;flex-direction:column;border:1px solid #e6edf5;border-radius:4px;background:#fff}.side-panel__scroll{flex:1;padding:12px}.panel-head,.table-toolbar{justify-content:space-between;padding:16px 18px 10px;border-bottom:1px solid #eff3f8}.table-panel{flex:1;min-width:0;overflow:hidden;border:1px solid #e6edf5;border-radius:4px;background:#fff;display:flex;flex-direction:column}.table-body{height:calc(100vh - var(--top-tool-height) - var(--tags-view-height) - 340px);min-height:320px;max-height:560px}.table-toolbar__title,.panel-head__title{font-weight:700}.hint-icon{font-size:14px;color:#9aa9bc;cursor:pointer}.content-table :deep(.el-table__header-wrapper th){background:#f8fbfe}.panel-slide-enter-active,.panel-slide-leave-active{transition:all .24s ease}.panel-slide-enter-from,.panel-slide-leave-to{opacity:0;transform:translateX(-12px)}@media (max-width:992px){.workspace{flex-direction:column}.side-panel,.table-panel{width:100%}.table-body{height:420px;max-height:none}}
</style>
