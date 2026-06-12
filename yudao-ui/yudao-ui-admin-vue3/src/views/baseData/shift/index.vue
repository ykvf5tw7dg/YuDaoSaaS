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
          <el-table :data="pagedList" height="100%" class="content-table page-table">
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
                  v-hasPermi="['system:shift:update-status']"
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
          <Pagination :total="tableList.length" v-model:page="pageNo" v-model:limit="pageSize" />
        </div>
      </div>
    </div>
  </ContentWrap>

  <Dialog v-model="dialogVisible" :title="dialogTitle" width="960px" scroll max-height="72vh">
    <el-form :model="formData" label-width="120px">
      <el-row :gutter="16">
        <el-col :span="12">
          <el-form-item label="班次编码">
            <el-input disabled v-model="formData.schcode" />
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
          <el-form-item label="上班最早">
            <el-time-picker v-model="formData.startTime" value-format="HH:mm:ss" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="下班最晚">
            <el-time-picker v-model="formData.endTime" value-format="HH:mm:ss" />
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
            <el-time-picker v-model="row.start" value-format="HH:mm:ss" />
          </template>
        </el-table-column>
        <el-table-column label="结束时间">
          <template #default="{ row }">
            <el-time-picker v-model="row.end" value-format="HH:mm:ss" />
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
      <el-button type="primary" @click="handleSubmit">保存</el-button>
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
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const pageNo = ref(1)
const pageSize = ref(10)

const queryParams = reactive({
  schcode: '',
  shiftName: '',
  shiftType: undefined as number | undefined,
  status: undefined as number | undefined
})

const sourceList = ref<ShiftRow[]>([
  {
    id: 1,
    schcode: 'D1',
    shiftName: '白班 A',
    shiftType: 1,
    status: 1,
    startTime: '08:00:00',
    endTime: '17:30:00',
    attendanceLocation: '股份上饶',
    standardWorkMins: 480,
    forcedOtMins: 60,
    roundMinutes: 10,
    lateGraceMins: 5,
    earlyGraceMins: 5,
    nightAllowance: 0,
    mealRules: [{ start: '12:00:00', end: '13:00:00', minutes: 60 }],
    updateTime: dayjs().format('YYYY-MM-DD HH:mm:ss')
  },
  {
    id: 2,
    schcode: 'N1',
    shiftName: '跨天夜班',
    shiftType: 2,
    status: 1,
    startTime: '20:00:00',
    endTime: '06:00:00',
    attendanceLocation: '苏州协益',
    standardWorkMins: 480,
    forcedOtMins: 120,
    roundMinutes: 15,
    lateGraceMins: 10,
    earlyGraceMins: 10,
    nightAllowance: 50,
    mealRules: [{ start: '00:00:00', end: '00:30:00', minutes: 30 }],
    updateTime: dayjs().format('YYYY-MM-DD HH:mm:ss')
  }
])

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
  startTime: '08:00:00',
  endTime: '17:30:00',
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

const pagedList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)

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

const refreshTable = () => {
  tableList.value = sourceList.value
    .map((item) => ({
      ...item,
      timeRange: `${item.startTime} - ${item.endTime}`
    }))
    .filter(
      (item) =>
        (!queryParams.schcode || item.schcode.includes(queryParams.schcode)) &&
        (!queryParams.shiftName || item.shiftName.includes(queryParams.shiftName)) &&
        (!queryParams.shiftType || item.shiftType === queryParams.shiftType) &&
        (queryParams.status === undefined || item.status === queryParams.status)
    )
  pageNo.value = 1
}

const handleQuery = () => {
  refreshTable()
}

const handleReset = () => {
  queryParams.schcode = ''
  queryParams.shiftName = ''
  queryParams.shiftType = undefined
  queryParams.status = undefined
  refreshTable()
}

const resetForm = () => {
  Object.assign(formData, defaultFormData())
}

const openForm = (type: 'create' | 'update', row?: ShiftRow) => {
  formType.value = type
  dialogTitle.value = type === 'create' ? '新增班次' : '编辑班次'
  resetForm()
  if (row) {
    Object.assign(formData, JSON.parse(JSON.stringify(row)))
  }
  dialogVisible.value = true
}

const handleSubmit = async () => {
  const payload = JSON.parse(JSON.stringify(formData)) as ShiftRow
  payload.updateTime = dayjs().format('YYYY-MM-DD HH:mm:ss')

  if (formType.value === 'create') {
    payload.id = Date.now()
    sourceList.value.unshift(payload)
  } else {
    const index = sourceList.value.findIndex((item) => item.id === payload.id)
    if (index > -1) {
      sourceList.value[index] = payload
    }
  }
  await ShiftApi.createShift({
    "schcode": "222222",
    "shiftName": "白班",
    "workCalcUnit": "H",
    "shiftType": "1",
    "startTime": "2026-06-10 08:00:00",
    "flexibleStart": "2026-06-10 18:00:00",
    "endTime": "2026-06-10 09:00:00",
    "flexibleEnd": "2026-06-10 18:30:00",
    "standardWorkMins": 480,
    "forcedOtMins": 120,
    "isCrossDay": 0,
    "allowEarlyMinutes": 30,
    "mealRulesJson":[{ "MealName": "中餐", "StartTime": "12:00", "EndTime": "13:00","DurationMinutes": 60}, 
{"MealName": "晚餐", "StartTime": "17:00", "EndTime": "17:30", "DurationMinutes": 30}],
    "otStartTime": "18:30:00",
    "welGiftMins": 0,
    "isDeepNight": 0,
    "nightSubsidy": 10.5,
    "mealSubsidyCount": 1.5,
    "ignoreMidPunch": 1,
    "halfDaySplitStart": "12:00:00",
    "halfDaySplitEnd": "18:00:00",
    "roundMinutes": 10,
    "attOrgCode": "hz",
    "sortOrder": 1,
    "remark": "dddddd",
    "createUser":"flb"
});
  dialogVisible.value = false
  refreshTable()
  message.success('班次配置已更新（mock）')
}

const handleDelete = (row: ShiftRow) => {
  message
    .confirm(`确认删除班次“${row.shiftName}”吗？`)
    .then(() => {
      sourceList.value = sourceList.value.filter((item) => item.id !== row.id)
      refreshTable()
      message.success('删除成功（mock）')
    })
    .catch(() => {})
}

const toggleStatus = (row: ShiftRow) => {
  row.status = row.status === 1 ? 0 : 1
  row.updateTime = dayjs().format('YYYY-MM-DD HH:mm:ss')
  refreshTable()
  message.success('状态已切换（mock）')
}

onMounted(() => {
  updatePageHeadStickyOffset()
  window.addEventListener('resize', updatePageHeadStickyOffset)
  refreshTable()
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
