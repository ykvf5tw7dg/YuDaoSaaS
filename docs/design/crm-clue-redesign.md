# 线索管理（CRM Clue）改造设计

> Version: 1.1 | Date: 2026-06-11 | Status: 已确认

## 1. 概述

- **涉及服务**：ruoyi-vue-pro（Java 后端 + Vue 3 前端）
- **所属模块**：yudao-module-crm
- **分支**：feature/crm-business-opt

## 2. 需求讨论记录

| 日期 | 主题 | 决定 |
|------|------|------|
| 2026-06-11 | 新增字段 | 新增 公司/项目介绍、融资情况、创始人背景、招聘进展 四个字段 |
| 2026-06-11 | 列表列调整 | 去掉手机、电话、邮箱、地址列；保留线索名称、线索来源、客户行业 |
| 2026-06-11 | 表单 Tab 调整 | 手机从「基本信息」移至「联系方式」；新增「公司信息」Tab |
| 2026-06-11 | 详情面板调整 | 新增「公司信息」面板；联系方式独立面板 |
| 2026-06-11 | 融资情况字典化 | 使用字典 `crm_clue_funding_status`（8项），下拉 + dict-tag 展示 |
| 2026-06-11 | 原型确认 | 三屏原型（列表/表单/详情）通过验证，符合 ruoyi-vue-pro 交互规范 |

## 3. 现有数据模型

### 3.1 crm_clue 表（现有字段）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| name | varchar(100) | 线索名称 |
| source | int | 客户来源（字典 CRM_CUSTOMER_SOURCE）|
| industry_id | int | 所属行业（字典 CRM_CUSTOMER_INDUSTRY）|
| level | int | 客户等级（字典 CRM_CUSTOMER_LEVEL）|
| mobile | varchar(20) | 手机 |
| telephone | varchar(20) | 电话 |
| qq | varchar(20) | QQ |
| wechat | varchar(255) | 微信 |
| email | varchar(255) | 邮箱 |
| area_id | int | 地区 |
| detail_address | varchar(255) | 详细地址 |
| owner_user_id | bigint | 负责人 |
| follow_up_status | bit | 跟进状态 |
| contact_last_time | datetime | 最后跟进时间 |
| contact_last_content | varchar(255) | 最后跟进内容 |
| contact_next_time | datetime | 下次联系时间 |
| transform_status | bit | 转化状态 |
| customer_id | bigint | 转化客户 ID |
| remark | varchar(500) | 备注 |

> 框架字段（省略）：creator, updater, create_time, update_time, deleted, tenant_id

### 3.2 线索来源（source）

✅ 已实现字典：`CRM_CUSTOMER_SOURCE`，后端 `@DictFormat`，前端 `el-select` + `getIntDictOptions`

## 4. 前端现状

### 4.1 列表页（index.vue）

**当前列**：线索名称 | 线索来源 | 手机 | 电话 | 邮箱 | 地址 | 客户行业 | 客户级别 | 下次联系时间 | 备注 | 最后跟进时间 | 最后跟进记录 | 负责人 | 所属部门 | 更新时间 | 创建时间 | 创建人 | 操作

**❌ 问题列（需去掉）**：手机、电话、邮箱、地址

### 4.2 表单（ClueForm.vue）— 800px 弹窗，4 个 Tab

| Tab | 字段 |
|-----|------|
| 基本信息 | 线索名称、客户来源、负责人、手机 |
| 联系方式 | 电话、邮箱、微信、QQ |
| 客户属性 | 客户行业、客户级别、地址、详细地址 |
| 跟进计划 | 下次联系时间、备注 |

**❌ 缺失字段**：公司/项目介绍、融资情况、创始人背景、招聘进展

### 4.3 详情页（ClueDetailsInfo.vue）

基本信息面板：线索名称、客户来源、手机、电话、邮箱、地址、QQ、微信、客户行业、客户级别、下次联系时间、备注
系统信息面板：负责人、最后跟进记录、最后跟进时间、创建人、创建时间、更新时间

**❌ 缺失字段**：公司/项目介绍、融资情况、创始人背景、招聘进展

## 5. 改造需求

| # | 需求 | 影响范围 |
|---|------|---------|
| 1 | 表单新增：公司/项目介绍、融资情况、创始人背景、招聘进展 | DB + DO + SaveReqVO + RespVO + ClueForm.vue |
| 2 | 详情显示：上述 4 个新字段 + 联系方式 | ClueDetailsInfo.vue |
| 3 | 列表只保留：线索名称、线索来源、行业；去掉手机、电话、邮箱、地址 | index.vue |
| 4 | 线索来源从字典获取（已实现）| — |

## 6. 改造清单

### 6.1 数据库

```sql
ALTER TABLE crm_clue
  ADD COLUMN company_intro TEXT COMMENT '公司/项目介绍',
  ADD COLUMN funding_status INT COMMENT '融资情况（字典 crm_clue_funding_status）',
  ADD COLUMN founder_background TEXT COMMENT '创始人背景',
  ADD COLUMN recruitment_progress TEXT COMMENT '招聘进展';
```

### 6.2 后端

| 文件 | 改动 |
|------|------|
| CrmClueDO.java | +4 字段 |
| CrmClueSaveReqVO.java | +4 字段 |
| CrmClueRespVO.java | +4 字段 |
| CrmClueController.java | 无需改动（BeanUtils 自动映射）|

### 6.3 前端

| 文件 | 改动 |
|------|------|
| ClueForm.vue | 新增 Tab「公司信息」，含 4 个新字段；去掉手机字段（移到联系方式 Tab）|
| ClueDetailsInfo.vue | 新增面板「公司信息」，显示 4 个新字段 + 联系方式；基本信息和系统信息调整 |
| index.vue | 去掉手机/电话/邮箱/地址列，保留线索名称/线索来源/行业 |

## 7. 新增字典

### 7.1 融资情况字典

- **字典类型**：`crm_clue_funding_status`
- **字段名**：`funding_status`（INT 类型，存储字典值）
- **字典值**（初期）：

| 标签 | 值 | 颜色 |
|------|---|------|
| 未融资 | 0 | default |
| 天使轮 | 1 | warning |
| A轮 | 10 | primary |
| B轮 | 20 | success |
| C轮 | 30 | success |
| D轮及以上 | 40 | info |
| 已上市 | 50 | danger |
| 不需要融资 | 60 | info |

- **前端**：下拉使用 `getIntDictOptions(DICT_TYPE.CRM_CLUE_FUNDING_STATUS)`，详情使用 `<dict-tag>`
- **后端**：DO 字段 `@DictFormat(DICT_TYPE.CRM_CLUE_FUNDING_STATUS)`

### 7.2 现有字典确认

线索来源、客户行业、客户级别已是字典，无需新增。

## 8. 修订记录

| 日期 | 版本 | 修订内容 |
|------|------|---------|
| 2026-06-11 | 1.0 | 梳理现有功能 + 改造需求 + 改造清单 |
| 2026-06-11 | 1.1 | 融资情况改为字典 `crm_clue_funding_status`；补充需求讨论记录；状态→已确认 |

## 9. 实现步骤

> 按序执行，每步完成后验证再进入下一步。

### Step 1: 执行 DDL

```sql
-- 连接: 192.168.31.171:3306 / RUOYI-VUE-PRO / root / 1qaz@WSX
ALTER TABLE crm_clue
  ADD COLUMN company_intro TEXT COMMENT '公司/项目介绍',
  ADD COLUMN funding_status INT COMMENT '融资情况（字典 crm_clue_funding_status）',
  ADD COLUMN founder_background TEXT COMMENT '创始人背景',
  ADD COLUMN recruitment_progress TEXT COMMENT '招聘进展';
```

验证：`SHOW COLUMNS FROM crm_clue LIKE '%funding_status%';`

### Step 2: 创建融资情况字典数据

在系统字典管理后台或直接插 `system_dict_data` 表，字典类型 `crm_clue_funding_status`，8 条数据。

### Step 3: 后端 DO/VO 更新

| 文件 | 改动 |
|------|------|
| `CrmClueDO.java` | +4 字段：`companyIntro`、`fundingStatus`（`@DictFormat`）、`founderBackground`、`recruitmentProgress` |
| `CrmClueSaveReqVO.java` | +4 字段 |
| `CrmClueRespVO.java` | +4 字段 |

### Step 4: 后端新增 DICT_TYPE 常量

在 `DictTypeConstants.java` 添加 `CRM_CLUE_FUNDING_STATUS = "crm_clue_funding_status"`

### Step 5: 前端 Form.vue 改造

- 调整 Tab 标题：「基本信息」「联系方式」「公司信息」「跟进计划」
- 手机从 Tab1 移至 Tab2
- 新增「公司信息」Tab：4 个字段（公司介绍 textarea、融资情况 select、创始人背景 input、招聘进展 textarea）
- 弹窗宽度保持 800px

### Step 6: 前端 Detail.vue 改造

- 新增「公司信息」面板（el-descriptions :column="4"）：公司/项目介绍（span-4）、融资情况、创始人背景、招聘进展（span-4）
- 联系方式独立面板

### Step 7: 前端 index.vue 列表列调整

- 去除列：手机、电话、邮箱、地址
- 保留：线索名称、线索来源（dict-tag）、客户行业（dict-tag）、客户级别、下次联系时间、负责人、转化状态、创建时间、操作

### Step 8: 验证

- 新建线索：填写公司信息 Tab 的 4 个字段 → 保存 → 列表刷新
- 查看详情：公司信息面板正确显示
- 列表：列数正确，无冗余列
