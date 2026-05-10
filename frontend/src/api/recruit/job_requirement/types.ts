import {CompanyVO} from "@/api/recruit/company/types";
import {JobTag} from "@/api/recruit/job-tag/types";

export interface JobRequirement {
  id?: number
  positionName: string
  headcount?: string
  salaryRange?: string       // 保留兼容（展示用）
  salaryMin?: number | null  // 最低薪资（单位：K/月）
  salaryMax?: number | null  // 最高薪资（单位：K/月）
  salaryMonths?: number | null // 年薪月数
  priority?: string
  jobDescription?: string
  positionType?: string
  companyInfoId?: number
  companyInfo?: CompanyVO
  hideCompanyName?: boolean  // 隐藏公司名称
  // 岗位任职信息字段
  workExperience?: string,
  educationRequirement?: string,
  majorRequirement?: string,
  jobRequirements?: string,
  jobResponsibilities?: string,
  otherRequirements?: string,
  // 职位亮点/安排字段
  jobHighlights?: string,
  workTime?: string,
  workLocation?: string,
  publishStatus:string,
  publishDate?: string,
  // 标签相关
  tagIds?: number[],
  tags?: JobTag[],
  creator?: string
  createTime?: string
  updater?: string
  updateTime?: string
  deleted?: number
  tenantId?: number
}

export interface JobRequirementPageReqVO {
  page?: number
  limit?: number
  positionName?: string
  positionType?: string
  companyInfoId?: number
  companyName?: string
  publishStartTime?: string
  publishEndTime?: string
  publishStatus?: number
  tagId?: number
  salaryMin?: number
  salaryMax?: number
}

export interface JobRequirementPageRespVO {
  list: JobRequirement[]
  total: number
}
