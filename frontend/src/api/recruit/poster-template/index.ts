import request from '@/config/axios'
import type { PosterTemplate, PosterTemplatePageReqVO, PosterTemplatePageRespVO } from './types'

// 获取海报模板分页列表
export const getPosterTemplatePage = (params: PosterTemplatePageReqVO) => {
  return request.get<PosterTemplatePageRespVO>({ url: '/recruit-api/poster-template/page', params })
}

// 获取海报模板详情
export const getPosterTemplate = (id: number) => {
  return request.get<PosterTemplate>({ url: '/recruit-api/poster-template/get', params: { id } })
}

// 获取所有启用的模板列表（简单列表）
export const getPosterTemplateSimpleList = () => {
  return request.get<PosterTemplate[]>({ url: '/recruit-api/poster-template/list-all-simple' })
}

// 创建海报模板
export const createPosterTemplate = (data: PosterTemplate) => {
  return request.post({ url: '/recruit-api/poster-template/create', data })
}

// 更新海报模板
export const updatePosterTemplate = (data: PosterTemplate) => {
  return request.put({ url: '/recruit-api/poster-template/update', data })
}

// 删除海报模板
export const deletePosterTemplate = (id: number) => {
  return request.delete({ url: '/recruit-api/poster-template/delete', params: { id } })
}

// 切换模板状态
export const togglePosterTemplateStatus = (id: number) => {
  return request.put<PosterTemplate>({ url: '/recruit-api/poster-template/toggle-status', params: { id } })
}

// 上传海报背景图片
export const uploadPosterBackground = (file: File) => {
  const formData = new FormData()
  formData.append('file', file)
  return request.upload<any>({ url: '/recruit-api/poster-template/upload-background', data: formData })
}

// 生成职位海报
export const generatePoster = (data: {
  jobId: number
  generateType?: string
  templateId?: number
  aiProvider?: string
  userPrompt?: string
  stylePreset?: string
  imageSize?: string
}) => {
  return request.post<string>({ url: '/recruit-api/poster-template/generate', data })
}

// 获取生成的海报图片
export const getGeneratedPosterImage = (objectName: string) => {
  return request.download({
    url: '/recruit-api/poster-template/generated-poster-image',
    params: { name: objectName },
    responseType: 'blob'
  })
}