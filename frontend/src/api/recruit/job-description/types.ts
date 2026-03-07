export interface JobDescription {
  id?: number
  companyId: number
  jobTitle: string
  location: string
  summary: string
  responsibilities: string[]
  requirements: string[]
  preferredQualifications: string[]
  compensation: string
  employmentType: string
  createTime?: string
  updateTime?: string
}
