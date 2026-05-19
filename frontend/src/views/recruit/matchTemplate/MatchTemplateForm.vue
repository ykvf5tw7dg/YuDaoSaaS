<template>
  <el-dialog
    v-model="visible"
    :title="dialogTitle"
    width="700px"
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
    >
      <el-form-item label="模板名称" prop="templateName">
        <el-input
          v-model="formData.templateName"
          placeholder="请输入模板名称"
          maxlength="50"
        />
      </el-form-item>
      
      <el-form-item label="分类标签" prop="categoryTag">
        <el-select
          v-model="formData.categoryTag"
          placeholder="请选择分类标签"
          class="w-full"
        >
          <el-option
            v-for="dict in getStrDictOptions(DICT_TYPE.RECRUIT_JOBSEEKER_TYPE)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      
      <el-form-item label="描述" prop="description">
        <el-input
          v-model="formData.description"
          type="textarea"
          placeholder="请输入模板描述"
          :rows="2"
          maxlength="200"
          show-word-limit
        />
      </el-form-item>
      
      <el-form-item label="默认模板" prop="isDefault">
        <el-switch v-model="formData.isDefault" />
        <span class="ml-2 text-gray-500 text-sm">设为默认后，该分类下的匹配将优先使用此模板</span>
      </el-form-item>
    </el-form>
    
    <template #footer>
      <el-button @click="handleClose">取消</el-button>
      <el-button type="primary" :loading="loading" @click="handleSubmit">
        确定
      </el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, computed, watch } from 'vue'
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import { getStrDictOptions, DICT_TYPE } from '@/utils/dict'
import type { MatchTemplateVO } from '@/api/recruit/matchTemplate/types'
import { createMatchTemplate, updateMatchTemplate, getMatchTemplate } from '@/api/recruit/matchTemplate'

defineOptions({ name: 'MatchTemplateForm' })

const props = defineProps<{
  modelValue: boolean
  templateId?: number
}>()

const emit = defineEmits<{
  (e: 'update:modelValue', value: boolean): void
  (e: 'success'): void
}>()

const visible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
})

const dialogTitle = computed(() => props.templateId ? '编辑模板' : '新建模板')

const formRef = ref<FormInstance>()
const loading = ref(false)

const formData = ref<MatchTemplateVO>({
  id: undefined,
  templateName: '',
  categoryTag: '',
  description: '',
  isDefault: false
})

const formRules: FormRules = {
  templateName: [
    { required: true, message: '请输入模板名称', trigger: 'blur' },
    { min: 2, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
  ],
  categoryTag: [
    { required: true, message: '请选择分类标签', trigger: 'change' }
  ]
}

// 加载模板数据
const loadTemplateData = async () => {
  if (!props.templateId) {
    // 新建时重置表单
    formData.value = {
      id: undefined,
      templateName: '',
      categoryTag: '',
      description: '',
      isDefault: false
    }
    return
  }
  
  loading.value = true
  try {
    const data = await getMatchTemplate(props.templateId)
    if (data) {
      formData.value = {
        ...data
      }
    }
  } catch (error) {
    console.error('加载模板失败:', error)
    ElMessage.error('加载模板失败')
  } finally {
    loading.value = false
  }
}

// 提交表单
const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (!valid) return
    
    loading.value = true
    try {
      if (formData.value.id) {
        await updateMatchTemplate({
          id: formData.value.id,
          templateName: formData.value.templateName,
          categoryTag: formData.value.categoryTag,
          description: formData.value.description,
          isDefault: formData.value.isDefault
        })
        ElMessage.success('更新成功')
      } else {
        await createMatchTemplate({
          templateName: formData.value.templateName,
          categoryTag: formData.value.categoryTag,
          description: formData.value.description,
          isDefault: formData.value.isDefault
        })
        ElMessage.success('创建成功')
      }
      
      emit('success')
      handleClose()
    } catch (error: any) {
      console.error('保存失败:', error)
      ElMessage.error(error.message || '保存失败')
    } finally {
      loading.value = false
    }
  })
}

// 关闭对话框
const handleClose = () => {
  formRef.value?.resetFields()
  emit('update:modelValue', false)
}

// 监听对话框打开
watch(visible, (val) => {
  if (val) {
    loadTemplateData()
  }
})
</script>

<style scoped>
.w-full {
  width: 100%;
}

.ml-2 {
  margin-left: 8px;
}

.text-gray-500 {
  color: #909399;
}

.text-sm {
  font-size: 12px;
}
</style>