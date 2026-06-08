import request from '@/config/axios'

export interface OrgVO {
  orgId?: number
  orgCode?: string
  orgName: string
  parentId: number
  parentCode?: string
  orgLevel: number
  orgStatus: number
  endDate?: Date | string | null
  createTime?: Date
  updateTime?: Date
  children?: OrgVO[]
}

export interface OrgListReqVO {
  orgCode?: string
  orgName?: string
  parentId?: number
  orgLevel?: number
  orgStatus?: number
}

export interface OrgPageReqVO extends PageParam, OrgListReqVO {}

export interface OrgSyncRespVO {
  mode: 'increment' | 'full'
  codeCheck: string
  created: number
  updated: number
  disabled: number
  message: string
}

export interface OrgSyncLogVO {
  id: number
  mode: 'increment' | 'full'
  codeCheck: string
  created: number
  updated: number
  disabled: number
  createTime: string
  details: OrgSyncLogDetailVO[]
}

export interface OrgSyncLogDetailVO {
  logId: number
  actionType: 'created' | 'updated' | 'disabled'
  orgCode: string
  orgName: string
  parentCode?: string
  orgLevel?: number
  orgStatus?: number
  changeSummary: string
}

export const getSimpleOrgList = (): Promise<OrgVO[]> => {
  return request.get({ url: '/system/org/simple-list' })
}

export const getCompanyList = (): Promise<OrgVO[]> => {
  return request.get({ url: '/system/org/company-list' })
}

export const getOrgList = (params: OrgListReqVO): Promise<OrgVO[]> => {
  return request.get({ url: '/system/org/list', params })
}

export const getOrgPage = (params: OrgPageReqVO) => {
  return request.get({ url: '/system/org/page', params })
}

export const getOrgChildren = (parentId?: number): Promise<OrgVO[]> => {
  return request.get({ url: '/system/org/children', params: { parentId } })
}

export const getCompanyChildren = (companyCode: string): Promise<OrgVO[]> => {
  return request.get({ url: '/system/org/company-children', params: { companyCode } })
}

export const getOrgSubTree = (id: number): Promise<OrgVO[]> => {
  return request.get({ url: '/system/org/sub-tree', params: { id } })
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

export const syncHrIncrement = (): Promise<OrgSyncRespVO> => {
  return request.post({ url: '/system/org/sync/hr/increment' })
}

export const syncHrFull = (): Promise<OrgSyncRespVO> => {
  return request.post({ url: '/system/org/sync/hr/full' })
}

export const getOrgSyncLogs = (): Promise<OrgSyncLogVO[]> => {
  return request.get({ url: '/system/org/sync/hr/logs' })
}
