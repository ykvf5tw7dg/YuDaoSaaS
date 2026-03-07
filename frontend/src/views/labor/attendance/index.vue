<template>

  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      ref="queryFormRef"
      :inline="true"
      :model="queryParams"
      class="-mb-15px"
      label-width="68px"
    >
      <el-form-item label="员工姓名" prop="name">
        <el-input
          v-model="queryParams.name"
          class="!w-240px"
          clearable
          placeholder="请输入员工姓名"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="考勤周期" prop="createTime">
        <el-date-picker
          v-model="queryParams.createTime"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-240px"
          end-placeholder="结束日期"
          start-placeholder="开始日期"
          type="daterange"
          value-format="YYYY-MM-DD HH:mm:ss"
        />
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery">
          <Icon class="mr-5px" icon="ep:search" />
          搜索
        </el-button>
        <el-button @click="resetQuery">
          <Icon class="mr-5px" icon="ep:refresh" />
          重置
        </el-button>
        <el-button
          type="warning"
          plain
          @click="handleImport"
          v-hasPermi="['labor:employee:import']"
        >
          <Icon icon="ep:upload" /> 导入
        </el-button>
        <el-button
          v-hasPermi="['system:role:export']"
          :loading="exportLoading"
          plain
          type="success"
          @click="handleExport"
        >
          <Icon class="mr-5px" icon="ep:download" />
          导出
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list">
      <el-table-column align="center" label="员工编号" prop="employeeId" width="100" />
      <el-table-column label="身份证号码" align="center" prop="idCardNumber" width="180" />
      <el-table-column label="员工姓名" align="center" prop="username" :show-overflow-tooltip="true" />
      <el-table-column label="派遣单位" align="center" prop="dispatchCompany" width="200" :show-overflow-tooltip="true" />
      <el-table-column label="入职时间" align="center" prop="entryDate" width="120" />
      <el-table-column label="考勤周期" align="center" prop="attendancePeriod" />
      <el-table-column label="标准工时" align="center" prop="standardHours" width="100" />
      <el-table-column label="加班时间" align="center" prop="overtimeHours" width="100" />
      <el-table-column label="缺勤时间" align="center" prop="absenceHours" width="100" />
      <el-table-column label="年假标准" align="center" prop="annualLeaveStandard" width="100" />
      <el-table-column label="已请天数" align="center" prop="usedLeaveDays" width="100" />
      <el-table-column label="剩余年假" align="center" prop="remainingLeaveDays" width="100" />
    </el-table>
    <!-- 分页 -->
    <Pagination
      v-model:limit="queryParams.pageSize"
      v-model:page="queryParams.pageNo"
      :total="total"
      @pagination="getList"
    />
  </ContentWrap>

  <!-- 表单弹窗：添加/修改 -->
  <!-- 表单弹窗：添加/修改 -->
  <AttendanceImportForm ref="importFormRef" @success="getList" />
</template>
<script lang="ts" setup>
import download from '@/utils/download'
import * as AttendanceApi from '@/api/labor/attendance'
import AttendanceImportForm from './AttendanceImportForm.vue'

defineOptions({ name: 'LaborAttendance' })

const message = useMessage() // 消息弹窗
useI18n() // 国际化
 // 国际化

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: undefined,
  createTime: undefined as [string, string] | undefined
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查询角色列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await AttendanceApi.getAttendancePage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value.resetFields()
  handleQuery()
}

const importFormRef = ref()
const handleImport = () => {
  importFormRef.value.open()
}


/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await AttendanceApi.exportAttendance(queryParams)
    download.excel(data, '考勤列表.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
