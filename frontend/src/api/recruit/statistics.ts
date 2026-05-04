import request from '@/config/axios'

export interface StatisticsOverviewVO {
  totalResumes: number
  totalApplications: number
  activeJobs: number
  totalCompanies: number
  pendingCount: number
  reviewingCount: number
  interviewCount: number
  acceptedCount: number
  rejectedCount: number
  cancelledCount: number
}

export interface JobApplicationStatsVO {
  jobId: number
  positionName: string
  companyName: string
  headcount: string
  applicationCount: number
  pendingCount: number
  reviewingCount: number
  interviewCount: number
  acceptedCount: number
  rejectedCount: number
}

export interface EducationStatsVO {
  educationLevel: string
  count: number
  percentage: number
}

export interface MajorStatsVO {
  major: string
  count: number
  percentage: number
}

export interface GenderStatsVO {
  gender: string
  count: number
  percentage: number
}

export interface ApplicationTrendVO {
  date: string
  applicationCount: number
}

export interface CompanyStatsVO {
  companyId: number
  companyName: string
  positionCount: number
  applicationCount: number
}

export interface StatisticsQueryParams {
  startDate?: string
  endDate?: string
  companyId?: number
}

export const StatisticsApi = {
  getOverview: (params?: StatisticsQueryParams) =>
    request.get<StatisticsOverviewVO>({ url: '/recruit-api/statistics/overview', params }),

  getJobApplicationStats: (params?: StatisticsQueryParams) =>
    request.get<JobApplicationStatsVO[]>({ url: '/recruit-api/statistics/job-applications', params }),

  getJobApplicationStatsPage: (params: StatisticsQueryParams & { pageNo: number; pageSize: number }) =>
    request.get({ url: '/recruit-api/statistics/job-applications/page', params }),

  exportJobApplicationStats: (params: StatisticsQueryParams) =>
    request.download({ url: '/recruit-api/statistics/job-applications/export', params }),

  getEducationStats: (params?: StatisticsQueryParams) =>
    request.get<EducationStatsVO[]>({ url: '/recruit-api/statistics/education', params }),

  getMajorStats: (params?: StatisticsQueryParams) =>
    request.get<MajorStatsVO[]>({ url: '/recruit-api/statistics/major', params }),

  getGenderStats: (params?: StatisticsQueryParams) =>
    request.get<GenderStatsVO[]>({ url: '/recruit-api/statistics/gender', params }),

  getApplicationTrend: (params?: StatisticsQueryParams) =>
    request.get<ApplicationTrendVO[]>({ url: '/recruit-api/statistics/trend', params }),

  getCompanyStats: (params?: StatisticsQueryParams) =>
    request.get<CompanyStatsVO[]>({ url: '/recruit-api/statistics/company', params })
}
