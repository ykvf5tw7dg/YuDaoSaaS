export interface JobSeekerVO {
  id?: number
  nickname: string
  email: string
  name: string | null
  sex: number | null
  birthday: string | null
  avatar: string
  status: number
  mobile: string
  password: string
  resumeId?: number | null
  savedJobs: string
  appliedJobs: string
  creator?: string
  createTime?: string
  updater?: string
  updateTime?: string
  deleted?: number
  tenantId?: number
}
