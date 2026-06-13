<template>
  <PageShell
    title="班次管理"
    :pinned="pageHeadPinned"
    :sticky-offset="pageHeadStickyOffset"
    :query-collapsed="queryCollapsed"
    @update:pinned="pageHeadPinned = $event"
    :pin-enabled="false"
  >
    <template #actions>
      <el-button @click="queryCollapsed = !queryCollapsed">
        <Icon :icon="queryCollapsed ? 'ep:arrow-down-bold' : 'ep:arrow-up-bold'" class="mr-5px" />
        {{ queryCollapsed ? '展开筛选' : '收起筛选' }}
      </el-button>
      <el-button @click="handleQuery">
        <Icon icon="ep:search" class="mr-5px" />
        查询
      </el-button>
      <el-button @click="handleReset">
        <Icon icon="ep:refresh" class="mr-5px" />
        重置
      </el-button>
      <el-button v-hasPermi="['system:shift:create']" type="primary" @click="openForm('create')">
        <Icon icon="ep:plus" class="mr-5px" />
        新增
      </el-button>
    </template>

    <template #query>
      <el-form :model="queryParams" inline label-width="82px" class="query-form">
        <el-form-item label="班次编码">
          <el-input
            v-model="queryParams.schcode"
            class="query-field query-field--sm"
            clearable
            placeholder="请输入班次编码"
          />
        </el-form-item>
        <el-form-item label="班次名称">
          <el-input
            v-model="queryParams.shiftName"
            class="query-field query-field--md"
            clearable
            placeholder="请输入班次名称"
          />
        </el-form-item>
        <el-form-item label="班次类型">
          <el-select
            v-model="queryParams.shiftType"
            class="query-field query-field--sm"
            clearable
            placeholder="请选择班次类型"
          >
            <el-option
              v-for="dict in shiftTypeOptions"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select
            v-model="queryParams.status"
            class="query-field query-field--sm"
            clearable
            placeholder="请选择状态"
          >
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
      </el-form>
    </template>
  </PageShell>

  <ContentWrap>
    <div class="shift-workspace">
      <div class="page-card-panel shift-card-panel">
        <div class="table-toolbar">
          <div class="table-toolbar__left">
            <div class="table-toolbar__title">班次列表</div>
          </div>
        </div>

        <div class="page-table-body shift-table-body">
          <el-table
            v-loading="loading"
            :data="pagedList"
            height="100%"
            class="content-table page-table"
          >
            <el-table-column prop="schcode" label="班次编码" min-width="130" />
            <el-table-column prop="shiftName" label="班次名称" min-width="160" />
            <el-table-column label="班次类型" width="120">
              <template #default="{ row }">
                <dict-tag :type="DICT_TYPE.SHIFT_TYPE" :value="row.shiftType" />
              </template>
            </el-table-column>
            <el-table-column prop="timeRange" label="时段" min-width="180" />
            <el-table-column label="归属地" min-width="120">
              <template #default="{ row }">
                <dict-tag :type="DICT_TYPE.ATTENDANCE_LOCATION" :value="row.attendanceLocation" />
              </template>
            </el-table-column>
            <el-table-column prop="lateGraceMins" label="迟到宽限" width="100" />
            <el-table-column prop="earlyGraceMins" label="早退宽限" width="100" />
            <el-table-column prop="nightAllowance" label="夜班补贴" width="100" />
            <el-table-column prop="roundMinutes" label="取整分钟" width="100" />
            <el-table-column prop="standardWorkMins" label="标准工时" width="110" />
            <el-table-column label="状态" width="100">
              <template #default="{ row }">
                <el-tag :type="row.status === 1 ? 'success' : 'info'">
                  {{ row.status === 1 ? '启用' : '禁用' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="updateTime" label="更新时间" width="180" />
            <el-table-column label="操作" width="180" fixed="right">
              <template #default="{ row }">
                <el-button
                  v-hasPermi="['system:shift:update']"
                  link
                  type="primary"
                  @click="openForm('update', row)"
                >
                  编辑
                </el-button>
                <el-button
                  v-hasPermi="['system:shift:update']"
                  link
                  :type="row.status === 1 ? 'warning' : 'success'"
                  @click="toggleStatus(row)"
                >
                  {{ row.status === 1 ? '禁用' : '启用' }}
                </el-button>
                <el-button
                  v-hasPermi="['system:shift:delete']"
                  link
                  type="danger"
                  @click="handleDelete(row)"
                >
                  删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <div class="pagination-wrap">
          <Pagination :total="total" v-model:page="pageNo" v-model:limit="pageSize" />
        </div>
      </div>
    </div>
  </ContentWrap>

  <Dialog v-model="dialogVisible" :title="dialogTitle" width="960px" scroll max-height="72vh">
    <el-form :model="formData" label-width="120px">
      <el-row :gutter="16">
        <el-col :span="12">
          <el-form-item label="班次编码">
            <el-input v-model="formData.schcode" :disabled="formType === 'update'" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="班次名称">
            <el-input v-model="formData.shiftName" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="班次类型">
            <el-select v-model="formData.shiftType">
              <el-option
                v-for="dict in shiftTypeOptions"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="状态">
            <el-switch v-model="formData.status" :active-value="1" :inactive-value="0" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="上班最早时间">
            <el-time-picker v-model="formData.startTime" format="HH:mm" value-format="HH:mm" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="下班最早时间">
            <el-time-picker v-model="formData.endTime" format="HH:mm" value-format="HH:mm" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="考勤归属地">
            <el-select v-model="formData.attendanceLocation" clearable>
              <el-option
                v-for="dict in attendanceLocationOptions"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="标准工时">
            <el-input-number v-model="formData.standardWorkMins" :min="0" class="!w-full" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="迟到宽限(分)">
            <el-input-number v-model="formData.lateGraceMins" :min="0" class="!w-full" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="早退宽限(分)">
            <el-input-number v-model="formData.earlyGraceMins" :min="0" class="!w-full" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="强制加班">
            <el-input-number v-model="formData.forcedOtMins" :min="0" class="!w-full" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="夜班补贴">
            <el-input-number v-model="formData.nightAllowance" :min="0" class="!w-full" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="取整分钟">
            <el-input-number v-model="formData.roundMinutes" :min="0" class="!w-full" />
          </el-form-item>
        </el-col>
      </el-row>

      <div class="meal-title">用餐规则</div>
      <el-table :data="formData.mealRules" border>
        <el-table-column label="开始时间">
          <template #default="{ row }">
            <el-time-picker
              v-model="row.start"
              format="HH:mm"
              value-format="HH:mm"
              @change="handleMealRuleStartChange(row)"
            />
          </template>
        </el-table-column>
        <el-table-column label="结束时间">
          <template #default="{ row }">
            <el-time-picker
              v-model="row.end"
              format="HH:mm"
              value-format="HH:mm"
              @change="handleMealRuleEndChange(row)"
            />
          </template>
        </el-table-column>
        <el-table-column label="扣除分钟">
          <template #default="{ row }">
            <el-input-number v-model="row.minutes" :min="0" class="!w-full" />
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100">
          <template #default="{ $index }">
            <el-button link type="danger" @click="formData.mealRules.splice($index, 1)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="mt-12px">
        <el-button
          type="primary"
          plain
          @click="formData.mealRules.push({ start: '', end: '', minutes: 30 })"
        >
          新增用餐规则
        </el-button>
      </div>
    </el-form>

    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" :loading="submitLoading" @click="handleSubmit">保存</el-button>
    </template>
  </Dialog>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { DICT_TYPE, getIntDictOptions, getStrDictOptions } from '@/utils/dict'
import * as ShiftApi from '@/api/system/shift'
import '@/views/phams/phams-page.css'

defineOptions({ name: 'BaseShift' })

type MealRule = {
  start: string
  end: string
  minutes: number
}

type ShiftRow = {
  id: number
  schcode: string
  shiftName: string
  shiftType: number
  status: number
  startTime: string
  endTime: string
  attendanceLocation: string
  standardWorkMins: number
  forcedOtMins: number
  roundMinutes: number
  lateGraceMins: number
  earlyGraceMins: number
  nightAllowance: number
  mealRules: MealRule[]
  updateTime: string
  timeRange?: string
}

const message = useMessage()
const loading = ref(false)
const submitLoading = ref(false)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const pageNo = ref(1)
const pageSize = ref(10)
const total = ref(0)

const queryParams = reactive({
  schcode: '',
  shiftName: '',
  shiftType: undefined as number | undefined,
  status: undefined as number | undefined
})

const tableList = ref<ShiftRow[]>([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formType = ref<'create' | 'update'>('create')
const shiftTypeOptions = computed(() => getIntDictOptions(DICT_TYPE.SHIFT_TYPE))
const attendanceLocationOptions = computed(() => getStrDictOptions(DICT_TYPE.ATTENDANCE_LOCATION))

const defaultFormData = (): ShiftRow => ({
  id: 0,
  schcode: '',
  shiftName: '',
  shiftType: 1,
  status: 1,
  startTime: '08:00',
  endTime: '17:30',
  attendanceLocation: '',
  standardWorkMins: 480,
  forcedOtMins: 0,
  roundMinutes: 10,
  lateGraceMins: 0,
  earlyGraceMins: 0,
  nightAllowance: 0,
  mealRules: [],
  updateTime: '',
  timeRange: ''
})

const formData = reactive<ShiftRow>(defaultFormData())
const pagedList = computed(() => tableList.value)

const getCssVarPx = (name: string) => {
  if (typeof window === 'undefined') {
    return 0
  }
  const raw = getComputedStyle(document.documentElement).getPropertyValue(name).trim()
  const parsed = Number.parseFloat(raw.replace('px', ''))
  return Number.isNaN(parsed) ? 0 : parsed
}

const updatePageHeadStickyOffset = () => {
  pageHeadStickyOffset.value =
    getCssVarPx('--top-tool-height') + getCssVarPx('--tags-view-height') + 4
}

const normalizeTimeZero = (value?: string | null) => {
  if (!value) {
    return ''
  }
  if (/^\d{2}:\d{2}$/.test(value)) {
    return value
  }
  const parsed = dayjs(value)
  return parsed.isValid() ? parsed.format('HH:mm:ss') : ''
}

const normalizeTime = (value?: string | null) => {
  if (!value) {
    return ''
  }
  if (/^\d{2}:\d{2}:\d{2}$/.test(value)) {
    return value
  }
  const parsed = dayjs(value)
  return parsed.isValid() ? parsed.format('HH:mm:ss') : ''
}

const combineDateTime = (time?: string) => {
  return time ? `2026-01-01 ${time}` : undefined
}

const parseMealRules = (value?: string) => {
  if (!value) {
    return []
  }
  try {
    const parsed = JSON.parse(value)
    if (!Array.isArray(parsed)) {
      return []
    }
    return parsed.map((item) => ({
      start: normalizeTimeZero(item.StartTime || item.startTime || item.start),
      end: normalizeTimeZero(item.EndTime || item.endTime || item.end),
      minutes: Number(item.DurationMinutes || item.minutes || 0)
    }))
  } catch {
    return []
  }
}

const toMinuteValue = (time?: string) => {
  if (!time) {
    return Number.NaN
  }
  const segments = time.split(':').map((item) => Number(item))
  if (segments.length < 2 || segments.some((item) => Number.isNaN(item))) {
    return Number.NaN
  }
  return segments[0] * 60 + segments[1]
}

const isMealRuleRangeValid = (rule: MealRule) => {
  const startMinutes = toMinuteValue(rule.start)
  const endMinutes = toMinuteValue(rule.end)
  if (Number.isNaN(startMinutes) || Number.isNaN(endMinutes)) {
    return true
  }
  return startMinutes < endMinutes
}

const handleMealRuleStartChange = (rule: MealRule) => {
  if (!rule.start || !rule.end) {
    return
  }
  if (!isMealRuleRangeValid(rule)) {
    rule.end = ''
    message.warning('用餐规则开始时间必须早于结束时间，请重新选择结束时间')
  }
}

const handleMealRuleEndChange = (rule: MealRule) => {
  if (!rule.start || !rule.end) {
    return
  }
  if (!isMealRuleRangeValid(rule)) {
    rule.end = ''
    message.warning('用餐规则结束时间不能早于或等于开始时间')
  }
}

const validateMealRules = () => {
  const invalidRule = formData.mealRules.find((rule) => {
    if (!rule.start && !rule.end) {
      return false
    }
    if (!rule.start || !rule.end) {
      return true
    }
    return !isMealRuleRangeValid(rule)
  })
  if (!invalidRule) {
    return true
  }
  message.warning('请检查用餐规则：开始时间必须小于结束时间，且时间区间不能为空')
  return false
}

const mapShiftToRow = (item: ShiftApi.ShiftSaveReqVO): ShiftRow => {
  const startTime = normalizeTime(item.startTime)
  const endTime = normalizeTime(item.endTime)
  return {
    id: item.shiftId || 0,
    schcode: item.schcode || '',
    shiftName: item.shiftName || '',
    shiftType: Number(item.shiftType || 1),
    status: item.status ?? 1,
    startTime,
    endTime,
    attendanceLocation: item.attOrgCode || '',
    standardWorkMins: item.standardWorkMins || 0,
    forcedOtMins: item.forcedOtMins || 0,
    roundMinutes: item.roundMinutes || 0,
    lateGraceMins: item.allowLateMinutes || 0,
    earlyGraceMins: item.allowEarlyMinutes || 0,
    nightAllowance: Number(item.nightSubsidy || 0),
    mealRules: parseMealRules(item.mealRulesJson),
    updateTime: item.updateTime ? dayjs(item.updateTime).format('YYYY-MM-DD HH:mm:ss') : '',
    timeRange: startTime && endTime ? `${startTime} - ${endTime}` : ''
  }
}

const buildMealRulesJson = (rules: MealRule[]) => {
  return JSON.stringify(
    rules
      .filter((item) => item.start && item.end)
      .map((item, index) => ({
        MealName: `用餐规则${index + 1}`,
        StartTime: item.start,
        EndTime: item.end,
        DurationMinutes: item.minutes || 0
      }))
  )
}

const buildShiftPayload = (row: ShiftRow): ShiftApi.ShiftSaveReqVO => {
  const isCrossDay = row.startTime && row.endTime && row.endTime <= row.startTime ? 1 : 0
  return {
    shiftId: row.id || undefined,
    schcode: row.schcode,
    shiftName: row.shiftName,
    workCalcUnit: 'H',
    shiftType: String(row.shiftType),
    startTime: combineDateTime(row.startTime),
    flexibleStart: combineDateTime(row.startTime),
    endTime: combineDateTime(row.endTime),
    flexibleEnd: combineDateTime(row.endTime),
    standardWorkMins: row.standardWorkMins,
    forcedOtMins: row.forcedOtMins,
    isCrossDay,
    allowEarlyMinutes: row.earlyGraceMins,
    allowLateMinutes: row.lateGraceMins,
    mealRulesJson: buildMealRulesJson(row.mealRules),
    otStartTime: combineDateTime(row.endTime),
    welGiftMins: 0,
    isDeepNight: row.nightAllowance > 0 ? 1 : 0,
    nightSubsidy: row.nightAllowance,
    mealSubsidyCount: row.mealRules.length,
    ignoreMidPunch: 0,
    halfDaySplitStart: combineDateTime(row.startTime),
    halfDaySplitEnd: combineDateTime(row.endTime),
    roundMinutes: row.roundMinutes,
    attOrgCode: row.attendanceLocation || undefined,
    sortOrder: 0,
    remark: '',
    status: row.status
  }
}

const getList = async () => {
  loading.value = true
  try {
    const data = await ShiftApi.getShiftPage({
      ...queryParams,
      pageNo: pageNo.value,
      pageSize: pageSize.value
    })
    tableList.value = (data.list || []).map(mapShiftToRow)
    total.value = data.total || 0
  } finally {
    loading.value = false
  }
}

const handleQuery = () => {
  pageNo.value = 1
  getList()
}

const handleReset = () => {
  queryParams.schcode = ''
  queryParams.shiftName = ''
  queryParams.shiftType = undefined
  queryParams.status = undefined
  pageNo.value = 1
  getList()
}

const resetForm = () => {
  Object.assign(formData, defaultFormData())
}

const openForm = async (type: 'create' | 'update', row?: ShiftRow) => {
  formType.value = type
  dialogTitle.value = type === 'create' ? '新增班次' : '编辑班次'
  resetForm()
  if (type === 'update' && row?.id) {
    const detail = await ShiftApi.getShift(row.id)
    Object.assign(formData, mapShiftToRow(detail))
  }
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (!validateMealRules()) {
    return
  }
  submitLoading.value = true
  try {
    const payload = buildShiftPayload(formData)
    if (formType.value === 'create') {
      await ShiftApi.createShift(payload)
    } else {
      await ShiftApi.updateShift(payload)
    }
    dialogVisible.value = false
    await getList()
    message.success(formType.value === 'create' ? '班次新增成功' : '班次更新成功')
  } finally {
    submitLoading.value = false
  }
}

const handleDelete = (row: ShiftRow) => {
  message
    .confirm(`确认删除班次“${row.shiftName}”吗？`)
    .then(async () => {
      await ShiftApi.deleteShift(row.id)
      await getList()
      message.success('删除成功')
    })
    .catch(() => {})
}

const toggleStatus = async (row: ShiftRow) => {
  const detail = await ShiftApi.getShift(row.id)
  await ShiftApi.updateShift({
    ...detail,
    status: row.status === 1 ? 0 : 1
  })
  await getList()
  message.success('状态已更新')
}

watch([pageNo, pageSize], () => {
  getList()
})

onMounted(() => {
  updatePageHeadStickyOffset()
  window.addEventListener('resize', updatePageHeadStickyOffset)
  getList()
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
  width: 180px;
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

.shift-workspace {
  display: flex;
  min-height: 0;
  max-height: calc(100vh - var(--top-tool-height) - var(--tags-view-height) - 220px);
}

.shift-card-panel {
  width: 100%;
}

.shift-table-body {
  min-height: 0;
  overflow: hidden;
}

.meal-title {
  margin: 16px 0 10px;
  font-weight: 600;
}

@media (max-width: 992px) {
  .shift-workspace {
    max-height: none;
  }

  .shift-table-body {
    max-height: none;
    min-height: 420px;
  }
}
</style>
