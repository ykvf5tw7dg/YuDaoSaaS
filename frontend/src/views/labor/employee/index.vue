<template>
  <el-row :gutter="24">
    <el-col :span="24" :xs="24">
      <!-- 搜索 -->
      <ContentWrap>
        <el-form
          class="-mb-15px"
          :model="queryParams"
          ref="queryFormRef"
          :inline="true"
          label-width="68px"
        >
          <el-form-item label="员工姓名" prop="username">
            <el-input
              v-model="queryParams.username"
              placeholder="请输入员工姓名"
              clearable
              @keyup.enter="handleQuery"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="手机号码" prop="mobile">
            <el-input
              v-model="queryParams.mobile"
              placeholder="请输入手机号码"
              clearable
              @keyup.enter="handleQuery"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item label="派遣状态" prop="status">
            <el-select
              v-model="queryParams.status"
              placeholder="派遣状态"
              clearable
              class="!w-240px"
            >
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.COMMON_STATUS)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="入职时间" prop="hireDate">
            <el-date-picker
              v-model="queryParams.hireDate"
              value-format="YYYY-MM-DD HH:mm:ss"
              type="datetimerange"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              class="!w-240px"
            />
          </el-form-item>
          <el-form-item>
            <el-button @click="handleQuery"><Icon icon="ep:search" />搜索</el-button>
            <el-button @click="resetQuery"><Icon icon="ep:refresh" />重置</el-button>
            <el-button
              type="primary"
              plain
              @click="openForm('create')"
              v-hasPermi="['labor:employee:create']"
            >
              <Icon icon="ep:plus" /> 新增
            </el-button>
            <el-button
              type="warning"
              plain
              @click="handleImport"
              v-hasPermi="['labor:employee:import']"
            >
              <Icon icon="ep:upload" /> 导入
            </el-button>
            <el-button
              type="success"
              plain
              @click="handleExport"
              :loading="exportLoading"
              v-hasPermi="['labor:employee:export']"
            >
              <Icon icon="ep:download" />导出
            </el-button>
          </el-form-item>
        </el-form>
      </ContentWrap>
      <ContentWrap>
        <el-table v-loading="loading" :data="list">
          <el-table-column label="员工编号" align="center" key="id" prop="employeeId" />
          <el-table-column label="员工姓名" align="center" prop="username" :show-overflow-tooltip="true" />
          <el-table-column label="派遣单位" align="center" prop="dispatchCompany" width="200" :show-overflow-tooltip="true" />
          <el-table-column label="用工单位" align="center" key="clientCompany" prop="clientCompany" width="200" :show-overflow-tooltip="true" />
          <el-table-column label="派遣岗位" align="center" prop="dispatchPosition" width="140" />
          <el-table-column label="身份证号码" align="center" prop="idNumber" width="200" />
          <el-table-column label="入职时间" align="center" prop="hireDate" :formatter="dateFormatter2" width="120" />
          <el-table-column label="派遣期限" align="center" prop="dispatchMonths" width="120" />
          <el-table-column label="试用期" align="center" prop="probationMonths" width="120" />
          <el-table-column label="学历" align="center" width="120">
            <template #default="scope">
              {{ formatEducation(scope.row.educationBackground) }}
            </template>
          </el-table-column>
          <el-table-column label="专业" align="center" prop="major" width="150" />
          <el-table-column label="毕业年限" align="center" prop="yearOfGraduation" :formatter="dateFormatter2" width="120" />
          <el-table-column label="前任雇主" align="center" prop="previousEmployer" width="120" />
          <el-table-column label="联系电话" align="center" prop="mobile" width="120" />
          <el-table-column label="紧急联系人" align="center" prop="emergencyContact" width="120" />
          <el-table-column label="银行卡号" align="center" prop="bankCardNumber" width="120" />
          <el-table-column label="操作" align="center" width="160">
            <template #default="scope">
              <div class="flex items-center justify-center">
                <el-button
                  type="primary"
                  link
                  @click="openForm('update', scope.row.id)"
                  v-hasPermi="['labor:employee:update']"
                >
                  <Icon icon="ep:edit" />修改
                </el-button>
                <el-dropdown
                  @command="(command) => handleCommand(command, scope.row)"
                  v-hasPermi="['labor:employee:delete']"
                >
                  <el-button type="primary" link><Icon icon="ep:d-arrow-right" /> 更多</el-button>
                  <template #dropdown>
                    <el-dropdown-menu>
                      <el-dropdown-item
                        command="handleDelete"
                        v-if="checkPermi(['system:user:delete'])"
                      >
                        <Icon icon="ep:delete" />删除
                      </el-dropdown-item>
                      <!-- 移除重置密码和分配角色菜单项 -->
                    </el-dropdown-menu>
                  </template>
                </el-dropdown>
              </div>
            </template>
          </el-table-column>
        </el-table>
        <Pagination
          :total="total"
          v-model:page="queryParams.pageNo"
          v-model:limit="queryParams.pageSize"
          @pagination="getList"
        />
      </ContentWrap>
    </el-col>
  </el-row>

  <!-- 添加或修改用户对话框 -->
  <EmployeeForm ref="formRef" @success="getList" />
  <!-- 员工导入对话框 -->
  <EmployeeImportForm ref="importFormRef" @success="getList" />
</template>
<script lang="ts" setup>
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import { checkPermi } from '@/utils/permission'
import download from '@/utils/download'
import { dateFormatter2 } from '@/utils/formatTime'
import * as EmployeeApi from '@/api/labor/employee'
import EmployeeForm from './EmployeeForm.vue'
import EmployeeImportForm from './EmployeeImportForm.vue'
import { reactive, ref } from 'vue'
import { useI18n } from 'vue-i18n'
import { getDictLabel } from '@/utils/dict'

defineOptions({ name: 'LaborEmployee' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref<EmployeeApi.EmployeeVO[]>([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  username: undefined,
  mobile: undefined,
  status: undefined,
  hireDate: []
})
const queryFormRef = ref() // 搜索的表单

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await EmployeeApi.getEmployeePage(queryParams)
    list.value = data.list || data
    total.value = data.total || data.length
  } finally {
    loading.value = false
  }
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields()
  handleQuery()
}


/** 添加/修改操作 */
const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

/** 用户导入 */
const importFormRef = ref()
const handleImport = () => {
  importFormRef.value.open()
}


/** 导出按钮操作 */
const exportLoading = ref(false)
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const { data } = await EmployeeApi.exportEmployee(queryParams)
    download.excel(data, '员工数据.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

/** 操作分发 */
const handleCommand = (command: string, row: EmployeeApi.EmployeeVO) => {
  switch (command) {
    case 'handleDelete':
      handleDelete(row.id)
      break
    case 'handleResetPwd':
      handleResetPwd(row)
      break
    case 'handleRole':
      handleRole(row)
      break
    default:
      break
  }
}

/** 删除按钮操作 */
const handleDelete = async (id: string) => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    // 发起删除
    await EmployeeApi.deleteEmployee(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 重置密码 */
// 劳务员工不需要重置密码功能
const handleResetPwd = async () => {
  message.warning('劳务员工不支持重置密码功能')
}

// 劳务员工不需要分配角色功能
const handleRole = () => {
  message.warning('劳务员工不支持分配角色功能')
}

/** 格式化学历显示 */
const formatEducation = (education: string) => {
  if (!education) return ''
  const [type, level] = education.split(',')
  const typeLabel = getDictLabel('education_background_type', type)
  const levelLabel = getDictLabel('education_level', level)
  return `${typeLabel}${levelLabel}`
}

/** 初始化 */
onMounted(() => {
  getList()
})
</script>
