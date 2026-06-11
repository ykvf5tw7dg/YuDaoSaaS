# 商机管理（CRM Business）系统设计

> Version: 1.0 | Date: 2026-06-11 | Status: 需求讨论中

## 1. 概述

- **涉及服务**：ruoyi-vue-pro（Java 后端 + Vue 3 前端）
- **所属模块**：yudao-module-crm
- **核心约束**：多服务类型（招聘/HR驻场/协助运营/人力外包），按 serviceType 动态显示表单字段

## 2. 数据库

### 2.1 crm_business 表

| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| name | varchar(100) | 商机名称 |
| customer_id | bigint | 关联客户 |
| owner_user_id | bigint | 负责人 |
| status_type_id | bigint | 商机状态组 |
| status_id | bigint | 当前状态 |
| end_status | tinyint | 结束状态：1-赢单 2-输单 3-无效 |
| end_remark | varchar(500) | 结束备注 |
| deal_time | datetime | 预计成交日期 |
| total_product_price | decimal | 产品总金额 |
| discount_percent | decimal | 整单折扣百分比 |
| total_price | decimal | 商机总金额（折扣后） |
| follow_up_status | bit | 跟进状态 |
| contact_last_time | datetime | 最后跟进时间 |
| contact_next_time | datetime | 下次联系时间 |
| remark | varchar(500) | 备注 |
| service_type | tinyint | **服务类型：1-招聘 2-HR驻场 3-协助运营 4-人力外包** |
| position_name | varchar(100) | 岗位名称（招聘） |
| position_type | tinyint | 岗位类型（招聘） |
| salary_range | varchar(50) | 薪资范围（招聘） |
| requirement | text | 岗位要求（招聘） |
| hiring_count | int | 招聘人数（招聘） |
| urgency_level | tinyint | 紧急程度（招聘） |
| onsite_staff_count | int | 驻场人数（HR驻场） |
| onsite_position | varchar(100) | 驻场岗位（HR驻场） |
| onsite_requirement | text | 驻场要求（HR驻场） |
| service_start_date | date | 服务开始日期（驻场/运营/外包） |
| service_end_date | date | 服务结束日期（驻场/运营/外包） |
| service_content | text | 服务内容（协助运营） |
| deliverables | text | 交付物（协助运营） |
| outsource_count | int | 外包人数（人力外包） |
| outsource_position_type | varchar(100) | 外包岗位类型（人力外包） |
| news | text | 相关动态 |

> 框架字段（省略）：creator, updater, create_time, update_time, deleted, tenant_id

### 2.2 关联表

| 表 | 关联方式 | 说明 |
|------|---------|------|
| crm_business_product | business_id → crm_business.id | 商机产品清单（产品、单价、数量、金额） |
| crm_business_status | id → crm_business.status_id | 商机状态定义 |
| crm_business_status_type | id → crm_business.status_type_id | 商机状态组 |

## 3. 后端 API

前缀：`/crm/business`

| 方法 | 端点 | 权限 | 说明 |
|------|------|------|------|
| POST | /create | crm:business:create | 创建商机 |
| PUT | /update | crm:business:update | 更新商机 |
| PUT | /update-status | crm:business:update | 更新商机状态 |
| DELETE | /delete | crm:business:delete | 删除商机 |
| GET | /get | crm:business:query | 获得商机详情（含产品列表） |
| GET | /page | crm:business:query | 商机分页列表 |
| GET | /simple-all-list | crm:contact:query | 商机精简列表 |
| GET | /page-by-customer | — | 按客户查商机 |
| GET | /page-by-contact | crm:business:query | 按联系人查商机 |
| GET | /export-excel | crm:business:export | 导出 Excel |
| PUT | /transfer | crm:business:update | 商机转移 |

### 请求体核心字段（CrmBusinessSaveReqVO）

必填：name, customerId, ownerUserId, statusTypeId, discountPercent
产品：products[]（productId, productPrice, businessPrice, count, totalPrice）
服务类型：serviceType（1/2/3/4），对应动态字段组

## 4. 前端结构

```
frontend/src/views/crm/business/
├── BusinessForm.vue                 # 新建/编辑商机弹窗（1280px）
├── BusinessUpdateStatusForm.vue     # 商机状态变更弹窗
├── index.vue                        # 商机列表主页
├── components/
│   ├── BusinessList.vue             # 商机列表组件
│   ├── BusinessListModal.vue        # 关联商机选择弹窗
│   └── BusinessProductForm.vue      # 产品清单子表单
├── detail/
│   ├── index.vue                    # 商机详情页
│   ├── BusinessDetailsHeader.vue    # 详情页头部
│   ├── BusinessDetailsInfo.vue      # 详情信息（基本信息+系统信息）
│   └── BusinessProductList.vue      # 产品清单展示
└── status/
    ├── index.vue                    # 状态管理页
    └── BusinessStatusForm.vue       # 状态编辑弹窗
```

### 4.1 商机列表（BusinessList）

表格列：商机名称（可点击进详情）、商机金额、客户名称、商机组、商机阶段

### 4.2 商机表单（BusinessForm）— 1280px 弹窗

**第一行**：商机名称 | 负责人 | 客户名称
**第二行**：商机状态组 | 预计成交日期 | 服务类型
**第三行**：备注

**动态字段（v-if 按 serviceType 切换）**：

| serviceType | 显示字段 |
|-------------|---------|
| 1 招聘 | 职位名称、职位类型、薪资范围、招聘人数、紧急程度、招聘要求 |
| 2 HR驻场 | 驻场人员数量、驻场职位、驻场要求、服务开始日期、服务结束日期 |
| 3 协助运营 | 服务内容、交付物、服务开始日期、服务结束日期 |
| 4 人力外包 | 外包人数、外包职位类型、服务开始日期、服务结束日期 |

**公共**：新闻/动态（textarea 3行）

**子表**：产品清单 Tab（BusinessProductForm）：产品、单价、商机价格、数量、金额
**底部**：产品总金额（disabled）| 整单折扣% | 折扣后金额（disabled）

> 金额计算逻辑：totalProductPrice = Σ(product.totalPrice)，discountPrice = totalProductPrice × discountPercent/100，totalPrice = totalProductPrice - discountPrice

### 4.3 商机详情（BusinessDetailsInfo）

两栏折叠面板：
- 基本信息：商机名称、客户、商机金额、预计成交日期、下次联系时间、商机状态组、商机阶段、备注
- 系统信息：负责人、最后跟进时间、创建人、创建时间、更新时间

⚠️ **详情页未显示服务类型相关字段**（position_name, service_content 等）

## 5. 字典数据

| 字典类型 | 用途 | 值 |
|---------|------|-----|
| crm_service_type | 服务类型 | 1-招聘 2-HR驻场 3-协助运营 4-人力外包 |
| crm_position_type | 职位类型 | 字典数据 |
| crm_urgency_level | 紧急程度 | 1-低 2-中 3-高 4-紧急 |

## 6. 当前问题

1. **详情页缺服务字段**：BusinessDetailsInfo.vue 只显示通用字段，不显示 serviceType 对应字段
2. **列表缺服务类型列**：BusinessList.vue 表格没有 serviceType/服务类型 列
3. **字段重复**：HR驻场(2) 和 协助运营(3) 和 人力外包(4) 都用了 serviceStartDate/serviceEndDate，但含义可能不同

## 7. 修订记录

| 日期 | 版本 | 修订内容 |
|------|------|---------|
| 2026-06-11 | 1.0 | 初始化文档，梳理现有功能 |
