import {CompanyVO} from "@/api/recruit/company/types";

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
}

export interface JobRequirementPageRespVO {
  list: JobRequirement[]
  total: number
}
