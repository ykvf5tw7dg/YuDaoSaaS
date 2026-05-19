<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { formatDate } from '@/utils/formatTime'
import { getStrDictOptions, getDictLabel, DICT_TYPE } from '@/utils/dict'
import {
  getMatchTemplatePage,
  deleteMatchTemplate,
  setDefaultTemplate,
  copyMatchTemplate
} from '@/api/recruit/matchTemplate'
import type { MatchTemplateVO, MatchTemplatePageReqVO } from '@/api/recruit/matchTemplate/types'
import MatchTemplateForm from './MatchTemplateForm.vue'

defineOptions({ name: 'MatchTemplate' })

// 列表数据
const loading = ref(false)
const list = ref<MatchTemplateVO[]>([])
const total = ref(0)

// 查询参数（使用后端字段名）
const queryParams = reactive<MatchTemplatePageReqVO>({
  pageNo: 1,
  pageSize: 20,
  templateName: '',
  categoryTag: ''
})

// 表单对话框
const formVisible = ref(false)
const currentTemplateId = ref<number | undefined>()

// 分类选项
const categoryOptions = computed(() => getStrDictOptions(DICT_TYPE.RECRUIT_JOBSEEKER_TYPE))

// 获取分类名称
const getCategoryName = (categoryTag: string) => {
  return getDictLabel(DICT_TYPE.RECRUIT_JOBSEEKER_TYPE, categoryTag) || categoryTag
}

// 获取列表
const getList = async () => {
  loading.value = true
  try {
    const res = await getMatchTemplatePage(queryParams)
    list.value = res.list || []
    total.value = res.total || 0
  } catch (error) {
    console.error('获取模板列表失败:', error)
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

// 搜索
const handleFilter = () => {
  queryParams.pageNo = 1
  getList()
}

// 重置
const handleReset = () => {
  queryParams.templateName = ''
  queryParams.categoryTag = ''
  queryParams.pageNo = 1
  getList()
}

// 新建
const handleCreate = () => {
  currentTemplateId.value = undefined
  formVisible.value = true
}

// 编辑
const handleUpdate = (row: MatchTemplateVO) => {
  currentTemplateId.value = row.id
  formVisible.value = true
}

// 删除
const handleDelete = async (row: MatchTemplateVO) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除模板"${row.templateName}"吗？`,
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    await deleteMatchTemplate(row.id!)
    ElMessage.success('删除成功')
    getList()
  } catch (error: any) {
    if (error !== 'cancel') {
      ElMessage.error(error.message || '删除失败')
    }
  }
}

// 设置默认
const handleSetDefault = async (row: MatchTemplateVO) => {
  try {
    await ElMessageBox.confirm(
      `确定将"${row.templateName}"设为该分类的默认模板吗？`,
      '设置默认',
      { type: 'info' }
    )
    await setDefaultTemplate(row.id!)
    ElMessage.success('设置成功')
    getList()
  } catch (error: any) {
    if (error !== 'cancel') {
      ElMessage.error(error.message || '设置失败')
    }
  }
}

// 复制模板
const handleCopy = async (row: MatchTemplateVO) => {
  try {
    await ElMessageBox.confirm(
      `确定复制模板"${row.templateName}"吗？`,
      '复制模板',
      { type: 'info' }
    )
    await copyMatchTemplate(row.id!)
    ElMessage.success('复制成功')
    getList()
  } catch (error: any) {
    if (error !== 'cancel') {
      ElMessage.error(error.message || '复制失败')
    }
  }
}

// 表单提交成功
const handleFormSuccess = () => {
  getList()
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
          <el-form-item label="模板名称" prop="templateName">
            <el-input
              v-model="queryParams.templateName"
              placeholder="请输入模板名称"
              clearable
              @keyup.enter="handleFilter"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="分类标签" prop="categoryTag">
            <el-select
              v-model="queryParams.categoryTag"
              placeholder="请选择分类"
              clearable
              class="!w-240px"
            >
              <el-option
                v-for="dict in categoryOptions"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button @click="handleFilter">
              <Icon icon="ep:search" /> 搜索
            </el-button>
            <el-button @click="handleReset">
              <Icon icon="ep:refresh" /> 重置
            </el-button>
            <el-button
              type="primary"
              plain
              @click="handleCreate"
              v-hasPermi="['recruit:match-template:create']"
            >
              <Icon icon="ep:plus" /> 新增
            </el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>

      <!-- 列表 -->
      <ContentWrap>
        <el-table v-loading="loading" :data="list">
          <el-table-column label="ID" align="center" prop="id" width="80" />
          <el-table-column label="模板名称" align="center" prop="templateName" min-width="150">
            <template #default="{ row }">
              <span>{{ row.templateName }}</span>
              <el-tag v-if="row.isDefault" type="success" size="small" class="ml-2">
                默认
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="分类标签" align="center" prop="categoryTag" min-width="120">
            <template #default="{ row }">
              <el-tag type="info">
                {{ getCategoryName(row.categoryTag) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="描述" align="center" prop="description" min-width="200" show-overflow-tooltip>
            <template #default="{ row }">
              {{ row.description || '-' }}
            </template>
          </el-table-column>
          <el-table-column label="创建时间" align="center" prop="createTime" min-width="160">
            <template #default="{ row }">
              {{ row.createTime ? formatDate(new Date(row.createTime), 'YYYY-MM-DD HH:mm') : '-' }}
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" width="200" fixed="right">
            <template #default="{ row }">
              <el-button
                type="primary"
                link
                @click="handleUpdate(row)"
                v-hasPermi="['recruit:match-template:update']"
              >
                编辑
              </el-button>
              <el-button
                type="primary"
                link
                @click="handleCopy(row)"
                v-hasPermi="['recruit:match-template:create']"
              >
                复制
              </el-button>
              <el-button
                v-if="!row.isDefault"
                type="success"
                link
                @click="handleSetDefault(row)"
                v-hasPermi="['recruit:match-template:update']"
              >
                设默认
              </el-button>
              <el-button
                type="danger"
                link
                @click="handleDelete(row)"
                v-hasPermi="['recruit:match-template:delete']"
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

  <!-- 表单对话框 -->
  <MatchTemplateForm
    v-model="formVisible"
    :template-id="currentTemplateId"
    @success="handleFormSuccess"
  />
</template>

<style scoped>
.ml-2 {
  margin-left: 8px;
}
</style>