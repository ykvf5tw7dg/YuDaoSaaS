/**
 * 简历数据验证工具
 */

/** 简历必填字段定义 */
export const RESUME_REQUIRED_FIELDS: { key: string; label: string }[] = [
  { key: 'name', label: '姓名' },
  { key: 'gender', label: '性别' },
  { key: 'phone', label: '手机号' },
  { key: 'email', label: '邮箱' },
  { key: 'appliedPosition', label: '人才类别' }
]

/**
 * 检查简历数据完整性
 * @param data 简历数据
 * @returns 缺失的字段标签数组
 */
export function checkCompleteness(data: Record<string, any>): string[] {
  if (!data) return RESUME_REQUIRED_FIELDS.map(f => f.label)

  return RESUME_REQUIRED_FIELDS
    .filter(field => {
      const value = data[field.key]
      return value === undefined || value === null || value === ''
    })
    .map(field => field.label)
}

/**
 * 判断简历数据是否完整
 * @param data 简历数据
 * @returns 是否所有必填字段都已填写
 */
export function isComplete(data: Record<string, any>): boolean {
  return checkCompleteness(data).length === 0
}
