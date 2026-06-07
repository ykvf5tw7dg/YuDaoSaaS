import request from '@/config/axios'

export interface ConsultationVO {
  id?: number
  name?: string
  phone?: string
  resumeUrl?: string
  matchScore?: number
  scoreLevel?: string
  dimensions?: string // JSON string of dimension score array
  summary?: string
  status?: string // 'pending' | 'contacted'
  contactTime?: string
  contactNote?: string
  createdAt?: string
}

export interface ConsultationPageReqVO {
  pageNo?: number
  pageSize?: number
  status?: string
}

// 获取体验官咨询分页列表
export const getConsultationPage = (params: ConsultationPageReqVO) => {
  return request.get({ url: '/recruit-api/consultation/page', params })
}

// 标记已联系
export const markContacted = (
  id: number,
  data: { contactTime: string; contactNote: string }
) => {
  return request.put({ url: `/recruit-api/consultation/${id}/contact`, data })
}
