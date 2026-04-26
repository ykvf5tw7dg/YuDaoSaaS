import request from '@/config/axios'

// 获取英文简历
export const getEnglishResume = (id: number) => {
  return request.get({ url: `/recruit-api/resume/${id}/english` })
}

// 简历标准化（生成中英双语+摘要）
export const standardizeResume = (id: number) => {
  return request.post({ url: `/recruit-api/resume/${id}/standardize` })
}
