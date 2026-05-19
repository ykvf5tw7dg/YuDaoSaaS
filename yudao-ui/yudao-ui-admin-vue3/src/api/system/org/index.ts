import request from '@/config/axios'

export interface OrgVO {
  orgId?: number
  orgCode?: string
  orgName: string
  parentId: number
  parentCode?: string
  orgLevel: number
  orgType: number
  orgStatus: number
  endDate?: Date | string | null
  createTime?: Date
  updateTime?: Date
  children?: OrgVO[]
}

export const getSimpleOrgList = (): Promise<OrgVO[]> => {
  return request.get({ url: '/system/org/simple-list' })
}

export const getOrgList = (params: any): Promise<OrgVO[]> => {
  return request.get({ url: '/system/org/list', params })
}

export const getOrg = (id: number): Promise<OrgVO> => {
  return request.get({ url: '/system/org/get', params: { id } })
}

export const createOrg = (data: OrgVO) => {
  return request.post({ url: '/system/org/create', data })
}

export const updateOrg = (data: OrgVO) => {
  return request.put({ url: '/system/org/update', data })
}

export const deleteOrg = (id: number) => {
  return request.delete({ url: '/system/org/delete', params: { id } })
}

export const deleteOrgList = (ids: number[]) => {
  return request.delete({ url: '/system/org/delete-list', params: { ids: ids.join(',') } })
}
