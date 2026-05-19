<template>
  <ContentWrap>
    <div class="toolbar-header">
      <div>
        <div class="toolbar-title">出勤日历</div>
        <div class="toolbar-subtitle">年度规则 | 工作日 | 法定假日 | 计薪规则</div>
      </div>
      <div class="toolbar-actions">
        <el-select v-model="queryParams.year" class="!w-160px">
          <el-option v-for="year in yearOptions" :key="year" :label="`${year} 年`" :value="year" />
        </el-select>
        <el-select v-model="queryParams.orgId" class="!w-220px">
          <el-option :value="0" label="全公司" />
          <el-option v-for="item in orgOptions" :key="item.orgId" :value="item.orgId" :label="item.orgName" />
        </el-select>
        <el-button type="primary" @click="handleGenerate">生成全年</el-button>
        <el-button type="warning" @click="handleSyncHoliday">同步法定假日</el-button>
        <el-button type="success" :loading="saveLoading" @click="handleSave">保存修改</el-button>
      </div>
    </div>
  </ContentWrap>

  <ContentWrap>
    <el-alert
      title="工作日默认计薪，休息日默认不计薪，法定假日默认计薪。修改后点击保存统一提交。"
      type="info"
      :closable="false"
      class="mb-16px"
    />
    <el-table v-loading="loading" :data="calendarList" height="680" row-key="workDate">
      <el-table-column prop="workDate" label="日期" min-width="180">
        <template #default="{ row }">
          {{ formatDateLabel(row.workDate) }}
        </template>
      </el-table-column>
      <el-table-column label="类型" width="160">
        <template #default="{ row }">
          <el-select v-model="row.dayType" @change="markDirty(row)">
            <el-option v-for="item in dayTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="节日" min-width="180">
        <template #default="{ row }">
          <el-input v-model="row.holidayName" placeholder="请输入节日名称" @input="markDirty(row)" />
        </template>
      </el-table-column>
      <el-table-column label="计薪" width="110" align="center">
        <template #default="{ row }">
          <el-checkbox v-model="row.isPaid" @change="markDirty(row)" />
        </template>
      </el-table-column>
      <el-table-column label="状态" width="130">
        <template #default="{ row }">
          <el-tag :type="getDayTypeTag(row.dayType)">{{ getDayTypeLabel(row.dayType) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="未保存" width="100" align="center">
        <template #default="{ row }">
          <el-tag v-if="dirtyMap[row.workDate]" type="warning">已修改</el-tag>
          <span v-else>--</span>
        </template>
      </el-table-column>
    </el-table>
  </ContentWrap>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import * as AttendanceCalendarApi from '@/api/system/attendanceCalendar'
import * as OrgApi from '@/api/system/org'

defineOptions({ name: 'BaseAttendanceCalendar' })

type CalendarViewRow = AttendanceCalendarApi.AttendanceCalendarVO & { _snapshot?: string }

const message = useMessage()
const loading = ref(false)
const saveLoading = ref(false)
const orgOptions = ref<OrgApi.OrgVO[]>([])
const calendarList = ref<CalendarViewRow[]>([])
const dirtyMap = reactive<Record<string, boolean>>({})

const queryParams = reactive({
  year: dayjs().year(),
  orgId: 0
})

const yearOptions = Array.from({ length: 11 }, (_, index) => dayjs().year() + index)
const dayTypeOptions = [
  { label: '工作日', value: 1 },
  { label: '休息日', value: 2 },
  { label: '法定假日', value: 3 },
  { label: '公司假日', value: 4 },
  { label: '调休日', value: 5 },
  { label: '停产日', value: 6 }
]

const getDayTypeLabel = (value: number) =>
  dayTypeOptions.find((item) => item.value === value)?.label || '--'

const getDayTypeTag = (value: number) => {
  if (value === 1 || value === 5) return 'primary'
  if (value === 3 || value === 4) return 'danger'
  if (value === 6) return 'warning'
  return 'info'
}

const formatDateLabel = (value: string) => `${value} ${dayjs(value).format('dddd')}`

const buildSnapshot = (row: AttendanceCalendarApi.AttendanceCalendarVO) =>
  JSON.stringify({
    dayType: row.dayType,
    holidayName: row.holidayName || '',
    isPaid: row.isPaid,
    shiftId: row.shiftId || null
  })

const markDirty = (row: CalendarViewRow) => {
  dirtyMap[row.workDate] = row._snapshot !== buildSnapshot(row)
}

const loadOrgOptions = async () => {
  orgOptions.value = await OrgApi.getSimpleOrgList()
}

const getList = async () => {
  loading.value = true
  try {
    const data = await AttendanceCalendarApi.getAttendanceCalendarList({ ...queryParams })
    calendarList.value = data.map((item) => ({
      ...item,
      _snapshot: buildSnapshot(item)
    }))
    Object.keys(dirtyMap).forEach((key) => delete dirtyMap[key])
  } finally {
    loading.value = false
  }
}

const handleGenerate = async () => {
  await AttendanceCalendarApi.generateYearCalendar(queryParams.year, queryParams.orgId)
  message.success('全年日历生成成功')
  await getList()
}

const handleSyncHoliday = async () => {
  await AttendanceCalendarApi.syncLegalHoliday(queryParams.year, queryParams.orgId)
  message.success('法定假日同步成功')
  await getList()
}

const handleSave = async () => {
  const changedRows = calendarList.value.filter((item) => dirtyMap[item.workDate])
  if (!changedRows.length) {
    message.warning('当前没有待保存的修改')
    return
  }
  saveLoading.value = true
  try {
    await AttendanceCalendarApi.saveAttendanceCalendarBatch(
      changedRows.map(({ _snapshot, ...item }) => item)
    )
    message.success('保存成功，日历规则已更新')
    await getList()
  } finally {
    saveLoading.value = false
  }
}

watch(() => [queryParams.year, queryParams.orgId], () => {
  getList()
})

onMounted(async () => {
  await loadOrgOptions()
  await getList()
})
</script>

<style scoped>
.toolbar-header {
  display: flex;
  justify-content: space-between;
  gap: 16px;
  align-items: flex-start;
}

.toolbar-title {
  font-size: 18px;
  font-weight: 600;
}

.toolbar-subtitle {
  margin-top: 6px;
  color: var(--el-text-color-secondary);
  font-size: 13px;
}

.toolbar-actions {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
}
</style>
