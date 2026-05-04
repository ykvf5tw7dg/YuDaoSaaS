<script setup lang="ts">
import { ref, watch, computed } from 'vue'
import ColorInput from '@/components/ColorInput/index.vue'
import type { ElementConfig } from '@/api/recruit/poster-template/types'

interface Props {
  element: ElementConfig
}

const props = defineProps<Props>()
const emit = defineEmits<{
  (e: 'update', value: Partial<ElementConfig>): void
}>()

const formData = ref<ElementConfig>({ ...props.element })

watch(() => props.element, (newElement) => {
  formData.value = { ...newElement }
}, { deep: true })

const updateField = <K extends keyof ElementConfig>(field: K, value: ElementConfig[K]) => {
  formData.value[field] = value
  emit('update', { [field]: value })
}

const clearBackgroundColor = () => {
  updateField('backgroundColor', undefined)
}

const colorOptions = [
  { label: '黑色', value: '#333333' },
  { label: '白色', value: '#FFFFFF' },
  { label: '红色', value: '#E53935' },
  { label: '蓝色', value: '#1A237E' },
  { label: '灰色', value: '#757575' }
]

const contentTypeOptions = [
  { label: '职位字段', value: 'job_field' },
  { label: '当前日期', value: 'date' }
]

const jobFieldOptions = [
  { label: '职位名称', value: 'positionName' },
  { label: '薪资范围', value: 'salaryRange' },
  { label: '工作地点', value: 'location' },
  { label: '招聘人数', value: 'headcount' },
  { label: '职位亮点', value: 'highlights' }
]

const contentType = computed(() => {
  const lowerKey = formData.value.key?.toLowerCase()
  if (lowerKey === 'date' || lowerKey === 'current_date' || lowerKey === 'currentdate') {
    return 'date'
  }
  return 'job_field'
})

const handleContentTypeChange = (val: string) => {
  if (val === 'date') {
    updateField('key', 'date')
    updateField('format', 'yyyy-MM-dd')
  } else {
    updateField('key', 'positionName')
    updateField('format', undefined)
  }
}

const handleKeyChange = (val: string) => {
  updateField('key', val)
}
</script>

<template>
  <el-form :model="formData" label-width="80px" size="small">
    <el-form-item label="类型">
      <el-tag>{{ formData.type }}</el-tag>
    </el-form-item>

    <!-- 文本特有属性 -->
    <template v-if="formData.type === 'text'">
      <el-form-item label="内容类型">
        <el-select
          :model-value="contentType"
          @change="handleContentTypeChange"
          class="w-full"
        >
          <el-option
            v-for="opt in contentTypeOptions"
            :key="opt.value"
            :label="opt.label"
            :value="opt.value"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="职位字段" v-if="contentType === 'job_field'">
        <el-select
          v-model="formData.key"
          @change="handleKeyChange"
          class="w-full"
        >
          <el-option
            v-for="opt in jobFieldOptions"
            :key="opt.value"
            :label="opt.label"
            :value="opt.value"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="日期格式" v-if="contentType === 'date'">
        <el-input
          v-model="formData.format"
          @change="(val) => updateField('format', val)"
          placeholder="yyyy-MM-dd"
        />
        <div class="text-xs text-gray-400 mt-1">
          常用格式：yyyy-MM-dd、yyyy年MM月dd日、MM/dd/yyyy
        </div>
      </el-form-item>
    </template>

    <el-form-item label="X坐标">
      <el-input-number
        v-model="formData.x"
        @change="(val) => updateField('x', val)"
        :min="0"
        :max="2000"
      />
    </el-form-item>

    <el-form-item label="Y坐标">
      <el-input-number
        v-model="formData.y"
        @change="(val) => updateField('y', val)"
        :min="0"
        :max="2000"
      />
    </el-form-item>

    <el-form-item label="宽度">
      <el-input-number
        v-model="formData.width"
        @change="(val) => updateField('width', val)"
        :min="10"
        :max="1000"
      />
    </el-form-item>

    <el-form-item label="高度">
      <el-input-number
        v-model="formData.height"
        @change="(val) => updateField('height', val)"
        :min="10"
        :max="1000"
      />
    </el-form-item>

    <el-form-item label="字体大小" v-if="formData.type === 'text'">
      <el-input-number
        v-model="formData.fontSize!"
        @change="(val) => updateField('fontSize', val)"
        :min="10"
        :max="100"
      />
    </el-form-item>

      <el-form-item label="字体颜色">
        <el-select
          v-model="formData.fontColor"
          @change="(val) => updateField('fontColor', val)"
          class="w-full"
        >
          <el-option
            v-for="color in colorOptions"
            :key="color.value"
            :label="color.label"
            :value="color.value"
          >
            <div class="flex items-center gap-2">
              <span class="w-4 h-4 rounded" :style="{ backgroundColor: color.value }"></span>
              {{ color.label }}
            </div>
          </el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="背景颜色">
        <div class="flex items-center gap-2">
          <ColorInput
            :model-value="formData.backgroundColor"
            @update:model-value="(val: string) => updateField('backgroundColor', val)"
            class="flex-1"
          />
          <el-button
            size="small"
            :disabled="!formData.backgroundColor"
            @click="clearBackgroundColor"
          >
            透明
          </el-button>
        </div>
      </el-form-item>

      <el-form-item label="对齐方式">
        <el-radio-group
          v-model="formData.align"
          @change="(val) => updateField('align', val)"
        >
          <el-radio value="left">左</el-radio>
          <el-radio value="center">中</el-radio>
          <el-radio value="right">右</el-radio>
        </el-radio-group>
      </el-form-item>

      <el-form-item label="加粗">
        <el-switch
          v-model="formData.bold!"
          @change="(val) => updateField('bold', val)"
        />
      </el-form-item>

      <el-form-item label="占位文本" v-if="formData.type === 'text'">
        <el-input
          v-model="formData.placeholder"
          @change="(val) => updateField('placeholder', val)"
          placeholder="默认显示文本"
        />
      </el-form-item>

      <!-- 图片特有属性 -->
    <template v-if="formData.type === 'image'">
      <el-form-item label="圆角">
        <el-input-number
          v-model="formData.borderRadius!"
          @change="(val) => updateField('borderRadius', val)"
          :min="0"
          :max="200"
        />
      </el-form-item>
    </template>
  </el-form>
</template>