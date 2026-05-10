# 投产文档：职位管理功能增强

## 一、变更概述

### 变更记录

| 变更编号 | 变更日期 | 变更类型 | 变更内容 |
|----------|----------|----------|----------|
| REC-2026-001 | 2026-05-08 | 功能增强 | 薪资范围结构化改造 |
| REC-2026-002 | 2026-05-10 | 功能增强 | 隐藏公司名称 + 薪期始终显示 |

### 本次变更（REC-2026-002）

| 项目 | 内容 |
|------|------|
| 变更日期 | 2026-05-10 |
| 影响模块 | 职位管理（JD管理） |
| 分支 | `dev` → `master` |
| 风险等级 | 低（向后兼容） |

---

## 二、变更说明

### 2.1 薪资范围结构化改造（REC-2026-001）

将职位编辑表单中的薪资范围从**单行文本输入**改为**BOSS直聘风格的结构化输入**（最低薪资 + 最高薪资 + 薪期），后端同步拆分为独立字段，支持后续的薪资搜索、筛选、统计和排序功能。

### 2.2 隐藏公司名称功能（REC-2026-002）

新增"隐藏公司名称"选项，支持匿名招聘场景：
- 职位编辑表单添加开关（公司信息标签页）
- 发布对话框添加可临时修改的选项
- 发布时如状态有变化会自动保存

### 2.3 薪期显示优化（REC-2026-002）

薪资范围始终显示薪期，即使12薪也显示（如"10-15K·12薪"），而非之前的仅非12薪才显示。

### 用户体验变化
- 编辑/创建职位时：薪资范围改为下拉选择最低薪资（1K-100K）、最高薪资、薪期（12-18薪）
- 新增"面议"快捷按钮
- 新增"隐藏公司名称"开关
- 薪资校验：最高薪资不能超过最低薪资的 2 倍
- 列表页、详情页薪资展示格式统一为 `X-YK·N薪`（始终显示薪期）

---

## 三、变更文件清单

### 3.1 数据库变更

| 文件 | 变更内容 | 说明 |
|------|----------|------|
| `backend/yudao-server/src/main/resources/schema.sql` | `recruit_job_requirement` 表新增字段 | H2 本地开发数据库定义 |
| `backend/yudao-server/src/main/resources/data.sql` | INSERT 语句增加新字段值 | H2 种子数据 |
| `backend/sql/mysql/job_requirement_add_salary_fields.sql` | 薪资字段 DDL + 数据回填脚本 | 生产环境执行 |
| `backend/sql/mysql/20260510_add_hide_company_name.sql` | **新增** `hide_company_name` 字段 | 生产环境执行 |

### 3.2 后端变更

| 文件 | 变更说明 |
|------|----------|
| `JobRequirementDO.java` | 新增 `salaryMin`/`salaryMax`/`salaryMonths`/`hideCompanyName` 字段 |
| `JobRequirementWithCompanyDTO.java` | 新增 4 个字段 |
| `JobRequirementSaveReqVO.java` | 新增 4 个字段（含 Swagger 注解） |
| `JobRequirementPageReqVO.java` | 新增薪资查询条件（预留） |
| `JobRequirementConverter.java` | 新增 MapStruct 字段映射 |
| `JobRequirementServiceImpl.java` | 新增薪资字符串生成方法，薪期始终显示 |

### 3.3 前端变更

| 文件 | 变更说明 |
|------|----------|
| `types.ts` | `JobRequirement` 接口新增字段 |
| `JobDialog.vue` | 薪资结构化输入 + 隐藏公司名称开关 |
| `PublishPreviewDialog.vue` | 发布对话框添加隐藏公司选项 |
| `jd/index.vue` | 列表页薪资展示格式化（始终显示薪期） |
| `JobDetailDialog.vue` | 详情页薪资展示格式化 |

---

## 四、部署步骤

### 4.1 数据库变更（MySQL 生产环境）

**执行迁移脚本**（必须在前端/后端部署之前执行）：

```sql
-- 薪资结构化字段（REC-2026-001）
source /path/to/backend/sql/mysql/job_requirement_add_salary_fields.sql;

-- 隐藏公司名称字段（REC-2026-002）
source /path/to/backend/sql/mysql/20260510_add_hide_company_name.sql;
```

或手动执行隐藏公司名称字段：

```sql
ALTER TABLE `recruit_job_requirement`
ADD COLUMN `hide_company_name` tinyint(1) DEFAULT 0 COMMENT '隐藏公司名称：0-显示，1-隐藏' AFTER `company_info_id`;
```

**验证**：
```sql
-- 查看新增字段
SHOW COLUMNS FROM recruit_job_requirement LIKE 'hide_company_name';
SHOW COLUMNS FROM recruit_job_requirement LIKE 'salary_%';

-- 查看数据
SELECT id, position_name, salary_range, salary_min, salary_max, salary_months, hide_company_name
FROM recruit_job_requirement
WHERE salary_range IS NOT NULL
LIMIT 10;
```

### 4.2 后端部署

```bash
cd backend
export $(cat .env | xargs)
mvn clean package -DskipTests -pl yudao-server -am
# 替换 jar 包并重启服务
```

### 4.3 前端部署

```bash
cd frontend
pnpm install
pnpm ts:check    # 确认 TypeScript 检查通过
pnpm build:prod  # 生产构建
# 部署 dist/ 到 Web 服务器
```

---

## 五、回滚方案

### 5.1 前端/后端回滚
- 回退到上一版本代码即可
- 新增字段保留不影响旧代码运行

### 5.2 数据库回滚

```sql
-- REC-2026-002 回滚
ALTER TABLE `recruit_job_requirement` DROP COLUMN `hide_company_name`;

-- REC-2026-001 回滚
ALTER TABLE `recruit_job_requirement`
  DROP COLUMN `salary_min`,
  DROP COLUMN `salary_max`,
  DROP COLUMN `salary_months`;
```

**注意**：回滚前确认业务系统已回退到旧版本。

---

## 六、验证清单

| 序号 | 验证项 | 验证方法 | 预期结果 |
|------|--------|----------|----------|
| 1 | 数据库字段 | 查询表结构 | 新增 4 列存在 |
| 2 | 创建职位 | 前端填写薪资+隐藏公司选项 | 字段正确写入 |
| 3 | 薪期显示 | 查看职位列表 | 格式为 `X-YK·N薪`（12薪也显示） |
| 4 | 隐藏公司开关 | 职位编辑表单 | 开关可正常切换 |
| 5 | 发布对话框 | 打开发布预览 | 隐藏公司选项可修改 |
| 6 | "面议"功能 | 点击面议按钮保存 | salaryRange='面议'，结构化字段为 NULL |
| 7 | 薪资校验 | 输入最低>最高或最高>2倍最低 | 显示错误提示 |
| 8 | 后端编译 | `mvn clean compile` | 无编译错误 |

---

## 七、注意事项

1. **`salaryRange` 字符串字段保留**，依赖该字段的功能继续正常工作
2. Service 层自动根据结构化字段生成 `salaryRange` 字符串
3. **薪期始终显示**：12薪也会显示 `·12薪` 后缀
4. 隐藏公司名称默认为 `false`（显示公司名称）
5. 无法解析的旧薪资数据在前端显示为空选择状态，用户可重新选择