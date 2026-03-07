import request from '@/config/axios'

export interface QuestionRequest {
  question: string
}

export interface QuestionResponse {
  id: string
  question: string
  answer: string
  createTime: string
  userId: string
}

// 查询考勤列表
export const getAttendancePage = async (params?: any) => {
  return await request.get({ url: '/labor/attendance/page', params })
}
export const loadConversationHistory = async () => {
  return await request.get({
    url: `/assistant/history`,
    headers: {
      'Content-Type': 'application/json',
      'Accept': 'application/json'
    }
  })
}

// 提交问题
export const submitQuestion = async (data: QuestionRequest) => {
  return await request.post<QuestionResponse>({
    url: `/assistant/qa`,
    data,
    headers: {
      'Content-Type': 'application/json',
      'Accept': 'application/json'
    }
  })
}
