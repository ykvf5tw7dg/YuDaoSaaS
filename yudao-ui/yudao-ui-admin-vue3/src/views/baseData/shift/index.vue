<template>
  <ContentWrap>
    <el-form :model="queryParams" inline label-width="82px">
      <el-form-item label="班次编码">
        <el-input v-model="queryParams.schcode" class="!w-180px" clearable placeholder="请输入班次编码" />
      </el-form-item>
      <el-form-item label="班次名称">
        <el-input v-model="queryParams.shiftName" class="!w-200px" clearable placeholder="请输入班次名称" />
      </el-form-item>
      <el-form-item label="班次类型">
        <el-select v-model="queryParams.shiftType" class="!w-160px" clearable placeholder="请选择班次类型">
          <el-option label="固定班次" :value="1" />
          <el-option label="时段浮动" :value="2" />
          <el-option label="完全浮动" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="queryParams.status" class="!w-140px" clearable placeholder="请选择状态">
          <el-option label="启用" :value="1" />
          <el-option label="禁用" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 查询</el-button>
        <el-button @click="handleReset"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button type="primary" @click="openForm('create')"><Icon icon="ep:plus" class="mr-5px" /> 新增</el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <ContentWrap>
    <el-table :data="tableList" height="680">
      <el-table-column prop="schcode" label="班次编码" min-width="130" />
      <el-table-column prop="shiftName" label="班次名称" min-width="160" />
      <el-table-column label="班次类型" width="120">
        <template #default="{ row }">{{ getShiftTypeLabel(row.shiftType) }}</template>
      </el-table-column>
      <el-table-column prop="timeRange" label="时段" min-width="180" />
      <el-table-column prop="attendanceLocation" label="归属地" min-width="120" />
      <el-table-column prop="roundMinutes" label="取整分钟" width="100" />
      <el-table-column prop="standardWorkMins" label="标准工时" width="110" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '启用' : '禁用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="updateTime" label="更新时间" width="180" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openForm('update', row)">编辑</el-button>
          <el-button link :type="row.status === 1 ? 'warning' : 'success'" @click="toggleStatus(row)">
            {{ row.status === 1 ? '禁用' : '启用' }}
          </el-button>
          <el-button link type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </ContentWrap>

  <Dialog v-model="dialogVisible" :title="dialogTitle" width="900px">
    <el-form :model="formData" label-width="120px">
      <el-row :gutter="16">
        <el-col :span="12"><el-form-item label="班次编码"><el-input v-model="formData.schcode" /></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="班次名称"><el-input v-model="formData.shiftName" /></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="班次类型"><el-select v-model="formData.shiftType"><el-option label="固定班次" :value="1" /><el-option label="时段浮动" :value="2" /><el-option label="完全浮动" :value="3" /></el-select></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="状态"><el-switch v-model="formData.status" :active-value="1" :inactive-value="0" /></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="上班最早"><el-time-picker v-model="formData.startTime" value-format="HH:mm:ss" /></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="下班最晚"><el-time-picker v-model="formData.endTime" value-format="HH:mm:ss" /></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="考勤归属地"><el-input v-model="formData.attendanceLocation" /></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="标准工时"><el-input-number v-model="formData.standardWorkMins" :min="0" class="!w-full" /></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="强制加班"><el-input-number v-model="formData.forcedOtMins" :min="0" class="!w-full" /></el-form-item></el-col>
        <el-col :span="12"><el-form-item label="取整分钟"><el-input-number v-model="formData.roundMinutes" :min="0" class="!w-full" /></el-form-item></el-col>
      </el-row>
      <div class="meal-title">用餐规则</div>
      <el-table :data="formData.mealRules" border>
        <el-table-column label="开始时间">
          <template #default="{ row }"><el-time-picker v-model="row.start" value-format="HH:mm:ss" /></template>
        </el-table-column>
        <el-table-column label="结束时间">
          <template #default="{ row }"><el-time-picker v-model="row.end" value-format="HH:mm:ss" /></template>
        </el-table-column>
        <el-table-column label="扣除分钟">
          <template #default="{ row }"><el-input-number v-model="row.minutes" :min="0" class="!w-full" /></template>
        </el-table-column>
        <el-table-column label="操作" width="100">
          <template #default="{ $index }">
            <el-button link type="danger" @click="formData.mealRules.splice($index, 1)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="mt-12px">
        <el-button type="primary" plain @click="formData.mealRules.push({ start: '', end: '', minutes: 30 })">新增用餐规则</el-button>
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

defineOptions({ name: 'BaseShift' })
const message = useMessage()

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
  mealRules: { start: string; end: string; minutes: number }[]
  updateTime: string
  timeRange?: string
}

const queryParams = reactive({ schcode: '', shiftName: '', shiftType: undefined as number | undefined, status: undefined as number | undefined })
const sourceList = ref<ShiftRow[]>([
  { id: 1, schcode: 'D1', shiftName: '白班 A', shiftType: 1, status: 1, startTime: '08:00:00', endTime: '17:30:00', attendanceLocation: '股份上饶', standardWorkMins: 480, forcedOtMins: 60, roundMinutes: 10, mealRules: [{ start: '12:00:00', end: '13:00:00', minutes: 60 }], updateTime: dayjs().format('YYYY-MM-DD HH:mm:ss') },
  { id: 2, schcode: 'N1', shiftName: '跨天夜班', shiftType: 2, status: 1, startTime: '20:00:00', endTime: '06:00:00', attendanceLocation: '苏州协益', standardWorkMins: 480, forcedOtMins: 120, roundMinutes: 15, mealRules: [{ start: '00:00:00', end: '00:30:00', minutes: 30 }], updateTime: dayjs().format('YYYY-MM-DD HH:mm:ss') }
])
const tableList = ref<ShiftRow[]>([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formType = ref<'create' | 'update'>('create')
const formData = reactive<ShiftRow>({ id: 0, schcode: '', shiftName: '', shiftType: 1, status: 1, startTime: '08:00:00', endTime: '17:30:00', attendanceLocation: '', standardWorkMins: 480, forcedOtMins: 0, roundMinutes: 10, mealRules: [], updateTime: '', timeRange: '' })

const refreshTable = () => {
  tableList.value = sourceList.value
    .map((item) => ({ ...item, timeRange: `${item.startTime} - ${item.endTime}` }))
    .filter((item) =>
      (!queryParams.schcode || item.schcode.includes(queryParams.schcode)) &&
      (!queryParams.shiftName || item.shiftName.includes(queryParams.shiftName)) &&
      (!queryParams.shiftType || item.shiftType === queryParams.shiftType) &&
      (queryParams.status === undefined || item.status === queryParams.status)
    )
}

const getShiftTypeLabel = (value: number) => ({ 1: '固定班次', 2: '时段浮动', 3: '完全浮动' }[value] || '--')
const handleQuery = () => refreshTable()
const handleReset = () => { queryParams.schcode = ''; queryParams.shiftName = ''; queryParams.shiftType = undefined; queryParams.status = undefined; refreshTable() }
const resetForm = () => Object.assign(formData, { id: 0, schcode: '', shiftName: '', shiftType: 1, status: 1, startTime: '08:00:00', endTime: '17:30:00', attendanceLocation: '', standardWorkMins: 480, forcedOtMins: 0, roundMinutes: 10, mealRules: [], updateTime: '', timeRange: '' })
const openForm = (type: 'create' | 'update', row?: ShiftRow) => { formType.value = type; dialogTitle.value = type === 'create' ? '新增班次' : '编辑班次'; resetForm(); if (row) Object.assign(formData, JSON.parse(JSON.stringify(row))); dialogVisible.value = true }
const handleSubmit = () => { const payload = JSON.parse(JSON.stringify(formData)) as ShiftRow; payload.updateTime = dayjs().format('YYYY-MM-DD HH:mm:ss'); if (formType.value === 'create') { payload.id = Date.now(); sourceList.value.unshift(payload) } else { const index = sourceList.value.findIndex((item) => item.id === payload.id); if (index > -1) sourceList.value[index] = payload } dialogVisible.value = false; refreshTable(); message.success('班次配置已更新（mock）') }
const handleDelete = (row: ShiftRow) => { message.confirm(`确认删除班次“${row.shiftName}”吗？`).then(() => { sourceList.value = sourceList.value.filter((item) => item.id !== row.id); refreshTable(); message.success('删除成功（mock）') }).catch(() => {}) }
const toggleStatus = (row: ShiftRow) => { row.status = row.status === 1 ? 0 : 1; row.updateTime = dayjs().format('YYYY-MM-DD HH:mm:ss'); refreshTable(); message.success('状态已切换（mock）') }

onMounted(() => refreshTable())
</script>

<style scoped>
.meal-title { margin: 16px 0 10px; font-weight: 600; }
</style>
