<template>
  <div class="matching-config-page">
    <el-alert
      type="info"
      :closable="false"
      show-icon
      class="mb-16"
      title="匹配维度配置"
      description="配置岗位匹配时使用的维度和权重。修改后即时生效，匹配算法将按新权重计算。"
    />

    <el-card>
      <template #header>
        <div class="card-header">
          <span>岗位匹配维度</span>
          <div class="header-actions">
            <el-button type="primary" size="small" :loading="saving" @click="handleSaveAll">
              保存全部
            </el-button>
            <el-button size="small" @click="handleReset">
              重置为默认
            </el-button>
          </div>
        </div>
      </template>

      <el-table :data="configList" border>
        <el-table-column label="维度名称" prop="fieldLabel" min-width="120" />
        <el-table-column label="Section" prop="section" width="100" />
        <el-table-column label="字段" prop="fieldKey" width="120" />
        <el-table-column label="启用匹配" width="100" align="center">
          <template #default="{ row }">
            <el-switch
              v-model="row._enabled"
              :disabled="row.isDefault && row.section === '技能要求'"
              @change="onToggle(row)"
            />
          </template>
        </el-table-column>
        <el-table-column label="权重" width="280">
          <template #default="{ row }">
            <div class="weight-cell">
              <el-slider
                v-model="row._weight"
                :min="5"
                :max="50"
                :step="5"
                show-input
                :disabled="!row._enabled"
                @change="onWeightChange(row)"
              />
            </div>
          </template>
        </el-table-column>
        <el-table-column label="匹配映射" min-width="200">
          <template #default="{ row }">
            <template v-if="getMappingLabels(row).length">
              <el-tag
                v-for="(label, i) in getMappingLabels(row)"
                :key="i"
                size="small"
                class="mr-4 mb-4"
              >
                {{ label }}
              </el-tag>
            </template>
            <span v-else class="text-gray">—</span>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  getMatchingConfigs,
  saveMatchingConfig,
  resetMatchingConfigs
} from '@/api/recruit/resume'

defineOptions({ name: 'MatchingConfig' })

interface ConfigRow {
  id?: number
  configName: string
  entityType: string
  section: string
  fieldKey: string
  fieldLabel?: string
  enabledStandardize: boolean
  enabledMatch: boolean
  weight: number
  matchMappingJson?: string
  sortOrder: number
  isDefault: boolean
  _enabled: boolean
  _weight: number
  _dirty: boolean
}

const configList = ref<ConfigRow[]>([])
const saving = ref(false)

const getMappingLabels = (row: ConfigRow): string[] => {
  try {
    const arr = JSON.parse(row.matchMappingJson || '[]')
    return arr.map((m: any) => `${m.resume_section}.${m.resume_field}`)
  } catch {
    return []
  }
}

const onToggle = (row: ConfigRow) => {
  row._dirty = true
}

const onWeightChange = (row: ConfigRow) => {
  row._dirty = true
}

const fetchConfigs = async () => {
  try {
    const res = await getMatchingConfigs('position')
    const raw: any = res
    const arr = Array.isArray(raw) ? raw : (raw?.data || raw?.items || [])
    configList.value = arr.map((c: any) => ({
      ...c,
      // 同时兼容 snake_case (Python) 和 camelCase
      id: c.id,
      configName: c.config_name || c.configName || '',
      entityType: c.entity_type || c.entityType || 'position',
      section: c.section || '',
      fieldKey: c.field_key || c.fieldKey || '',
      fieldLabel: c.field_label || c.fieldLabel || '',
      enabledStandardize: c.enabled_standardize ?? c.enabledStandardize ?? true,
      enabledMatch: c.enabled_match ?? c.enabledMatch ?? true,
      weight: c.weight ?? 0.3,
      isDefault: c.is_default ?? c.isDefault ?? false,
      _enabled: c.enabled_match ?? c.enabledMatch ?? true,
      _weight: Math.round((c.weight ?? 0.3) * 100),
      _dirty: false
    }))
  } catch {
    ElMessage.error('获取配置失败')
  }
}

const handleSaveAll = async () => {
  const dirty = configList.value.filter(r => r._dirty)
  if (!dirty.length) {
    ElMessage.info('没有需要保存的更改')
    return
  }

  saving.value = true
  try {
    for (const row of dirty) {
      await saveMatchingConfig({
        id: row.id,
        config_name: row.configName,
        entity_type: row.entityType,
        section: row.section,
        field_key: row.fieldKey,
        field_label: row.fieldLabel,
        enabled_standardize: row.enabledStandardize,
        enabled_match: row._enabled,
        weight: row._weight / 100,
        match_mapping: row.matchMappingJson
          ? JSON.parse(row.matchMappingJson)
          : [],
        sort_order: row.sortOrder,
        is_default: row.isDefault
      })
      row._dirty = false
    }
    ElMessage.success(`已保存 ${dirty.length} 条配置`)
  } catch {
    ElMessage.error('保存失败')
  } finally {
    saving.value = false
  }
}

const handleReset = async () => {
  try {
    await ElMessageBox.confirm(
      '将删除所有自定义配置并恢复系统默认值，是否继续？',
      '确认重置',
      { type: 'warning' }
    )
    await resetMatchingConfigs()
    ElMessage.success('已重置为默认配置')
    await fetchConfigs()
  } catch (err: any) {
    if (err !== 'cancel' && err?.message !== 'cancel') {
      ElMessage.error('重置失败')
    }
  }
}

onMounted(() => {
  fetchConfigs()
})
</script>

<style scoped>
.matching-config-page {
  max-width: 1100px;
}
.mb-16 {
  margin-bottom: 16px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.header-actions {
  display: flex;
  gap: 8px;
}
.weight-cell {
  padding: 0 8px;
}
.text-gray {
  color: #909399;
}
.mr-4 {
  margin-right: 4px;
}
.mb-4 {
  margin-bottom: 4px;
}
</style>
