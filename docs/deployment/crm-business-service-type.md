# CRM 多业务类型字段扩展 - 投产手册

## 版本信息
- **投产日期**: 2026-05-18
- **改造范围**: CRM 商机模块 + 客户模块
- **目的**: 支持招聘猎头业务场景，整合 Excel 商机跟进表要素

---

## 一、改动范围

### 1. 商机模块改动
| 文件 | 改动内容 |
|------|---------|
| `CrmBusinessDO.java` | +17 字段（多服务类型支持） |
| `CrmBusinessSaveReqVO.java` | +17 字段 + Swagger |
| `CrmBusinessRespVO.java` | +17 字段 + Swagger/Excel |
| `BusinessForm.vue` | 动态表单（按服务类型显示字段） |
| `api/crm/business/index.ts` | API 类型扩展 |
| `dict.ts` | +3 字典类型 |

### 2. 客户模块改动
| 文件 | 改动内容 |
|------|---------|
| `CrmCustomerDO.java` | +7 字段（企业详情） |
| `CrmCustomerSaveReqVO.java` | +7 字段 + Swagger |
| `CrmCustomerRespVO.java` | +7 字段 + Swagger/Excel |
| `CustomerForm.vue` | 企业详情字段组 |
| `dict.ts` | +1 字典类型（融资情况） |

### 3. 数据库改动
| 脚本 | 内容 |
|------|------|
| `crm-business-service-type-ddl.sql` | 商机表 +17 字段 |
| `crm-business-service-type-dict.sql` | 3 个字典类型 |
| `crm-customer-company-ddl.sql` | 客户表 +7 字段 |
| `crm-customer-funding-dict.sql` | 融资情况字典 |

---

## 二、Excel 商机跟进表要素对照

| Excel 字段 | 归属模块 | 数据库字段 | 状态 |
|------------|----------|-----------|------|
| 企业全称 | 客户 | company_name | ✅ 已添加 |
| 行业 | 客户 | industry_id | ✅ 已有 |
| 公司介绍 | 客户 | company_intro | ✅ 已添加 |
| 成立时间 | 客户 | founded_date | ✅ 已添加 |
| 融资情况 | 客户 | funding_status | ✅ 已添加 |
| 联系人&背景 | 客户 | contact_name + contact_background | ✅ 已添加 |
| 创始人背景 | 客户 | founder_background | ✅ 已添加 |
| 需求 | 商机 | requirement | ✅ 已添加 |
| 阶段/状态 | 商机 | status_id + end_status | ✅ 已有 |
| 新闻/动态 | 商机 | news | ✅ 已添加 |

---

## 三、新增字段说明

### 商机模块 - 服务类型字段

**通用字段：**
- `service_type` - 服务类型（1-招聘 2-HR驻场 3-协助运营 4-人力外包）
- `news` - 相关动态

**招聘服务（service_type=1）：**
- `position_name` - 岗位名称
- `position_type` - 岗位类型
- `salary_range` - 薪资范围
- `requirement` - 岗位要求
- `hiring_count` - 招聘人数
- `urgency_level` - 紧急程度

**HR驻场（service_type=2）：**
- `onsite_staff_count` - 驻场人数
- `onsite_position` - 零场岗位
- `onsite_requirement` - 零场要求

**协助运营（service_type=3）：**
- `service_content` - 服务内容
- `deliverables` - 交付物

**人力外包（service_type=4）：**
- `outsource_count` - 外包人数
- `outsource_position_type` - 外包岗位类型

**服务周期（通用）：**
- `service_start_date` - 服务开始日期
- `service_end_date` - 服务结束日期

### 客户模块 - 企业详情字段

| 字段 | 类型 | 说明 |
|------|------|------|
| company_name | VARCHAR(100) | 企业全称 |
| company_intro | TEXT | 公司介绍 |
| founded_date | DATE | 成立时间 |
| funding_status | TINYINT | 融资情况（字典） |
| founder_background | TEXT | 创始人背景 |
| contact_name | VARCHAR(50) | 联系人姓名 |
| contact_background | TEXT | 联系人背景 |

---

## 四、字典类型

| 字典类型 | 说明 | 选项 |
|---------|------|------|
| crm_service_type | 服务类型 | 招聘/HR驻场/协助运营/人力外包 |
| crm_position_type | 岗位类型 | 技术岗/管理岗/销售岗/行政岗/财务岗/人事岗/其他 |
| crm_urgency_level | 紧急程度 | 低/中/高/紧急 |
| crm_funding_status | 融资情况 | 未融资/种子轮/A轮/B轮/C轮/Pre-IPO/已上市 |

---

## 五、部署步骤

### Step 1: 备份数据库
```sql
CREATE TABLE crm_business_backup_20260518 AS SELECT * FROM crm_business;
CREATE TABLE crm_customer_backup_20260518 AS SELECT * FROM crm_customer;
```

### Step 2: 执行 DDL 脚本
```bash
# 商机表字段扩展
mysql -h 192.168.31.57 -u root -p'1qaz@WSX' ruoyi_vue_pro < docs/deployment/crm-business-service-type-ddl.sql

# 客户表字段扩展
mysql -h 192.168.31.57 -u root -p'1qaz@WSX' ruoyi_vue_pro < docs/deployment/crm-customer-company-ddl.sql
```

### Step 3: 执行字典数据脚本
```bash
# 商机字典
mysql -h 192.168.31.57 -u root -p'1qaz@WSX' ruoyi_vue_pro < docs/deployment/crm-business-service-type-dict.sql

# 客户字典（融资情况）
mysql -h 192.168.31.57 -u root -p'1qaz@WSX' ruoyi_vue_pro < docs/deployment/crm-customer-funding-dict.sql
```

### Step 4: 重启后端服务
```bash
cd ruoyi-vue-pro/backend
mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=local
```

### Step 5: 重启前端（清除字典缓存）
```bash
cd ruoyi-vue-pro/frontend
pnpm dev
```

---

## 六、回滚方案

### 回滚 DDL
```sql
-- 商机表回滚
ALTER TABLE crm_business 
  DROP COLUMN service_type,
  DROP COLUMN position_name,
  DROP COLUMN position_type,
  DROP COLUMN salary_range,
  DROP COLUMN requirement,
  DROP COLUMN hiring_count,
  DROP COLUMN urgency_level,
  DROP COLUMN onsite_staff_count,
  DROP COLUMN onsite_position,
  DROP COLUMN onsite_requirement,
  DROP COLUMN service_start_date,
  DROP COLUMN service_end_date,
  DROP COLUMN service_content,
  DROP COLUMN deliverables,
  DROP COLUMN outsource_count,
  DROP COLUMN outsource_position_type,
  DROP COLUMN news;

-- 客户表回滚
ALTER TABLE crm_customer
  DROP COLUMN company_name,
  DROP COLUMN company_intro,
  DROP COLUMN founded_date,
  DROP COLUMN funding_status,
  DROP COLUMN founder_background,
  DROP COLUMN contact_name,
  DROP COLUMN contact_background;

-- 删除字典
DELETE FROM system_dict_data WHERE dict_type IN ('crm_service_type', 'crm_position_type', 'crm_urgency_level', 'crm_funding_status');
DELETE FROM system_dict_type WHERE type IN ('crm_service_type', 'crm_position_type', 'crm_urgency_level', 'crm_funding_status');
```

### 回滚代码
```bash
git revert HEAD
```

---

## 七、验证清单

| 验证项 | 验证方法 | 预期结果 |
|-------|---------|---------|
| 字典数据 | 后台 → 字典管理 | 能看到 4 个新字典类型 |
| 客户列表 | CRM → 客户管理 | 列表正常显示 |
| 客户表单 | 新建/编辑客户 | 显示企业详情字段组 |
| 商机列表 | CRM → 商机管理 | 列表正常显示 |
| 商机表单-招聘 | 新建商机 → 选"招聘" | 显示岗位、薪资等字段 |
| 商机表单-HR驻场 | 新建商机 → 选"HR驻场" | 显示驻场人数、岗位等字段 |
| 商机表单-协助运营 | 新建商机 → 选"协助运营" | 显示服务内容、交付物字段 |
| 商机表单-人力外包 | 新建商机 → 选"人力外包" | 显示外包人数、岗位类型字段 |
| 保存数据 | 填写表单 → 保存 | 数据保存成功，再次打开数据保留 |

---

## 八、相关文件

| 文件 | 说明 |
|------|------|
| `crm-business-service-type-ddl.sql` | 商机表 DDL |
| `crm-business-service-type-dict.sql` | 商机字典 SQL |
| `crm-customer-company-ddl.sql` | 客户表 DDL |
| `crm-customer-funding-dict.sql` | 客户字典 SQL |