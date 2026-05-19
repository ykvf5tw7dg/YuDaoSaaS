<template>
  <el-dialog
    :model-value="visible"
    title="推荐岗位"
    width="1100px"
    @update:model-value="handleDialogVisibleChange"
    @close="handleClose"
  >
    <!-- 匹配策略配置 -->
    <div v-if="showConfig" class="config-container">
      <div v-if="showConfigLoading" class="loading-container">
        <el-alert
          type="info"
          :closable="false"
          show-icon
          title="正在加载匹配配置..."
        />
        <div class="mt-20px text-center">
          <Icon icon="ep:loading" class="animate-spin" :style="{ fontSize: '48px' }" />
        </div>
      </div>
      <template v-else>
        <el-alert
          type="info"
          :closable="false"
          show-icon
          class="mb-15px"
          title="调整匹配策略权重后点击「开始匹配」进行岗位推荐"
        />
        
        <!-- 模板选择区域 -->
        <el-card shadow="never" class="template-card">
          <template #header>
            <div class="template-header">
              <span>匹配模板</span>
              <el-button 
                type="primary" 
                size="small" 
                :disabled="!hasValidWeights"
                @click="openSaveTemplateDialog"
              >
                <el-icon><Plus /></el-icon>
                保存为新模板
              </el-button>
            </div>
          </template>
          <div class="template-selector">
            <div class="template-selector-left">
              <el-select
                v-model="selectedCategory"
                placeholder="选择求职者类型"
                clearable
                style="width: 200px"
                @change="handleCategoryChange"
              >
                <el-option
                  v-for="dict in getStrDictOptions(DICT_TYPE.RECRUIT_JOBSEEKER_TYPE)"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </div>
            <div v-if="templateLoading" class="template-loading">
              <Icon icon="ep:loading" class="animate-spin" />
              <span>加载模板中...</span>
            </div>
            <div v-else-if="templateList.length > 0" class="template-list">
              <el-radio-group v-model="selectedTemplateId" @change="handleTemplateChange">
                <el-radio-button
                  v-for="tpl in templateList"
                  :key="tpl.id"
                  :value="tpl.id"
                >
                  {{ tpl.templateName }}
                  <el-tag v-if="tpl.isDefault" type="success" size="small" style="margin-left: 4px">默认</el-tag>
                </el-radio-button>
              </el-radio-group>
            </div>
            <div v-else class="template-empty">
              <el-empty description="暂无匹配模板，请手动调整权重" :image-size="60" />
            </div>
          </div>
        </el-card>

        <el-card shadow="never" class="config-card">
          <template #header>
            <div class="config-header">
              <span>匹配维度配置</span>
              <div class="config-header-right">
                <span :class="weightSumClass" class="weight-sum">
                  权重合计：{{ weightSum }}%（{{ weightSum === 100 ? '✓' : weightSum > 100 ? '超出上限' : '未满100%' }}）
                </span>
                <el-button type="primary" link size="small" @click="resetConfig">
                  {{ selectedTemplateId ? '恢复模板默认' : '恢复默认' }}
                </el-button>
              </div>
            </div>
          </template>
          <div class="config-list">
            <div
              v-for="item in matchingConfigs"
              :key="item.configName"
              class="config-item"
            >
              <div class="config-item-left">
                <el-switch
                  v-model="customEnabled[item.configName]"
                  size="small"
                  :disabled="item.isDefault"
                  @change="handleEnabledChange(item)"
                />
                <span class="config-label" :class="{ 'config-disabled': !customEnabled[item.configName] }">
                  {{ item.fieldLabel || item.configName }}
                </span>
              </div>
              <div class="config-item-right">
                <el-slider
                  v-model="customWeights[item.configName]"
                  :min="5"
                  :max="50"
                  :step="5"
                  :disabled="!customEnabled[item.configName]"
                  show-input
                  show-input-controls
                  size="small"
                  class="config-slider"
                />
                <span class="config-hint">权重越大匹配越看重该维度</span>
                <div v-if="dimensionValues[item.configName]?.length" class="dimension-values">
                  <el-tag
                    v-for="(v, vi) in dimensionValues[item.configName].slice(0, 6)"
                    :key="vi"
                    size="small"
                    type="info"
                    class="dim-tag"
                  >{{ v }}</el-tag>
                  <span v-if="dimensionValues[item.configName].length > 6" class="dim-more">
                    +{{ dimensionValues[item.configName].length - 6 }}
                  </span>
                </div>
                <span v-else-if="!dimensionLoading" class="dim-empty">未标准化，无数据</span>
              </div>
            </div>
          </div>
        </el-card>
      </template>
    </div>

    <!-- 加载中提示 -->
    <div v-if="!showConfig && loading" class="loading-container">
      <el-alert
        type="info"
        :closable="false"
        show-icon
        title="正在调用AI服务进行岗位匹配"
        description="如简历尚未标准化可能需要20-40秒，请稍候..."
      />
      <div class="mt-20px text-center">
        <Icon icon="ep:loading" class="animate-spin" :style="{ fontSize: '48px' }" />
      </div>
    </div>

    <!-- 匹配结果 -->
    <div v-else-if="matchResults.length > 0">
      <el-alert
        type="success"
        :closable="false"
        show-icon
        class="mb-15px"
        :title="`为「${resumeName}」找到 ${matchResults.length} 个匹配岗位`"
      />

      <el-table ref="tableRef" :data="matchResults" border @expand-change="onExpandChange">
        <el-table-column label="排名" width="80" align="center">
          <template #default="{ $index }">
            <el-tag
              v-if="$index === 0"
              type="success"
              size="small"
            >
              {{ $index + 1 }}
            </el-tag>
            <el-tag
              v-else-if="$index < 3"
              type="primary"
              size="small"
            >
              {{ $index + 1 }}
            </el-tag>
            <el-tag v-else size="small">{{ $index + 1 }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="岗位名称" prop="position_name" min-width="180" :show-overflow-tooltip="true">
          <template #default="{ row }">
            <el-button type="primary" link @click="openJobDetail(row.job_id)">
              {{ row.position_name }}
            </el-button>
          </template>
        </el-table-column>
        <el-table-column label="公司名称" min-width="160" :show-overflow-tooltip="true">
          <template #default="{ row }">
            {{ row.company_name || '-' }}
          </template>
        </el-table-column>
        <el-table-column label="匹配度" width="180" align="center">
          <template #default="{ row }">
            <div class="score-cell">
              <el-progress
                :percentage="Math.round((row.score || 0) * 100)"
                :color="getScoreColor(row.score || 0)"
                :stroke-width="16"
                :text-inside="true"
                style="width: 100%"
              />
              <!-- 跨行业提示 -->
              <el-tooltip
                v-if="row.is_cross_industry && row.cross_industry_note"
                :content="row.cross_industry_note"
                placement="top"
              >
                <el-icon class="cross-icon"><WarningFilled /></el-icon>
              </el-tooltip>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100" align="center">
          <template #default="{ row }">
            <el-button
              type="primary"
              link
              size="small"
              @click="toggleDetail(row.job_id)"
            >
              {{ expandedRows.has(row.job_id) ? '收起详情' : '展开详情' }}
            </el-button>
          </template>
        </el-table-column>

        <!-- 展开行：匹配详情 -->
        <el-table-column type="expand" width="1">
          <template #default="{ row }">
            <div class="match-details">
              <h4 class="detail-title">匹配维度详情</h4>
              <el-table :data="getMatchDetailsList(row)" border size="small">
                <el-table-column label="匹配维度" prop="dimension" min-width="160"/>
                <el-table-column label="权重" width="100" align="center">
                  <template #default="{ row: detail }">
                    {{ detail.weight != null ? Math.round(detail.weight * 100) + '%' : '-' }}
                  </template>
                </el-table-column>
                <el-table-column label="得分" width="100" align="center">
                  <template #default="{ row: detail }">
                    <span :style="{ color: getScoreTextColor(detail.score) }">
                      {{ detail.score != null ? Math.round(detail.score * 100) + '%' : '-' }}
                    </span>
                  </template>
                </el-table-column>
                <el-table-column label="匹配项数量" width="110" align="center" prop="match_count"/>
                <el-table-column label="最佳匹配" min-width="200" :show-overflow-tooltip="true">
                  <template #default="{ row: detail }">
                    {{ detail.bestMatch || '-' }}
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 无结果 -->
    <el-empty v-else-if="!loading && fetched" description="未找到匹配的岗位" />

    <template #footer>
      <el-button @click="handleClose">关闭</el-button>
      <el-button
        v-if="showConfig && !showConfigLoading"
        type="primary"
        @click="startMatching"
      >
        开始匹配
      </el-button>
      <template v-if="matchResults.length > 0">
        <el-button
          type="warning"
          @click="goBackToConfig"
        >
          重新配置
        </el-button>
        <el-button
          type="primary"
          @click="handleRetry"
        >
          重新匹配
        </el-button>
      </template>
    </template>

    <JobDetailDialog
      :visible="jobDetailDialogVisible"
      :job-id="currentJobDetailId"
      @close="jobDetailDialogVisible = false; currentJobDetailId = undefined"
    />

    <!-- 保存为新模板对话框 -->
    <el-dialog
      v-model="saveTemplateDialogVisible"
      title="保存为新模板"
      width="400px"
      append-to-body
    >
      <el-form label-width="80px">
        <el-form-item label="模板名称" required>
          <el-input
            v-model="newTemplateName"
            placeholder="请输入模板名称"
            maxlength="50"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="分类标签">
          <el-tag type="info">
            {{ getStrDictOptions(DICT_TYPE.RECRUIT_JOBSEEKER_TYPE).find(d => d.value === selectedCategory)?.label || selectedCategory || '未选择' }}
          </el-tag>
        </el-form-item>
        <el-form-item label="描述">
          <el-input
            v-model="newTemplateDesc"
            type="textarea"
            placeholder="请输入模板描述（可选）"
            maxlength="200"
            show-word-limit
            :rows="3"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="saveTemplateDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveAsTemplate">保存</el-button>
      </template>
    </el-dialog>
  </el-dialog>
</template>

<script setup lang="ts">
import { reactive, ref, computed, watch } from 'vue'
import { ElMessage, ElProgress, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import type { ElTable } from 'element-plus'
import { WarningFilled } from '@element-plus/icons-vue'
import { matchPositions, getMatchingConfigs, getResumeDimensionSummary } from '@/api/recruit/resume'
import type { PositionMatchResult, MatchingConfigItem } from '@/api/recruit/resume/types'
import { getMatchTemplateListByCategory, createMatchTemplate } from '@/api/recruit/matchTemplate'
import type { MatchTemplate } from '@/api/recruit/matchTemplate/types'
import JobDetailDialog from '@/views/recruit/components/JobDetailDialog.vue'
import { DICT_TYPE, getStrDictOptions } from '@/utils/dict'

interface Props {
  visible: boolean
  resumeId: number | undefined
}

const props = defineProps<Props>()
const emit = defineEmits<{
  close: []
}>()

const loading = ref(false)
const fetched = ref(false)
const matchResults = ref<PositionMatchResult[]>([])
const resumeName = ref('')
const tableRef = ref<InstanceType<typeof ElTable>>()
const expandedRows = ref<Set<number>>(new Set())
const jobDetailDialogVisible = ref(false)
const currentJobDetailId = ref<number>()

// ======= 匹配策略配置 =======
const showConfig = ref(true)
const showConfigLoading = ref(false)
const matchingConfigs = ref<MatchingConfigItem[]>([])
const customWeights = reactive<Record<string, number>>({})
const customEnabled = reactive<Record<string, boolean>>({})
const dimensionValues = ref<Record<string, string[]>>({})  // configName → values[]
const dimensionLoading = ref(false)

// ======= 模板选择功能 =======
const selectedCategory = ref<string>('')
const templateList = ref<MatchTemplate[]>([])
const selectedTemplateId = ref<number | undefined>()
const templateLoading = ref(false)
const originalTemplateWeights = ref<Record<string, number> | null>(null)  // 模板原始权重（注意：后端暂不支持）
const saveTemplateDialogVisible = ref(false)
const newTemplateName = ref('')
const newTemplateDesc = ref('')

// 已启用的权重合计（百分比）
const weightSum = computed(() => {
  let sum = 0
  for (const item of matchingConfigs.value) {
    if (customEnabled[item.configName]) {
      sum += customWeights[item.configName] ?? 0
    }
  }
  return sum
})

const weightSumClass = computed(() => ({
  'weight-sum-ok': weightSum.value === 100,
  'weight-sum-warn': weightSum.value > 100,
  'weight-sum-info': weightSum.value < 100
}))

// 权重是否有效（总和等于100）
const hasValidWeights = computed(() => weightSum.value === 100)

const buildWeightsPayload = (): Record<string, number> => {
  const weights: Record<string, number> = {}
  for (const item of matchingConfigs.value) {
    const name = item.configName
    if (customEnabled[name]) {
      // 滑块值是百分比（5-50），转换为小数（0.05-0.50）
      weights[name] = (customWeights[name] ?? item.weight) / 100
    }
  }
  return weights
}

const openJobDetail = (jobId: number) => {
  currentJobDetailId.value = jobId
  jobDetailDialogVisible.value = true
}

interface MatchDetailRow {
  dimension: string
  weight?: number
  score?: number
  match_count?: number
  bestMatch?: string
}

const getMatchDetailsList = (row: PositionMatchResult): MatchDetailRow[] => {
  if (!row.match_details) return []
  return Object.entries(row.match_details).map(([key, value]) => ({
    dimension: key,
    weight: value.weight,
    score: value.score,
    match_count: value.match_count,
    bestMatch: value.matched_items?.[0]?.matched_text || ''
  }))
}

const getScoreColor = (score: number) => {
  if (score >= 0.8) return '#67c23a'
  if (score >= 0.6) return '#e6a23c'
  return '#f56c6c'
}

const getScoreTextColor = (score: number | undefined) => {
  if (score == null) return ''
  if (score >= 0.8) return '#67c23a'
  if (score >= 0.6) return '#e6a23c'
  return '#f56c6c'
}

const toggleDetail = (jobId: number) => {
  const row = matchResults.value.find(r => r.job_id === jobId)
  if (!row) return
  tableRef.value?.toggleRowExpansion(row)
}

const onExpandChange = (_row: PositionMatchResult, rows: PositionMatchResult[]) => {
  expandedRows.value.clear()
  rows.forEach(r => expandedRows.value.add(r.job_id))
}

const fetchMatchResults = async () => {
  if (!props.resumeId) {
    ElMessage.warning('简历ID不存在')
    return
  }

  loading.value = true
  fetched.value = false
  expandedRows.value.clear()

  try {
    const weights = buildWeightsPayload()
    const res = await matchPositions(props.resumeId, 10, true, weights)
    matchResults.value = res.results || []
    resumeName.value = res.resume_name || ''
    fetched.value = true
  } catch (error: any) {
    ElMessage.error(error?.message || '岗位匹配失败')
  } finally {
    loading.value = false
  }
}

// ======= 匹配策略配置操作 =======
const loadConfigs = async () => {
  showConfigLoading.value = true
  try {
    const res = await getMatchingConfigs('position')
    // res 可能是直接数组、{ code: 0, data: { items: [...] } } 或 { items: [...] }
    const raw: any = res
    const rawList: any[] = Array.isArray(raw) ? raw
      : (raw?.data?.items || raw?.data || raw?.items || [])
    // Python 返回 snake_case，前端类型用 camelCase，做字段映射
    const configs: MatchingConfigItem[] = rawList.map((item: any) => ({
      id: item.id,
      configName: item.config_name || item.configName || '',
      entityType: item.entity_type || item.entityType || 'position',
      section: item.section || '',
      fieldKey: item.field_key || item.fieldKey || '',
      fieldLabel: item.field_label || item.fieldLabel || '',
      enabledStandardize: item.enabled_standardize ?? item.enabledStandardize ?? true,
      enabledMatch: item.enabled_match ?? item.enabledMatch ?? true,
      weight: item.weight ?? 0.3,
      matchMappingJson: item.match_mapping_json ?? item.matchMappingJson ?? '',
      sortOrder: item.sort_order ?? item.sortOrder ?? 0,
      isDefault: item.is_default ?? item.isDefault ?? false,
      creator: item.creator || '',
      createTime: item.create_time || item.createTime || '',
      updater: item.updater || '',
      updateTime: item.update_time || item.updateTime || ''
    }))
    matchingConfigs.value = configs
    // 初始化自定义权重和启用状态
    const weights: Record<string, number> = {}
    const enabled: Record<string, boolean> = {}
    for (const item of configs) {
      // DB 存小数 (0.3)，滑块用百分比 (30)，×100 转换
      weights[item.configName] = Math.round(item.weight * 100)
      enabled[item.configName] = item.enabledMatch
    }
    // 初始化自定义权重和启用状态
    Object.keys(customWeights).forEach(k => delete customWeights[k])
    Object.keys(customEnabled).forEach(k => delete customEnabled[k])
    Object.assign(customWeights, weights)
    Object.assign(customEnabled, enabled)
  } catch (error: any) {
    ElMessage.error(error?.message || '加载匹配配置失败')
  } finally {
    showConfigLoading.value = false
  }
}

// ======= 模板选择操作 =======
const loadTemplates = async (category?: string) => {
  templateLoading.value = true
  try {
    const res = await getMatchTemplateListByCategory(category)
    const raw: any = res
    const list: MatchTemplate[] = raw?.data || raw || []
    templateList.value = list
    // 如果有默认模板，自动选择
    const defaultTpl = list.find(t => t.isDefault)
    if (defaultTpl?.id) {
      selectedTemplateId.value = defaultTpl.id
      applyTemplateWeights(defaultTpl)
    } else if (list.length > 0 && list[0].id) {
      selectedTemplateId.value = list[0].id
      applyTemplateWeights(list[0])
    }
  } catch (error: any) {
    // 静默失败，不影响主流程
    templateList.value = []
  } finally {
    templateLoading.value = false
  }
}

const handleCategoryChange = async (category: string) => {
  selectedTemplateId.value = undefined
  originalTemplateWeights.value = null
  await loadTemplates(category)
}

const handleTemplateChange = (templateId: number) => {
  const tpl = templateList.value.find(t => t.id === templateId)
  if (tpl) {
    applyTemplateWeights(tpl)
  }
}

const applyTemplateWeights = (template: MatchTemplate) => {
  // 注意：后端模板暂不支持 weightConfig 字段，此功能需要后端扩展
  // 当前仅用于展示模板名称
  ElMessage.success(`已选择模板「${template.templateName}」`)
}

const openSaveTemplateDialog = () => {
  if (!hasValidWeights.value) {
    ElMessage.warning('权重合计必须为100%才能保存为模板')
    return
  }
  saveTemplateDialogVisible.value = true
  newTemplateName.value = ''
  newTemplateDesc.value = ''
}

const saveAsTemplate = async () => {
  if (!newTemplateName.value.trim()) {
    ElMessage.warning('请输入模板名称')
    return
  }
  if (!selectedCategory.value) {
    ElMessage.warning('请先选择求职者类型分类')
    return
  }
  
  try {
    // 收集当前权重配置
    const weightConfig: Record<string, number> = {}
    for (const item of matchingConfigs.value) {
      if (customEnabled[item.configName]) {
        // 滑块值是百分比，转为小数存储
        weightConfig[item.configName] = (customWeights[item.configName] ?? 0) / 100
      } else {
        weightConfig[item.configName] = 0
      }
    }
    
    await createMatchTemplate({
      templateName: newTemplateName.value.trim(),
      categoryTag: selectedCategory.value,
      description: newTemplateDesc.value.trim()
    })
    
    ElMessage.success('模板保存成功')
    saveTemplateDialogVisible.value = false
    // 重新加载模板列表
    await loadTemplates(selectedCategory.value)
  } catch (error: any) {
    ElMessage.error(error?.message || '保存模板失败')
  }
}

const startMatching = () => {
  // 校验权重总和
  if (weightSum.value > 100) {
    ElMessage.warning(`权重合计 ${weightSum.value}%，已超过 100% 上限，请调整后再匹配`)
    return
  }
  showConfig.value = false
  fetchMatchResults()
}

const goBackToConfig = () => {
  matchResults.value = []
  resumeName.value = ''
  expandedRows.value = new Set()
  fetched.value = false
  showConfig.value = true
}

const resetConfig = () => {
  // 如果选中了模板，恢复模板的原始权重
  if (selectedTemplateId.value && originalTemplateWeights.value) {
    const newWeights: Record<string, number> = {}
    const newEnabled: Record<string, boolean> = {}
    for (const item of matchingConfigs.value) {
      const configWeight = originalTemplateWeights.value[item.configName]
      if (configWeight != null) {
        newWeights[item.configName] = Math.round(configWeight * 100)
        newEnabled[item.configName] = configWeight > 0
      } else {
        newWeights[item.configName] = Math.round(item.weight * 100)
        newEnabled[item.configName] = item.enabledMatch
      }
    }
    Object.keys(customWeights).forEach(k => delete customWeights[k])
    Object.keys(customEnabled).forEach(k => delete customEnabled[k])
    Object.assign(customWeights, newWeights)
    Object.assign(customEnabled, newEnabled)
    ElMessage.success('已恢复模板默认配置')
  } else {
    // 恢复系统默认权重
    const newWeights: Record<string, number> = {}
    const newEnabled: Record<string, boolean> = {}
    for (const item of matchingConfigs.value) {
      newWeights[item.configName] = Math.round(item.weight * 100)
      newEnabled[item.configName] = item.enabledMatch
    }
    Object.keys(customWeights).forEach(k => delete customWeights[k])
    Object.keys(customEnabled).forEach(k => delete customEnabled[k])
    Object.assign(customWeights, newWeights)
    Object.assign(customEnabled, newEnabled)
    ElMessage.success('已恢复默认配置')
  }
}

const handleEnabledChange = (item: MatchingConfigItem) => {
  // 切换启用状态时不做额外处理，slider 通过 :disabled 联动
}

const handleRetry = () => {
  fetchMatchResults()
}

const handleDialogVisibleChange = (value: boolean) => {
  if (!value) {
    emit('close')
  }
}

const handleClose = () => {
  matchResults.value = []
  resumeName.value = ''
  expandedRows.value = new Set()
  fetched.value = false
  showConfig.value = true
  // 清理模板相关状态
  selectedCategory.value = ''
  templateList.value = []
  selectedTemplateId.value = undefined
  originalTemplateWeights.value = null
  emit('close')
}

watch(() => props.visible, async (newVal) => {
  if (newVal) {
    showConfig.value = true
    loadConfigs()
    loadDimensions()
    // 加载模板列表（不指定分类，加载全部）
    loadTemplates()
  }
})

const loadDimensions = async () => {
  if (!props.resumeId) return
  dimensionLoading.value = true
  try {
    const res = await getResumeDimensionSummary(props.resumeId) as any
    // 后端返回扁平结构: { "核心技能": [...], "技术栈": [...] }
    const data = res?.data || res
    if (data && Object.keys(data).length > 0) {
      const vals: Record<string, string[]> = {}
      for (const [name, value] of Object.entries(data)) {
        // 值可能是数组或字符串，统一转为数组
        if (Array.isArray(value)) {
          vals[name] = value
        } else if (value && typeof value === 'string') {
          vals[name] = [value]
        } else if (value) {
          vals[name] = [String(value)]
        }
      }
      dimensionValues.value = vals
    }
  } catch {
    // 静默失败，维度数据仅辅助展示
  } finally {
    dimensionLoading.value = false
  }
}
</script>

<style scoped>
.loading-container {
  padding: 20px 0;
}

.mt-20px {
  margin-top: 20px;
}

.mb-15px {
  margin-bottom: 15px;
}

.match-details {
  padding: 16px 24px;
  background: #fafafa;
}

.detail-title {
  margin: 0 0 12px;
  font-size: 14px;
  color: #303133;
}
.score-cell {
  display: flex;
  align-items: center;
  gap: 4px;
}
.cross-icon {
  color: #e6a23c;
  font-size: 16px;
  cursor: help;
  flex-shrink: 0;
}
.calibrate-btn {
  flex-shrink: 0;
  font-size: 12px;
}
.calibrate-row {
  margin-top: 8px;
  display: flex;
  align-items: center;
  gap: 6px;
  justify-content: center;
}
.cal-input {
  width: 110px;
}

/* ======= 匹配策略配置样式 ======= */
.config-container {
  padding: 0 0 20px;
}

.config-card {
  margin-top: 10px;
}

.config-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.config-header-right {
  display: flex;
  align-items: center;
  gap: 16px;
}

.weight-sum {
  font-size: 13px;
  font-weight: 500;
  padding: 2px 8px;
  border-radius: 4px;
}

.weight-sum-ok {
  color: #67c23a;
  background: #f0f9eb;
}

.weight-sum-warn {
  color: #f56c6c;
  background: #fef0f0;
}

.weight-sum-info {
  color: #909399;
  background: #f4f4f5;
}

.config-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.config-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 8px 12px;
  background: #fafafa;
  border-radius: 6px;
}

.config-item-left {
  display: flex;
  align-items: center;
  gap: 10px;
  min-width: 180px;
}

.config-label {
  font-size: 14px;
  color: #303133;
}

.config-disabled {
  color: #c0c4cc;
}

.config-item-right {
  flex: 1;
  max-width: 400px;
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.config-hint {
  font-size: 11px;
  color: #909399;
}

.config-slider {
  width: 100%;
}

.dimension-values {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
  margin-top: 2px;
}

.dim-tag {
  font-size: 11px;
}

.dim-more {
  font-size: 11px;
  color: #909399;
  line-height: 22px;
}

.dim-empty {
  font-size: 11px;
  color: #c0c4cc;
}

/* ======= 模板选择样式 ======= */
.template-card {
  margin-bottom: 15px;
}

.template-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.template-selector {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  align-items: center;
}

.template-selector-left {
  display: flex;
  align-items: center;
  gap: 8px;
}

.template-loading {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #909399;
  font-size: 13px;
}

.template-list {
  flex: 1;
  min-width: 300px;
}

.template-empty {
  flex: 1;
  min-width: 200px;
}
</style>
