<template>

  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      ref="queryFormRef"
      :inline="true"
      :model="queryParams"
      class="-mb-15px"
      label-width="68px"
    >
      <el-form-item label="员工姓名" prop="name">
        <el-input
          v-model="queryParams.name"
          class="!w-240px"
          clearable
          placeholder="请输入员工姓名"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="离职时间" prop="createTime">
        <el-date-picker
          v-model="queryParams.createTime"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-240px"
          end-placeholder="结束日期"
          start-placeholder="开始日期"
          type="daterange"
          value-format="YYYY-MM-DD HH:mm:ss"
        />
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery">
          <Icon class="mr-5px" icon="ep:search" />
          搜索
        </el-button>
        <el-button @click="resetQuery">
          <Icon class="mr-5px" icon="ep:refresh" />
          重置
        </el-button>
        <el-button
          v-hasPermi="['system:role:export']"
          :loading="exportLoading"
          plain
          type="success"
          @click="handleExport"
        >
          <Icon class="mr-5px" icon="ep:download" />
          导出
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list">
      <el-table-column align="center" label="员工编号" prop="id" width="120"/>
      <el-table-column label="身份证号码" align="center" prop="idNumber" width="200" />
      <el-table-column label="入职时间" align="center" prop="entryDate" :formatter="dateFormatter2" width="120" />
      <el-table-column label="派遣期限" align="center" prop="dispatchPeriod" width="120" />
      <el-table-column label="试用期" align="center" prop="probationPeriod" width="120" />
      <el-table-column label="学历" align="center" prop="education" width="120" />
      <el-table-column label="专业" align="center" prop="major" width="120" />
      <el-table-column label="毕业年限" align="center" prop="graduationYear" width="120" />
      <el-table-column label="前任雇主" align="center" prop="previousEmployer" width="220" />
      <el-table-column label="联系电话" align="center" prop="phone" width="120" />
      <el-table-column label="紧急联系人" align="center" prop="emergencyContact" width="120" />
      <el-table-column label="离职时间" prop="createTime" width="180" />
    </el-table>
    <!-- 分页 -->
    <Pagination
      v-model:limit="queryParams.pageSize"
      v-model:page="queryParams.pageNo"
      :total="total"
      @pagination="getList"
    />
  </ContentWrap>

  <!-- 表单弹窗：添加/修改 -->
  <RoleForm ref="formRef" @success="getList" />
  <!-- 表单弹窗：菜单权限 -->
  <RoleAssignMenuForm ref="assignMenuFormRef" @success="getList" />
  <!-- 表单弹窗：数据权限 -->
  <RoleDataPermissionForm ref="dataPermissionFormRef" @success="getList" />
</template>
<script lang="ts" setup>
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import {dateFormatter, dateFormatter2} from '@/utils/formatTime'
import download from '@/utils/download'
import * as RoleApi from '@/api/system/role'
import RoleForm from './RoleForm.vue'
import RoleAssignMenuForm from './RoleAssignMenuForm.vue'
import RoleDataPermissionForm from './RoleDataPermissionForm.vue'

defineOptions({ name: 'SystemRole' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  code: '',
  name: '',
  status: undefined,
  createTime: []
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查询角色列表 */
const getList = async () => {
  loading.value = true
  try {
    // const data = await RoleApi.getRolePage(queryParams)
    const data = [
      {
        "id": "EMP2023001",
        "idNumber": "320102199001011234",
        "entryDate": "2023-01-10",
        "dispatchPeriod": "2023-01-10至2025-01-09",
        "probationPeriod": "2023-01-10至2023-04-09",
        "education": "本科",
        "major": "计算机科学与技术",
        "graduationYear": "2022",
        "previousEmployer": "ABC科技有限公司",
        "phone": "13800138001",
        "emergencyContact": "张伟（父亲） 13900139001",
        "createTime":"2025-01-10"
      },
      {
        "id": "EMP2023002",
        "idNumber": "320103199102022345",
        "entryDate": "2023-02-15",
        "dispatchPeriod": "2023-02-15至2025-02-14",
        "probationPeriod": "2023-02-15至2023-05-14",
        "education": "硕士",
        "major": "工商管理",
        "graduationYear": "2021",
        "previousEmployer": "XYZ集团",
        "phone": "13800138002",
        "emergencyContact": "李娜（配偶） 13900139002",
        "createTime":"2025-03-10"
      },
      {
        "id": "EMP2023003",
        "idNumber": "320104199203033456",
        "entryDate": "2023-03-20",
        "dispatchPeriod": "2023-03-20至2025-03-19",
        "probationPeriod": "2023-03-20至2023-06-19",
        "education": "大专",
        "major": "机电一体化",
        "graduationYear": "2020",
        "previousEmployer": "DEF制造有限公司",
        "phone": "13800138003",
        "emergencyContact": "王芳（母亲） 13900139003",
        "createTime":"2025-04-10"
      },
      {
        "id": "EMP2023004",
        "idNumber": "320105199304044567",
        "entryDate": "2023-04-25",
        "dispatchPeriod": "2023-04-25至2025-04-24",
        "probationPeriod": "2023-04-25至2023-07-24",
        "education": "本科",
        "major": "市场营销",
        "graduationYear": "2019",
        "previousEmployer": "GHI贸易有限公司",
        "phone": "13800138004",
        "emergencyContact": "赵强（配偶） 13900139004",
        "createTime":"2025-05-10"
      },
      {
        "id": "EMP2023005",
        "idNumber": "320106199405055678",
        "entryDate": "2023-05-30",
        "dispatchPeriod": "2023-05-30至2025-05-29",
        "probationPeriod": "2023-05-30至2023-08-29",
        "education": "博士",
        "major": "生物工程",
        "graduationYear": "2022",
        "previousEmployer": "JKL研究院",
        "phone": "13800138005",
        "emergencyContact": "孙明（父亲） 13900139005",
        "createTime":"2025-06-10"
      }
    ]
    list.value = data;
    total.value = data.length;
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
  queryFormRef.value.resetFields()
  handleQuery()
}

/** 添加/修改操作 */
const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

/** 数据权限操作 */
const dataPermissionFormRef = ref()
const openDataPermissionForm = async (row: RoleApi.RoleVO) => {
  dataPermissionFormRef.value.open(row)
}

/** 菜单权限操作 */
const assignMenuFormRef = ref()
const openAssignMenuForm = async (row: RoleApi.RoleVO) => {
  assignMenuFormRef.value.open(row)
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    // 发起删除
    await RoleApi.deleteRole(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await RoleApi.exportRole(queryParams)
    download.excel(data, '角色列表.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
