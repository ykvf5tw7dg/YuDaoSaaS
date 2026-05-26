<template>
  <PageShell
    title="工作计划"
    :pinned="pageHeadPinned"
    :sticky-offset="pageHeadStickyOffset"
    :query-collapsed="queryCollapsed"
    @update:pinned="pageHeadPinned = $event"
  >
    <template #actions>
      <el-button @click="queryCollapsed = !queryCollapsed"><Icon :icon="queryCollapsed ? 'ep:arrow-down-bold' : 'ep:arrow-up-bold'" class="mr-5px" />{{ queryCollapsed ? '展开筛选' : '收起筛选' }}</el-button>
      <el-button @click="changeMonth(-1)">上月</el-button>
      <el-button @click="changeMonth(1)">下月</el-button>
      <el-button type="primary" @click="generatePlan">生成计划</el-button>
      <el-button type="success" @click="message.success('导入计划成功（mock）')">导入计划</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="82px" class="query-form"><el-form-item label="月份"><el-date-picker v-model="month" type="month" value-format="YYYY-MM" class="query-field query-field--md" /></el-form-item></el-form>
    </template>
  </PageShell>
  <ContentWrap><div class="workspace"><transition name="panel-slide"><aside v-show="!treeCollapsed" class="side-panel"><div class="panel-head"><div class="panel-head__title-group"><div class="panel-head__title">组织树</div><el-tooltip content="点击组织后，右侧计划卡片会切换为当前组织的月度计划" placement="top"><el-icon class="hint-icon"><WarningFilled /></el-icon></el-tooltip></div><el-button text @click="treeCollapsed = true">收起</el-button></div><el-scrollbar class="side-panel__scroll"><el-tree :data="orgTree" node-key="orgId" :props="{ label: 'orgName', children: 'children' }" default-expand-all @node-click="handleOrgClick" /></el-scrollbar></aside></transition><div class="calendar-panel"><div class="table-toolbar"><div class="table-toolbar__left"><el-button v-if="treeCollapsed" plain @click="treeCollapsed = false"><Icon icon="ep:fold" class="mr-5px" /> 展开组织树</el-button><div class="table-toolbar__title">{{ selectedOrgName || '全部组织' }} {{ month }} 出勤计划</div></div></div><div class="calendar-grid"><div v-for="item in monthRows" :key="item.date" class="day-card"><div class="day-head"><div>{{ item.date }}</div><el-tag :type="item.isWork === 1 ? 'success' : 'info'">{{ item.isWork === 1 ? '出勤' : '休息' }}</el-tag></div><el-select v-model="item.dayType" size="small"><el-option label="工作日" :value="1" /><el-option label="休息日" :value="2" /><el-option label="法定假日" :value="3" /><el-option label="公司假日" :value="4" /></el-select><el-select v-model="item.isWork" size="small"><el-option label="需出勤" :value="1" /><el-option label="不出勤" :value="0" /></el-select></div></div></div></div></ContentWrap>
</template>
<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import * as OrgApi from '@/api/system/org'
import { handleTree } from '@/utils/tree'
import PageShell from '@/components/PageShell/index.vue'
defineOptions({ name: 'BaseWorkPlan' })
const message = useMessage(); const month = ref(dayjs().format('YYYY-MM')); const selectedOrgName = ref(''); const selectedOrgId = ref<number>(0); const orgTree = ref<OrgApi.OrgVO[]>([]); const monthRows = ref<{ date: string; dayType: number; isWork: number }[]>([]); const queryCollapsed = ref(false); const treeCollapsed = ref(false); const pageHeadPinned = ref(false); const pageHeadStickyOffset = ref(0)
const getCssVarPx = (name: string) => { if (typeof window === 'undefined') return 0; const raw = getComputedStyle(document.documentElement).getPropertyValue(name).trim(); const parsed = Number.parseFloat(raw.replace('px', '')); return Number.isNaN(parsed) ? 0 : parsed }; const updatePageHeadStickyOffset = () => { pageHeadStickyOffset.value = getCssVarPx('--top-tool-height') + getCssVarPx('--tags-view-height') + 4 }
const rebuildMonthRows = () => { const start = dayjs(`${month.value}-01`); const days = start.daysInMonth(); monthRows.value = Array.from({ length: days }, (_, index) => { const date = start.add(index, 'day'); const weekend = date.day() === 0 || date.day() === 6; return { date: date.format('MM-DD ddd'), dayType: weekend ? 2 : 1, isWork: weekend ? 0 : 1 } }) }
const handleOrgClick = (row: OrgApi.OrgVO) => { selectedOrgId.value = row.orgId || 0; selectedOrgName.value = row.orgName }; const changeMonth = (step: number) => { month.value = dayjs(`${month.value}-01`).add(step, 'month').format('YYYY-MM') }; const generatePlan = () => { rebuildMonthRows(); message.success(`已为 ${selectedOrgName.value || '全公司'} 生成 ${month.value} 月度计划（mock）`) }
watch(month, rebuildMonthRows)
onMounted(async () => { updatePageHeadStickyOffset(); window.addEventListener('resize', updatePageHeadStickyOffset); orgTree.value = handleTree(await OrgApi.getSimpleOrgList() as unknown as Tree[], 'orgId', 'parentId', 'children') as unknown as OrgApi.OrgVO[]; rebuildMonthRows() }); onBeforeUnmount(() => window.removeEventListener('resize', updatePageHeadStickyOffset))
</script>
<style scoped>
.page-head-anchor,.page-head-sticky-shell{margin-bottom:18px}.page-head{display:flex;align-items:center;justify-content:space-between;gap:16px;flex-wrap:wrap;border-radius:4px}.page-head--pinned{padding:12px 16px;border:1px solid #e6edf5;background:rgb(255 255 255 / 96%);box-shadow:0 8px 24px rgb(15 23 42 / 8%);backdrop-filter:blur(8px)}.page-head__title{font-size:22px;font-weight:700}.page-head__actions,.query-form,.table-toolbar,.table-toolbar__left,.panel-head,.panel-head__title-group{display:flex;align-items:center;gap:12px;flex-wrap:wrap}.page-head__actions{justify-content:flex-end}.query-panel,.side-panel,.calendar-panel{border:1px solid #e6edf5;border-radius:4px;background:#fff}.query-panel{padding:18px 18px 4px}.query-field--md{width:220px}.workspace{display:flex;gap:16px;min-height:720px}.side-panel{width:300px;display:flex;flex-direction:column}.side-panel__scroll{flex:1;padding:12px}.calendar-panel{flex:1;padding:0 0 16px;min-width:0}.panel-head,.table-toolbar{justify-content:space-between;padding:16px 18px 10px;border-bottom:1px solid #eff3f8}.table-toolbar__title,.panel-head__title{font-weight:700}.hint-icon{font-size:14px;color:#9aa9bc;cursor:pointer}.calendar-grid{display:grid;grid-template-columns:repeat(5,minmax(0,1fr));gap:12px;padding:16px}.day-card{border:1px solid #e6edf5;border-radius:4px;padding:12px;display:flex;flex-direction:column;gap:10px}.day-head{display:flex;justify-content:space-between;gap:8px;align-items:center}.query-slide-enter-active,.query-slide-leave-active,.panel-slide-enter-active,.panel-slide-leave-active{transition:all .24s ease}.query-slide-enter-from,.query-slide-leave-to{opacity:0;transform:translateY(-8px)}.panel-slide-enter-from,.panel-slide-leave-to{opacity:0;transform:translateX(-12px)}@media (max-width:992px){.page-head,.workspace{flex-direction:column}.page-head__actions,.side-panel,.calendar-panel{width:100%}.calendar-grid{grid-template-columns:repeat(2,minmax(0,1fr))}}
</style>
