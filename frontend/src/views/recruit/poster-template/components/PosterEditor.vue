<script setup lang="ts">
import { ref, computed, watch } from 'vue'
import { ElMessage } from 'element-plus'
import ElementEditor from './ElementEditor.vue'
import ColorInput from '@/components/ColorInput/index.vue'
import { uploadPosterBackground } from '@/api/recruit/poster-template'
import type { PosterTemplate, ElementConfig } from '@/api/recruit/poster-template/types'

interface Props {
  templateData: PosterTemplate
}

const props = defineProps<Props>()
const emit = defineEmits<{
  (e: 'update:templateData', value: PosterTemplate): void
  (e: 'save'): void
}>()

// 元素列表
const elements = ref<ElementConfig[]>([])
const selectedElementIndex = ref<number | null>(null)

// 拖拽时鼠标在元素内的偏移量
const dragOffset = ref({ x: 0, y: 0 })

// 幽灵元素（拖拽时显示）
const ghostElement = ref<HTMLElement | null>(null)
const ghostElementIndex = ref<number | null>(null)

// 缩放比例（用于显示）- 可调节
const scale = ref(0.5)

// 缩放快捷按钮
const setScale = (value: number) => {
  scale.value = value
}

// 解析 elementsJson
const parseElements = () => {
  try {
    if (typeof props.templateData.elementsJson === 'string') {
      elements.value = JSON.parse(props.templateData.elementsJson)
    } else {
      elements.value = props.templateData.elementsJson as ElementConfig[]
    }
  } catch (e) {
    elements.value = []
  }
}

// 更新 elementsJson
const updateElementsJson = () => {
  emit('update:templateData', {
    ...props.templateData,
    elementsJson: JSON.stringify(elements.value)
  })
}

// 更新模板数据（背景设置等）
const updateTemplateData = <K extends keyof PosterTemplate>(key: K, value: PosterTemplate[K]) => {
  emit('update:templateData', {
    ...props.templateData,
    [key]: value
  })
}

// 处理背景图片更新 - 自动获取图片尺寸并调整画布
const bgUploading = ref(false)
const bgFileInputRef = ref<HTMLInputElement | null>(null)

const handleBgFileChange = async (event: Event) => {
  const target = event.target as HTMLInputElement
  const file = target.files?.[0]
  if (!file) return

  bgUploading.value = true
  try {
    const res = await uploadPosterBackground(file)
    const imageUrl = `/recruit-api/poster-template/background-image?name=${res.data}`
    handleBackgroundImageUpdate(imageUrl)
  } catch (error: any) {
    ElMessage.error(error.message || '上传失败')
  } finally {
    bgUploading.value = false
    target.value = ''
  }
}

const handleBackgroundImageUpdate = (imageUrl: string) => {
  if (!imageUrl) {
    updateTemplateData('backgroundValue', imageUrl)
    return
  }

  // 加载图片获取实际尺寸
  const img = new Image()
  img.onload = () => {
    const imgWidth = img.naturalWidth
    const imgHeight = img.naturalHeight

    // 限制最大尺寸为 2000px
    const maxWidth = 2000
    const maxHeight = 2000
    let finalWidth = imgWidth
    let finalHeight = imgHeight

    // 如果图片尺寸超过限制，按比例缩放
    if (imgWidth > maxWidth || imgHeight > maxHeight) {
      const ratio = Math.min(maxWidth / imgWidth, maxHeight / imgHeight)
      finalWidth = Math.round(imgWidth * ratio)
      finalHeight = Math.round(imgHeight * ratio)
    }

    // 更新背景图片和画布尺寸
    emit('update:templateData', {
      ...props.templateData,
      backgroundValue: imageUrl,
      width: finalWidth,
      height: finalHeight
    })

    ElMessage.success(`画布尺寸已自动调整为 ${finalWidth}×${finalHeight} 像素`)
  }
  img.onerror = () => {
    ElMessage.warning('图片加载失败，无法获取尺寸')
    updateTemplateData('backgroundValue', imageUrl)
  }
  img.src = imageUrl
}

// 监听 templateData 变化
watch(() => props.templateData, parseElements, { immediate: true })

// 选中元素
const selectElement = (index: number) => {
  selectedElementIndex.value = index
}

// 计算文本宽度（根据内容自适应）
const calculateTextWidth = (text: string, fontSize: number): number => {
  // 创建临时 canvas 来测量文本宽度
  const canvas = document.createElement('canvas')
  const ctx = canvas.getContext('2d')
  if (!ctx) return text.length * fontSize * 0.6 // fallback: 估算

  ctx.font = `${fontSize}px sans-serif`
  const metrics = ctx.measureText(text)

  // 清理临时 canvas
  canvas.remove()

  // 返回测量宽度 + 10px padding
  return Math.round(metrics.width + 10)
}

// 添加元素
const addElement = (type: 'text' | 'image' | 'qrcode') => {
  const defaultPlaceholder = type === 'text' ? '文本内容' : undefined
  const defaultFontSize = 16

  // 文本元素：宽度根据内容自适应
  let width: number
  let height: number

  if (type === 'text') {
    // 根据默认文本内容计算宽度
    width = calculateTextWidth(defaultPlaceholder || '文本内容', defaultFontSize)
    // 限制最小宽度 50px，最大宽度 400px
    width = Math.max(50, Math.min(width, 400))
    height = defaultFontSize + 8 // 字体大小 + padding
  } else if (type === 'image') {
    width = 100
    height = 100
  } else { // qrcode
    width = 100
    height = 100
  }

  const newElement: ElementConfig = {
    type,
    key: `element_${elements.value.length + 1}`,
    x: 100,
    y: 100,
    width,
    height,
    fontSize: type === 'text' ? defaultFontSize : undefined,
    fontColor: type === 'text' ? '#333333' : undefined,
    align: type === 'text' ? 'left' : undefined,
    placeholder: defaultPlaceholder
  }
  elements.value.push(newElement)
  selectedElementIndex.value = elements.value.length - 1
  updateElementsJson()
}

// 删除元素
const deleteElement = (index: number) => {
  elements.value.splice(index, 1)
  if (selectedElementIndex.value === index) {
    selectedElementIndex.value = null
  } else if (selectedElementIndex.value !== null && selectedElementIndex.value > index) {
    selectedElementIndex.value -= 1
  }
  updateElementsJson()
}

// 更新元素属性
const updateElement = (index: number, updates: Partial<ElementConfig>) => {
  elements.value[index] = { ...elements.value[index], ...updates }
  updateElementsJson()
}

// 拖拽元素
const dragStart = (index: number, event: DragEvent) => {
  selectedElementIndex.value = index
  ghostElementIndex.value = index
  const element = elements.value[index]

  if (event.dataTransfer) {
    event.dataTransfer.setData('text/plain', index.toString())
    event.dataTransfer.effectAllowed = 'move'

    // 创建透明 1x1 图像隐藏默认拖拽图像
    const emptyImg = document.createElement('img')
    emptyImg.src = 'data:image/gif;base64,R0lGODlhAQABAIAAAAAAAP///yH5BAEAAAAALAAAAAABAAEAAAIBRAA7'
    event.dataTransfer.setDragImage(emptyImg, 0, 0)
  }

  // 创建幽灵元素并添加全局 dragover 监听
  createGhostElement(element, event)
  document.addEventListener('dragover', handleDocumentDragover)
}

// 全局 dragover 处理（获取稳定的鼠标位置）
const handleDocumentDragover = (event: DragEvent) => {
  if (ghostElement.value) {
    event.preventDefault()
    updateGhostPosition(event)
  }
}

// 创建幽灵元素
const createGhostElement = (element: ElementConfig, event: DragEvent) => {
  if (ghostElement.value) {
    document.body.removeChild(ghostElement.value)
  }

  const elementEl = event.target as HTMLElement
  const elementRect = elementEl.getBoundingClientRect()

  // 计算显示坐标的偏移量（直接用像素，不涉及 scale）
  dragOffset.value = {
    x: event.clientX - elementRect.left,
    y: event.clientY - elementRect.top
  }

  const ghost = document.createElement('div')
  ghost.style.cssText = `
    position: fixed;
    pointer-events: none;
    z-index: 9999;
    opacity: 0.85;
    border: 2px solid #3b82f6;
    border-radius: 4px;
    box-shadow: 0 4px 12px rgba(0,0,0,0.3);
    width: ${element.width * scale.value}px;
    height: ${element.height * scale.value}px;
    left: ${elementRect.left}px;
    top: ${elementRect.top}px;
    background-color: ${element.backgroundColor || 'rgba(255,255,255,0.95)'};
  `

  if (element.type === 'text') {
    ghost.style.fontSize = `${element.fontSize! * scale.value}px`
    ghost.style.color = element.fontColor || '#333333'
    ghost.style.display = 'flex'
    ghost.style.alignItems = 'center'
    ghost.style.justifyContent = element.align === 'center' ? 'center' : element.align === 'right' ? 'flex-end' : 'flex-start'
    ghost.style.fontWeight = element.bold ? 'bold' : 'normal'
    ghost.style.padding = '2px 4px'
    ghost.style.overflow = 'hidden'
    ghost.innerText = element.placeholder || '文本'
  } else if (element.type === 'image') {
    ghost.style.backgroundColor = 'rgba(200,200,200,0.95)'
    ghost.style.display = 'flex'
    ghost.style.alignItems = 'center'
    ghost.style.justifyContent = 'center'
    ghost.innerHTML = '<span style="color:#666;font-size:12px;">📷</span>'
  } else if (element.type === 'qrcode') {
    ghost.style.backgroundColor = 'rgba(255,255,255,0.95)'
    ghost.style.display = 'flex'
    ghost.style.alignItems = 'center'
    ghost.style.justifyContent = 'center'
    ghost.innerHTML = '<span style="color:#666;font-size:12px;">▣</span>'
  }

  document.body.appendChild(ghost)
  ghostElement.value = ghost
}

// 更新幽灵元素位置（跟随鼠标）
const updateGhostPosition = (event: DragEvent) => {
  if (!ghostElement.value) return

  // 幽灵位置 = 鼠标位置 - 显示坐标偏移
  ghostElement.value.style.left = `${event.clientX - dragOffset.value.x}px`
  ghostElement.value.style.top = `${event.clientY - dragOffset.value.y}px`
}

// 清理幽灵元素和全局监听
const clearGhostElement = () => {
  document.removeEventListener('dragover', handleDocumentDragover)
  if (ghostElement.value) {
    document.body.removeChild(ghostElement.value)
    ghostElement.value = null
  }
  ghostElementIndex.value = null
}

// 拖拽结束
const handleDragEnd = () => {
  clearGhostElement()
}

const dropElement = (event: DragEvent) => {
  event.preventDefault()
  const indexStr = event.dataTransfer?.getData('text/plain')
  if (indexStr && selectedElementIndex.value !== null) {
    const canvasEl = event.currentTarget as HTMLElement
    if (!canvasEl) return

    const canvasRect = canvasEl.getBoundingClientRect()
    const element = elements.value[selectedElementIndex.value]

    // 计算实际坐标：
    // 1. 鼠标在画布中的显示位置 = event.clientX - canvasRect.left
    // 2. 鼠标在画布中的实际位置 = 显示位置 / scale
    // 3. 元素实际位置 = 鼠标实际位置 - 偏移量实际位置
    //    偏移量实际位置 = dragOffset（显示偏移） / scale
    const mouseXInCanvasDisplay = event.clientX - canvasRect.left
    const mouseYInCanvasDisplay = event.clientY - canvasRect.top

    const mouseXInCanvasActual = mouseXInCanvasDisplay / scale.value
    const mouseYInCanvasActual = mouseYInCanvasDisplay / scale.value

    const offsetXActual = dragOffset.value.x / scale.value
    const offsetYActual = dragOffset.value.y / scale.value

    const x = Math.round(mouseXInCanvasActual - offsetXActual)
    const y = Math.round(mouseYInCanvasActual - offsetYActual)

    // 边界限制
    const maxX = props.templateData.width - element.width
    const maxY = props.templateData.height - element.height
    const clampedX = Math.max(0, Math.min(x, maxX))
    const clampedY = Math.max(0, Math.min(y, maxY))

    updateElement(selectedElementIndex.value, { x: clampedX, y: clampedY })
  }

  // 清理幽灵元素和全局监听
  clearGhostElement()
}

const allowDrop = (event: DragEvent) => {
  event.preventDefault()
  if (event.dataTransfer) {
    event.dataTransfer.dropEffect = 'move'
  }
}

// 画布样式
const canvasStyle = computed(() => ({
  width: `${props.templateData.width * scale.value}px`,
  height: `${props.templateData.height * scale.value}px`,
  backgroundColor: props.templateData.backgroundType === 'color' ? props.templateData.backgroundValue : undefined,
  backgroundImage: props.templateData.backgroundType === 'image' ? `url(${props.templateData.backgroundValue})` : undefined,
  backgroundSize: 'cover',
  backgroundPosition: 'center'
}))

// 选中元素
const selectedElement = computed(() => {
  if (selectedElementIndex.value !== null) {
    return elements.value[selectedElementIndex.value]
  }
  return null
})

// 保存
const handleSave = () => {
  emit('save')
}

// 元素类型图标
const getElementTypeIcon = (type: string) => {
  switch (type) {
    case 'text': return 'ep:edit'
    case 'image': return 'ep:picture'
    case 'qrcode': return 'ep:grid'
    default: return 'ep:document'
  }
}

// 格式化 JSON 显示
const formatJsonDisplay = computed(() => {
  if (!selectedElement.value) return ''
  return JSON.stringify(selectedElement.value, null, 2)
})

// 复制 JSON 到剪贴板
const copyJson = async () => {
  if (!selectedElement.value) return
  try {
    await navigator.clipboard.writeText(JSON.stringify(selectedElement.value, null, 2))
    ElMessage.success('已复制到剪贴板')
  } catch {
    ElMessage.error('复制失败')
  }
}
</script>

<template>
  <div class="poster-editor flex h-full">
    <!-- 左侧：元素列表 + 画布设置 -->
    <div class="w-64 border-r p-4 overflow-y-auto">
      <!-- 元素列表区域 -->
      <div class="mb-4">
        <span class="text-lg font-bold">元素列表</span>
      </div>
      <div class="mb-4 flex gap-2">
        <el-button size="small" @click="addElement('text')">
          <Icon icon="ep:edit" /> 文本
        </el-button>
        <el-button size="small" @click="addElement('image')">
          <Icon icon="ep:picture" /> 图片
        </el-button>
        <el-button size="small" @click="addElement('qrcode')">
          <Icon icon="ep:grid" /> 二维码
        </el-button>
      </div>
      <div class="element-list">
        <div
          v-for="(element, index) in elements"
          :key="index"
          :class="[
            'element-item p-2 mb-2 rounded cursor-pointer flex items-center gap-2',
            selectedElementIndex === index ? 'bg-blue-100 border border-blue-300' : 'bg-gray-50'
          ]"
          @click="selectElement(index)"
        >
          <Icon :icon="getElementTypeIcon(element.type)" />
          <span class="text-sm">{{ element.key }}</span>
          <el-button
            type="danger"
            size="small"
            link
            class="ml-auto"
            @click.stop="deleteElement(index)"
          >
            <Icon icon="ep:delete" />
          </el-button>
        </div>
      </div>

      <!-- 画布设置区域 -->
      <div class="canvas-settings mt-4 pt-4 border-t border-gray-200">
        <div class="mb-3 font-bold">画布设置</div>

        <div class="mb-3">
          <div class="text-sm text-gray-500 mb-1">背景类型</div>
          <el-radio-group :model-value="templateData.backgroundType" size="small" @update:model-value="(val: string) => updateTemplateData('backgroundType', val)">
            <el-radio value="color">纯色</el-radio>
            <el-radio value="image">图片</el-radio>
          </el-radio-group>
        </div>

        <div v-if="templateData.backgroundType === 'color'" class="mb-3">
          <div class="text-sm text-gray-500 mb-1">背景颜色</div>
          <ColorInput :model-value="templateData.backgroundValue" @update:model-value="(val: string) => updateTemplateData('backgroundValue', val)" />
        </div>

        <div v-if="templateData.backgroundType === 'image'" class="mb-3">
          <div class="text-sm text-gray-500 mb-1">背景图片</div>
          <input
            type="file"
            ref="bgFileInputRef"
            accept="image/*"
            style="display: none"
            @change="handleBgFileChange"
          />
          <div
            class="bg-upload-area cursor-pointer"
            :class="{ 'has-image': templateData.backgroundValue }"
            @click="() => bgFileInputRef?.click()"
          >
            <img
              v-if="templateData.backgroundValue && templateData.backgroundType === 'image'"
              :src="templateData.backgroundValue"
              class="bg-preview"
            />
            <div v-else class="bg-placeholder flex flex-col items-center justify-center text-gray-400">
              <Icon icon="ep:plus" :size="24" />
              <span class="text-xs mt-1">点击上传</span>
            </div>
          </div>
          <div v-if="bgUploading" class="text-xs text-blue-500 mt-1">上传中...</div>
          <div class="text-xs text-gray-400 mt-1">上传后自动调整画布尺寸为图片尺寸</div>
        </div>

        <div class="mb-3">
          <div class="text-sm text-gray-500 mb-1">画布尺寸 (像素)</div>
          <div class="flex items-center gap-2">
            <el-input-number :model-value="templateData.width" @update:model-value="(val: number) => updateTemplateData('width', val)" :min="100" :max="2000" size="small" class="!w-24" />
            <span class="text-gray-400">×</span>
            <el-input-number :model-value="templateData.height" @update:model-value="(val: number) => updateTemplateData('height', val)" :min="100" :max="2000" size="small" class="!w-24" />
          </div>
        </div>
      </div>
    </div>

    <!-- 中间：画布 -->
    <div class="flex-1 flex flex-col overflow-hidden">
      <!-- 缩放控制栏 -->
      <div class="scale-control p-2 border-b flex items-center gap-4 bg-gray-50">
        <span class="text-sm text-gray-600">缩放:</span>
        <el-slider
          v-model="scale"
          :min="0.25"
          :max="1"
          :step="0.05"
          :format-tooltip="(val: number) => `${Math.round(val * 100)}%`"
          class="!w-32"
        />
        <span class="text-sm text-gray-500 w-12">{{ Math.round(scale * 100) }}%</span>

        <el-button-group class="ml-auto">
          <el-button size="small" @click="setScale(0.25)">25%</el-button>
          <el-button size="small" @click="setScale(0.5)">50%</el-button>
          <el-button size="small" @click="setScale(0.75)">75%</el-button>
          <el-button size="small" @click="setScale(1)">100%</el-button>
        </el-button-group>
      </div>

      <!-- 画布内容 -->
      <div class="flex-1 p-4 overflow-auto">
        <div class="canvas-container flex justify-center">
          <div
            class="canvas border relative"
            :style="canvasStyle"
            @drop="dropElement"
            @dragover="allowDrop"
          >
            <div
              v-for="(element, index) in elements"
              :key="index"
              :class="[
                'element absolute',
                selectedElementIndex === index ? 'selected-element' : ''
              ]"
              :style="{
                left: `${element.x * scale}px`,
                top: `${element.y * scale}px`,
                width: `${element.width * scale}px`,
                height: `${element.height * scale}px`,
                fontSize: element.fontSize ? `${element.fontSize * scale}px` : undefined,
                color: element.fontColor,
                textAlign: element.align,
                fontWeight: element.bold ? 'bold' : 'normal',
                backgroundColor: element.type === 'text' ? element.backgroundColor : undefined,
                borderRadius: element.borderRadius ? `${element.borderRadius * scale}px` : undefined
              }"
              draggable="true"
              @dragstart="dragStart(index, $event)"
              @dragend="handleDragEnd"
              @click="selectElement(index)"
            >
              <template v-if="element.type === 'text'">
                <span class="text-preview">{{ element.placeholder || '文本' }}</span>
              </template>
              <template v-else-if="element.type === 'image'">
                <div class="image-preview w-full h-full bg-gray-200 flex items-center justify-center">
                  <Icon icon="ep:picture" :size="Math.round(24 * scale)" />
                </div>
              </template>
              <template v-else-if="element.type === 'qrcode'">
                <div class="qrcode-preview w-full h-full bg-white flex items-center justify-center">
                  <Icon icon="ep:grid" :size="Math.round(24 * scale)" />
                </div>
              </template>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 右侧：属性编辑 -->
    <div class="w-72 border-l p-4 overflow-y-auto">
      <div class="mb-4">
        <span class="text-lg font-bold">属性编辑</span>
      </div>
      <ElementEditor
        v-if="selectedElement"
        :element="selectedElement"
        @update="(updates) => updateElement(selectedElementIndex!, updates)"
      />
      <div v-else class="text-gray-400 text-center py-8">
        请选择一个元素进行编辑
      </div>

      <!-- JSON 配置显示区域 -->
      <div v-if="selectedElement" class="mt-4 pt-4 border-t border-gray-200">
        <div class="flex items-center justify-between mb-2">
          <span class="text-sm font-bold text-gray-600">JSON 配置</span>
          <el-button size="small" link type="primary" @click="copyJson">
            <Icon icon="ep:document-copy" /> 复制
          </el-button>
        </div>
        <div class="json-display bg-gray-50 rounded p-3 overflow-auto max-h-200px">
          <pre class="text-xs text-gray-700 whitespace-pre-wrap break-all font-mono leading-relaxed">{{ formatJsonDisplay }}</pre>
        </div>
      </div>

      <div class="mt-4">
        <el-button type="primary" @click="handleSave">保存模板</el-button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.element {
  user-select: none;
  cursor: grab;
  box-sizing: border-box;
  overflow: hidden;
}

.element:active {
  cursor: grabbing;
}

.selected-element {
  border: 2px solid #3b82f6;
  box-shadow: 0 0 0 1px rgba(59, 130, 246, 0.5);
}

.canvas {
  cursor: default;
}

.text-preview {
  font-weight: inherit;
  display: block;
  width: 100%;
  height: 100%;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.image-preview {
  border-radius: inherit;
}

.qrcode-preview {
  border: 1px dashed #ccc;
  border-radius: inherit;
}

/* JSON 显示区域样式 */
.json-display {
  border: 1px solid #e5e7eb;
  font-family: 'Monaco', 'Menlo', 'Consolas', monospace;
}

.json-display pre {
  margin: 0;
}

.bg-upload-area {
  width: 120px;
  height: 80px;
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  overflow: hidden;
}

.bg-upload-area:hover {
  border-color: #409eff;
}

.bg-upload-area.has-image {
  border-style: solid;
  border-color: #d9d9d9;
}

.bg-preview {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.bg-placeholder {
  width: 100%;
  height: 100%;
  background: #fafafa;
}
</style>
