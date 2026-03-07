<template>
  <el-form
    label-position="right"
    label-width="auto"
    size="default"
    ref="formRef"
    :rules="rules"
    :model="projectInfo"
  >
    <el-row :gutter="20">
      <el-col :span="14">
        <el-form-item label="项目名称" prop="name">
          <el-input v-model="projectInfo.name" placeholder="请输入项目名称"/>
        </el-form-item>
      </el-col>
      <el-col :span="10">
        <el-form-item label="项目类型" prop="type">
          <el-select v-model="projectInfo.type" placeholder="请选择项目类型">
            <el-option
              v-for="dict in getIntDictOptions(DICT_TYPE.PMS_PROJECT_TYPE)"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
      </el-col>
    </el-row>
    <el-form-item label="客户名称" prop="customer">
      <el-input v-model="projectInfo.customer"/>
    </el-form-item>
    <el-form-item label="项目内容（简介）" prop="description">
      <el-input type="textarea" v-model="projectInfo.description" rows="3"/>
    </el-form-item>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-form-item label="预计项目金额" prop="estAmount">
          <el-input
            v-model="projectInfo.estAmount"
            :formatter="(value) => `￥ ${value}`.replace(/\B(?=(\d{3})+(?!\d))/g, ',')"
            :parser="(value) => value.replace(/￥\s?|(,*)/g, '')"/>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="预计费用">
          <el-input
            v-model="projectInfo.estFee"
            :formatter="(value) => `￥ ${value}`.replace(/\B(?=(\d{3})+(?!\d))/g, ',')"
            :parser="(value) => value.replace(/￥\s?|(,*)/g, '')"/>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-form-item label="启动时间" prop="estBeginDate">
          <el-date-picker
            v-model="projectInfo.estBeginDate"
            type="date"
            placeholder="预计项目启动时间"
            style="width: 100%"
          />
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="结项时间" prop="estEndDate">
          <el-date-picker
            v-model="projectInfo.estEndDate"
            placeholder="预计结项时间"
            style="width: 100%"
          />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-form-item label="解决方案" prop="leaderId">
          <el-select
            v-model="projectInfo.leaderId"
            class="w-1/1"
            placeholder="请选择该项目的解决方案/产品经理"
          >
            <el-option
              v-for="item in userOptions"
              :key="item.id"
              :label="item.nickname"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="BD/商务" prop="bdId">
          <el-select
            v-model="projectInfo.bdId"
            class="w-1/1"
            placeholder="请选择该项目的BD/商务"
          >
            <el-option
              v-for="item in userOptions"
              :key="item.id"
              :label="item.nickname"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-form-item label="PM/驻场HRD" prop="pmId">
          <el-select
            v-model="projectInfo.pmId"
            class="w-1/1"
            placeholder="请选择该项目的PM/驻场HRD"
          >
            <el-option
              v-for="item in userOptions"
              :key="item.id"
              :label="item.nickname"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="PD/方案" prop="pdId">
          <el-select
            v-model="projectInfo.pdId"
            class="w-1/1"
            placeholder="请选择该项目的PD/方案"
          >
            <el-option
              v-for="item in userOptions"
              :key="item.id"
              :label="item.nickname"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-form-item label="专家支持" prop="expertId">
          <el-select
            v-model="projectInfo.expertId"
            class="w-1/1"
          >
            <el-option
              v-for="item in userOptions"
              :key="item.id"
              :label="item.nickname"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
      </el-col>
    </el-row>
  </el-form>
</template>
<script setup lang="ts">
import * as UserApi from "@/api/system/user"
import {FormInstance, FormRules} from "element-plus"
import {ProjectInfo} from "@/api/pms";
import {DICT_TYPE, getIntDictOptions} from "@/utils/dict";

defineOptions({name: "ProjectBasicInfoForm"})
const userOptions = ref<UserApi.UserVO[]>([]) // 用户列表

const props = defineProps<{ projectInfo: ProjectInfo }>()
const projectInfo = reactive<ProjectInfo>(props.projectInfo)
const formRef = ref<FormInstance>()

onMounted(async () => {
  userOptions.value = await UserApi.getSimpleUserList()
})

const validateAmount = (rule, value, callback) => {
  if (value <= 0) {
    callback(new Error('数值必须大于0'));
  } else {
    callback();
  }
}

//验证起始日期必须小于结束日期
const validateStartDate = (rule, value, callback) => {
  if (projectInfo.estBeginDate && projectInfo.estEndDate && new Date(value) > new Date(projectInfo.estEndDate)) {
    callback(new Error("项目开始日期不能大于结项日期"))
  } else if (value == null || value == "") {
    callback(new Error("请输入项目开始日期"))
  } else {
    callback()
  }
}
const validateEndDate = (rule, value, callback) => {
  if (projectInfo.estEndDate && projectInfo.estEndDate && new Date(value) < new Date(projectInfo.estBeginDate)) {
    callback(new Error("结项日期不能小于项目开始日期"))
  } else {
    callback()
  }
}
const rules = reactive<FormRules<ProjectInfo>>({
  name: [
    {required: true, message: '请输入项目名称', trigger: 'blur'},
    {max: 64, message: '项目名称不要超过64个字', trigger: 'blur'},
  ],
  type: [
    {required: true, message: '请选择一个项目类型', trigger: 'change'},
  ],
  customer: [
    {required: true, message: '请输入客户名称', trigger: 'blur'},
    {max: 64, message: '客户名称不要超过64个字', trigger: 'blur'},
  ],
  estAmount: [
    {type: 'number', required: true, validator: validateAmount}
  ],
  estBeginDate: [
    {required: true, validator: validateStartDate, trigger: 'change'}
  ],
  estEndDate: [
    {required: true, validator: validateEndDate, trigger: 'change'}
  ],
  leaderId: [
    {required: true, message: '请选择一个该项目的解决方案', trigger: 'change'},
  ],
  bdId: [
    {required: true, message: '请选择一个该项目的BD', trigger: 'change',},
  ],
  pmId: [
    {required: true, message: '请选择一个该项目的PM', trigger: 'change',},
  ],
  pdId: [
    {required: true, message: '请选择一个该项目的PD', trigger: 'change',},
  ],
  expertId: [
    {required: true, message: '请选择一个该项目的专家支持', trigger: 'change',},
  ],
  description: [
    {required: true, message: 'Please input activity form', trigger: 'blur'},
  ],
})

const validate = async () => {
  return formRef.value?.validate();
}

defineExpose({validate, project: projectInfo})
</script>
