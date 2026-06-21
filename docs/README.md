# Shop 文档入口

本文覆盖 `E:\test\shop\docs`。这里不再维护多份 PRD、接口、数据库和设计草案，避免业务口径分散。

## 项目总览

工作区根目录 `E:\test\shop` 不是 Git 仓库，下面有两个独立仓库：

- `ruoyi-vue-pro/`：后端仓库，基于 ruoyi-vue-pro `master-jdk17` 路线开发，当前开发分支为 `my_first_jdk17`。
- `yudao-ui-admin-vue3/`：前端仓库，基于 yudao-ui-admin-vue3 `master` 路线开发，当前开发分支为 `my_first`。

项目结构：

- `docs/`：业务规格、E2E 设计、常见问题和文档入口。
- `ruoyi-vue-pro/yudao-module-shop/`：Shop 后端业务模块，包含 Controller、Service、Mapper、DO、数据库自检迁移、敏感访问校验、备份恢复等。
- `ruoyi-vue-pro/yudao-module-shop/src/main/resources/db/shop/mysql/`：Shop 随应用打包的正式初始化/升级 SQL。
- `ruoyi-vue-pro/sql/mysql/shop/`：本地测试 reset 工具，只能人工用于本地清库重建。
- `ruoyi-vue-pro/shop-e2e/`：Shop 端到端测试、中文用例、报告生成器和报告产物。
- `yudao-ui-admin-vue3/src/api/shop/`：Shop 前端 API 封装。
- `yudao-ui-admin-vue3/src/views/shop/`：Shop 管理后台页面。
- `yudao-ui-admin-vue3/src/hooks/web/useShop*.ts`、`yudao-ui-admin-vue3/src/utils/shop*.ts`：Shop 前端复用逻辑。

## 必读资料

新窗口只需要按顺序读取：

1. 根目录 `AGENTS.md`
2. 本文件
3. `docs/商品后台管理系统-规则与E2E设计.md`
4. `docs/常见问题与错误记录.md`
5. 当前任务所在子目录更近的 `AGENTS.md`

## 文档职责

- `docs/商品后台管理系统-规则与E2E设计.md`：唯一持续维护的业务规格、架构设计、多租户与权限口径、备份恢复范围、模块流程、数据库变化、界面数据来源、操作后预期变化和 E2E 设计资料。
- `docs/常见问题与错误记录.md`：持续维护已发生问题、根因、核查方式和禁止重复犯的做法。
- `AGENTS.md` 和各子目录 `AGENTS.md`：只维护代码路由、目录职责、开发限制、测试命令、SQL 脚本策略和协作约束。
- `ruoyi-vue-pro/shop-e2e/README.md`：只维护 E2E 运行方式、模块选择和报告目录规则；具体业务覆盖口径以规则与 E2E 设计为准。

## 命令总览

后端编译：

```powershell
cd E:\test\shop\ruoyi-vue-pro
D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-server -am -DskipTests compile
```

后端运行：

```powershell
cd E:\test\shop\ruoyi-vue-pro
java -jar .\yudao-server\target\yudao-server.jar --spring.profiles.active=local
```

需要先打包再运行：

```powershell
cd E:\test\shop\ruoyi-vue-pro
$serverPid = (Get-NetTCPConnection -LocalPort 48080 -State Listen -ErrorAction SilentlyContinue).OwningProcess
if ($serverPid) { Stop-Process -Id $serverPid -Force }
D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-server -am -DskipTests package
java -jar .\yudao-server\target\yudao-server.jar --spring.profiles.active=local
```

打包或重启本地后端前必须先停掉 `48080` 上的旧后端进程，避免 jar 被占用或验证命中旧代码。

后端 Shop 模块测试：

```powershell
cd E:\test\shop\ruoyi-vue-pro
D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-module-shop -am test
```

前端开发：

```powershell
cd E:\test\shop\yudao-ui-admin-vue3
pnpm dev
```

前端类型检查和本地构建：

```powershell
cd E:\test\shop\yudao-ui-admin-vue3
pnpm ts:check
pnpm build:local
```

Shop 端到端测试：

```powershell
cd E:\test\shop\ruoyi-vue-pro\shop-e2e
.\run-shop-e2e.ps1 -all
```

默认访问 `http://localhost:3002`，默认登录租户和账号是 `测试 / admin / admin123`。不传 `-SensitivePassword` 时脚本会提示输入进货/供应商访问密码，直接回车默认 `2026`。报告写入 `ruoyi-vue-pro/shop-e2e/reports/yyyyMMdd-HHmmss/`。

本地测试清空 Shop 业务数据：

```powershell
cd E:\test\shop\ruoyi-vue-pro
.\sql\mysql\shop\reset-shop-database.ps1 -Force
```

预览 reset 目标，不真正清库：

```powershell
cd E:\test\shop\ruoyi-vue-pro
.\sql\mysql\shop\reset-shop-database.ps1 -DryRun
```

从 CMD 调用 reset：

```cmd
cd /d E:\test\shop\ruoyi-vue-pro
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\sql\mysql\shop\reset-shop-database.ps1 -Force
```

## 关键开发限制

- Shop 核心业务只放在 `yudao-module-shop` 和前端 `src/api/shop`、`src/views/shop`，不要散改到 ERP、WMS、Member、Mall、MES。
- 后端接口统一 `/admin-api/shop/**`，Controller 内部 `@RequestMapping` 使用 `/shop/**`。
- 权限统一 `shop:资源:动作`，SQL 菜单、前端 `v-hasPermi`、后端 `@PreAuthorize` 必须一致。
- 进货和供应商的菜单可见性、按钮可见性和接口功能权限完全交给角色管理；敏感访问密码只做已有权限后的二次确认，不能替代角色权限。
- 当前最新 Shop SQL 默认视为正在开发脚本；没有用户明确进入升级阶段时，继续维护当前最新脚本，不新建版本。
- 已在共享、测试或生产环境成功执行并写入 `shop_schema_version` 的 SQL 不允许静默改写。
- `shop.database.auto-init.enabled` 默认开启；没有 Shop 表时执行初始化，有版本表后只执行缺失版本；已有 Shop 表但没有 `shop_schema_version` 时必须启动失败，不能自动覆盖数据。
- 自动迁移禁止危险 SQL，包括 `DROP`、`TRUNCATE`、删除字段、无 WHERE 的 `DELETE` 和无 WHERE 的 `UPDATE`。
- reset 工具只允许本地测试清库，不能用于生产，也不能被应用启动流程自动调用。
- 重新打包和启动本地后端前，先停掉占用 `48080` 的旧 `yudao-server.jar` 进程；不能在旧 jar 正运行时直接 package。
- 敏感模块访问密码当前开发配置为 `shop.security.sensitive-password=2026`；前端和测试脚本可以默认输入 `2026`，但前端代码不能硬编码“正确密码”，只能收集用户输入并传请求头。
- 备份密码优先使用数据库密码或 `shop.security.backup-password`，不能复用进货/供应商敏感访问密码。
- 备份记录以 `shop_backup_record` 为准；系统自动备份必须写 `source=10` 的记录，用户只能删除 `source=20` 的手动备份。

## 维护规则

- 业务变化、架构口径、新模块、新流程、字段来源、页面预期变化或 E2E 判定口径变化，只更新 `商品后台管理系统-规则与E2E设计.md`。
- 代码目录、命令、SQL 开发策略或协作限制变化，更新对应层级的 `AGENTS.md`。
- 前端页面、路由、权限按钮、备份恢复流程变化时，同步维护 `ruoyi-vue-pro/shop-e2e/tests/cases/`、`ruoyi-vue-pro/shop-e2e/tests/specs/` 和 `ruoyi-vue-pro/shop-e2e/tests/用例清单/`。
- 当前最新 Shop SQL 默认视为正在开发的脚本；只有用户明确说“后续开发需要数据库升级”或“正在做 A 到 B 的升级”时，才新增或继续维护目标版本增量 SQL。
- 不再新增长期维护的专题设计文档；需要沉淀的业务规则先合并进唯一规则文档。
- 开发或排查中遇到可复发问题时，补充到 `常见问题与错误记录.md`。
