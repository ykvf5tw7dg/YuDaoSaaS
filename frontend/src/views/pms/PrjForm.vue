<template>
  <ContentWrap>
    <el-row :gutter="20" justify="center">
      <h2>项目立项申请</h2>
    </el-row>
    <ProjectBasicInfoForm :projectInfo="projectInfo" ref="projectBasicInfo"/>
    <el-form>
      <el-row justify="center">
        <el-form-item>
          <el-button type="primary" @click="submitForm()"> 确 定</el-button>
          <el-button type="primary" @click="resetForm()"> 重 置</el-button>
        </el-form-item>
      </el-row>
    </el-form>
  </ContentWrap>
</template>
<script setup lang="ts">
import {reactive} from 'vue'

const {t} = useI18n() // 国际化
import {createProject, ProjectInfo} from "@/api/pms"
import ProjectBasicInfoForm from './PrjBasicInfoForm.vue'

const message = useMessage() // 消息弹窗

let projectInfo = reactive({} as ProjectInfo)
const projectBasicInfo = ref()
console.log(projectInfo)
const submitForm = async () => {
  try {
    const isValid = await projectBasicInfo.value.validate();
    if (isValid) {
      const xx = await createProject(projectBasicInfo.value.project)
      console.log(xx)
      message.success(t('common.createSuccess'))
    } else {
      console.log(isValid)
    }
  } catch (err) {
    console.log(err)
  }
}

const resetForm = () => {
}
</script>
