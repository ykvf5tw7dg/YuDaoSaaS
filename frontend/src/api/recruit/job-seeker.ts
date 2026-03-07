import request from '@/config/axios'
import type { JobSeekerVO } from '@/api/recruit/job-seeker/types'

// 获取求职者分页
export const getJobSeekerPage = (data: any) => {
  return request.post({ url: '/recruit/user/page', data })
}

// 获取求职者详情
export const getJobSeeker = (id: number) => {
  return request.get({ url: `/recruit/user/get?id=${id}` })
}

// 新增求职者
export const createJobSeeker = (data: JobSeekerVO) => {
  return request.post({ url: '/recruit/user/create', data })
}

// 修改求职者
export const updateJobSeeker = (data: JobSeekerVO) => {
  return request.put({ url: '/recruit/user/update', data })
}

// 删除求职者
export const deleteJobSeeker = (id: number) => {
  return request.delete({ url: `/recruit/user/delete?id=${id}` })
}

// 导出求职者Excel
export const exportJobSeeker = (params: any) => {
  return request.download({ url: '/recruit/user/export-excel', params })
}

// 导入求职者数据
export const importData = (data: FormData) => {
  return request.upload({ 
    url: '/recruit/user/import',
    data,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 下载导入模板
export const downloadTemplate = () => {
  return request.download({
    url: '/recruit/user/import-template',
    responseType: 'blob'
  })
}

// 发送消息给求职者
export const sendMessage = (data: any) => {
  return request.post({ url: `/recruit/user/${data.userId}/send-message`, data })
}

// 启用求职者
export const enableJobSeeker = (id: number) => {
  return request.put({ url: `/recruit/user/${id}/enable` })
}

// 禁用求职者
export const disableJobSeeker = (id: number) => {
  return request.put({ url: `/recruit/user/${id}/disable` })
}

// 获取求职者详情（包含响应DTO）
export const getJobSeekerDetail = (id: number) => {
  return request.get({ url: `/recruit/user/${id}/detail` })
}
