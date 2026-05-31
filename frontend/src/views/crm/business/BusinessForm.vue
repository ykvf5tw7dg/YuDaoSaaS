<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible" width="1280">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="120px"
      v-loading="formLoading"
    >
      <el-row>
        <el-col :span="8">
          <el-form-item label="商机名称" prop="name">
            <el-input v-model="formData.name" placeholder="请输入商机名称" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="负责人" prop="ownerUserId">
            <el-select
              v-model="formData.ownerUserId"
              :disabled="formType !== 'create'"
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
        <el-col :span="8">
          <el-form-item label="客户名称" prop="customerId">
            <el-select
              :disabled="formData.customerDefault"
              v-model="formData.customerId"
              placeholder="请选择客户"
              class="w-1/1"
            >
              <el-option
                v-for="item in customerList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="8">
          <el-form-item label="商机状态组" prop="statusTypeId">
            <el-select
              v-model="formData.statusTypeId"
              placeholder="请选择商机状态组"
              clearable
              class="w-1/1"
              :disabled="formType !== 'create'"
            >
              <el-option
                v-for="item in statusTypeList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="预计成交日期" prop="dealTime">
            <el-date-picker
              v-model="formData.dealTime"
              type="date"
              value-format="x"
              placeholder="选择预计成交日期"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="服务类型" prop="serviceType">
            <el-select
              v-model="formData.serviceType"
              placeholder="请选择服务类型"
              class="w-1/1"
            >
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CRM_SERVICE_TYPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="8">
          <el-form-item label="备注" prop="remark">
            <el-input type="textarea" v-model="formData.remark" placeholder="请输入备注" />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 服务类型=1 招聘服务 -->
      <el-row v-if="formData.serviceType === 1">
        <el-col :span="8">
          <el-form-item label="职位名称" prop="positionName">
            <el-input v-model="formData.positionName" placeholder="请输入职位名称" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="职位类型" prop="positionType">
            <el-select
              v-model="formData.positionType"
              placeholder="请选择职位类型"
              class="w-1/1"
            >
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CRM_POSITION_TYPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="薪资范围" prop="salaryRange">
            <el-input v-model="formData.salaryRange" placeholder="请输入薪资范围" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row v-if="formData.serviceType === 1">
        <el-col :span="8">
          <el-form-item label="招聘人数" prop="hiringCount">
            <el-input-number
              v-model="formData.hiringCount"
              placeholder="请输入招聘人数"
              :min="1"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="紧急程度" prop="urgencyLevel">
            <el-select
              v-model="formData.urgencyLevel"
              placeholder="请选择紧急程度"
              class="w-1/1"
            >
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CRM_URGENCY_LEVEL)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="招聘要求" prop="requirement">
            <el-input type="textarea" v-model="formData.requirement" placeholder="请输入招聘要求" />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 服务类型=2 HR驻场 -->
      <el-row v-if="formData.serviceType === 2">
        <el-col :span="8">
          <el-form-item label="驻场人员数量" prop="onsiteStaffCount">
            <el-input-number
              v-model="formData.onsiteStaffCount"
              placeholder="请输入驻场人员数量"
              :min="1"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="驻场职位" prop="onsitePosition">
            <el-input v-model="formData.onsitePosition" placeholder="请输入驻场职位" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="驻场要求" prop="onsiteRequirement">
            <el-input type="textarea" v-model="formData.onsiteRequirement" placeholder="请输入驻场要求" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row v-if="formData.serviceType === 2">
        <el-col :span="8">
          <el-form-item label="服务开始日期" prop="serviceStartDate">
            <el-date-picker
              v-model="formData.serviceStartDate"
              type="date"
              value-format="x"
              placeholder="选择服务开始日期"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="服务结束日期" prop="serviceEndDate">
            <el-date-picker
              v-model="formData.serviceEndDate"
              type="date"
              value-format="x"
              placeholder="选择服务结束日期"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 服务类型=3 协助运营 -->
      <el-row v-if="formData.serviceType === 3">
        <el-col :span="8">
          <el-form-item label="服务内容" prop="serviceContent">
            <el-input type="textarea" v-model="formData.serviceContent" placeholder="请输入服务内容" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="交付物" prop="deliverables">
            <el-input type="textarea" v-model="formData.deliverables" placeholder="请输入交付物" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row v-if="formData.serviceType === 3">
        <el-col :span="8">
          <el-form-item label="服务开始日期" prop="serviceStartDate">
            <el-date-picker
              v-model="formData.serviceStartDate"
              type="date"
              value-format="x"
              placeholder="选择服务开始日期"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="服务结束日期" prop="serviceEndDate">
            <el-date-picker
              v-model="formData.serviceEndDate"
              type="date"
              value-format="x"
              placeholder="选择服务结束日期"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 服务类型=4 人力外包 -->
      <el-row v-if="formData.serviceType === 4">
        <el-col :span="8">
          <el-form-item label="外包人数" prop="outsourceCount">
            <el-input-number
              v-model="formData.outsourceCount"
              placeholder="请输入外包人数"
              :min="1"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="外包职位类型" prop="outsourcePositionType">
            <el-input v-model="formData.outsourcePositionType" placeholder="请输入外包职位类型" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row v-if="formData.serviceType === 4">
        <el-col :span="8">
          <el-form-item label="服务开始日期" prop="serviceStartDate">
            <el-date-picker
              v-model="formData.serviceStartDate"
              type="date"
              value-format="x"
              placeholder="选择服务开始日期"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="服务结束日期" prop="serviceEndDate">
            <el-date-picker
              v-model="formData.serviceEndDate"
              type="date"
              value-format="x"
              placeholder="选择服务结束日期"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 通用字段 -->
      <el-row>
        <el-col :span="24">
          <el-form-item label="新闻/动态" prop="news">
            <el-input type="textarea" v-model="formData.news" placeholder="请输入新闻/动态" :rows="3" />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 子表的表单 -->
      <ContentWrap>
        <el-tabs v-model="subTabsName" class="-mt-15px -mb-10px">
          <el-tab-pane label="产品清单" name="product">
            <BusinessProductForm
              ref="productFormRef"
              :products="formData.products"
              :disabled="disabled"
            />
          </el-tab-pane>
        </el-tabs>
      </ContentWrap>
      <el-row>
        <el-col :span="8">
          <el-form-item label="产品总金额" prop="totalProductPrice">
            <el-input
              disabled
              v-model="formData.totalProductPrice"
              :formatter="erpPriceTableColumnFormatter"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="整单折扣（%）" prop="discountPercent">
            <el-input-number
              v-model="formData.discountPercent"
              placeholder="请输入整单折扣"
              controls-position="right"
              :min="0"
              :precision="2"
              class="!w-1/1"
            />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="折扣后金额" prop="price">
            <el-input
              disabled
              v-model="formData.totalPrice"
              placeholder="请输入商机金额"
              :formatter="erpPriceTableColumnFormatter"
            />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <template #footer>
      <el-button @click="submitForm" type="primary" :disabled="formLoading">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script setup lang="ts">
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import * as BusinessApi from '@/api/crm/business'
import * as BusinessStatusApi from '@/api/crm/business/status'
import * as CustomerApi from '@/api/crm/customer'
import * as UserApi from '@/api/system/user'
import { useUserStore } from '@/store/modules/user'
import BusinessProductForm from './components/BusinessProductForm.vue'
import { erpPriceMultiply, erpPriceTableColumnFormatter } from '@/utils'

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  name: undefined,
  customerId: undefined,
  ownerUserId: undefined,
  statusTypeId: undefined,
  dealTime: undefined,
  discountPercent: 0,
  totalProductPrice: undefined,
  totalPrice: undefined,
  remark: undefined,
  products: [],
  contactId: undefined,
  customerDefault: false,
  // 服务类型
  serviceType: undefined,
  // 招聘服务字段 (serviceType=1)
  positionName: undefined,
  positionType: undefined,
  salaryRange: undefined,
  hiringCount: undefined,
  urgencyLevel: undefined,
  requirement: undefined,
  // HR驻场字段 (serviceType=2)
  onsiteStaffCount: undefined,
  onsitePosition: undefined,
  onsiteRequirement: undefined,
  serviceStartDate: undefined,
  serviceEndDate: undefined,
  // 协助运营字段 (serviceType=3)
  serviceContent: undefined,
  deliverables: undefined,
  // 人力外包字段 (serviceType=4)
  outsourceCount: undefined,
  outsourcePositionType: undefined,
  // 通用字段
  news: undefined
})
const formRules = reactive({
  name: [{ required: true, message: '商机名称不能为空', trigger: 'blur' }],
  customerId: [{ required: true, message: '客户不能为空', trigger: 'blur' }],
  ownerUserId: [{ required: true, message: '负责人不能为空', trigger: 'blur' }],
  statusTypeId: [{ required: true, message: '商机状态组不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref
const userOptions = ref<UserApi.UserVO[]>([]) // 用户列表
const statusTypeList = ref([]) // 商机状态类型列表
const customerList = ref([]) // 客户列表的数据

/** 子表的表单 */
const subTabsName = ref('product')
const productFormRef = ref()

/** 计算 discountPrice、totalPrice 价格 */
watch(
  () => formData.value,
  (val) => {
    if (!val) {
      return
    }
    const totalProductPrice = val.products.reduce((prev, curr) => prev + curr.totalPrice, 0)
    const discountPrice =
      val.discountPercent != null
        ? erpPriceMultiply(totalProductPrice, val.discountPercent / 100.0)
        : 0
    const totalPrice = totalProductPrice - discountPrice
    // 赋值
    formData.value.totalProductPrice = totalProductPrice
    formData.value.totalPrice = totalPrice
  },
  { deep: true }
)

/** 打开弹窗 */
const open = async (type: string, id?: number, customerId?: number, contactId?: number) => {
  dialogVisible.value = true
  dialogTitle.value = t('action.' + type)
  formType.value = type
  resetForm()
  // 修改时，设置数据
  if (id) {
    formLoading.value = true
    try {
      formData.value = await BusinessApi.getBusiness(id)
    } finally {
      formLoading.value = false
    }
  } else {
    if (customerId) {
      formData.value.customerId = customerId
      formData.value.customerDefault = true // 默认客户的选择，不允许变
    }
    // 自动关联 contactId 联系人编号
    if (contactId) {
      formData.value.contactId = contactId
    }
  }
  // 获得客户列表
  customerList.value = await CustomerApi.getCustomerSimpleList()
  // 加载商机状态类型列表
  statusTypeList.value = await BusinessStatusApi.getBusinessStatusTypeSimpleList()
  // 获得用户列表
  userOptions.value = await UserApi.getSimpleUserList()
  // 默认新建时选中自己
  if (formType.value === 'create') {
    formData.value.ownerUserId = useUserStore().getUser.id
  }
}
defineExpose({ open }) // 提供 open 方法，用于打开弹窗

/** 提交表单 */
const emit = defineEmits(['success']) // 定义 success 事件，用于操作成功后的回调
const submitForm = async () => {
  // 校验表单
  if (!formRef) return
  const valid = await formRef.value.validate()
  if (!valid) return
  await productFormRef.value.validate()
  // 提交请求
  formLoading.value = true
  try {
    const data = formData.value as unknown as BusinessApi.BusinessVO
    if (formType.value === 'create') {
      await BusinessApi.createBusiness(data)
      message.success(t('common.createSuccess'))
    } else {
      await BusinessApi.updateBusiness(data)
      message.success(t('common.updateSuccess'))
    }
    dialogVisible.value = false
    // 发送操作成功的事件
    emit('success')
  } finally {
    formLoading.value = false
  }
}

/** 重置表单 */
const resetForm = () => {
  formData.value = {
    id: undefined,
    name: undefined,
    customerId: undefined,
    ownerUserId: undefined,
    statusTypeId: undefined,
    dealTime: undefined,
    discountPercent: 0,
    totalProductPrice: undefined,
    totalPrice: undefined,
    remark: undefined,
    products: [],
    contactId: undefined,
    customerDefault: false,
    // 服务类型
    serviceType: undefined,
    // 招聘服务字段 (serviceType=1)
    positionName: undefined,
    positionType: undefined,
    salaryRange: undefined,
    hiringCount: undefined,
    urgencyLevel: undefined,
    requirement: undefined,
    // HR驻场字段 (serviceType=2)
    onsiteStaffCount: undefined,
    onsitePosition: undefined,
    onsiteRequirement: undefined,
    serviceStartDate: undefined,
    serviceEndDate: undefined,
    // 协助运营字段 (serviceType=3)
    serviceContent: undefined,
    deliverables: undefined,
    // 人力外包字段 (serviceType=4)
    outsourceCount: undefined,
    outsourcePositionType: undefined,
    // 通用字段
    news: undefined
  }
  formRef.value?.resetFields()
}
</script>