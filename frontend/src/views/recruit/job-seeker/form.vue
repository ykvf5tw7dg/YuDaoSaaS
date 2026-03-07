<template>
  <el-dialog
    :title="dialogTitle"
    v-model="dialogVisible"
    width="800px"
    append-to-body
    destroy-on-close
  >
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="120px"
      v-loading="formLoading"
    >
      <el-tabs>
        <el-tab-pane label="基本信息">
          <el-form-item label="昵称" prop="nickname">
            <el-input v-model="formData.nickname" placeholder="请输入昵称" />
          </el-form-item>
          <el-form-item label="手机号" prop="mobile">
            <el-input v-model="formData.mobile" placeholder="请输入手机号" />
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="formData.email" placeholder="请输入邮箱" />
          </el-form-item>
          <el-form-item label="真实姓名" prop="name">
            <el-input v-model="formData.name" placeholder="请输入真实姓名" />
          </el-form-item>
          <el-form-item label="性别" prop="sex">
            <el-radio-group v-model="formData.sex">
              <el-radio :label="1">男</el-radio>
              <el-radio :label="2">女</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="出生日期" prop="birthday">
            <el-date-picker
              v-model="formData.birthday"
              type="date"
              value-format="YYYY-MM-DD"
              placeholder="请选择出生日期"
            />
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-radio-group v-model="formData.status">
              <el-radio
                v-for="dict in getIntDictOptions(DICT_TYPE.COMMON_STATUS)"
                :key="dict.value"
                :label="dict.value"
              >
                {{ dict.label }}
              </el-radio>
            </el-radio-group>
          </el-form-item>
        </el-tab-pane>

        <el-tab-pane label="其他信息">
          <el-form-item label="头像" prop="avatar">
            <UploadImage v-model="formData.avatar" :limit="1" />
          </el-form-item>
          <el-form-item label="简历" prop="resumeId">
            <el-input-number v-model="formData.resumeId" placeholder="请输入简历ID" />
          </el-form-item>
          <el-form-item label="保存的职位" prop="savedJobs">
            <el-input v-model="formData.savedJobs" placeholder="请输入保存的职位ID列表" />
          </el-form-item>
          <el-form-item label="申请的职位" prop="appliedJobs">
            <el-input v-model="formData.appliedJobs" placeholder="请输入申请的职位ID列表" />
          </el-form-item>
        </el-tab-pane>
      </el-tabs>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="submitForm">确 定</el-button>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import * as JobSeekerApi from '@/api/recruit/job-seeker'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'

defineOptions({ name: 'RecruitJobSeekerForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗
const dialogVisible = ref(false) // 弹窗是否显示
const dialogTitle = ref('') // 弹窗标题
const formLoading = ref(false) // 表单的加载中
const formRef = ref() // 表单 Ref
const formData = ref({
  id: undefined,
  nickname: '',
  email: '',
  name: '',
  sex: 1,
  birthday: '',
  avatar: '',
  status: 1,
  mobile: '',
  password: '',
  resumeId: undefined,
  savedJobs: '',
  appliedJobs: ''
})
const formRules = reactive({
  nickname: [{ required: true, message: '昵称不能为空', trigger: 'blur' }],
  mobile: [{ required: true, message: '手机号不能为空', trigger: 'blur' }],
  status: [{ required: true, message: '状态不能为空', trigger: 'blur' }]
})

/** 打开弹窗 */
const open = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = type === 'create' ? '新增求职者' : '修改求职者'
  // 如果是修改，设置数据
  if (id) {
    formLoading.value = true
    try {
      formData.value = await JobSeekerApi.getJobSeeker(id)
    } finally {
      formLoading.value = false
    }
  } else {
    formData.value = {
      id: undefined,
      nickname: '',
      email: '',
      name: '',
      sex: 1,
      birthday: '',
      avatar: '',
      status: 1,
      mobile: '',
      password: '',
      resumeId: undefined,
      savedJobs: '',
      appliedJobs: ''
    }
  }
}
defineExpose({ open }) // 提供 open 方法

/** 提交表单 */
const emit = defineEmits(['success'])
const submitForm = async () => {
  // 校验表单
  if (!formRef.value) return
  const valid = await formRef.value.validate()
  if (!valid) return

  // 提交请求
  formLoading.value = true
  try {
    const data = formData.value
    if (data.id) {
      await JobSeekerApi.updateJobSeeker(data)
      message.success(t('common.updateSuccess'))
    } else {
      data.password = '123456' // 默认密码
      await JobSeekerApi.createJobSeeker(data)
      message.success(t('common.createSuccess'))
    }
    dialogVisible.value = false
    // 发送操作成功的事件
    emit('success')
  } finally {
    formLoading.value = false
  }
}
</script>
