<template>
  <el-dialog
    :model-value="visible"
    width="1200px"
    :close-on-click-modal="false"
    @update:model-value="$emit('close')"
  >
    <template #header>
      <div class="batch-preview-header">
        <h2 class="batch-preview-title">📋 批量导入简历 - 数据确认</h2>
        <div class="parse-summary">
          共解析 <span class="count-success">{{ batchResults.length }}</span> 份简历，
          完整 <span class="count-success">{{ completeCount }}</span> 份 /
          不完整 <span class="count-fail">{{ incompleteCount }}</span> 份
        </div>
      </div>
    </template>

    <!-- 数据表格 -->
    <div class="table-wrap">
      <el-table
        :data="localRows"
        border
        stripe
        style="width: 100%"
        row-class-name="batch-table-row"
      >
        <el-table-column
          type="index"
          label="#"
          width="50"
          align="center"
        />
        <el-table-column
          prop="fileName"
          label="文件名"
          min-width="160"
          show-overflow-tooltip
        >
          <template #default="{ row }">
            <span>{{ row.fileName }}</span>
            <span v-if="!isRowComplete(row)" class="info-tip">需补充</span>
          </template>
        </el-table-column>
        <el-table-column
          label="姓名"
          width="90"
        >
          <template #default="{ row }">
            <span v-if="row.parsedData?.name" :class="{ 'text-missing': !row.parsedData?.name }">
              {{ row.parsedData?.name || '缺失' }}
            </span>
            <span v-else class="text-missing">缺失</span>
          </template>
        </el-table-column>
        <el-table-column
          label="手机号"
          width="130"
        >
          <template #default="{ row }">
            <span :class="{ 'text-missing': !row.parsedData?.phone }">
              {{ row.parsedData?.phone || '缺失' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column
          label="邮箱"
          min-width="140"
        >
          <template #default="{ row }">
            <span :class="{ 'text-missing': !row.parsedData?.email }">
              {{ row.parsedData?.email || '缺失' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column
          label="人才类别"
          width="110"
        >
          <template #default="{ row }">
            <span :class="{ 'text-missing': !row.parsedData?.appliedPosition }">
              {{ row.parsedData?.appliedPosition || '缺失' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column
          label="数据完整性"
          min-width="160"
        >
          <template #default="{ row }">
            <div v-if="isRowComplete(row)" class="completeness-status">
              <span class="status-dot status-dot-ok"></span>
              <el-tag type="success" size="small">完整</el-tag>
            </div>
            <div v-else class="completeness-status">
              <span class="status-dot status-dot-warn"></span>
              <el-tag type="warning" size="small">不完整</el-tag>
              <div class="missing-tags">
                <span
                  v-for="label in getMissingFields(row)"
                  :key="label"
                  class="missing-tag"
                >{{ label }}</span>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column
          label="操作"
          width="130"
          align="center"
          fixed="right"
        >
          <template #default="{ row, $index }">
            <div class="action-buttons">
              <el-button
                type="primary"
                link
                size="small"
                @click="handleEdit(row, $index)"
              >
                <el-icon><Edit /></el-icon> 编辑
              </el-button>
              <el-button
                type="danger"
                link
                size="small"
                @click="handleDelete($index)"
              >
                <el-icon><Delete /></el-icon> 删除
              </el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <template #footer>
      <div class="batch-preview-footer">
        <div class="footer-info">
          共 <strong>{{ batchResults.length }}</strong> 条记录，
          <span class="count-success">完整 {{ completeCount }} 条</span>，
          <span class="count-warn">不完整 {{ incompleteCount }} 条</span>
        </div>
        <div class="footer-actions">
          <el-button @click="handleCancel">返回</el-button>
          <el-button
            type="primary"
            :disabled="!allComplete"
            :loading="saving"
            @click="handleSaveAll"
          >
            💾 一键保存（{{ completeCount }}/{{ batchResults.length }} 条完整）
          </el-button>
        </div>
      </div>
    </template>
  </el-dialog>

  <!-- 编辑单个简历的表单对话框 -->
  <ResumeFormDialog
    v-if="editDialogVisible"
    :visible="editDialogVisible"
    :title="editDialogTitle"
    :parsed-data="editParsedData"
    :selected-job-id="currentEditRow?.jobId"
    :selected-position-name="currentEditRow?.positionName"
    :resume-id="undefined"
    :is-edit="false"
    :local-mode="true"
    @close="handleEditDialogClose"
    @local-saved="handleEditLocalSaved"
  />
</template>

<script setup lang="ts">
import { ref, computed, watch } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Edit, Delete } from '@element-plus/icons-vue'
import ResumeFormDialog from './ResumeFormDialog.vue'
import { checkCompleteness, isComplete } from '@/views/recruit/resume/utils/validation'

interface BatchResult {
  fileName: string
  data: any
  rawData: any
  size?: number
  jobId?: number
  positionName?: string
}

interface LocalRow extends BatchResult {
  parsedData: any
  id: string
}

const props = defineProps<{
  visible: boolean
  batchResults: any[]
}>()

const emit = defineEmits<{
  (e: 'close'): void
  (e: 'saved', items: any[]): void
}>()

const saving = ref(false)

// 本地行数据
const localRows = ref<LocalRow[]>([])

// 当 batchResults 变化时初始化本地行
watch(
  () => props.batchResults,
  (results) => {
    if (results && results.length > 0) {
      localRows.value = results.map((r: any, index: number) => ({
        fileName: r.fileName || '',
        data: r.data?.chinese ? r.data.chinese : (r.data || {}),
        rawData: r.rawData || r.data,
        size: r.size,
        jobId: r.jobId,
        positionName: r.positionName,
        parsedData: r.data?.chinese ? { ...r.data.chinese } : (r.data ? { ...r.data } : {}),
        id: `batch-${index}-${Date.now()}`
      }))
    } else {
      localRows.value = []
    }
  },
  { immediate: true }
)

// 判断某行是否完整
const isRowComplete = (row: LocalRow): boolean => {
  return isComplete(row.parsedData || {})
}

// 获取缺失字段标签
const getMissingFields = (row: LocalRow): string[] => {
  return checkCompleteness(row.parsedData || {})
}

// 计算统计
const completeCount = computed(() => {
  return localRows.value.filter(row => isRowComplete(row)).length
})

const incompleteCount = computed(() => {
  return localRows.value.filter(row => !isRowComplete(row)).length
})

const allComplete = computed(() => {
  return localRows.value.length > 0 && incompleteCount.value === 0
})

// 编辑相关状态
const editDialogVisible = ref(false)
const editDialogTitle = ref('')
const editParsedData = ref<any>(null)
const currentEditRow = ref<LocalRow | null>(null)
const currentEditIndex = ref(-1)

// 打开编辑对话框
const handleEdit = (row: LocalRow, index: number) => {
  currentEditRow.value = row
  currentEditIndex.value = index
  editDialogTitle.value = `编辑简历 - ${row.fileName}`
  editParsedData.value = { ...row.parsedData }
  editDialogVisible.value = true
}

// 编辑对话框关闭
const handleEditDialogClose = () => {
  editDialogVisible.value = false
  editParsedData.value = null
  currentEditRow.value = null
  currentEditIndex.value = -1
}

// 编辑对话框本地保存（不调用后端API，仅更新localRows）
const handleEditLocalSaved = (savedData: any) => {
  if (currentEditIndex.value >= 0 && currentEditIndex.value < localRows.value.length) {
    // 过滤掉内部字段（_jobId, _positionName, _fileName），只保留简历数据
    const { _jobId, _positionName, _fileName, ...cleanData } = savedData || {}
    localRows.value[currentEditIndex.value].parsedData = { ...cleanData }
  }
  editDialogVisible.value = false
  editParsedData.value = null
  currentEditRow.value = null
  currentEditIndex.value = -1
  ElMessage.success('编辑已保存，数据已更新到预览列表')
}

// 删除行
const handleDelete = (index: number) => {
  const row = localRows.value[index]
  if (!row) return

  ElMessageBox.confirm(
    `确定要删除"${row.fileName}"吗？删除后不会提交到系统。`,
    '删除确认',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    localRows.value.splice(index, 1)
    ElMessage.success('已删除')

    // 如果所有行都被删除，关闭对话框
    if (localRows.value.length === 0) {
      emit('close')
    }
  }).catch(() => {
    // 用户取消
  })
}

// 取消/返回
const handleCancel = () => {
  if (localRows.value.length > 0) {
    ElMessageBox.confirm(
      '确定要返回吗？未保存的数据将会丢失。',
      '确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    ).then(() => {
      emit('close')
    }).catch(() => {
      // 用户取消
    })
  } else {
    emit('close')
  }
}

// 一键保存
const handleSaveAll = async () => {
  if (!allComplete.value) return

  saving.value = true
  try {
    const completeItems = localRows.value.map(row => ({
      ...row.parsedData,
      _jobId: row.jobId,
      _positionName: row.positionName,
      _fileName: row.fileName
    }))
    emit('saved', completeItems)
  } catch (error: any) {
    ElMessage.error('保存失败：' + (error.message || '未知错误'))
  } finally {
    saving.value = false
  }
}
</script>

<style scoped>
.batch-preview-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
}

.batch-preview-title {
  font-size: 18px;
  font-weight: 600;
  margin: 0;
}

.parse-summary {
  font-size: 13px;
  color: #909399;
}

.count-success {
  color: #67c23a;
  font-weight: 600;
}

.count-fail {
  color: #f56c6c;
  font-weight: 600;
}

.count-warn {
  color: #e6a23c;
}

.table-wrap {
  padding: 0;
}

:deep(.batch-table-row) td {
  vertical-align: middle;
}

.info-tip {
  font-size: 12px;
  color: #e6a23c;
  margin-left: 6px;
}

.info-tip::before {
  content: '⚠ ';
}

.text-missing {
  color: #f56c6c;
}

.completeness-status {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 4px;
}

.status-dot {
  display: inline-block;
  width: 6px;
  height: 6px;
  border-radius: 50%;
  margin-right: 6px;
}

.status-dot-ok {
  background: #67c23a;
}

.status-dot-warn {
  background: #e6a23c;
}

.missing-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
  margin-top: 4px;
  margin-left: 22px;
}

.missing-tag {
  display: inline-block;
  padding: 1px 6px;
  background: #fef0f0;
  color: #f56c6c;
  border-radius: 3px;
  font-size: 11px;
}

.action-buttons {
  display: flex;
  gap: 4px;
  justify-content: center;
}

.batch-preview-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
}

.footer-info {
  font-size: 13px;
  color: #909399;
}

.footer-info strong {
  color: #303133;
}

.footer-actions {
  display: flex;
  gap: 8px;
}
</style>
