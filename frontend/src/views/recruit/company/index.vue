<template>
  <el-row :gutter="24">
    <el-col :span="24" :xs="24">
      <!-- 搜索 -->
      <ContentWrap>
        <el-form
          class="-mb-15px"
          :model="listQuery"
          ref="queryFormRef"
          :inline="true"
          label-width="68px"
        >
          <el-form-item label="公司名称" prop="companyName">
            <el-input
              v-model="listQuery.companyName"
              placeholder="请输入公司名称"
              clearable
              @keyup.enter="handleFilter"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="所在行业" prop="industryId">
            <el-select
              v-model="listQuery.industryId"
              placeholder="请选择行业"
              clearable
              class="!w-240px"
            >
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.RECRUIT_COMPANY_INDUSTRY)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="公司规模" prop="companySizeId">
            <el-select
              v-model="listQuery.companySizeId"
              placeholder="请选择公司规模"
              clearable
              class="!w-240px"
            >
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.RECRUIT_COMPANY_SIZE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="公司地址" prop="address">
            <el-input
              v-model="listQuery.address"
              placeholder="请输入公司地址"
              clearable
              @keyup.enter="handleFilter"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item>
            <el-button @click="handleFilter"><Icon icon="ep:search" />搜索</el-button>
            <el-button @click="resetQuery"><Icon icon="ep:refresh" />重置</el-button>
            <el-button
              type="primary"
              plain
              @click="handleCreate"
              v-hasPermi="['recruit:company-info:create']"
            >
              <Icon icon="ep:plus" /> 新增
            </el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>
      <ContentWrap>
        <el-table v-loading="listLoading" :data="list">
          <el-table-column label="ID" prop="id" align="center" min-width="80"/>
          <el-table-column label="公司名称" prop="companyName" min-width="150" :show-overflow-tooltip="true"/>
          <el-table-column label="所在行业" prop="industryId" min-width="120" :show-overflow-tooltip="true">
            <template #default="scope">
              {{ getDictLabel(DICT_TYPE.RECRUIT_COMPANY_INDUSTRY, scope.row.industryId) || scope.row.industry || '-' }}
            </template>
          </el-table-column>
          <el-table-column label="公司规模" prop="companySizeId" align="center" min-width="100">
            <template #default="scope">
              {{ getDictLabel(DICT_TYPE.RECRUIT_COMPANY_SIZE, scope.row.companySizeId) || scope.row.companySize || '-' }}
            </template>
          </el-table-column>
          <el-table-column label="成立时间" prop="establishedDate" align="center" min-width="100"/>
          <el-table-column label="公司地址" prop="fullAddress" min-width="150" :show-overflow-tooltip="true"/>
          <el-table-column label="联系方式" prop="contactInfo" min-width="120" :show-overflow-tooltip="true"/>
          <el-table-column label="简历邮箱" prop="resumeEmail" min-width="150" :show-overflow-tooltip="true"/>
          <el-table-column label="操作" align="center" width="100" fixed="right">
            <template #default="scope">
              <el-dropdown trigger="click">
                <el-button type="primary" link>
                  更多 <Icon icon="ep:arrow-down" />
                </el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click="handleUpdate(scope.row)">
                      <Icon icon="ep:edit" class="mr-5px" /> 编辑
                    </el-dropdown-item>
                    <el-dropdown-item @click="handlePublishJob(scope.row)">
                      <Icon icon="ep:document-add" class="mr-5px" /> 发布职位
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleBindingCode(scope.row)">
                      <Icon icon="ep:key" class="mr-5px" /> 绑定码
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleAnalyzeCompany(scope.row)">
                      <Icon icon="ep:cpu" class="mr-5px" /> AI解读
                    </el-dropdown-item>
                    <el-dropdown-item @click="handleRecommendResumes(scope.row)">
                      <Icon icon="ep:user" class="mr-5px" /> 推荐简历
                    </el-dropdown-item>
                    <el-dropdown-item
                      @click="handleDelete(scope.row)"
                      v-hasPermi="['recruit:company-info:delete']"
                      divided
                    >
                      <span class="text-danger"><Icon icon="ep:delete" class="mr-5px" /> 删除</span>
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </template>
          </el-table-column>
        </el-table>
        <Pagination
          :total="total"
          v-model:page="listQuery.pageNo"
          v-model:limit="listQuery.pageSize"
          @pagination="getList"
        />
      </ContentWrap>
    </el-col>
  </el-row>

    <!-- 推荐简历对话框 -->
    <el-dialog
      v-model="recommendDialogVisible"
      :title="`${currentCompany?.companyName} - 推荐简历 (${recommendTotal} 份)`"
      width="90%"
      top="5vh"
      @close="handleCloseRecommendDialog"
    >
      <el-table v-loading="resumeLoading" :data="recommendResumes">
        <el-table-column label="姓名" prop="resume_name" align="center" width="100"/>
        <el-table-column label="学历" prop="education_level" align="center" width="100"/>
        <el-table-column label="意向职位" prop="applied_position" align="center" min-width="150" :show-overflow-tooltip="true"/>
        <el-table-column label="教育评分" align="center" width="100">
          <template #default="scope">
            {{ (scope.row.dimension_scores.education * 100).toFixed(1) }}%
          </template>
        </el-table-column>
        <el-table-column label="技能评分" align="center" width="100">
          <template #default="scope">
            {{ (scope.row.dimension_scores.skills * 100).toFixed(1) }}%
          </template>
        </el-table-column>
        <el-table-column label="经验评分" align="center" width="100">
          <template #default="scope">
            {{ (scope.row.dimension_scores.work_experience * 100).toFixed(1) }}%
          </template>
        </el-table-column>
        <el-table-column label="综合评分" align="center" width="100">
          <template #default="scope">
            <span style="font-weight: bold; color: #409EFF;">
              {{ (scope.row.total_score * 100).toFixed(1) }}%
            </span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="120">
          <template #default="scope">
            <el-button type="primary" link @click="handleViewResumeDetail(scope.row)">
              查看详情
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <template #footer>
        <div style="display: flex; justify-content: space-between; align-items: center; width: 100%;">
          <div>
            <span v-if="currentMatchingLogId" style="color: #666; font-size: 14px;">
              匹配记录ID: {{ currentMatchingLogId }}
            </span>
            <span v-else style="color: #999; font-size: 14px;">
              未保存匹配记录
            </span>
          </div>
          <div>
            <el-button @click="handleCloseRecommendDialog">
              关闭
            </el-button>
            <el-button
              type="warning"
              @click="handleRematchResumes"
              :loading="rematchLoading"
              :disabled="!currentCompany"
            >
              重新匹配
            </el-button>
            <el-button
              type="primary"
              @click="handleViewMatchingDetails"
              :loading="matchingLogLoading"
              :disabled="!currentMatchingLogId"
            >
              推荐详情
            </el-button>
          </div>
        </div>
      </template>
    </el-dialog>

    <!-- AI解读对话框 -->
    <CompanyAnalysisDialog
      :visible="analysisDialogVisible"
      :loading="analysisLoading"
      :company-name="currentCompany?.companyName || ''"
      :analysis-data="analysisData"
      @close="handleCloseAnalysisDialog"
    />

    <!-- 匹配详情对话框 -->
    <CompanyMatchingDetailsDialog
      :visible="matchingLogDialogVisible"
      :matching-log-id="currentMatchingLogId"
      :details="matchingLogDetails"
      :loading="matchingLogLoading"
      @close="handleCloseMatchingLogDialog"
    />

    <!-- 公司表单对话框 -->
    <CompanyFormDialog
      :visible="formDialogVisible"
      :title="formDialogTitle"
      :company-id="currentCompanyId"
      :is-edit="isEditMode"
      @close="handleFormDialogClose"
      @success="handleFormDialogSuccess"
    />

    <!-- 职位发布对话框 -->
    <JobDialog
      v-model:visible="jobDialogVisible"
      mode="create"
      :company-id="currentCompanyIdForJob"
      @success="handleJobDialogSuccess"
      @close="handleJobDialogClose"
    />

    <!-- 绑定码对话框 -->
    <el-dialog
      v-model="bindingCodeDialogVisible"
      title="企业绑定码"
      width="450px"
      :close-on-click-modal="false"
    >
      <div v-if="bindingCodeLoading" class="text-center py-8">
        <el-icon class="is-loading" :size="32"><Loading /></el-icon>
        <p class="mt-2 text-gray-500">加载中...</p>
      </div>
      <div v-else class="binding-code-content">
        <div class="text-center mb-4">
          <span class="text-gray-600">企业名称：</span>
          <span class="font-medium">{{ currentBindingCodeCompany?.companyName }}</span>
        </div>
        <div v-if="currentBindingCode" class="text-center">
          <div class="binding-code-display">
            <span class="code-text">{{ currentBindingCode }}</span>
          </div>
          <div class="mt-2 text-sm text-gray-500">
            请将此绑定码提供给需要绑定该企业的用户
          </div>
        </div>
        <div v-else class="text-center text-gray-500 py-4">
          该企业暂未生成绑定码
        </div>
      </div>
      <template #footer>
        <div class="flex justify-between">
          <div>
            <el-button
              v-if="currentBindingCode"
              type="success"
              plain
              @click="copyBindingCode"
            >
              <Icon icon="ep:document-copy" /> 复制绑定码
            </el-button>
          </div>
          <div>
            <el-button @click="bindingCodeDialogVisible = false">关闭</el-button>
            <el-button
              type="primary"
              :loading="bindingCodeRefreshing"
              @click="refreshBindingCode"
              v-hasPermi="['recruit:company-info:update']"
            >
              {{ currentBindingCode ? '刷新绑定码' : '生成绑定码' }}
            </el-button>
          </div>
        </div>
      </template>
    </el-dialog>
</template>

<script lang="ts">
import {defineComponent, onMounted, reactive, ref, toRefs} from 'vue'
import {useRouter} from 'vue-router'
import {ElLoading, ElMessage, ElMessageBox} from 'element-plus'
import { Loading } from '@element-plus/icons-vue'
import Pagination from '@/components/Pagination/index.vue'
import CompanyAnalysisDialog from './components/CompanyAnalysisDialog.vue'
import CompanyMatchingDetailsDialog from './components/CompanyMatchingDetailsDialog.vue'
import CompanyFormDialog from './components/CompanyFormDialog.vue'
import JobDialog from '@/views/recruit/jd/components/JobDialog.vue'
import {getCompanyPage, matchResumes, analyzeCompany, getMatchingLogDetails, rematchCompanyResumes, deleteCompany, getBindingCode, generateBindingCode} from '@/api/recruit/company'
import type {CompanyVO, ResumeItem, CompanyAnalysisResponse, MatchingLogDetail, BindingCodeResponse} from '@/api/recruit/company'
import { DICT_TYPE, getIntDictOptions, getDictLabel } from '@/utils/dict'

const loadingInstance = ref<any>(null)

interface ListQuery {
  pageNo: number
  pageSize: number
  companyName?: string
  industryId?: number
  companySizeId?: number
  address?: string
}

export default defineComponent({
  name: 'CompanyList',
  components: {
    Pagination,
    CompanyAnalysisDialog,
    CompanyMatchingDetailsDialog,
    CompanyFormDialog,
    JobDialog,
    Loading
  },
  setup() {
    const router = useRouter()
    const state = reactive({
      list: [] as CompanyVO[],
      total: 0,
      listLoading: true,
      listQuery: {
        pageNo: 1,
        pageSize: 20,
        companyName: undefined,
        industryId: undefined,
        companySizeId: undefined,
        address: undefined
      } as ListQuery,
      // 推荐简历相关状态
      recommendDialogVisible: false,
      recommendResumes: [] as ResumeItem[],
      recommendTotal: 0,
      currentCompany: null as any,
      resumeLoading: false,
      // 匹配记录相关状态
      matchingLogDialogVisible: false,
      matchingLogDetails: null as MatchingLogDetail | null,
      matchingLogLoading: false,
      currentMatchingLogId: null as number | null,
      // AI解读相关状态
      analysisDialogVisible: false,
      analysisData: null as CompanyAnalysisResponse | null,
      analysisLoading: false,
      // 重新匹配相关状态
      rematchLoading: false,
      // 公司表单对话框相关状态
      formDialogVisible: false,
      formDialogTitle: '新增公司',
      currentCompanyId: undefined as number | undefined,
      isEditMode: false,
      // 职位发布对话框相关状态
      jobDialogVisible: false,
      currentCompanyIdForJob: undefined as number | undefined,
      // 绑定码相关状态
      bindingCodeDialogVisible: false,
      bindingCodeLoading: false,
      bindingCodeRefreshing: false,
      currentBindingCodeCompany: null as CompanyVO | null,
      currentBindingCode: '' as string
    })

    const getList = () => {
      state.listLoading = true
      getCompanyPage(state.listQuery).then((response) => {
        state.list = response.list
        state.total = response.total
        state.listLoading = false
      })
    }

    const handleFilter = () => {
      state.listQuery.pageNo = 1
      getList()
    }

    /** 重置查询 */
    const resetQuery = () => {
      state.listQuery.companyName = undefined
      state.listQuery.industryId = undefined
      state.listQuery.companySizeId = undefined
      state.listQuery.address = undefined
      state.listQuery.pageNo = 1
      getList()
    }

    const handleCreate = () => {
      state.formDialogTitle = '新增公司'
      state.currentCompanyId = undefined
      state.isEditMode = false
      state.formDialogVisible = true
    }

    const handleUpdate = (row: any) => {
      state.formDialogTitle = '编辑公司'
      state.currentCompanyId = row.id
      state.isEditMode = true
      state.formDialogVisible = true
    }

    const handlePublishJob = (row: any) => {
      state.currentCompanyIdForJob = row.id
      state.jobDialogVisible = true
    }

    // 删除公司
    const handleDelete = (row: CompanyVO) => {
      if (!row.id) {
        ElMessage.warning('公司ID不存在')
        return
      }
      ElMessageBox.confirm(
        `确定要删除公司"${row.companyName}"吗？删除后将无法恢复。`,
        '删除确认',
        {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }
      ).then(async () => {
        try {
          await deleteCompany(row.id!)
          ElMessage.success('删除成功')
          getList() // 刷新列表
        } catch (error: any) {
          ElMessage.error(error.message || '删除失败')
        }
      }).catch(() => {
        // 用户取消删除
      })
    }

    const handleRecommendResumes = (row: any) => {
      state.resumeLoading = true
      state.currentCompany = row
      matchResumes(row.id).then(response => {
        state.recommendResumes = response.list
        state.recommendTotal = response.total
        state.recommendDialogVisible = true
        state.resumeLoading = false

        // 保存匹配记录ID
        if (response.matchingLogId) {
          state.currentMatchingLogId = response.matchingLogId
        } else {
          state.currentMatchingLogId = null
        }
      }).catch(() => {
        ElMessage.error('获取推荐简历失败')
        state.resumeLoading = false
        state.currentMatchingLogId = null
      })
    }

    const handleViewResumeDetail = (resume: ResumeItem) => {
      // 这里可以跳转到简历详情页面或打开简历详情对话框
      console.log('查看简历详情:', resume)
      ElMessage.info(`查看简历: ${resume.resumeName}`)
    }

    const handleCloseRecommendDialog = () => {
      state.recommendDialogVisible = false
      state.recommendResumes = []
      state.recommendTotal = 0
      state.currentCompany = null
    }

    // AI解读公司信息
    const handleAnalyzeCompany = (row: any) => {
      // 显示全屏加载对话框
      loadingInstance.value = ElLoading.service({
        lock: true,
        text: '正在分析公司，预计需要3分钟，请稍候...',
        background: 'rgba(0, 0, 0, 0.7)'
      })

      state.analysisLoading = true
      state.currentCompany = row
      analyzeCompany(row.id).then(response => {
        state.analysisData = response
        state.analysisDialogVisible = true
        state.analysisLoading = false
      }).catch(() => {
        ElMessage.error('AI解读失败')
        state.analysisLoading = false
      })
        .finally(() => {
          // 关闭全屏加载对话框
          if (loadingInstance.value) {
            loadingInstance.value.close()
            loadingInstance.value = null
          }
          state.analysisLoading = false
        })
    }

    const handleCloseAnalysisDialog = () => {
      state.analysisDialogVisible = false
      state.analysisData = null
      state.currentCompany = null
    }

    // 查看匹配详情
    const handleViewMatchingDetails = () => {
      if (!state.currentMatchingLogId) {
        ElMessage.warning('没有匹配记录ID')
        return
      }

      state.matchingLogLoading = true
      getMatchingLogDetails(state.currentMatchingLogId).then(response => {
        state.matchingLogDetails = response
        state.matchingLogDialogVisible = true
        state.matchingLogLoading = false
      }).catch(() => {
        ElMessage.error('获取匹配详情失败')
        state.matchingLogLoading = false
      })
    }

    // 关闭匹配详情对话框
    const handleCloseMatchingLogDialog = () => {
      state.matchingLogDialogVisible = false
      state.matchingLogDetails = null
    }

    // 重新匹配公司简历
    const handleRematchResumes = () => {
      if (!state.currentCompany) {
        ElMessage.warning('请先选择公司')
        return
      }

      // 显示确认对话框
      ElMessageBox.confirm(
        '重新匹配将清空之前的匹配记录并重新执行匹配，是否继续？',
        '重新匹配确认',
        {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning',
          showClose: false,
          closeOnClickModal: false,
          closeOnPressEscape: false,
          beforeClose: (action, instance, done) => {
            if (action === 'confirm') {
              // 用户点击确定，不立即关闭对话框
              instance.confirmButtonLoading = true
              instance.confirmButtonText = '重新匹配中...'

              // 执行重新匹配
              state.rematchLoading = true
              rematchCompanyResumes(state.currentCompany.id).then(response => {
                // 更新匹配结果
                state.recommendResumes = response.list
                state.recommendTotal = response.total

                // 更新匹配记录ID
                if (response.matchingLogId) {
                  state.currentMatchingLogId = response.matchingLogId
                } else {
                  state.currentMatchingLogId = null
                }

                // 显示成功消息
                ElMessage.success({
                  message: `重新匹配完成！已生成新记录ID: ${response.matchingLogId}`,
                  duration: 5000
                })

                // 重新匹配成功后才关闭对话框
                done()
              }).catch(error => {
                ElMessage.error(`重新匹配失败: ${error.message || '未知错误'}`)
                // 失败时也关闭对话框
                done()
              }).finally(() => {
                state.rematchLoading = false
                instance.confirmButtonLoading = false
                instance.confirmButtonText = '确定'
              })
            } else {
              // 用户点击取消，立即关闭对话框
              done()
            }
          }
        }
      ).then(() => {
        // 对话框关闭后的处理
        console.log('重新匹配操作完成')
      }).catch(() => {
        // 用户取消操作
        console.log('用户取消重新匹配')
      })
    }

    // 表单对话框关闭事件
    const handleFormDialogClose = () => {
      state.formDialogVisible = false
      state.currentCompanyId = undefined
      state.isEditMode = false
    }

    // 表单保存成功事件
    const handleFormDialogSuccess = () => {
      // 刷新列表数据
      getList()
      ElMessage.success('操作成功')
    }

    // 职位对话框成功回调
    const handleJobDialogSuccess = () => {
      ElMessage.success('职位创建成功')
      state.jobDialogVisible = false
      state.currentCompanyIdForJob = undefined
    }

    // 职位对话框关闭回调
    const handleJobDialogClose = () => {
      state.jobDialogVisible = false
      state.currentCompanyIdForJob = undefined
    }

    // ==================== 绑定码相关方法 ====================

    // 打开绑定码对话框
    const handleBindingCode = (row: CompanyVO) => {
      state.bindingCodeDialogVisible = true
      state.currentBindingCodeCompany = row
      state.bindingCodeLoading = true
      state.currentBindingCode = ''

      // 获取当前绑定码
      getBindingCode(row.id)
        .then((response: BindingCodeResponse | undefined) => {
          if (response) {
            state.currentBindingCode = response.bindingCode
          }
        })
        .catch((error) => {
          console.error('获取绑定码失败:', error)
        })
        .finally(() => {
          state.bindingCodeLoading = false
        })
    }

    // 刷新绑定码
    const refreshBindingCode = () => {
      if (!state.currentBindingCodeCompany?.id) {
        ElMessage.warning('企业信息不存在')
        return
      }

      state.bindingCodeRefreshing = true
      generateBindingCode(state.currentBindingCodeCompany.id)
        .then((response: BindingCodeResponse | undefined) => {
          if (response) {
            state.currentBindingCode = response.bindingCode
            ElMessage.success('绑定码已刷新')
          }
        })
        .catch((error) => {
          console.error('刷新绑定码失败:', error)
          ElMessage.error('刷新绑定码失败，请重试')
        })
        .finally(() => {
          state.bindingCodeRefreshing = false
        })
    }

    // 复制绑定码
    const copyBindingCode = async () => {
      if (!state.currentBindingCode) {
        ElMessage.warning('没有可复制的绑定码')
        return
      }

      try {
        await navigator.clipboard.writeText(state.currentBindingCode)
        ElMessage.success('绑定码已复制到剪贴板')
      } catch (error) {
        // 降级方案：使用传统复制方法
        const textArea = document.createElement('textarea')
        textArea.value = state.currentBindingCode
        textArea.style.position = 'fixed'
        textArea.style.left = '-9999px'
        document.body.appendChild(textArea)
        textArea.select()
        try {
          document.execCommand('copy')
          ElMessage.success('绑定码已复制到剪贴板')
        } catch (err) {
          ElMessage.error('复制失败，请手动复制')
        }
        document.body.removeChild(textArea)
      }
    }

    onMounted(() => {
      getList()
    })

    return {
      ...toRefs(state),
      router,
      DICT_TYPE,
      getIntDictOptions,
      getDictLabel,
      getList,
      handleFilter,
      resetQuery,
      handleCreate,
      handleUpdate,
      handlePublishJob,
      handleRecommendResumes,
      handleViewResumeDetail,
      handleCloseRecommendDialog,
      handleAnalyzeCompany,
      handleDelete,
      handleCloseAnalysisDialog,
      handleViewMatchingDetails,
      handleCloseMatchingLogDialog,
      handleRematchResumes,
      handleFormDialogClose,
      handleFormDialogSuccess,
      handleJobDialogSuccess,
      handleJobDialogClose,
      handleBindingCode,
      refreshBindingCode,
      copyBindingCode
    }
  }
})
</script>

<style scoped>
.binding-code-display {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 8px;
  padding: 20px;
  margin: 16px 0;
}

.code-text {
  font-size: 32px;
  font-weight: bold;
  letter-spacing: 8px;
  color: #fff;
  font-family: 'Courier New', monospace;
}

.text-danger {
  color: var(--el-color-danger);
}
</style>
