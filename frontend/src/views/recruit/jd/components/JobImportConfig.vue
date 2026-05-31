<template>
  <Dialog v-model="dialogVisible" title="配置导入模板" width="700px" :close-on-click-modal="false" @close="handleClose">
    <!-- Step indicator -->
    <div class="config-steps">
      <div
        v-for="(step, idx) in steps"
        :key="idx"
        class="config-step"
        :class="{ active: currentStep === idx, done: currentStep > idx }"
      >
        <span class="step-number">{{ currentStep > idx ? '✓' : idx + 1 }}</span>
        <span class="step-label">{{ step }}</span>
        <span v-if="idx < steps.length - 1" class="step-line"></span>
      </div>
    </div>

    <!-- Step 1: 选择表头行 -->
    <div v-if="currentStep === 0" class="config-step-body">
      <div class="config-step-hint">
        <el-icon><InfoFilled /></el-icon>
        <span>请选择Excel中作为表头的行。系统已自动检测，您也可以手动调整。</span>
      </div>

      <div class="header-row-selector">
        <label class="block text-sm font-medium text-gray-700 mb-2">表头所在行</label>
        <el-select v-model="selectedHeaderRow" class="w-48" @change="onHeaderRowChange">
          <el-option
            v-for="(row, idx) in previewRows"
            :key="idx"
            :label="`第 ${idx + 1} 行：${formatRowPreview(row)}`"
            :value="idx"
          />
        </el-select>
        <span class="ml-2 text-xs text-gray-500">{{ matchCount(selectedHeaderRow) }} 个字段匹配</span>
      </div>

      <!-- Excel preview table -->
      <div class="excel-preview-wrap">
        <table class="excel-preview-table">
          <thead>
            <tr>
              <th class="row-num-col">#</th>
              <th v-for="(_, ci) in maxCols" :key="ci" class="col-header-cell">
                {{ colLabel(ci) }}
              </th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="(row, ri) in previewRows"
              :key="ri"
              :class="{ 'header-row': ri === selectedHeaderRow }"
            >
              <td class="row-num-col" :class="{ 'row-num-highlight': ri === selectedHeaderRow }">
                {{ ri + 1 }}
              </td>
              <td
                v-for="(_, ci) in maxCols"
                :key="ci"
                class="cell-data"
                :class="{
                  'cell-header': ri === selectedHeaderRow,
                  'cell-matched': ri === selectedHeaderRow && isFieldMatched(ri, ci)
                }"
              >
                {{ row[ci] ?? '' }}
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- Step 2: 配置字段映射 -->
    <div v-if="currentStep === 1" class="config-step-body">
      <div class="config-step-hint">
        <el-icon><InfoFilled /></el-icon>
        <span>将Excel列标题映射到系统字段。已自动匹配的字段会高亮显示。</span>
      </div>

      <div class="mapping-list">
        <div
          v-for="field in AVAILABLE_FIELDS"
          :key="field.field"
          class="mapping-item"
          :class="{ required: field.required, matched: !!mapping[field.field] }"
        >
          <div class="mapping-field">
            <span v-if="field.required" class="required-star">*</span>
            <span class="field-label">{{ field.label }}</span>
          </div>
          <div class="mapping-select">
            <el-select
              v-model="mapping[field.field]"
              placeholder="选择Excel列"
              clearable
              class="w-full"
              @change="onMappingChange"
            >
              <el-option
                v-for="header in headerColumns"
                :key="header"
                :label="header"
                :value="header"
              />
              <el-option label="— 不映射 —" value="" />
            </el-select>
            <el-icon v-if="mapping[field.field]" class="mapping-status matched-icon" color="#67c23a">
              <Check />
            </el-icon>
            <el-icon v-else-if="field.required" class="mapping-status missing-icon" color="#f56c6c">
              <WarningFilled />
            </el-icon>
          </div>
        </div>
      </div>
    </div>

    <!-- Step 3: 保存模板 -->
    <div v-if="currentStep === 2" class="config-step-body">
      <div class="config-step-hint">
        <el-icon><InfoFilled /></el-icon>
        <span>保存此配置为模板，下次导入可直接使用。</span>
      </div>

      <div class="template-name-input">
        <label class="block text-sm font-medium text-gray-700 mb-2">模板名称</label>
        <el-input
          v-model="templateName"
          placeholder="如：2026人力规划模板"
          maxlength="30"
          show-word-limit
        />
      </div>

      <!-- Summary -->
      <div class="template-summary">
        <div class="summary-title">配置摘要</div>
        <div class="summary-items">
          <div class="summary-item">
            <span class="summary-key">表头行</span>
            <span class="summary-value">第 {{ selectedHeaderRow + 1 }} 行</span>
          </div>
          <div class="summary-item">
            <span class="summary-key">已映射字段</span>
            <span class="summary-value success">{{ mappedCount }} 个</span>
          </div>
          <div class="summary-item" v-if="unmappedRequired.length > 0">
            <span class="summary-key">未映射必填字段</span>
            <span class="summary-value danger">
              {{ unmappedRequired.map(f => f.label).join('、') }}
            </span>
          </div>
          <div class="summary-item" v-if="unmappedOptional.length > 0">
            <span class="summary-key">未映射可选字段</span>
            <span class="summary-value muted">
              {{ unmappedOptional.map(f => f.label).join('、') }}
            </span>
          </div>
        </div>
      </div>
    </div>

    <!-- Footer buttons -->
    <div class="flex justify-between mt-4 pt-3 border-t border-gray-200">
      <div>
        <el-button v-if="currentStep > 0" @click="prevStep">上一步</el-button>
        <el-button @click="handleClose">取消</el-button>
      </div>
      <div class="flex gap-2">
        <!-- Step 1: 下一步 -->
        <template v-if="currentStep === 0">
          <el-button type="primary" @click="nextStep">下一步</el-button>
        </template>
        <!-- Step 2: 直接解析 / 下一步（保存） -->
        <template v-if="currentStep === 1">
          <el-button @click="parseWithoutSave">直接解析</el-button>
          <el-button type="primary" @click="nextStep" :disabled="mappedCount === 0">
            保存模板 →
          </el-button>
        </template>
        <!-- Step 3: 跳过 / 保存并解析 -->
        <template v-if="currentStep === 2">
          <el-button @click="parseWithoutSave">跳过保存，直接解析</el-button>
          <el-button type="primary" @click="saveAndParse" :disabled="!templateName.trim()">
            保存并解析
          </el-button>
        </template>
      </div>
    </div>
  </Dialog>
</template>

<script lang="ts">
// Regular script block for module-level exports (not allowed in <script setup>)
export interface ImportTemplate {
  id: string
  name: string
  headerRow: number
  mapping: Record<string, string>
  lastUsed: number
}

export const loadTemplates = (): ImportTemplate[] => {
  try {
    return JSON.parse(localStorage.getItem('job_import_templates') || '[]')
  } catch {
    return []
  }
}

export const saveTemplates = (templates: ImportTemplate[]) => {
  localStorage.setItem('job_import_templates', JSON.stringify(templates))
}
</script>

<script lang="ts" setup>
import { ref, reactive, computed, watch } from 'vue'
import { ElMessage, ElIcon } from 'element-plus'
import { InfoFilled, Check, WarningFilled } from '@element-plus/icons-vue'
import { Dialog } from '@/components/Dialog'
import type { ImportTemplate } from './JobImportConfig.vue'

interface FieldDef {
  field: string
  label: string
  required: boolean
}

// ============ Props & Emits ============
const props = defineProps<{
  visible: boolean
  excelRows: any[][]
  fileName: string
}>()

const emit = defineEmits<{
  close: []
  parsed: [template: ImportTemplate, rows: any[]]
}>()

// ============ Available Fields ============
const AVAILABLE_FIELDS: FieldDef[] = [
  { field: 'positionName', label: '职位名称', required: true },
  { field: 'headcount', label: '招聘人数', required: false },
  { field: 'salaryRange', label: '薪资范围', required: false },
  { field: 'priority', label: '优先级', required: false },
  { field: 'positionType', label: '职位类型', required: false },
  { field: 'workTime', label: '上班时间', required: false },
  { field: 'workLocation', label: '工作地点', required: false },
  { field: 'jobHighlights', label: '职位亮点', required: false },
  { field: 'jobDescription', label: '职位描述', required: false },
  { field: 'workExperience', label: '工作年限', required: false },
  { field: 'educationRequirement', label: '学历要求', required: false },
  { field: 'majorRequirement', label: '专业要求', required: false },
  { field: 'jobRequirements', label: '任职要求', required: false },
  { field: 'jobResponsibilities', label: '岗位职责', required: false },
  { field: 'otherRequirements', label: '其他要求', required: false },
]

// ============ Steps ============
const steps = ['选择表头行', '配置字段映射', '保存模板']
const currentStep = ref(0)

// ============ Dialog visible ============
const dialogVisible = ref(false)

watch(
  () => props.visible,
  (val) => {
    dialogVisible.value = val
    if (val) {
      resetState()
    }
  },
  { immediate: true }
)

const handleClose = () => {
  dialogVisible.value = false
  emit('close')
}

// ============ Preview data ============
const previewRows = computed(() => {
  if (!props.excelRows || props.excelRows.length === 0) return []
  return props.excelRows.slice(0, 5)
})

const maxCols = computed(() => {
  let max = 0
  for (const row of previewRows.value) {
    if (row && row.length > max) max = row.length
  }
  return max
})

// ============ Column label helpers ============
const colLabel = (index: number): string => {
  let label = ''
  let num = index
  do {
    label = String.fromCharCode(65 + (num % 26)) + label
    num = Math.floor(num / 26) - 1
  } while (num >= 0)
  return label
}

const formatRowPreview = (row: any[]): string => {
  if (!row) return '(空行)'
  const texts = row
    .slice(0, 3)
    .map((cell: any) => String(cell ?? ''))
    .filter((s: string) => s.trim())
  return texts.length > 0 ? texts.join(' | ') : '(空行)'
}

// ============ Header row auto-detect ============
// Auto-detect: first row with >=2 matching values from AVAILABLE_FIELDS
const detectHeaderRow = (): number => {
  for (let i = 0; i < props.excelRows.length; i++) {
    const row = props.excelRows[i]
    if (!row) continue
    const matchCount = AVAILABLE_FIELDS.filter((field) =>
      row.some((cell: any) => {
        const cellStr = String(cell ?? '').trim()
        return cellStr === field.label || cellStr.includes(field.label) || field.label.includes(cellStr)
      })
    ).length
    if (matchCount >= 2) return i
  }
  return 0
}

const selectedHeaderRow = ref(0)

// ============ Header columns ============
const headerColumns = computed(() => {
  const row = props.excelRows[selectedHeaderRow.value]
  if (!row) return []
  return row
    .map((cell: any) => String(cell ?? '').trim())
    .filter((s: string) => s.length > 0)
})

// ============ Field matching helpers ============
const matchCount = (rowIndex: number): number => {
  const row = props.excelRows[rowIndex]
  if (!row) return 0
  return AVAILABLE_FIELDS.filter((field) =>
    row.some((cell: any) => {
      const cellStr = String(cell ?? '').trim()
      return cellStr === field.label || cellStr.includes(field.label) || field.label.includes(cellStr)
    })
  ).length
}

const isFieldMatched = (rowIndex: number, colIndex: number): boolean => {
  const row = props.excelRows[rowIndex]
  if (!row) return false
  const cellStr = String(row[colIndex] ?? '').trim()
  if (!cellStr) return false
  return AVAILABLE_FIELDS.some(
    (field) => cellStr === field.label || cellStr.includes(field.label) || field.label.includes(cellStr)
  )
}

// ============ Mapping ============
const mapping = reactive<Record<string, string>>({})

const resetMapping = () => {
  for (const field of AVAILABLE_FIELDS) {
    mapping[field.field] = ''
  }
}

// Auto-map: if column header text contains/like field label → pre-select
const autoMap = () => {
  resetMapping()
  const headers = headerColumns.value
  for (const field of AVAILABLE_FIELDS) {
    for (const header of headers) {
      if (header === field.label || header.includes(field.label) || field.label.includes(header)) {
        mapping[field.field] = header
        break
      }
    }
  }
}

const onHeaderRowChange = () => {
  autoMap()
}

const onMappingChange = () => {
  // Reactive — no explicit save needed
}

// ============ Computed mapping stats ============
const mappedCount = computed(() =>
  AVAILABLE_FIELDS.filter((f) => mapping[f.field]).length
)

const unmappedRequired = computed(() =>
  AVAILABLE_FIELDS.filter((f) => f.required && !mapping[f.field])
)

const unmappedOptional = computed(() =>
  AVAILABLE_FIELDS.filter((f) => !f.required && !mapping[f.field])
)

// ============ Template name ============
const templateName = ref('')

// ============ Step navigation ============
const nextStep = () => {
  if (currentStep.value === 0 && previewRows.value.length === 0) {
    ElMessage.warning('暂无可用的预览数据')
    return
  }
  if (currentStep.value === 1 && mappedCount.value === 0) {
    ElMessage.warning('请至少映射一个字段')
    return
  }
  if (currentStep.value < 2) {
    currentStep.value++
  }
}

const prevStep = () => {
  if (currentStep.value > 0) {
    currentStep.value--
  }
}

// ============ Parsing ============
const buildTemplate = (): ImportTemplate => {
  // Only include mapped fields
  const cleanMapping: Record<string, string> = {}
  for (const field of AVAILABLE_FIELDS) {
    if (mapping[field.field]) {
      cleanMapping[field.field] = mapping[field.field]
    }
  }
  return {
    id: 'tpl_' + Date.now(),
    name: templateName.value.trim(),
    headerRow: selectedHeaderRow.value,
    mapping: cleanMapping,
    lastUsed: Date.now(),
  }
}

const parseWithCurrentMapping = (): any[] => {
  const headerRowIndex = selectedHeaderRow.value
  const headerRow = props.excelRows[headerRowIndex]
  if (!headerRow) return []

  // Check if next row is a sub-header (Q1-Q4 patterns) and skip it
  const qPatterns = ['Q1', 'Q2', 'Q3', 'Q4', '3月', '一季度', '二季度', '三季度', '四季度']
  const nextRow = props.excelRows[headerRowIndex + 1]
  const hasSubHeader = nextRow && nextRow.some((cell: any) => {
    const s = String(cell ?? '')
    return qPatterns.some(p => s.includes(p))
  })

  // Build colIndex from mapping (exact header text match)
  const colIndex: Record<string, number> = {}
  headerRow.forEach((cell: any, idx: number) => {
    const cellStr = String(cell ?? '').trim()
    for (const field of AVAILABLE_FIELDS) {
      if (mapping[field.field] && mapping[field.field] === cellStr) {
        colIndex[field.field] = idx
      }
    }
  })

  // Also include sub-header row columns for Q fields
  if (hasSubHeader && nextRow) {
    nextRow.forEach((cell: any, idx: number) => {
      const s = String(cell ?? '').trim()
      if (qPatterns.some(p => s.includes(p))) {
        // Map Q patterns to field names
        const qField = s.includes('3月') || s.includes('Q1') ? 'q1' :
                       s.includes('Q2') ? 'q2' :
                       s.includes('Q3') ? 'q3' :
                       s.includes('Q4') ? 'q4' : null
        if (qField) colIndex[qField] = idx
      }
    })
  }

  // Parse data rows (skip header row + optional sub-header)
  const dataStartIndex = headerRowIndex + 1 + (hasSubHeader ? 1 : 0)
  const rows: any[] = []
  for (let i = dataStartIndex; i < props.excelRows.length; i++) {
    const row = props.excelRows[i]
    if (!row || row.length === 0) continue
    const hasData = row.some(
      (cell: any) => cell !== undefined && cell !== null && String(cell).trim() !== ''
    )
    if (!hasData) continue

    const getCell = (field: string): string => {
      const idx = colIndex[field]
      return idx !== undefined ? String(row[idx] ?? '').trim() : ''
    }

    rows.push({
      fileName: props.fileName,
      fileName_only: props.fileName.replace(/\.(xlsx|xls)$/i, ''),
      rowIndex: i + 1,
      positionName: getCell('positionName'),
      headcount: getCell('headcount'),
      salaryRange: getCell('salaryRange'),
      priority: getCell('priority'),
      positionType: getCell('positionType'),
      workTime: getCell('workTime'),
      workLocation: getCell('workLocation'),
      jobHighlights: getCell('jobHighlights'),
      jobDescription: getCell('jobDescription'),
      workExperience: getCell('workExperience'),
      educationRequirement: getCell('educationRequirement'),
      majorRequirement: getCell('majorRequirement'),
      jobRequirements: getCell('jobRequirements'),
      jobResponsibilities: getCell('jobResponsibilities'),
      otherRequirements: getCell('otherRequirements'),
    })
  }

  return rows
}

const saveAndParse = () => {
  if (!templateName.value.trim()) {
    ElMessage.warning('请输入模板名称')
    return
  }
  const tpl = buildTemplate()
  // Save to localStorage
  saveTemplate(tpl)
  const rows = parseWithCurrentMapping()
  ElMessage.success(`模板 "${tpl.name}" 已保存，解析 ${rows.length} 条记录`)
  dialogVisible.value = false
  emit('parsed', tpl, rows)
}

const parseWithoutSave = () => {
  const tpl = buildTemplate()
  tpl.name = templateName.value.trim() || '未命名模板'
  const rows = parseWithCurrentMapping()
  ElMessage.success(`解析 ${rows.length} 条记录`)
  dialogVisible.value = false
  emit('parsed', tpl, rows)
}

const resetState = () => {
  currentStep.value = 0
  selectedHeaderRow.value = detectHeaderRow()
  resetMapping()
  templateName.value = ''
  // Auto-map after a tick to ensure headerColumns is computed
  setTimeout(() => {
    autoMap()
  }, 0)
}

// Keep saveTemplate helper (uses loadTemplates/saveTemplates from regular script above)
const saveTemplate = (tpl: ImportTemplate) => {
  const templates = loadTemplates()
  templates.push(tpl)
  saveTemplates(templates)
}
</script>

<style lang="scss" scoped>
.config-steps {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 24px;
  padding: 16px 0;
}

.config-step {
  display: flex;
  align-items: center;
  gap: 6px;

  .step-number {
    width: 28px;
    height: 28px;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 13px;
    font-weight: 600;
    background: #e5e7eb;
    color: #9ca3af;
    transition: all 0.3s;
  }

  .step-label {
    font-size: 13px;
    color: #9ca3af;
    transition: all 0.3s;
  }

  .step-line {
    width: 40px;
    height: 2px;
    background: #e5e7eb;
    margin: 0 12px;
    transition: all 0.3s;
  }

  &.active {
    .step-number {
      background: #409eff;
      color: #fff;
    }
    .step-label {
      color: #303133;
      font-weight: 600;
    }
    .step-line {
      background: #409eff;
    }
  }

  &.done {
    .step-number {
      background: #67c23a;
      color: #fff;
    }
    .step-label {
      color: #67c23a;
    }
    .step-line {
      background: #67c23a;
    }
  }
}

.config-step-hint {
  display: flex;
  align-items: center;
  gap: 6px;
  margin-bottom: 16px;
  padding: 8px 12px;
  background: #ecf5ff;
  border-radius: 6px;
  font-size: 13px;
  color: #409eff;
}

.config-step-body {
  min-height: 280px;
}

.header-row-selector {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  gap: 8px;
}

/* Excel preview table */
.excel-preview-wrap {
  overflow-x: auto;
  max-height: 320px;
  overflow-y: auto;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
}

.excel-preview-table {
  width: 100%;
  border-collapse: collapse;
  font-size: 12px;

  th,
  td {
    padding: 6px 10px;
    border: 1px solid #e5e7eb;
    white-space: nowrap;
    max-width: 200px;
    overflow: hidden;
    text-overflow: ellipsis;
  }

  th {
    background: #f5f7fa;
    font-weight: 600;
    color: #606266;
    position: sticky;
    top: 0;
    z-index: 1;
  }

  .row-num-col {
    width: 42px;
    text-align: center;
    background: #f5f7fa;
    color: #909399;
    font-size: 11px;
    position: sticky;
    left: 0;
    z-index: 2;
  }

  .row-num-highlight {
    background: #d9ecff;
    color: #409eff;
    font-weight: 600;
  }

  .header-row {
    background: #ecf5ff !important;
    font-weight: 600;
  }

  .cell-header {
    color: #409eff;
  }

  .cell-matched {
    background: #d9f2e6;
  }

  .cell-data {
    color: #303133;
  }
}

/* Field mapping */
.mapping-list {
  max-height: 400px;
  overflow-y: auto;
}

.mapping-item {
  display: flex;
  align-items: center;
  padding: 6px 8px;
  border-bottom: 1px solid #f0f0f0;
  transition: background 0.2s;

  &:hover {
    background: #fafafa;
  }

  &.required {
    .field-label {
      font-weight: 600;
    }
  }

  &.matched {
    background: #f0f9eb;
  }
}

.mapping-field {
  width: 120px;
  flex-shrink: 0;
  display: flex;
  align-items: center;
  gap: 2px;

  .required-star {
    color: #f56c6c;
    font-weight: bold;
  }

  .field-label {
    font-size: 13px;
    color: #303133;
  }
}

.mapping-select {
  flex: 1;
  display: flex;
  align-items: center;
  gap: 8px;

  .mapping-status {
    font-size: 16px;
    flex-shrink: 0;
  }
}

/* Template summary */
.template-name-input {
  margin-bottom: 20px;
}

.template-summary {
  background: #fafafa;
  border-radius: 8px;
  padding: 16px;

  .summary-title {
    font-size: 14px;
    font-weight: 600;
    color: #303133;
    margin-bottom: 12px;
  }

  .summary-items {
    display: flex;
    flex-direction: column;
    gap: 8px;
  }

  .summary-item {
    display: flex;
    align-items: center;
    gap: 8px;
    font-size: 13px;

    .summary-key {
      color: #909399;
      min-width: 100px;
    }

    .summary-value {
      color: #303133;

      &.success {
        color: #67c23a;
        font-weight: 600;
      }

      &.danger {
        color: #f56c6c;
      }

      &.muted {
        color: #c0c4cc;
      }
    }
  }
}
</style>
