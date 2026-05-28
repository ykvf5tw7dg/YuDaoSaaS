import request from '@/config/axios'
import type { JobRequirement, JobRequirementPageReqVO, JobRequirementPageRespVO } from './types'

// 获取职位需求分页
export const getJobRequirementPage = (params: JobRequirementPageReqVO) => {
  return request.get<JobRequirementPageRespVO>({ url: '/recruit-api/job-requirements/page', params })
}

// 获取职位需求详情
export const getJobRequirement = (id: number) => {
  return request.get<JobRequirement>({ url: `/recruit-api/job-requirements/get/${id}` })
}

// 新增职位需求
export const createJobRequirement = (data: JobRequirement) => {
  return request.post({ url: '/recruit-api/job-requirements/create', data })
}

// 创建职位（包含公司信息）
export const createJob = (data: any) => {
  return request.post({ url: '/recruit-api/job-requirements/job', data })
}

// 修改职位需求
export const updateJobRequirement = (id:number, data: JobRequirement) => {
  return request.put({ url: `/recruit-api/job-requirements/update/${id}`, data })
}

// 发布职位需求
export const publishJobRequirement = (id: number, type:string) => {
  return request.post({ url: `/recruit-api/job-requirements/publish/${id}?publishType=${type}` })
}

export const unpublishJobRequirement = (id: number) => {
  return request.post({ url: `/recruit-api/job-requirements/unpublish/${id}` })
}

// 删除职位需求
export const deleteJobRequirement = (id: number) => {
  return request.delete({ url: `/recruit-api/job-requirements/delete/${id}` })
}

// 获取职位的标签ID列表
export const getJobTagIds = (jobId: number) => {
  return request.get<number[]>({ url: `/recruit-api/job-requirements/${jobId}/tags` })
}

// 更新职位标签
export const updateJobTags = (jobId: number, tagIds: number[]) => {
  return request.put({ url: `/recruit-api/job-requirements/${jobId}/tags`, data: tagIds })
}

// 岗位标准化
export const standardizePosition = (id: number) => {
  return request.post({ url: `/recruit-api/job-requirements/${id}/standardize` })
}

// 批量导入岗位Excel
export async function importJobsFromExcel(formData: FormData) {
  return await request({
    url: '/recruit-api/job-requirements/import-excel',
    method: 'post',
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}
