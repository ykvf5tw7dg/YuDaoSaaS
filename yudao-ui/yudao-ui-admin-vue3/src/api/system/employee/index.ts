import request from '@/config/axios'

type LocalDateArray = [number, number, number]

export interface EmployeeVO {
  empId?: number
  empNo: string
  realName: string
  gender?: number
  idCard?: string
  orgId: number
  orgCompany?: string
  orgDept?: string
  hireDate?: string | LocalDateArray
  leaveDate?: string | LocalDateArray
  attendanceNo: string
  defaultSchcode?: string
  mobile?: string
  workWechatId?: string
  attendanceLocation?: string
  shiftGroupId?: number
  socialWorkYears?: number
  socialWorkDate?: string | LocalDateArray
  companyWorkYears?: number
  companyWorkDate?: string | LocalDateArray
  status: number
  createTime?: string
  updateTime?: string
}

export const getEmployeeList = (params: any): Promise<EmployeeVO[]> => {
  return request.get({ url: '/system/employee/list', params })
}

export const getEmployeePage = (params: PageParam & Recordable<any>): Promise<PageResult<EmployeeVO[]>> => {
  return request.get({ url: '/system/employee/page', params })
}

export const getEmployee = (id: number): Promise<EmployeeVO> => {
  return request.get({ url: '/system/employee/get', params: { id } })
}

export const createEmployee = (data: EmployeeVO) => {
  return request.post({ url: '/system/employee/create', data })
}

export const updateEmployee = (data: EmployeeVO) => {
  return request.put({ url: '/system/employee/update', data })
}

export const deleteEmployee = (id: number) => {
  return request.delete({ url: '/system/employee/delete', params: { id } })
}

export const deleteEmployeeList = (ids: number[]) => {
  return request.delete({ url: '/system/employee/delete-list', params: { ids: ids.join(',') } })
}
