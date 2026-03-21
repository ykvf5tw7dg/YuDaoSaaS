<template>
  <el-dialog
    :model-value="visible"
    :title="title"
    width="1400px"
    :before-close="handleBeforeClose"
    @update:model-value="handleDialogVisibleChange"
    @close="handleClose"
  >
    <!-- Tab切换 -->
    <el-tabs v-model="activeTab" class="form-tabs">
      <!-- Tab 1: 基本信息 -->
      <el-tab-pane label="基本信息" name="basic">
        <el-form
          ref="basicFormRef"
          :model="formData"
          :rules="rules"
          label-width="120px"
          v-loading="loading"
          class="tab-form"
        >
          <el-form-item label="公司名称" prop="companyName">
            <el-input v-model="formData.companyName" placeholder="请输入公司名称"/>
          </el-form-item>

          <el-form-item label="成立时间" prop="establishedDate">
            <el-date-picker
              v-model="formData.establishedDate"
              type="date"
              placeholder="选择成立日期"
              value-format="YYYY-MM-DD"
              style="width: 100%;"
            />
          </el-form-item>
          
          <el-form-item label="所属行业" prop="industry">
            <el-select v-model="formData.industry" placeholder="请选择所属行业" style="width: 100%;">
              <el-option label="新材料" value="新材料"/>
              <el-option label="新能源" value="新能源"/>
              <el-option label="半导体" value="半导体"/>
              <el-option label="智能制造" value="智能制造"/>
              <el-option label="生物科技" value="生物科技"/>
              <el-option label="AI应用与大模型" value="AI应用与大模型"/>
              <el-option label="AI硬件与机器人" value="AI硬件与机器人"/>
              <el-option label="互联网与电商" value="互联网与电商"/>
              <el-option label="科技服务" value="科技服务"/>
              <el-option label="其他" value="其他"/>
            </el-select>
          </el-form-item>
          
          <el-form-item label="公司规模" prop="companySize">
            <el-select v-model="formData.companySize" placeholder="请选择公司规模" style="width: 100%;">
              <el-option label="1-50人" value="1-50"/>
              <el-option label="50-100人" value="50-100"/>
              <el-option label="100-500人" value="100-500"/>
              <el-option label="500-1000人" value="500-1000"/>
              <el-option label="1000人以上" value="1000+"/>
            </el-select>
          </el-form-item>

          <el-form-item label="公司所在地" prop="tempAreaId">
            <el-cascader 
              v-model="formData.tempAreaId" 
              :options="areaList" 
              :props="defaultProps" 
              placeholder="请选择省/市/区"
              style="width: 100%;"
              @change="handleAreaChange"
            />
          </el-form-item>

          <el-form-item label="详细地址" prop="address">
            <el-input v-model="formData.address" placeholder="请输入详细地址（街道、门牌号等）"/>
          </el-form-item>

          <el-form-item label="简历邮箱" prop="resumeEmail">
            <el-input v-model="formData.resumeEmail" placeholder="请输入简历接收邮箱"/>
          </el-form-item>

          <el-form-item label="联系方式" prop="contactInfo">
            <el-input v-model="formData.contactInfo" placeholder="请输入联系方式"/>
          </el-form-item>
        </el-form>
      </el-tab-pane>

      <!-- Tab 2: 详细描述 -->
      <el-tab-pane label="详细描述" name="details">
        <el-form
          ref="detailsFormRef"
          :model="formData"
          label-width="120px"
          v-loading="loading"
          class="tab-form"
        >
          <el-form-item label="公司简介" prop="companyIntro">
            <el-input
              v-model="formData.companyIntro"
              type="textarea"
              :rows="3"
              placeholder="请输入公司简介"
            />
          </el-form-item>

          <el-form-item label="公司产品" prop="companyProducts">
            <el-input
              v-model="formData.companyProducts"
              type="textarea"
              :rows="3"
              placeholder="请输入公司主要产品或服务"
            />
          </el-form-item>
          
          <el-form-item label="核心优势" prop="coreAdvantages">
            <el-input
              v-model="formData.coreAdvantages"
              type="textarea"
              :rows="3"
              placeholder="请输入公司核心优势"
            />
          </el-form-item>
          
          <el-form-item label="创始团队背景" prop="foundingTeamBackground">
            <el-input
              v-model="formData.foundingTeamBackground"
              type="textarea"
              :rows="3"
              placeholder="请输入创始团队背景信息"
            />
          </el-form-item>
          
          <el-form-item label="工作氛围/团队价值观" prop="workAtmosphere">
            <el-input
              v-model="formData.workAtmosphere"
              type="textarea"
              :rows="3"
              placeholder="请输入工作氛围和团队价值观"
            />
          </el-form-item>

          <el-form-item label="其他说明" prop="otherNotes">
            <el-input
              v-model="formData.otherNotes"
              type="textarea"
              :rows="3"
              placeholder="请输入其他需要说明的信息"
            />
          </el-form-item>
        </el-form>
      </el-tab-pane>

      <!-- Tab 3: 成员管理（仅编辑模式显示） -->
      <el-tab-pane v-if="isEdit && companyId" label="成员管理" name="members">
        <MemberManager :company-id="companyId" />
      </el-tab-pane>
    </el-tabs>
    
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="importExcel">
          <el-icon><Upload /></el-icon>
          从Excel导入
        </el-button>
        <div class="footer-right">
          <el-button @click="handleCancel">取消</el-button>
          <el-button type="primary" @click="handleSubmit" :loading="submitting">
            保存
          </el-button>
        </div>
      </span>
    </template>
  </el-dialog>
</template>

<script lang="ts">
import { defineComponent, reactive, ref, watch, nextTick, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Upload } from '@element-plus/icons-vue'
import { createCompany, updateCompany, getCompany } from '@/api/recruit/company'
import type { CompanyVO } from '@/api/recruit/company/types'
import * as XLSX from 'xlsx'
import { getAreaTree } from '@/api/system/area'
import { defaultProps, treeToString } from '@/utils/tree'
import MemberManager from './MemberManager.vue'

export default defineComponent({
  name: 'CompanyFormDialog',
  components: {
    Upload,
    MemberManager
  },
  props: {
    visible: {
      type: Boolean,
      required: true
    },
    title: {
      type: String,
      default: '公司信息'
    },
    companyId: {
      type: Number,
      default: undefined
    },
    isEdit: {
      type: Boolean,
      default: false
    }
  },
  emits: ['close', 'success'],
  setup(props, { emit }) {
    const basicFormRef = ref()
    const detailsFormRef = ref()
    const loading = ref(false)
    const submitting = ref(false)
    const hasUnsavedChanges = ref(false)
    const activeTab = ref('basic')
    const areaList = ref([])

    const initFormData = (): CompanyVO & { tempAreaId?: number } => ({
      id: undefined,
      companyName: '',
      establishedDate: '',
      companyIntro: '',
      coreAdvantages: '',
      tempAreaId: undefined,
      address: '',
      resumeEmail: '',
      contactInfo: '',
      industry: '',
      companySize: '',
      companyProducts: '',
      foundingTeamBackground: '',
      workAtmosphere: '',
      otherNotes: ''
    })

    const formData = reactive<CompanyVO & { tempAreaId?: number }>(initFormData())

    const rules = reactive({
      companyName: [{ required: true, message: '请输入公司名称', trigger: 'blur' }],
      establishedDate: [{ required: true, message: '请选择成立时间', trigger: 'change' }],
      industry: [{ required: true, message: '请选择所属行业', trigger: 'change' }],
      companySize: [{ required: true, message: '请选择公司规模', trigger: 'change' }],
      tempAreaId: [{ required: true, message: '请选择公司所在地', trigger: 'change' }],
      address: [{ required: true, message: '请输入详细地址', trigger: 'blur' }],
      resumeEmail: [
        { required: true, message: '请输入简历邮箱', trigger: 'blur' },
        { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
      ],
      contactInfo: [{ required: true, message: '请输入联系方式', trigger: 'blur' }]
    })

    onMounted(async () => {
      areaList.value = await getAreaTree()
    })

    // 是否正在加载数据（用于区分数据加载和用户修改）
    const isLoadingData = ref(false)

    watch(() => props.visible, async (newVal) => {
      if (newVal) {
        hasUnsavedChanges.value = false
        activeTab.value = 'basic'
        isLoadingData.value = true
        
        Object.assign(formData, initFormData())
        
        if (props.isEdit && props.companyId) {
          loading.value = true
          try {
            const response = await getCompany(props.companyId)
            Object.assign(formData, response)
          } catch (error) {
            ElMessage.error('加载公司信息失败')
            emit('close')
          } finally {
            loading.value = false
          }
        }
        
        // 数据加载完成后，重置脏数据标记
        nextTick(() => {
          hasUnsavedChanges.value = false
          isLoadingData.value = false
          if (basicFormRef.value) {
            basicFormRef.value.clearValidate()
          }
          if (detailsFormRef.value) {
            detailsFormRef.value.clearValidate()
          }
        })
      }
    })

    watch(formData, () => {
      // 只有在非数据加载状态时才标记为有未保存的更改
      if (!isLoadingData.value) {
        hasUnsavedChanges.value = true
      }
    }, { deep: true })

    const handleBeforeClose = (done: () => void) => {
      if (hasUnsavedChanges.value) {
        ElMessageBox.confirm(
          '表单有未保存的更改，确定要关闭吗？',
          '确认关闭',
          {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }
        ).then(() => {
          hasUnsavedChanges.value = false
          done()
        }).catch(() => {
        })
      } else {
        done()
      }
    }

    const handleDialogVisibleChange = (value: boolean) => {
      if (!value) {
        if (hasUnsavedChanges.value) {
          ElMessageBox.confirm(
            '表单有未保存的更改，确定要关闭吗？',
            '确认关闭',
            {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            }
          ).then(() => {
            hasUnsavedChanges.value = false
            emit('close')
          }).catch(() => {
          })
        } else {
          emit('close')
        }
      }
    }

    const handleClose = () => {
      emit('close')
    }

    const handleCancel = () => {
      if (hasUnsavedChanges.value) {
        ElMessageBox.confirm(
          '表单有未保存的更改，确定要取消吗？',
          '确认取消',
          {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }
        ).then(() => {
          hasUnsavedChanges.value = false
          emit('close')
        })
      } else {
        emit('close')
      }
    }

    const handleAreaChange = (areaId: number) => {
      if (areaId && areaList.value.length > 0) {
        const areaText = treeToString(areaList.value, areaId)
        if (formData.address) {
          const detailMatch = formData.address.replace(/^[\s\S]+?(区|县|市)\s*/, '').trim()
          formData.address = areaText + (detailMatch ? ' ' + detailMatch : '')
        } else {
          formData.address = areaText
        }
      }
    }

    const handleSubmit = () => {
      basicFormRef.value.validate((basicValid: boolean) => {
        if (basicValid) {
          const detailsValid = true
          
          if (detailsValid) {
            submitting.value = true
            try {
              if (props.isEdit && formData.id) {
                updateCompany(formData, formData.id).then(() => {
                  ElMessage.success('更新成功')
                  hasUnsavedChanges.value = false
                  emit('success')
                  emit('close')
                }).catch((error) => {
                  console.error('保存失败:', error)
                  ElMessage.error('保存失败')
                }).finally(() => {
                  submitting.value = false
                })
              } else {
                createCompany(formData).then(() => {
                  ElMessage.success('创建成功')
                  hasUnsavedChanges.value = false
                  emit('success')
                  emit('close')
                }).catch((error) => {
                  console.error('保存失败:', error)
                  ElMessage.error('保存失败')
                }).finally(() => {
                  submitting.value = false
                })
              }
            } catch (error) {
              console.error('保存失败:', error)
              ElMessage.error('保存失败')
              submitting.value = false
            }
          }
        }
      })
    }

    const importExcel = () => {
      const input = document.createElement('input')
      input.type = 'file'
      input.accept = '.xlsx,.xls'
      input.style.display = 'none'
      
      input.onchange = (e) => {
        const file = (e.target as HTMLInputElement).files?.[0]
        if (!file) return
        
        const reader = new FileReader()
        reader.onload = (event) => {
          try {
            const data = new Uint8Array(event.target?.result as ArrayBuffer)
            const workbook = XLSX.read(data, { type: 'array' })
            const firstSheetName = workbook.SheetNames[0]
            const worksheet = workbook.Sheets[firstSheetName]
            
            const jsonData = XLSX.utils.sheet_to_json(worksheet, { header: 1 })
            
            if (jsonData.length > 0) {
              const excelData = parseSpecialExcelFormat(jsonData)
              fillFormFromExcel(excelData)
              ElMessage.success('Excel数据导入成功')
            } else {
              ElMessage.warning('Excel文件中没有数据')
            }
          } catch (error) {
            console.error('Excel解析错误:', error)
            ElMessage.error('Excel文件解析失败，请检查文件格式')
          }
        }
        reader.readAsArrayBuffer(file)
      }
      
      document.body.appendChild(input)
      input.click()
      document.body.removeChild(input)
    }

    const parseSpecialExcelFormat = (jsonData: any[]): Record<string, any> => {
      const result: Record<string, any> = {}
      
      jsonData.forEach((row: any[]) => {
        if (Array.isArray(row) && row.length >= 3) {
          const companySituation = row[0]
          const emptyColumn = row[1]
          const briefDescription = row[2]

          if (companySituation) {
            const fieldMapping: Record<string, string> = {
              '*公司名称': 'companyName',
              '成立时间': 'establishedDate',
              '*公司简介': 'companyIntro',
              '产品': 'companyProducts',
              '核心优势': 'coreAdvantages',
              '创始团队背景': 'foundingTeamBackground',
              '员工人数': 'companySize',
              '工作氛围/团队价值观': 'workAtmosphere',
              '*工作地点': 'address',
              '*简历接收邮箱': 'resumeEmail',
              '*联系人/联系方式': 'contactInfo',
              '其他公司优势': 'otherNotes'
            }
            
            let fieldName = companySituation
            if (emptyColumn && fieldMapping[emptyColumn]) {
              fieldName = emptyColumn
            }
            
            if (fieldMapping[fieldName]) {
              let value = briefDescription
              
              if (fieldName === '成立时间' && typeof value === 'number') {
                const date = new Date((value - 25569) * 86400 * 1000)
                value = date.toISOString().split('T')[0]
              }
              
              if (fieldName === '员工人数') {
                const sizeMapping: Record<string, string> = {
                  '10人': '1-50',
                  '20人': '1-50',
                  '50人': '1-50',
                  '100人': '50-100',
                  '200人': '100-500',
                  '500人': '100-500',
                  '1000人': '500-1000',
                  '1000人以上': '1000+'
                }
                value = sizeMapping[value] || value
              }
              
              result[fieldMapping[fieldName]] = value
            }
          }
        }
      })
      
      return result
    }

    const fillFormFromExcel = (excelData: any) => {
      Object.keys(excelData).forEach(formField => {
        if (formData.hasOwnProperty(formField)) {
          ;(formData as any)[formField] = excelData[formField] || ''
        }
      })
    }

    return {
      basicFormRef,
      detailsFormRef,
      formData,
      rules,
      loading,
      submitting,
      hasUnsavedChanges,
      activeTab,
      areaList,
      defaultProps,
      handleBeforeClose,
      handleDialogVisibleChange,
      handleClose,
      handleCancel,
      handleSubmit,
      handleAreaChange,
      importExcel
    }
  }
})
</script>

<style scoped>
.form-tabs {
  margin-top: 0px;
}

.form-tabs :deep(.el-tabs__header) {
  margin-bottom: 15px;
}

.form-tabs :deep(.el-tabs__item) {
  font-size: 14px;
  font-weight: 500;
}

.tab-form {
  padding-right: 10px;
}

.tab-form :deep(.el-form-item) {
  margin-bottom: 16px;
}

.tab-form :deep(.el-form-item:last-child) {
  margin-bottom: 0;
}

.tab-form::-webkit-scrollbar {
  width: 6px;
}

.tab-form::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

.tab-form::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 3px;
}

.tab-form::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}

.dialog-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 10px;
  margin-top: 15px;
  padding-top: 15px;
  border-top: 1px solid #e8e8e8;
}

.footer-right {
  display: flex;
  gap: 10px;
}
</style>
