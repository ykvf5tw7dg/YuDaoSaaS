<template>
  <ContentWrap>
    <div class="knowledge-container">
      <!-- 搜索表单 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="问题">
          <el-input v-model="searchForm.question" placeholder="请输入问题" clearable />
        </el-form-item>
        <el-form-item label="分类">
          <el-input v-model="searchForm.category" placeholder="请输入分类" clearable />
        </el-form-item>
        <el-form-item label="同步状态">
          <el-select v-model="searchForm.sync_status" placeholder="请选择状态" clearable>
            <el-option label="待同步" value="pending" />
            <el-option label="已同步" value="synced" />
            <el-option label="同步失败" value="failed" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="resetSearch">重置</el-button>
          <el-button type="primary" @click="handleAdd">
            <el-icon>
              <Plus />
            </el-icon> 添加知识
          </el-button>
        </el-form-item>
      </el-form>

      <!-- 知识列表表格 -->
      <el-table :data="tableData" border style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="question" label="问题" min-width="150" />
        <el-table-column prop="answer" label="答案" min-width="200" show-overflow-tooltip />
        <el-table-column prop="category" label="分类" width="120" />
        <el-table-column prop="sync_status" label="同步状态" width="120">
          <template #default="{ row }">
            <el-tag :type="getStatusTagType(row.sync_status)">
              {{ getStatusText(row.sync_status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="created_at" label="创建时间" width="180" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
v-model:current-page="currentPage" v-model:page-size="pageSize" :total="total"
          :page-sizes="[10, 20, 50, 100]" layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange" @current-change="handleCurrentChange" />
      </div>

      <!-- 添加/编辑对话框 -->
      <el-dialog v-model="dialogVisible" :title="dialogTitle" width="50%" :close-on-click-modal="false">
        <el-form :model="form" label-width="80px" :rules="rules" ref="formRef">
          <el-form-item label="问题" prop="question">
            <el-input v-model="form.question" placeholder="请输入问题" />
          </el-form-item>
          <el-form-item label="答案" prop="answer">
            <el-input v-model="form.answer" type="textarea" :rows="5" placeholder="请输入答案" />
          </el-form-item>
          <el-form-item label="分类" prop="category">
            <el-input v-model="form.category" placeholder="请输入分类" />
          </el-form-item>
        </el-form>
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="dialogVisible = false">取消</el-button>
            <el-button type="primary" @click="submitForm">确认</el-button>
          </span>
        </template>
      </el-dialog>
    </div>
  </ContentWrap>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { ContentWrap } from '@/components/ContentWrap'
import {
  getKnowledgeList,
  addKnowledge,
  updateKnowledge,
  deleteKnowledge
} from '@/api/knowledges'

interface Knowledge {
  id: number
  question: string
  answer: string
  category?: string
  last_sync_at?: string
  sync_status?: 'pending' | 'synced' | 'failed' | 'delete_failed'
  created_at: string
  updated_at: string
}

// 搜索表单
const searchForm = reactive({
  question: '',
  category: '',
  sync_status: ''
})

// 表格数据
const tableData = ref<Knowledge[]>([])
const loading = ref(false)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

// 对话框相关
const dialogVisible = ref(false)
const dialogTitle = ref('')
const form = reactive({
  id: 0,
  question: '',
  answer: '',
  category: ''
})
const formRef = ref()
const rules = reactive({
  question: [{ required: true, message: '请输入问题', trigger: 'blur' }],
  answer: [{ required: true, message: '请输入答案', trigger: 'blur' }]
})

// 获取知识列表
    const fetchKnowledgeList = async () => {
      try {
        loading.value = true
        const params = {
          ...searchForm,
          page: currentPage.value,
          per_page: pageSize.value
        }
        const res = await getKnowledgeList(params)
        console.log('API response:', res) // 调试输出
        tableData.value = res?.items?.map(item => ({
          id: item.id,
          question: item.question,
          answer: item.answer,
          category: item.category || '',
          sync_status: item.sync_status || 'pending',
          created_at: item.created_at,
          updated_at: item.updated_at || item.created_at
        })) || []
        total.value = res?.total || 0
      } catch (error) {
        ElMessage.error('获取知识列表失败')
        console.error('API error:', error)
        tableData.value = []
        total.value = 0
      } finally {
        loading.value = false
      }
    }

// 搜索
const handleSearch = () => {
  currentPage.value = 1
  fetchKnowledgeList()
}

// 重置搜索
const resetSearch = () => {
  searchForm.question = ''
  searchForm.category = ''
  searchForm.sync_status = ''
  handleSearch()
}

// 分页变化
const handleSizeChange = (val: number) => {
  pageSize.value = val
  fetchKnowledgeList()
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
  fetchKnowledgeList()
}

// 添加知识
const handleAdd = () => {
  dialogTitle.value = '添加知识'
  Object.assign(form, {
    id: 0,
    question: '',
    answer: '',
    category: ''
  })
  dialogVisible.value = true
}

// 编辑知识
const handleEdit = (row: any) => {
  dialogTitle.value = '编辑知识'
  Object.assign(form, {
    id: row.id,
    question: row.question,
    answer: row.answer,
    category: row.category
  })
  dialogVisible.value = true
}

// 删除知识
const handleDelete = (row: any) => {
  ElMessageBox.confirm('确认删除该知识吗?', '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await deleteKnowledge(row.id)
      ElMessage.success('删除成功')
      fetchKnowledgeList()
    } catch (error) {
      ElMessage.error('删除失败')
      console.error(error)
    }
  })
}

// 提交表单
const submitForm = async () => {
  try {
    await formRef.value.validate()
    if (form.id) {
      await updateKnowledge({
        id: form.id,
        question: form.question,
        answer: form.answer,
        category: form.category
      })
      ElMessage.success('更新成功')
    } else {
      await addKnowledge({
        question: form.question,
        answer: form.answer,
        category: form.category
      })
      ElMessage.success('添加成功')
    }
    dialogVisible.value = false
    fetchKnowledgeList()
  } catch (error) {
    console.error(error)
  }
}

// 获取状态标签类型
const getStatusTagType = (status: string) => {
  const statusMap: Record<string, 'success' | 'warning' | 'danger' | 'info'> = {
    pending: 'info',
    synced: 'success',
    failed: 'danger',
    delete_failed: 'warning'
  }
  return statusMap[status] || 'info'
}

// 获取状态文本
const getStatusText = (status: string) => {
  const statusTextMap: Record<string, string> = {
    pending: '待同步',
    synced: '已同步',
    failed: '同步失败',
    delete_failed: '删除失败'
  }
  return statusTextMap[status] || status
}

onMounted(() => {
  fetchKnowledgeList()
})
</script>

<style scoped>
.knowledge-container {
  padding: 20px;
}
.search-form {
  margin-bottom: 20px;
}
.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>
