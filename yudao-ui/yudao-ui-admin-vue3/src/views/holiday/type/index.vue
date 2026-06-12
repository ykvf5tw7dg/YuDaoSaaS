<template>
  <PageShell
    title="假期类型"
    :pinned="pageHeadPinned"
    :sticky-offset="pageHeadStickyOffset"
    :query-collapsed="queryCollapsed"
    @update:pinned="pageHeadPinned = $event"
    ><template #actions
      ><el-button @click="queryCollapsed = !queryCollapsed"
        ><Icon
          :icon="queryCollapsed ? 'ep:arrow-down-bold' : 'ep:arrow-up-bold'"
          class="mr-5px"
        />{{ queryCollapsed ? '展开筛选' : '收起筛选' }}</el-button
      ><el-button @click="refreshTable"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button
      ><el-button @click="handleReset"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button
      ><el-button
        v-hasPermi="['phams:holiday-type:create']"
        type="primary"
        plain
        @click="openForm('create')"
        ><Icon icon="ep:plus" class="mr-5px" /> 新增假期类型</el-button
      ></template
    ><template #query
      ><el-form :inline="true" label-width="84px" class="query-form"
        ><el-form-item label="假期名称"
          ><el-input
            v-model="queryParams.name"
            clearable
            class="query-field--md"
            @keyup.enter="refreshTable" /></el-form-item
        ><el-form-item label="状态"
          ><el-select v-model="queryParams.status" clearable class="query-field--sm"
            ><el-option label="启用" :value="1" /><el-option
              label="停用"
              :value="0" /></el-select></el-form-item></el-form></template></PageShell
  ><ContentWrap
    ><div class="page-card-panel"
      ><div class="table-toolbar"
        ><div class="table-toolbar__left"
          ><div class="table-toolbar__title">假期类型列表</div></div
        ></div
      ><div class="page-table-body"
        ><el-table :data="pagedTableList" class="phams-table page-table" height="100%"
          ><el-table-column prop="code" label="假期编码" width="140" /><el-table-column
            prop="name"
            label="假期名称"
            min-width="180"
          /><el-table-column prop="unit" label="最小单位" width="120" /><el-table-column
            prop="status"
            label="状态"
            width="100"
            ><template #default="{ row }"
              ><el-tag :type="row.status === 1 ? 'success' : 'info'">{{
                row.status === 1 ? '启用' : '停用'
              }}</el-tag></template
            ></el-table-column
          ><el-table-column prop="remark" label="说明" min-width="220" /><el-table-column
            label="操作"
            width="180"
            ><template #default="{ row }"
              ><el-button
                v-hasPermi="['phams:holiday-type:update']"
                link
                type="primary"
                @click="openForm('update', row)"
                >编辑</el-button
              ><el-button
                v-hasPermi="['phams:holiday-type:delete']"
                link
                type="danger"
                @click="handleDelete(row)"
                >删除</el-button
              ></template
            ></el-table-column
          ></el-table
        ></div
      ><div class="pagination-wrap"
        ><Pagination
          :total="tableList.length"
          v-model:page="pageNo"
          v-model:limit="pageSize"
          @pagination="handlePagination" /></div></div></ContentWrap
  ><Dialog v-model="dialogVisible" :title="dialogTitle" width="640px"
    ><el-form :model="formData" label-width="100px"
      ><el-form-item label="假期编码"><el-input v-model="formData.code" /></el-form-item
      ><el-form-item label="假期名称"><el-input v-model="formData.name" /></el-form-item
      ><el-form-item label="最小单位"
        ><el-select v-model="formData.unit"
          ><el-option label="天" value="天" /><el-option
            label="小时"
            value="小时" /></el-select></el-form-item
      ><el-form-item label="状态"
        ><el-switch v-model="formData.status" :active-value="1" :inactive-value="0" /></el-form-item
      ><el-form-item label="说明"
        ><el-input v-model="formData.remark" type="textarea" :rows="3" /></el-form-item></el-form
    ><template #footer
      ><el-button @click="dialogVisible = false">取消</el-button
      ><el-button type="primary" @click="handleSubmit">保存</el-button></template
    ></Dialog
  >
</template>
<script setup lang="ts">
import PageShell from '@/components/PageShell/index.vue'
import '@/views/phams/phams-page.css'
defineOptions({ name: 'PhamsHolidayType' })
type Row = { id: number; code: string; name: string; unit: string; status: number; remark: string }
const message = useMessage()
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const queryParams = reactive({ name: '', status: undefined as number | undefined })
const sourceList = ref<Row[]>([
  { id: 1, code: 'ANNUAL', name: '年假', unit: '天', status: 1, remark: '按司龄自动发放额度' },
  { id: 2, code: 'SICK', name: '病假', unit: '小时', status: 1, remark: '支持半天及小时级别' },
  { id: 3, code: 'PARENT', name: '育儿假', unit: '天', status: 0, remark: '待最新规则上线' }
])
const tableList = ref<Row[]>([])
const pagedTableList = computed(() =>
  tableList.value.slice((pageNo.value - 1) * pageSize.value, pageNo.value * pageSize.value)
)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formType = ref<'create' | 'update'>('create')
const formData = reactive<Row>({ id: 0, code: '', name: '', unit: '天', status: 1, remark: '' })
const refreshTable = () => {
  pageNo.value = 1
  tableList.value = sourceList.value.filter(
    (item) =>
      (!queryParams.name || item.name.includes(queryParams.name)) &&
      (queryParams.status === undefined || item.status === queryParams.status)
  )
}
const handleReset = () => {
  queryParams.name = ''
  queryParams.status = undefined
  refreshTable()
}
const handlePagination = () => undefined
const resetForm = () =>
  Object.assign(formData, { id: 0, code: '', name: '', unit: '天', status: 1, remark: '' })
const openForm = (type: 'create' | 'update', row?: Row) => {
  formType.value = type
  dialogTitle.value = type === 'create' ? '新增假期类型' : '编辑假期类型'
  resetForm()
  if (row) Object.assign(formData, { ...row })
  dialogVisible.value = true
}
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
  message
    .confirm(`确定删除假期类型“${row.name}”吗？`)
    .then(() => {
      sourceList.value = sourceList.value.filter((item) => item.id !== row.id)
      refreshTable()
      message.success('删除成功（mock）')
    })
    .catch(() => undefined)
}
onMounted(() => refreshTable())
</script>
