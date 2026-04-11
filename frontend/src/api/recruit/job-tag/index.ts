import request from '@/config/axios'
import type { JobTag, JobTagPageReqVO, JobTagPageRespVO } from './types'

// 获取标签列表（简单列表，用于下拉选择）
export const getJobTagSimpleList = () => {
  return request.get<JobTag[]>({ url: '/recruit-api/job-tag/list-all-simple' })
}

// 获取标签分页列表
export const getJobTagPage = (params: JobTagPageReqVO) => {
  return request.get<JobTagPageRespVO>({ url: '/recruit-api/job-tag/page', params })
}

// 获取标签详情
export const getJobTag = (id: number) => {
  return request.get<JobTag>({ url: '/recruit-api/job-tag/get', params: { id } })
}

// 创建标签
export const createJobTag = (data: JobTag) => {
  return request.post({ url: '/recruit-api/job-tag/create', data })
}

// 更新标签
export const updateJobTag = (data: JobTag) => {
  return request.put({ url: '/recruit-api/job-tag/update', data })
}

// 删除标签
export const deleteJobTag = (id: number) => {
  return request.delete({ url: '/recruit-api/job-tag/delete', params: { id } })
}

// 获取职位的标签ID列表
export const getJobTagIds = (jobId: number) => {
  return request.get<number[]>({ url: `/recruit-api/job-requirements/${jobId}/tags` })
}

// 更新职位标签
export const updateJobTags = (jobId: number, tagIds: number[]) => {
  return request.put({ url: `/recruit-api/job-requirements/${jobId}/tags`, data: tagIds })
}