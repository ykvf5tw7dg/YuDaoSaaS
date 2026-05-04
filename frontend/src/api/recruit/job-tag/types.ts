/**
 * 职位标签类型定义
 */

export interface JobTag {
  id?: number
  name: string
  color?: string
  tagType?: string  // 标签类型，逗号分隔
  weight?: number   // 权重，范围1-100
  createTime?: string
}

export interface JobTagPageReqVO {
  pageNo?: number
  pageSize?: number
  name?: string
  tagType?: string  // 支持按类型筛选
}

export interface JobTagPageRespVO {
  list: JobTag[]
  total: number
}