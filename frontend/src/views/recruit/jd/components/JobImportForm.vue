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
</template>

<script lang="ts" setup>
import { ref, reactive } from 'vue'
import { UploadFilled } from '@element-plus/icons-vue'
import { ElMessage, ElProgress } from 'element-plus'
import type { UploadFile, UploadUserFile } from 'element-plus/es/components/upload/src/upload'
import { Dialog } from '@/components/Dialog'
import { searchCompany } from '@/api/recruit/company'
import * as XLSX from 'xlsx'

const dialogVisible = ref(false)
const loading = ref(false)
const parsing = ref(false)
const fileList = ref<UploadUserFile[]>([])
const rawFiles = ref<File[]>([])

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

        // First row = headers
        const headers = jsonData[0] as string[]
        const rows: any[] = []

        for (let i = 1; i < jsonData.length; i++) {
          const row = jsonData[i]
          if (!row || row.length === 0) continue
          // Skip completely empty rows
          const hasData = row.some((cell: any) => cell !== undefined && cell !== null && String(cell).trim() !== '')
          if (!hasData) continue

          rows.push({
            fileName: file.name,
            fileName_only: file.name.replace(/\.(xlsx|xls)$/i, ''),
            rowIndex: i + 1, // Excel row number (1-indexed, skip header)
            positionName: String(row[0] ?? '').trim(),
            workLocation: String(row[1] ?? '').trim(),
            salaryRange: String(row[2] ?? '').trim(),
            headcount: String(row[3] ?? '').trim(),
            priority: String(row[4] ?? '').trim(),
            jobDescription: String(row[5] ?? '').trim(),
            department: String(row[6] ?? '').trim(),
            q1: String(row[7] ?? '').trim(),
            q2: String(row[8] ?? '').trim(),
            q3: String(row[9] ?? '').trim(),
            q4: String(row[10] ?? '').trim(),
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

const open = () => {
  dialogVisible.value = true
  fileList.value = []
  rawFiles.value = []
  selectedCompanyId.value = undefined
  companyOptions.value = []
  parseProgress.total = 0
  parseProgress.percent = 0
  parseProgress.text = ''
}

defineExpose({ open })
</script>
