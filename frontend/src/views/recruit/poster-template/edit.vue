<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getPosterTemplate, updatePosterTemplate } from '@/api/recruit/poster-template'
import PosterEditor from './components/PosterEditor.vue'
import PreviewDialog from './components/PreviewDialog.vue'
import type { PosterTemplate } from '@/api/recruit/poster-template/types'

defineOptions({ name: 'PosterTemplateEdit' })

const router = useRouter()
const route = useRoute()

const templateData = ref<PosterTemplate>({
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

const loading = ref(true)
const saving = ref(false)
const showPreview = ref(false)

// 获取模板数据
const loadTemplate = async () => {
  const id = route.params.id as string
  if (!id) {
    ElMessage.error('缺少模板ID')
    router.push('/recruit/poster-template')
    return
  }

  loading.value = true
  try {
    const data = await getPosterTemplate(Number(id))
    if (!data) {
      ElMessage.error('模板不存在')
      router.push('/recruit/poster-template')
      return
    }
    templateData.value = data
  } catch (error: any) {
    ElMessage.error(error.message || '加载失败')
    router.push('/recruit/poster-template')
  } finally {
    loading.value = false
  }
}

// 保存模板
const handleSave = async () => {
  saving.value = true
  try {
    await updatePosterTemplate(templateData.value)
    ElMessage.success('保存成功')
  } catch (error: any) {
    ElMessage.error(error.message || '保存失败')
  } finally {
    saving.value = false
  }
}

// 返回列表
const handleBack = () => {
  router.push('/recruit/poster-template')
}

// 打开预览
const handlePreview = () => {
  showPreview.value = true
}

onMounted(() => {
  loadTemplate()
})
</script>

<template>
  <div class="h-full">
    <!-- 加载中 -->
    <div v-if="loading" class="flex items-center justify-center h-full">
      <el-icon class="is-loading" :size="40">
        <Icon icon="ep:loading" />
      </el-icon>
    </div>

    <!-- 编辑器 -->
    <div v-else class="h-full flex flex-col">
      <!-- 顶部工具栏 -->
      <div class="p-4 border-b flex items-center gap-4">
        <el-button @click="handleBack">
          <Icon icon="ep:back" /> 返回
        </el-button>
        <span class="text-lg font-bold">{{ templateData.name }}</span>
        <span class="text-gray-400">{{ templateData.templateId }}</span>
        <el-button type="info" @click="handlePreview">
          <Icon icon="ep:view" /> 预览
        </el-button>
        <el-button type="primary" @click="handleSave" :loading="saving">
          <Icon icon="ep:check" /> 保存
        </el-button>
      </div>

      <!-- 编辑器主体 -->
      <div class="flex-1 overflow-hidden">
        <PosterEditor
          :template-data="templateData"
          @update:template-data="(val) => templateData = val"
          @save="handleSave"
        />
      </div>

      <!-- 预览对话框 -->
      <PreviewDialog
        v-model="showPreview"
        :template-data="templateData"
      />
    </div>
  </div>
</template>