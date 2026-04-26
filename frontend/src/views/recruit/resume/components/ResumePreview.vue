<template>
  <div class="resume-preview-container">
    <!-- 操作栏 -->
    <div class="preview-toolbar">
      <!-- 中英文切换 -->
      <el-radio-group v-model="displayLanguage" size="small">
        <el-radio-button label="zh">中文</el-radio-button>
        <el-radio-button label="en">English</el-radio-button>
      </el-radio-group>

      <el-button type="primary" @click="handlePrint">
        <Icon icon="ep:printer"/>
        打印
      </el-button>
      <el-button @click="handleClose">
        <Icon icon="ep:close"/>
        关闭
      </el-button>
    </div>

    <!-- 主要内容区域 -->
    <div class="preview-main-content">
      <!-- 简历预览内容 -->
      <div class="resume-preview-content" ref="previewContent">
        <!-- 加载状态 -->
        <div v-if="!displayData" class="loading-container">
          <el-empty description="正在加载简历数据..."/>
        </div>

        <!-- A4纸张容器 -->
        <div v-else class="a4-paper-wrapper">
          <div class="a4-paper">
            <!-- 页眉 -->
            <div class="resume-header">
              <h1 class="resume-name">{{ displayData.name }}</h1>
              <div class="resume-position">{{ displayData.appliedPosition }}</div>
            </div>

            <!-- 基本信息 -->
            <div class="section">
              <h2 class="section-title">基本信息</h2>
              <div class="basic-info">
                <div class="info-row">
                  <span class="info-label">性别：</span>
                  <span class="info-value">{{ displayData.gender }}</span>
                </div>
                <div class="info-row">
                  <span class="info-label">出生日期：</span>
                  <span class="info-value">{{ displayData.birthDate }}</span>
                </div>
                <div class="info-row">
                  <span class="info-label">联系电话：</span>
                  <span class="info-value">{{ displayData.phone }}</span>
                </div>
                <div class="info-row">
                  <span class="info-label">邮箱：</span>
                  <span class="info-value">{{ displayData.email }}</span>
                </div>
              </div>
            </div>

            <!-- 教育背景 -->
            <div class="section" v-if="displayData.educations && displayData.educations.length > 0">
              <h2 class="section-title">{{ displayLanguage === 'en' ? 'Education' : '教育背景' }}</h2>
              <div class="education-list">
                <div v-for="(edu, index) in displayData.educations" :key="index" class="education-item">
                  <div class="education-header">
                    <span class="school-name">{{ edu.school }}</span>
                    <span class="education-period">{{ edu.start_date }} - {{ edu.end_date }}</span>
                  </div>
                  <div class="education-details">
                    <span class="degree">{{ edu.degree }}</span>
                    <span class="major">{{ edu.major }}</span>
                  </div>
                  <div v-if="edu.description" class="education-description">{{ edu.description }}</div>
                </div>
              </div>
            </div>

            <!-- 工作经历 -->
            <div class="section" v-if="displayData.workExperiences && displayData.workExperiences.length > 0">
              <h2 class="section-title">{{ displayLanguage === 'en' ? 'Work Experience' : '工作经历' }}</h2>
              <div class="work-list">
                <div v-for="(work, index) in displayData.workExperiences" :key="index" class="work-item">
                  <div class="work-header">
                    <span class="company-name">{{ work.company }}</span>
                    <span class="work-period">{{ work.duration }}</span>
                  </div>
                  <div class="position">{{ work.position }}</div>
                  <div v-if="work.description" class="work-description">{{ work.description }}</div>
                </div>
              </div>
            </div>

            <!-- 项目经历 -->
            <div class="section" v-if="displayData.projectExperiences && displayData.projectExperiences.length > 0">
              <h2 class="section-title">{{ displayLanguage === 'en' ? 'Project Experience' : '项目经历' }}</h2>
              <div class="project-list">
                <div v-for="(project, index) in displayData.projectExperiences" :key="index" class="project-item">
                  <div class="project-header">
                    <span class="project-name">{{ project.name }}</span>
                    <span class="project-period">{{ project.start_date }} - {{ project.end_date }}</span>
                  </div>
                  <div class="project-role">{{ displayLanguage === 'en' ? 'Role: ' : '担任角色：' }}{{ project.role }}</div>
                  <div v-if="project.technologies" class="project-technologies">{{ displayLanguage === 'en' ? 'Tech: ' : '使用技术：' }}{{ project.technologies }}</div>
                  <div v-if="project.description" class="project-description">{{ project.description }}</div>
                </div>
              </div>
            </div>

            <!-- 专业技能 -->
            <div class="section" v-if="displayData.skillsList && displayData.skillsList.length > 0">
              <h2 class="section-title">{{ displayLanguage === 'en' ? 'Skills' : '专业技能' }}</h2>
              <div class="skills-list">
                <span v-for="(skill, index) in displayData.skillsList" :key="index" class="skill-tag">
                  {{ skill }}
                </span>
              </div>
            </div>

            <!-- 荣誉与奖励 -->
            <div class="section" v-if="displayData.certificationsList && displayData.certificationsList.length > 0">
              <h2 class="section-title">{{ displayLanguage === 'en' ? 'Honors & Awards' : '荣誉与奖励' }}</h2>
              <ul class="certifications-list">
                <li v-for="(cert, index) in displayData.certificationsList" :key="index">
                  {{ cert }}
                </li>
              </ul>
            </div>

            <!-- 科研成果 -->
            <div class="section" v-if="displayData.researchAchievementsList && displayData.researchAchievementsList.length > 0">
              <h2 class="section-title">{{ displayLanguage === 'en' ? 'Research Achievements' : '科研成果' }}</h2>
              <ul class="achievements-list">
                <li v-for="(achievement, index) in displayData.researchAchievementsList" :key="index">
                  {{ achievement }}
                </li>
              </ul>
            </div>
          </div>
        </div>
        <!-- 简历点评区域 -->
        <ResumeComments/>
      </div>

    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import ResumeComments from './ResumeComments.vue'

interface ResumeData {
  id?: number
  name: string
  gender: string
  birthDate: string
  appliedPosition: string
  graduateSchool: string
  graduationDate: string
  educationLevel: string
  major: string
  phone: string
  email: string
  workExperiences: Array<{
    company: string
    position: string
    duration: string
    description?: string
  }>
  educations: Array<{
    school: string
    degree: string
    major: string
    start_date: string
    end_date: string
    description: string
  }>
  projectExperiences: Array<{
    name: string
    role: string
    description: string
    start_date: string
    end_date: string
    technologies: string
  }>
  skillsList: string[]
  certificationsList: string[]
  researchAchievementsList: string[]
}

interface Props {
  resumeData: ResumeData
  resumeEn?: any  // 英文数据
}

const props = defineProps<Props>()
const emit = defineEmits<{
  close: []
}>()

const previewContent = ref<HTMLElement>()
const displayLanguage = ref<'zh' | 'en'>('zh')

// 合并英文数据：基本信息保留中文，经历字段用英文
const displayData = computed(() => {
  if (displayLanguage.value === 'en' && props.resumeEn) {
    return mergeEnglishData(props.resumeEn)
  }
  return props.resumeData
})

const mergeEnglishData = (enData: any) => {
  return {
    ...props.resumeData,  // 基本信息保留中文
    workExperiences: parseEnWorkExperiences(enData.workExperience),
    educations: parseEnEducations(enData.education),
    projectExperiences: parseEnProjectExperiences(enData.projectExperience),
    skillsList: parseEnArrayField(enData.skills),
    certificationsList: parseEnArrayField(enData.certifications),
    researchAchievementsList: parseEnArrayField(enData.researchAchievements)
  }
}

const parseEnWorkExperiences = (data: string) => {
  if (!data) return []
  try {
    const parsed = JSON.parse(data)
    if (Array.isArray(parsed)) {
      return parsed.map((item: any) => ({
        company: item.company || '',
        position: item.position || '',
        duration: `${item.startDate || ''} - ${item.endDate || ''}`,
        description: item.description || ''
      }))
    }
    return []
  } catch {
    return []
  }
}

const parseEnEducations = (data: string) => {
  if (!data) return []
  try {
    const parsed = JSON.parse(data)
    if (Array.isArray(parsed)) {
      return parsed.map((item: any) => ({
        school: item.school || '',
        degree: item.degree || '',
        major: item.major || '',
        start_date: item.startDate || '',
        end_date: item.endDate || '',
        description: item.description || ''
      }))
    }
    return []
  } catch {
    return []
  }
}

const parseEnProjectExperiences = (data: string) => {
  if (!data) return []
  try {
    const parsed = JSON.parse(data)
    if (Array.isArray(parsed)) {
      return parsed.map((item: any) => ({
        name: item.name || '',
        role: item.role || '',
        description: item.description || '',
        start_date: item.startDate || '',
        end_date: item.endDate || '',
        technologies: Array.isArray(item.technologies) ? item.technologies.join(', ') : ''
      }))
    }
    return []
  } catch {
    return []
  }
}

const parseEnArrayField = (data: string) => {
  if (!data) return []
  try {
    const parsed = JSON.parse(data)
    return Array.isArray(parsed) ? parsed : []
  } catch {
    return []
  }
}

// 打印功能
const handlePrint = () => {
  if (!previewContent.value) return

  const printWindow = window.open('', '_blank')
  if (!printWindow) {
    ElMessage.error('无法打开打印窗口，请检查浏览器设置')
    return
  }

  const printContent = previewContent.value.innerHTML

  printWindow.document.write(`
    <!DOCTYPE html>
    <html>
      <head>
        <title>简历预览</title>
        <style>
          ${getPrintStyles()}
        </style>
      </head>
      <body>
        ${printContent}
        <script>
          window.onload = function() {
            window.print();
            window.onafterprint = function() {
              window.close();
            };
          }
        <\/script>
      </body>
    </html>
  `)

  printWindow.document.close()
}

// 获取打印样式
const getPrintStyles = () => {
  return `
    @page {
      size: A4;
      margin: 0;
    }
    
    body {
      margin: 0;
      padding: 0;
      font-family: 'SimSun', '宋体', serif;
      background: white;
    }
    
    .a4-paper {
      width: 210mm;
      min-height: 297mm;
      margin: 0 auto;
      padding: 20mm;
      box-sizing: border-box;
      background: white;
      box-shadow: none;
      border: none;
    }
    
    .resume-header {
      text-align: center;
      margin-bottom: 20px;
      border-bottom: 2px solid #333;
      padding-bottom: 15px;
    }
    
    .resume-name {
      font-size: 24px;
      font-weight: bold;
      margin: 0 0 8px 0;
      color: #333;
    }
    
    .resume-position {
      font-size: 16px;
      color: #666;
    }
    
    .section {
      margin-bottom: 20px;
    }
    
    .section-title {
      font-size: 16px;
      font-weight: bold;
      color: #333;
      border-bottom: 1px solid #ccc;
      padding-bottom: 5px;
      margin-bottom: 10px;
    }
    
    .basic-info .info-row {
      margin-bottom: 5px;
    }
    
    .info-label {
      font-weight: bold;
      color: #333;
      margin-right: 5px;
    }
    
    .info-value {
      color: #666;
    }
    
    .education-item,
    .work-item,
    .project-item {
      margin-bottom: 15px;
    }
    
    .education-header,
    .work-header,
    .project-header {
      display: flex;
      justify-content: space-between;
      margin-bottom: 5px;
    }
    
    .school-name,
    .company-name,
    .project-name {
      font-weight: bold;
      color: #333;
    }
    
    .education-period,
    .work-period,
    .project-period {
      color: #666;
      font-size: 14px;
    }
    
    .education-details {
      color: #666;
      margin-bottom: 5px;
    }
    
    .degree {
      margin-right: 10px;
    }
    
    .position,
    .project-role,
    .project-technologies {
      color: #666;
      margin-bottom: 5px;
    }
    
    .education-description,
    .project-description {
      color: #666;
      line-height: 1.5;
    }
    
    .skills-list {
      display: flex;
      flex-wrap: wrap;
      gap: 8px;
    }
    
    .skill-tag {
      background: #f5f5f5;
      padding: 4px 8px;
      border-radius: 3px;
      font-size: 14px;
      color: #666;
    }
    
    .certifications-list,
    .achievements-list {
      margin: 0;
      padding-left: 20px;
      color: #666;
    }
    
    .certifications-list li,
    .achievements-list li {
      margin-bottom: 5px;
      line-height: 1.5;
    }
  `
}

// 关闭预览
const handleClose = () => {
  emit('close')
}

onMounted(() => {
  // 可以在这里添加一些初始化逻辑
})
</script>

<style scoped>
.resume-preview-container {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  z-index: 2000;
  display: flex;
  flex-direction: column;
  padding: 10px 10px;
}

.preview-toolbar {
  background: white;
  padding: 15px;
  border-bottom: 1px solid #e4e7ed;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  width: calc(210mm + 300px);
  margin: 0 auto;
  box-sizing: border-box;
}

.preview-main-content {
  flex: 1;
  display: flex;
  overflow: hidden; /* 隐藏父容器滚动条 */
}

.resume-preview-content {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: flex-start;
  min-height: 0; /* 允许内容收缩 */
  overflow: hidden; /* 隐藏自身滚动条 */
  height: 100%; /* 确保高度继承 */
}

.loading-container {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 100%;
}

/* A4纸张包装容器 - 负责滚动 */
.a4-paper-wrapper {
  width: 210mm;
  height: 100%; /* 使用百分比高度适应父容器 */
  max-height: 100%; /* 限制最大高度为父容器高度 */
  overflow-y: auto; /* 垂直滚动 */
  overflow-x: hidden; /* 隐藏水平滚动 */
  flex-shrink: 0; /* 防止被压缩 */
}

/* A4纸张样式 */
.a4-paper {
  width: 210mm;
  min-height: 297mm;
  background: white;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
  padding: 20mm;
  box-sizing: border-box;
  font-family: 'SimSun', '宋体', serif;
  line-height: 1.6;
  color: #333;
  /* 移除滚动设置，由外部容器处理 */
}

/* 简历头部 */
.resume-header {
  text-align: center;
  margin-bottom: 25px;
  border-bottom: 2px solid #333;
  padding-bottom: 20px;
}

.resume-name {
  font-size: 28px;
  font-weight: bold;
  margin: 0 0 10px 0;
  color: #333;
  letter-spacing: 1px;
}

.resume-position {
  font-size: 18px;
  color: #666;
  font-weight: 500;
}

/* 章节样式 */
.section {
  margin-bottom: 25px;
}

.section-title {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  border-bottom: 1px solid #ccc;
  padding-bottom: 8px;
  margin-bottom: 15px;
  position: relative;
}

.section-title::before {
  content: '';
  position: absolute;
  left: 0;
  bottom: -1px;
  width: 60px;
  height: 2px;
  background: #409eff;
}

/* 基本信息 */
.basic-info {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
}

.info-row {
  display: flex;
  align-items: center;
}

.info-label {
  font-weight: bold;
  color: #333;
  margin-right: 8px;
  min-width: 80px;
}

.info-value {
  color: #666;
}

/* 教育背景 */
.education-item {
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px dashed #e8e8e8;
}

.education-item:last-child {
  border-bottom: none;
}

.education-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.school-name {
  font-weight: bold;
  color: #333;
  font-size: 16px;
}

.education-period {
  color: #666;
  font-size: 14px;
}

.education-details {
  color: #666;
  margin-bottom: 8px;
}

.degree {
  margin-right: 15px;
  font-weight: 500;
}

.education-description {
  color: #666;
  line-height: 1.6;
  font-size: 14px;
}

/* 工作经历 */
.work-item {
  margin-bottom: 18px;
  padding-bottom: 15px;
  border-bottom: 1px dashed #e8e8e8;
}

.work-item:last-child {
  border-bottom: none;
}

.work-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.company-name {
  font-weight: bold;
  color: #333;
  font-size: 16px;
}

.work-period {
  color: #666;
  font-size: 14px;
}

.position {
  color: #666;
  font-weight: 500;
}

.work-description {
  color: #666;
  line-height: 1.6;
  font-size: 14px;
  margin-top: 5px;
}

/* 项目经历 */
.project-item {
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px dashed #e8e8e8;
}

.project-item:last-child {
  border-bottom: none;
}

.project-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.project-name {
  font-weight: bold;
  color: #333;
  font-size: 16px;
}

.project-period {
  color: #666;
  font-size: 14px;
}

.project-role,
.project-technologies {
  color: #666;
  margin-bottom: 8px;
  font-weight: 500;
}

.project-description {
  color: #666;
  line-height: 1.6;
  font-size: 14px;
}

/* 专业技能 */
.skills-list {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.skill-tag {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 6px 12px;
  border-radius: 15px;
  font-size: 14px;
  font-weight: 500;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

/* 列表样式 */
.certifications-list,
.achievements-list {
  margin: 0;
  padding-left: 20px;
  color: #666;
}

.certifications-list li,
.achievements-list li {
  margin-bottom: 8px;
  line-height: 1.6;
  position: relative;
}

.certifications-list li::before,
.achievements-list li::before {
  content: '•';
  color: #409eff;
  font-weight: bold;
  position: absolute;
  left: -15px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .a4-paper {
    width: 100%;
    min-height: auto;
    padding: 20px;
    box-shadow: none;
  }

  .basic-info {
    grid-template-columns: 1fr;
  }

  .education-header,
  .work-header,
  .project-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 5px;
  }
}

/* 打印样式 */
@media print {
  .resume-preview-container {
    position: static;
    background: none;
  }

  .preview-toolbar {
    display: none;
  }

  .resume-preview-content {
    padding: 0;
    overflow: visible;
  }

  .a4-paper {
    width: 210mm;
    min-height: 297mm;
    box-shadow: none;
    margin: 0;
    padding: 20mm;
  }
}
</style>
