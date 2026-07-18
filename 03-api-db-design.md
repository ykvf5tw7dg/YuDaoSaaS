# GoViewPro 仿制接口与数据库设计

## 1. 现有接口基线

前端请求模块枚举在 `src/enums/httpEnum.ts`。

### 1.1 项目接口

现有前端封装：`src/api/path/project.api.ts`。

| 功能 | 方法 | URL | 说明 |
| --- | --- | --- | --- |
| 我的项目分页 | GET | `/report/go-view/project/my-page` | 当前只按登录用户分页 |
| 创建项目 | POST | `/report/go-view/project/create` | 返回项目 ID |
| 获取项目 | GET | `/report/go-view/project/get?id=` | 获取项目详情 |
| 更新项目 | PUT | `/report/go-view/project/update` | 保存画布/基础信息/发布状态 |
| 删除项目 | DELETE | `/report/go-view/project/delete?id=` | 当前为删除项目 |

### 1.2 数据源接口

| 功能 | 方法 | URL |
| --- | --- | --- |
| 列表 | GET | `/report/go-view/datasource/list` |
| 详情 | GET | `/report/go-view/datasource/get?id=` |
| 创建 | POST | `/report/go-view/datasource/create` |
| 更新 | PUT | `/report/go-view/datasource/update` |
| 删除 | DELETE | `/report/go-view/datasource/delete?id=` |
| 连接测试 | POST | `/report/go-view/datasource/test` |
| 类型列表 | GET | `/report/go-view/datasource/type-list` |

### 1.3 其他标准 CRUD

已有标准 CRUD 模块：

- `/report/go-view/component`
- `/report/go-view/assets`
- `/report/go-view/template`
- `/report/go-view/template-data`
- `/report/go-view/3d`
- `/report/go-view/3d-config`
- `/report/go-view/3d-version`
- `/report/go-view/record`
- `/report/go-view/global`
- `/report/go-view/llm`
- `/report/go-view/ai-prompt`
- `/report/go-view/push-channel`
- `/report/go-view/push-template`

## 2. 新增接口设计

### 2.1 空间

#### 创建空间

`POST /report/go-view/workspace/create`

```json
{
  "name": "1111",
  "description": "空间面向多人协同场景"
}
```

返回：

```json
{
  "code": 0,
  "data": 1001
}
```

#### 空间列表

`GET /report/go-view/workspace/list`

返回当前用户可见空间，包含个人空间和共享空间。

#### 更新空间

`PUT /report/go-view/workspace/update`

```json
{
  "id": 1001,
  "name": "产研可视化空间",
  "description": "团队大屏项目"
}
```

#### 删除空间

`DELETE /report/go-view/workspace/delete?id=1001`

仅 owner 可删除；删除时软删除空间内资源。

### 2.2 空间成员

| 功能 | 方法 | URL |
| --- | --- | --- |
| 成员列表 | GET | `/report/go-view/workspace-member/list?workspaceId=` |
| 邀请成员 | POST | `/report/go-view/workspace-member/invite` |
| 修改角色 | PUT | `/report/go-view/workspace-member/update-role` |
| 移除成员 | DELETE | `/report/go-view/workspace-member/remove?id=` |
| 退出空间 | DELETE | `/report/go-view/workspace-member/leave?workspaceId=` |

邀请成员请求：

```json
{
  "workspaceId": 1001,
  "userId": 2001,
  "role": "editor"
}
```

### 2.3 文件夹

#### 文件夹列表

`GET /report/go-view/folder/list?workspaceId=1001&parentId=0`

#### 创建文件夹

`POST /report/go-view/folder/create`

```json
{
  "workspaceId": 1001,
  "parentId": 0,
  "name": "test1"
}
```

#### 重命名文件夹

`PUT /report/go-view/folder/rename`

```json
{
  "id": 3001,
  "name": "新文件夹名"
}
```

#### 移动文件夹

`PUT /report/go-view/folder/move`

```json
{
  "id": 3001,
  "targetWorkspaceId": 1001,
  "targetParentId": 0
}
```

#### 删除文件夹

`DELETE /report/go-view/folder/delete?id=3001&cascade=true`

说明：GoViewPro 行为是提示“是否删除文件夹包括内部的所有文件”，因此接口支持 `cascade=true`。

### 2.4 项目扩展接口

#### 项目分页

替换或扩展现有 `my-page`：

`GET /report/go-view/project/page?workspaceId=1001&folderId=0&pageNo=1&pageSize=12&keyword=&sortField=updateTime&sortOrder=desc`

返回需要包含：

```json
{
  "list": [
    {
      "id": 1,
      "code": "cmra21xsf00805yxbqo9w7uya",
      "name": "科技蓝色大屏_模板",
      "picUrl": "https://...",
      "publishStatus": 1,
      "workspaceId": 1001,
      "folderId": 0,
      "width": 1920,
      "height": 1080,
      "updateTime": "2026-07-07 10:00:00"
    }
  ],
  "total": 13
}
```

#### 复制项目

`POST /report/go-view/project/copy`

```json
{
  "id": 1,
  "targetWorkspaceId": 1001,
  "targetFolderId": 0,
  "name": "科技蓝色大屏_模板 copy"
}
```

#### 移动项目

`PUT /report/go-view/project/move`

```json
{
  "id": 1,
  "targetWorkspaceId": 1001,
  "targetFolderId": 3001
}
```

#### 重命名项目

`PUT /report/go-view/project/rename`

```json
{
  "id": 1,
  "name": "新项目名称"
}
```

#### 发布项目

`PUT /report/go-view/project/publish`

```json
{
  "id": 1,
  "previewPassword": "optional"
}
```

返回：

```json
{
  "previewUrl": "https://domain/chart/preview/cmra21xsf00805yxbqo9w7uya",
  "shareUrl": "https://domain/share/cmra21xsf00805yxbqo9w7uya"
}
```

#### 取消发布

`PUT /report/go-view/project/unpublish`

```json
{
  "id": 1
}
```

#### 上传预览图

推荐复用文件上传：

1. `POST /infra/file/upload`
2. `PUT /report/go-view/project/update-preview-image`

```json
{
  "id": 1,
  "picUrl": "https://..."
}
```

#### 转成模板

`POST /report/go-view/project/convert-template`

```json
{
  "id": 1,
  "templateName": "科技蓝色大屏",
  "categoryId": 10,
  "description": "适用于科技展厅"
}
```

#### 导出项目

`GET /report/go-view/project/export?id=1`

返回 zip/json 文件流。

#### 导入项目

`POST /report/go-view/project/import`

`multipart/form-data`：

- file
- workspaceId
- folderId

#### Figma 导入

`POST /report/go-view/project/import-figma`

```json
{
  "workspaceId": 1001,
  "folderId": 0,
  "figmaUrl": "https://www.figma.com/design/xxxxx",
  "accessToken": "figd_xxx"
}
```

#### 打包部署

`POST /report/go-view/project/package`

```json
{
  "id": 1,
  "mode": "nginx",
  "versionMode": "hash"
}
```

返回部署 zip 文件或异步任务 ID。

### 2.5 回收站

| 功能 | 方法 | URL |
| --- | --- | --- |
| 回收站分页 | GET | `/report/go-view/recycle/page?workspaceId=&type=&pageNo=&pageSize=` |
| 恢复 | PUT | `/report/go-view/recycle/restore` |
| 彻底删除 | DELETE | `/report/go-view/recycle/purge` |

恢复请求：

```json
{
  "type": "project",
  "ids": [1, 2, 3]
}
```

### 2.6 Excel 智能解析

#### 上传并解析

`POST /report/go-view/excel/parse`

`multipart/form-data`：

- file

返回：

```json
{
  "fileKey": "tmp/excel/xxx.xlsx",
  "sheets": [
    {
      "name": "Sheet1",
      "headers": ["年龄", "性别", "地区", "身高", "体重"],
      "rowsPreview": []
    }
  ]
}
```

#### 生成组件

`POST /report/go-view/excel/generate-component`

```json
{
  "projectId": 1,
  "fileKey": "tmp/excel/xxx.xlsx",
  "sheetName": "Sheet1",
  "componentType": "bar",
  "mapping": {
    "x": "地区",
    "y": "体重"
  }
}
```

### 2.7 AI 助手

#### 保存 OpenAI/兼容模型配置

可复用 `/report/go-view/llm/create`、`/update`，建议请求：

```json
{
  "name": "DeepSeek",
  "baseUrl": "https://api.deepseek.com",
  "apiKey": "sk-xxx",
  "model": "deepseek-chat",
  "enabled": true
}
```

#### 拉取模型

`POST /report/go-view/llm/fetch-models`

```json
{
  "baseUrl": "https://api.openai.com/v1",
  "apiKey": "sk-xxx"
}
```

#### AI 生成大屏

`POST /report/go-view/ai/generate-screen`

```json
{
  "workspaceId": 1001,
  "folderId": 0,
  "prompt": "生成一个智慧园区运营大屏",
  "industry": "智慧党建",
  "width": 1920,
  "height": 1080,
  "theme": "dark-blue"
}
```

返回项目 JSON 草稿或项目 ID。

## 3. 数据库表设计

### 3.1 工作空间表

```sql
CREATE TABLE report_go_view_workspace (
  id BIGINT NOT NULL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  description VARCHAR(500),
  type TINYINT NOT NULL DEFAULT 1 COMMENT '1 个人空间 2 共享空间',
  owner_user_id BIGINT NOT NULL,
  sort INT NOT NULL DEFAULT 0,
  tenant_id BIGINT NOT NULL DEFAULT 0,
  creator VARCHAR(64),
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updater VARCHAR(64),
  update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted BIT NOT NULL DEFAULT b'0'
);
```

### 3.2 工作空间成员表

```sql
CREATE TABLE report_go_view_workspace_member (
  id BIGINT NOT NULL PRIMARY KEY,
  workspace_id BIGINT NOT NULL,
  user_id BIGINT NOT NULL,
  role VARCHAR(32) NOT NULL COMMENT 'owner admin editor viewer',
  status TINYINT NOT NULL DEFAULT 0,
  joined_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  tenant_id BIGINT NOT NULL DEFAULT 0,
  creator VARCHAR(64),
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updater VARCHAR(64),
  update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted BIT NOT NULL DEFAULT b'0',
  UNIQUE KEY uk_workspace_user (workspace_id, user_id, deleted)
);
```

### 3.3 文件夹表

```sql
CREATE TABLE report_go_view_folder (
  id BIGINT NOT NULL PRIMARY KEY,
  workspace_id BIGINT NOT NULL,
  parent_id BIGINT NOT NULL DEFAULT 0,
  name VARCHAR(100) NOT NULL,
  sort INT NOT NULL DEFAULT 0,
  tenant_id BIGINT NOT NULL DEFAULT 0,
  creator VARCHAR(64),
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updater VARCHAR(64),
  update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted BIT NOT NULL DEFAULT b'0',
  UNIQUE KEY uk_folder_name (workspace_id, parent_id, name, deleted)
);
```

### 3.4 项目表扩展

```sql
ALTER TABLE report_go_view_project
  ADD COLUMN code VARCHAR(64) NULL COMMENT '公开预览短码',
  ADD COLUMN workspace_id BIGINT NULL COMMENT '空间 ID',
  ADD COLUMN folder_id BIGINT NULL DEFAULT 0 COMMENT '文件夹 ID',
  ADD COLUMN width INT NULL DEFAULT 1920,
  ADD COLUMN height INT NULL DEFAULT 1080,
  ADD COLUMN preview_password VARCHAR(255) NULL,
  ADD COLUMN published_at DATETIME NULL,
  ADD COLUMN source_type VARCHAR(32) NULL COMMENT 'created imported copied figma',
  ADD COLUMN sort INT NOT NULL DEFAULT 0;
```

建议补索引：

```sql
CREATE INDEX idx_goview_project_space_folder ON report_go_view_project (workspace_id, folder_id, deleted);
CREATE UNIQUE INDEX uk_goview_project_code ON report_go_view_project (code);
```

### 3.5 发布记录表

```sql
CREATE TABLE report_go_view_publish (
  id BIGINT NOT NULL PRIMARY KEY,
  project_id BIGINT NOT NULL,
  code VARCHAR(64) NOT NULL,
  preview_url VARCHAR(500),
  share_url VARCHAR(500),
  password_hash VARCHAR(255),
  status TINYINT NOT NULL DEFAULT 1 COMMENT '0 未发布 1 已发布',
  published_at DATETIME,
  tenant_id BIGINT NOT NULL DEFAULT 0,
  creator VARCHAR(64),
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updater VARCHAR(64),
  update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted BIT NOT NULL DEFAULT b'0'
);
```

### 3.6 部署包表

```sql
CREATE TABLE report_go_view_deploy_package (
  id BIGINT NOT NULL PRIMARY KEY,
  project_id BIGINT NOT NULL,
  mode VARCHAR(32) NOT NULL COMMENT 'auto nginx static',
  version_mode VARCHAR(32) NOT NULL COMMENT 'default hash',
  file_url VARCHAR(500),
  status TINYINT NOT NULL DEFAULT 0 COMMENT '0 处理中 1 成功 2 失败',
  error_msg VARCHAR(1000),
  tenant_id BIGINT NOT NULL DEFAULT 0,
  creator VARCHAR(64),
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updater VARCHAR(64),
  update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted BIT NOT NULL DEFAULT b'0'
);
```

### 3.7 AI 会话表

```sql
CREATE TABLE report_go_view_ai_session (
  id BIGINT NOT NULL PRIMARY KEY,
  workspace_id BIGINT NOT NULL,
  project_id BIGINT NULL,
  title VARCHAR(200),
  prompt TEXT NOT NULL,
  result_content LONGTEXT,
  status TINYINT NOT NULL DEFAULT 0 COMMENT '0 处理中 1 成功 2 失败',
  error_msg VARCHAR(1000),
  tenant_id BIGINT NOT NULL DEFAULT 0,
  creator VARCHAR(64),
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updater VARCHAR(64),
  update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted BIT NOT NULL DEFAULT b'0'
);
```

## 4. 前端 API 封装建议

新增文件：

- `src/api/path/workspace.api.ts`
- `src/api/path/workspaceMember.api.ts`
- `src/api/path/folder.api.ts`
- `src/api/path/projectImport.api.ts`
- `src/api/path/projectDeploy.api.ts`
- `src/api/path/recycle.api.ts`
- `src/api/path/excel.api.ts`
- `src/api/path/aiGenerate.api.ts`

`ModuleTypeEnum` 增加：

```ts
WORKSPACE = 'report/go-view/workspace',
WORKSPACE_MEMBER = 'report/go-view/workspace-member',
FOLDER = 'report/go-view/folder',
PROJECT_IMPORT = 'report/go-view/project',
PROJECT_DEPLOY = 'report/go-view/project',
RECYCLE = 'report/go-view/recycle',
EXCEL = 'report/go-view/excel',
AI_GENERATE = 'report/go-view/ai',
```

## 5. 安全要求

- 数据源密码、LLM API Key、预览密码必须加密或哈希保存。
- 导入 JSON/SKETCH/Figma 结果必须校验 schema，禁止执行任意脚本。
- 数据源 SQL 查询必须限制只读，禁止 DDL/DML。
- 文件上传限制扩展名、大小、MIME，并走统一文件服务。
- 发布地址若带密码，访问端必须校验密码。
- 共享空间所有接口必须校验成员权限，不能只依赖前端按钮隐藏。

