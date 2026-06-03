<template>
  <Dialog v-model="dialogVisible" :title="dialogTitle" width="620px" scroll max-height="70vh">
    <el-form
      ref="formRef"
      v-loading="formLoading"
      :model="formData"
      :rules="formRules"
      label-width="100px"
    >
      <el-form-item label="上级组织" prop="parentId">
        <el-tree-select
          v-model="formData.parentId"
          :data="orgTree"
          :props="treeProps"
          check-strictly
          clearable
          placeholder="请选择上级组织"
          popper-class="org-tree-select-popper"
          render-after-expand="false"
          value-key="orgId"
        />
      </el-form-item>
      <el-form-item label="组织编码" prop="orgCode">
        <el-input v-model="formData.orgCode" maxlength="255" placeholder="请输入组织编码" />
      </el-form-item>
      <el-form-item label="组织名称" prop="orgName">
        <el-input v-model="formData.orgName" maxlength="64" placeholder="请输入组织名称" />
      </el-form-item>
      <el-form-item label="组织层级" prop="orgLevel">
        <el-select v-model="formData.orgLevel" placeholder="请选择组织层级" class="!w-220px">
          <el-option
            v-for="item in levelOptions"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="组织类型" prop="orgType">
        <el-select v-model="formData.orgType" placeholder="请选择组织类型" class="!w-220px">
          <el-option
            v-for="item in typeOptions"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="截止日期" prop="endDate">
        <el-date-picker
          v-model="formData.endDate"
          type="datetime"
          value-format="YYYY-MM-DD HH:mm:ss"
          placeholder="请选择截止日期"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="状态" prop="orgStatus">
        <el-select v-model="formData.orgStatus" clearable placeholder="请选择状态" class="!w-220px">
          <el-option
            v-for="dict in getIntDictOptions(DICT_TYPE.COMMON_STATUS)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button type="primary" @click="submitForm">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>

<script lang="ts" setup>
import { FormRules } from 'element-plus'
import { CommonStatusEnum } from '@/utils/constants'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import { handleTree } from '@/utils/tree'
import * as OrgApi from '@/api/system/org'

defineOptions({ name: 'OrgForm' })

type TreeNode = OrgApi.OrgVO & { children?: TreeNode[] }

const treeProps = {
  value: 'orgId',
  label: 'orgName',
  children: 'children'
}

const levelOptions = [
  { label: '集团', value: 1 },
  { label: '工厂/分公司', value: 2 },
  { label: '车间', value: 3 },
  { label: '产线/班组', value: 4 }
]

const typeOptions = [
  { label: '行政/职能部门', value: 1 },
  { label: '生产产线', value: 2 },
  { label: '仓库', value: 3 }
]

const { t } = useI18n()
const message = useMessage()

const dialogVisible = ref(false)
const dialogTitle = ref('')
const formLoading = ref(false)
const formType = ref('')
const formRef = ref()
const orgTree = ref<TreeNode[]>([])
const formData = ref<OrgApi.OrgVO>({
  orgId: undefined,
  orgCode: '',
  orgName: '',
  parentId: 0,
  parentCode: '',
  orgLevel: 1,
  orgType: 1,
  orgStatus: CommonStatusEnum.ENABLE,
  endDate: null
})

const formRules = reactive<FormRules>({
  parentId: [{ required: true, message: '上级组织不能为空', trigger: 'blur' }],
  orgName: [{ required: true, message: '组织名称不能为空', trigger: 'blur' }],
  orgLevel: [{ required: true, message: '组织层级不能为空', trigger: 'change' }],
  orgType: [{ required: true, message: '组织类型不能为空', trigger: 'change' }],
  orgStatus: [{ required: true, message: '组织状态不能为空', trigger: 'change' }]
})

const resetForm = () => {
  formData.value = {
    orgId: undefined,
    orgCode: '',
    orgName: '',
    parentId: 0,
    parentCode: '',
    orgLevel: 1,
    orgType: 1,
    orgStatus: CommonStatusEnum.ENABLE,
    endDate: null
  }
  formRef.value?.resetFields()
}

const getTree = async () => {
  const data = await OrgApi.getSimpleOrgList()
  const rootNode: TreeNode = {
    orgId: 0,
    orgCode: 'ROOT',
    orgName: '顶级组织',
    parentId: -1,
    orgLevel: 0,
    orgType: 1,
    orgStatus: CommonStatusEnum.ENABLE,
    children: handleTree(data as unknown as Tree[], 'orgId', 'parentId', 'children') as TreeNode[]
  }
  orgTree.value = [rootNode]
}

const open = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = t('action.' + type)
  formType.value = type
  resetForm()
  if (id) {
    formLoading.value = true
    try {
      formData.value = await OrgApi.getOrg(id)
    } finally {
      formLoading.value = false
    }
  }
  await getTree()
}

defineExpose({ open })

const emit = defineEmits(['success'])

const submitForm = async () => {
  const valid = await formRef.value?.validate()
  if (!valid) return
  formLoading.value = true
  try {
    const data = { ...formData.value }
    if (data.parentId === 0) {
      data.parentCode = ''
    }
    if (formType.value === 'create') {
      await OrgApi.createOrg(data)
      message.success(t('common.createSuccess'))
    } else {
      await OrgApi.updateOrg(data)
      message.success(t('common.updateSuccess'))
    }
    dialogVisible.value = false
    emit('success')
  } finally {
    formLoading.value = false
  }
}
</script>

<style scoped>
:deep(.org-tree-select-popper .el-scrollbar) {
  max-height: 320px;
}
</style>
