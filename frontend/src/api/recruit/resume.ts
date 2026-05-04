import request from '@/config/axios'
import {RecruitResumeCreateReqVO, RecruitResumeQueryReqVO, RecruitResumeUpdateReqVO} from './resume/types'
import type { ResumeAnalysisResponse } from '@/api/recruit/company/types'
import { deepKeysToCamelCase } from '@/utils/index'

export function getResumePage(data: RecruitResumeQueryReqVO) {
  return request.post({ url: '/recruit-api/resume/page', data })
}
export function getResume(id: number) {
  return request.get({ url: `/recruit-api/resume/${id}`})
}

export function createResume(data: RecruitResumeCreateReqVO) {
  return request.post({ url: '/recruit-api/resume', data })
}

// 创建简历（支持文件上传）
export function createResumeWithFile(data: FormData) {
  return request.upload({ 
    url: '/recruit-api/resume/create',
    data,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

export function updateResume(data: RecruitResumeUpdateReqVO) {
  return request.put({ url: `/recruit-api/resume/${data.id}`, data })
}

// 更新简历（支持文件上传）
export function updateResumeWithFile(id: number, data: FormData) {
  return request.upload({
    url: `/recruit-api/resume/${id}/update`,
    data
  })
}
// 解释简历数据
export const parseResumeFile = (data: FormData) => {
  return request.upload({ 
    url: '/recruit-api/resume/parse-resume-file',
    data,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 预览简历附件
export const previewResumeAttachment = (id: number) => {
  return request.download({
    url: `/recruit-api/resume/preview-attachment/${id}`,
    responseType: 'blob',
    params: { _t: Date.now() }  // 添加时间戳防止缓存
  })
}

// 下载简历附件（带自定义文件名）
export const downloadResumeAttachment = (id: number, position: string, name: string) => {
  const date = new Date().toISOString().slice(0, 10).replace(/-/g, '')
  const fileName = `${position}-${name}-${date}-JY推荐.pdf`
  return request.download({
    url: `/recruit-api/resume/download-attachment/${id}`,
    params: { position, name },
    responseType: 'blob'
  }).then((blob: Blob) => {
    // 使用自定义文件名下载
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = fileName
    document.body.appendChild(a)
    a.click()
    document.body.removeChild(a)
    URL.revokeObjectURL(url)
  })
}

// 下载导入模板
// AI解读简历信息
export const analyzeResume = (id: number) => {
  return request.get<any>({ url: `/recruit-api/resume/${id}/analyze` })
    .then(response => {
      // 将整个响应数据从下划线命名转换为驼峰命名
      return deepKeysToCamelCase(response) as ResumeAnalysisResponse
    })
}

// 删除简历
export const deleteResume = (id: number) => {
  return request.delete({ url: `/recruit-api/resume/${id}` })
}

// 推荐岗位匹配
export const matchPositions = (id: number, topK: number = 10, ensureStandardized: boolean = true) => {
  return request.get({
    url: `/recruit-api/resume/${id}/match-positions`,
    params: { topK, ensureStandardized }
  })
}
