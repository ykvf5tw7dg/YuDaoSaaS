# 匹配策略模板管理功能投产手册

## 版本信息
- **投产日期**: 2026-05-19
- **功能名称**: 匹配策略模板管理
- **目的**: 支持不同求职者类型的匹配策略模板，方便快速筛选和微调

---

## 一、改动范围

### 1. 数据库改动

| 表名 | 操作 | 说明 |
|------|------|------|
| `recruit_match_template` | 新建 | 匹配策略模板表 |
| `recruit_matching_config` | 扩展 | 增加 `template_id` 字段 |
| `system_dict_type/data` | 新增 | 求职者类型字典 |

### 2. 后端改动

| 文件 | 说明 |
|------|------|
| `RecruitMatchTemplateDO.java` | 模板实体类 |
| `RecruitMatchTemplateMapper.java` | Mapper |
| `MatchTemplateService.java` | Service接口 |
| `MatchTemplateServiceImpl.java` | Service实现 |
| `MatchTemplateController.java` | REST API |
| `MatchTemplateCreateReqVO.java` | 创建请求VO |
| `MatchTemplateUpdateReqVO.java` | 更新请求VO |
| `MatchTemplateRespVO.java` | 响应VO |
| `RecruitMatchConfigDO.java` | 扩展 templateId 字段 |
| `RecruitErrorCodeConstants.java` | 新增错误码 |

### 3. 前端改动

| 文件 | 说明 |
|------|------|
| `src/api/recruit/matchTemplate/types.ts` | API类型定义 |
| `src/api/recruit/matchTemplate/index.ts` | API实现 |
| `src/utils/dict.ts` | 新增 RECRUIT_JOBSEEKER_TYPE |
| `src/views/recruit/matchTemplate/index.vue` | 模板管理页面 |
| `src/views/recruit/matchTemplate/MatchTemplateForm.vue` | 模板表单组件 |
| `src/views/recruit/resume/components/PositionRecommendDialog.vue` | 改造推荐岗位对话框 |

---

## 二、部署步骤

### Step 1：执行数据库脚本

```bash
# 1. 创建模板表
mysql -h localhost -u root -p'1qaz@WSX' 'RUOYI-VUE-PRO' < docs/deployment/recruit-match-template-ddl.sql

# 2. 新增求职者类型字典
mysql -h localhost -u root -p'1qaz@WSX' 'RUOYI-VUE-PRO' < docs/deployment/recruit-jobseeker-type-dict.sql

# 3. 数据迁移（将现有配置关联到默认模板）
mysql -h localhost -u root -p'1qaz@WSX' 'RUOYI-VUE-PRO' < docs/deployment/recruit-match-template-migration.sql
```

### Step 2：重启后端服务

```bash
cd backend
mvn clean package -DskipTests
# 重启 Spring Boot 服务
```

### Step 3：重启前端服务

```bash
cd frontend
pnpm build
# 或 pnpm dev 开发模式
```

### Step 4：添加后台菜单

登录后台管理系统，添加菜单：

| 菜单名称 | 路径 | 组件 | 权限标识 |
|----------|------|------|----------|
| 匹配策略模板 | /recruit/match-template | recruit/matchTemplate/index | recruit:match-template:list |

---

## 三、验证清单

| 验证项 | 操作 | 预期结果 |
|--------|------|----------|
| 数据库表 | `DESCRIBE recruit_match_template` | 表结构正确 |
| 字典数据 | 查询 `system_dict_data` WHERE `dict_type='recruit_jobseeker_type'` | 5条数据 |
| 后端API | `GET /recruit/match-template/list` | 返回默认模板 |
| 前端页面 | 访问 `/recruit/match-template` | 显示模板列表 |
| 推荐岗位 | 打开推荐岗位对话框 | 显示模板选择区域 |
| 创建模板 | 点击"新建模板" | 表单弹出，保存成功 |
| 删除模板 | 点击"删除模板" | 确认后删除成功 |

---

## 四、回滚方案

```bash
# 1. 删除新增表和字段
mysql -h localhost -u root -p'1qaz@WSX' 'RUOYI-VUE-PRO' -e "
DROP TABLE IF EXISTS recruit_match_template;
ALTER TABLE recruit_matching_config DROP COLUMN template_id;
DELETE FROM system_dict_type WHERE type = 'recruit_jobseeker_type';
DELETE FROM system_dict_data WHERE dict_type = 'recruit_jobseeker_type';
"

# 2. 回滚代码
git revert <commit-hash>

# 3. 重启服务
```

---

## 五、注意事项

1. **数据迁移时机**：建议在业务低峰期执行迁移脚本
2. **默认模板**：系统会自动创建一个默认模板，现有配置会关联到此模板
3. **权限配置**：新增菜单需要分配给对应角色
4. **字典数据**：求职者类型字典可后续扩展

---

## 六、SQL脚本文件列表

- `docs/deployment/recruit-match-template-ddl.sql` - DDL脚本
- `docs/deployment/recruit-jobseeker-type-dict.sql` - 字典SQL
- `docs/deployment/recruit-match-template-migration.sql` - 数据迁移SQL