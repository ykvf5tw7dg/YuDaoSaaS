# GoViewPro 仿制实施文档

## 1. 实施目标

在 `system-pro` 中补齐 GoViewPro 风格的数据可视化工作台：

- 后端：`ruoyi-vue-pro/yudao-module-report`。
- 前端：`yudao-ui-go-view`。
- 保留现有 GoView 编辑器核心能力，扩展首页空间、文件夹、导入导出、共享空间、部署、AI、数据中心等业务闭环。
- 去掉会员/SVIP/积分/广告商业限制，SVIP 能力作为普通功能开放。

## 2. 当前项目现状

### 2.1 已有后端能力

`GoViewProjectController` 已有：

- `POST /report/go-view/project/create`
- `PUT /report/go-view/project/update`
- `DELETE /report/go-view/project/delete`
- `GET /report/go-view/project/get`
- `GET /report/go-view/project/my-page`

`report_go_view_project` 当前字段：

- `id`
- `name`
- `pic_url`
- `content`
- `status`
- `remark`
- BaseDO 字段，如 creator、create_time、updater、update_time、deleted、tenant_id。

后端还已有模块：

- datasource
- component
- assets
- template / template-data
- 3d / 3d-config / 3d-version
- record
- global
- llm
- ai-prompt
- push-channel / push-template
- banner / nav / category / map / flow / scada / report

### 2.2 已有前端能力

项目列表：

- `src/views/project/items/components/ProjectItemsList`
- `src/views/project/items/components/ProjectItemsCard`
- 当前只支持列表、预览、编辑、发布/取消发布、删除；复制/重命名/下载在现代码里处于 disabled。

编辑器：

- `src/views/chart`
- 已有组件库、图层、右侧配置、发布管理、导入/导出、历史记录等基础结构。

API：

- `src/api/path/project.api.ts`
- `src/api/path/datasource.api.ts`
- `src/api/path/component.api.ts`
- `src/api/path/assets.api.ts`
- `src/api/path/llm.api.ts`
- 其余模块 API 多为标准 CRUD。

## 3. 目标信息架构

### 3.1 空间模型

所有资源都挂在空间下：

- 个人空间：系统自动创建，每个用户一个。
- 共享空间：用户手动创建，可邀请成员。

空间内有五类核心资源：

- 项目
- 文件夹
- 组件
- 3D 模型
- 数据源

回收站按空间隔离。

### 3.2 项目目录模型

项目和文件夹使用同级目录模型：

- `space_id`：所属空间。
- `folder_id`：父文件夹，可为空。
- `type`：project/folder。
- 项目支持移动到文件夹、共享空间。
- 文件夹删除时可级联软删除内部项目。

建议后端不要把文件夹塞进 `report_go_view_project`，应新增 `report_go_view_folder`，项目表增加 `space_id`、`folder_id`。

## 4. 前端实施步骤

### 4.1 首页重构

新增或重构：

- `src/views/project/workspace`
- `WorkspaceLayout.vue`
- `WorkspaceSidebar.vue`
- `WorkspaceTopbar.vue`
- `WorkspaceTabs.vue`
- `ProjectGrid.vue`
- `ProjectCard.vue`
- `FolderCard.vue`
- `CreateActionCards.vue`

改造点：

- 左侧导航从当前项目页抽到布局组件。
- 顶部搜索独立为全局搜索组件，支持历史搜索。
- 标签状态进入路由 query，例如 `?tab=project&spaceId=1`。
- 卡片栅格使用 CSS Grid 或 Naive UI Grid，宽屏四列，窄屏递减。

### 4.2 项目卡片菜单

实现菜单项：

- 复制：调用复制接口，成功后刷新列表。
- 移动：弹窗选择目标空间/文件夹。
- 重命名：弹窗输入名称。
- 发布：复用编辑器发布管理，也可直接调用状态更新。
- 转成模板：弹窗填写模板名、分类、描述，调用模板创建接口。
- 打包部署：打开部署弹窗。
- 导出项目：调用导出接口或前端生成 JSON 文件。
- 上传预览图：调用文件上传后更新 `picUrl`。
- 删除：软删除，进入回收站。

### 4.3 文件夹功能

新增组件：

- `FolderCard.vue`
- `FolderContextMenu.vue`
- `FolderFormModal.vue`
- `FolderDeleteConfirm.vue`

操作：

- 查看：进入文件夹，路由 query 带 `folderId`。
- 重命名：编辑 `name`。
- 删除：二次确认，后端级联软删除或移动到回收站。

### 4.4 导入项目

新增组件：

- `ImportProjectModal.vue`
- `ImportByFilePanel.vue`
- `ImportByFigmaPanel.vue`

文件上传：

- 支持 `.json`、`.txt`、`.sketch`。
- 前端校验扩展名和大小。
- JSON/TXT 可前端 parse 后传后端。
- Sketch/Figma 建议由后端异步任务解析。

Figma 导入：

- 表单字段：fileUrl、accessToken。
- 后端调用 Figma API 拉取 file nodes。
- 转换为 GoView 项目 JSON。
- accessToken 不保存，除非用户明确选择保存并后端加密。

### 4.5 共享空间

新增：

- `WorkspaceCreateModal.vue`
- `WorkspaceMemberPage.vue`
- `WorkspaceSettingsPage.vue`

权限：

- owner：全部权限。
- admin：成员管理、资源管理。
- editor：创建/编辑/删除资源。
- viewer：只读、预览。

前端按后端返回的权限控制按钮显隐，后端仍必须做权限校验。

### 4.6 编辑器补齐

在现有 `src/views/chart` 基础上补齐：

- 左侧一级工具栏顺序和 GoViewPro 对齐。
- 表格解析弹窗：上传 Excel -> 选择 Sheet -> 选择组件 -> 生成组件。
- AI 助手面板：接入 LLM 配置和 AI Prompt 模板。
- 打包部署弹窗：自动部署/手动 Nginx 部署。
- 发布管理弹窗扩展密码、分享链接、获取图片。

### 4.7 资源存储

现有 `assets` 模块扩展：

- 列表视图/宫格视图。
- 文件大小、类型、引用次数。
- 删除前检测引用。
- 租户容量统计，默认不限制或后台配置。

## 5. 后端实施步骤

### 5.1 新增领域

建议新增 Controller/Service/DO：

- `GoViewWorkspaceController`
- `GoViewWorkspaceMemberController`
- `GoViewFolderController`
- `GoViewProjectImportController`
- `GoViewProjectExportController`
- `GoViewProjectDeployController`
- `GoViewRecycleController`
- `GoViewAiGenerateController`

### 5.2 扩展项目表

`report_go_view_project` 增加：

- `code`：公开预览短 ID。
- `space_id`
- `folder_id`
- `project_type`：screen/component-template/3d 等可选。
- `width`
- `height`
- `publish_status`
- `preview_password`
- `published_at`
- `deleted_at`
- `sort`
- `source_type`：created/imported/copied/figma。

现有 `status` 可继续表示发布状态，但建议语义化改成 `publish_status`，避免和通用启停状态混淆。

### 5.3 文件夹

新增 `report_go_view_folder`：

- id、space_id、parent_id、name、sort、creator、tenant_id、deleted。
- 删除文件夹时：
  - 方案 A：级联软删除内部项目和子文件夹。
  - 方案 B：禁止删除非空文件夹。
  - GoViewPro 观察结果采用 A，并弹窗提示“包括内部所有文件”。

### 5.4 共享空间

新增：

- `report_go_view_workspace`
- `report_go_view_workspace_member`

每次查询项目/文件夹/组件/数据源时校验：

- 是否属于当前租户。
- 当前用户是否是空间成员。
- 操作是否满足角色权限。

### 5.5 导入导出

导出内容：

- 项目元数据。
- 画布 JSON。
- 引用资源清单。
- 数据源引用，不导出密码。
- 版本号。

导入流程：

1. 上传文件。
2. 解析 manifest。
3. 校验版本。
4. 创建项目。
5. 恢复资源引用。
6. 返回项目 ID。

### 5.6 打包部署

后端输出：

- 静态包 zip。
- `project.json`。
- `manifest.json`。
- `nginx.conf` 示例。
- README。

一键自动部署不做会员限制，可先实现为下载跨平台脚本，后续再做客户端工具。

### 5.7 AI 功能

后端使用现有 `llm`、`ai-prompt` 模块扩展：

- LLM 配置加密保存。
- AI 生成接口接收自然语言、行业标签、画布尺寸。
- 返回项目 JSON 草稿。
- 支持流式输出时使用 SSE。

## 6. 权限设计

建议权限标识：

- `report:go-view-workspace:create`
- `report:go-view-workspace:update`
- `report:go-view-workspace:delete`
- `report:go-view-workspace-member:manage`
- `report:go-view-folder:create`
- `report:go-view-folder:update`
- `report:go-view-folder:delete`
- `report:go-view-project:copy`
- `report:go-view-project:move`
- `report:go-view-project:import`
- `report:go-view-project:export`
- `report:go-view-project:deploy`
- `report:go-view-project:publish`
- `report:go-view-ai:generate`

## 7. 开发顺序

1. 数据库迁移：space、member、folder、project 扩展字段。
2. 后端基础接口：空间、文件夹、项目列表、复制、移动、重命名、软删除。
3. 前端首页：左侧导航、顶部搜索、标签、卡片、菜单、弹窗。
4. 项目导入/导出和上传预览图。
5. 发布管理和打包部署。
6. 共享空间成员/设置。
7. 编辑器补齐：表格解析、AI 助手、部署入口。
8. 资源存储、数据中心、3D 模型体验优化。
9. 权限、审计、回收站恢复、批量操作。

## 8. 验收清单

- 首页不显示公告中心和广告。
- 项目标签具备创建项目、创建文件夹、导入项目。
- 项目卡片具备完整更多菜单。
- 文件夹右键菜单具备查看、重命名、删除。
- 删除文件夹有二次确认弹窗。
- 导入项目支持文件上传和 Figma 导入。
- 创建项目进入编辑器后有尺寸预设弹窗。
- 编辑器左侧具备图层、组件库、资源库、全局变量、过滤器、历史记录、表格解析、AI 助手。
- 表格解析有三步流程。
- AI 助手能读取 LLM 配置并生成项目草稿。
- 发布管理支持预览地址、复制、发布、分享、密码。
- 打包部署支持自动部署和手动 Nginx 部署说明。
- 共享空间支持创建、成员、设置、空间内资源隔离。
- 数据中心支持数据库创建、测试、编辑、删除。
- 回收站支持恢复和彻底删除。

