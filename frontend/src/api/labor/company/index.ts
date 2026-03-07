import request from '@/config/axios'

export interface CompanyInfo {
  id: bigint,
  name: string,
  leader: string,
  phone: string,
  email: string,
  address: string,
  remark: string,
  creator: string,
  create_time: Date,
  updater: string,
  update_time: Date,
  deleted: boolean
}

// 新增单位
export const createCompany = async (data: CompanyInfo) => {
  return await request.post({ url: `/labor-api/client-company/create`, data })
}

// 查询单位列表
export const getCompanyPage = async (params: any) => {
  return await request.get({ url: `/labor-api/client-company/page`, params })
}

export const updateCompany = async(data: CompanyInfo) => {
  return await request.post({ url: '/labor-api/client-company/update', data })
}

export const deleteCompany = async(id: number) => {
  return await request.delete({ url: '/labor-api/client-company/delete?id=' + id })
}


