import request from '@/config/axios'

export interface EmployeeVO {
  id: string
  employeeId: string
  username: string
  dispatchCompany: string
  clientCompanyId: number,
  clientCompanyName:String
  dispatchPosition: string
  idNumber: string
  hireDate: Date,
  dispatchMonths: number
  probationMonths: number
  educationType: string
  educationLevel: string
  educationLevelText?: string // 用于显示的学历文本
  major: string
  yearOfGraduation: string
  previousEmployer: string
  mobile: string
  emergencyContact: string
  emergencyContactMobile: string
  bankCardNumber: string
  status?: number
}

export interface EmployeePageReqVO {
  pageNo?: number
  pageSize?: number
  username?: string
  mobile?: string
  status?: number
  createTime?: string[]
}

// 查询员工分页
export const getEmployeePage = (params: EmployeePageReqVO) => {
  return request.get({ url: '/labor-api/employee/page', params })
}

// 创建员工
export const createEmployee = (submitData: EmployeeVO) => {
  const data = {
    ...submitData,
    educationBackground: `${submitData.educationType},${submitData.educationLevel}`,
  } as EmployeeVO
  return request.post({ url: '/labor-api/employee/create', data })
}

// 修改员工
export const updateEmployee = (submitData: EmployeeVO) => {
  const data = {
    ...submitData,
    educationBackground: `${submitData.educationType},${submitData.educationLevel}`,
  } as EmployeeVO
  return request.put({ url: '/labor-api/employee/update', data })
}

// 删除员工
export const deleteEmployee = (id: string) => {
  return request.delete({ url: '/labor-api/employee/delete?id=' + id })
}

// 导出员工
export const exportEmployee = (params: EmployeePageReqVO) => {
  return request.get({ url: '/labor-api/employee/export', params })
}

// 导入员工
export const importEmployee = (data: FormData) => {
  return request.upload({ 
    url: '/labor-api/employee/import',
    data,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 下载导入模板
export const downloadTemplate = () => {
  return request.download({
    url: '/labor-api/employee/import-template',
    responseType: 'blob'
  })
}
