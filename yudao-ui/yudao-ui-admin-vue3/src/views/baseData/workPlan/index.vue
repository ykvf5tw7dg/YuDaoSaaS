<template>
  <ContentWrap>
    <div class="toolbar">
      <el-date-picker v-model="month" type="month" value-format="YYYY-MM" />
      <el-button @click="changeMonth(-1)">上月</el-button>
      <el-button @click="changeMonth(1)">下月</el-button>
      <el-button type="primary" @click="generatePlan">生成计划</el-button>
      <el-button type="success" @click="message.success('导入成功（mock）')">导入计划</el-button>
    </div>
  </ContentWrap>
  <ContentWrap>
    <div class="page">
      <div class="tree-panel">
        <div class="panel-title">部门结构树</div>
        <el-tree :data="orgTree" node-key="orgId" :props="{ label: 'orgName', children: 'children' }" default-expand-all @node-click="handleOrgClick" />
      </div>
      <div class="calendar-panel">
        <div class="panel-title">{{ selectedOrgName || '全部组织' }} {{ month }} 出勤计划</div>
        <div class="calendar-grid">
          <div v-for="item in monthRows" :key="item.date" class="day-card">
            <div class="day-head">
              <div>{{ item.date }}</div>
              <el-tag :type="item.isWork === 1 ? 'success' : 'info'">{{ item.isWork === 1 ? '出勤' : '休息' }}</el-tag>
            </div>
            <el-select v-model="item.dayType" size="small">
              <el-option label="工作日" :value="1" />
              <el-option label="休息日" :value="2" />
              <el-option label="法定假日" :value="3" />
              <el-option label="公司假日" :value="4" />
            </el-select>
            <el-select v-model="item.isWork" size="small">
              <el-option label="需出勤" :value="1" />
              <el-option label="不出勤" :value="0" />
            </el-select>
          </div>
        </div>
      </div>
    </div>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import * as OrgApi from '@/api/system/org'
import { handleTree } from '@/utils/tree'

defineOptions({ name: 'BaseWorkPlan' })
const message = useMessage()
const month = ref(dayjs().format('YYYY-MM'))
const selectedOrgName = ref('')
const selectedOrgId = ref<number>(0)
const orgTree = ref<OrgApi.OrgVO[]>([])
const monthRows = ref<{ date: string; dayType: number; isWork: number }[]>([])

const rebuildMonthRows = () => {
  const start = dayjs(`${month.value}-01`)
  const days = start.daysInMonth()
  monthRows.value = Array.from({ length: days }, (_, index) => {
    const date = start.add(index, 'day')
    const weekend = date.day() === 0 || date.day() === 6
    return { date: date.format('MM-DD ddd'), dayType: weekend ? 2 : 1, isWork: weekend ? 0 : 1 }
  })
}

const handleOrgClick = (row: OrgApi.OrgVO) => { selectedOrgId.value = row.orgId || 0; selectedOrgName.value = row.orgName }
const changeMonth = (step: number) => { month.value = dayjs(`${month.value}-01`).add(step, 'month').format('YYYY-MM') }
const generatePlan = () => { rebuildMonthRows(); message.success(`已为 ${selectedOrgName.value || '全公司'} 生成 ${month.value} 月度计划（mock）`) }

watch(month, rebuildMonthRows)
onMounted(async () => {
  orgTree.value = handleTree(await OrgApi.getSimpleOrgList() as unknown as Tree[], 'orgId', 'parentId', 'children') as unknown as OrgApi.OrgVO[]
  rebuildMonthRows()
})
</script>

<style scoped>
.toolbar { display: flex; gap: 12px; flex-wrap: wrap; }
.page { display: flex; gap: 16px; min-height: 720px; }
.tree-panel { width: 280px; border: 1px solid var(--el-border-color-light); border-radius: 10px; padding: 16px; }
.calendar-panel { flex: 1; border: 1px solid var(--el-border-color-light); border-radius: 10px; padding: 16px; }
.panel-title { font-weight: 600; margin-bottom: 12px; }
.calendar-grid { display: grid; grid-template-columns: repeat(5, minmax(0, 1fr)); gap: 12px; }
.day-card { border: 1px solid var(--el-border-color-light); border-radius: 10px; padding: 12px; display: flex; flex-direction: column; gap: 10px; }
.day-head { display: flex; justify-content: space-between; gap: 8px; align-items: center; }
</style>
