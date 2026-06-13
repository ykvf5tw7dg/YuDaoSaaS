<template>
  <Dialog v-model="dialogVisible" :title="dialogTitle" width="920px" scroll max-height="72vh">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="120px"
      v-loading="formLoading"
    >
      <div class="form-section-title">一、基础信息区</div>
      <el-row :gutter="16">
        <el-col :span="12">
          <el-form-item label="工号" prop="jobNumber">
            <el-input v-model="formData.jobNumber" maxlength="20" placeholder="请输入工号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="真实姓名" prop="name">
            <el-input v-model="formData.name" maxlength="30" placeholder="请输入真实姓名" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="性别" prop="gender">
            <el-select v-model="formData.gender" placeholder="请选择性别">
              <el-option
                v-for="dict in genderOptions"
                :key="dict.value"
                :label="dict.label"
                :value="getGenderValue(dict.label)"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="身份证号" prop="idCardNo">
            <el-input v-model="formData.idCardNo" maxlength="18" placeholder="请输入身份证号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="手机号" prop="mobile">
            <el-input v-model="formData.mobile" maxlength="11" placeholder="请输入手机号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="企业微信 ID" prop="wecomId">
            <el-input v-model="formData.wecomId" maxlength="30" placeholder="请输入企业微信 ID" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="考勤号" prop="attendanceNo">
            <el-input v-model="formData.attendanceNo" maxlength="20" placeholder="请输入考勤号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="状态" prop="status">
            <el-select v-model="formData.status" placeholder="请选择状态">
              <el-option
                v-for="dict in statusOptions"
                :key="dict.value"
                :label="dict.label"
                :value="getStatusValue(dict.label)"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <div class="form-section-title">二、组织与考勤区</div>
      <el-row :gutter="16">
        <el-col :span="12">
          <el-form-item label="公司" prop="companyName">
            <el-select
              v-model="formData.companyName"
              placeholder="请选择公司"
              @change="handleCompanyChange"
            >
              <el-option
                v-for="item in companyOptions"
                :key="item.orgCode"
                :label="item.orgName"
                :value="item.orgName"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="部门名称" prop="orgId">
            <el-tree-select
              :key="formData.companyName || 'all-company'"
              v-model="formData.orgId"
              :data="deptTreeOptions"
              :props="treeProps"
              check-strictly
              clearable
              filterable
              placeholder="请选择部门"
              popper-class="org-tree-select-popper"
              render-after-expand="false"
              value-key="orgId"
              @change="handleDeptChange"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="部门 ID" prop="deptId">
            <el-select v-model="formData.deptId" placeholder="请选择部门 ID" disabled>
              <el-option
                v-if="formData.deptId"
                :label="String(formData.deptId)"
                :value="formData.deptId"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="默认班次" prop="defaultShift">
            <el-select v-model="formData.defaultShift" filterable placeholder="请选择默认班次">
              <el-option
                v-for="item in shiftOptionList"
                :key="item.shiftId || item.schcode"
                :label="`${item.schcode}${item.shiftName ? ` - ${item.shiftName}` : ''}`"
                :value="item.schcode"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="考勤归属地" prop="attendanceLocation">
            <el-select v-model="formData.attendanceLocation" placeholder="请选择考勤归属地">
              <el-option
                v-for="dict in attendanceLocationOptions"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <div class="form-section-title">三、日期与工龄区</div>
      <el-row :gutter="16">
        <el-col :span="12">
          <el-form-item label="入职日期" prop="entryDate">
            <el-date-picker
              v-model="formData.entryDate"
              type="date"
              value-format="YYYY-MM-DD"
              placeholder="请选择入职日期"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="参加工作时间" prop="workStartDate">
            <el-date-picker
              v-model="formData.workStartDate"
              type="date"
              value-format="YYYY-MM-DD"
              placeholder="请选择参加工作时间"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="社会工龄" prop="socialSeniority">
            <el-input v-model="formData.socialSeniority" readonly />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="离职日期" prop="leaveDate">
            <el-date-picker
              v-model="formData.leaveDate"
              type="date"
              value-format="YYYY-MM-DD"
              placeholder="请选择离职日期"
              :disabled="formData.status !== 'inactive'"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="入职时间" prop="entryDateAlias">
            <el-input v-model="formData.entryDate" readonly />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="司龄" prop="companySeniority">
            <el-input v-model="formData.companySeniority" readonly />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" :loading="formLoading" @click="submitForm">保存</el-button>
    </template>
  </Dialog>
</template>

<script setup lang="ts">
import dayjs from 'dayjs'
import type { FormInstance, FormRules } from 'element-plus'
import type * as OrgApi from '@/api/system/org'
import * as ShiftApi from '@/api/system/shift'
import { DICT_TYPE, getIntDictOptions, getStrDictOptions } from '@/utils/dict'
import { handleTree } from '@/utils/tree'

export type EmployeeStatus = 'active' | 'inactive'
export type EmployeeGender = 'male' | 'female' | 'unknown'

type OrgTreeNode = OrgApi.OrgVO & { children?: OrgTreeNode[] }
type CompanyOption = {
  orgCode: string
  orgName: string
}
const treeProps = { value: 'orgId', label: 'orgName', children: 'children' }

export interface EmployeeVO {
  id?: number
  jobNumber: string
  name: string
  gender: EmployeeGender
  idCardNo: string
  mobile: string
  wecomId?: string
  attendanceNo: string
  status: EmployeeStatus
  companyName: string
  deptName: string
  deptId?: number
  orgId?: number
  orgCode?: string
  orgName?: string
  defaultShift: string
  attendanceLocation: string
  entryDate: string
  workStartDate?: string
  socialSeniority: string
  leaveDate?: string
  companySeniority: string
  attendanceStatus?: 'active' | 'inactive'
  autoSyncWecom?: boolean
}

const props = defineProps<{
  employeeList: EmployeeVO[]
  orgList: OrgTreeNode[]
  allOrgList: OrgTreeNode[]
  companyOptions: CompanyOption[]
  loading?: boolean
}>()

const emit = defineEmits<{
  (e: 'success', value: EmployeeVO, type: 'create' | 'update'): void
}>()

const dialogVisible = ref(false)
const dialogTitle = ref('')
const formLoading = ref(false)
const formType = ref<'create' | 'update'>('create')
const formRef = ref<FormInstance>()
const shiftOptionList = ref<ShiftApi.ShiftRespVO[]>([])

const companyAttendanceLocationLabelMap: Record<string, string> = {
  凤凰光学股份有限公司: '股份上饶',
  股份本部: '股份上饶',
  江西凤凰光学科技有限公司: '科技上饶',
  江西凤凰光学科技有限公司杭州分公司: '股份杭分',
  '凤凰智能电子(杭州)有限公司': '杭州智电',
  '协益电子(苏州)有限公司': '苏州协益'
}

const deptTree = ref<OrgTreeNode[]>([])
const deptTreeOptions = computed(() => deptTree.value)
const flatOrgList = computed(() => flattenTree(deptTree.value).filter((item) => !!item.orgId))
const companyOptions = computed(() => props.companyOptions)
const genderOptions = computed(() => getIntDictOptions(DICT_TYPE.GENDER))
const statusOptions = computed(() => getIntDictOptions(DICT_TYPE.EMP_STATUS))
const attendanceLocationOptions = computed(() => getStrDictOptions(DICT_TYPE.ATTENDANCE_LOCATION))

const isDeptInSelectedCompany = (orgCode?: string, companyName?: string) => {
  if (!orgCode || !companyName) return false
  const selectedCompany = props.companyOptions.find((item) => item.orgName === companyName)
  if (!selectedCompany?.orgCode) return false
  return orgCode.startsWith(selectedCompany.orgCode)
}

const getGenderValue = (label?: string): EmployeeGender => {
  if (label?.includes('男')) return 'male'
  if (label?.includes('女')) return 'female'
  return 'unknown'
}

const getStatusValue = (label?: string): EmployeeStatus => {
  if (label?.includes('离')) return 'inactive'
  return 'active'
}

const getAttendanceLocationValue = (companyName?: string) => {
  const label = companyAttendanceLocationLabelMap[companyName || '']
  if (!label) return ''
  return attendanceLocationOptions.value.find((item) => item.label === label)?.value || ''
}

const createDefaultFormData = (): EmployeeVO => ({
  jobNumber: '',
  name: '',
  gender: 'unknown',
  idCardNo: '',
  mobile: '',
  wecomId: '',
  attendanceNo: '',
  status: 'active',
  companyName: '',
  deptName: '',
  deptId: undefined,
  orgId: undefined,
  orgCode: '',
  orgName: '',
  defaultShift: '',
  attendanceLocation: '',
  entryDate: '',
  workStartDate: '',
  socialSeniority: '0.0 年',
  leaveDate: '',
  companySeniority: '0.0 年',
  attendanceStatus: 'active',
  autoSyncWecom: true
})

const formData = reactive<EmployeeVO>(createDefaultFormData())

const identityCodeWeights = [7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2]
const identityCodeChecks = ['1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2']

const validateJobNumber = (_rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (!value) return callback(new Error('请输入工号'))
  if (!/^[A-Za-z0-9_-]{4,20}$/.test(value)) {
    return callback(new Error('工号仅支持数字、字母、下划线或短横线，长度 4-20 位'))
  }
  const duplicated = props.employeeList.some(
    (item) => item.jobNumber === value && item.id !== formData.id
  )
  if (duplicated) return callback(new Error('工号已存在'))
  callback()
}

const validateName = (_rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (!value) return callback(new Error('请输入真实姓名'))
  if (!/^[\u4e00-\u9fa5A-Za-z·\s]{2,30}$/.test(value)) {
    return callback(new Error('真实姓名仅支持中文、英文、空格和间隔点'))
  }
  callback()
}

const validateIdCardNo = (_rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (!value) return callback(new Error('请输入身份证号'))
  const upperValue = value.toUpperCase()
  if (!/^\d{17}[\dX]$/.test(upperValue)) {
    return callback(new Error('身份证号需为 18 位，最后一位可为大写 X'))
  }
  const checksum = upperValue
    .slice(0, 17)
    .split('')
    .reduce((sum, current, index) => sum + Number(current) * identityCodeWeights[index], 0)
  if (identityCodeChecks[checksum % 11] !== upperValue[17]) {
    return callback(new Error('身份证号校验码不正确'))
  }
  const duplicated = props.employeeList.some(
    (item) => item.idCardNo === upperValue && item.id !== formData.id
  )
  if (duplicated) return callback(new Error('身份证号已存在'))
  callback()
}

const validateMobile = (_rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (!value) return callback(new Error('请输入手机号'))
  if (!/^1[3-9]\d{9}$/.test(value)) return callback(new Error('请输入正确的 11 位大陆手机号'))
  const duplicated = props.employeeList.some(
    (item) => item.mobile === value && item.id !== formData.id
  )
  if (duplicated) return callback(new Error('手机号已存在'))
  callback()
}

const validateWecomId = (_rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (!value) return callback()
  if (/^\d+$/.test(value) && !/^1[3-9]\d{9}$/.test(value)) {
    return callback(new Error('企业微信 ID 为手机号时需满足手机号格式'))
  }
  if (!/^[A-Za-z0-9@._-]{2,30}$/.test(value)) {
    return callback(new Error('企业微信 ID 格式不正确'))
  }
  callback()
}

const validateAttendanceNo = (_rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (!value) return callback(new Error('请输入考勤号'))
  if (!/^\d{4,20}$/.test(value)) return callback(new Error('考勤号仅支持数字，长度 4-20 位'))
  const duplicated = props.employeeList.some(
    (item) => item.attendanceNo === value && item.id !== formData.id
  )
  if (duplicated) return callback(new Error('考勤号已存在'))
  callback()
}

const validateDateNotAfterToday = (label: string, value?: string) => {
  if (!value) return true
  return !dayjs(value).isAfter(dayjs(), 'day') || `${label}不能晚于当前日期`
}

const validateEntryDate = (_rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (!value) return callback(new Error('请选择入职日期'))
  const result = validateDateNotAfterToday('入职日期', value)
  if (result !== true) return callback(new Error(result))
  if (formData.leaveDate && dayjs(value).isAfter(dayjs(formData.leaveDate), 'day')) {
    return callback(new Error('入职日期不能晚于离职日期'))
  }
  callback()
}

const validateWorkStartDate = (
  _rule: unknown,
  value: string,
  callback: (error?: Error) => void
) => {
  const result = validateDateNotAfterToday('参加工作时间', value)
  if (result !== true) return callback(new Error(result))
  callback()
}

const validateLeaveDate = (_rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (formData.status === 'inactive' && !value) {
    return callback(new Error('离职状态下必须填写离职日期'))
  }
  if (!value) return callback()
  const result = validateDateNotAfterToday('离职日期', value)
  if (result !== true) return callback(new Error(result))
  if (formData.entryDate && dayjs(value).isBefore(dayjs(formData.entryDate), 'day')) {
    return callback(new Error('离职日期不能早于入职日期'))
  }
  callback()
}

const formRules: FormRules = {
  jobNumber: [{ required: true, validator: validateJobNumber, trigger: 'blur' }],
  name: [{ required: true, validator: validateName, trigger: 'blur' }],
  gender: [{ required: true, message: '请选择性别', trigger: 'change' }],
  idCardNo: [{ required: true, validator: validateIdCardNo, trigger: 'blur' }],
  mobile: [{ required: true, validator: validateMobile, trigger: 'blur' }],
  wecomId: [{ validator: validateWecomId, trigger: 'blur' }],
  attendanceNo: [{ required: true, validator: validateAttendanceNo, trigger: 'blur' }],
  status: [{ required: true, message: '请选择状态', trigger: 'change' }],
  companyName: [{ required: true, message: '请选择公司', trigger: 'change' }],
  orgId: [{ required: true, message: '请选择部门名称', trigger: 'change' }],
  deptId: [{ required: true, message: '部门 ID 未生成', trigger: 'change' }],
  defaultShift: [{ required: true, message: '请选择默认班次', trigger: 'change' }],
  attendanceLocation: [{ required: true, message: '请选择考勤归属地', trigger: 'change' }],
  entryDate: [{ required: true, validator: validateEntryDate, trigger: 'change' }],
  workStartDate: [{ validator: validateWorkStartDate, trigger: 'change' }],
  leaveDate: [{ validator: validateLeaveDate, trigger: 'change' }]
}

const flattenTree = (nodes: OrgTreeNode[]): OrgTreeNode[] => {
  return nodes.flatMap((node) => [node, ...(node.children ? flattenTree(node.children) : [])])
}

const syncDerivedFields = () => {
  formData.socialSeniority = calculateYears(formData.workStartDate)
  formData.companySeniority = calculateYears(
    formData.entryDate,
    formData.status === 'inactive' ? formData.leaveDate : undefined
  )
  formData.attendanceStatus = formData.status === 'inactive' ? 'inactive' : 'active'
  if (formData.status === 'active') {
    formData.leaveDate = ''
  }
}

const calculateYears = (startDate?: string, endDate?: string) => {
  if (!startDate) return '0.0 年'
  const start = dayjs(startDate)
  const end = endDate ? dayjs(endDate) : dayjs()
  if (!start.isValid() || !end.isValid() || end.isBefore(start, 'day')) return '0.0 年'
  return `${(end.diff(start, 'day') / 365).toFixed(1)} 年`
}

const handleCompanyChange = async () => {
  formData.attendanceLocation = getAttendanceLocationValue(formData.companyName)
  loadDeptTreeByCompany(formData.companyName)
  const currentDept = flatOrgList.value.find((item) => item.orgId === formData.orgId)
  if (!currentDept || !isDeptInSelectedCompany(currentDept.orgCode, formData.companyName)) {
    formData.orgId = undefined
    formData.deptId = undefined
    formData.deptName = ''
    formData.orgCode = ''
    formData.orgName = ''
  }
}

const handleDeptChange = (orgId?: number) => {
  const dept = flatOrgList.value.find((item) => item.orgId === orgId)
  formData.deptId = dept?.orgId
  formData.deptName = dept?.orgName || ''
  formData.orgCode = dept?.orgCode || ''
  formData.orgName = dept?.orgName || ''
  if (!formData.companyName && dept?.orgCode) {
    const matchedCompany = props.companyOptions.find((item) =>
      (dept.orgCode || '').startsWith(item.orgCode)
    )
    formData.companyName = matchedCompany?.orgName || ''
  }
  if (formData.companyName) {
    formData.attendanceLocation = getAttendanceLocationValue(formData.companyName)
  }
}

const resetForm = () => {
  Object.assign(formData, createDefaultFormData())
  formRef.value?.resetFields()
}

const loadDeptTreeByCompany = (companyName?: string) => {
  const selectedCompany = props.companyOptions.find((item) => item.orgName === companyName)
  if (!selectedCompany?.orgCode) {
    deptTree.value = props.orgList
    return
  }
  const source = props.allOrgList.filter((item) =>
    (item.orgCode || '').startsWith(selectedCompany.orgCode)
  )
  deptTree.value = handleTree(
    source as unknown as Tree[],
    'orgId',
    'parentId',
    'children'
  ) as unknown as OrgTreeNode[]
}

const loadShiftOptions = async () => {
  shiftOptionList.value = await ShiftApi.getShiftList()
}

const open = async (type: 'create' | 'update', row?: EmployeeVO) => {
  dialogVisible.value = true
  dialogTitle.value = type === 'create' ? '新增员工信息' : '编辑员工信息'
  formType.value = type
  resetForm()
  formLoading.value = true
  try {
    await loadShiftOptions()
    if (row) {
      Object.assign(formData, {
        ...createDefaultFormData(),
        ...row,
        idCardNo: row.idCardNo?.toUpperCase() || '',
        leaveDate: row.leaveDate || '',
        workStartDate: row.workStartDate || '',
        wecomId: row.wecomId || ''
      })
    }
    loadDeptTreeByCompany(formData.companyName)
    syncDerivedFields()
    await nextTick()
    formRef.value?.clearValidate()
  } finally {
    formLoading.value = false
  }
}

const submitForm = async () => {
  await formRef.value?.validate()
  formLoading.value = true
  try {
    syncDerivedFields()
    if (formData.autoSyncWecom && /^1[3-9]\d{9}$/.test(formData.mobile || '')) {
      formData.wecomId = formData.mobile
    }
    emit(
      'success',
      {
        ...formData,
        idCardNo: formData.idCardNo.toUpperCase()
      },
      formType.value
    )
    dialogVisible.value = false
  } finally {
    formLoading.value = false
  }
}

watch(
  () => [formData.workStartDate, formData.entryDate, formData.leaveDate, formData.status],
  () => syncDerivedFields()
)

watch(
  () => formData.status,
  () => {
    if (formData.status === 'active') {
      formData.leaveDate = ''
    }
  }
)

watch(
  () => formData.mobile,
  (value) => {
    if (formData.autoSyncWecom && /^1[3-9]\d{9}$/.test(value || '')) {
      formData.wecomId = value
    }
  }
)

defineExpose({ open })
</script>

<style scoped>
.form-section-title {
  margin: 4px 0 16px;
  font-size: 15px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

:deep(.org-tree-select-popper .el-scrollbar) {
  max-height: 320px;
}
</style>
