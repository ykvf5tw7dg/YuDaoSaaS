<template>
  <div class="home-page">
    <div class="hero-card">
      <div class="hero-copy">
        <div class="hero-eyebrow">考勤与组织后台</div>
        <div class="hero-title">{{ t('workplace.welcome') }} {{ username }}</div>
        <div class="hero-subtitle">统一页头、搜索区、卡片区和统计卡，先把后台骨架立住。</div>
      </div>
      <div class="hero-metrics">
        <div v-for="item in heroStats" :key="item.label" class="hero-metric">
          <div class="hero-metric-label">{{ item.label }}</div>
          <div class="hero-metric-value">{{ item.value }}</div>
        </div>
      </div>
    </div>

    <el-row :gutter="16" class="mt-16px">
      <el-col v-for="item in statCards" :key="item.label" :xl="6" :lg="6" :md="12" :sm="12" :xs="24">
        <el-card class="stat-card" shadow="never">
          <div class="stat-label">{{ item.label }}</div>
          <div class="stat-value">{{ item.value }}</div>
          <div class="stat-desc">{{ item.desc }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="16" class="mt-16px">
      <el-col :xl="16" :lg="16" :md="24" :sm="24" :xs="24">
        <el-card class="panel-card" shadow="never">
          <template #header>
            <div class="panel-head">
              <div>
                <div class="panel-title">今日概览</div>
                <div class="panel-subtitle">应出勤、实际出勤、异常和审批待办的快速视图</div>
              </div>
              <el-tag effect="plain" type="success">今日</el-tag>
            </div>
          </template>
          <el-row :gutter="12">
            <el-col v-for="item in overviewCards" :key="item.label" :span="12" class="mb-12px">
              <div class="overview-card">
                <div class="overview-label">{{ item.label }}</div>
                <div class="overview-value">{{ item.value }}</div>
                <div class="overview-desc">{{ item.desc }}</div>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
      <el-col :xl="8" :lg="8" :md="24" :sm="24" :xs="24">
        <el-card class="panel-card" shadow="never">
          <template #header>
            <div class="panel-head">
              <div>
                <div class="panel-title">快捷入口</div>
                <div class="panel-subtitle">保留轻量操作，不抢主流程</div>
              </div>
            </div>
          </template>
          <div class="shortcut-list">
            <div v-for="item in shortcuts" :key="item.name" class="shortcut-item" @click="handleShortcutClick(item.url)">
              <Icon :icon="item.icon" class="shortcut-icon" />
              <div>
                <div class="shortcut-name">{{ item.name }}</div>
                <div class="shortcut-desc">{{ item.desc }}</div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script lang="ts" setup>
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/modules/user'

defineOptions({ name: 'Index' })

const { t } = useI18n()
const router = useRouter()
const userStore = useUserStore()

const username = computed(() => userStore.getUser.nickname)

const heroStats = [
  { label: '今日应出勤', value: '128' },
  { label: '实际出勤', value: '121' },
  { label: '异常人数', value: '7' }
]

const statCards = [
  { label: '待审批单据', value: '18', desc: '请假、加班、补卡' },
  { label: '在职员工', value: '326', desc: '覆盖全部组织' },
  { label: '班次数量', value: '24', desc: '本月可用班次' },
  { label: '组织数量', value: '18', desc: '含子组织节点' }
]

const overviewCards = [
  { label: '今日应出勤', value: '128', desc: '按排班与组织汇总' },
  { label: '实际出勤', value: '121', desc: '含迟到与早退' },
  { label: '异常人数', value: '7', desc: '缺卡、缺勤、外勤异常' },
  { label: '待审批单据', value: '18', desc: '优先处理高频流程' }
]

const shortcuts = [
  { name: '员工管理', desc: '档案、状态、同步', icon: 'ep:user', url: '/baseData/employee' },
  { name: '组织管理', desc: '部门树与岗位', icon: 'ep:office-building', url: '/system/dept' },
  { name: '班次管理', desc: '排班和班表', icon: 'ep:calendar', url: '/attendance/shift' }
]

const handleShortcutClick = (url: string) => {
  router.push(url)
}
</script>

<style scoped>
.home-page {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.hero-card,
.stat-card,
.panel-card {
  border: 1px solid var(--el-border-color-lighter);
  border-radius: 12px;
  background: #fff;
  box-shadow: 0 10px 24px rgba(15, 23, 42, 0.04);
}

.hero-card {
  display: flex;
  justify-content: space-between;
  gap: 20px;
  padding: 24px;
  background: linear-gradient(135deg, #f8fbff 0%, #ffffff 58%, #f6f8fc 100%);
}

.hero-eyebrow {
  font-size: 12px;
  color: var(--el-color-primary);
  letter-spacing: 0.12em;
}

.hero-title {
  margin-top: 8px;
  font-size: 26px;
  font-weight: 700;
  color: var(--el-text-color-primary);
}

.hero-subtitle {
  margin-top: 8px;
  font-size: 13px;
  color: var(--el-text-color-secondary);
}

.hero-metrics {
  display: flex;
  gap: 12px;
  align-items: center;
  flex-wrap: wrap;
}

.hero-metric {
  min-width: 110px;
  padding: 14px 16px;
  border-radius: 10px;
  background: rgba(255, 255, 255, 0.8);
  border: 1px solid var(--el-border-color-lighter);
}

.hero-metric-label,
.stat-label,
.overview-label,
.shortcut-desc,
.panel-subtitle {
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.hero-metric-value,
.stat-value,
.overview-value {
  margin-top: 8px;
  font-size: 22px;
  font-weight: 700;
  color: var(--el-text-color-primary);
}

.stat-card {
  padding: 4px;
}

.stat-card :deep(.el-card__body),
.panel-card :deep(.el-card__body) {
  padding: 16px;
}

.panel-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
}

.panel-title {
  font-size: 15px;
  font-weight: 700;
  color: var(--el-text-color-primary);
}

.overview-card {
  height: 100%;
  padding: 16px;
  border: 1px solid var(--el-border-color-lighter);
  border-radius: 10px;
  background: #fafcff;
}

.overview-desc,
.stat-desc {
  margin-top: 6px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.shortcut-list {
  display: grid;
  gap: 10px;
}

.shortcut-item {
  display: flex;
  gap: 12px;
  align-items: center;
  padding: 12px;
  border: 1px solid var(--el-border-color-lighter);
  border-radius: 10px;
  cursor: pointer;
  transition: 0.2s ease;
}

.shortcut-item:hover {
  border-color: var(--el-color-primary-light-5);
  background: #f8fbff;
}

.shortcut-icon {
  font-size: 18px;
  color: var(--el-color-primary);
}

.shortcut-name {
  font-size: 14px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

@media (max-width: 768px) {
  .hero-card {
    flex-direction: column;
  }
}
</style>
