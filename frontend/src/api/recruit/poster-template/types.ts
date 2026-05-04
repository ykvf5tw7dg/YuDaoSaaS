/**
 * 海报模板相关类型定义
 */

/**
 * 元素配置
 */
export interface ElementConfig {
  type: 'text' | 'image' | 'qrcode'
  key: string
  x: number
  y: number
  width: number
  height: number
  fontSize?: number
  fontColor?: string
  backgroundColor?: string // 背景颜色，默认透明
  align?: 'left' | 'center' | 'right'
  bold?: boolean
  borderRadius?: number
  placeholder?: string
  format?: string // 日期格式（可选，如 yyyy-MM-dd）
}

/**
 * 海报模板
 */
export interface PosterTemplate {
  id?: number
  templateId: string
  name: string
  width: number
  height: number
  backgroundType: string
  backgroundValue?: string
  elementsJson: string | ElementConfig[]
  status?: boolean
  createTime?: string
  updateTime?: string
}

/**
 * 海报模板分页请求
 */
export interface PosterTemplatePageReqVO {
  pageNo: number
  pageSize: number
  name?: string
  status?: boolean
}

/**
 * 海报模板分页响应
 */
export interface PosterTemplatePageRespVO {
  list: PosterTemplate[]
  total: number
}