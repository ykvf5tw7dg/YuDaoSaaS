import request from '@/config/axios'
import type { MatchTemplate, MatchTemplateCreateReqVO, MatchTemplateUpdateReqVO, MatchTemplatePageReqVO, MatchTemplatePageRespVO, MatchTemplateVO } from './types'

// ===================== 匹配模板管理 =====================

/** 获取模板分页列表 */
export const getMatchTemplatePage = (params: MatchTemplatePageReqVO) => {
  return request.get<MatchTemplatePageRespVO>({
    url: '/recruit-api/match-template/list',
    params: {
      templateName: params.templateName,
      categoryTag: params.categoryTag
    }
  }).then((res: any) => {
    // 后端 list 接口返回的是数组，转换为分页格式
    const list = res?.data || res || []
    return {
      list: list as MatchTemplateVO[],
      total: list.length
    }
  })
}

/** 根据分类获取模板列表 */
export const getMatchTemplateListByCategory = (categoryTag?: string) => {
  return request.get<MatchTemplate[]>({
    url: '/recruit-api/match-template/list-by-category',
    params: categoryTag ? { categoryTag } : {}
  })
}

/** 获取模板详情 */
export const getMatchTemplate = (id: number) => {
  return request.get<MatchTemplateVO>({
    url: '/recruit-api/match-template/get',
    params: { id }
  })
}

/** 创建匹配模板 */
export const createMatchTemplate = (data: MatchTemplateCreateReqVO) => {
  return request.post({ url: '/recruit-api/match-template/create', data })
}

/** 更新匹配模板（后端使用查询参数方式） */
export const updateMatchTemplate = (data: MatchTemplateUpdateReqVO) => {
  return request.put({
    url: '/recruit-api/match-template/update',
    params: { id: data.id },
    data: {
      templateName: data.templateName,
      categoryTag: data.categoryTag,
      description: data.description,
      isDefault: data.isDefault
    }
  })
}

/** 删除匹配模板（后端使用查询参数方式） */
export const deleteMatchTemplate = (id: number) => {
  return request.delete({
    url: '/recruit-api/match-template/delete',
    params: { id }
  })
}

/** 设置为默认模板 */
export const setDefaultTemplate = (id: number) => {
  return request.put({
    url: '/recruit-api/match-template/update',
    params: { id },
    data: { isDefault: true }
  })
}

/** 复制模板（需要后端支持，暂时使用创建接口模拟） */
export const copyMatchTemplate = async (id: number) => {
  // 先获取原模板详情
  const template = await getMatchTemplate(id)
  if (!template) {
    throw new Error('模板不存在')
  }
  // 创建新模板
  return createMatchTemplate({
    templateName: `${template.templateName}（副本）`,
    categoryTag: template.categoryTag,
    description: template.description,
    isDefault: false
  })
}