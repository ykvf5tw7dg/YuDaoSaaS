import request from '@/config/axios'

export interface ApplicationVO {
  id?: number
  userId?: number
  applicantName?: string
  applicantPhone?: string
  jobId?: number
  companyName?: string
  positionName?: string
  resumeId?: number
  graduateSchool?: string
  educationLevel?: string
  major?: string
  resumeAttachment?: string
  status?: string
  statusDesc?: string
  applyTime?: string
  reviewTime?: string
  interviewTime?: string
  notes?: string
  createTime?: string
  updateTime?: string
}

export interface ApplicationPageReqVO {
  pageNo?: number
  pageSize?: number
  companyName?: string
  positionName?: string
  applicantName?: string
  status?: string
  applyTimeStart?: string
  applyTimeEnd?: string
}

// 获取招聘申请分页
export const getApplicationPage = (data: ApplicationPageReqVO) => {
  return request.post({ url: '/recruit/application/page', data })
}

// 获取招聘申请详情
export const getApplication = (id: number) => {
  return request.get({ url: `/recruit/application/get?id=${id}` })
}

// 审核通过
export const approveApplication = (id: number, notes?: string) => {
  return request.put({ url: '/recruit/application/approve', params: { id, notes } })
}

// 审核拒绝
export const rejectApplication = (id: number, notes?: string) => {
  return request.put({ url: '/recruit/application/reject', params: { id, notes } })
}

// 撤销申请
export const cancelApplication = (id: number) => {
  return request.put({ url: '/recruit/application/cancel', params: { id } })
}

// 删除申请
export const deleteApplication = (id: number) => {
  return request.delete({ url: `/recruit/application/delete?id=${id}` })
}

export interface ApplicationCreateReqVO {
  resumeId: number
  jobId: number
}

// 创建招聘申请（推荐简历到职位）
export const createApplication = (data: ApplicationCreateReqVO) => {
  return request.post({ url: '/recruit/application/create', data })
}

// 查询简历已推荐的职位ID列表
export const getRecommendedJobIds = (resumeId: number) => {
  return request.get<number[]>({ url: `/recruit/application/resume/${resumeId}/recommended-jobs` })
}