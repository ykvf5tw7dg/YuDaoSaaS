<template>
  <PageShell
    title="考勤机管理"
    :pinned="pageHeadPinned"
    :sticky-offset="pageHeadStickyOffset"
    :query-collapsed="queryCollapsed"
    @update:pinned="pageHeadPinned = $event"
  >
    <template #actions>
      <el-button @click="queryCollapsed = !queryCollapsed">
        <Icon :icon="queryCollapsed ? 'ep:arrow-down-bold' : 'ep:arrow-up-bold'" class="mr-5px" />
        {{ queryCollapsed ? '展开筛选' : '收起筛选' }}
      </el-button>
      <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
      <el-button @click="handleReset"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
      <el-button
        v-hasPermi="['phams:clock-device:create']"
        type="primary"
        plain
        @click="openForm('create')"
      >
        <Icon icon="ep:plus" class="mr-5px" /> 新增设备
      </el-button>
      <el-button
        v-hasPermi="['phams:clock-device:sync']"
        @click="message.success('已同步全部设备状态（mock）')"
      >
        同步设备状态
      </el-button>
      <el-button
        v-hasPermi="['phams:clock-device:sync']"
        @click="message.success('设备参数已下发（mock）')"
      >
        下发参数
      </el-button>
    </template>
    <template #query>
      <el-form :inline="true" label-width="82px" class="query-form">
        <el-form-item label="设备编码">
          <el-input
            v-model="queryParams.deviceCode"
            clearable
            class="query-field--md"
            placeholder="请输入设备编码"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="设备名称">
          <el-input
            v-model="queryParams.deviceName"
            clearable
            class="query-field--md"
            placeholder="请输入设备名称"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="归属地">
          <el-select
            v-model="queryParams.location"
            clearable
            class="query-field--md"
            placeholder="请选择归属地"
          >
            <el-option
              v-for="item in attendancePlaces.slice(1)"
              :key="item"
              :label="item"
              :value="item"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select
            v-model="queryParams.status"
            clearable
            class="query-field--sm"
            placeholder="请选择状态"
          >
            <el-option label="在线" value="online" />
            <el-option label="离线" value="offline" />
            <el-option label="停用" value="disabled" />
          </el-select>
        </el-form-item>
      </el-form>
    </template>
  </PageShell>

  <ContentWrap>
    <div class="page-card-panel">
      <div class="table-toolbar">
        <div class="table-toolbar__left">
          <div class="table-toolbar__title">设备列表</div>
          <el-tooltip content="列表展示 mock 设备状态与组织绑定关系" placement="top">
            <el-icon class="hint-icon"><WarningFilled /></el-icon>
          </el-tooltip>
        </div>
        <div class="table-toolbar__right">
          <el-tag effect="light" type="primary">共 {{ tableList.length }} 台设备</el-tag>
        </div>
      </div>

      <div class="page-table-body">
        <el-table :data="pagedTableList" class="phams-table page-table" height="100%">
          <el-table-column prop="deviceCode" label="设备编码" min-width="140" />
          <el-table-column prop="deviceName" label="设备名称" min-width="180" />
          <el-table-column prop="location" label="考勤归属地" width="140" />
          <el-table-column prop="ip" label="IP 地址" width="150" />
          <el-table-column prop="linkedOrgName" label="绑定组织" min-width="150" />
          <el-table-column prop="lastSyncTime" label="最近同步时间" width="180" />
          <el-table-column label="状态" width="100">
            <template #default="{ row }">
              <el-tag
                :type="
                  row.status === 'online'
                    ? 'success'
                    : row.status === 'offline'
                      ? 'warning'
                      : 'info'
                "
              >
                {{ statusLabelMap[row.status] }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="remark" label="备注" min-width="180" show-overflow-tooltip />
          <el-table-column label="操作" width="220" fixed="right">
            <template #default="{ row }">
              <el-button
                v-hasPermi="['phams:clock-device:update']"
                link
                type="primary"
                @click="openForm('update', row)"
              >
                编辑
              </el-button>
              <el-button
                v-hasPermi="['phams:clock-device:sync']"
                link
                @click="message.success(`已拉取 ${row.deviceName} 最新记录（mock）`)"
              >
                拉取记录
              </el-button>
              <el-button
                v-hasPermi="['phams:clock-device:disable']"
                link
                :type="row.status === 'disabled' ? 'success' : 'warning'"
                @click="toggleStatus(row)"
              >
                {{ row.status === 'disabled' ? '启用' : '停用' }}
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="pagination-wrap">
        <Pagination
          :total="tableList.length"
          v-model:page="pageNo"
          v-model:limit="pageSize"
          @pagination="handlePagination"
        />
      </div>
    </div>
  </ContentWrap>

  <Dialog v-model="dialogVisible" :title="dialogTitle" width="760px">
    <el-form :model="formData" label-width="110px">
      <el-row :gutter="16">
        <el-col :span="12"
          ><el-form-item label="设备编码"><el-input v-model="formData.deviceCode" /></el-form-item
        ></el-col>
        <el-col :span="12"
          ><el-form-item label="设备名称"><el-input v-model="formData.deviceName" /></el-form-item
        ></el-col>
        <el-col :span="12"
          ><el-form-item label="归属地"
            ><el-select v-model="formData.location"
              ><el-option
                v-for="item in attendancePlaces.slice(1)"
                :key="item"
                :label="item"
                :value="item" /></el-select></el-form-item
        ></el-col>
        <el-col :span="12"
          ><el-form-item label="设备状态"
            ><el-select v-model="formData.status"
              ><el-option label="在线" value="online" /><el-option
                label="离线"
                value="offline" /><el-option
                label="停用"
                value="disabled" /></el-select></el-form-item
        ></el-col>
        <el-col :span="12"
          ><el-form-item label="IP 地址"><el-input v-model="formData.ip" /></el-form-item
        ></el-col>
        <el-col :span="12"
          ><el-form-item label="绑定组织"
            ><el-select v-model="formData.orgId"
              ><el-option
                v-for="item in employeeOptions"
                :key="item.orgId"
                :label="item.deptName"
                :value="item.orgId" /></el-select></el-form-item
        ></el-col>
        <el-col :span="24"
          ><el-form-item label="备注"
            ><el-input v-model="formData.remark" type="textarea" :rows="3" /></el-form-item
        ></el-col>
      </el-row>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="handleSubmit">保存</el-button>
    </template>
  </Dialog>
</template>

<script setup lang="ts">
import { WarningFilled } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import PageShell from '@/components/PageShell/index.vue'
import { attendancePlaces, employeeOptions, getOrgNameById } from '@/views/phams/mock'
import '@/views/phams/phams-page.css'

defineOptions({ name: 'PhamsClockDevice' })

type DeviceRow = {
  id: number
  deviceCode: string
  deviceName: string
  location: string
  ip: string
  orgId: number
  linkedOrgName: string
  lastSyncTime: string
  status: 'online' | 'offline' | 'disabled'
  remark: string
}

const message = useMessage()
const statusLabelMap = { online: '在线', offline: '离线', disabled: '停用' }
const pageNo = ref(1)
const pageSize = ref(20)
const queryCollapsed = ref(false)
const pageHeadPinned = ref(false)
const pageHeadStickyOffset = ref(0)
const queryParams = reactive({ deviceCode: '', deviceName: '', location: '', status: '' })
const sourceList = ref<DeviceRow[]>([
  {
    id: 1,
    deviceCode: 'ZKT-001',
    deviceName: '东门闸机',
    location: '股份上饶',
    ip: '10.10.1.12',
    orgId: 111,
    linkedOrgName: '制造一部',
    lastSyncTime: dayjs().format('YYYY-MM-DD HH:mm:ss'),
    status: 'online',
    remark: '生产园区入口'
  },
  {
    id: 2,
    deviceCode: 'ZKT-002',
    deviceName: '办公楼前台机',
    location: '科技上饶',
    ip: '10.10.3.15',
    orgId: 121,
    linkedOrgName: '研发中心',
    lastSyncTime: dayjs().subtract(35, 'minute').format('YYYY-MM-DD HH:mm:ss'),
    status: 'offline',
    remark: '网络待排查'
  },
  {
    id: 3,
    deviceCode: 'FACE-009',
    deviceName: '夜班刷脸机',
    location: '苏州协益',
    ip: '10.11.5.20',
    orgId: 131,
    linkedOrgName: '装配车间',
    lastSyncTime: dayjs().subtract(2, 'hour').format('YYYY-MM-DD HH:mm:ss'),
    status: 'disabled',
    remark: '夜班专用设备'
  }
])
const tableList = ref<DeviceRow[]>([])
const pagedTableList = computed(() => {
  const start = (pageNo.value - 1) * pageSize.value
  return tableList.value.slice(start, start + pageSize.value)
})
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formType = ref<'create' | 'update'>('create')
const formData = reactive<DeviceRow>({
  id: 0,
  deviceCode: '',
  deviceName: '',
  location: '股份上饶',
  ip: '',
  orgId: 111,
  linkedOrgName: '',
  lastSyncTime: '',
  status: 'online',
  remark: ''
})

const refreshTable = () => {
  tableList.value = sourceList.value.filter((item) => {
    return (
      (!queryParams.deviceCode || item.deviceCode.includes(queryParams.deviceCode)) &&
      (!queryParams.deviceName || item.deviceName.includes(queryParams.deviceName)) &&
      (!queryParams.location || item.location === queryParams.location) &&
      (!queryParams.status || item.status === queryParams.status)
    )
  })
}

const handleQuery = () => {
  pageNo.value = 1
  refreshTable()
}

const handleReset = () => {
  queryParams.deviceCode = ''
  queryParams.deviceName = ''
  queryParams.location = ''
  queryParams.status = ''
  pageNo.value = 1
  refreshTable()
}

const handlePagination = () => undefined

const resetForm = () => {
  Object.assign(formData, {
    id: 0,
    deviceCode: '',
    deviceName: '',
    location: '股份上饶',
    ip: '',
    orgId: 111,
    linkedOrgName: '',
    lastSyncTime: '',
    status: 'online',
    remark: ''
  })
}

const openForm = (type: 'create' | 'update', row?: DeviceRow) => {
  formType.value = type
  dialogTitle.value = type === 'create' ? '新增设备' : '编辑设备'
  resetForm()
  if (row) Object.assign(formData, JSON.parse(JSON.stringify(row)))
  dialogVisible.value = true
}

const handleSubmit = () => {
  const payload = JSON.parse(JSON.stringify(formData)) as DeviceRow
  payload.linkedOrgName = getOrgNameById(payload.orgId)
  payload.lastSyncTime = dayjs().format('YYYY-MM-DD HH:mm:ss')
  if (formType.value === 'create') {
    payload.id = Date.now()
    sourceList.value.unshift(payload)
  } else {
    const index = sourceList.value.findIndex((item) => item.id === payload.id)
    if (index > -1) sourceList.value[index] = payload
  }
  dialogVisible.value = false
  handleQuery()
  message.success('设备信息已保存（mock）')
}

const toggleStatus = (row: DeviceRow) => {
  row.status = row.status === 'disabled' ? 'online' : 'disabled'
  row.lastSyncTime = dayjs().format('YYYY-MM-DD HH:mm:ss')
  refreshTable()
  message.success('设备状态已更新（mock）')
}

onMounted(() => refreshTable())
</script>
