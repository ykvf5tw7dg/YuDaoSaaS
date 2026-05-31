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

// 批量解析简历文件
export const parseResumeFilesBatch = (formData: FormData, jobId?: number) => {
  let url = '/recruit-api/resume/parse-batch'
  if (jobId) {
    url += `?jobId=${jobId}`
  }
  return request.upload({
    url,
    data: formData,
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

// 下载格式化简历（LLM提取信息 → 生成标准化PDF）
export const downloadStandardizedResume = (id: number, name: string, maskContact: boolean = false) => {
  const fileName = `${name}_标准化简历.pdf`
  return request.download({
    url: `/recruit-api/resume/download-standardized/${id}`,
    params: { maskContact },
    responseType: 'blob'
  }).then((blob: Blob) => {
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
export const matchPositions = (id: number, topK: number = 10, ensureStandardized: boolean = true, customWeights?: Record<string, number>) => {
  const data: Record<string, any> = { topK, ensureStandardized }
  if (customWeights && Object.keys(customWeights).length > 0) {
    Object.assign(data, customWeights)
  }
  return request.post({ url: `/recruit-api/resume/${id}/match-positions`, data })
}

// ===================== 匹配配置管理 =====================

/** 获取所有匹配维度配置 */
export const getMatchingConfigs = (entityType?: string) => {
  return request.get({
    url: '/recruit-api/resume/matching-configs',
    params: entityType ? { entity_type: entityType } : {}
  })
}

/** 创建或更新匹配维度配置 */
export const saveMatchingConfig = (data: Record<string, any>) => {
  return request.post({ url: '/recruit-api/resume/matching-configs', data })
}

/** 更新匹配维度配置 */
export const updateMatchingConfig = (id: number, data: Record<string, any>) => {
  return request.put({ url: `/recruit-api/resume/matching-configs/${id}`, data })
}

/** 删除匹配维度配置 */
export const deleteMatchingConfig = (id: number) => {
  return request.delete({ url: `/recruit-api/resume/matching-configs/${id}` })
}

/** 初始化默认配置 */
export const initMatchingConfigs = () => {
  return request.post({ url: '/recruit-api/resume/matching-configs/init' })
}

/** 重置为默认配置 */
export const resetMatchingConfigs = () => {
  return request.post({ url: '/recruit-api/resume/matching-configs/reset' })
}

// ===================== 匹配校准 =====================

/** 保存匹配校准 */
export const saveCalibration = (data: Record<string, any>) => {
  return request.put({ url: '/recruit-api/resume/calibrations', data })
}

/** 获取简历的校准记录 */
export const getResumeCalibrations = (resumeId: number) => {
  return request.get({ url: `/recruit-api/resume/resumes/${resumeId}/calibrations` })
}

/** 获取简历在各匹配维度的数据摘要 */
export const getResumeDimensionSummary = (resumeId: number) => {
  return request.get({ url: `/recruit-api/resume/${resumeId}/dimension-summary` })
}

/** 生成跨行业推荐说明 */
export const generateCrossIndustryNote = (data: Record<string, any>) => {
  return request.post({ url: '/recruit-api/resume/cross-industry-note', data })
}

// ===================== 岗位简单列表（用于下拉选择） =====================

/** 获取岗位简单列表（id + positionName） */
export const getJobListSimple = () => {
  return request.get({ url: '/recruit-api/job-requirements/list-all-simple' })
}
