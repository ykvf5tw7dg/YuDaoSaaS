# 投产文档：职位薪资范围结构化改造

## 一、变更概述

| 项目 | 内容 |
|------|------|
| 变更编号 | REC-2026-001 |
| 变更日期 | 2026-05-08 |
| 变更类型 | 功能增强 |
| 影响模块 | 职位管理（JD管理） |
| 分支 | `dev` → `master` |
| 风险等级 | 低（向后兼容，不破坏现有功能） |

## 二、变更说明

将职位编辑表单中的薪资范围从**单行文本输入**改为**BOSS直聘风格的结构化输入**（最低薪资 + 最高薪资 + 薪期），后端同步拆分为独立字段，支持后续的薪资搜索、筛选、统计和排序功能。

### 用户体验变化
- 编辑/创建职位时：薪资范围改为下拉选择最低薪资（1K-100K）、最高薪资、薪期（12-18薪）
- 新增"面议"快捷按钮
- 薪资校验：最高薪资不能超过最低薪资的 2 倍
- 列表页、详情页薪资展示格式统一为 `X-YK·N薪`

## 三、变更文件清单

### 3.1 数据库变更

| 文件 | 变更内容 | 说明 |
|------|----------|------|
| `backend/yudao-server/src/main/resources/schema.sql` | `recruit_job_requirement` 表新增 3 列 | H2 本地开发数据库定义 |
| `backend/yudao-server/src/main/resources/data.sql` | 127 条 INSERT 语句增加新字段值 | H2 种子数据 |
| `backend/sql/mysql/job_requirement_add_salary_fields.sql` | **新增** DDL + 数据回填脚本 | **生产环境 MySQL 执行** |

### 3.2 后端变更（6 个文件）

| 文件 | 变更说明 |
|------|----------|
| `JobRequirementDO.java` | 新增 `salaryMin`/`salaryMax`/`salaryMonths` 字段 |
| `JobRequirementWithCompanyDTO.java` | 新增 3 个字段 |
| `JobRequirementSaveReqVO.java` | 新增 3 个字段（含 Swagger 注解） |
| `JobRequirementPageReqVO.java` | 新增 `salaryMin`/`salaryMax` 查询条件（预留） |
| `JobRequirementConverter.java` | 新增 3 个 MapStruct 字段映射 |
| `JobRequirementServiceImpl.java` | 新增 `buildSalaryRangeString()` 方法，创建/更新时自动生成 `salaryRange` 字符串 |

### 3.3 前端变更（4 个文件）

| 文件 | 变更说明 |
|------|----------|
| `types.ts` | `JobRequirement` 接口新增 3 个字段 |
| `JobDialog.vue` | 薪资输入组件替换为结构化选择器 |
| `jd/index.vue` | 列表页薪资展示列格式化 |
| `JobDetailDialog.vue` | 详情页薪资展示格式化 |

## 四、部署步骤

### 4.1 前置条件
- 确认当前处于 `dev` 分支
- 确认 `master` 分支已同步最新代码

### 4.2 数据库变更（MySQL 生产环境）

**执行迁移脚本**（必须在前端/后端部署之前执行）：

```sql
source /path/to/backend/sql/mysql/job_requirement_add_salary_fields.sql;
```

或手动执行：

```sql
-- 1. 新增字段
ALTER TABLE `recruit_job_requirement`
  ADD COLUMN `salary_min` INT DEFAULT NULL COMMENT '最低薪资（单位：K/月）' AFTER `salary_range`,
  ADD COLUMN `salary_max` INT DEFAULT NULL COMMENT '最高薪资（单位：K/月）' AFTER `salary_min`,
  ADD COLUMN `salary_months` INT DEFAULT 12 COMMENT '年薪月数（默认12薪）' AFTER `salary_max`;

-- 2. 数据回填（从已有 salary_range 字符串解析）
UPDATE `recruit_job_requirement`
SET
  `salary_min` = CAST(REGEXP_SUBSTR(`salary_range`, '^([0-9]+)') AS UNSIGNED),
  `salary_max` = CAST(REGEXP_SUBSTR(`salary_range`, '-([0-9]+)K', 1, 1, '', '$1') AS UNSIGNED)
WHERE `salary_range` IS NOT NULL
  AND `salary_range` REGEXP '^[0-9]+-[0-9]+K';

UPDATE `recruit_job_requirement`
SET
  `salary_min` = CAST(REGEXP_SUBSTR(`salary_range`, '^([0-9]+)') AS UNSIGNED)
WHERE `salary_range` IS NOT NULL
  AND `salary_range` REGEXP '^[0-9]+K$';

UPDATE `recruit_job_requirement`
SET `salary_months` = CAST(REGEXP_SUBSTR(`salary_range`, '·([0-9]+)薪', 1, 1, '', '$1') AS UNSIGNED)
WHERE `salary_range` REGEXP '·[0-9]+薪';
```

**验证**：
```sql
SELECT id, position_name, salary_range, salary_min, salary_max, salary_months
FROM recruit_job_requirement
WHERE salary_range IS NOT NULL
LIMIT 10;
```

### 4.3 后端部署

```bash
cd backend
export $(cat .env | xargs)
mvn clean package -DskipTests -pl yudao-server -am
# 替换 jar 包并重启服务
```

### 4.4 前端部署

```bash
cd frontend
pnpm install
pnpm ts:check    # 确认 TypeScript 检查通过
pnpm build:prod  # 生产构建
# 部署 dist/ 到 Web 服务器
```

## 五、回滚方案

### 5.1 前端回滚
- 回退到上一版本前端代码即可（无数据库依赖）

### 5.2 后端回滚
- 回退到上一版本后端代码即可
- 新增字段保留不影响旧代码运行（旧代码不访问新字段）

### 5.3 数据库回滚

```sql
ALTER TABLE `recruit_job_requirement`
  DROP COLUMN `salary_min`,
  DROP COLUMN `salary_max`,
  DROP COLUMN `salary_months`;
```

**注意**：回滚前确认业务系统已回退到旧版本，否则新增的职位数据将丢失结构化薪资信息。

## 六、验证清单

| 序号 | 验证项 | 验证方法 | 预期结果 |
|------|--------|----------|----------|
| 1 | 数据库字段创建 | 查询表结构 | `salary_min`/`salary_max`/`salary_months` 三列存在 |
| 2 | 历史数据回填 | 查询有 salary_range 的记录 | 结构化字段已解析填充 |
| 3 | 创建新职位 | 前端选择薪资范围后保存 | 四个薪资字段均正确写入 |
| 4 | 编辑旧职位 | 打开只有 salaryRange 字符串的职位 | 下拉选择器正确解析显示 |
| 5 | "面议"功能 | 点击面议按钮保存 | salaryRange='面议'，结构化字段为 NULL |
| 6 | 列表页展示 | 查看职位列表 | 薪资格式为 `X-YK·N薪` 或 "面议" |
| 7 | 详情页展示 | 打开岗位详情对话框 | 薪资格式正确 |
| 8 | 薪资校验 | 输入最低>最高或最高>2倍最低 | 显示对应错误提示 |
| 9 | 海报/公众号 | 发布职位海报或微信文章 | salaryRange 字符串正常显示 |
| 10 | 后端编译 | `mvn clean compile` | 无编译错误 |
| 11 | 前端类型检查 | `pnpm ts:check` | 无新增 TS 错误 |

## 七、注意事项

1. **`salaryRange` 字符串字段保留不删除**，所有依赖该字段的功能（海报生成、微信公众号文章格式化等）继续正常工作
2. Service 层会自动根据结构化字段生成 `salaryRange` 字符串，确保新旧功能兼容
3. 编辑旧数据时，前端会自动解析 `salaryRange` 字符串为结构化字段
4. 无法解析的旧数据（如 "有竞争力的薪酬待遇"、"aaaa" 等）在前端显示为空选择状态，用户可重新选择
5. `salary_months` 默认值为 12，只有非 12 薪时才会显示 `·N薪` 后缀
