import request from '@/config/axios'

interface Knowledge {
  id: number
  question: string
  answer: string
  category?: string
  last_sync_at?: string
  sync_status?: 'pending' | 'synced' | 'failed' | 'delete_failed'
  created_at: string
  updated_at: string
}

// 知识库列表
export const getKnowledgeList = async (params: {
  page?: number
  per_page?: number
}): Promise<{
  items: Knowledge[]
  total: number
  pages: number
  current_page: number
}> => {
  const res = await request.get({ url: '/assistant/knowledge/list', params })
  return {
    items: res.items || [],
    total: res.total || 0,
    pages: res.pages || 1,
    current_page: res.current_page || 1
  }
}

// 添加知识
export const addKnowledge = async (data: {
  question: string
  answer: string
  category?: string
}): Promise<Knowledge> => {
  return await request.post({ url: '/assistant/knowledge/create', data })
}

// 更新知识
export const updateKnowledge = async (data: {
  id: number
  question?: string
  answer?: string
  category?: string
}): Promise<Knowledge> => {
  return await request.put({ url: '/assistant/knowledge/update', data })
}

// 删除知识
export const deleteKnowledge = async (id: number): Promise<boolean> => {
  return await request.delete({ url: '/assistant/knowledge/delete', params: { id } })
}

// 获取知识详情
export const getKnowledgeDetail = async (id: number): Promise<Knowledge> => {
  return await request.get({ url: '/assistant/knowledge/get', params: { id } })
}

// 搜索知识
export const searchKnowledge = async (params: {
  keyword: string
  page?: number
  per_page?: number
}): Promise<{ items: Knowledge[]; total: number }> => {
  return await request.get({ url: '/assistant/knowledge/search', params })
}
