/**
 * 匹配模板相关类型
 */

/** 匹配模板 */
export interface MatchTemplate {
  id?: number
  /** 模板名称 */
  templateName: string
  /** 分类标签（字典值：求职者类型） */
  categoryTag: string
  /** 描述 */
  description?: string
  /** 创建人 */
  creator?: string
  /** 创建时间 */
  createTime?: string
  /** 更新人 */
  updater?: string
  /** 更新时间 */
  updateTime?: string
  /** 是否为默认模板 */
  isDefault?: boolean
}

/** 匹配模板 VO (前端展示用) */
export interface MatchTemplateVO {
  id?: number
  /** 模板名称 */
  templateName: string
  /** 分类标签 */
  categoryTag: string
  /** 描述 */
  description?: string
  /** 是否为默认模板 */
  isDefault?: boolean
  /** 创建时间 */
  createTime?: string
  /** 更新时间 */
  updateTime?: string
  /** 维度配置（前端展示用，后端暂不支持） */
  dimensions?: MatchDimensionConfig[]
}

/** 匹配模板创建请求 */
export interface MatchTemplateCreateReqVO {
  templateName: string
  categoryTag: string
  description?: string
  isDefault?: boolean
}

/** 匹配模板更新请求 */
export interface MatchTemplateUpdateReqVO {
  id: number
  templateName: string
  categoryTag?: string
  description?: string
  isDefault?: boolean
}

/** 匹配模板查询请求 */
export interface MatchTemplateQueryReqVO {
  categoryTag?: string
}

/** 匹配模板分页查询请求 */
export interface MatchTemplatePageReqVO {
  pageNo: number
  pageSize: number
  templateName?: string
  categoryTag?: string
}

/** 匹配模板分页响应 */
export interface MatchTemplatePageRespVO {
  list: MatchTemplateVO[]
  total: number
}

/** 权重配置项 */
export interface WeightConfigItem {
  configName: string
  weight: number
  enabled: boolean
}

/** 匹配维度配置 */
export interface MatchDimensionConfig {
  dimensionKey: string
  dimensionName: string
  weight: number
  enabled: boolean
  sortOrder: number
}