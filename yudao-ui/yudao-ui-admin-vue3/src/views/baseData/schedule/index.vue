<template>
  <ContentWrap>
    <div class="toolbar">
      <el-date-picker v-model="month" type="month" value-format="YYYY-MM" />
      <el-button type="primary" @click="message.success(`加载成功，共 ${tableList.length} 名员工（mock）`)">加载排班</el-button>
      <el-button @click="toggleCheckAll(true)">全选</el-button>
      <el-button @click="toggleCheckAll(false)">反选</el-button>
      <el-button type="danger" @click="clearSelectedSchedules">删除排班</el-button>
      <el-button type="warning" @click="message.success('导入排班成功（mock）')">导入排班</el-button>
      <el-button type="success" @click="message.success('所有排班修改已保存（mock）')">保存所有修改</el-button>
    </div>
  </ContentWrap>
  <ContentWrap>
    <div class="page">
      <div class="tree-panel">
        <div class="panel-title">部门结构树</div>
        <el-tree :data="orgTree" node-key="orgId" :props="{ label: 'orgName', children: 'children' }" default-expand-all @node-click="handleOrgClick" />
      </div>
      <div class="table-panel">
        <el-table :data="tableList" height="700">
          <el-table-column width="60">
            <template #default="{ row }"><el-checkbox v-model="row.checked" /></template>
          </el-table-column>
          <el-table-column prop="attendanceNo" label="考勤号" width="120" fixed="left" />
          <el-table-column prop="name" label="员工姓名" width="120" fixed="left" />
          <el-table-column v-for="day in dayColumns" :key="day.value" :label="day.label" min-width="110">
            <template #default="{ row }">
              <el-select v-model="row.scheduleMap[day.value]" size="small">
                <el-option v-for="item in shiftOptions" :key="item" :label="item" :value="item" />
              </el-select>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import * as OrgApi from '@/api/system/org'
import { handleTree } from '@/utils/tree'

defineOptions({ name: 'BaseSchedule' })
const message = useMessage()
const month = ref(dayjs().format('YYYY-MM'))
const orgTree = ref<OrgApi.OrgVO[]>([])
const selectedOrgId = ref<number>()
const shiftOptions = ['D1', 'N1', 'FLEX', 'REST', 'OT']

type ScheduleRow = { id: number; orgId: number; checked: boolean; attendanceNo: string; name: string; scheduleMap: Record<string, string> }

const sourceList = ref<ScheduleRow[]>([
  { id: 1, orgId: 101, checked: false, attendanceNo: '1001', name: '张敏', scheduleMap: {} },
  { id: 2, orgId: 102, checked: false, attendanceNo: '1002', name: '李浩', scheduleMap: {} }
])
const tableList = computed(() => !selectedOrgId.value ? sourceList.value : sourceList.value.filter((item) => item.orgId === selectedOrgId.value))
const dayColumns = computed(() => {
  const start = dayjs(`${month.value}-01`)
  return Array.from({ length: start.daysInMonth() }, (_, index) => {
    const date = start.add(index, 'day')
    return { value: date.format('YYYY-MM-DD'), label: date.format('D') }
  })
})

const initSchedules = () => {
  for (const employee of sourceList.value) {
    for (const day of dayColumns.value) {
      if (!employee.scheduleMap[day.value]) {
        employee.scheduleMap[day.value] = 'D1'
      }
    }
  }
}

const handleOrgClick = (row: OrgApi.OrgVO) => { selectedOrgId.value = row.orgId }
const toggleCheckAll = (checked: boolean) => { tableList.value.forEach((item) => { item.checked = checked ? true : !item.checked }) }
const clearSelectedSchedules = () => {
  tableList.value.filter((item) => item.checked).forEach((item) => {
    for (const day of Object.keys(item.scheduleMap)) item.scheduleMap[day] = ''
  })
  message.success('已清空所选员工当月排班（mock）')
}

watch(month, initSchedules)
onMounted(async () => {
  orgTree.value = handleTree(await OrgApi.getSimpleOrgList() as unknown as Tree[], 'orgId', 'parentId', 'children') as unknown as OrgApi.OrgVO[]
  initSchedules()
})
</script>

<style scoped>
.toolbar { display: flex; gap: 12px; flex-wrap: wrap; }
.page { display: flex; gap: 16px; min-height: 720px; }
.tree-panel { width: 280px; border: 1px solid var(--el-border-color-light); border-radius: 10px; padding: 16px; }
.table-panel { flex: 1; border: 1px solid var(--el-border-color-light); border-radius: 10px; padding: 16px; min-width: 0; }
.panel-title { font-weight: 600; margin-bottom: 12px; }
</style>
