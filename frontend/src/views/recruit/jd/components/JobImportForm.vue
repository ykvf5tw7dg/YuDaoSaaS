<template>
  <Dialog v-model="dialogVisible" title="导入岗位Excel" width="600px">
    <!-- 公司选择 -->
    <div class="mb-4">
      <label class="block text-sm font-medium text-gray-700 mb-1">关联雇主（必选）</label>
      <el-select
        v-model="selectedCompanyId"
        filterable
        remote
        reserve-keyword
        :remote-method="remoteSearchCompany"
        placeholder="请输入公司名称搜索"
        :loading="companyLoading"
        class="w-full"
      >
        <el-option
          v-for="c in companyOptions"
          :key="c.id"
          :label="c.companyName"
          :value="c.id"
        />
      </el-select>
    </div>

    <!-- 文件上传 -->
    <el-upload
      ref="uploadRef"
      :auto-upload="false"
      multiple
      accept=".xlsx,.xls"
      :on-change="handleFileChange"
      :file-list="fileList"
    >
      <el-button type="primary">
        <el-icon><upload-filled /></el-icon>
        选择文件（支持多选）
      </el-button>
      <template #tip>
        <div class="el-upload__tip">
          支持 .xlsx .xls 格式，可一次选择多个文件批量导入。
          <br/>Excel 表头：岗位名称、工作地点、薪酬范围、人数、优先级、工作描述 JD、部门、Q1招聘计划、Q2招聘计划、Q3招聘计划、Q4招聘计划
        </div>
      </template>
    </el-upload>

    <!-- 模板选择（文件选择后显示） -->
    <div v-if="showTemplateSelector" class="mt-4 mb-2">
      <label class="block text-sm font-medium text-gray-700 mb-2">解析模板</label>
      <el-select v-model="selectedTemplateId" class="w-full" @change="onTemplateChange">
        <el-option label="🤖 智能检测（自动匹配表头）" value="auto" />
        <el-option
          v-for="tpl in templates"
          :key="tpl.id"
          :label="tpl.name"
          :value="tpl.id"
        />
        <el-option label="➕ 新建模板..." value="new" />
      </el-select>
      <div
        v-if="selectedTemplateId !== 'auto' && selectedTemplateId !== 'new' && selectedTemplateObj"
        class="mt-1 text-xs text-gray-400"
      >
        第 {{ selectedTemplateObj.headerRow + 1 }} 行 · {{ Object.keys(selectedTemplateObj.mapping).length }} 个字段
      </div>
    </div>

    <!-- 进度条 -->
    <div v-if="parsing" class="mt-3">
      <el-progress :percentage="parseProgress.percent" :text-inside="true" :stroke-width="20">
        <span>{{ parseProgress.text }}</span>
      </el-progress>
    </div>

    <!-- 按钮 -->
    <div class="flex justify-end mt-4">
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button
        type="primary"
        @click="submitForm"
        :loading="loading"
        :disabled="fileList.length === 0 || !selectedCompanyId"
      >
        下一步：预览（{{ fileList.length }} 个文件）
      </el-button>
    </div>
  </Dialog>

  <!-- 模板配置向导 -->
  <JobImportConfig
    :visible="showConfigDialog"
    :excel-rows="configPreviewRows"
    :file-name="previewFileName"
    @close="showConfigDialog = false"
    @parsed="onTemplateParsed"
  />
</template>

<script lang="ts" setup>
import { ref, reactive, computed, watch } from 'vue'
import { UploadFilled } from '@element-plus/icons-vue'
import { ElMessage, ElProgress } from 'element-plus'
import type { UploadFile, UploadUserFile } from 'element-plus/es/components/upload/src/upload'
import { Dialog } from '@/components/Dialog'
import { searchCompany } from '@/api/recruit/company'
import * as XLSX from 'xlsx'
import JobImportConfig from './JobImportConfig.vue'
import { loadTemplates } from './JobImportConfig.vue'

// ============ Template interfaces ============
interface ImportTemplate {
  id: string
  name: string
  headerRow: number
  mapping: Record<string, string>
  lastUsed: number
}

// ============ Template fields for template-based parsing ============
const TEMPLATE_FIELDS = [
  'positionName', 'headcount', 'salaryRange', 'priority', 'positionType',
  'workTime', 'workLocation', 'jobHighlights', 'jobDescription',
  'workExperience', 'educationRequirement', 'majorRequirement',
  'jobRequirements', 'jobResponsibilities', 'otherRequirements',
]

const dialogVisible = ref(false)
const loading = ref(false)
const parsing = ref(false)
const fileList = ref<UploadUserFile[]>([])
const rawFiles = ref<File[]>([])

// Template state
const templates = ref<ImportTemplate[]>([])
const selectedTemplateId = ref<string>('auto')
const showConfigDialog = ref(false)
const configPreviewRows = ref<any[][]>([])
const previewFileName = ref('')

// Computed: show template dropdown when files + company selected
const showTemplateSelector = computed(
  () => fileList.value.length > 0 && !!selectedCompanyId.value
)

// Computed: currently selected template object
const selectedTemplateObj = computed(() => {
  if (selectedTemplateId.value === 'auto' || selectedTemplateId.value === 'new') return null
  return templates.value.find((t) => t.id === selectedTemplateId.value) || null
})

// Watch: reload templates when dialog opens
watch(dialogVisible, (val) => {
  if (val) {
    templates.value = loadTemplates()
    selectedTemplateId.value = 'auto'
  }
})

// 公司选择
const selectedCompanyId = ref<number | undefined>(undefined)
const companyLoading = ref(false)
const companyOptions = ref<{ id: number; companyName: string }[]>([])

// 批量解析进度
const parseProgress = reactive({
  total: 0,
  percent: 0,
  text: ''
})

// 远程搜索公司
const remoteSearchCompany = async (query: string) => {
  if (!query) {
    companyOptions.value = []
    return
  }
  companyLoading.value = true
  try {
    const res = await searchCompany(query)
    companyOptions.value = Array.isArray(res) ? res : (res.list || [])
  } catch (error) {
    console.error('搜索公司失败:', error)
    companyOptions.value = []
  } finally {
    companyLoading.value = false
  }
}

// 处理文件变更
const handleFileChange = (_uploadFile: UploadFile, uploadFiles: UploadUserFile[]) => {
  fileList.value = uploadFiles
  // Pitfall 1: store raw files in separate ref, don't rely on fileList.raw
  rawFiles.value = uploadFiles
    .filter(f => f.raw instanceof Blob)
    .map(f => f.raw as File)
}

const emit = defineEmits(['parsed-batch'])

// ============ Template change handler ============
const onTemplateChange = (value: string) => {
  if (value === 'new') {
    // No-op — actual config dialog is opened on submit
  }
  if (value !== 'auto' && value !== 'new') {
    // Update lastUsed
    const all = loadTemplates()
    const idx = all.findIndex((t) => t.id === value)
    if (idx !== -1) {
      all[idx].lastUsed = Date.now()
      saveAllTemplates(all)
      templates.value = all
    }
  }
  selectedTemplateId.value = value
}

// Lazy helper — replicated inline to avoid circular import complexities
const saveAllTemplates = (all: ImportTemplate[]) => {
  localStorage.setItem('job_import_templates', JSON.stringify(all))
}

// ============ Read first file for preview ============
const readFirstFileForPreview = (file: File): Promise<any[][]> => {
  return new Promise((resolve, reject) => {
    const reader = new FileReader()
    reader.onload = (event) => {
      try {
        const data = new Uint8Array(event.target?.result as ArrayBuffer)
        const workbook = XLSX.read(data, { type: 'array' })
        const firstSheetName = workbook.SheetNames[0]
        const worksheet = workbook.Sheets[firstSheetName]
        const jsonData: any[][] = XLSX.utils.sheet_to_json(worksheet, { header: 1 })
        resolve(jsonData)
      } catch (error) {
        reject(error)
      }
    }
    reader.onerror = () => reject(new Error(`读取文件 \"${file.name}\" 失败`))
    reader.readAsArrayBuffer(file)
  })
}

// ============ Template-based parsing ============
const parseSingleFileWithTemplate = (file: File, template: ImportTemplate): Promise<any[]> => {
  return new Promise((resolve, reject) => {
    const reader = new FileReader()
    reader.onload = (event) => {
      try {
        const data = new Uint8Array(event.target?.result as ArrayBuffer)
        const workbook = XLSX.read(data, { type: 'array' })
        const firstSheetName = workbook.SheetNames[0]
        const worksheet = workbook.Sheets[firstSheetName]
        const jsonData: any[][] = XLSX.utils.sheet_to_json(worksheet, { header: 1 })

        const headerRowIndex = template.headerRow
        const headerRow = jsonData[headerRowIndex]
        if (!headerRow) {
          reject(new Error(`文件 \"${file.name}\" 表头行不存在（第 ${headerRowIndex + 1} 行）`))
          return
        }

        // Check if next row is a sub-header (Q1-Q4 patterns) and skip it
        const qPatterns = ['Q1', 'Q2', 'Q3', 'Q4', '3月', '一季度', '二季度', '三季度', '四季度']
        const nextRow = jsonData[headerRowIndex + 1]
        const hasSubHeader = nextRow && nextRow.some((cell: any) => {
          const s = String(cell ?? '')
          return qPatterns.some(p => s.includes(p))
        })
        const dataStartIndex = headerRowIndex + 1 + (hasSubHeader ? 1 : 0)

        // Build colIndex: header text → column index (exact match)
        const colIndex: Record<string, number> = {}
        headerRow.forEach((cell: any, idx: number) => {
          colIndex[String(cell ?? '').trim()] = idx
        })

        // Also include sub-header row columns for Q fields
        if (hasSubHeader) {
          nextRow.forEach((cell: any, idx: number) => {
            const s = String(cell ?? '').trim()
            if (qPatterns.some(p => s.includes(p))) {
              colIndex[s] = idx
            }
          })
        }

        // Parse data rows
        const rows: any[] = []
        for (let i = dataStartIndex; i < jsonData.length; i++) {
          const row = jsonData[i]
          if (!row || row.length === 0) continue
          const hasData = row.some(
            (cell: any) => cell !== undefined && cell !== null && String(cell).trim() !== ''
          )
          if (!hasData) continue

          const getCell = (field: string): string => {
            const headerText = template.mapping[field]
            if (!headerText) return ''
            const idx = colIndex[headerText]
            return idx !== undefined ? String(row[idx] ?? '').trim() : ''
          }

          const parsedRow: any = {
            fileName: file.name,
            fileName_only: file.name.replace(/\.(xlsx|xls)$/i, ''),
            rowIndex: i + 1,
            companyId: selectedCompanyId.value,
          }
          for (const field of TEMPLATE_FIELDS) {
            parsedRow[field] = getCell(field)
          }
          rows.push(parsedRow)
        }

        resolve(rows)
      } catch (error) {
        reject(error)
      }
    }
    reader.onerror = () => reject(new Error(`读取文件 \"${file.name}\" 失败`))
    reader.readAsArrayBuffer(file)
  })
}

// ============ Template config callback ============
const onTemplateParsed = async (template: ImportTemplate, previewRows: any[]) => {
  showConfigDialog.value = false

  // Save the new template
  const all = loadTemplates()
  all.push(template)
  saveAllTemplates(all)
  templates.value = all
  selectedTemplateId.value = template.id

  // Now parse ALL files with the template
  parsing.value = true
  loading.value = true
  parseProgress.total = rawFiles.value.length

  const allRows: any[] = [...previewRows.map((r) => ({ ...r, companyId: selectedCompanyId.value }))]

  try {
    // Parse remaining files (skip the first one which was already parsed in config)
    for (let i = 1; i < rawFiles.value.length; i++) {
      const file = rawFiles.value[i]
      parseProgress.percent = Math.round(((i + 1) / rawFiles.value.length) * 100)
      parseProgress.text = `正在解析: ${file.name} (${i + 1}/${rawFiles.value.length})`

      try {
        const rows = await parseSingleFileWithTemplate(file, template)
        allRows.push(...rows)
      } catch (err: any) {
        ElMessage.warning(`文件 "${file.name}" 解析失败: ${err.message}`)
      }
    }

    parseProgress.percent = 100
    parseProgress.text = `解析完成，共 ${allRows.length} 条记录`

    if (allRows.length === 0) {
      ElMessage.warning('未解析到有效数据')
      return
    }

    ElMessage.success(`成功解析 ${allRows.length} 条岗位记录（模板: ${template.name}）`)
    dialogVisible.value = false
    emit('parsed-batch', allRows)
  } catch (error: any) {
    ElMessage.error('解析失败: ' + (error.message || '未知错误'))
  } finally {
    loading.value = false
    parsing.value = false
  }
}

// Column pattern configuration for header detection
const COLUMN_PATTERNS: { field: string; keywords: string[] }[] = [
  { field: 'positionName', keywords: ['岗位名称', '职位名称'] },
  { field: 'workLocation', keywords: ['工作地点'] },
  { field: 'salaryRange', keywords: ['薪酬', '薪资'] },
  { field: 'headcount', keywords: ['人数'] },
  { field: 'priority', keywords: ['优先级'] },
  { field: 'jobDescription', keywords: ['工作描述', 'JD'] },
  { field: 'department', keywords: ['部门'] }
]

const Q_PATTERNS: { field: string; keywords: string[] }[] = [
  { field: 'q1', keywords: ['Q1', '3月', '一季度'] },
  { field: 'q2', keywords: ['Q2', '二季度'] },
  { field: 'q3', keywords: ['Q3', '三季度'] },
  { field: 'q4', keywords: ['Q4', '四季度'] }
]

/** Score a row by how many column patterns it matches (for header row detection) */
const matchRowScore = (row: any[]): number => {
  return COLUMN_PATTERNS.filter(pat =>
    row.some((cell: any) => {
      const cellStr = String(cell ?? '')
      return pat.keywords.some(kw => cellStr.includes(kw))
    })
  ).length
}

/** Build colIndex map from a header row */
const buildColIndex = (headerRow: any[]): Record<string, number> => {
  const map: Record<string, number> = {}
  headerRow.forEach((cell: any, idx: number) => {
    const cellStr = String(cell ?? '')
    for (const pat of COLUMN_PATTERNS) {
      if (pat.keywords.some(kw => cellStr.includes(kw))) {
        map[pat.field] = idx
        break
      }
    }
    for (const qp of Q_PATTERNS) {
      if (qp.keywords.some(kw => cellStr.includes(kw))) {
        map[qp.field] = idx
        break
      }
    }
  })
  return map
}

// 解析单个 Excel 文件
const parseSingleFile = (file: File): Promise<any[]> => {
  return new Promise((resolve, reject) => {
    const reader = new FileReader()
    reader.onload = (event) => {
      try {
        const data = new Uint8Array(event.target?.result as ArrayBuffer)
        const workbook = XLSX.read(data, { type: 'array' })
        const firstSheetName = workbook.SheetNames[0]
        const worksheet = workbook.Sheets[firstSheetName]
        const jsonData: any[][] = XLSX.utils.sheet_to_json(worksheet, { header: 1 })

        if (jsonData.length < 2) {
          reject(new Error(`文件 "${file.name}" 没有数据行`))
          return
        }

        // Step 1: Scan for header row (first row with >=2 matching column patterns)
        let headerRowIndex = -1
        for (let i = 0; i < jsonData.length; i++) {
          if (matchRowScore(jsonData[i]) >= 2) {
            headerRowIndex = i
            break
          }
        }
        if (headerRowIndex === -1) {
          reject(new Error(`文件 "${file.name}" 未找到表头行`))
          return
        }

        // Step 2: Build colIndex from header row
        const headerRow = jsonData[headerRowIndex]
        const colIndex = buildColIndex(headerRow)

        // Step 3: Detect Q sub-header row (next row after header, if has Q patterns)
        let hasSubHeaders = false
        const nextRow = headerRowIndex + 1 < jsonData.length ? jsonData[headerRowIndex + 1] : null
        if (nextRow) {
          const hasQPattern = nextRow.some((cell: any) =>
            Q_PATTERNS.some(qp => qp.keywords.some(kw => String(cell ?? '').includes(kw)))
          )
          if (hasQPattern) {
            hasSubHeaders = true
            // Merge Q column mappings from sub-header row
            const qColIndex = buildColIndex(nextRow)
            for (const qp of Q_PATTERNS) {
              if (qColIndex[qp.field] !== undefined) {
                colIndex[qp.field] = qColIndex[qp.field]
              }
            }
          }
        }

        // Step 4: Parse data rows from correct offset
        const dataStartIndex = headerRowIndex + (hasSubHeaders ? 2 : 1)
        const getCell = (field: string): string => {
          const idx = colIndex[field]
          return idx !== undefined ? String(row[idx] ?? '').trim() : ''
        }

        const rows: any[] = []
        for (let i = dataStartIndex; i < jsonData.length; i++) {
          const row = jsonData[i]
          if (!row || row.length === 0) continue
          // Skip completely empty rows
          const hasData = row.some((cell: any) => cell !== undefined && cell !== null && String(cell).trim() !== '')
          if (!hasData) continue

          rows.push({
            fileName: file.name,
            fileName_only: file.name.replace(/\.(xlsx|xls)$/i, ''),
            rowIndex: i + 1,
            positionName: getCell('positionName'),
            workLocation: getCell('workLocation'),
            salaryRange: getCell('salaryRange'),
            headcount: getCell('headcount'),
            priority: getCell('priority'),
            jobDescription: getCell('jobDescription'),
            department: getCell('department'),
            q1: getCell('q1'),
            q2: getCell('q2'),
            q3: getCell('q3'),
            q4: getCell('q4'),
            companyId: selectedCompanyId.value
          })
        }

        resolve(rows)
      } catch (error) {
        reject(error)
      }
    }
    reader.onerror = () => reject(new Error(`读取文件 "${file.name}" 失败`))
    reader.readAsArrayBuffer(file)
  })
}

// 提交表单
const submitForm = async () => {
  if (!selectedCompanyId.value) {
    ElMessage.warning('请选择雇主')
    return
  }
  if (rawFiles.value.length === 0) {
    ElMessage.warning('请先选择文件')
    return
  }

  // Template routing
  if (selectedTemplateId.value === 'auto') {
    // Use existing auto-detect logic
    await parseWithAutoDetect()
  } else if (selectedTemplateId.value === 'new') {
    // Open template config wizard with first file's preview
    if (rawFiles.value.length === 0) {
      ElMessage.warning('请先选择文件')
      return
    }
    loading.value = true
    try {
      const firstFile = rawFiles.value[0]
      const rows = await readFirstFileForPreview(firstFile)
      configPreviewRows.value = rows
      previewFileName.value = firstFile.name
      showConfigDialog.value = true
    } catch (err: any) {
      ElMessage.error('读取文件失败: ' + (err.message || '未知错误'))
    } finally {
      loading.value = false
    }
  } else {
    // Parse with saved template
    const tpl = templates.value.find((t) => t.id === selectedTemplateId.value)
    if (!tpl) {
      ElMessage.warning('未找到所选模板')
      return
    }
    await parseWithTemplate(tpl)
  }
}

// ============ Auto-detect parsing (existing logic) ============
const parseWithAutoDetect = async () => {
  loading.value = true
  parsing.value = true
  parseProgress.total = rawFiles.value.length
  parseProgress.text = `正在解析 Excel 文件...`

  const allRows: any[] = []

  try {
    for (let i = 0; i < rawFiles.value.length; i++) {
      const file = rawFiles.value[i]
      parseProgress.percent = Math.round(((i + 1) / rawFiles.value.length) * 100)
      parseProgress.text = `正在解析: ${file.name} (${i + 1}/${rawFiles.value.length})`

      try {
        const rows = await parseSingleFile(file)
        allRows.push(...rows)
      } catch (err: any) {
        ElMessage.warning(`文件 "${file.name}" 解析失败: ${err.message}`)
      }
    }

    parseProgress.percent = 100
    parseProgress.text = `解析完成，共 ${allRows.length} 条记录`

    if (allRows.length === 0) {
      ElMessage.warning('未解析到有效数据，请检查 Excel 文件格式')
      return
    }

    ElMessage.success(`成功解析 ${allRows.length} 条岗位记录`)
    dialogVisible.value = false
    emit('parsed-batch', allRows)
  } catch (error: any) {
    ElMessage.error('解析失败: ' + (error.message || '未知错误'))
  } finally {
    loading.value = false
    parsing.value = false
  }
}

// ============ Template-based parsing ============
const parseWithTemplate = async (template: ImportTemplate) => {
  loading.value = true
  parsing.value = true
  parseProgress.total = rawFiles.value.length
  parseProgress.text = `使用模板 "${template.name}" 解析中...`

  const allRows: any[] = []

  try {
    for (let i = 0; i < rawFiles.value.length; i++) {
      const file = rawFiles.value[i]
      parseProgress.percent = Math.round(((i + 1) / rawFiles.value.length) * 100)
      parseProgress.text = `正在解析: ${file.name} (${i + 1}/${rawFiles.value.length})`

      try {
        const rows = await parseSingleFileWithTemplate(file, template)
        allRows.push(...rows)
      } catch (err: any) {
        ElMessage.warning(`文件 "${file.name}" 解析失败: ${err.message}`)
      }
    }

    parseProgress.percent = 100
    parseProgress.text = `解析完成，共 ${allRows.length} 条记录`

    if (allRows.length === 0) {
      ElMessage.warning('未解析到有效数据，请检查 Excel 文件格式')
      return
    }

    ElMessage.success(`成功解析 ${allRows.length} 条岗位记录（模板: ${template.name}）`)
    dialogVisible.value = false
    emit('parsed-batch', allRows)
  } catch (error: any) {
    ElMessage.error('解析失败: ' + (error.message || '未知错误'))
  } finally {
    loading.value = false
    parsing.value = false
  }
}

const open = () => {
  dialogVisible.value = true
  fileList.value = []
  rawFiles.value = []
  selectedCompanyId.value = undefined
  companyOptions.value = []
  parseProgress.total = 0
  parseProgress.percent = 0
  parseProgress.text = ''
  selectedTemplateId.value = 'auto'
  showConfigDialog.value = false
  configPreviewRows.value = []
  previewFileName.value = ''
}

defineExpose({ open })
</script>
