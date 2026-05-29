<template>
  <PageShell title="假期类型">
    <template #actions>
      <el-button type="primary" @click="openForm('create')">新增假期类型</el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="84px" class="query-form">
        <el-form-item label="假期名称"><el-input v-model="queryParams.name" clearable class="query-field query-field--md" /></el-form-item>
        <el-form-item label="状态"><el-select v-model="queryParams.status" clearable class="query-field query-field--sm"><el-option label="启用" :value="1" /><el-option label="停用" :value="0" /></el-select></el-form-item>
        <el-form-item><el-button type="primary" @click="refreshTable">查询</el-button><el-button @click="handleReset">重置</el-button></el-form-item>
      </el-form>
    </template>
  </PageShell>
  <ContentWrap>
    <el-table :data="tableList" class="content-table">
      <el-table-column prop="code" label="假期编码" width="140" />
      <el-table-column prop="name" label="假期名称" min-width="180" />
      <el-table-column prop="unit" label="最小单位" width="120" />
      <el-table-column prop="status" label="状态" width="100"><template #default="{ row }"><el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '启用' : '停用' }}</el-tag></template></el-table-column>
      <el-table-column prop="remark" label="说明" min-width="220" />
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button link type="primary" @click="openForm('update', row)">编辑</el-button>
          <el-button link type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </ContentWrap>
  <Dialog v-model="dialogVisible" :title="dialogTitle" width="640px">
    <el-form :model="formData" label-width="100px">
      <el-form-item label="假期编码"><el-input v-model="formData.code" /></el-form-item>
      <el-form-item label="假期名称"><el-input v-model="formData.name" /></el-form-item>
      <el-form-item label="最小单位"><el-select v-model="formData.unit"><el-option label="天" value="天" /><el-option label="小时" value="小时" /></el-select></el-form-item>
      <el-form-item label="状态"><el-switch v-model="formData.status" :active-value="1" :inactive-value="0" /></el-form-item>
      <el-form-item label="说明"><el-input v-model="formData.remark" type="textarea" :rows="3" /></el-form-item>
    </el-form>
    <template #footer><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" @click="handleSubmit">保存</el-button></template>
  </Dialog>
</template>

<script setup lang="ts">
import PageShell from '@/components/PageShell/index.vue'

defineOptions({ name: 'PhamsHolidayType' })

type Row = { id: number; code: string; name: string; unit: string; status: number; remark: string }
const message = useMessage()
const queryParams = reactive({ name: '', status: undefined as number | undefined })
const sourceList = ref<Row[]>([
  { id: 1, code: 'ANNUAL', name: '年假', unit: '天', status: 1, remark: '按司龄自动发放额度' },
  { id: 2, code: 'SICK', name: '病假', unit: '小时', status: 1, remark: '支持半天及小时级别' },
  { id: 3, code: 'PARENT', name: '育儿假', unit: '天', status: 0, remark: '待最新规则上线' }
])
const tableList = ref<Row[]>([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formType = ref<'create' | 'update'>('create')
const formData = reactive<Row>({ id: 0, code: '', name: '', unit: '天', status: 1, remark: '' })

const refreshTable = () => {
  tableList.value = sourceList.value.filter((item) => (!queryParams.name || item.name.includes(queryParams.name)) && (queryParams.status === undefined || item.status === queryParams.status))
}
const handleReset = () => { queryParams.name = ''; queryParams.status = undefined; refreshTable() }
const resetForm = () => Object.assign(formData, { id: 0, code: '', name: '', unit: '天', status: 1, remark: '' })
const openForm = (type: 'create' | 'update', row?: Row) => { formType.value = type; dialogTitle.value = type === 'create' ? '新增假期类型' : '编辑假期类型'; resetForm(); if (row) Object.assign(formData, { ...row }); dialogVisible.value = true }
const handleSubmit = () => {
  const payload = { ...formData }
  if (formType.value === 'create') {
    payload.id = Date.now()
    sourceList.value.unshift(payload)
  } else {
    const index = sourceList.value.findIndex((item) => item.id === payload.id)
    if (index > -1) sourceList.value[index] = payload
  }
  dialogVisible.value = false
  refreshTable()
  message.success('假期类型已保存（mock）')
}
const handleDelete = (row: Row) => {
  message.confirm(`确定删除假期类型“${row.name}”吗？`).then(() => {
    sourceList.value = sourceList.value.filter((item) => item.id !== row.id)
    refreshTable()
    message.success('删除成功（mock）')
  }).catch(() => {})
}

onMounted(() => refreshTable())
</script>

<style scoped>
.query-form { display: flex; align-items: center; gap: 12px; flex-wrap: wrap; }
.query-field--md { width: 220px; }
.query-field--sm { width: 140px; }
.content-table :deep(.el-table__header-wrapper th) { background: #f8fbfe; }
</style>
