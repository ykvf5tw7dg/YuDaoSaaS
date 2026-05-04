<script setup lang="ts">
import { ref, watch } from 'vue'
import ColorInput from '@/components/ColorInput/index.vue'
import type { ElementConfig } from '@/api/recruit/poster-template/types'

interface Props {
  element: ElementConfig
}

const props = defineProps<Props>()
const emit = defineEmits<{
  (e: 'update', value: Partial<ElementConfig>): void
}>()

// 本地表单数据
const formData = ref<ElementConfig>({ ...props.element })

// 监听 element 变化
watch(() => props.element, (newElement) => {
  formData.value = { ...newElement }
}, { deep: true })

// 更新属性
const updateField = <K extends keyof ElementConfig>(field: K, value: ElementConfig[K]) => {
  formData.value[field] = value
  emit('update', { [field]: value })
}

// 清除背景颜色（设为透明）
const clearBackgroundColor = () => {
  updateField('backgroundColor', undefined)
}

// 预设颜色选项
const colorOptions = [
  { label: '黑色', value: '#333333' },
  { label: '白色', value: '#FFFFFF' },
  { label: '红色', value: '#E53935' },
  { label: '蓝色', value: '#1A237E' },
  { label: '灰色', value: '#757575' }
]
</script>

<template>
  <el-form :model="formData" label-width="80px" size="small">
    <el-form-item label="类型">
      <el-tag>{{ formData.type }}</el-tag>
    </el-form-item>

    <el-form-item label="数据键名">
      <el-input
        v-model="formData.key"
        @change="(val) => updateField('key', val)"
        placeholder="对应数据字段"
      />
      <div class="text-xs text-gray-400 mt-1">
        常用键名：positionName, salaryRange, location, date
      </div>
    </el-form-item>

    <el-form-item label="日期格式" v-if="formData.key && formData.key.toLowerCase().includes('date')">
      <el-input
        v-model="formData.format"
        @change="(val) => updateField('format', val)"
        placeholder="yyyy-MM-dd"
      />
      <div class="text-xs text-gray-400 mt-1">
        常用格式：yyyy-MM-dd、yyyy年MM月dd日、MM/dd/yyyy
      </div>
    </el-form-item>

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

    <!-- 文本特有属性 -->
    <template v-if="formData.type === 'text'">
      <el-form-item label="字体大小">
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

      <el-form-item label="占位文本">
        <el-input
          v-model="formData.placeholder"
          @change="(val) => updateField('placeholder', val)"
          placeholder="默认显示文本"
        />
      </el-form-item>
    </template>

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