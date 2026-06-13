<template>
  <PageShell
    title="出勤日历"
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
      <el-button @click="getList"> <Icon icon="ep:search" class="mr-5px" /> 查询 </el-button>
      <el-button
        type="primary"
        :loading="generateLoading"
        :disabled="syncHolidayLoading || saveLoading"
        @click="handleGenerate"
      >
        生成全年
      </el-button>
      <el-button
        type="warning"
        :loading="syncHolidayLoading"
        :disabled="generateLoading || saveLoading"
        @click="handleSyncHoliday"
      >
        同步法定假日
      </el-button>
      <el-button
        type="success"
        :loading="saveLoading"
        :disabled="generateLoading || syncHolidayLoading"
        @click="handleSave"
      >
        保存修改
      </el-button>
    </template>

    <template #query>
      <el-form :model="queryParams" :inline="true" label-width="82px" class="query-form">
        <el-form-item label="年份">
          <el-select v-model="queryParams.year" class="query-field query-field--sm">
            <el-option
              v-for="year in yearOptions"
              :key="year"
              :label="`${year} 年`"
              :value="year"
            />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button @click="handleResetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </template>
  </PageShell>

  <ContentWrap>
    <div class="calendar-workspace">
      <div class="page-card-panel calendar-card-panel">
        <div class="table-toolbar">
          <div class="table-toolbar__left">
            <div class="table-toolbar__title">日历规则列表</div>
            <el-tooltip
              content="工作日默认计薪，休息日默认不计薪，修改后点击保存统一提交"
              placement="top"
            >
              <el-icon class="hint-icon"><WarningFilled /></el-icon>
            </el-tooltip>
          </div>
        </div>

        <div class="page-table-body calendar-table-body">
          <el-table
            v-loading="loading"
            :data="pagedCalendarList"
            height="100%"
            row-key="workDate"
            class="content-table page-table"
          >
            <el-table-column prop="workDate" label="日期" min-width="180">
              <template #default="{ row }">{{ formatDateLabel(row.workDate) }}</template>
            </el-table-column>
            <el-table-column label="类型" width="160">
              <template #default="{ row }">
                <el-select v-model="row.dayType" @change="markDirty(row)">
                  <el-option
                    v-for="item in dayTypeOptions"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </template>
            </el-table-column>
            <el-table-column label="节日" min-width="180">
              <template #default="{ row }">
                <el-input
                  v-model="row.holidayName"
                  placeholder="请输入节日名称"
                  @input="markDirty(row)"
                />
              </template>
            </el-table-column>
            <el-table-column label="默认班次" min-width="160">
              <template #default="{ row }">
                <el-select
                  v-model="row.shiftId"
                  clearable
                  placeholder="请选择默认班次"
                  @change="markDirty(row)"
                >
                  <el-option
                    v-for="item in shiftOptions"
                    :key="item.shiftId || item.schcode"
                    :label="`${item.schcode}${item.shiftName ? ` - ${item.shiftName}` : ''}`"
                    :value="item.shiftId"
                  />
                </el-select>
              </template>
            </el-table-column>
            <el-table-column label="计薪" width="110" align="center">
              <template #default="{ row }">
                <el-checkbox v-model="row.isPaid" @change="markDirty(row)" />
              </template>
            </el-table-column>
            <el-table-column label="状态" width="130">
              <template #default="{ row }">
                <el-tag :type="getDayTypeTag(row.dayType)">{{
                  getDayTypeLabel(row.dayType)
                }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="未保存" width="100" align="center">
              <template #default="{ row }">
                <el-tag v-if="dirtyMap[row.workDate]" type="warning">已修改</el-tag>
                <span v-else>--</span>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <div class="pagination-wrap">
          <Pagination :total="calendarList.length" v-model:page="pageNo" v-model:limit="pageSize" />
        </div>
      </div>
    </div>
  </ContentWrap>
</template>

<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import 'dayjs/locale/zh-cn'
import * as AttendanceCalendarApi from '@/api/system/attendanceCalendar'
import * as OrgApi from '@/api/system/org'
import * as ShiftApi from '@/api/system/shift'
import PageShell from '@/components/PageShell/index.vue'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import '@/views/phams/phams-page.css'

defineOptions({ name: 'BaseAttendanceCalendar' })

type CalendarViewRow = AttendanceCalendarApi.AttendanceCalendarVO & { _snapshot?: string }

const message = useMessage()
const loading = ref(false)
const generateLoading = ref(false)
const syncHolidayLoading = ref(false)
const saveLoading = ref(false)
const orgOptions = ref<OrgApi.OrgVO[]>([])
const shiftOptions = ref<ShiftApi.ShiftRespVO[]>([])
const calendarList = ref<CalendarViewRow[]>([])
const dirtyMap = reactive<Record<string, boolean>>({})
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const pageNo = ref(1)
const pageSize = ref(20)
const queryParams = reactive({ year: dayjs().year(), orgId: 0 })
const yearOptions = Array.from({ length: 11 }, (_, index) => dayjs().year() + index)
const dayTypeOptions = computed(() => getIntDictOptions(DICT_TYPE.ATTENDANCE_CALENDAR_DAY_TYPE))
const pagedCalendarList = computed(() =>
  calendarList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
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

const getDayTypeLabel = (value: number) =>
  dayTypeOptions.value.find((item) => item.value === value)?.label || '--'

const getDayTypeTag = (value: number) =>
  dayTypeOptions.value.find((item) => item.value === value)?.colorType || 'info'

const formatDateLabel = (value: string) => dayjs(value).locale('zh-cn').format('YYYY年M月D日 dddd')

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

const loadShiftOptions = async () => {
  shiftOptions.value = await ShiftApi.getShiftList()
}

const handleResetQuery = () => {
  queryParams.orgId = 0
  queryParams.year = dayjs().year()
  getList()
}

const getList = async () => {
  loading.value = true
  try {
    const data = await AttendanceCalendarApi.getAttendanceCalendarList({ ...queryParams })
    calendarList.value = data.map((item) => ({ ...item, _snapshot: buildSnapshot(item) }))
    pageNo.value = 1
    Object.keys(dirtyMap).forEach((key) => delete dirtyMap[key])
  } finally {
    loading.value = false
  }
}

const handleGenerate = async () => {
  generateLoading.value = true
  try {
    await AttendanceCalendarApi.generateYearCalendar(queryParams.year, queryParams.orgId)
    message.success('全年日历生成成功')
    await getList()
  } finally {
    generateLoading.value = false
  }
}

const handleSyncHoliday = async () => {
  syncHolidayLoading.value = true
  try {
    await AttendanceCalendarApi.syncLegalHoliday(queryParams.year, queryParams.orgId)
    message.success('法定假日同步成功')
    await getList()
  } finally {
    syncHolidayLoading.value = false
  }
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

watch(
  () => [queryParams.year, queryParams.orgId],
  () => {
    getList()
  }
)

onMounted(async () => {
  updatePageHeadStickyOffset()
  window.addEventListener('resize', updatePageHeadStickyOffset)
  await loadOrgOptions()
  await loadShiftOptions()
  await getList()
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', updatePageHeadStickyOffset)
})
</script>

<style scoped>
.query-form,
.table-toolbar,
.table-toolbar__left {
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

.table-toolbar {
  justify-content: space-between;
  padding: 16px 20px 12px;
  border-bottom: 1px solid #eff3f8;
}

.table-toolbar__title {
  font-size: 16px;
  font-weight: 700;
}

.calendar-workspace {
  display: flex;
  min-height: 0;
  max-height: calc(100vh - var(--top-tool-height) - var(--tags-view-height) - 220px);
}

.calendar-card-panel {
  width: 100%;
}

.hint-icon {
  font-size: 14px;
  color: #9aa9bc;
  cursor: pointer;
}

.calendar-table-body {
  min-height: 0;
  overflow: hidden;
}

.query-slide-enter-active,
.query-slide-leave-active {
  transition: all 0.24s ease;
}

.query-slide-enter-from,
.query-slide-leave-to {
  opacity: 0;
  transform: translateY(-8px);
}

@media (max-width: 992px) {
  .page-head {
    flex-direction: column;
  }

  .page-head__actions {
    width: 100%;
  }

  .calendar-workspace {
    max-height: none;
  }

  .calendar-table-body {
    max-height: none;
    min-height: 420px;
  }
}
</style>
