/**
 * 简历信息
 */
export interface RecruitResumeDO {
  /** 主键ID */
  id?: number
  /** 姓名 */
  name: string
  /** 性别 */
  gender?: string
  /** 出生日期 */
  birthDate?: string
  /** 人才类别 */
  appliedPosition?: string
  /** 毕业院校 */
  graduateSchool?: string
  /** 毕业日期 */
  graduationDate?: string
  /** 学历 */
  educationLevel?: string
  /** 专业 */
  major?: string
  /** 简历附件 */
  resumeAttachment?: string
  /** 电话 */
  phone?: string
  /** 邮箱 */
  email?: string
  /** 邀请人ID */
  inviterId?: number
  /** 工作经历（结构化JSON字符串） */
  workExperience?: string
  /** 教育背景（结构化JSON字符串） */
  education?: string
  /** 荣誉与奖励（JSON数组） */
  certifications?: string
  /** 专业技能（JSON数组） */
  skills?: string
  /** 科研成果（JSON数组） */
  researchAchievements?: string
  /** 创建人 */
  creator?: string
  /** 创建时间 */
  createTime?: string
  /** 更新人 */
  updater?: string
  /** 更新时间 */
  updateTime?: string
  /** 删除标志 */
  deleted?: number
  /** 租户ID */
  tenantId?: number
}

/**
 * 简历创建请求
 */
export interface RecruitResumeCreateReqVO {
  /** 姓名 */
  name: string
  /** 性别 */
  gender?: string
  /** 出生日期 */
  birthDate?: string
  /** 人才类别 */
  appliedPosition?: string
  /** 毕业院校 */
  graduateSchool?: string
  /** 毕业日期 */
  graduationDate?: string
  /** 学历 */
  educationLevel?: string
  /** 专业 */
  major?: string
  /** 简历附件 */
  resumeAttachment?: string
  /** 电话 */
  phone?: string
  /** 邮箱 */
  email?: string
  /** 邀请人ID */
  inviterId?: number
  /** 工作经历（结构化JSON字符串） */
  workExperience?: string
  /** 教育背景（结构化JSON字符串） */
  education?: string
  /** 荣誉与奖励（JSON数组） */
  certifications?: string
  /** 专业技能（JSON数组） */
  skills?: string
  /** 科研成果（JSON数组） */
  researchAchievements?: string
}

/**
 * 简历更新请求
 */
export interface RecruitResumeUpdateReqVO {
  /** 主键ID */
  id: number
  /** 姓名 */
  name: string
  /** 性别 */
  gender?: string
  /** 出生日期 */
  birthDate?: string
  /** 人才类别 */
  appliedPosition?: string
  /** 毕业院校 */
  graduateSchool?: string
  /** 毕业日期 */
  graduationDate?: string
  /** 学历 */
  educationLevel?: string
  /** 专业 */
  major?: string
  /** 简历附件 */
  resumeAttachment?: string
  /** 电话 */
  phone?: string
  /** 邮箱 */
  email?: string
  /** 邀请人ID */
  inviterId?: number
  /** 工作经历（结构化JSON字符串） */
  workExperience?: string
  /** 教育背景（结构化JSON字符串） */
  education?: string
  /** 荣誉与奖励（JSON数组） */
  certifications?: string
  /** 专业技能（JSON数组） */
  skills?: string
  /** 科研成果（JSON数组） */
  researchAchievements?: string
}

export interface RecruitResumeQueryReqVO{
  pageNo: number
  pageSize: number
  name?: string
  appliedPosition?: string
  graduateSchool?: string
  educationLevel?: string
  major?: string
}

/**
 * 岗位匹配结果
 */
export interface MatchDetailItem {
  score?: number
  matchedText?: string
  section?: string
  field?: string
  [key: string]: any
}

export interface PositionMatchResult {
  job_id: number
  company_id?: number | null
  company_name?: string
  position_name: string
  score: number
  calibrated_score?: number
  is_calibrated?: boolean
  calibrator?: string
  calibrate_reason?: string
  is_cross_industry?: boolean
  cross_industry_note?: string
  match_details?: Record<string, {
    weight?: number
    score?: number
    match_count?: number
    matched_items?: MatchDetailItem[]
  }>
}

export interface MatchPositionsResponse {
  resume_id: number
  resume_name: string
  total: number
  results: PositionMatchResult[]
}

/** 匹配维度配置 */
export interface MatchingConfigItem {
  id?: number
  configName: string
  entityType: string
  section: string
  fieldKey: string
  fieldLabel?: string
  enabledStandardize: boolean
  enabledMatch: boolean
  weight: number
  matchMappingJson?: string
  sortOrder: number
  isDefault: boolean
  creator?: string
  createTime?: string
  updater?: string
  updateTime?: string
}

/** 匹配校准记录 */
export interface MatchCalibration {
  id?: number
  resumeId: number
  jobId: number
  direction?: string
  matchScore?: number
  calibratedScore?: number
  calibrator?: string
  calibrateReason?: string
  isCrossIndustry: boolean
  crossIndustryNote?: string
}

/** 校准请求 */
export interface CalibrationReq {
  resume_id: number
  job_id: number
  calibrated_score?: number
  calibrator?: string
  calibrate_reason?: string
}

/** 跨行业说明请求 */
export interface CrossIndustryNoteReq {
  resume_id: number
  job_id: number
  resume_context?: string
  position_context?: string
  resume_industries?: string
  position_industry?: string
}
