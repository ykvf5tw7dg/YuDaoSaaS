<template>
  <el-dialog
    :model-value="visible"
    :title="`${companyName} - AI解读分析`"
    width="80%"
    top="5vh"
    @update:model-value="$emit('close')"
    @close="handleClose"
  >
    <div v-loading="loading" class="analysis-container">
      <div v-if="analysisData" class="analysis-content">
        <!-- 元数据 -->
        <el-card shadow="never" class="section-card">
          <template #header>
            <div class="card-header">
              <span>分析信息</span>
            </div>
          </template>
          <div class="metadata">
            <div class="metadata-item">
              <span class="label">分析时间：</span>
              <span class="value">{{ formatTimestamp(analysisData.analysis_data._metadata.analysis_timestamp) }}</span>
            </div>
            <div class="metadata-item">
              <span class="label">分析类型：</span>
              <span class="value">{{ analysisData.analysis_data._metadata.analysis_type }}</span>
            </div>
            <div class="metadata-item">
              <span class="label">数据来源：</span>
              <span class="value">{{ analysisData.analysis_data._metadata.data_source }}</span>
            </div>
          </div>
        </el-card>

        <!-- 人才规格描述 -->
        <el-card shadow="never" class="section-card">
          <template #header>
            <div class="card-header">
              <span>人才规格描述</span>
            </div>
          </template>
          <div class="talent-spec">
            <div class="spec-item" v-for="(value, key) in analysisData.analysis_data.人才规格描述" :key="key">
              <span class="spec-label">{{ key }}：</span>
              <span class="spec-value">{{ value }}</span>
            </div>
          </div>
        </el-card>

        <!-- 公司分析 -->
        <el-card shadow="never" class="section-card">
          <template #header>
            <div class="card-header">
              <span>公司分析</span>
            </div>
          </template>
          <div class="company-analysis">
            <div class="analysis-item" v-for="(value, key) in analysisData.analysis_data.公司分析" :key="key">
              <span class="analysis-label">{{ key }}：</span>
              <span class="analysis-value">{{ value }}</span>
            </div>
          </div>
        </el-card>

        <!-- 匹配人才画像 -->
        <el-card shadow="never" class="section-card">
          <template #header>
            <div class="card-header">
              <span>匹配人才画像</span>
            </div>
          </template>
          <div class="talent-profile">
            <div class="profile-item">
              <span class="profile-label">文化适配度：</span>
              <span class="profile-value">{{ analysisData.analysis_data.匹配人才画像.文化适配度 }}</span>
            </div>
            <div class="profile-item">
              <span class="profile-label">核心技能要求：</span>
              <div class="skills-list">
                <el-tag
                  v-for="skill in analysisData.analysis_data.匹配人才画像.核心技能要求"
                  :key="skill"
                  type="primary"
                  size="small"
                  class="skill-tag"
                >
                  {{ skill }}
                </el-tag>
              </div>
            </div>
            <div class="profile-item">
              <span class="profile-label">理想人才类型：</span>
              <span class="profile-value">{{ analysisData.analysis_data.匹配人才画像.理想人才类型 }}</span>
            </div>
            <div class="profile-item">
              <span class="profile-label">经验背景偏好：</span>
              <div class="experience-list">
                <el-tag
                  v-for="exp in analysisData.analysis_data.匹配人才画像.经验背景偏好"
                  :key="exp"
                  type="success"
                  size="small"
                  class="experience-tag"
                >
                  {{ exp }}
                </el-tag>
              </div>
            </div>
            <div class="profile-item">
              <span class="profile-label">软技能要求：</span>
              <div class="soft-skills-list">
                <el-tag
                  v-for="skill in analysisData.analysis_data.匹配人才画像.软技能要求"
                  :key="skill"
                  type="warning"
                  size="small"
                  class="soft-skill-tag"
                >
                  {{ skill }}
                </el-tag>
              </div>
            </div>
          </div>
        </el-card>

        <!-- 岗位匹配建议 -->
        <el-card shadow="never" class="section-card">
          <template #header>
            <div class="card-header">
              <span>岗位匹配建议</span>
            </div>
          </template>
          <div class="position-suggestions">
            <div class="suggestion-item">
              <span class="suggestion-label">发展空间：</span>
              <span class="suggestion-value">{{ analysisData.analysis_data.岗位匹配建议.发展空间 }}</span>
            </div>
            <div class="suggestion-item">
              <span class="suggestion-label">成长路径：</span>
              <span class="suggestion-value">{{ analysisData.analysis_data.岗位匹配建议.成长路径 }}</span>
            </div>
            <div class="suggestion-item">
              <span class="suggestion-label">技能优先级：</span>
              <div class="priority-list">
                <el-tag
                  v-for="(skill, index) in analysisData.analysis_data.岗位匹配建议.技能优先级"
                  :key="skill"
                  :type="getPriorityType(index)"
                  size="small"
                  class="priority-tag"
                >
                  {{ index + 1 }}. {{ skill }}
                </el-tag>
              </div>
            </div>
            <div class="suggestion-item">
              <span class="suggestion-label">推荐岗位：</span>
              <div class="positions-list">
                <el-tag
                  v-for="position in analysisData.analysis_data.岗位匹配建议.推荐岗位"
                  :key="position"
                  type="info"
                  size="small"
                  class="position-tag"
                >
                  {{ position }}
                </el-tag>
              </div>
            </div>
          </div>
        </el-card>

        <!-- 招聘策略建议 -->
        <el-card shadow="never" class="section-card">
          <template #header>
            <div class="card-header">
              <span>招聘策略建议</span>
            </div>
          </template>
          <div class="recruitment-strategy">
            <div class="strategy-item">
              <span class="strategy-label">入职引导：</span>
              <span class="strategy-value">{{ analysisData.analysis_data.招聘策略建议.入职引导 }}</span>
            </div>
            <div class="strategy-item">
              <span class="strategy-label">招聘渠道：</span>
              <div class="channels-list">
                <el-tag
                  v-for="channel in analysisData.analysis_data.招聘策略建议.招聘渠道"
                  :key="channel"
                  type="primary"
                  size="small"
                  class="channel-tag"
                >
                  {{ channel }}
                </el-tag>
              </div>
            </div>
            <div class="strategy-item">
              <span class="strategy-label">评估标准：</span>
              <div class="criteria-list">
                <el-tag
                  v-for="criterion in analysisData.analysis_data.招聘策略建议.评估标准"
                  :key="criterion"
                  type="success"
                  size="small"
                  class="criterion-tag"
                >
                  {{ criterion }}
                </el-tag>
              </div>
            </div>
            <div class="strategy-item">
              <span class="strategy-label">面试重点：</span>
              <div class="interview-list">
                <el-tag
                  v-for="focus in analysisData.analysis_data.招聘策略建议.面试重点"
                  :key="focus"
                  type="warning"
                  size="small"
                  class="focus-tag"
                >
                  {{ focus }}
                </el-tag>
              </div>
            </div>
          </div>
        </el-card>

        <!-- 研发需求分析 -->
        <el-card shadow="never" class="section-card">
          <template #header>
            <div class="card-header">
              <span>研发需求分析</span>
            </div>
          </template>
          <div class="rd-analysis">
            <div class="rd-item">
              <span class="rd-label">创新方向：</span>
              <div class="innovation-list">
                <el-tag
                  v-for="direction in analysisData.analysis_data.研发需求分析.创新方向"
                  :key="direction"
                  type="primary"
                  size="small"
                  class="innovation-tag"
                >
                  {{ direction }}
                </el-tag>
              </div>
            </div>
            <div class="rd-item">
              <span class="rd-label">技术挑战：</span>
              <div class="challenge-list">
                <el-tag
                  v-for="challenge in analysisData.analysis_data.研发需求分析.技术挑战"
                  :key="challenge"
                  type="danger"
                  size="small"
                  class="challenge-tag"
                >
                  {{ challenge }}
                </el-tag>
              </div>
            </div>
            <div class="rd-item">
              <span class="rd-label">核心技术栈：</span>
              <div class="tech-stack-list">
                <el-tag
                  v-for="tech in analysisData.analysis_data.研发需求分析.核心技术栈"
                  :key="tech"
                  type="success"
                  size="small"
                  class="tech-tag"
                >
                  {{ tech }}
                </el-tag>
              </div>
            </div>
            <div class="rd-item">
              <span class="rd-label">研发重点：</span>
              <div class="focus-list">
                <el-tag
                  v-for="focus in analysisData.analysis_data.研发需求分析.研发重点"
                  :key="focus"
                  type="warning"
                  size="small"
                  class="rd-focus-tag"
                >
                  {{ focus }}
                </el-tag>
              </div>
            </div>
          </div>
        </el-card>

        <!-- 竞争力分析 -->
        <el-card shadow="never" class="section-card">
          <template #header>
            <div class="card-header">
              <span>竞争力分析</span>
            </div>
          </template>
          <div class="competitiveness">
            <div class="comp-item" v-for="(value, key) in analysisData.analysis_data.竞争力分析" :key="key">
              <span class="comp-label">{{ key }}：</span>
              <span class="comp-value">{{ value }}</span>
            </div>
          </div>
        </el-card>
      </div>
    </div>
  </el-dialog>
</template>

<script lang="ts">
import { defineComponent, PropType } from 'vue'
import type { CompanyAnalysisResponse } from '@/api/recruit/company/types'

export default defineComponent({
  name: 'CompanyAnalysisDialog',
  props: {
    visible: {
      type: Boolean,
      required: true
    },
    loading: {
      type: Boolean,
      default: false
    },
    companyName: {
      type: String,
      default: ''
    },
    analysisData: {
      type: Object as PropType<CompanyAnalysisResponse | null>,
      default: null
    }
  },
  emits: ['close'],
  setup(props, { emit }) {
    const handleClose = () => {
      emit('close')
    }

    const formatTimestamp = (timestamp: string) => {
      try {
        const date = new Date(timestamp)
        return date.toLocaleString('zh-CN')
      } catch {
        return timestamp
      }
    }

    const getPriorityType = (index: number) => {
      const types = ['danger', 'warning', 'primary', 'success', 'info']
      return types[index] || 'info'
    }

    return {
      handleClose,
      formatTimestamp,
      getPriorityType
    }
  }
})
</script>

<style scoped>
.analysis-container {
  max-height: 70vh;
  overflow-y: auto;
}

.section-card {
  margin-bottom: 16px;
}

.card-header {
  font-weight: bold;
  color: #409EFF;
}

.metadata {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.metadata-item,
.spec-item,
.analysis-item,
.profile-item,
.suggestion-item,
.strategy-item,
.rd-item,
.comp-item {
  margin-bottom: 8px;
}

.label,
.spec-label,
.analysis-label,
.profile-label,
.suggestion-label,
.strategy-label,
.rd-label,
.comp-label {
  font-weight: bold;
  color: #606266;
  margin-right: 8px;
}

.value,
.spec-value,
.analysis-value,
.profile-value,
.suggestion-value,
.strategy-value,
.rd-value,
.comp-value {
  color: #303133;
}

.skills-list,
.experience-list,
.soft-skills-list,
.priority-list,
.positions-list,
.channels-list,
.criteria-list,
.interview-list,
.innovation-list,
.challenge-list,
.tech-stack-list,
.focus-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-top: 4px;
}

.skill-tag,
.experience-tag,
.soft-skill-tag,
.priority-tag,
.position-tag,
.channel-tag,
.criterion-tag,
.focus-tag,
.innovation-tag,
.challenge-tag,
.tech-tag,
.rd-focus-tag {
  margin: 2px;
}
</style>
