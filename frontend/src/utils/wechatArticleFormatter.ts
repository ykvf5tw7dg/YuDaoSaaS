import type { JobRequirement } from '@/api/recruit/job_requirement/types'
import type { CompanyVO } from '@/api/recruit/company/types'
import type { NewsItem } from '@/views/mp/draft/components/types'

/**
 * 微信公众号文章数据接口
 */
export interface WechatArticleData extends Omit<NewsItem, 'thumbMediaId' | 'showCoverPic' | 'needOpenComment' | 'onlyFansCanComment'> {
  // 继承 NewsItem 的主要字段，排除一些可选字段
}

/**
 * 将招聘信息转换为微信公众号文章格式
 * @param jobData 职位需求数据
 * @param companyData 公司信息数据
 * @returns 微信公众号文章数据
 */
export function convertJobToWechatArticle(
  jobData: JobRequirement,
  companyData: CompanyVO
): WechatArticleData {
  // 生成标题
  const title = generateTitle(jobData, companyData)
  
  // 生成摘要
  const digest = generateDigest(jobData, companyData)
  
  // 生成文章内容
  const content = generateContent(jobData, companyData)
  
  // 默认封面图（可以使用公司logo或默认图片）
  const thumbUrl = getDefaultCoverImage()
  
  return {
    title,
    digest,
    content,
    author: '', // 作者设为空
    contentSourceUrl: '', // 原文地址设为空
    thumbUrl,
    mpUrl: thumbUrl // mpUrl 与 thumbUrl 相同
  }
}

/**
 * 生成文章标题
 */
function generateTitle(jobData: JobRequirement, companyData: CompanyVO): string {
  const positionName = jobData.positionName || '招聘岗位'
  const companyName = companyData.companyName || '知名企业'
  return `${positionName} - ${companyName}`
}

/**
 * 生成文章摘要
 */
function generateDigest(jobData: JobRequirement, companyData: CompanyVO): string {
  const parts: string[] = []
  
  // 添加薪资信息
  if (jobData.salaryRange) {
    parts.push(`💰 ${jobData.salaryRange}`)
  }
  
  // 添加工作地点
  if (jobData.workLocation) {
    parts.push(`📍 ${jobData.workLocation}`)
  }
  
  // 添加工作经验要求
  if (jobData.workExperience) {
    parts.push(`📅 ${jobData.workExperience}`)
  }
  
  // 添加学历要求
  if (jobData.educationRequirement) {
    parts.push(`🎓 ${jobData.educationRequirement}`)
  }
  
  // 如果有关键信息，使用它们生成摘要
  if (parts.length > 0) {
    return parts.join(' · ')
  }
  
  // 如果没有关键信息，使用职位亮点或公司优势
  if (jobData.jobHighlights) {
    const highlights = jobData.jobHighlights.substring(0, 100)
    return highlights + (jobData.jobHighlights.length > 100 ? '...' : '')
  }
  
  if (companyData.coreAdvantages) {
    const advantages = companyData.coreAdvantages.substring(0, 100)
    return advantages + (companyData.coreAdvantages.length > 100 ? '...' : '')
  }
  
  // 默认摘要
  return '优质岗位，欢迎投递简历'
}

/**
 * 生成文章内容
 */
function generateContent(jobData: JobRequirement, companyData: CompanyVO): string {
  const sections: string[] = []
  
  // 1. 公司介绍部分
  sections.push(`<h2>🏢 公司介绍</h2>
<p><strong>公司名称：</strong>${companyData.companyName || '未填写'}</p>
<p><strong>所在行业：</strong>${companyData.industry || '未填写'}</p>
<p><strong>公司规模：</strong>${companyData.companySize || '未填写'}</p>
<p><strong>成立时间：</strong>${companyData.establishedDate || '未填写'}</p>
<p><strong>公司地址：</strong>${companyData.address || '未填写'}</p>`)
  
  if (companyData.companyIntro) {
    sections.push(`<h3>公司简介</h3>
<p>${companyData.companyIntro.replace(/\n/g, '<br>')}</p>`)
  }
  
  if (companyData.coreAdvantages) {
    sections.push(`<h3>核心优势</h3>
<p>${companyData.coreAdvantages.replace(/\n/g, '<br>')}</p>`)
  }
  
  // 2. 职位详情部分
  sections.push(`<h2>💼 职位详情</h2>
<p><strong>职位名称：</strong>${jobData.positionName || '未填写'}</p>
<p><strong>薪资范围：</strong>${jobData.salaryRange || '面议'}</p>
<p><strong>招聘人数：</strong>${jobData.headcount || '若干'}</p>
<p><strong>工作经验：</strong>${jobData.workExperience || '不限'}</p>
<p><strong>学历要求：</strong>${jobData.educationRequirement || '不限'}</p>
<p><strong>专业要求：</strong>${jobData.majorRequirement || '不限'}</p>
<p><strong>职位类型：</strong>${jobData.positionType || '未填写'}</p>`)
  
  if (jobData.workTime) {
    sections.push(`<p><strong>上班时间：</strong>${jobData.workTime}</p>`)
  }
  
  // 3. 岗位职责
  if (jobData.jobResponsibilities) {
    sections.push(`<h3>岗位职责</h3>
<div>${formatTextWithBullets(jobData.jobResponsibilities)}</div>`)
  }
  
  // 4. 任职要求
  if (jobData.jobRequirements) {
    sections.push(`<h3>任职要求</h3>
<div>${formatTextWithBullets(jobData.jobRequirements)}</div>`)
  }
  
  // 5. 其他要求
  if (jobData.otherRequirements) {
    sections.push(`<h3>其他要求</h3>
<p>${jobData.otherRequirements.replace(/\n/g, '<br>')}</p>`)
  }
  
  // 6. 职位亮点
  if (jobData.jobHighlights) {
    sections.push(`<h3>✨ 职位亮点</h3>
<div>${formatTextWithBullets(jobData.jobHighlights)}</div>`)
  }
  
  // 7. 职位描述
  if (jobData.jobDescription) {
    sections.push(`<h3>职位描述</h3>
<p>${jobData.jobDescription.replace(/\n/g, '<br>')}</p>`)
  }
  
  // 8. 联系方式
  sections.push(`<h2>📞 联系方式</h2>
<p><strong>简历邮箱：</strong>${companyData.resumeEmail || '未提供'}</p>
<p><strong>联系方式：</strong>${companyData.contactInfo || '未提供'}</p>`)
  
  // 9. 结尾
  sections.push(`<div style="margin-top: 30px; padding: 20px; background-color: #f5f5f5; border-radius: 8px;">
<p style="text-align: center; color: #666;">
👉 感兴趣的朋友请将简历发送至指定邮箱，我们会尽快与您联系！
</p>
</div>`)
  
  return sections.join('')
}

/**
 * 格式化文本为带项目符号的HTML
 */
function formatTextWithBullets(text: string): string {
  if (!text) return ''
  
  // 按换行分割，每行作为一个项目
  const lines = text.split('\n').filter(line => line.trim())
  
  if (lines.length === 0) return ''
  
  if (lines.length === 1) {
    return `<p>${lines[0]}</p>`
  }
  
  const bulletItems = lines.map(line => `<li>${line.trim()}</li>`).join('\n')
  return `<ul>${bulletItems}</ul>`
}

/**
 * 获取默认封面图
 */
function getDefaultCoverImage(): string {
  // 这里可以使用一个默认的招聘相关图片
  // 在实际项目中，可以配置一个默认图片URL
  return 'https://via.placeholder.com/900x500/3B82F6/FFFFFF?text=招聘海报'
}

/**
 * 将微信公众号文章数据转换为 NewsItem 格式
 */
export function convertToNewsItem(articleData: WechatArticleData): NewsItem {
  return {
    ...articleData,
    thumbMediaId: '',
    showCoverPic: '1',
    needOpenComment: '0',
    onlyFansCanComment: '0'
  }
}

export default {
  convertJobToWechatArticle,
  convertToNewsItem
}
