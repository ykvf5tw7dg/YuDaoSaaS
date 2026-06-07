<template>
  <el-row :gutter="24">
    <el-col :span="24" :xs="24">
      <!-- 搜索 -->
      <ContentWrap>
        <el-form
          class="-mb-15px"
          :model="queryParams"
          ref="queryFormRef"
          :inline="true"
          label-width="90px"
        >
          <el-form-item label="联系状态" prop="status">
            <el-select
              v-model="queryParams.status"
              placeholder="请选择联系状态"
              clearable
              class="!w-240px"
            >
              <el-option label="全部" value="" />
              <el-option label="未联系" value="pending" />
              <el-option label="已联系" value="contacted" />
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button @click="handleQuery"><Icon icon="ep:search" />搜索</el-button>
            <el-button @click="resetQuery"><Icon icon="ep:refresh" />重置</el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>
      <ContentWrap>
        <el-table v-loading="loading" :data="list" row-key="id">
          <el-table-column label="ID" align="center" prop="id" min-width="80" />
          <el-table-column label="姓名" align="center" prop="name" min-width="100" />
          <el-table-column label="联系方式" align="center" prop="phone" min-width="130" />
          <el-table-column label="简历" align="center" min-width="100">
            <template #default="scope">
              <el-button
                v-if="scope.row.resumeUrl"
                type="primary"
                link
                @click="handleViewResume(scope.row)"
              >
                <Icon icon="ep:view" class="mr-5px" />查看
              </el-button>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column label="匹配得分" align="center" prop="matchScore" min-width="100">
            <template #default="scope">
              <span v-if="scope.row.matchScore != null">{{ scope.row.matchScore }}</span>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column label="状态" align="center" prop="status" min-width="100">
            <template #default="scope">
              <el-tag :type="getStatusType(scope.row.status)">
                {{ getStatusText(scope.row.status) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="联系时间" align="center" prop="contactTime" min-width="160">
            <template #default="scope">
              {{ formatDateTime(scope.row.contactTime) }}
            </template>
          </el-table-column>
          <el-table-column label="备注" align="center" prop="contactNote" min-width="150" :show-overflow-tooltip="true" />
          <el-table-column label="提交时间" align="center" prop="createdAt" min-width="160">
            <template #default="scope">
              {{ formatDateTime(scope.row.createdAt) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" width="140" fixed="right">
            <template #default="scope">
              <el-dropdown trigger="click">
                <el-button type="primary" link>
                  更多 <Icon icon="ep:arrow-down" />
                </el-button>
                <template #dropdown>
                  <el-dropdown-item @click="handleViewDetail(scope.row)">
                    <Icon icon="ep:view" class="mr-5px" /> 查看评估详情
                  </el-dropdown-item>
                  <el-dropdown-item
                    v-if="scope.row.status === 'pending'"
                    @click="handleMarkContacted(scope.row)"
                  >
                    <Icon icon="ep:check" class="mr-5px text-success" /> 标记已联系
                  </el-dropdown-item>
                </template>
              </el-dropdown>
            </template>
          </el-table-column>
        </el-table>
        <Pagination
          v-model:page="queryParams.pageNo"
          v-model:limit="queryParams.pageSize"
          :total="total"
          @pagination="getList"
        />
      </ContentWrap>
    </el-col>
  </el-row>

  <!-- 评估详情弹窗 -->
  <el-dialog v-model="detailOpen" title="评估详情" width="600px">
    <el-tabs v-model="activeTab">
      <el-tab-pane label="综合评分" name="score">
        <el-form label-width="100px">
          <el-form-item label="匹配得分">
            <span class="text-2xl font-bold">{{ detailData.matchScore ?? '-' }}</span>
          </el-form-item>
          <el-form-item label="得分等级">
            <el-tag :type="getScoreLevelType(detailData.scoreLevel)">
              {{ detailData.scoreLevel || '-' }}
            </el-tag>
          </el-form-item>
        </el-form>
      </el-tab-pane>
      <el-tab-pane label="维度得分" name="dimensions">
        <div v-if="dimensionList.length > 0">
          <div
            v-for="(item, index) in dimensionList"
            :key="index"
            class="mb-15px"
          >
            <div class="flex justify-between mb-5px">
              <span>{{ item.name }}</span>
              <span>{{ item.score }} 分</span>
            </div>
            <el-progress :percentage="item.score" style="width: 100%" />
          </div>
        </div>
        <el-empty v-else description="暂无维度数据" />
      </el-tab-pane>
      <el-tab-pane label="评估总结" name="summary">
        <div class="p-10px leading-relaxed whitespace-pre-wrap">
          {{ detailData.summary || '暂无评估总结' }}
        </div>
      </el-tab-pane>
    </el-tabs>
    <template #footer>
      <el-button @click="detailOpen = false">关闭</el-button>
    </template>
  </el-dialog>

  <!-- 标记已联系弹窗 -->
  <el-dialog v-model="contactOpen" title="标记已联系" width="500px">
    <el-form ref="contactFormRef" :model="contactForm" label-width="100px">
      <el-form-item label="联系时间" prop="contactTime">
        <el-date-picker
          v-model="contactForm.contactTime"
          type="datetime"
          placeholder="请选择联系时间"
          value-format="YYYY-MM-DD HH:mm:ss"
          class="!w-full"
        />
      </el-form-item>
      <el-form-item label="备注" prop="contactNote">
        <el-input
          v-model="contactForm.contactNote"
          type="textarea"
          :rows="4"
          placeholder="请输入联系备注"
        />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="contactOpen = false">取消</el-button>
      <el-button type="primary" @click="submitContact" :loading="contactLoading">确定</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage } from 'element-plus'
import type { FormInstance } from 'element-plus'
import dayjs from 'dayjs'
import * as ConsultationApi from '@/api/recruit/consultation'

defineOptions({ name: 'RecruitConsultation' })

const loading = ref(true)
const total = ref(0)
const list = ref<any[]>([])
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  status: undefined as string | undefined
})
const queryFormRef = ref<FormInstance>()

/** 格式化日期时间 */
const formatDateTime = (date: any) => {
  if (!date) return '-'
  return dayjs(date).format('YYYY-MM-DD HH:mm:ss')
}

/** 查询列表 */
const getList = () => {
  loading.value = true
  ConsultationApi.getConsultationPage(queryParams)
    .then((response: any) => {
      if (response) {
        list.value = response.list || []
        total.value = response.total || 0
      } else {
        list.value = []
        total.value = 0
      }
    })
    .catch(() => {
      list.value = []
      total.value = 0
    })
    .finally(() => {
      loading.value = false
    })
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields()
  handleQuery()
}

/** 获取状态类型 */
const getStatusType = (status: string) => {
  switch (status) {
    case 'pending':
      return 'warning'
    case 'contacted':
      return 'success'
    default:
      return ''
  }
}

/** 获取状态文本 */
const getStatusText = (status: string) => {
  return status || '未知'
}

/** 查看简历 */
const handleViewResume = (row: any) => {
  if (row.resumeUrl) {
    window.open(row.resumeUrl, '_blank')
  }
}

// ========== 评估详情弹窗 ==========
const detailOpen = ref(false)
const detailData = ref<any>({})
const activeTab = ref('score')

/** 解析维度数据 */
const dimensionList = computed(() => {
  if (!detailData.value.dimensions) return []
  try {
    const parsed = typeof detailData.value.dimensions === 'string'
      ? JSON.parse(detailData.value.dimensions)
      : detailData.value.dimensions
    return Array.isArray(parsed) ? parsed : []
  } catch {
    return []
  }
})

/** 获取得分等级标签类型 */
const getScoreLevelType = (level: string) => {
  if (!level) return ''
  if (level.includes('A') || level.includes('优秀') || level.includes('高')) return 'success'
  if (level.includes('B') || level.includes('良好')) return ''
  if (level.includes('C') || level.includes('一般')) return 'warning'
  if (level.includes('D') || level.includes('低')) return 'danger'
  return ''
}

/** 查看评估详情 */
const handleViewDetail = (row: any) => {
  detailData.value = { ...row }
  activeTab.value = 'score'
  detailOpen.value = true
}

// ========== 标记已联系弹窗 ==========
const contactOpen = ref(false)
const contactLoading = ref(false)
const contactFormRef = ref<FormInstance>()
const contactForm = reactive({
  id: 0,
  contactTime: '',
  contactNote: ''
})

/** 打开标记已联系弹窗 */
const handleMarkContacted = (row: any) => {
  contactForm.id = row.id
  contactForm.contactTime = ''
  contactForm.contactNote = ''
  contactOpen.value = true
}

/** 提交标记已联系 */
const submitContact = async () => {
  if (!contactForm.contactTime) {
    ElMessage.warning('请选择联系时间')
    return
  }
  contactLoading.value = true
  try {
    await ConsultationApi.markContacted(contactForm.id, {
      contactTime: contactForm.contactTime,
      contactNote: contactForm.contactNote
    })
    ElMessage.success('标记已联系成功')
    contactOpen.value = false
    getList()
  } catch {
    // 错误已由拦截器处理
  } finally {
    contactLoading.value = false
  }
}

onMounted(() => {
  getList()
})
</script>

<style scoped>
.text-success {
  color: var(--el-color-success);
}
</style>
