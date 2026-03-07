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
        <el-button
          plain
          type="success"
          @click="sendSalarySlip"
        >
          <Icon class="mr-5px" icon="ep:download" />
          发送工资单
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list">
      <el-table-column align="center" label="员工编号" prop="employeeId" width="120"/>
      <el-table-column align="center" label="用工单位" prop="company" />
      <el-table-column label="岗位" align="center" prop="position"/>
      <el-table-column align="center" label="姓名" prop="name" />
      <el-table-column align="center" label="身份证号" prop="idNumber" width="200"/>
      <el-table-column align="center" label="入职日期" :formatter="dateFormatter2" prop="entryDate" width="120" />
      <el-table-column align="center" label="月发标准" prop="monthlySalary"/>
      <el-table-column align="center" label="加班工资" prop="overtimePay"/>
      <el-table-column align="center" label="津补贴" prop="allowance"/>
      <el-table-column align="center" label="其他补款项" prop="otherSubsidies"/>
      <el-table-column align="center" label="扣薪项" prop="deductions"/>
      <el-table-column align="center" label="当月应发" prop="grossSalary"/>
      <el-table-column align="center" label="社保基数*养老" prop="pensionBase"/>
      <el-table-column align="center" label="社保基数*其他" prop="otherInsuranceBase"/>
      <el-table-column align="center" label="公积金基数" prop="housingFundBase"/>
      <el-table-column align="center" label="住房公积金" prop="housingFund"/>
      <el-table-column align="center" label="养老保险" prop="pensionInsurance"/>
      <el-table-column align="center" label="医疗保险" prop="medicalInsurance"/>
      <el-table-column align="center" label="失业保险" prop="unemploymentInsurance"/>
      <el-table-column align="center" label="社保和公积金代扣小计" prop="totalInsuranceDeduction"/>
      <el-table-column align="center" label="当月税前工资合计" prop="pretaxSalary"/>
      <el-table-column align="center" label="累计工资" prop="accumulatedSalary"/>
      <el-table-column align="center" label="累计个税专项扣除" prop="taxDeductions"/>
      <el-table-column align="center" label="累计起征点" prop="taxThreshold"/>
      <el-table-column align="center" label="累计应税工资" prop="taxableSalary"/>
      <el-table-column align="center" label="累计税金合计" prop="totalTax"/>
      <el-table-column align="center" label="之前月份已缴纳税金合计" prop="paidTax"/>
      <el-table-column align="center" label="当月应缴税金" prop="currentMonthTax"/>
      <el-table-column align="center" label="税后调整" prop="postTaxAdjustment"/>
      <el-table-column align="center" label="实发工资" prop="netSalary"/>
      <el-table-column align="center" label="备注" prop="remarks"/>
      <el-table-column align="center" label="养老保险" prop="pensionInsurance2"/>
      <el-table-column align="center" label="地补养老保险" prop="localPensionSupplement"/>
      <el-table-column align="center" label="医疗保险" prop="medicalInsurance2"/>
      <el-table-column align="center" label="失业保险" prop="unemploymentInsurance2"/>
      <el-table-column align="center" label="工伤保险" prop="workInjuryInsurance"/>
      <el-table-column align="center" label="生育保险" prop="maternityInsurance"/>
      <el-table-column align="center" label="住房公积金" prop="housingFund2"/>
      <el-table-column align="center" label="社保和公积金小计" prop="totalInsurance"/>
      <el-table-column align="center" label="人力成本总计" prop="totalLaborCost"/>
      <el-table-column align="center" label="工资卡卡号" prop="bankCardNumber" width="200"/>
      <el-table-column align="center" label="所属银行" prop="bankName"/>
      <el-table-column align="center" label="运营费" prop="operationFee"/>
      <el-table-column align="center" label="增值税及附加" prop="vatAndSurcharge"/>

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
  <SalaryImportForm ref="importFormRef" @success="getList" />
  <PayslipSendDialog ref="payslipSendFormRef"/>
</template>
<script lang="ts" setup>
import download from '@/utils/download'
import * as SalaryApi from '@/api/labor/salary'
import SalaryImportForm from './SalaryImportForm.vue'
import PayslipSendDialog from './PayslipSendDialog.vue'

defineOptions({ name: 'LaborSalary' })

const message = useMessage() // 消息弹窗
useI18n() // 国际化
 // 国际化

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  createTime: [],
  name: ''
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查薪酬列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await SalaryApi.getSalaryPage(queryParams)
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

const importFormRef = ref()
const handleImport = () => {
  importFormRef.value.open()
}

/** 添加/修改操作 */
const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}



/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await SalaryApi.exportSalary(queryParams)
    download.excel(data, '薪酬列表.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

const payslipSendFormRef = ref()
const sendSalarySlip = () => {
  payslipSendFormRef.value.open('send')
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
