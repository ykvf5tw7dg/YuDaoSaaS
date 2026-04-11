<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getJobTagPage, createJobTag, updateJobTag, deleteJobTag } from '@/api/recruit/job-tag'
import type { JobTag, JobTagPageReqVO } from '@/api/recruit/job-tag/types'

defineOptions({ name: 'JobTag' })

const loading = ref(false)
const list = ref<JobTag[]>([])
const total = ref(0)
const queryParams = reactive<JobTagPageReqVO>({
  pageNo: 1,
  pageSize: 20,
  name: ''
})

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formData = ref<JobTag>({
  id: undefined,
  name: '',
  color: '#409EFF'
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
  queryParams.pageNo = 1
  getList()
}

const handleCreate = () => {
  dialogTitle.value = '新增标签'
  formData.value = {
    id: undefined,
    name: '',
    color: '#409EFF'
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
          <el-table-column label="创建时间" align="center" prop="createTime" min-width="180" />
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
      <el-form-item label="预览">
        <el-tag :color="formData.color" style="color: #fff;">
          {{ formData.name || '标签预览' }}
        </el-tag>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="submitForm" :loading="formLoading">确定</el-button>
    </template>
  </el-dialog>
</template>