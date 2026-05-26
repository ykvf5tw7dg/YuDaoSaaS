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
        确定（{{ fileList.length }} 个文件）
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
import { importJobsFromExcel } from '@/api/recruit/job_requirement'

const dialogVisible = ref(false)
const loading = ref(false)
const parsing = ref(false)
const fileList = ref<UploadUserFile[]>([])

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
}

const emit = defineEmits(['success'])

// 提交表单
const submitForm = async () => {
  if (!selectedCompanyId.value) {
    ElMessage.warning('请选择雇主')
    return
  }
  if (fileList.value.length === 0) {
    ElMessage.warning('请先选择文件')
    return
  }

  const formData = new FormData()
  formData.append('companyId', String(selectedCompanyId.value))
  for (const file of fileList.value) {
    if (file.raw instanceof Blob) {
      formData.append('files', file.raw, file.name)
    }
  }

  loading.value = true
  parsing.value = true
  parseProgress.total = fileList.value.length
  parseProgress.text = `正在导入...`

  try {
    const response = await importJobsFromExcel(formData)
    const results = response?.data || response || []
    const successCount = results.filter((r: any) => r.success).length
    const failCount = results.filter((r: any) => !r.success).length

    parseProgress.percent = 100
    parseProgress.text = `完成 - 成功: ${successCount}, 失败: ${failCount}`

    if (successCount > 0) {
      ElMessage.success(`成功导入 ${successCount} 个岗位`)
      dialogVisible.value = false
      emit('success')
    }
    if (failCount > 0) {
      const failedNames = results
        .filter((r: any) => !r.success)
        .map((r: any) => r.fileName)
        .join(', ')
      ElMessage.warning(`部分失败: ${failedNames}`)
    }
  } catch (error: any) {
    ElMessage.error('导入失败: ' + (error.message || '未知错误'))
  } finally {
    loading.value = false
    parsing.value = false
  }
}

const open = () => {
  dialogVisible.value = true
  fileList.value = []
  selectedCompanyId.value = undefined
  companyOptions.value = []
  parseProgress.total = 0
  parseProgress.percent = 0
  parseProgress.text = ''
}

defineExpose({ open })
</script>
