<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { formatDate } from '@/utils/formatTime'
import { getJobTagPage, createJobTag, updateJobTag, deleteJobTag } from '@/api/recruit/job-tag'
import type { JobTag, JobTagPageReqVO } from '@/api/recruit/job-tag/types'

defineOptions({ name: 'JobTag' })

const loading = ref(false)
const list = ref<JobTag[]>([])
const total = ref(0)
const queryParams = reactive<JobTagPageReqVO>({
  pageNo: 1,
  pageSize: 20,
  name: '',
  tagType: ''
})

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formData = ref<JobTag>({
  id: undefined,
  name: '',
  color: '#409EFF',
  tagType: '',
  weight: undefined
})
const formLoading = ref(false)

// 预设颜色选项
const colorOptions = [
  { label: '红色', value: '#F56C6C' },
  { label: '橙色', value: '#E6A23C' },
  { label: '绿色', value: '#67C23A' },
  { label: '蓝色', value: '#409EFF' },
  { label: '紫色', value: '#A855F7' },
  { label: '灰色', value: '#909399' }
]

// 标签类型选项
const tagTypeOptions = [
  { label: '筛选标签', value: 'filter' },
  { label: '展示标签', value: 'display' },
  { label: '排序标签', value: 'sort' }
]

// 标签类型数组转换（用于checkbox-group）
const tagTypeArray = computed({
  get: () => formData.value.tagType ? formData.value.tagType.split(',').filter(Boolean) : [],
  set: (val: string[]) => { 
    formData.value.tagType = val.filter(Boolean).join(',')
  }
})

// 翻译标签类型显示文本
const translateTagType = (type: string) => {
  const map: Record<string, string> = {
    'filter': '筛选',
    'display': '展示',
    'sort': '排序'
  }
  return map[type] || type
}

// 获取标签类型列表（用于显示）
const getTagTypeList = (tagType?: string) => {
  return tagType ? tagType.split(',').filter(Boolean) : []
}

const getList = async () => {
  loading.value = true
  try {
    const res = await getJobTagPage(queryParams)
    list.value = res.list || []
    total.value = res.total || 0
  } catch (error) {
    console.error('获取标签列表失败:', error)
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
  queryParams.tagType = ''
  queryParams.pageNo = 1
  getList()
}

const handleCreate = () => {
  dialogTitle.value = '新增标签'
  formData.value = {
    id: undefined,
    name: '',
    color: '#409EFF',
    tagType: '',
    weight: undefined
  }
  dialogVisible.value = true
}

const handleUpdate = (row: JobTag) => {
  dialogTitle.value = '编辑标签'
  formData.value = { ...row }
  dialogVisible.value = true
}

const handleDelete = async (row: JobTag) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除标签"${row.name}"吗？`,
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    await deleteJobTag(row.id!)
    ElMessage.success('删除成功')
    getList()
  } catch (error: any) {
    if (error !== 'cancel') {
      ElMessage.error(error.message || '删除失败')
    }
  }
}

const submitForm = async () => {
  if (!formData.value.name || formData.value.name.trim() === '') {
    ElMessage.warning('请输入标签名称')
    return
  }
  formLoading.value = true
  try {
    if (formData.value.id) {
      await updateJobTag(formData.value)
      ElMessage.success('更新成功')
    } else {
      await createJobTag(formData.value)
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
          <el-form-item label="标签名称" prop="name">
            <el-input
              v-model="queryParams.name"
              placeholder="请输入标签名称"
              clearable
              @keyup.enter="handleFilter"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="标签类型" prop="tagType">
            <el-select
              v-model="queryParams.tagType"
              placeholder="请选择标签类型"
              clearable
              class="!w-240px"
            >
              <el-option
                v-for="item in tagTypeOptions"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button @click="handleFilter"><Icon icon="ep:search" />搜索</el-button>
            <el-button @click="handleReset"><Icon icon="ep:refresh" />重置</el-button>
            <el-button
              type="primary"
              plain
              @click="handleCreate"
              v-hasPermi="['recruit:job-tag:create']"
            >
              <Icon icon="ep:plus" /> 新增
            </el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>
      <ContentWrap>
        <el-table v-loading="loading" :data="list">
          <el-table-column label="ID" align="center" prop="id" width="80" />
          <el-table-column label="标签名称" align="center" prop="name" min-width="150">
            <template #default="{ row }">
              <el-tag :color="row.color" style="color: #fff;">{{ row.name }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="标签颜色" align="center" prop="color" min-width="120">
            <template #default="{ row }">
              <div class="flex items-center justify-center">
                <span
                  class="w-6 h-6 rounded mr-2"
                  :style="{ backgroundColor: row.color }"
                ></span>
                <span>{{ row.color }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="标签类型" align="center" min-width="150">
            <template #default="{ row }">
              <div class="flex flex-wrap gap-1 justify-center">
                <el-tag 
                  v-for="type in getTagTypeList(row.tagType)" 
                  :key="type"
                  size="small"
                  type="info"
                >
                  {{ translateTagType(type) }}
                </el-tag>
                <span v-if="!row.tagType" class="text-gray-400">-</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="权重" align="center" prop="weight" width="80">
            <template #default="{ row }">
              {{ row.weight ?? '-' }}
            </template>
          </el-table-column>
          <el-table-column label="创建时间" align="center" prop="createTime" min-width="180">
            <template #default="{ row }">
              {{ row.createTime ? formatDate(new Date(row.createTime), 'YYYY-MM-DD HH:mm:ss') : '-' }}
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" width="150" fixed="right">
            <template #default="{ row }">
              <el-button
                type="primary"
                link
                @click="handleUpdate(row)"
                v-hasPermi="['recruit:job-tag:update']"
              >
                编辑
              </el-button>
              <el-button
                type="danger"
                link
                @click="handleDelete(row)"
                v-hasPermi="['recruit:job-tag:delete']"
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

  <!-- 新增/编辑标签对话框 -->
  <el-dialog
    v-model="dialogVisible"
    :title="dialogTitle"
    width="500px"
  >
    <el-form :model="formData" label-width="80px">
      <el-form-item label="标签名称" required>
        <el-input
          v-model="formData.name"
          placeholder="请输入标签名称"
          maxlength="30"
        />
      </el-form-item>
      <el-form-item label="标签颜色">
        <div class="flex items-center gap-2">
          <el-select v-model="formData.color" class="!w-32">
            <el-option
              v-for="item in colorOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
              <div class="flex items-center">
                <span
                  class="w-4 h-4 rounded mr-2"
                  :style="{ backgroundColor: item.value }"
                ></span>
                {{ item.label }}
              </div>
            </el-option>
          </el-select>
          <el-color-picker v-model="formData.color" />
        </div>
      </el-form-item>
      <el-form-item label="标签类型">
        <el-checkbox-group v-model="tagTypeArray">
          <el-checkbox 
            v-for="item in tagTypeOptions" 
            :key="item.value" 
            :label="item.value"
          >
            {{ item.label }}
          </el-checkbox>
        </el-checkbox-group>
      </el-form-item>
      <el-form-item 
        label="权重" 
        v-if="tagTypeArray.includes('sort')"
      >
        <el-input-number 
          v-model="formData.weight" 
          :min="1"
          :max="100"
          placeholder="排序权重（1-100）"
          style="width: 200px"
        />
      </el-form-item>
      <el-form-item label="预览">
        <div class="flex flex-col gap-2">
          <el-tag :color="formData.color" style="color: #fff;">
            {{ formData.name || '标签预览' }}
          </el-tag>
          <div v-if="tagTypeArray.length > 0" class="flex gap-1">
            <el-tag 
              v-for="type in tagTypeArray" 
              :key="type"
              size="small"
              type="info"
            >
              {{ translateTagType(type) }}
            </el-tag>
          </div>
          <span v-if="formData.weight" class="text-sm text-gray-500">
            权重：{{ formData.weight }}
          </span>
        </div>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="submitForm" :loading="formLoading">确定</el-button>
    </template>
  </el-dialog>
</template>