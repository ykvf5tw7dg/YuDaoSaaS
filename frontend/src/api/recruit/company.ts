import request from '@/config/axios'
import {
  CompanyAnalysisResponse,
  CompanyVO,
  RecommendResumesResponse,
  ResumeAnalysisResponse,
  MatchingLogDetail
} from '@/api/recruit/company/types'

// 查询公司信息列表(分页)
export function getCompanyPage(data?: any) {
  return request.post({url: '/recruit-api/company/page', data})
}

// 查询公司信息列表(全部)
export function getCompanyList() {
  return request.get({url: '/recruit-api/company/list'})
}

// 查询公司信息详情
export function getCompany(id: number) {
  return request.get<CompanyVO>({url: `/recruit-api/company/${id}`})
}

// 新增公司信息
export function createCompany(data: CompanyVO) {
  return request.post({url: '/recruit-api/company/create', data})
}

// 修改公司信息
export function updateCompany(data: CompanyVO, id: number) {
  return request.post({url: `/recruit-api/company/update/${id}`, data})
}

// 删除公司信息
export function deleteCompany(id: number) {
  return request.post({url: `/recruit-api/company/delete`, params: {id}})
}

export const searchCompany = (companyName: string) => {
  return request.get({url: `/recruit-api/companies/search?company_name=${companyName}`})
}

export const matchResumes = (id: number) => {
  return request.get<RecommendResumesResponse>({url: `/recruit-api/company/${id}/recommend-resumes`})
}

// AI解读公司信息
export const analyzeCompany = (id: number) => {
  return request.get<CompanyAnalysisResponse>({url: `/recruit-api/company/${id}/analyze`})
}

// AI解读简历信息
export const analyzeResume = (id: number) => {
  return request.get<ResumeAnalysisResponse>({url: `/recruit-api/resume/${id}/analyze`})
}

// 获取匹配记录详情
export const getMatchingLogDetails = (logId: number) => {
  return request.get<MatchingLogDetail>({url: `/recruit-api/company/matching-logs/${logId}/details`})
}

// 获取匹配记录基本信息
// 重新匹配公司简历（软删除旧记录后重新匹配）
export const rematchCompanyResumes = (companyId: number) => {
  return request.get<RecommendResumesResponse>({url: `/recruit-api/company/${companyId}/rematch`})
}

// 软删除公司匹配记录
export const softDeleteCompanyMatchingLogs = (companyId: number, params?: { creator?: string }) => {
  return request.post({
    url: `/recruit-api/company/${companyId}/soft-delete-matching-logs`,
    data: params || {}
  })
}

// ==================== 企业绑定码相关 API ====================

// 绑定码响应类型
export interface BindingCodeResponse {
  id: number
  companyId: number
  companyName: string
  bindingCode: string
  status: number
  expireTime?: string
  lastUsedTime?: string
  createTime: string
  updateTime?: string
}

// 生成或刷新企业绑定码
export const generateBindingCode = (companyId: number) => {
  return request.post<BindingCodeResponse>({ url: `/recruit-api/company/${companyId}/binding-code` })
}

// 获取企业当前绑定码
export const getBindingCode = (companyId: number) => {
  return request.get<BindingCodeResponse>({ url: `/recruit-api/company/${companyId}/binding-code` })
}

// ==================== 成员管理相关 API ====================

// 成员信息类型
export interface UserCompanyMember {
  id: number
  userId: number
  companyId: number
  role: string
  roleName: string
  isDefault: boolean
  status: number
  createTime: string
  username: string
  phone: string
  email: string
  avatar: string
  userStatus: number
  companyName: string
}

// 用户搜索结果类型
export interface JobSeekerUser {
  id: number
  username: string
  phone: string
  email: string
  avatar: string
  status: number
  createTime: string
}

// 获取公司成员列表
export const getCompanyMembers = (companyId: number, params?: any) => {
  return request.get({ url: `/recruit-api/company/${companyId}/members`, params })
}

// 添加公司成员
export const addMember = (data: { userId: number; companyId: number; role?: string; isDefault?: boolean }) => {
  return request.post({ url: '/recruit-api/company/member/create', data })
}

// 解除成员绑定
export const removeMember = (userId: number, companyId: number) => {
  return request.delete({ url: '/recruit-api/company/member/delete', params: { userId, companyId } })
}

// 搜索可添加的用户
export const searchUsers = (keyword: string, companyId: number, params?: any) => {
  return request.get({
    url: '/recruit-api/company/search-users',
    params: { keyword, companyId, ...params }
  })
}

export type {CompanyVO}
