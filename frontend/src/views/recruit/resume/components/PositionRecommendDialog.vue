<template>
  <el-dialog
    :model-value="visible"
    title="推荐岗位"
    width="1100px"
    @update:model-value="handleDialogVisibleChange"
    @close="handleClose"
  >
    <!-- 加载中提示 -->
    <div v-if="loading" class="loading-container">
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
        <el-table-column label="匹配度" width="240" align="center">
          <template #default="{ row }">
            <div class="score-cell">
              <el-progress
                :percentage="Math.round(getDisplayScore(row) * 100)"
                :color="getScoreColor(getDisplayScore(row))"
                :stroke-width="16"
                :text-inside="true"
              />
              <!-- 跨行业提示 -->
              <el-tooltip
                v-if="row.is_cross_industry && row.cross_industry_note"
                :content="row.cross_industry_note"
                placement="top"
              >
                <el-icon class="cross-icon"><WarningFilled /></el-icon>
              </el-tooltip>
              <!-- 校准按钮 -->
              <el-button
                v-if="!calibratingJobId || calibratingJobId !== row.job_id"
                type="primary"
                link
                size="small"
                class="calibrate-btn"
                @click="startCalibrate(row)"
              >
                {{ row.is_calibrated ? '✏️' : '校准' }}
              </el-button>
            </div>
            <!-- 校准编辑行 -->
            <div v-if="calibratingJobId === row.job_id" class="calibrate-row">
              <el-input-number
                v-model="calibrateValue"
                :min="0"
                :max="100"
                :step="5"
                size="small"
                controls-position="right"
                class="cal-input"
              />
              <el-button type="primary" size="small" :loading="calibrating" @click="confirmCalibrate(row)">
                确认
              </el-button>
              <el-button size="small" @click="cancelCalibrate">取消</el-button>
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
        v-if="matchResults.length > 0"
        type="primary"
        @click="handleRetry"
      >
        重新匹配
      </el-button>
    </template>

    <JobDetailDialog
      :visible="jobDetailDialogVisible"
      :job-id="currentJobDetailId"
      @close="jobDetailDialogVisible = false; currentJobDetailId = undefined"
    />
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { ElMessage } from 'element-plus'
import type { ElTable } from 'element-plus'
import { WarningFilled } from '@element-plus/icons-vue'
import { matchPositions, saveCalibration } from '@/api/recruit/resume'
import type { PositionMatchResult } from '@/api/recruit/resume/types'
import JobDetailDialog from '@/views/recruit/components/JobDetailDialog.vue'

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
    const res = await matchPositions(props.resumeId, 10, true)
    matchResults.value = res.results || []
    resumeName.value = res.resume_name || ''
    fetched.value = true
  } catch (error: any) {
    ElMessage.error(error?.message || '岗位匹配失败')
  } finally {
    loading.value = false
  }
}

const handleRetry = () => {
  fetchMatchResults()
}

// ======= 校准 & 跨行业 =======
const calibrating = ref(false)
const calibratingJobId = ref<number | null>(null)
const calibrateValue = ref(50)

const getDisplayScore = (row: PositionMatchResult): number => {
  return row.calibrated_score ?? row.score
}

const startCalibrate = (row: PositionMatchResult) => {
  calibratingJobId.value = row.job_id
  const current = row.calibrated_score ?? row.score
  calibrateValue.value = Math.round(current * 100)
}

const cancelCalibrate = () => {
  calibratingJobId.value = null
}

const confirmCalibrate = async (row: PositionMatchResult) => {
  calibrating.value = true
  try {
    const newScore = calibrateValue.value / 100
    await saveCalibration({
      resume_id: props.resumeId,
      job_id: row.job_id,
      calibrated_score: newScore
    })
    row.calibrated_score = newScore
    row.is_calibrated = true
    ElMessage.success('校准保存成功')
    calibratingJobId.value = null
  } catch {
    ElMessage.error('校准保存失败')
  } finally {
    calibrating.value = false
  }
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
  emit('close')
}

watch(() => props.visible, async (newVal) => {
  if (newVal) {
    fetchMatchResults()
  }
})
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
</style>
