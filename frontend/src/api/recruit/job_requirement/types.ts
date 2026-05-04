import {CompanyVO} from "@/api/recruit/company/types";
import {JobTag} from "@/api/recruit/job-tag/types";

export interface JobRequirement {
  id?: number
  positionName: string
  headcount?: string
  salaryRange?: string
  priority?: string
  jobDescription?: string
  positionType?: string
  companyInfoId?: number
  companyInfo?: CompanyVO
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
}

export interface JobRequirementPageRespVO {
  list: JobRequirement[]
  total: number
}
