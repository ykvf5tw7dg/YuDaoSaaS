import request from '@/config/axios'

export interface InsuranceVO {
        employeeId: string,
        company: string,
        name: string,
        idNumber: string,
        entryDate: string,
        pensionBase: number,
        otherInsuranceBase: number,
        housingFundBase: number,
        housingFund: number,
        pensionInsurance: number,
        medicalInsurance: number,
        unemploymentInsurance: number,
        totalInsuranceDeduction: number,
        currentMonthTax: number,
        companyPension: number,
        localPensionSupplement: number,
        companyMedical: number,
        companyUnemployment: number,
        workInjuryInsurance: number,
        maternityInsurance: number,
        companyHousingFund: number,
        totalCompanyContribution: number
}

export interface InsurancePageReqVO {
  pageNo?: number
  pageSize?: number
  username?: string
  createTime?: string[]
}

// 查询员工分页
export const getInsurancePage = (params: InsurancePageReqVO) => {
  return request.get({ url: '/labor-api/insurance/page', params })
}

// 创建员工
export const createInsurance= (data: InsuranceVO) => {
  return request.post({ url: '/labor-api/insurance/create', data })
}

// 修改员工
export const updateInsurance = (data: InsuranceVO) => {
  return request.put({ url: '/labor-api/insurance/update', data })
}

// 删除员工
export const deleteInsurance = (id: string) => {
  return request.delete({ url: '/labor-api/insurance/delete?id=' + id })
}

// 导出员工
export const exportInsurance = (params: InsurancePageReqVO) => {
  return request.get({ url: '/labor-api/insurance/export', params })
}

// 导入社保数据
export const importData = (data: FormData) => {
  return request.upload({ 
    url: '/labor-api/insurance/import',
    data,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 下载导入模板
export const downloadTemplate = () => {
  return request.download({
    url: '/labor-api/insurance/import-template',
    responseType: 'blob'
  })
}
