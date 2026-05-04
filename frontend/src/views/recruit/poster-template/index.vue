<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  getPosterTemplatePage,
  createPosterTemplate,
  updatePosterTemplate,
  deletePosterTemplate,
  togglePosterTemplateStatus
} from '@/api/recruit/poster-template'
import type { PosterTemplate, PosterTemplatePageReqVO, ElementConfig } from '@/api/recruit/poster-template/types'
import { useRouter } from 'vue-router'

defineOptions({ name: 'PosterTemplate' })

const router = useRouter()

const loading = ref(false)
const list = ref<PosterTemplate[]>([])
const total = ref(0)
const queryParams = reactive<PosterTemplatePageReqVO>({
  pageNo: 1,
  pageSize: 20,
  name: '',
  status: undefined
})

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formData = ref<PosterTemplate>({
  id: undefined,
  templateId: '',
  name: '',
  width: 750,
  height: 1000,
  backgroundType: 'color',
  backgroundValue: '#FFFFFF',
  elementsJson: '[]',
  status: true
})
const formLoading = ref(false)

// 默认元素模板
const defaultElements: ElementConfig[] = [
  { type: 'text', key: 'positionName', x: 50, y: 150, width: 650, height: 50, fontSize: 32, fontColor: '#1A237E', align: 'left', maxWidth: 650, bold: true, placeholder: '职位名称' },
  { type: 'text', key: 'salary', x: 50, y: 220, width: 300, height: 30, fontSize: 26, fontColor: '#E53935', align: 'left', maxWidth: 300, bold: true, placeholder: '薪资范围' },
  { type: 'text', key: 'location', x: 300, y: 220, width: 400, height: 30, fontSize: 18, fontColor: '#424242', align: 'left', maxWidth: 400, placeholder: '工作地点' },
  { type: 'text', key: 'date', x: 50, y: 270, width: 650, height: 30, fontSize: 18, fontColor: '#757575', align: 'left', maxWidth: 650, placeholder: '发布日期', format: 'yyyy-MM-dd' },
  { type: 'qrcode', key: 'wxacode', x: 265, y: 400, width: 220, height: 220 }
]

const getList = async () => {
  loading.value = true
  try {
    const res = await getPosterTemplatePage(queryParams)
    list.value = res.list || []
    total.value = res.total || 0
  } catch (error) {
    console.error('获取模板列表失败:', error)
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

const handleFilter = () => {
  queryParams.pageNo = 1
  getList()
}

const handleReset = () => {
  queryParams.name = ''
  queryParams.status = undefined
  queryParams.pageNo = 1
  getList()
}

const handleCreate = () => {
  dialogTitle.value = '新增海报模板'
  formData.value = {
    id: undefined,
    templateId: '',
    name: '',
    width: 750,
    height: 1000,
    backgroundType: 'color',
    backgroundValue: '#FFFFFF',
    elementsJson: JSON.stringify(defaultElements),
    status: true
  }
  dialogVisible.value = true
}

const handleUpdate = (row: PosterTemplate) => {
  dialogTitle.value = '编辑海报模板'
  formData.value = { ...row }
  dialogVisible.value = true
}

const handleEditElements = (row: PosterTemplate) => {
  // 跳转到可视化编辑器页面
  router.push(`/recruit/poster-template/edit/${row.id}`)
}

const handleDelete = async (row: PosterTemplate) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除模板"${row.name}"吗？`,
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    await deletePosterTemplate(row.id!)
    ElMessage.success('删除成功')
    getList()
  } catch (error: any) {
    if (error !== 'cancel') {
      ElMessage.error(error.message || '删除失败')
    }
  }
}

const handleToggleStatus = async (row: PosterTemplate) => {
  try {
    await togglePosterTemplateStatus(row.id!)
    ElMessage.success(row.status ? '已禁用' : '已启用')
    getList()
  } catch (error: any) {
    ElMessage.error(error.message || '操作失败')
  }
}

const submitForm = async () => {
  if (!formData.value.templateId || formData.value.templateId.trim() === '') {
    ElMessage.warning('请输入模板唯一标识')
    return
  }
  if (!formData.value.name || formData.value.name.trim() === '') {
    ElMessage.warning('请输入模板名称')
    return
  }
  formLoading.value = true
  try {
    if (formData.value.id) {
      await updatePosterTemplate(formData.value)
      ElMessage.success('更新成功')
    } else {
      await createPosterTemplate(formData.value)
      ElMessage.success('创建成功')
    }
    dialogVisible.value = false
    getList()
  } catch (error: any) {
    ElMessage.error(error.message || '操作失败')
  } finally {
    formLoading.value = false
  }
}

onMounted(() => {
  getList()
})
</script>

<template>
  <el-row :gutter="24">
    <el-col :span="24" :xs="24">
      <!-- 搜索 -->
      <ContentWrap>
        <el-form
          class="-mb-15px"
          :model="queryParams"
          ref="queryFormRef"
          :inline="true"
          label-width="68px"
        >
          <el-form-item label="模板名称" prop="name">
            <el-input
              v-model="queryParams.name"
              placeholder="请输入模板名称"
              clearable
              @keyup.enter="handleFilter"
              style="width: 240px"
            />
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-select
              v-model="queryParams.status"
              placeholder="请选择状态"
              clearable
              style="width: 240px"
            >
              <el-option label="全部" :value="undefined" />
              <el-option label="启用" :value="true" />
              <el-option label="禁用" :value="false" />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button @click="handleFilter"><Icon icon="ep:search" />搜索</el-button>
            <el-button @click="handleReset"><Icon icon="ep:refresh" />重置</el-button>
            <el-button
              type="primary"
              plain
              @click="handleCreate"
              v-hasPermi="['recruit:poster-template:create']"
            >
              <Icon icon="ep:plus" /> 新增
            </el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>
      <ContentWrap>
        <el-table v-loading="loading" :data="list">
          <el-table-column label="ID" align="center" prop="id" width="80" />
          <el-table-column label="模板标识" align="center" prop="templateId" min-width="150" />
          <el-table-column label="模板名称" align="center" prop="name" min-width="150" />
          <el-table-column label="尺寸" align="center" min-width="100">
            <template #default="{ row }">
              {{ row.width }} x {{ row.height }}
            </template>
          </el-table-column>
          <el-table-column label="背景类型" align="center" prop="backgroundType" min-width="100">
            <template #default="{ row }">
              <el-tag :type="row.backgroundType === 'color' ? 'info' : 'success'">
                {{ row.backgroundType === 'color' ? '纯色' : '图片' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="状态" align="center" min-width="80">
            <template #default="{ row }">
              <el-switch
                v-model="row.status"
                @change="handleToggleStatus(row)"
                v-hasPermi="['recruit:poster-template:update']"
              />
            </template>
          </el-table-column>
          <el-table-column label="创建时间" align="center" prop="createTime" min-width="180" />
          <el-table-column label="操作" align="center" width="200" fixed="right">
            <template #default="{ row }">
              <el-button
                type="primary"
                link
                @click="handleUpdate(row)"
                v-hasPermi="['recruit:poster-template:update']"
              >
                编辑
              </el-button>
              <el-button
                type="primary"
                link
                @click="handleEditElements(row)"
                v-hasPermi="['recruit:poster-template:update']"
              >
                可视化编辑
              </el-button>
              <el-button
                type="danger"
                link
                @click="handleDelete(row)"
                v-hasPermi="['recruit:poster-template:delete']"
              >
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        <Pagination
          :total="total"
          v-model:page="queryParams.pageNo"
          v-model:limit="queryParams.pageSize"
          @pagination="getList"
        />
      </ContentWrap>
    </el-col>
  </el-row>

  <!-- 新增/编辑模板对话框 -->
  <el-dialog
    v-model="dialogVisible"
    :title="dialogTitle"
    width="600px"
  >
    <el-form :model="formData" label-width="100px">
      <el-form-item label="模板标识" required>
        <el-input
          v-model="formData.templateId"
          placeholder="请输入模板唯一标识（如：job_share_001）"
          maxlength="50"
        />
      </el-form-item>
      <el-form-item label="模板名称" required>
        <el-input
          v-model="formData.name"
          placeholder="请输入模板名称"
          maxlength="100"
        />
      </el-form-item>
      <el-form-item label="画布尺寸">
        <div class="flex items-center gap-2">
          <el-input-number v-model="formData.width" :min="100" :max="2000" />
          <span>x</span>
          <el-input-number v-model="formData.height" :min="100" :max="2000" />
        </div>
      </el-form-item>
      <el-form-item label="背景类型">
        <el-radio-group v-model="formData.backgroundType">
          <el-radio value="color">纯色背景</el-radio>
          <el-radio value="image">图片背景</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="背景值">
        <el-color-picker
          v-if="formData.backgroundType === 'color'"
          v-model="formData.backgroundValue"
        />
        <el-input
          v-else
          v-model="formData.backgroundValue"
          placeholder="请输入背景图片路径或URL"
        />
      </el-form-item>
      <el-form-item label="状态">
        <el-switch v-model="formData.status" />
      </el-form-item>
      <el-form-item label="元素配置">
        <el-input
          v-model="formData.elementsJson"
          type="textarea"
          :rows="6"
          placeholder="元素配置JSON（可在可视化编辑器中编辑）"
        />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="submitForm" :loading="formLoading">确定</el-button>
    </template>
  </el-dialog>
</template>