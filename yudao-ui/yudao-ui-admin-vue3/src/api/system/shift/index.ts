import request from '@/config/axios'

export interface ShiftVO {
  schcode?: string
  shiftName: string
  workCalcUnit?: string
  shiftType?: string
  startTime?: Date | string | null
  flexibleStart?: Date | string | null
  endTime?: Date | string | null
  flexibleEnd?: Date | string | null
  standardWorkMins?: number
  forcedOtMins?: number
  isCrossDay: number
  allowEarlyMinutes: number
  otStartTime?: string
  welGiftMins: number
  isDeepNight: number
  nightSubsidy: number
  mealSubsidyCount: number
  ignoreMidPunch: number
  halfDaySplitStart: string
  halfDaySplitEnd: string
  roundMinutes: number
  attOrgCode: string
  sortOrder: number
  remark: string
  createUser: String
  mealRulesJson?: ShiftRoleVO[]
}

export interface ShiftRoleVO {
  MealName?: string
  StartTime?: string
  EndTime?: string
  DurationMinutes?: number
}

export const createShift = (data: ShiftVO) => {
  return request.post({ url: '/system/shift/create', data })
}