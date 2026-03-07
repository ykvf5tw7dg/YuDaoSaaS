<template>
  <div class="job-wechat-preview">
    <!-- 封面和摘要（左右分布） -->
    <div class="preview-section">
      <el-row :gutter="20">
        <el-col :span="10">
          <div style="line-height: 20px;vertical-align: center">
            <span class="section-title">公众号：</span>
            <WxAccountSelect @change="onAccountChanged"/>
          </div>
          <div class="cover-section">
            <h3 class="section-title">封面</h3>
            <div class="thumb-div">
              <div class="news-content">
                <img class="material-img" :src="articleData.thumbUrl" />
                <div class="news-content-title">{{ articleData.title }}</div>
              </div>
              <div class="section-tip">建议尺寸：900x500像素</div>
              <div class="thumb-but">
                <el-upload
                  :action="UPLOAD_URL"
                  :headers="HEADERS"
                  multiple
                  :limit="1"
                  :file-list="fileList"
                  :data="uploadData"
                  :before-upload="onBeforeUpload"
                  :on-error="onUploadError"
                  :on-success="onUploadSuccess"
                >
                  <template #trigger>
                    <el-button size="small" type="primary">本地上传</el-button>
                  </template>
                  <el-button
                    size="small"
                    type="primary"
                    @click="showImageDialog = true"
                    style="margin-left: 5px"
                  >
                    素材库选择
                  </el-button>
                  <template #tip>
                    <div class="el-upload__tip">支持 bmp/png/jpeg/jpg/gif 格式，大小不超过 2M</div>
                  </template>
                </el-upload>
              </div>
            </div>
          </div>
          <div>
            <el-input v-model="articleData.title" placeholder="请输入标题（必填）" class="title-input" @input="onDataChange"/>
            <!-- 作者和原文地址不显示，但保留数据绑定 -->
            <el-input
              v-model="articleData.author"
              placeholder="作者"
              style="margin-top: 5px; display: none"
              @input="onDataChange"
            />
            <el-input
              v-model="articleData.contentSourceUrl"
              placeholder="原文地址"
              style="margin-top: 5px; display: none"
              @input="onDataChange"
            />

          </div>
          <div class="digest-section">
            <h3 class="section-title">摘要</h3>
            <el-input
              type="textarea"
              v-model="articleData.digest"
              placeholder="请输入摘要"
              :rows="8"
              class="digest-input"
              maxlength="120"
              show-word-limit
              @input="onDataChange"
            />
            <div class="section-tip">摘要将显示在文章列表页，建议简洁明了</div>
          </div>
        </el-col>
        <el-col :span="14">
          <!-- 文章内容编辑区域 -->
          <div class="preview-section">
            <h3 class="section-title">文章内容</h3>
            <div class="content-editor">
              <Editor
                v-model="articleData.content"
                :height="600"
                @change="onDataChange"
              />
            </div>
          </div>
        </el-col>
      </el-row>

    </div>
    <!-- 素材库选择对话框 -->
    <el-dialog
      title="选择图片"
      v-model="showImageDialog"
      width="80%"
      append-to-body
      destroy-on-close
    >
      <WxMaterialSelect
        type="image"
        :account-id="accountId!"
        @select-material="onMaterialSelected"
      />
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import {computed, ref, watch} from 'vue'
import {ElMessage, ElMessageBox, ElLoading} from 'element-plus'
import WxMaterialSelect from '@/views/mp/components/wx-material-select'
import {getAccessToken} from '@/utils/auth'
import type {UploadFiles, UploadProps, UploadRawFile} from 'element-plus'
import {UploadType, useBeforeUpload} from '@/views/mp/hooks/useUpload'
import WxAccountSelect from "@/views/mp/components/wx-account-select";
import * as MpDraftApi from '@/api/mp/draft'
import * as MpFreePublishApi from '@/api/mp/freePublish'
import type {NewsItem} from "@/views/mp/draft/components";
import {Editor} from '@/components/Editor'
import {getJobRequirement} from '@/api/recruit/job_requirement'
import {getCompany, type CompanyVO} from '@/api/recruit/company'
import type {JobRequirement} from '@/api/recruit/job_requirement/types'
import {convertJobToWechatArticle, convertToNewsItem} from '@/utils/wechatArticleFormatter'

interface Props {
  jobId?: number
  modelValue?: NewsItem
}

const props = withDefaults(defineProps<Props>(), {
  jobId: undefined,
  modelValue: undefined
})

const emit = defineEmits<{
  (e: 'update:modelValue', value: NewsItem): void
  (e: 'success'): void
}>()

// 内部状态
const jobData = ref<JobRequirement>()
const companyData = ref<CompanyVO | null>(null)
const loading = ref(false)

// 文章数据
const internalArticleData = ref<NewsItem>({
  title: '',
  digest: '',
  content: '',
  author: '',
  contentSourceUrl: '',
  thumbUrl: '',
  mpUrl: '',
  thumbMediaId: '',
  showCoverPic: '1',
  needOpenComment: '0',
  onlyFansCanComment: '0'
})

// 使用计算属性处理 modelValue
const articleData = computed({
  get() {
    // 如果父组件传递了 modelValue，使用父组件的值
    if (props.modelValue) {
      return props.modelValue
    }
    // 否则使用内部生成的值
    return internalArticleData.value
  },
  set(value) {
    // 更新内部数据
    internalArticleData.value = value
    // 通知父组件
    emit('update:modelValue', value)
  }
})

// 封面选择相关
const showImageDialog = ref(false)
const fileList = ref<UploadFiles>([])

// 微信公众号账号
const accountId = ref(-1)

// 上传相关配置
const UPLOAD_URL = import.meta.env.VITE_BASE_URL + '/admin-api/mp/material/upload-permanent'
const HEADERS = {Authorization: 'Bearer ' + getAccessToken()}

const onAccountChanged = (id: number) => {
  accountId.value = id
}

interface UploadData {
  type: UploadType
  accountId: number
}

// 使用 computed 让 uploadData 响应 accountId 的变化
const uploadData = computed<UploadData>(() => ({
  type: UploadType.Image,
  accountId: accountId.value
}))

// 数据变化事件
const onDataChange = () => {
  emit('update:modelValue', articleData.value)
}

// 校验发布所需字段
const validatePublishFields = () => {
  if (!jobData.value) {
    ElMessage.error('职位数据未加载')
    return false
  }

  return true
}

// 加载职位数据
const loadJobData = async (jobId: number) => {
  loading.value = true
  try {
    // 加载职位数据
    jobData.value = await getJobRequirement(jobId)

    // 加载公司数据
    if (jobData.value.companyInfoId) {
      companyData.value = await getCompany(jobData.value.companyInfoId)
    }

    // 生成文章数据
    generateArticleFromJob()
  } catch (error) {
    console.error('加载职位数据失败:', error)
    ElMessage.error('加载职位信息失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

// 从职位数据生成文章
const generateArticleFromJob = () => {
  if (!jobData.value) return

  // 验证必填字段
  if (!validatePublishFields()) {
    return
  }

  try {
    // 生成文章 - 如果公司数据为null，创建一个默认的公司数据对象
    const effectiveCompanyData = companyData.value || {
      id: 0,
      companyName: '未知公司',
      establishedDate: '',
      companyIntro: '',
      coreAdvantages: '',
      address: '',
      industry: '',
      companySize: '',
      resumeEmail: '',
      contactInfo: '',
      otherNotes: ''
    }

    const article = convertJobToWechatArticle(jobData.value, effectiveCompanyData)
    const newsItem = convertToNewsItem(article)

    // 更新文章数据
    internalArticleData.value = {
      ...internalArticleData.value,
      ...newsItem
    }

    // 触发数据变化事件
    onDataChange()
  } catch (error) {
    console.error('生成微信公众号文章失败:', error)
    ElMessage.error('生成文章内容失败，请检查数据完整性')
  }
}

// 监听 jobId 变化
watch(() => props.jobId, (newJobId) => {
  if (newJobId) {
    loadJobData(newJobId)
  }
}, {immediate: true})

// 素材选择完成事件
const onMaterialSelected = (item: any) => {
  showImageDialog.value = false
  articleData.value.thumbUrl = item.url
  articleData.value.mpUrl = item.mpUrl
  articleData.value.thumbMediaId = item.mediaId
  onDataChange()
  ElMessage.success('封面已选择')
}

// 确认发布到微信公众号
const confirmPublishToWechat = async () => {
  if (accountId.value === -1) {
    ElMessage.error('请选择要发布的公众号')
    return false
  }

  // 检查是否选择了封面（非默认封面）
  const defaultCoverUrl = 'https://via.placeholder.com/900x500/3B82F6/FFFFFF?text=招聘海报'
  if (!articleData.value.thumbUrl || articleData.value.thumbUrl === defaultCoverUrl) {
    ElMessage.error('请选择文章封面图片')
    return false
  }

  // 确认发布
  try {
    const content =
      '你正在通过发布的方式发表内容。发布不占用群发次数，一天可多次发布。' +
      '已发布内容不会推送给用户，也不会展示在公众号主页中。' +
      '发布后，你可以前往发表记录获取链接，也可以将发布内容添加到自定义菜单、自动回复、话题和页面模板中。'

    await ElMessageBox.confirm(content, '确认发布', {
      confirmButtonText: '确认发布',
      cancelButtonText: '取消',
      type: 'warning'
    })

    // 显示加载提示
    const loadingInstance = ElLoading.service({
      lock: true,
      text: '正在发布到微信公众号，请稍候...',
      background: 'rgba(0, 0, 0, 0.7)'
    })

    try {
      // 1. 创建草稿
      const newsItems = [{
        title: articleData.value.title,
        digest: articleData.value.digest,
        content: articleData.value.content,
        author: articleData.value.author,
        contentSourceUrl: articleData.value.contentSourceUrl,
        thumbUrl: articleData.value.thumbUrl,
        mpUrl: articleData.value.mpUrl,
        thumbMediaId: articleData.value.thumbMediaId,
        showCoverPic: '1',
        needOpenComment: '0',
        onlyFansCanComment: '0'
      }]

      const mediaId = await MpDraftApi.createDraft(accountId.value, newsItems)

      if (!mediaId) {
        throw new Error('创建草稿失败，未获取到mediaId')
      }

      // 2. 发布草稿
      await MpFreePublishApi.submitFreePublish(accountId.value, mediaId)

      ElMessage.success('发布到微信公众号成功')

      // 触发成功事件
      emit('success')

      return true
    } finally {
      // 关闭加载提示
      loadingInstance.close()
    }
  } catch (error: any) {
    console.error('发布到微信公众号失败:', error)
    if (error !== 'cancel') {
      ElMessage.error('发布失败: ' + (error.message || '未知错误'))
    }
    return false
  }
}

// 暴露方法和数据给父组件
defineExpose({
  confirmPublishToWechat,
  accountId
})

// 上传前验证
const onBeforeUpload: UploadProps['beforeUpload'] = (rawFile: UploadRawFile) =>
  useBeforeUpload(UploadType.Image, 2)(rawFile)

// 上传成功处理
const onUploadSuccess: UploadProps['onSuccess'] = (res: any) => {
  if (res.code !== 0) {
    ElMessage.error('上传出错：' + res.msg)
    return false
  }

  // 重置上传文件的表单
  fileList.value = []

  // 设置封面字段
  articleData.value.thumbMediaId = res.data.mediaId
  articleData.value.thumbUrl = res.data.url
  articleData.value.mpUrl = res.data.mpUrl
  onDataChange()
  ElMessage.success('封面已上传')
}

// 上传错误处理
const onUploadError = (err: Error) => {
  ElMessage.error('上传失败: ' + err.message)
}

// 初始化时如果没有封面，使用默认封面
const defaultCovers = [
  {
    url: 'https://via.placeholder.com/900x500/3B82F6/FFFFFF?text=招聘海报',
    label: '蓝色招聘海报'
  }
]

const useDefaultCover = () => {
  articleData.value.thumbUrl = defaultCovers[0].url
  articleData.value.mpUrl = defaultCovers[0].url
  onDataChange()
}

watch(() => articleData.value.thumbUrl, (newVal) => {
  if (!newVal) {
    useDefaultCover()
  }
}, {immediate: true})
</script>

<style lang="scss" scoped>
.job-wechat-preview {
  padding: 20px;
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.preview-section {
  margin-bottom: 24px;

  &:last-child {
    margin-bottom: 0;
  }
}

.section-title {
  margin-bottom: 12px;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.section-tip {
  margin-top: 8px;
  font-size: 12px;
  color: #909399;
}

.title-input {
  font-size: 18px;
  font-weight: 500;
}

.cover-section {
  min-height: 400px;
}
.news-content {
  display: flex;
  justify-content: center;
  align-items: center;
  position: relative;
  background-color: #acadae;
  overflow: hidden;
  width: 100%;
  min-height: 200px;
}

.material-img {
  max-width: 100%;
  max-height: 300px;
  object-fit: contain;
}
.news-content-title {
  position: absolute;
  bottom: 0;
  left: 0;
  display: inline-block;
  width: 98%;
  height: 25px;
  padding: 1%;
  overflow: hidden;
  font-size: 15px;
  color: #fff;
  text-overflow: ellipsis;
  white-space: nowrap;
  background-color: black;
  opacity: 0.65;
}

.thumb-div {
  display: inline-block;
  width: 100%;
  text-align: center;
  align-content: center;
  align-items: center;

  .thumb-but {
    margin: 5px;
  }
}

.el-upload__tip {
  margin-left: 5px;
}

.content-editor {
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  overflow: hidden;
}
</style>
