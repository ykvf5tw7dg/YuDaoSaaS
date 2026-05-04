<script setup lang="ts">
import { ref, computed, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { generatePoster, getPosterTemplateSimpleList } from '@/api/recruit/poster-template'
import type { PosterTemplate } from '@/api/recruit/poster-template/types'

interface Props {
  modelValue: boolean
  jobId: number
  jobName: string
}

const props = defineProps<Props>()
const emit = defineEmits<{
  (e: 'update:modelValue', value: boolean): void
}>()

const visible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
})

const generateType = ref<'template' | 'ai'>('template')
const selectedTemplateId = ref<number>()
const templateList = ref<PosterTemplate[]>([])
const aiProvider = ref<string>('wan')
const userPrompt = ref<string>()
const stylePreset = ref<string>('professional')
const posterUrl = ref<string>()
const generating = ref(false)

const providerOptions = [
  { label: '阿里通义万象（推荐）', value: 'wan' },
  { label: '腾讯混元', value: 'hunyuan' }
]

const styleOptions = [
  { label: '专业商务', value: 'professional', description: '蓝色或灰色调，简洁大气' },
  { label: '创意活泼', value: 'creative', description: '色彩鲜艳，现代设计感' },
  { label: '简约清新', value: 'minimalist', description: '白色或浅色背景，极简设计' }
]

const loadTemplateList = async () => {
  try {
    templateList.value = await getPosterTemplateSimpleList()
    if (templateList.value.length > 0) {
      selectedTemplateId.value = templateList.value[0].id
    }
  } catch (error) {
    ElMessage.error('获取模板列表失败')
  }
}

const handleGenerate = async () => {
  if (!props.jobId) {
    ElMessage.warning('职位ID不存在')
    return
  }

  if (generateType.value === 'template' && !selectedTemplateId.value) {
    ElMessage.warning('请选择海报模板')
    return
  }

  generating.value = true
  posterUrl.value = undefined

  try {
    const requestData: any = {
      jobId: props.jobId,
      generateType: generateType.value
    }

    if (generateType.value === 'template') {
      requestData.templateId = selectedTemplateId.value
    } else {
      requestData.aiProvider = aiProvider.value
      if (userPrompt.value) requestData.userPrompt = userPrompt.value
      if (stylePreset.value) requestData.stylePreset = stylePreset.value
    }

    const url = await generatePoster(requestData)
    posterUrl.value = url
    ElMessage.success('海报生成成功')

  } catch (error: any) {
    ElMessage.error(error.message || '海报生成失败')

  } finally {
    generating.value = false
  }
}

const handleDownload = () => {
  if (!posterUrl.value) return

  const link = document.createElement('a')
  link.href = posterUrl.value
  link.download = `海报-${props.jobName}.png`
  link.target = '_blank'
  link.click()
}

watch(visible, (val) => {
  if (val) {
    loadTemplateList()
    posterUrl.value = undefined
  }
})
</script>

<template>
  <el-dialog
    v-model="visible"
    title="生成海报"
    width="700px"
    destroy-on-close
  >
    <el-form label-width="80px">
      <el-form-item label="生成方式">
        <el-radio-group v-model="generateType">
          <el-radio value="template">使用模板</el-radio>
          <el-radio value="ai">AI生成</el-radio>
        </el-radio-group>
      </el-form-item>

      <template v-if="generateType === 'template'">
        <el-form-item label="选择模板">
          <el-select v-model="selectedTemplateId" placeholder="请选择海报模板" style="width: 100%">
            <el-option
              v-for="template in templateList"
              :key="template.id"
              :label="template.name"
              :value="template.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item>
          <div class="text-gray-500 text-sm">
            使用模板精确控制海报布局、文字位置和二维码样式
          </div>
        </el-form-item>
      </template>

      <template v-else>
        <el-form-item label="图片提供商">
          <el-radio-group v-model="aiProvider">
            <el-radio v-for="opt in providerOptions" :key="opt.value" :value="opt.value">
              {{ opt.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="风格预设">
          <el-radio-group v-model="stylePreset">
            <el-radio-button v-for="opt in styleOptions" :key="opt.value" :value="opt.value">
              {{ opt.label }}
            </el-radio-button>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="补充描述">
          <el-input
            v-model="userPrompt"
            type="textarea"
            :rows="3"
            placeholder="补充描述海报风格，如：科技感、蓝色调、简约风格..."
          />
        </el-form-item>

        <el-form-item>
          <div class="text-gray-500 text-sm">
            AI生成海报样式丰富、创意性强，可自定义风格描述
          </div>
        </el-form-item>
      </template>

      <el-form-item label="生成预览">
        <div v-if="generating" class="flex items-center justify-center py-8">
          <el-icon class="is-loading" :size="40"><Loading /></el-icon>
          <span class="ml-4 text-gray-500">正在生成海报，请稍候...</span>
        </div>

        <div v-else-if="posterUrl" class="flex flex-col items-center">
          <img :src="posterUrl" alt="海报预览" class="max-w-full rounded shadow-md mb-4" style="max-height: 400px" />
          <el-button type="primary" @click="handleDownload">
            <Icon icon="ep:download" /> 下载图片
          </el-button>
        </div>

        <div v-else class="flex items-center justify-center py-8 text-gray-400">
          点击下方按钮生成海报
        </div>
      </el-form-item>
    </el-form>

    <template #footer>
      <el-button @click="visible = false">取消</el-button>
      <el-button type="primary" :loading="generating" @click="handleGenerate">
        生成海报
      </el-button>
    </template>
  </el-dialog>
</template>

<style scoped>
.text-gray-500 {
  color: #9ca3af;
}
</style>