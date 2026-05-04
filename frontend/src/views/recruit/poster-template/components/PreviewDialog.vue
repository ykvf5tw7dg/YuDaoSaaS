<script setup lang="ts">
import { ref, computed, watch } from 'vue'
import { ElMessage } from 'element-plus'
import type { PosterTemplate, ElementConfig } from '@/api/recruit/poster-template/types'

interface Props {
  modelValue: boolean
  templateData: PosterTemplate
}

const props = defineProps<Props>()
const emit = defineEmits<{
  (e: 'update:modelValue', value: boolean): void
}>()

const visible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
})

// 预览缩放比例（用于在对话框中显示）
const previewScale = ref(0.6)

// 解析元素配置
const elements = computed<ElementConfig[]>(() => {
  try {
    if (typeof props.templateData.elementsJson === 'string') {
      return JSON.parse(props.templateData.elementsJson)
    }
    return props.templateData.elementsJson as ElementConfig[]
  } catch {
    return []
  }
})

// 模拟数据 - 用于填充预览内容
const mockData: Record<string, string> = {
  job_title: '高级 Java 工程师',
  company_name: '某某科技有限公司',
  salary_range: '20K-35K',
  work_location: '北京市朝阳区',
  job_description: '负责核心业务系统开发，要求5年以上Java开发经验',
  contact_phone: '138-0000-0000',
  contact_email: 'hr@example.com',
  company_logo: 'https://via.placeholder.com/100x100?text=LOGO',
  qr_code: 'https://via.placeholder.com/100x100?text=QR',
  position_title: '技术总监',
  requirement: '本科及以上学历',
 福利待遇: '五险一金、年终奖金',
  工作时间: '9:00-18:00',
  company_address: '北京市朝阳区xxx大厦',
  // 常见 key 的别名映射
  title: '高级 Java 工程师',
  name: '某某科技有限公司',
  salary: '20K-35K',
  location: '北京市朝阳区',
  phone: '138-0000-0000',
  email: 'hr@example.com',
  logo: 'https://via.placeholder.com/100x100?text=LOGO',
  qrcode: 'https://via.placeholder.com/100x100?text=QR'
}

// 获取元素的实际显示内容
const getElementContent = (element: ElementConfig): string => {
  if (element.type === 'text') {
    // 尝试通过 key 匹配模拟数据
    const key = element.key?.toLowerCase().replace(/[-_]/g, '_') || ''
    return mockData[key] || mockData[element.key] || element.placeholder || '示例文本'
  }
  return ''
}

// 获取图片/二维码的 URL
const getElementImageUrl = (element: ElementConfig): string => {
  if (element.type === 'image' || element.type === 'qrcode') {
    const key = element.key?.toLowerCase().replace(/[-_]/g, '_') || ''
    return mockData[key] || mockData[element.key] || 'https://via.placeholder.com/100x100?text=IMG'
  }
  return ''
}

// 获取元素样式
const getElementStyle = (element: ElementConfig) => {
  const baseStyle: Record<string, string | number | undefined> = {
    position: 'absolute',
    left: `${element.x}px`,
    top: `${element.y}px`,
    width: `${element.width}px`,
    height: `${element.height}px`,
    overflow: 'hidden'
  }

  if (element.type === 'text') {
    return {
      ...baseStyle,
      fontSize: element.fontSize ? `${element.fontSize}px` : '16px',
      color: element.fontColor || '#333333',
      textAlign: element.align || 'left',
      fontWeight: element.bold ? 'bold' : 'normal',
      backgroundColor: element.backgroundColor || undefined,
      wordWrap: 'break-word',
      display: 'flex',
      alignItems: 'center',
      lineHeight: '1.4',
      padding: '2px 4px' // 添加一点内边距，让文本看起来更好
    }
  }

  if (element.type === 'image') {
    return {
      ...baseStyle,
      borderRadius: element.borderRadius ? `${element.borderRadius}px` : '0'
    }
  }

  return baseStyle
}

// 画布样式
const canvasStyle = computed(() => ({
  width: `${props.templateData.width}px`,
  height: `${props.templateData.height}px`,
  backgroundColor: props.templateData.backgroundType === 'color' ? props.templateData.backgroundValue : '#FFFFFF',
  backgroundImage: props.templateData.backgroundType === 'image' && props.templateData.backgroundValue
    ? `url(${props.templateData.backgroundValue})`
    : undefined,
  backgroundSize: 'cover',
  backgroundPosition: 'center',
  position: 'relative',
  transform: `scale(${previewScale.value})`,
  transformOrigin: 'top left',
  boxShadow: '0 4px 12px rgba(0, 0, 0, 0.15)'
}))

// 下载图片（可选功能 - 需要 html2canvas 库）
const downloadImage = () => {
  // TODO: 使用 html2canvas 将画布转为图片并下载
  // 目前只是提示
  ElMessage.info('下载功能需要集成 html2canvas 库')
}
</script>

<template>
  <el-dialog
    v-model="visible"
    title="海报预览"
    width="800px"
    destroy-on-close
  >
    <div class="preview-container overflow-auto p-4 bg-gray-100 min-h-400px">
      <!-- 缩放控制 -->
      <div class="mb-4 flex items-center gap-4">
        <span class="text-sm">预览缩放:</span>
        <el-slider
          v-model="previewScale"
          :min="0.3"
          :max="1"
          :step="0.1"
          :format-tooltip="(val: number) => `${Math.round(val * 100)}%`"
          class="!w-48"
        />
        <span class="text-sm text-gray-500">{{ Math.round(previewScale * 100) }}%</span>
      </div>

      <!-- 画布预览 -->
      <div class="flex justify-center">
        <div class="canvas-preview" :style="canvasStyle">
          <!-- 渲染每个元素 -->
          <div
            v-for="(element, index) in elements"
            :key="index"
            :style="getElementStyle(element)"
          >
            <template v-if="element.type === 'text'">
              <span>{{ getElementContent(element) }}</span>
            </template>
            <template v-else-if="element.type === 'image'">
              <img
                :src="getElementImageUrl(element)"
                :alt="element.key"
                class="w-full h-full object-cover"
                :style="{ borderRadius: element.borderRadius ? `${element.borderRadius}px` : '0' }"
              />
            </template>
            <template v-else-if="element.type === 'qrcode'">
              <img
                :src="getElementImageUrl(element)"
                :alt="element.key"
                class="w-full h-full object-contain"
              />
            </template>
          </div>
        </div>
      </div>

      <!-- 模板信息 -->
      <div class="mt-4 text-center text-sm text-gray-500">
        模板: {{ templateData.name }} ({{ templateData.width }}×{{ templateData.height }}px)
      </div>
    </div>

    <template #footer>
      <el-button @click="visible = false">关闭</el-button>
      <el-button type="primary" @click="downloadImage">
        <Icon icon="ep:download" /> 下载图片
      </el-button>
    </template>
  </el-dialog>
</template>

<style scoped>
.preview-container {
  max-height: 600px;
}

.canvas-preview {
  border: 1px solid #e0e0e0;
}
</style>