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

export type {CompanyVO}
