import request from '@/config/axios'

export interface ProjectInfo {
  name: string,//项目名称
  type: string,//项目类型
  leaderId: string,
  customer: string,
  description: string,
  estBeginDate: Date,
  actBeginDate: Date,
  estEndDate: Date,
  actEndDate: Date,
  bdId: number,//
  pmId: number,//
  pdId: number,//
  expertId:number,
  supportId: number,//专家支持
  estAmount: number,
  estFee: number
}

// 新增项目
export const createProject = async (data: ProjectInfo) => {
  return await request.post({ url: `/pms/project/create`, data })
}

// 查询项目列表
export const getProjectPage = async (params: any) => {
  return await request.get({ url: `/pms/project/page`, params })
}
