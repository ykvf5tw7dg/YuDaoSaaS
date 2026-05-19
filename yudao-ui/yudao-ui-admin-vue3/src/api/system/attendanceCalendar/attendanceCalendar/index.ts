import request from '@/config/axios'

export interface AttendanceCalendarVO {
  calendarId?: number
  workDate: string
  dayType: number
  holidayName?: string
  isPaid: boolean
  shiftId?: number | null
  orgId: number
  createTime?: string
  updateTime?: string
}

export const getAttendanceCalendarList = (params: any): Promise<AttendanceCalendarVO[]> => {
  return request.get({ url: '/system/attendance-calendar/list', params })
}

export const saveAttendanceCalendarBatch = (data: AttendanceCalendarVO[]) => {
  return request.post({ url: '/system/attendance-calendar/save-batch', data })
}

export const generateYearCalendar = (year: number, orgId: number) => {
  return request.post({ url: '/system/attendance-calendar/generate-year', params: { year, orgId } })
}

export const syncLegalHoliday = (year: number, orgId: number) => {
  return request.post({
    url: '/system/attendance-calendar/sync-legal-holiday',
    params: { year, orgId }
  })
}
