# ruoyi-vue-pro 代码索引

> 企业级管理平台 — Spring Boot 2.7.18 + JDK 8 + Vue 3 + Element Plus

## 模块总览

```
ruoyi-vue-pro/
├── backend/                          # Java 后端
│   ├── yudao-server/                 # 启动入口（引入所有需要的 module-biz）
│   ├── yudao-framework/              # 框架层（starter，通用能力）
│   ├── yudao-module-system/          # 系统管理（用户/角色/权限/租户/字典/菜单）
│   ├── yudao-module-infra/           # 基础设施（代码生成/文件/定时任务/配置）
│   ├── yudao-module-bpm/             # 工作流（Flowable）
│   ├── yudao-module-crm/             # CRM（商机/客户/线索/合同/回款/产品）
│   ├── yudao-module-mp/              # 微信公众号
│   ├── jyc-module-recruit/           # 招聘模块（岗位/简历/企业/匹配/海报）★ 核心
│   ├── jyc-module-pms/               # 项目管理
│   └── jyc-module-labor/             # 劳务管理（企业微信集成）
├── frontend/                         # Vue3 前端
│   ├── src/api/                      # API 定义
│   ├── src/views/                    # 页面组件
│   ├── src/router/                   # 路由配置
│   └── src/config/axios/             # 请求拦截器
└── sql/                              # 数据库脚本
```

## ★ 招聘模块 jyc-module-recruit（核心）

### 后端分层

```
jyc-module-recruit/jyc-module-recruit-biz/src/main/java/cn/iocoder/yudao/module/recruit/
├── controller/admin/                 # 管理端 API
│   ├── job/                          # 岗位管理（CRUD、导入、状态变更）
│   ├── resume/                       # 简历管理（上传、解析、匹配、批量导入）
│   ├── company/                      # 企业管理（信息、成员、分析）
│   ├── application/                  # 投递管理
│   ├── jobtag/                       # 岗位标签
│   ├── matchingconfig/               # 匹配配置
│   ├── postertemplate/               # 海报模板
│   ├── statistics/                   # 统计报表
│   └── jobseeker/                    # 求职者管理
├── service/                          # 业务层
├── dal/dataobject/                   # DO 实体
├── dal/mysql/                        # Mapper
└── convert/                          # 对象转换（MapStruct）
```

### 前端页面 → 功能映射

| 前端路径 `views/recruit/` | 功能 | 核心组件 |
|---|---|---|
| `jd/index.vue` | 岗位列表/管理 | `JobDialog.vue`, `JobImportForm.vue`, `JobImportConfig.vue`, `JobBatchPreview.vue`, `PosterGenerateDialog.vue`, `PublishPreviewDialog.vue` |
| `resume/index.vue` | 简历列表/管理 | `ResumeFormDialog.vue`(支持 localMode), `ResumeImportForm.vue`, `ResumeBatchPreview.vue`, `ResumePreview.vue`, `ResumeAnalysisDialog.vue`, `ResumeComments.vue`, `ResumeAttachmentPreview.vue`, `PositionRecommendDialog.vue`, `CompanyRecommendDialog.vue` |
| `company/index.vue` | 企业管理 | `CompanyFormDialog.vue`, `CompanyAnalysisDialog.vue`, `MemberManager.vue`, `AddMemberDialog.vue`, `CompanyMatchingDetailsDialog.vue` |
| `application/index.vue` | 投递管理 | — |
| `job-tag/index.vue` | 岗位标签 | — |
| `matching-config/index.vue` | 匹配配置 | — |
| `matchTemplate/` | 匹配模板 | `MatchTemplateForm.vue` |
| `poster-template/` | 海报模板编辑器 | `edit.vue`, `PosterEditor.vue`, `ElementEditor.vue`, `PreviewDialog.vue` |
| `statistics/` | 数据统计 | `index.vue`, `jobApplicationStats.vue` |
| `job-seeker/` | 求职者管理 | `index.vue`, `form.vue`, `JobSeekerImportForm.vue` |

### 前端 API 层

| API 文件 `api/recruit/` | 对应功能 |
|---|---|
| `job_requirement/index.ts` | 岗位 CRUD、分页、导入导出 |
| `job_requirement/types.ts` | 岗位类型定义 |
| `resume.ts` / `resume/types.ts` | 简历 CRUD、解析、匹配推荐 |
| `company.ts` | 企业 CRUD |
| `application/index.ts` | 投递管理 |
| `job-tag/types.ts` | 标签类型 |
| `statistics.ts` | 统计报表 |
| `matchTemplate/` | 匹配模板 |
| `poster-template/` | 海报模板 |

### 后端 API 路由

所有招聘 API 前缀: `/admin-api/recruit/`

| 路径 | 功能 |
|---|---|
| `/admin-api/recruit/job-requirement/page` | 岗位分页 |
| `/admin-api/recruit/job-requirement/import-excel` | 岗位 Excel 导入 |
| `/admin-api/recruit/resume/page` | 简历分页 |
| `/admin-api/recruit/resume/import` | 简历批量导入 |
| `/admin-api/recruit/resume/standardize` | 简历标准化（调 joyang-hr-assistant） |
| `/admin-api/recruit/company/page` | 企业分页 |
|| `/admin-api/recruit/application/page` | 投递分页 |
|| `/admin-api/recruit/consultation/page` | 体验官咨询分页列表 |
|| `/admin-api/recruit/consultation/{id}/contact` | 标记已联系 |

## ★ CRM 模块 yudao-module-crm

### 后端 Controller 一览

```
controller/admin/
├── business/CrmBusinessController       # 商机 CRUD ★ 招聘/驻场/运营/外包四类
├── customer/CrmCustomerController       # 客户管理
├── clue/CrmClueController               # 线索管理
├── contact/CrmContactController         # 联系人
├── contract/CrmContractController       # 合同管理
├── receivable/CrmReceivableController   # 回款
├── receivable/CrmReceivablePlanController # 回款计划
├── product/CrmProductController         # 产品管理
├── product/CrmProductCategoryController # 产品分类
├── followup/CrmFollowUpRecordController # 跟进记录
├── permission/CrmPermissionController   # 数据权限
├── operatelog/CrmOperateLogController   # 操作日志
└── statistics/                          # 5个统计报表Controller
```

### 商机核心

| 文件 | 用途 |
|---|---|
| `dal/dataobject/business/CrmBusinessDO.java` | 商机实体（含 serviceType 字段：recruitment/onsite/operation/outsource） |
| `controller/admin/business/CrmBusinessController.java` | 商机 CRUD API |
| `controller/admin/business/vo/business/CrmBusinessSaveReqVO.java` | 保存参数（含四类产品字段） |
| `service/business/CrmBusinessServiceImpl.java` | 业务逻辑 |
| `dal/mysql/business/CrmBusinessMapper.java` | 数据访问 |

### CRM 前端页面

| 前端路径 `views/crm/` | 功能 |
|---|---|
| `business/index.vue` | 商机列表 |
| `business/BusinessForm.vue` | 商机表单（按服务类型动态切换字段）★ |
| `business/detail/` | 商机详情 |
| `customer/index.vue` | 客户列表 |
| `clue/index.vue` | 线索列表 |
| `contact/index.vue` | 联系人 |
| `contract/index.vue` | 合同列表 |
| `receivable/index.vue` | 回款管理 |
| `backlog/index.vue` | 待办事项 |
| `statistics/` | 统计报表（5类） |
| ... | 产品/权限/跟进等 |

### CRM 数据库

所有 CRM 表前缀: `crm_`

| 表名 | 用途 |
|---|---|
| `crm_business` | 商机 |
| `crm_business_status` | 商机关联状态类型 |
| `crm_business_status_type` | 商机状态类型定义 |
| `crm_business_product` | 商机关联产品 |
| `crm_customer` | 客户 |
| `crm_clue` | 线索 |
| `crm_contact` | 联系人 |
| `crm_contact_business` | 联系人-商机关联 |
| `crm_contract` | 合同 |
| `crm_contract_product` | 合同产品明细 |
| `crm_receivable` | 回款 |
| `crm_receivable_plan` | 回款计划 |
| `crm_product` | 产品 |
| `crm_product_category` | 产品分类 |
| `crm_permission` | 数据权限 |
| `crm_follow_up_record` | 跟进记录 |
| `crm_customer_pool_config` | 客户公海配置 |
| `crm_customer_limit_config` | 客户限制配置 |
| `crm_contract_config` | 合同配置 |

## 其他后端模块速查

| 模块 | 包路径 | 用途 |
|---|---|---|
| system | `yudao-module-system` | 用户/角色/权限/菜单/字典/租户/部门/岗位/消息 |
| infra | `yudao-module-infra` | 代码生成/文件/定时任务/配置/API日志/错误码 |
| bpm | `yudao-module-bpm` | Flowable 工作流 |
| mp | `yudao-module-mp` | 微信公众号管理 |
| pms | `jyc-module-pms` | 项目管理 |
| labor | `jyc-module-labor` | 劳务管理+企业微信 |

## 前端公共层

| 路径 | 用途 |
|---|---|
| `src/config/axios/service.ts` | Axios 实例 + 请求/响应拦截器（token注入） |
| `src/router/modules/remaining.ts` | 路由配置 |
| `src/utils/dict.ts` | 字典工具 |
| `src/utils/` | 通用工具（缓存/日期/权限/等） |

## 前端已知坑点

1. **Element Plus**: 仅全局注册 ElLoading/ElScrollbar/ElButton，其他组件须手动 import
2. **ElSelect remote + filterable**: Playwright 自动化中 teleported popper 不可见，keyboard Enter 不更新数值型 v-model
3. **watch 缺 { immediate: true }**: 子组件 prop 变化时不触发
4. **el-upload raw 丢失**: `request` 不是 `request.upload`
5. **`<script setup>` 不能 export**: 需常规 `<script>` 块并存
6. **html-self-closing**: 自定义组件不能自闭合，违反 vue/html-self-closing 规则

## ★ 类职责清单（快速定位）

### 招聘后端 — Controller 职责

| 类 | 职责 |
|---|---|
| `JobRequirementController` | 岗位CRUD、分页、Excel导入、状态变更（上线/下线/关闭）、小程序发布预览 |
| `ResumeController` | 简历CRUD、文件上传、解析、标准化、分析、匹配推荐、批量导入、水印预览 |
| `CompanyInfoController` | 企业信息CRUD、分页搜索、企业分析 |
| `ApplicationController` | 投递CRUD、统计、状态跟踪 |
| `JobSeekerController` | 求职者增删改查、关联简历 |
| `JobTagController` | 岗位标签CRUD、树形结构 |
| `MatchTemplateController` | 匹配模板配置（权重/参数） |
| `PosterTemplateController` | 海报模板CRUD、缩略图上传、从JSON创建 |
| `ResumeStatisticsController` | 简历数据统计（性别/学历/专业/企业分布等） |
|| `CompanyBindingCodeController` | 企业绑定邀请码管理 |
|| `ConsultationController` | 体验官咨询管理（分页、标记已联系） |

### 招聘后端 — Service 职责

| 接口 | 实现类 | 职责 |
|------|-------|------|
| `JobRequirementService` | `JobRequirementServiceImpl` | 岗位业务：CRUD、Excel批量导入、状态流转 |
| `ResumeService` | `ResumeServiceImpl` | 简历业务：CRUD、解析、标准化、匹配调度 |
| `CompanyInfoService` | `CompanyInfoServiceImpl` | 企业信息维护 |
| `ApplicationService` | `ApplicationServiceImpl` | 投递记录管理 |
| `JobSeekerService` | `JobSeekerServiceImpl` | 求职者数据管理 |
| `JobTagService` | `JobTagServiceImpl` | 标签树管理 |
| `MatchConfigService` | `MatchConfigServiceImpl` | 匹配权重参数配置 |
| `MatchTemplateService` | `MatchTemplateServiceImpl` | 匹配模板CRUD |
| `PosterTemplateService` | `PosterTemplateServiceImpl` | 海报模板CRUD |
| `MessageService` | `MessageServiceImpl` | 消息发送/查询 |
| `ResumeFileService` | （直接类） | 简历文件上传、存储路径管理 |
| `ResumeWatermarkService` | `ResumeWatermarkServiceImpl` | 简历水印生成 |
| `ResumeStatisticsService` | `ResumeStatisticsServiceImpl` | 统计报表数据 |
| `UserCompanyService` | `UserCompanyServiceImpl` | 用户-企业关系管理 |
|| `CompanyBindingCodeService` | `CompanyBindingCodeServiceImpl` | 企业邀请码 |
|| `ConsultationService` | `ConsultationServiceImpl` | 体验官咨询分页、标记已联系 |
| `OssService` | （直接类） | 阿里云OSS文件上传 |
| `TencentGisService` | （直接类） | 腾讯地图API（地址解析） |

### CRM 后端 — Controller 职责

| 类 | 职责 |
|---|---|
| `CrmBusinessController` | 商机CRUD、状态变更、四类服务类型（招聘/驻场/运营/外包）动态字段 |
| `CrmCustomerController` | 客户CRUD、公海分配、领取、导入 |
| `CrmClueController` | 线索CRUD、转化为客户 |
| `CrmContactController` | 联系人CRUD、关联商机 |
| `CrmContractController` | 合同CRUD、审核流程 |
| `CrmReceivableController` | 回款CRUD |
| `CrmReceivablePlanController` | 回款计划管理 |
| `CrmProductController` | 产品CRUD |
| `CrmProductCategoryController` | 产品分类树管理 |
| `CrmFollowUpRecordController` | 跟进记录CRUD |
| `CrmPermissionController` | 数据权限（负责人/只读） |
| `CrmOperateLogController` | 操作日志查询 |

### CRM 前端 — 页面职责

| 页面 `views/crm/` | 职责 |
|---|---|
| `business/index.vue` | 商机列表（搜索/筛选/批量操作） |
| `business/BusinessForm.vue` | 商机表单 **★ 按 serviceType 动态切换字段** |
| `business/detail/` | 商机详情（信息/产品/联系人/合同/跟进/操作日志） |
| `business/BusinessUpdateStatusForm.vue` | 商机状态变更 |
| `customer/index.vue` | 客户列表 |
| `customer/CustomerForm.vue` | 客户表单 |
| `clue/index.vue` | 线索列表 |
| `contact/index.vue` | 联系人列表 |
| `contract/index.vue` | 合同列表 |
| `receivable/index.vue` | 回款列表 |
| `product/index.vue` | 产品列表 |
| `backlog/index.vue` | 待办（需要联系的线索/客户、待审核合同/回款等） |
| `statistics/` | 5类报表：客户统计/漏斗/业绩/画像/排行 |

## ★ 前端页面交互要点

### 招聘模块交互要点

| 页面 | 核心交互 | Element Plus 组件 | 已知坑点 |
|---|---|---|---|
| `jd/index.vue` | 岗位列表(搜索/分页)、Excel导入按钮、行列操作(编辑/下架/删除) | el-table, el-input, el-pagination | el-upload的request不是request.upload |
| `jd/components/JobDialog.vue` | 岗位表单(创建+编辑)、支持localMode(导入时本地编辑不调API) | el-form, el-input, el-select | watch缺immediate:true导致编辑回显失败 |
| `jd/components/JobImportForm.vue` | 三步导入向导: 选公司(remote搜索)→选文件→下一步 | el-select(remote+filterable), el-upload | **el-select remote+filterable: Playwright中teleported popper不可见,数值型v-model无法通过keyboard更新** |
| `jd/components/JobImportConfig.vue` | 表头行选择→字段映射(15字段)→模板保存(localStorage) | el-select(字段映射列) | 模板存localStorage key:`job_import_templates` |
| `jd/components/JobBatchPreview.vue` | 批量预览校验列表、编辑/删除、一键保存 | el-table(可编辑行) | — |
| `resume/index.vue` | 简历列表、搜索、导入、匹配推荐 | el-table, el-input | — |
| `resume/components/ResumeFormDialog.vue` | 简历表单、支持localMode批量编辑 | el-form, el-select | 同JobDialog的watch坑 |
| `resume/components/ResumeImportForm.vue` | 简历批量导入 | el-upload | — |
| `resume/components/ResumeBatchPreview.vue` | 批量预览 | el-table | — |
| `resume/components/ResumeAnalysisDialog.vue` | 简历分析结果展示 | 弹窗+结构化展示 | — |
| `resume/components/PositionRecommendDialog.vue` | 岗位推荐列表 | el-table | — |
| `company/` | 企业信息、成员管理 | el-table, el-form | — |
| `poster-template/` | 海报模板编辑器(画布拖拽) | 自定义canvas编辑器 | 复杂度高、ElementEditor+PosterEditor联动 |
| `statistics/` | 统计报表 | echarts图表 | — |

### CRM 模块交互要点

| 页面 | 核心交互 | 关键逻辑 |
|---|---|---|
| `business/BusinessForm.vue` | **★ 核心** 商机表单: 顶部选服务类型(招聘/驻场/运营/外包)→表单字段动态切换 | serviceType computed→v-if/v-show控制字段区域、watch serviceType重置表单 |
| `business/index.vue` | 商机列表、搜索筛选、状态标签 | 状态颜色映射、权限控制(负责人/只读) |
| `business/detail/` | 多Tab详情: 基本信息/产品/联系人/合同/跟进/操作日志 | 路由参数id→多API并行加载 |
| `business/BusinessUpdateStatusForm.vue` | 状态变更弹窗、可选备注 | 状态类型由businessStatusType配置决定 |
| `customer/index.vue` | 客户列表、公海/私海、导入 | 公海领取、客户分配 |
| `clue/index.vue` | 线索列表、转化为客户 | 转化流程弹窗 |
| `contract/index.vue` | 合同列表、审核流程 | 审核状态流转 |
| `backlog/index.vue` | 待办聚合(线索跟进/客户联系/合同审核/回款提醒/公海到期) | 6种待办类型组件并行显示 |
| `statistics/` | 客户统计/漏斗/业绩/画像/排行 | echarts图表、API端点按统计类型分开 |

## 关键配置和命令

```bash
# 后端：先编译依赖模块，再启动
mvn install -pl jyc-module-recruit -am -DskipTests
mvn install -pl yudao-module-crm -am -DskipTests
mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=dev

# 前端
pnpm dev              # 开发服务器（端口 80）
pnpm build:prod       # 生产构建
pnpm ts:check         # TypeScript 类型检查

# 环境变量
cd backend && export $(grep -v '^#' .env | xargs)
# 注意：.env 中 & 会破坏 shell 解析，需手动覆盖
```
