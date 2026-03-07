<template>
  <div class="h5-form-container">
    <van-form ref="formRef" :model="formData" :rules="formRules">
      <van-cell-group inset>
        <van-field
          v-model="formData.username"
          label="姓　　名"
          placeholder="请输入员工姓名"
          required
        />
        <van-field
          v-model="formData.idNumber"
          label="身份证号"
          placeholder="请输入身份证号"
          required
          :rules="[{ pattern: /^\d{17}[\dXx]$/, message: '请输入正确的身份证号' }]"
        />
        <van-field
          v-model="formData.mobile"
          label="联系电话"
          placeholder="请输入联系电话"
          required
          :rules="[{ pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号' }]"
        />
        <van-field
          v-model="formData.emergencyContact"
          label="紧急联系人"
          placeholder="请输入紧急联系人"
        />
        <van-field
          v-model="formData.emergencyContactMobile"
          label="紧急联系电话"
          placeholder="请输入紧急联系电话"
          :rules="[{ pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号' }]"
        />
        <van-field
          v-model="formData.clientCompanyName"
          is-link
          readonly
          label="用工单位"
          placeholder="请选择用工单位"
          @click="showCompanyPicker = true"
        />
        <van-popup v-model:show="showCompanyPicker" position="bottom">
          <van-picker
            title="选择用工单位"
            :columns="companyOptions"
            @confirm="onConfirmCompany"
            @cancel="showCompanyPicker = false"
            show-toolbar
          />
        </van-popup>
        <van-field
          v-model="formData.dispatchPosition"
          label="派遣岗位"
          placeholder="请输入派遣岗位"
        />
        <van-field
          v-model="formData.hireDate"
          label="入职时间"
          placeholder="请选择入职日期"
          readonly
          @click="showDatePicker = true"
        />
        <van-field
          v-model="formData.bankCardNumber"
          label="银行卡号"
          placeholder="请输入银行卡号"
          required
          :rules="[{ pattern: /^\d{16,19}$/, message: '请输入正确的银行卡号' }]"
        />
        <van-field
          v-model="formData.educationLevelText"
          is-link
          readonly
          label="学　　历"
          placeholder="请选择学历"
          @click="showEducationPicker = true"
        />
        <van-popup v-model:show="showEducationPicker" position="bottom">
          <van-picker
            title="选择学历"
            :columns="educationOptions"
            @confirm="onConfirmEducation"
            @cancel="showEducationPicker = false"
            show-toolbar
          />
        </van-popup>
        <van-field
          v-model="formData.major"
          label="专　　业"
          placeholder="请输入专业"
        />
      </van-cell-group>
    </van-form>

    <div class="form-actions">
      <van-button type="primary" block @click="submitForm">提交</van-button>
    </div>

    <van-popup v-model:show="showDatePicker" position="bottom">
      <van-date-picker
        v-model="currentDate"
        @confirm="onConfirmDate"
        @cancel="showDatePicker = false"
      />
    </van-popup>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { getDictOptions } from '@/utils/dict'
import { useI18n } from 'vue-i18n'
const { t } = useI18n()
import * as EmployeeApi from '@/api/labor/employee'
import * as CompanyApi from '@/api/labor/company'
import { showToast } from 'vant'
import type { EmployeeVO } from '@/api/labor/employee'
import { setToken } from '@/utils/auth'

const formData = ref<EmployeeVO>({
  id: '',
  employeeId: '',
  username: '',
  dispatchCompany: '',
  clientCompanyId: '',
  clientCompanyName: '',
  dispatchPosition: '',
  idNumber: '',
  hireDate: '',
  dispatchMonths: 12,
  probationMonths: 3,
  educationType: 'FT',
  educationLevel: 'BA', // 默认设置为本科
  educationLevelText: '本科', // 默认设置为本科
  major: '',
  yearOfGraduation: '',
  previousEmployer: '',
  mobile: '',
  emergencyContact: '',
  emergencyContactMobile: '',
  bankCardNumber: '',
  status: 0
})

const formRules = {
  username: [{ required: true, message: '员工姓名不能为空' }],
  idNumber: [{ required: true, message: '身份证号不能为空' }],
  mobile: [{ required: true, message: '联系电话不能为空' }],
  bankCardNumber: [{ required: true, message: '银行卡号不能为空' }]
}

const showDatePicker = ref(false)
const currentDate = ref([new Date().getFullYear(), new Date().getMonth(), new Date().getDate()])
const showCompanyPicker = ref(false)
const showEducationPicker = ref(false)
const companyOptions = ref<Array<{text: string, value: string}>>([])
const educationOptions = ref<Array<{text: string, value: string}>>([])
const loading = ref(false)

onMounted(() => {
  // 设置一个匿名访问token
  setToken({
    id: 0,
    accessToken: 'anonymous-token',
    refreshToken: 'anonymous-refresh-token',
    userId: 0,
    userType: 0,
    clientId: 'anonymous-client',
    expiresTime: Date.now() + 3600 * 1000
  })
  loadCompanies()
  educationOptions.value = getDictOptions('education_level').map(item => ({
    text: t(item.label),
    value: item.value
  }))
})

const loadCompanies = async () => {
  try {
    loading.value = true
    const res = await CompanyApi.getCompanyPage({})
    companyOptions.value = res.list.map(company => ({
      text: company.name,
      value: company.id.toString() // 确保value是字符串
    }))
  } catch (error) {
    showToast('加载公司列表失败')
    console.error('加载公司列表错误:', error)
  } finally {
    loading.value = false
  }
}

const onConfirmCompany = (value: any) => {
  try {
    // Vant Picker返回格式可能是{selectedValues: [], selectedOptions: []}
    const selectedOption = Array.isArray(value.selectedOptions) 
      ? value.selectedOptions[0]
      : value;

    if (!selectedOption || !selectedOption.value) {
      throw new Error('无效的选择数据');
    }

    // 更新公司ID但不显示
    formData.value.clientCompanyId = selectedOption.value;
    // 显示公司名称
    formData.value.clientCompanyName = selectedOption.text;
    showCompanyPicker.value = false;
  } catch (error) {
    console.error('选择用工单位错误:', error);
    showToast('选择用工单位失败');
  }
}

const onConfirmDate = (values: { selectedValues: number[] }) => {
  try {
    const [year, month, day] = values.selectedValues
    const formattedMonth = String(month).padStart(2, '0')
    const formattedDay = String(day).padStart(2, '0')
    formData.value.hireDate = `${year}-${formattedMonth}-${formattedDay}`
    showDatePicker.value = false
  } catch (error) {
    console.error('日期选择错误:', error)
    showToast('日期选择失败')
  }
}

const onConfirmEducation = (value: any) => {
  try {
    const selectedOption = Array.isArray(value.selectedOptions) 
      ? value.selectedOptions[0]
      : value;

    if (!selectedOption || !selectedOption.value) {
      throw new Error('无效的选择数据');
    }

    formData.value.educationLevel = selectedOption.value;
    formData.value.educationLevelText = selectedOption.text;
    formData.value.educationType = "FT";
    showEducationPicker.value = false;
  } catch (error) {
    console.error('选择学历错误:', error);
    showToast('选择学历失败');
  }
}

const submitForm = async () => {
  try {
    await EmployeeApi.createEmployee(formData.value)
    showToast('提交成功')
  } catch (error) {
    showToast('提交失败')
  }
}
</script>

<style scoped>
.h5-form-container {
  height: 100vh;
  padding: 16px;
  max-width: 100%;
  background-color: #f7f8fa;
}

.van-cell-group {
  margin-bottom: 16px;
}

.van-field {
  margin-bottom: 8px;
}

.form-actions {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  padding: 16px;
  background-color: #fff;
  box-shadow: 0 -1px 4px rgba(0, 0, 0, 0.1);
}
</style>
