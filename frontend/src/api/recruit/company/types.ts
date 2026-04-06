export interface CompanyVO {
  id?: number
  companyName: string
  establishedDate?: string
  companyIntro?: string
  coreAdvantages?: string
  areaId?: number
  detailAddress?: string
  fullAddress?: string
  resumeEmail?: string
  contactInfo?: string
  industry?: string
  industryId?: number
  companySize?: string
  companySizeId?: number
  companyProducts?: string
  foundingTeamBackground?: string
  workAtmosphere?: string
  otherNotes?: string
}

export interface ResumeItem {
  appliedPosition: string
  dimensionScores: {
    education: number
    skills: number
    workExperience: number
  }
  educationLevel: string
  resumeDetails: any
  resumeId: number
  resumeName: string
  totalScore: number
}

export interface RecommendResumesResponse {
  companyId: number
  list: ResumeItem[]
  total: number
}

export interface CompanyAnalysisResponse {
  companyId: number,
  createTime: string,
  updateTime: string,
  analysisVersion: string,
  analysisData: {
    _metadata: {
      analysis_timestamp: string
      analysis_type: string
      analysis_version: string
      data_source: string
    }
    人才规格描述: {
      团队协作: string
      学历要求: string
      工作经验: string
      技术深度: string
      项目经验: string
    }
    公司分析: {
      产品特点: string
      公司概况: string
      发展阶段: string
      技术方向: string
      行业定位: string
    }
    匹配人才画像: {
      文化适配度: string
      核心技能要求: string[]
      理想人才类型: string
      经验背景偏好: string[]
      软技能要求: string[]
    }
    岗位匹配建议: {
      发展空间: string
      成长路径: string
      技能优先级: string[]
      推荐岗位: string[]
    }
    招聘策略建议: {
      入职引导: string
      招聘渠道: string[]
      评估标准: string[]
      面试重点: string[]
    }
    研发需求分析: {
      创新方向: string[]
      技术挑战: string[]
      核心技术栈: string[]
      研发重点: string[]
    }
    竞争力分析: {
      人才吸引力: string
      创新环境: string
      技术氛围: string
      薪资竞争力: string
    }
  }
}

export interface ResumeAnalysisResponse {
  Metadata: {
    analysis_timestamp: string
    analysis_type: string
    analysis_version: string
    data_source: string
  }
  基本信息摘要: {
    姓名: string
    性别: string
    年龄: string
    学历: string
    专业: string
    工作年限: string
  }
  职业分析: {
    职位方向: string
    期望薪资: string
    工作地点偏好: string
    求职状态: string
  }
  能力评估: {
    核心技能: string[]
    软技能: string[]
    技术栈: string[]
    语言能力: string[]
    证书资质: string[]
  }
  经验分析: {
    行业背景: string[]
    职能经历: string[]
    项目经验: string[]
    管理经验: string
    团队规模: string
  }
  教育背景: {
    最高学历: string
    毕业院校: string
    专业领域: string
    在校表现: string
  }
  人才画像: {
    人才类型: string
    核心优势: string[]
    发展潜力: string
    适配岗位: string[]
  }
  匹配度分析: {
    热门行业匹配度: string[]
    高需求技能匹配: string[]
    薪资竞争力: string
    市场价值: string
  }
  发展建议: {
    技能提升: string[]
    职业规划: string
    学习方向: string[]
    证书考取: string[]
  }
}

// 匹配记录相关类型
export interface MatchingLogItem {
  id: number
  companyId: number
  topK: number
  totalMatched: number
  creator: string
  createTime: string
  matchingInputJson: string
  matchingConfigJson: string
  companyDataSummaryJson: string
  matchingProcessJson: string
  matchingResultsJson: string
}

export interface MatchedItem {
  score: number
  resumeId: string
  matchedText: string
  section: string
  fieldKey: string
}

export interface SearchDetail {
  fieldKey: string
  searchResultsCount: number
  topScores: number[]
  queryText?: string
  topMatches?: MatchedItem[]
}

export interface MatchingLogDetail {
  matchingInput: {
    companyId: number
    topK: number
    timestamp: string
  }
  matchingConfig: {
    sectionMatchingMap: Record<string, string[]>
    sectionWeights: Record<string, number>
    matchingSettings: Record<string, any>
    defaultConfig: Record<string, any>
  }
  companyDataSummary: {
    companyId: number
    availableSections: string[]
    sectionDataCounts: Record<string, number>
    totalFields: number
  }
  matchingProcess: {
    matchedSections: Array<{
      companySection: string
      resumeSections: string[]
      weight: number
      searchDetails: SearchDetail[]
    }>
    candidatePoolSize: number
    filteredCandidates: number
    searchTimeMs?: number
  }
  matchingResults: {
    results: Array<{
      resumeId: number
      resumeName: string
      finalScore: number
      sectionScores: Record<string, {
        weight: number
        score: number
        fieldCount: number
      }>
      rank: number
    }>
    totalCount: number
    topK: number
  }
}

// 更新推荐简历响应类型，包含匹配记录ID
export interface RecommendResumesResponse {
  companyId: number
  list: ResumeItem[]
  total: number
  matchingLogId?: number
}
