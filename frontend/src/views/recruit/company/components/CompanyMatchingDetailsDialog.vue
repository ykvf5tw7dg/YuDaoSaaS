<template>
  <el-dialog
    :model-value="visible"
    :title="`匹配详情 - 记录ID: ${matchingLogId || '无'}`"
    width="90%"
    top="5vh"
    @update:model-value="$emit('close')"
    @close="handleClose"
  >
    <div v-loading="loading" class="matching-details-container">
      <div v-if="details" class="matching-content">
        <el-tabs v-model="activeTab">
          <!-- 匹配概览 -->
          <el-tab-pane label="匹配概览" name="overview">
            <el-descriptions :column="2" border>
              <el-descriptions-item label="公司ID">{{ details.matchingInput.company_id }}</el-descriptions-item>
              <el-descriptions-item label="返回数量">{{ details.matchingInput.top_k }}</el-descriptions-item>
              <el-descriptions-item label="匹配时间">{{ formatTimestamp(details.matchingInput.timestamp) }}</el-descriptions-item>
              <el-descriptions-item label="候选池大小">{{ details.matchingProcess.candidate_pool_size }}</el-descriptions-item>
              <el-descriptions-item label="筛选后数量">{{ details.matchingProcess.filtered_candidates }}</el-descriptions-item>
              <el-descriptions-item label="搜索时间" v-if="details.matchingProcess.search_time_ms">
                {{ details.matchingProcess.search_time_ms }}ms
              </el-descriptions-item>
            </el-descriptions>
          </el-tab-pane>
          
          <!-- 公司数据摘要 -->
          <el-tab-pane label="公司数据" name="company">
            <el-descriptions :column="2" border>
              <el-descriptions-item label="可用类别">
                <div class="tags-container">
                  <el-tag 
                    v-for="section in details.companyDataSummary.available_sections"
                    :key="section"
                    type="primary"
                    size="small"
                    class="section-tag"
                  >
                    {{ section }}
                  </el-tag>
                </div>
              </el-descriptions-item>
              <el-descriptions-item label="数据统计">
                <div v-for="(count, section) in details.companyDataSummary.section_data_counts" :key="section" class="data-count">
                  {{ section }}: {{ count }} 个字段
                </div>
              </el-descriptions-item>
              <el-descriptions-item label="总字段数">{{ details.companyDataSummary.total_fields }}</el-descriptions-item>
            </el-descriptions>
          </el-tab-pane>
          
          <!-- 匹配过程 -->
          <el-tab-pane label="匹配过程" name="process">
            <div v-for="section in details.matchingProcess.matched_sections" :key="section.company_section" class="section-card">
              <h4>{{ section.company_section }} (权重: {{ section.weight }})</h4>
              <p>匹配简历类别: {{ section.resume_sections.join(', ') }}</p>
              <el-table 
                :data="section.search_details" 
                border 
                size="small" 
                class="search-details-table"
                :row-class-name="tableRowClassName"
              >
                <el-table-column type="expand" width="60">
                  <template #default="scope">
                    <div v-if="scope.row.top_matches && scope.row.top_matches.length > 0" class="matches-expand">
                      <h5>匹配数据（前{{ scope.row.top_matches.length }}条最高分）</h5>
                      <el-table :data="scope.row.top_matches" border size="small" class="matches-table">
                        <el-table-column label="排名" width="60">
                          <template #default="matchScope">
                            <span class="match-rank">{{ matchScope.$index + 1 }}</span>
                          </template>
                        </el-table-column>
                        <el-table-column label="分数" width="100">
                          <template #default="matchScope">
                            <span class="match-score">{{ (matchScope.row.score * 100).toFixed(1) }}%</span>
                          </template>
                        </el-table-column>
                        <el-table-column label="简历ID" prop="resume_id" width="100" />
                        <el-table-column label="所属部分" prop="section" width="120" />
                        <el-table-column label="字段键" prop="field_key" width="120" />
                        <el-table-column label="匹配文本">
                          <template #default="matchScope">
                            <el-tooltip :content="matchScope.row.matched_text" placement="top">
                              <span class="match-text">{{ matchScope.row.matched_text.substring(0, 80) }}...</span>
                            </el-tooltip>
                          </template>
                        </el-table-column>
                      </el-table>
                    </div>
                    <div v-else class="no-matches">
                      <el-empty description="暂无匹配数据" :image-size="60" />
                    </div>
                  </template>
                </el-table-column>
                <el-table-column label="字段" prop="field_key" width="120" />
                <el-table-column label="搜索结果数" prop="search_results_count" width="100" />
                <el-table-column label="最高分数" width="100">
                  <template #default="scope">
                    <span v-if="scope.row.top_scores && scope.row.top_scores.length > 0" class="top-score">
                      {{ (scope.row.top_scores[0] * 100).toFixed(1) }}%
                    </span>
                    <span v-else class="no-score">无</span>
                  </template>
                </el-table-column>
                <el-table-column label="匹配记录数" width="100">
                  <template #default="scope">
                    <span v-if="scope.row.top_matches" class="matches-count">
                      {{ scope.row.top_matches.length }} 条
                    </span>
                    <span v-else class="no-matches-count">0 条</span>
                  </template>
                </el-table-column>
                <el-table-column label="查询文本">
                  <template #default="scope">
                    <el-tooltip :content="scope.row.query_text" placement="top" v-if="scope.row.query_text">
                      <span class="query-text">{{ scope.row.query_text.substring(0, 50) }}...</span>
                    </el-tooltip>
                    <span v-else class="no-query">无查询文本</span>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </el-tab-pane>
          
          <!-- 匹配结果 -->
          <el-tab-pane label="匹配结果" name="results">
            <el-table :data="details.matchingResults.results" border class="results-table">
              <el-table-column label="排名" prop="rank" width="80" />
              <el-table-column label="简历ID" prop="resume_id" width="100" />
              <el-table-column label="姓名" prop="resume_name" width="120" />
              <el-table-column label="综合分数" width="120">
                <template #default="scope">
                  <span class="final-score">
                    {{ (scope.row.final_score * 100).toFixed(1) }}%
                  </span>
                </template>
              </el-table-column>
              <el-table-column label="各维度分数">
                <template #default="scope">
                  <div v-for="(score, section) in scope.row.section_scores" :key="section" class="section-score">
                    <span class="section-name">{{ section }}:</span>
                    <span class="section-value">{{ (score.score * 100).toFixed(1) }}%</span>
                    <span class="section-weight">(权重: {{ score.weight }})</span>
                  </div>
                </template>
              </el-table-column>
            </el-table>
            <div class="results-summary">
              <p>总计: {{ details.matchingResults.total_count }} 份简历</p>
              <p>返回前 {{ details.matchingResults.top_k }} 个结果</p>
            </div>
          </el-tab-pane>
          
          <!-- 匹配配置 -->
          <el-tab-pane label="匹配配置" name="config">
            <el-descriptions :column="1" border class="config-descriptions">
              <el-descriptions-item label="类别匹配映射">
                <pre class="config-json">{{ JSON.stringify(details.matchingConfig.section_matching_map, null, 2) }}</pre>
              </el-descriptions-item>
              <el-descriptions-item label="类别权重">
                <pre class="config-json">{{ JSON.stringify(details.matchingConfig.section_weights, null, 2) }}</pre>
              </el-descriptions-item>
              <el-descriptions-item label="匹配设置">
                <pre class="config-json">{{ JSON.stringify(details.matchingConfig.matching_settings, null, 2) }}</pre>
              </el-descriptions-item>
              <el-descriptions-item label="默认配置">
                <pre class="config-json">{{ JSON.stringify(details.matchingConfig.default_config, null, 2) }}</pre>
              </el-descriptions-item>
            </el-descriptions>
          </el-tab-pane>
        </el-tabs>
      </div>
      
      <div v-else class="no-data">
        <el-empty description="暂无匹配详情数据" />
      </div>
    </div>
    
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="handleClose">关闭</el-button>
        <el-button 
          type="primary" 
          @click="handleExport"
          :disabled="!details"
        >
          导出JSON
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts">
import { defineComponent, ref, watch, PropType } from 'vue'
import { ElMessage } from 'element-plus'
import type { MatchingLogDetail } from '@/api/recruit/company/types'

export default defineComponent({
  name: 'CompanyMatchingDetailsDialog',
  props: {
    visible: {
      type: Boolean,
      required: true
    },
    matchingLogId: {
      type: Number,
      default: null
    },
    details: {
      type: Object as PropType<MatchingLogDetail | null>,
      default: null
    },
    loading: {
      type: Boolean,
      default: false
    }
  },
  emits: ['close'],
  setup(props, { emit }) {
    const activeTab = ref('overview')
    
    const handleClose = () => {
      emit('close')
    }
    
    const handleExport = () => {
      if (!props.details) {
        ElMessage.warning('没有数据可导出')
        return
      }
      
      try {
        const dataStr = JSON.stringify(props.details, null, 2)
        const dataUri = 'data:application/json;charset=utf-8,'+ encodeURIComponent(dataStr)
        
        const exportFileDefaultName = `matching-log-${props.matchingLogId || 'unknown'}.json`
        
        const linkElement = document.createElement('a')
        linkElement.setAttribute('href', dataUri)
        linkElement.setAttribute('download', exportFileDefaultName)
        linkElement.click()
        
        ElMessage.success('导出成功')
      } catch (error) {
        ElMessage.error('导出失败')
        console.error('导出失败:', error)
      }
    }
    
    const formatTimestamp = (timestamp: string) => {
      try {
        const date = new Date(timestamp)
        return date.toLocaleString('zh-CN')
      } catch {
        return timestamp
      }
    }
    
    // 表格行类名
    const tableRowClassName = ({ row }: { row: any }) => {
      if (row.top_matches && row.top_matches.length > 0) {
        return 'has-matches-row'
      }
      return ''
    }
    
    // 当详情数据变化时，重置到概览标签页
    watch(() => props.details, () => {
      if (props.details) {
        activeTab.value = 'overview'
      }
    })
    
    return {
      activeTab,
      handleClose,
      handleExport,
      formatTimestamp,
      tableRowClassName
    }
  }
})
</script>

<style scoped>
.matching-details-container {
  max-height: 70vh;
  overflow-y: auto;
}

.matching-content {
  padding: 10px;
}

.no-data {
  padding: 40px 0;
  text-align: center;
}

.section-card {
  margin-bottom: 20px;
  padding: 15px;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  background-color: #f8f9fa;
}

.section-card h4 {
  margin-top: 0;
  margin-bottom: 10px;
  color: #409EFF;
  font-size: 16px;
}

.section-card p {
  margin-bottom: 10px;
  color: #606266;
  font-size: 14px;
}

.search-details-table {
  margin-top: 10px;
}

.query-text {
  color: #409EFF;
  cursor: pointer;
}

.no-query {
  color: #909399;
  font-style: italic;
}

.results-table {
  margin-bottom: 20px;
}

.final-score {
  font-weight: bold;
  color: #409EFF;
}

.section-score {
  margin-bottom: 4px;
  font-size: 13px;
}

.section-name {
  font-weight: bold;
  color: #606266;
  margin-right: 4px;
}

.section-value {
  color: #67C23A;
  margin-right: 8px;
}

.section-weight {
  color: #909399;
  font-size: 12px;
}

.results-summary {
  padding: 10px;
  background-color: #f5f7fa;
  border-radius: 4px;
  font-size: 14px;
  color: #606266;
}

.results-summary p {
  margin: 5px 0;
}

.config-descriptions {
  margin-top: 10px;
}

.config-json {
  background-color: #f5f5f5;
  padding: 10px;
  border-radius: 4px;
  overflow: auto;
  max-height: 300px;
  font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
  font-size: 12px;
  line-height: 1.5;
}

.tags-container {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.section-tag {
  margin: 2px;
}

.data-count {
  margin-bottom: 4px;
  font-size: 14px;
  color: #606266;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

/* 匹配数据相关样式 */
.has-matches-row {
  background-color: #f0f9ff !important;
}

.has-matches-row:hover > td {
  background-color: #e6f7ff !important;
}

.matches-expand {
  padding: 15px;
  background-color: #f8f9fa;
  border-radius: 4px;
  margin: 10px 0;
}

.matches-expand h5 {
  margin-top: 0;
  margin-bottom: 10px;
  color: #409EFF;
  font-size: 14px;
}

.matches-table {
  margin-top: 10px;
}

.match-rank {
  display: inline-block;
  width: 24px;
  height: 24px;
  line-height: 24px;
  text-align: center;
  background-color: #409EFF;
  color: white;
  border-radius: 50%;
  font-size: 12px;
  font-weight: bold;
}

.match-score {
  font-weight: bold;
  color: #67C23A;
}

.match-text {
  color: #606266;
  cursor: pointer;
}

.match-text:hover {
  color: #409EFF;
}

.no-matches {
  padding: 20px;
  text-align: center;
}

.top-score {
  font-weight: bold;
  color: #67C23A;
}

.no-score {
  color: #909399;
  font-style: italic;
}

.matches-count {
  font-weight: bold;
  color: #409EFF;
}

.no-matches-count {
  color: #909399;
  font-style: italic;
}
</style>
