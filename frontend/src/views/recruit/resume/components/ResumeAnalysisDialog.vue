<template>
  <el-dialog
    :model-value="visible"
    :title="`${resumeName} - AI解读分析`"
    width="80%"
    top="5vh"
    @update:model-value="$emit('close')"
    @close="handleClose"
  >
    <div v-loading="loading" class="analysis-container">
      <div v-if="analysisData" class="analysis-content">
        <el-tabs type="border-card" class="analysis-tabs">
          <!-- 基本信息标签页 -->
          <el-tab-pane label="基本信息">
            <div class="tab-content">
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
                    <span class="value">{{ formatTimestamp(analysisData.Metadata.analysis_timestamp) }}</span>
                  </div>
                  <div class="metadata-item">
                    <span class="label">分析类型：</span>
                    <span class="value">{{ analysisData.Metadata.analysis_type }}</span>
                  </div>
                  <div class="metadata-item">
                    <span class="label">数据来源：</span>
                    <span class="value">{{ analysisData.Metadata.data_source }}</span>
                  </div>
                  <div class="metadata-item">
                    <span class="label">分析版本：</span>
                    <span class="value">{{ analysisData.Metadata.analysis_version }}</span>
                  </div>
                </div>
              </el-card>

              <!-- 基本信息摘要 -->
              <el-card shadow="never" class="section-card">
                <template #header>
                  <div class="card-header">
                    <span>基本信息摘要</span>
                  </div>
                </template>
                <div class="basic-info">
                  <div class="info-item" v-for="(value, key) in analysisData.基本信息摘要" :key="key">
                    <span class="info-label">{{ key }}：</span>
                    <span class="info-value">{{ value }}</span>
                  </div>
                </div>
              </el-card>
            </div>
          </el-tab-pane>

          <!-- 能力与经验标签页 -->
          <el-tab-pane label="能力与经验">
            <div class="tab-content">
              <!-- 能力评估 -->
              <el-card shadow="never" class="section-card">
                <template #header>
                  <div class="card-header">
                    <span>能力评估</span>
                  </div>
                </template>
                <div class="ability-assessment">
                  <div class="ability-item">
                    <span class="ability-label">核心技能：</span>
                    <div class="skills-list">
                      <el-tag
                        v-for="skill in analysisData.能力评估.核心技能"
                        :key="skill"
                        type="primary"
                        size="small"
                        class="skill-tag"
                      >
                        {{ skill }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="ability-item">
                    <span class="ability-label">软技能：</span>
                    <div class="soft-skills-list">
                      <el-tag
                        v-for="skill in analysisData.能力评估.软技能"
                        :key="skill"
                        type="success"
                        size="small"
                        class="soft-skill-tag"
                      >
                        {{ skill }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="ability-item">
                    <span class="ability-label">技术栈：</span>
                    <div class="tech-stack-list">
                      <el-tag
                        v-for="tech in analysisData.能力评估.技术栈"
                        :key="tech"
                        type="warning"
                        size="small"
                        class="tech-tag"
                      >
                        {{ tech }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="ability-item">
                    <span class="ability-label">语言能力：</span>
                    <div class="language-list">
                      <el-tag
                        v-for="lang in analysisData.能力评估.语言能力"
                        :key="lang"
                        type="info"
                        size="small"
                        class="language-tag"
                      >
                        {{ lang }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="ability-item">
                    <span class="ability-label">证书资质：</span>
                    <div class="certificate-list">
                      <el-tag
                        v-for="cert in analysisData.能力评估.证书资质"
                        :key="cert"
                        type="danger"
                        size="small"
                        class="certificate-tag"
                      >
                        {{ cert }}
                      </el-tag>
                    </div>
                  </div>
                </div>
              </el-card>

              <!-- 经验分析 -->
              <el-card shadow="never" class="section-card">
                <template #header>
                  <div class="card-header">
                    <span>经验分析</span>
                  </div>
                </template>
                <div class="experience-analysis">
                  <div class="experience-item">
                    <span class="experience-label">行业背景：</span>
                    <div class="industry-list">
                      <el-tag
                        v-for="industry in analysisData.经验分析.行业背景"
                        :key="industry"
                        type="primary"
                        size="small"
                        class="industry-tag"
                      >
                        {{ industry }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="experience-item">
                    <span class="experience-label">职能经历：</span>
                    <div class="function-list">
                      <el-tag
                        v-for="func in analysisData.经验分析.职能经历"
                        :key="func"
                        type="success"
                        size="small"
                        class="function-tag"
                      >
                        {{ func }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="experience-item">
                    <span class="experience-label">项目经验：</span>
                    <div class="project-list">
                      <el-tag
                        v-for="project in analysisData.经验分析.项目经验"
                        :key="project"
                        type="warning"
                        size="small"
                        class="project-tag"
                      >
                        {{ project }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="experience-item">
                    <span class="experience-label">管理经验：</span>
                    <span class="experience-value">{{ analysisData.经验分析.管理经验 }}</span>
                  </div>
                  <div class="experience-item">
                    <span class="experience-label">团队规模：</span>
                    <span class="experience-value">{{ analysisData.经验分析.团队规模 }}</span>
                  </div>
                </div>
              </el-card>
            </div>
          </el-tab-pane>

          <!-- 背景与画像标签页 -->
          <el-tab-pane label="背景与画像">
            <div class="tab-content">
              <!-- 教育背景 -->
              <el-card shadow="never" class="section-card">
                <template #header>
                  <div class="card-header">
                    <span>教育背景</span>
                  </div>
                </template>
                <div class="education-background">
                  <div class="education-item" v-for="(value, key) in analysisData.教育背景" :key="key">
                    <span class="education-label">{{ key }}：</span>
                    <span class="education-value">{{ value }}</span>
                  </div>
                </div>
              </el-card>

              <!-- 人才画像 -->
              <el-card shadow="never" class="section-card">
                <template #header>
                  <div class="card-header">
                    <span>人才画像</span>
                  </div>
                </template>
                <div class="talent-profile">
                  <div class="profile-item">
                    <span class="profile-label">人才类型：</span>
                    <span class="profile-value">{{ analysisData.人才画像.人才类型 }}</span>
                  </div>
                  <div class="profile-item">
                    <span class="profile-label">核心优势：</span>
                    <div class="advantage-list">
                      <el-tag
                        v-for="advantage in analysisData.人才画像.核心优势"
                        :key="advantage"
                        type="primary"
                        size="small"
                        class="advantage-tag"
                      >
                        {{ advantage }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="profile-item">
                    <span class="profile-label">发展潜力：</span>
                    <span class="profile-value">{{ analysisData.人才画像.发展潜力 }}</span>
                  </div>
                  <div class="profile-item">
                    <span class="profile-label">适配岗位：</span>
                    <div class="position-list">
                      <el-tag
                        v-for="position in analysisData.人才画像.适配岗位"
                        :key="position"
                        type="success"
                        size="small"
                        class="position-tag"
                      >
                        {{ position }}
                      </el-tag>
                    </div>
                  </div>
                </div>
              </el-card>
            </div>
          </el-tab-pane>

          <!-- 职业分析标签页 -->
          <el-tab-pane label="职业分析">
            <div class="tab-content">
              <!-- 职业分析 -->
              <el-card shadow="never" class="section-card">
                <template #header>
                  <div class="card-header">
                    <span>职业分析</span>
                  </div>
                </template>
                <div class="career-analysis">
                  <div class="career-item" v-for="(value, key) in analysisData.职业分析" :key="key">
                    <span class="career-label">{{ key }}：</span>
                    <span class="career-value">{{ value }}</span>
                  </div>
                </div>
              </el-card>
            </div>
          </el-tab-pane>

          <!-- 分析与建议标签页 -->
          <el-tab-pane label="分析与建议">
            <div class="tab-content">
              <!-- 匹配度分析 -->
              <el-card shadow="never" class="section-card">
                <template #header>
                  <div class="card-header">
                    <span>匹配度分析</span>
                  </div>
                </template>
                <div class="match-analysis">
                  <div class="match-item">
                    <span class="match-label">热门行业匹配度：</span>
                    <div class="industry-match-list">
                      <el-tag
                        v-for="match in analysisData.匹配度分析.热门行业匹配度"
                        :key="match"
                        type="primary"
                        size="small"
                        class="industry-match-tag"
                      >
                        {{ match }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="match-item">
                    <span class="match-label">高需求技能匹配：</span>
                    <div class="skill-match-list">
                      <el-tag
                        v-for="skill in analysisData.匹配度分析.高需求技能匹配"
                        :key="skill"
                        type="success"
                        size="small"
                        class="skill-match-tag"
                      >
                        {{ skill }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="match-item">
                    <span class="match-label">薪资竞争力：</span>
                    <span class="match-value">{{ analysisData.匹配度分析.薪资竞争力 }}</span>
                  </div>
                  <div class="match-item">
                    <span class="match-label">市场价值：</span>
                    <span class="match-value">{{ analysisData.匹配度分析.市场价值 }}</span>
                  </div>
                </div>
              </el-card>

              <!-- 发展建议 -->
              <el-card shadow="never" class="section-card">
                <template #header>
                  <div class="card-header">
                    <span>发展建议</span>
                  </div>
                </template>
                <div class="development-suggestions">
                  <div class="suggestion-item">
                    <span class="suggestion-label">技能提升：</span>
                    <div class="skill-improvement-list">
                      <el-tag
                        v-for="skill in analysisData.发展建议.技能提升"
                        :key="skill"
                        type="primary"
                        size="small"
                        class="skill-improvement-tag"
                      >
                        {{ skill }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="suggestion-item">
                    <span class="suggestion-label">职业规划：</span>
                    <span class="suggestion-value">{{ analysisData.发展建议.职业规划 }}</span>
                  </div>
                  <div class="suggestion-item">
                    <span class="suggestion-label">学习方向：</span>
                    <div class="learning-direction-list">
                      <el-tag
                        v-for="direction in analysisData.发展建议.学习方向"
                        :key="direction"
                        type="success"
                        size="small"
                        class="learning-direction-tag"
                      >
                        {{ direction }}
                      </el-tag>
                    </div>
                  </div>
                  <div class="suggestion-item">
                    <span class="suggestion-label">证书考取：</span>
                    <div class="certificate-target-list">
                      <el-tag
                        v-for="cert in analysisData.发展建议.证书考取"
                        :key="cert"
                        type="warning"
                        size="small"
                        class="certificate-target-tag"
                      >
                        {{ cert }}
                      </el-tag>
                    </div>
                  </div>
                </div>
              </el-card>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </el-dialog>
</template>

<script lang="ts">
import { defineComponent, PropType } from 'vue'
import type { ResumeAnalysisResponse } from '@/api/recruit/company/types'

export default defineComponent({
  name: 'ResumeAnalysisDialog',
  props: {
    visible: {
      type: Boolean,
      required: true
    },
    loading: {
      type: Boolean,
      default: false
    },
    resumeName: {
      type: String,
      default: ''
    },
    analysisData: {
      type: Object as PropType<ResumeAnalysisResponse | null>,
      default: null
    }
  },
  emits: ['close'],
  setup(props, { emit }) {
    // 引用props以消除未使用警告
    // eslint-disable-next-line @typescript-eslint/no-unused-vars
    const _ = props
    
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

    return {
      handleClose,
      formatTimestamp
    }
  }
})
</script>

<style scoped>
.analysis-container {
  max-height: 70vh;
  overflow-y: auto;
}

.analysis-tabs {
  margin-bottom: 0;
}

.tab-content {
  padding: 16px 0;
}

.section-card {
  margin-bottom: 16px;
}

.section-card:last-child {
  margin-bottom: 0;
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
.info-item,
.career-item,
.ability-item,
.experience-item,
.education-item,
.profile-item,
.match-item,
.suggestion-item {
  margin-bottom: 8px;
}

.label,
.info-label,
.career-label,
.ability-label,
.experience-label,
.education-label,
.profile-label,
.match-label,
.suggestion-label {
  font-weight: bold;
  color: #606266;
  margin-right: 8px;
}

.value,
.info-value,
.career-value,
.ability-value,
.experience-value,
.education-value,
.profile-value,
.match-value,
.suggestion-value {
  color: #303133;
}

.skills-list,
.soft-skills-list,
.tech-stack-list,
.language-list,
.certificate-list,
.industry-list,
.function-list,
.project-list,
.advantage-list,
.position-list,
.industry-match-list,
.skill-match-list,
.skill-improvement-list,
.learning-direction-list,
.certificate-target-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-top: 4px;
}

.skill-tag,
.soft-skill-tag,
.tech-tag,
.language-tag,
.certificate-tag,
.industry-tag,
.function-tag,
.project-tag,
.advantage-tag,
.position-tag,
.industry-match-tag,
.skill-match-tag,
.skill-improvement-tag,
.learning-direction-tag,
.certificate-target-tag {
  margin: 2px;
}
</style>
