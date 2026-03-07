import request from '@/config/axios'

export interface AttendanceVO {
  id?: number
  employeeId: string
  username: string
  idCardNumber: string
  dispatchCompany: string
  entryDate: string
  attendancePeriod: string
  standardHours: number
  overtimeHours: number
  absenceHours: number
  annualLeaveStandard: number
  usedLeaveDays: number
  remainingLeaveDays: number
}

// 查询考勤列表
export const getAttendancePage = async (params?: any) => {
  return await request.get({ url: '/labor-api/attendance/page', params })
}

// 新增考勤
export const createAttendance = async (data: AttendanceVO) => {
  return await request.post({ url: '/labor-api/attendance/create', data })
}

// 修改考勤
export const updateAttendance = async (data: AttendanceVO) => {
  return await request.put({ url: '/labor-api/attendance/update', data })
}

// 导出考勤
export const exportAttendance = async (params?: any) => {
  return await request.download({ url: '/labor-api/attendance/export', params })
}

// 删除考勤
export const deleteAttendance = async (id: number) => {
  return await request.delete({ url: '/labor-api/attendance/delete?id=' + id })
}

// 导入考勤数据
export const importData = (data: FormData) => {
  return request.upload({ 
    url: '/labor-api/attendance/import',
    data,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 下载导入模板
export const downloadTemplate = () => {
  return request.download({
    url: '/labor-api/attendance/import-template',
    responseType: 'blob'
  })
}
