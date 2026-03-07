import request from '@/config/axios'

export interface SalaryVO {
  employeeId: string
  company: string
  position: string
  name: string
  idNumber: string
  entryDate: string
  monthlySalary: number
  overtimePay: number
  allowance: number
  otherSubsidies: number
  deductions: number
  grossSalary: number
  pensionBase: number
  otherInsuranceBase: number
  housingFundBase: number
  housingFund: number
  pensionInsurance: number
  medicalInsurance: number
  unemploymentInsurance: number
  totalInsuranceDeduction: number
  pretaxSalary: number
  accumulatedSalary: number
  taxDeductions: number
  taxThreshold: number
  taxableSalary: number
  totalTax: number
  paidTax: number
  currentMonthTax: number
  postTaxAdjustment: number
  netSalary: number
  remarks: string
  pensionInsurance2: number
  localPensionSupplement: number
  medicalInsurance2: number
  unemploymentInsurance2: number
  workInjuryInsurance: number
  maternityInsurance: number
  housingFund2: number
  totalInsurance: number
  totalLaborCost: number
  bankCardNumber: string
  bankName: string
  operationFee: number
  vatAndSurcharge: number
}

export interface SalaryPageReqVO {
  pageNo?: number
  pageSize?: number
  username?: string
  createTime?: string[]
}

// 查询员工分页
export const getSalaryPage = (params: SalaryPageReqVO) => {
  return request.get({ url: '/labor-api/salary/page', params })
}

// 创建员工
export const createSalary= (data: SalaryVO) => {
  return request.post({ url: '/labor-api/salary/create', data })
}

// 修改员工
export const updateSalary = (data: SalaryVO) => {
  return request.put({ url: '/labor-api/salary/update', data })
}

// 删除员工
export const deleteSalary = (id: string) => {
  return request.delete({ url: '/labor-api/salary/delete?id=' + id })
}

// 导出员工
export const exportSalary = (params: SalaryPageReqVO) => {
  return request.get({ url: '/labor-api/salary/export', params })
}

// 导入薪酬数据
export const importData = (data: FormData) => {
  return request.upload({ 
    url: '/labor-api/salary/import',
    data,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 下载导入模板
export const downloadTemplate = () => {
  return request.download({
    url: '/labor-api/salary/import-template',
    responseType: 'blob'
  })
}

export interface PayslipSendReqVO {
  mailConfig: MailConfig
}

export interface PayslipSendResponse {
  message: string
  sessionId: string
  status: string
}

export interface MailConfig {
  server: string
  port: number
  username: string
  password: string
  from_address: string
}

// 
export const loadMailConfig = () => {
  return request.get({ url: '/labor-api/salary/load-config'})
}

export const saveMailConfig = (mailConfig:MailConfig) => {
  return request.post({ 
    url: '/labor-api/salary/save-config',
    data: mailConfig,
    headers: {
      'Content-Type': 'application/json'
    }
  })
}

// 发送工资条
export const sendPayslip = (data: FormData) => {
  return request.upload<PayslipSendResponse>({
    url: '/labor-api/salary/process-salary-file',
    data,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}
