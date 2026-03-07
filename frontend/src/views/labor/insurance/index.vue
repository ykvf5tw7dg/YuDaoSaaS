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
      <el-form-item label="用工单位" prop="status">
        <el-select v-model="queryParams.status" class="!w-240px" clearable placeholder="请选择用工单位">
          <el-option
            v-for="dict in getIntDictOptions(DICT_TYPE.COMMON_STATUS)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="入职日期" prop="createTime">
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
          v-hasPermi="['system:role:create']"
          plain
          type="primary"
          @click="openForm('create')"
        >
          <Icon class="mr-5px" icon="ep:plus" />
          新增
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
      <el-table-column align="center" label="员工编号" prop="employeeId" width="120" />
      <el-table-column align="center" label="用工单位" prop="company" width="180" :show-overflow-tooltip="true" />
      <el-table-column align="center" label="姓名" prop="name" width="100" />
      <el-table-column align="center" label="身份证号" prop="idNumber" width="180" />
      <el-table-column align="center" label="入职日期" prop="entryDate" width="120" :formatter="formatDate" />

      <!-- 社保相关列 -->
      <el-table-column align="center" label="社保基数*养老" prop="pensionBase" width="120" :formatter="formatMoney" />
      <el-table-column align="center" label="社保基数*其他" prop="otherInsuranceBase" width="120" :formatter="formatMoney" />
      <el-table-column align="center" label="公积金基数" prop="housingFundBase" width="120" :formatter="formatMoney" />
      <el-table-column align="center" label="住房公积金" prop="housingFund" width="120" :formatter="formatMoney" />

      <!-- 社保扣款 -->
      <el-table-column align="center" label="养老保险" prop="pensionInsurance" width="120" :formatter="formatMoney" />
      <el-table-column align="center" label="医疗保险" prop="medicalInsurance" width="120" :formatter="formatMoney" />
      <el-table-column align="center" label="失业保险" prop="unemploymentInsurance" width="120" :formatter="formatMoney" />
      <el-table-column align="center" label="社保和公积金代扣小计" prop="totalInsuranceDeduction" width="150" :formatter="formatMoney" />

      <!-- 税金 -->
      <el-table-column align="center" label="当月应缴税金" prop="currentMonthTax" width="120" :formatter="formatMoney" />

      <!-- 单位缴纳部分 -->
      <el-table-column align="center" label="养老保险(单位)" prop="companyPension" width="140" :formatter="formatMoney" />
      <el-table-column align="center" label="地补养老保险" prop="localPensionSupplement" width="120" :formatter="formatMoney" />
      <el-table-column align="center" label="医疗保险(单位)" prop="companyMedical" width="140" :formatter="formatMoney" />
      <el-table-column align="center" label="失业保险(单位)" prop="companyUnemployment" width="140" :formatter="formatMoney" />
      <el-table-column align="center" label="工伤保险" prop="workInjuryInsurance" width="120" :formatter="formatMoney" />
      <el-table-column align="center" label="生育保险" prop="maternityInsurance" width="120" :formatter="formatMoney" />
      <el-table-column align="center" label="住房公积金(单位)" prop="companyHousingFund" width="150" :formatter="formatMoney" />
      <el-table-column align="center" label="社保和公积金小计" prop="totalCompanyContribution" width="150" :formatter="formatMoney" />
      <el-table-column :width="120" align="center" label="操作">
        <template #default="scope">
          <el-button
            v-hasPermi="['system:role:update']"
            link
            type="primary"
            @click="openForm('update', scope.row.id)"
          >
            编辑
          </el-button>
          <el-button
            v-hasPermi="['system:role:delete']"
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
          >
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 分页 -->
    <Pagination
      v-model:limit="queryParams.pageSize"
      v-model:page="queryParams.pageNo"
      :total="total"
      @pagination="getList"
    />
  </ContentWrap>
  <InsuranceImportForm ref="importFormRef" @success="getList" />

</template>
<script lang="ts" setup>
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import download from '@/utils/download'
import InsuranceImportForm from './InsuranceImportForm.vue'
import * as InsuranceApi from '@/api/labor/insurance'

defineOptions({ name: 'LaborInsurance' })

const message = useMessage() // 消息弹窗

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  code: '',
  name: '',
  status: undefined,
  createTime: []
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查询角色列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await InsuranceApi.getInsurancePage(queryParams)
    list.value = data.list || data
    total.value = data.length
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

/** 添加/修改操作 */
const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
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
    const data = await InsuranceApi.exportInsurance(queryParams)
    download.excel(data, '社保列表.xls')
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
