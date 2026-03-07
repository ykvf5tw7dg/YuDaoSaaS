<template>
  <Dialog v-model="dialogVisible" :title="dialogTitle" width="800px">
    <el-form ref="formRef" v-loading="formLoading" :model="formData" :rules="formRules" label-width="120px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="员工编号" prop="employeeId">
            <el-input v-model="formData.employeeId" placeholder="请输入员工ID" />
          </el-form-item>
          <el-form-item label="员工姓名" prop="username">
            <el-input v-model="formData.username" placeholder="请输入员工姓名" />
          </el-form-item>
          <el-form-item label="派遣单位" prop="dispatchCompany">
            <el-input v-model="formData.dispatchCompany" placeholder="请输入派遣单位" />
          </el-form-item>
          <el-form-item label="用工单位" prop="clientCompanyId">
            <el-select
v-model="formData.clientCompanyId" placeholder="请选择用工单位" clearable
              :loading="companyLoading">
              <el-option v-for="item in companyList" :key="item.id" :label="item.name" :value="item.id" />
            </el-select>
          </el-form-item>
          <el-form-item label="派遣岗位" prop="dispatchPosition">
            <el-input v-model="formData.dispatchPosition" placeholder="请输入派遣岗位" />
          </el-form-item>
          <el-form-item label="身份证号" prop="idNumber">
            <el-input v-model="formData.idNumber" placeholder="请输入身份证号" />
          </el-form-item>
          <el-form-item label="入职时间" prop="hireDate">
            <el-date-picker
v-model="formData.hireDate" type="date" placeholder="请选择入职期" value-format="YYYY-MM-DD"
              format="YYYY-MM-DD" style="width: 100%;" />
          </el-form-item>
          <el-form-item label="派遣期限(月)" prop="dispatchMonths">
            <el-input-number
v-model.number="formData.dispatchMonths" :min="1" />
          </el-form-item>
          <el-form-item label="试用期(月)" prop="probationMonths">
            <el-input-number
v-model.number="formData.probationMonths" :min="1" :max="12" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="学历类型" prop="educationType">
            <el-select v-model="formData.educationType" placeholder="请选择学历类型" clearable>
              <el-option 
                v-for="dict in getDictOptions('education_background_type')"
                :key="dict.value"
                :label="t(dict.label)"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="学历级别" prop="educationLevel">
            <el-select v-model="formData.educationLevel" placeholder="请选择学历级别" clearable>
              <el-option 
                v-for="dict in getDictOptions('education_level')"
                :key="dict.value"
                :label="t(dict.label)"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="专业" prop="major">
            <el-input v-model="formData.major" placeholder="请输入专业" />
          </el-form-item>
          <el-form-item label="毕业年份" prop="yearOfGraduation">
            <el-input v-model="formData.yearOfGraduation" placeholder="请输入毕业年份" />
          </el-form-item>
          <el-form-item label="前任雇主" prop="previousEmployer">
            <el-input v-model="formData.previousEmployer" placeholder="请输入前任雇主" />
          </el-form-item>
          <el-form-item label="联系电话" prop="mobile">
            <el-input v-model="formData.mobile" placeholder="请输入联系电话" />
          </el-form-item>
          <el-form-item label="紧急联系人" prop="emergencyContact">
            <el-input v-model="formData.emergencyContact" placeholder="请输入紧急联系人" />
          </el-form-item>
          <el-form-item label="银行卡号" prop="bankCardNumber">
            <el-input v-model="formData.bankCardNumber" placeholder="请输入银行卡号" />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <template #footer>
      <el-button type="primary" @click="submitForm">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>

<script lang="ts" setup>
import * as EmployeeApi from '@/api/labor/employee'
import { getCompanyPage } from '@/api/labor/company'
import { FormRules } from 'element-plus'
import { getDictOptions } from '@/utils/dict'

defineOptions({ name: 'EmployeeForm' })

const { t } = useI18n()
const message = useMessage()

const dialogVisible = ref(false)
const dialogTitle = ref('')
const formLoading = ref(false)
const companyLoading = ref(false)
const formType = ref('')
const companyList = ref<Array<{ id: string, name: string }>>([])
const formData = ref<Partial<EmployeeApi.EmployeeVO>>({
  id: '',
  employeeId: '',
  username: '',
  dispatchCompany: '',
  clientCompanyId: 0,
  dispatchPosition: '',
  idNumber: '',
  hireDate: '',
  probationMonths: 3,
  educationType: '',
  educationLevel: '',
  major: '',
  yearOfGraduation: '',
  previousEmployer: '',
  mobile: '',
  emergencyContact: '',
  bankCardNumber: ''
})

const formRules = reactive<FormRules>({
  username: [{ required: true, message: '员工姓名不能为空', trigger: 'blur' }],
  idNumber: [
    { required: true, message: '身份证号不能为空', trigger: 'blur' },
    { pattern: /^\d{17}[\dXx]$/, message: '请输入正确的身份证号', trigger: 'blur' }
  ],
  mobile: [
    { required: true, message: '联系电话不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  bankCardNumber: [
    { required: true, message: '银行卡号不能为空', trigger: 'blur' },
    { pattern: /^\d{16,19}$/, message: '请输入正确的银行卡号', trigger: 'blur' }
  ]
})

const formRef = ref()

const open = async (type: string, id?: string) => {
  dialogVisible.value = true
  dialogTitle.value = t('action.' + type)
  formType.value = type
  resetForm()

  // 获取用工单位列表
  companyLoading.value = true
  try {
    const res = await getCompanyPage({})
    companyList.value = res.list || res
  } finally {
    companyLoading.value = false
  }

  if (id) {
    formLoading.value = true
    try {
      const res = await EmployeeApi.getEmployeePage({ id: String(id) } as EmployeeApi.EmployeePageReqVO)
      const employee = res.list[0] || res[0]
      if (employee.educationBackground) {
        const [educationType, educationLevel] = employee.educationBackground.split(',')
        employee.educationType = educationType
        employee.educationLevel = educationLevel
      }
      Object.assign(formData.value, employee)
    } finally {
      formLoading.value = false
    }
  }
}

defineExpose({ open }) // 提供 open 方法，用于打开弹窗
const emit = defineEmits(['success'])

const submitForm = async () => {
  const valid = await formRef.value?.validate()
  if (!valid) return

  formLoading.value = true
  try {
    if (formType.value === 'create') {
      await EmployeeApi.createEmployee(formData.value as EmployeeApi.EmployeeVO)
      message.success(t('common.createSuccess'))
    } else {
      await EmployeeApi.updateEmployee(formData.value as EmployeeApi.EmployeeVO)
      message.success(t('common.updateSuccess'))
    }
    dialogVisible.value = false
    emit('success')
  } finally {
    formLoading.value = false
  }
}

const resetForm = () => {
  formData.value = {
    employeeId: '',
    username: '',
    dispatchCompany: '',
    clientCompanyId: 0,
    dispatchPosition: '',
    idNumber: '',
    hireDate: '',
    probationMonths: 3,
    educationType: '',
    educationLevel: '',
    major: '',
    yearOfGraduation: '',
    previousEmployer: '',
    mobile: '',
    emergencyContact: '',
    bankCardNumber: ''
  }
  formRef.value?.resetFields()
}
</script>
