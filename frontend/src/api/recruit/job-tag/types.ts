/**
 * 职位标签类型定义
 */

export interface JobTag {
  id?: number
  name: string
  color?: string
  createTime?: string
}

export interface JobTagPageReqVO {
  pageNo?: number
  pageSize?: number
  name?: string
}

export interface JobTagPageRespVO {
  list: JobTag[]
  total: number
}