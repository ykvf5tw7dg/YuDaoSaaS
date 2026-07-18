# RuoYi Office 企业管理系统 — 完整功能与API文档

> **文档版本**: v2.0 | **日期**: 2026-07-06
> **系统**: RuoYi Office (若依企业管理系统)
> **在线体验**: http://ruoyioffice.com/web/
> **文档站**: http://ruoyioffice.com/
> **技术栈**: Spring Boot 3 + Vue 3 (Vben Admin) + UniApp + SpringCloud

---

# 一、系统总览

RuoYi Office 是一套面向中小企业的**一体化管理平台**（50~500人规模），采用前后端分离 + 微服务架构。后端基于 Spring Boot 3 + MyBatis-Plus，前端基于 Vue 3 + Vben Admin，移动端基于 UniApp + unibest。

## 1.1 模块总表

| 模块 | 后端 Maven 模块 | 前端路径 | API 前缀 |
|------|----------------|---------|----------|
| 系统管理 | `yudao-module-system` | `views/system/` | `/admin-api/system/` |
| 基础设施 | `yudao-module-infra` | `views/infra/` | `/admin-api/infra/` |
| OA 协同办公 | `yudao-module-oa` | `views/oa/` | `/admin-api/oa/` |
| HRM 人力资源 | `yudao-module-hrm` | `views/hrm/` | `/admin-api/hrm/` |
| 合同管理 | `yudao-module-contract` | `views/contract/` | `/admin-api/contract/` |
| 项目管理 | `yudao-module-project` | `views/project/` | `/admin-api/project/` |
| 资产管理 | `yudao-module-asset` | `views/asset/` | `/admin-api/asset/` |
| 流程中心 BPM | 内置 | `views/bpm/` | `/admin-api/bpm/` |
| CRM | `yudao-module-crm` | `views/crm/` | `/admin-api/crm/` |
| ERP | `yudao-module-erp` | `views/erp/` | `/admin-api/erp/` |

## 1.2 技术架构

```
前端 SPA (Vue3 + Vben Admin)    UniApp 移动端
         │                           │
    HTTP REST API              HTTP REST API
         │                           │
    ┌────▼────────────────────────────▼────┐
    │     API Gateway (Spring Cloud)        │
    │     /admin-api/**  统一鉴权/路由       │
    └────┬────┬────┬────┬────┬────┬─────────┘
         │    │    │    │    │    │
    system infra oa  hrm contract project asset bpm crm erp
         │    │    │    │    │    │
    ┌────▼────▼────▼────▼────▼────▼─────────┐
    │    MySQL + Redis + RocketMQ + MinIO   │
    └──────────────────────────────────────┘
```

## 1.3 通用 API 规范

所有接口遵循 RESTful 规范，路径前缀 `/admin-api/{module}/`。

**标准 CRUD 模式：**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/{resource}/page` | 分页查询 |
| GET | `/{resource}/list-all-simple` | 简单列表（下拉框用） |
| GET | `/{resource}/get?id={id}` | 单条详情 |
| POST | `/{resource}/create` | 新增 |
| PUT | `/{resource}/update` | 修改 |
| DELETE | `/{resource}/delete?id={id}` | 删除 |
| GET | `/{resource}/export` | 导出 Excel |

**统一响应体：**
```json
{
  "code": 0,
  "msg": "操作成功",
  "data": { "list": [...], "total": 100 }
}
```

**权限标识格式：** `{module}:{resource}:{action}`，如 `oa:car-info:create`

---

# 二、工作台模块

| 路由 | 页面 | 功能 |
|------|------|------|
| `/#/workspace/home/component` | 我的首页 | 待办卡片、快捷入口、公告、数据概览、日历 |
| `/#/workspace/data-analysis` | 数据分析 | 业务数据趋势图、部门对比、图表导出 |
| `/#/workspace/home-manage` | 首页管理 | 卡片配置、快捷入口配置、角色模板 |
| `/#/workspace/component-manage` | 组件管理 | 组件注册、权限、参数设置 |

---

# 三、OA 协同办公模块

**后端**: `yudao-module-oa` | **前端**: `views/oa/` | **API**: `/admin-api/oa/`

## 3.1 车辆管理

### 3.1.1 车辆信息管理
**路由**: `/#/oa/car/car-info`

**API 接口:**
| 方法 | 路径 | 说明 | 权限 |
|------|------|------|------|
| GET | `/admin-api/oa/car-info/page` | 分页查询 | `oa:car-info:query` |
| GET | `/admin-api/oa/car-info/get?id={id}` | 详情 | `oa:car-info:query` |
| POST | `/admin-api/oa/car-info/create` | 新增车辆 | `oa:car-info:create` |
| PUT | `/admin-api/oa/car-info/update` | 修改车辆 | `oa:car-info:update` |
| DELETE | `/admin-api/oa/car-info/delete?id={id}` | 删除车辆 | `oa:car-info:delete` |
| GET | `/admin-api/oa/car-info/export` | 导出 | `oa:car-info:export` |

**数据库表 `oa_car_info`:**
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| company_id | bigint | 公司ID |
| company_name | varchar(100) | 公司名称 |
| plate_number | varchar(20) | 车牌号 |
| car_name | varchar(100) | 车辆名称 |
| status | tinyint | 状态(0可用/1维修/2报废) |
| car_type | varchar(50) | 车型(轿车/SUV/商务车) |
| category | varchar(50) | 分类 |
| brand_model | varchar(100) | 品牌型号 |
| color | varchar(20) | 颜色 |
| seats | int | 座位数 |
| purchase_date | date | 购买日期 |
| purchase_price | decimal(12,2) | 购买价格 |
| dept_id | bigint | 所属部门ID |
| responsible_person | varchar(50) | 责任人 |
| creator | varchar(64) | 创建者 |
| create_time | datetime | 创建时间 |
| updater | varchar(64) | 更新者 |
| update_time | datetime | 更新时间 |
| deleted | tinyint | 逻辑删除 |
| tenant_id | bigint | 租户ID |

### 3.1.2 用车申请单管理
**路由**: `/#/oa/car/car-apply`

**API 接口:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/oa/car-apply/page` | 分页查询 |
| GET | `/admin-api/oa/car-apply/get?id={id}` | 详情 |
| POST | `/admin-api/oa/car-apply/create` | 发起申请 |
| PUT | `/admin-api/oa/car-apply/update` | 修改申请 |

**数据库表 `oa_car_apply`:**
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| apply_no | varchar(64) | 申请单号 |
| user_id | bigint | 申请人ID |
| dept_id | bigint | 申请部门 |
| car_id | bigint | 分配车辆ID(审批后) |
| reason | varchar(500) | 用车事由 |
| start_time | datetime | 开始时间 |
| end_time | datetime | 结束时间 |
| destination | varchar(200) | 目的地 |
| car_type_req | varchar(50) | 车型要求 |
| people_count | int | 人数 |
| status | tinyint | 状态(0草稿/1审批中/2通过/3驳回) |
| process_instance_id | varchar(64) | BPM流程实例ID |

### 3.1.3 还车申请单管理
**路由**: `/#/oa/car/car-return`

**API 接口:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/oa/car-return/page` | 分页查询 |
| POST | `/admin-api/oa/car-return/create` | 发起还车 |

**数据库表 `oa_car_return`:**
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| apply_id | bigint | 关联用车申请ID |
| return_time | datetime | 还车时间 |
| mileage | decimal(10,2) | 行驶里程 |
| fuel_level | varchar(20) | 油量/电量 |
| condition_desc | text | 车况描述 |

---

## 3.2 印章管理
**路由**: `/#/oa/seal`

**API 接口:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/oa/seal/page` | 印章台账分页 |
| POST | `/admin-api/oa/seal/create` | 新增印章 |
| PUT | `/admin-api/oa/seal/update` | 修改印章 |
| GET | `/admin-api/oa/seal-apply/page` | 用印申请分页 |
| POST | `/admin-api/oa/seal-apply/create` | 发起用印申请(BPM) |

## 3.3 企业云盘
**路由**: `/#/oa/cloud-disk`

**数据库表** (详见文档站 `/guide/oa/file-cloud-drive-schema/`):
| 表 | 说明 |
|------|------|
| `oa_file` | 文件信息(名称/路径/大小/类型/上传者) |
| `oa_file_config` | 云盘配置(存储方式/容量限制) |
| `oa_file_permission` | 文件权限(用户/部门/读写) |
| `oa_file_share` | 分享记录 |
| `oa_file_version` | 文件版本历史 |

**API 接口:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/oa/file/page` | 文件列表 |
| POST | `/admin-api/oa/file/upload` | 上传文件 |
| GET | `/admin-api/oa/file/download?id={id}` | 下载文件 |
| DELETE | `/admin-api/oa/file/delete?id={id}` | 删除文件 |
| POST | `/admin-api/oa/file/mkdir` | 创建文件夹 |
| PUT | `/admin-api/oa/file/rename` | 重命名 |
| POST | `/admin-api/oa/file/share` | 分享文件 |
| PUT | `/admin-api/oa/file/permission` | 设置权限 |

## 3.4 会议室管理
**路由**: `/#/oa/meeting-room`

**API 接口:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/oa/meeting-room/page` | 会议室列表 |
| POST | `/admin-api/oa/meeting-room/create` | 新增会议室 |
| GET | `/admin-api/oa/meeting-room-booking/page` | 预定列表 |
| POST | `/admin-api/oa/meeting-room-booking/create` | 预定会议室 |

## 3.5 公文管理
**路由**: `/#/oa/official-document`

**公文类型**: 决定、通知、通报、报告、请示、批复、函、纪要

**API 接口:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/oa/doc-send/page` | 发文列表 |
| POST | `/admin-api/oa/doc-send/create` | 拟稿 |
| PUT | `/admin-api/oa/doc-send/submit` | 提交审核 |
| GET | `/admin-api/oa/doc-receive/page` | 收文列表 |

## 3.6 其他 OA 子模块

| 功能 | 路由 | API 路径前缀 |
|------|------|-------------|
| 日程管理 | `/#/oa/schedule` | `/admin-api/oa/schedule/` |
| 办公用品 | `/#/oa/office-supplies` | `/admin-api/oa/office-supplies/` |
| 出差管理 | `/#/oa/business-trip` | `/admin-api/oa/business-trip/` |
| 工作汇报 | `/#/oa/work-report` | `/admin-api/oa/work-report/` |
| 即时通讯 | `/#/oa/im` | `/admin-api/oa/im/` |

---

# 四、HRM 人力资源模块

**后端**: `yudao-module-hrm` | **前端**: `views/hrm/` | **API**: `/admin-api/hrm/`

## 4.1 组织架构
**路由**: `/#/hrm/organization`

**API:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/system/dept/list` | 部门树(复用system) |
| POST | `/admin-api/system/dept/create` | 新增部门 |

## 4.2 人事档案
**路由**: `/#/hrm/employee`

**数据库表 `hrm_employee`:**
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| employee_no | varchar(32) | 工号 |
| name | varchar(50) | 姓名 |
| gender | tinyint | 性别 |
| dept_id | bigint | 部门ID |
| post_id | bigint | 岗位ID |
| job_level | varchar(20) | 职级 |
| entry_date | date | 入职日期 |
| regular_date | date | 转正日期 |
| contract_end_date | date | 合同到期日 |
| phone | varchar(20) | 电话 |
| email | varchar(100) | 邮箱 |
| status | tinyint | 状态(0试用/1正式/2离职) |
| id_number | varchar(18) | 身份证号 |
| birthday | date | 出生日期 |
| education | varchar(20) | 学历 |
| graduate_school | varchar(100) | 毕业院校 |
| bank_account | varchar(64) | 银行账号 |
| bank_name | varchar(100) | 开户行 |

**API:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/hrm/employee/page` | 员工分页 |
| GET | `/admin-api/hrm/employee/get?id={id}` | 员工详情 |
| POST | `/admin-api/hrm/employee/create` | 入职登记 |
| PUT | `/admin-api/hrm/employee/update` | 修改档案 |
| PUT | `/admin-api/hrm/employee/regular` | 转正 |
| POST | `/admin-api/hrm/employee/resign` | 离职申请(BPM) |

## 4.3 假勤管理
**路由**: `/#/hrm/attendance`

**数据库表:**
| 表 | 说明 |
|------|------|
| `hrm_attendance_record` | 打卡记录 |
| `hrm_leave_apply` | 请假申请 |
| `hrm_leave_balance` | 假期余额 |
| `hrm_leave_type` | 假期类型 |
| `hrm_overtime_apply` | 加班申请 |
| `hrm_attendance_rule` | 考勤规则 |

**API:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/hrm/attendance/page` | 考勤记录 |
| POST | `/admin-api/hrm/attendance/make-up` | 补卡申请 |
| GET | `/admin-api/hrm/leave-balance/get` | 假期余额 |
| POST | `/admin-api/hrm/leave-apply/create` | 请假申请(BPM) |
| POST | `/admin-api/hrm/overtime/create` | 加班申请(BPM) |

## 4.4 招聘管理
**路由**: `/#/hrm/recruitment`

**数据库表:**
| 表 | 说明 |
|------|------|
| `hrm_recruit_demand` | 招聘需求 |
| `hrm_recruit_position` | 招聘职位 |
| `hrm_recruit_resume` | 简历库 |
| `hrm_recruit_interview` | 面试记录 |
| `hrm_recruit_offer` | Offer管理 |

**API:**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/hrm/recruit-position/page` | 职位列表 |
| POST | `/admin-api/hrm/recruit-demand/create` | 招聘需求申请(BPM) |
| POST | `/admin-api/hrm/recruit-resume/create` | 录入简历 |
| POST | `/admin-api/hrm/recruit-interview/create` | 安排面试 |

## 4.5 薪酬管理 (核心模块)
**路由**: `/#/hrm/salary`

薪酬模块提供"规则配置 → 员工档案 → 月度核算 → 审批 → 发薪 → 工资条 → 归档"闭环。

**数据库表:**

| 表 | 说明 |
|------|------|
| `hrm_salary_subject` | 薪酬主体(法人实体) |
| `hrm_salary_scheme` | 薪酬方案 |
| `hrm_salary_item` | 薪资项目(收入项/扣款项) |
| `hrm_salary_rule` | 计薪规则 |
| `hrm_social_insurance` | 社保公积金方案 |
| `hrm_tax_rule` | 个税规则(累计预扣法) |
| `hrm_position_salary` | 岗位薪资基准 |
| `hrm_attendance_deduction` | 考勤扣款规则 |
| `hrm_employee_salary` | 员工薪资档案 |
| `hrm_salary_batch` | 薪资批次(月度核算) |
| `hrm_salary_slip` | 工资条 |
| `hrm_salary_pay_record` | 发薪记录 |

**API (薪酬设置):**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/hrm/salary-subject/page` | 薪酬主体列表 |
| POST | `/admin-api/hrm/salary-subject/create` | 新增主体 |
| GET | `/admin-api/hrm/salary-scheme/page` | 薪酬方案列表 |
| GET | `/admin-api/hrm/salary-item/page` | 薪资项目列表 |
| POST | `/admin-api/hrm/salary-item/create` | 新增项目(含公式) |

**API (发薪流程):**
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/hrm/employee-salary/page` | 员工薪资档案 |
| POST | `/admin-api/hrm/salary-batch/create` | 创建薪资批次 |
| POST | `/admin-api/hrm/salary-batch/calculate` | 自动核算 |
| POST | `/admin-api/hrm/salary-batch/submit` | 提交审批(BPM) |
| GET | `/admin-api/hrm/salary-slip/page` | 工资条列表 |
| POST | `/admin-api/hrm/salary-slip/push` | 推送工资条 |
| POST | `/admin-api/hrm/salary-pay/create` | 发薪登记 |
| GET | `/admin-api/hrm/salary-pay/export` | 银行代发导出 |

## 4.6 绩效管理
**路由**: `/#/hrm/performance`

**数据库表:**
| 表 | 说明 |
|------|------|
| `hrm_performance_scheme` | 考核方案(KPI/OKR/360°) |
| `hrm_performance_template` | 考核模板 |
| `hrm_performance_plan` | 考核计划 |
| `hrm_performance_score` | 考核评分 |
| `hrm_performance_result` | 考核结果 |

**API:**
| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/admin-api/hrm/performance-plan/create` | 创建考核计划 |
| PUT | `/admin-api/hrm/performance-score/submit` | 提交评分 |
| GET | `/admin-api/hrm/performance-result/page` | 考核结果 |

---

# 五、合同管理模块

**后端**: `yudao-module-contract` | **前端**: `views/contract/`

合同模块采用**全生命周期管理**，状态机驱动：
```
0 草稿 → 1 审批中 → 2 审批通过 → (3 签署中) → 4 已生效 → 5 履约中 → 6 已完成
                                                    → 7 已终止 → 8 已归档
```

## 5.1 核心数据库表

### `contract_info` (合同主表)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| contract_no | varchar(64) | 合同编号(自动生成) |
| contract_name | varchar(200) | 合同名称 |
| category_id | bigint | 合同分类ID |
| our_role | tinyint | 我方角色(1甲方/2乙方) |
| party_a | varchar(200) | 甲方(后端自动映射) |
| party_b | varchar(200) | 乙方(后端自动映射) |
| counterparty_name | varchar(200) | 对方单位名称 |
| counterparty_type | tinyint | 对方类型(1客户/2供应商) |
| counterparty_id | bigint | 对方ID(关联CRM/ERP) |
| amount | decimal(14,2) | 合同金额 |
| currency | varchar(10) | 币种 |
| sign_date | date | 签订日期 |
| effective_date | date | 生效日期 |
| expiry_date | date | 到期日期 |
| status | tinyint | 状态(0-8状态机) |
| handler_id | bigint | 经办人ID |
| dept_id | bigint | 所属部门 |
| project_id | bigint | 关联项目ID |
| contract_file_urls | json | 起草稿文件 |
| signed_file_url | varchar(500) | 签署件文件 |
| process_instance_id | varchar(64) | BPM流程实例 |
| sign_enabled | tinyint | 是否启用签署(0否/1是) |
| creator | varchar(64) | 创建者 |
| create_time | datetime | 创建时间 |

### `contract_sign` (合同签署)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| contract_id | bigint | 合同ID |
| sign_type | tinyint | 签署方式(1电子签/2实体章) |
| status | tinyint | 状态 |
| signed_file_url | varchar(500) | 签署件URL |

### `contract_change` (合同变更)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| contract_id | bigint | 合同ID |
| change_reason | text | 变更事由 |
| change_content | text | 变更内容(JSON) |
| file_urls | json | 补充协议文件 |
| status | tinyint | 状态(审批流程) |

### `contract_performance` (合同履约)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| contract_id | bigint | 合同ID |
| milestone | varchar(200) | 履约节点 |
| planned_date | date | 计划日期 |
| actual_date | date | 实际完成日期 |
| status | tinyint | 状态 |

### `contract_payment` (合同收付款)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| contract_id | bigint | 合同ID |
| payment_type | tinyint | 类型(1应收/2应付) |
| planned_amount | decimal(14,2) | 计划金额 |
| actual_amount | decimal(14,2) | 实际金额 |
| planned_date | date | 计划日期 |
| actual_date | date | 实际日期 |
| invoice_no | varchar(64) | 发票号 |

## 5.2 合同配置表

| 表 | 说明 |
|------|------|
| `contract_category` | 合同分类(树形) |
| `contract_template` | 合同模板(含变量占位符) |
| `contract_config` | 基础配置(编号规则/审批流程等) |

## 5.3 完整 API 接口

### 合同起草
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/contract/draft/page` | 起草列表(status 0~2) |
| POST | `/admin-api/contract/draft/create` | 创建草稿 |
| PUT | `/admin-api/contract/draft/update` | 修改草稿 |
| POST | `/admin-api/contract/draft/submit` | 提交审批(BPM) |
| DELETE | `/admin-api/contract/draft/delete?id={id}` | 删除草稿 |

### 合同台账
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/contract/ledger/page` | 台账列表(status≥4) |
| GET | `/admin-api/contract/ledger/get?id={id}` | 合同详情(多Tab) |
| PUT | `/admin-api/contract/ledger/confirm-complete` | 确认完成 |
| PUT | `/admin-api/contract/ledger/terminate` | 终止合同 |
| PUT | `/admin-api/contract/ledger/archive` | 归档 |

### 合同签署
| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/admin-api/contract/sign/create` | 生成签署记录 |
| POST | `/admin-api/contract/sign/confirm` | 签署确认(审批后) |

### 合同变更
| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/admin-api/contract/change/create` | 发起变更申请 |
| PUT | `/admin-api/contract/change/submit` | 提交变更审批 |

### 合同履约
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/contract/performance/page` | 履约计划列表 |
| POST | `/admin-api/contract/performance/create` | 新增履约节点 |
| PUT | `/admin-api/contract/performance/complete` | 完成履约节点 |

### 收付款管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/contract/payment/page` | 收付款列表 |
| POST | `/admin-api/contract/payment/create` | 登记收付款 |
| POST | `/admin-api/contract/payment/invoice` | 开票登记 |

---

# 六、项目管理模块

**后端**: `yudao-module-project` | **前端**: `views/project/`

## 6.1 核心数据库表

| 表 | 说明 |
|------|------|
| `project_info` | 项目主表 |
| `project_task` | 项目任务(层级结构) |
| `project_milestone` | 里程碑 |
| `project_work_hour` | 工时记录 |
| `project_change` | 项目变更 |
| `project_member` | 项目成员 |
| `project_program` | 项目集 |
| `project_category` | 项目分类(树形) |
| `project_template` | 项目模板 |
| `project_type_config` | 项目类型配置 |
| `project_capability` | 能力包(成员技能) |

### `project_info` (项目主表)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| project_no | varchar(64) | 项目编号 |
| name | varchar(200) | 项目名称 |
| category_id | bigint | 分类ID |
| type | varchar(20) | 类型(waterfall/agile/hybrid) |
| manager_id | bigint | 项目经理 |
| dept_id | bigint | 所属部门 |
| status | tinyint | 状态(0立项/1审批/2进行/3暂停/4完成/5终止) |
| planned_start | date | 计划开始 |
| planned_end | date | 计划结束 |
| actual_start | date | 实际开始 |
| actual_end | date | 实际结束 |
| budget | decimal(14,2) | 预算 |
| actual_cost | decimal(14,2) | 实际成本 |
| progress | decimal(5,2) | 完成进度% |
| description | text | 项目描述 |
| program_id | bigint | 项目集ID |
| process_instance_id | varchar(64) | 立项审批BPM实例 |

### `project_task` (任务表)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| project_id | bigint | 项目ID |
| parent_id | bigint | 父任务ID(自关联) |
| milestone_id | bigint | 里程碑ID |
| title | varchar(200) | 任务标题 |
| assignee_id | bigint | 负责人 |
| priority | tinyint | 优先级 |
| planned_hours | decimal(10,2) | 计划工时 |
| actual_hours | decimal(10,2) | 实际工时(汇总) |
| due_date | date | 截止日期 |
| status | tinyint | 状态(0待办/1进行中/2完成) |
| sort_order | int | 排序 |
| dependencies | json | 前置任务依赖 |

## 6.2 完整 API

### 项目立项
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/project/info/page` | 项目列表 |
| GET | `/admin-api/project/info/get?id={id}` | 项目详情 |
| POST | `/admin-api/project/info/create` | 立项申请 |
| POST | `/admin-api/project/info/submit` | 提交审批(BPM) |

### 项目任务
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/project/task/list?projectId={id}` | 任务树 |
| POST | `/admin-api/project/task/create` | 创建任务 |
| PUT | `/admin-api/project/task/update` | 修改任务 |
| PUT | `/admin-api/project/task/update-status` | 更新状态(拖拽) |
| DELETE | `/admin-api/project/task/delete?id={id}` | 删除任务 |

### 工时中心
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/project/work-hour/page` | 工时记录 |
| POST | `/admin-api/project/work-hour/create` | 填报工时 |
| PUT | `/admin-api/project/work-hour/approve` | 审批工时 |

### 其他
| 路由 | API 前缀 | 说明 |
|------|---------|------|
| `/#/project/change` | `/admin-api/project/change/` | 项目变更 |
| `/#/project/dashboard` | `/admin-api/project/statistics/` | 统计看板 |
| `/#/project/resource-load` | `/admin-api/project/resource/` | 资源负荷 |
| `/#/project/program` | `/admin-api/project/program/` | 项目集 |
| `/#/project/workbench` | `/admin-api/project/workbench/` | 项目工作台 |

---

# 七、资产管理模块

**后端**: `yudao-module-asset` | **前端**: `views/asset/`

## 7.1 核心数据库表

| 表 | 说明 |
|------|------|
| `asset_info` | 资产台账(主表) |
| `asset_category` | 资产分类(树形) |
| `asset_inbound` | 资产入库 |
| `asset_change` | 资产变动 |
| `asset_inventory_plan` | 盘点计划 |
| `asset_inventory_detail` | 盘点明细 |
| `asset_depreciation` | 折旧记录 |
| `asset_disposal` | 处置记录 |

### `asset_info` (资产台账)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| asset_code | varchar(64) | 资产编码(自动生成) |
| asset_name | varchar(200) | 资产名称 |
| category_id | bigint | 分类ID |
| spec_model | varchar(200) | 规格型号 |
| unit | varchar(20) | 计量单位 |
| dept_id | bigint | 使用部门 |
| location | varchar(200) | 存放地点 |
| user_id | bigint | 使用人 |
| acquire_date | date | 取得日期 |
| acquire_method | tinyint | 取得方式(1购入/2自建/3捐赠/4租赁) |
| original_value | decimal(14,2) | 原值 |
| net_value | decimal(14,2) | 净值 |
| accumulated_depreciation | decimal(14,2) | 累计折旧 |
| useful_life | int | 使用年限(月) |
| residual_rate | decimal(5,4) | 残值率 |
| depreciation_method | tinyint | 折旧方法(1平均年限/2双倍余额/3年数总和) |
| status | tinyint | 状态(0使用中/1闲置/2维修/3报废/4处置) |
| supplier | varchar(200) | 供应商 |
| warranty_expiry | date | 保修到期日 |

## 7.2 完整 API

### 资产台账
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/asset/info/page` | 资产列表 |
| GET | `/admin-api/asset/info/get?id={id}` | 资产详情 |
| POST | `/admin-api/asset/info/create` | 新增资产 |
| PUT | `/admin-api/asset/info/update` | 修改资产 |
| DELETE | `/admin-api/asset/info/delete?id={id}` | 删除资产 |
| GET | `/admin-api/asset/info/export` | 导出Excel |
| GET | `/admin-api/asset/info/print-qrcode` | 打印标签(二维码) |

### 资产入库
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/asset/inbound/page` | 入库列表 |
| POST | `/admin-api/asset/inbound/create` | 采购入库 |
| POST | `/admin-api/asset/inbound/acceptance` | 验收登记 |

### 资产变动
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/asset/change/page` | 变动列表 |
| POST | `/admin-api/asset/change/create` | 发起变动(部门/人/地点) |

### 资产盘点
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/asset/inventory-plan/page` | 盘点计划 |
| POST | `/admin-api/asset/inventory-plan/create` | 创建盘点计划 |
| POST | `/admin-api/asset/inventory-detail/scan` | 扫码盘点 |
| POST | `/admin-api/asset/inventory-plan/confirm` | 盘点确认 |

### 资产折旧
| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/admin-api/asset/depreciation/calculate` | 计提折旧(定时任务) |
| GET | `/admin-api/asset/depreciation/page` | 折旧明细 |

### 资产处置
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/asset/disposal/page` | 处置列表 |
| POST | `/admin-api/asset/disposal/create` | 申请处置(BPM) |

---

# 八、基础设施与系统运维模块

**后端**: `yudao-module-infra` + `yudao-module-system`

## 8.1 基础设施 Infra

**路由**: `/#/infra/`

| 页面 | 路由 | 功能 |
|------|------|------|
| 代码生成(单表) | `/#/infra/codegen/index` | 基于数据表生成CRUD代码 |
| 代码生成(树表) | `/#/infra/codegen/tree` | 树形表代码生成 |
| 代码生成(主子表) | `/#/infra/codegen/master-sub` | 主子表代码生成 |
| 定时任务 | `/#/infra/job/index` | 定时任务管理(Cron) |
| 系统监控 | `/#/infra/server-monitor` | 服务器CPU/内存/磁盘 |
| Redis监控 | `/#/infra/redis/index` | Redis缓存监控 |
| API日志 | `/#/infra/api-access-log` | 接口访问日志 |
| API错误日志 | `/#/infra/api-error-log` | 接口错误日志 |
| 文件管理 | `/#/infra/file/index` | 文件存储管理 |
| 配置管理 | `/#/infra/config/index` | 系统参数配置 |
| 数据源监控 | `/#/infra/druid` | Druid数据源监控 |
| 接口文档 | `/#/infra/swagger` | Knife4j/Swagger文档 |

**定时任务运维** (`/#/infra/operation/job-ops`):
- 任务名称、任务组、Cron表达式、状态(运行/暂停)
- 手动执行、暂停/恢复、操作日志

### Infra API
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/infra/job/page` | 定时任务列表 |
| POST | `/admin-api/infra/job/create` | 新增任务 |
| PUT | `/admin-api/infra/job/update` | 修改任务 |
| POST | `/admin-api/infra/job/trigger` | 手动执行 |
| PUT | `/admin-api/infra/job/update-status` | 暂停/恢复 |
| GET | `/admin-api/infra/job/log/page` | 任务日志 |
| GET | `/admin-api/infra/api-access-log/page` | API访问日志 |
| GET | `/admin-api/infra/config/page` | 参数配置列表 |
| GET | `/admin-api/infra/file/page` | 文件管理 |
| GET | `/admin-api/infra/redis/get-monitor-info` | Redis监控 |
| GET | `/admin-api/infra/server-monitor` | 服务监控 |

## 8.2 系统管理

**路由**: `/#/system/`

| 页面 | 路由 | 功能 |
|------|------|------|
| 用户管理 | `/#/system/user` | 系统用户增删改查/重置密码 |
| 角色管理 | `/#/system/role` | 角色配置/菜单权限/数据权限 |
| 菜单管理 | `/#/system/menu` | 菜单树配置/按钮权限 |
| 部门管理 | `/#/system/dept` | 组织架构树 |
| 岗位管理 | `/#/system/post` | 岗位字典 |
| 字典管理 | `/#/system/dict` | 数据字典 |
| 通知公告 | `/#/system/notice` | 站内信管理 |
| 操作日志 | `/#/system/oper-log` | 操作审计日志 |
| 登录日志 | `/#/system/login-log` | 登录审计日志 |
| 租户管理 | `/#/system/tenant` | SaaS多租户 |
| 租户套餐 | `/#/system/tenant-package` | 租户能力套餐 |
| OAuth2客户端 | `/#/system/oauth2-client` | 单点登录配置 |
| 短信模板 | `/#/system/sms-template` | 短信模板管理 |
| 邮件模板 | `/#/system/mail-template` | 邮件模板管理 |
| 邮件账号 | `/#/system/mail-account` | SMTP账号管理 |

### System API
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/admin-api/system/user/page` | 用户列表 |
| POST | `/admin-api/system/user/create` | 新增用户 |
| PUT | `/admin-api/system/user/update` | 修改用户 |
| PUT | `/admin-api/system/user/reset-pwd` | 重置密码 |
| GET | `/admin-api/system/role/page` | 角色列表 |
| GET | `/admin-api/system/menu/list` | 菜单树 |
| GET | `/admin-api/system/dept/list` | 部门树 |
| GET | `/admin-api/system/dict-data/list` | 字典数据 |
| GET | `/admin-api/system/notice/page` | 通知列表 |
| GET | `/admin-api/system/oper-log/page` | 操作日志 |
| GET | `/admin-api/system/login-log/page` | 登录日志 |
| GET | `/admin-api/system/tenant/page` | 租户列表 |
| POST | `/admin-api/system/auth/login` | 登录 |
| POST | `/admin-api/system/auth/logout` | 登出 |
| GET | `/admin-api/system/auth/get-permission-info` | 获取用户权限 |

---

# 九、URL 路由速查表

## 工作台
| 页面 | 路由 |
|------|------|
| 我的首页 | `/#/workspace/home/component` |
| 数据分析 | `/#/workspace/data-analysis` |
| 首页管理 | `/#/workspace/home-manage` |
| 组件管理 | `/#/workspace/component-manage` |

## OA
| 页面 | 路由 |
|------|------|
| 车辆信息管理 | `/#/oa/car/car-info` |
| 用车申请单管理 | `/#/oa/car/car-apply` |
| 还车申请单管理 | `/#/oa/car/car-return` |
| 印章管理 | `/#/oa/seal` |
| 企业云盘 | `/#/oa/cloud-disk` |
| 会议室管理 | `/#/oa/meeting-room` |
| 公文管理 | `/#/oa/official-document` |
| 日程管理 | `/#/oa/schedule` |
| 办公用品管理 | `/#/oa/office-supplies` |
| 出差管理 | `/#/oa/business-trip` |
| 工作汇报 | `/#/oa/work-report` |
| 即时通讯 | `/#/oa/im` |

## 人力
| 页面 | 路由 |
|------|------|
| 组织架构 | `/#/hrm/organization` |
| 人事档案 | `/#/hrm/employee` |
| 人事管理 | `/#/hrm/personnel` |
| 假勤管理 | `/#/hrm/attendance` |
| 招聘管理 | `/#/hrm/recruitment` |
| 薪酬设置 | `/#/hrm/salary/*` (7子项) |
| 员工薪资档案 | `/#/hrm/salary/employee-salary` |
| 薪资批次 | `/#/hrm/salary/salary-batch` |
| 工资条管理 | `/#/hrm/salary/salary-slip` |
| 薪资确认审批 | `/#/hrm/salary/salary-approval` |
| 发薪登记 | `/#/hrm/salary/salary-pay` |
| 薪资统计 | `/#/hrm/salary/salary-statistics` |
| 绩效管理 | `/#/hrm/performance` |

## 合同
| 页面 | 路由 |
|------|------|
| 统计分析 | `/#/contract/statistics` |
| 合同台账 | `/#/contract/ledger` |
| 合同起草 | `/#/contract/draft` |
| 合同签署 | `/#/contract/sign` |
| 合同履约 | `/#/contract/performance` |
| 合同变更 | `/#/contract/change` |
| 合同分类 | `/#/contract/config/category` |
| 合同模板 | `/#/contract/config/template` |
| 基础配置 | `/#/contract/config/basic` |

## 项目
| 页面 | 路由 |
|------|------|
| 项目工作台 | `/#/project/workbench` |
| 项目立项 | `/#/project/initiation` |
| 工时中心 | `/#/project/work-hours` |
| 项目台账 | `/#/project/ledger` |
| 项目任务 | `/#/project/task` |
| 项目变更 | `/#/project/change` |
| 统计看板 | `/#/project/dashboard` |
| 资源负荷 | `/#/project/resource-load` |
| 项目集 | `/#/project/program` |
| 项目分类等 | `/#/project/config/*` |

## 资产
| 页面 | 路由 |
|------|------|
| 资产首页 | `/#/asset/home` |
| 基础数据 | `/#/asset/basic-data` |
| 资产台账 | `/#/asset/ledger` |
| 资产入库 | `/#/asset/inbound` |
| 资产变动 | `/#/asset/change` |
| 资产盘点 | `/#/asset/inventory` |
| 资产折旧 | `/#/asset/depreciation` |
| 资产处置 | `/#/asset/disposal` |
| 统计报表 | `/#/asset/report` |

## 基础设施
| 页面 | 路由 |
|------|------|
| 代码生成 | `/#/infra/codegen/index` |
| 定时任务 | `/#/infra/job/index` |
| 定时任务运维 | `/#/infra/operation/job-ops` |
| 系统监控 | `/#/infra/server-monitor` |
| Redis监控 | `/#/infra/redis/index` |
| API日志 | `/#/infra/api-access-log` |
| 文件管理 | `/#/infra/file/index` |
| 配置管理 | `/#/infra/config/index` |
| 接口文档 | `/#/infra/swagger` |

## 系统管理
| 页面 | 路由 |
|------|------|
| 用户管理 | `/#/system/user` |
| 角色管理 | `/#/system/role` |
| 菜单管理 | `/#/system/menu` |
| 部门管理 | `/#/system/dept` |
| 字典管理 | `/#/system/dict` |
| 通知公告 | `/#/system/notice` |
| 操作日志 | `/#/system/oper-log` |
| 租户管理 | `/#/system/tenant` |
