# Shop 工作区 Agent 知识入口

## 适用范围

本文件覆盖 `E:\test\shop` 整个工作区。进入子目录后，优先继续读取该目录下更近的 `AGENTS.md`，以减少一次性加载上下文。

当前工作区根目录不是 Git 仓库，下面有两个独立仓库：

- `ruoyi-vue-pro/`：后端仓库，基于 `master-jdk17` 路线开发，当前开发分支为 `my_first_jdk17`。
- `yudao-ui-admin-vue3/`：前端仓库，基于 `master` 路线开发，当前开发分支为 `my_first`。

未经用户明确要求，不要切换分支、重置分支或把两个仓库合并成一个 Git 仓库。

## 代码地图

- `docs/`：Shop 业务规格、E2E 设计和常见问题资料。新窗口先读 `docs/README.md`、`docs/商品后台管理系统-规则与E2E设计.md` 和 `docs/常见问题与错误记录.md`；不再维护多份 PRD、设计、数据库、接口和历史计划资料。
- `ruoyi-vue-pro/`：后端 Spring Boot 多模块工程，基于 ruoyi-vue-pro。当前实际开发在 `yudao-module-shop/`，底座能力来自 `yudao-module-system/` 和 `yudao-module-infra/`。
- `ruoyi-vue-pro/yudao-module-shop/`：线下门店商品后台管理系统后端模块，承载商品、分类、会员、积分、购物车出售、进货、供应商、仪表盘、备份恢复、数据库版本检查与后续升级能力。
- `ruoyi-vue-pro/yudao-module-shop/src/main/resources/db/shop/mysql/`：Shop 模块随应用打包的数据库脚本目录；当前 `V1.0.0__init_shop_schema.sql` 用于新环境首次创建 Shop 表、默认配置、默认积分规则、Shop 菜单和按钮权限，后续明确进入升级阶段才新增 `V1.1.0`、`V1.2.0` 等增量 SQL。
- `ruoyi-vue-pro/sql/mysql/shop/`：Shop 本地测试重置工具目录；`reset-shop-database.ps1` 负责读取本地数据源配置并编排重置流程，`reset-shop-database.sql` 负责清空 Shop 菜单和 `shop_%` 表，`create-shop-schema-version.sql` 负责重建 `shop_schema_version`，只用于本地清空 Shop 表和菜单后重新执行 V1.0 初始化，不能用于生产。
- `ruoyi-vue-pro/shop-backups/`：Shop 备份恢复运行时文件根目录，按来源和年月存放 `.shopbak`，并保存恢复图片隔离区和临时恢复目录；属于运行数据，不纳入代码变更。
- `yudao-ui-admin-vue3/`：前端 Vue3 + Vite + Element Plus 管理后台工程。
- `yudao-ui-admin-vue3/src/api/shop/`：Shop 前端 API 封装。
- `yudao-ui-admin-vue3/src/views/shop/`：Shop 管理后台页面。
- `yudao-ui-admin-vue3/src/hooks/web/useShop*.ts`、`yudao-ui-admin-vue3/src/utils/shop*.ts`：Shop 页面复用的刷新、敏感访问、图片、展示、备份等前端工具。
- `ruoyi-vue-pro/shop-e2e/`：Shop 管理后台端到端测试目录；测试脚本、用例清单、中文报告生成器和执行报告都放在这里。
- `ruoyi-vue-pro/shop-e2e/reports/yyyyMMdd-HHmmss/`：每次端到端测试执行报告目录，包含中文总页、JSON 汇总、Playwright 原始结果、失败原因、trace 和截图等产物；属于本地运行产物，不纳入代码变更。

忽略或谨慎进入：`node_modules/`、`dist/`、`target/`、运行日志 `*.log`、临时备份目录、生成产物。

## 总入口和命令索引

需要查看项目结构、基线分支、后端启动、前端启动、E2E 执行、本地 reset、关键开发限制时，先读 `docs/README.md`。该文件是人和 AI 都能使用的总览入口；本文件负责强制 AI 按路由和限制执行。

## 知识路由

遇到需求不清或需要确认业务口径：

- 先读 `docs/README.md`。
- 当前业务规格、模块流程、界面数据来源、操作后预期变化和 E2E 判定口径读 `docs/商品后台管理系统-规则与E2E设计.md`。
- 遇到已知问题、编码、reset、SQL、备份、类型检查等排查场景，读 `docs/常见问题与错误记录.md`，并把可复发的新问题补进去。

遇到后端实现问题：

- 先读 `ruoyi-vue-pro/AGENTS.md`。
- Shop 业务实现读 `ruoyi-vue-pro/yudao-module-shop/AGENTS.md`。
- 数据库启动检查、首次初始化和后续升级读 `ruoyi-vue-pro/yudao-module-shop/AGENTS.md` 和 `ruoyi-vue-pro/yudao-module-shop/src/main/resources/db/shop/mysql/`；本地测试清库工具读 `ruoyi-vue-pro/sql/mysql/shop/AGENTS.md`。
- 公共登录、角色、菜单、权限、日志参考 `ruoyi-vue-pro/yudao-module-system/`。
- 文件上传、接口文档、定时任务、配置、访问日志参考 `ruoyi-vue-pro/yudao-module-infra/`。

遇到前端实现问题：

- 先读 `yudao-ui-admin-vue3/AGENTS.md`，再读 `yudao-ui-admin-vue3/src/AGENTS.md`。
- Shop API 封装读 `yudao-ui-admin-vue3/src/api/shop/AGENTS.md`。
- Shop 页面和交互读 `yudao-ui-admin-vue3/src/views/shop/AGENTS.md`。
- 动态菜单、登录鉴权、路由生成读 `src/permission.ts`、`src/store/modules/user.ts`、`src/store/modules/permission.ts`、`src/utils/routerHelper.ts`。

术语触发路由：

| 术语或场景 | 风险提示 | 必读资料 |
| --- | --- | --- |
| 多租户、tenant、租户隔离、测试租户 | 可能影响所有查询、仪表盘、备份恢复和 E2E 数据口径 | `docs/商品后台管理系统-规则与E2E设计.md`、`ruoyi-vue-pro/yudao-module-shop/AGENTS.md` |
| 角色、菜单、权限、按钮权限、完整系统备份、完整系统恢复 | 可见性和接口能力必须由角色权限控制，不能只靠前端隐藏 | `docs/商品后台管理系统-规则与E2E设计.md`、`yudao-module-shop/src/main/resources/db/shop/mysql/V1.0.0__init_shop_schema.sql` |
| 备份、恢复、`.shopbak`、恢复前备份、备份文件删除 | 涉及租户范围、系统级记录、文件真实存在性和图片资产隔离 | `docs/商品后台管理系统-规则与E2E设计.md`、`docs/常见问题与错误记录.md` |
| schema version、初始化 SQL、升级 SQL、checksum、reset | 误改已执行脚本或危险 SQL 可能破坏已有数据 | `ruoyi-vue-pro/yudao-module-shop/AGENTS.md`、`ruoyi-vue-pro/sql/mysql/shop/AGENTS.md` |
| 购物车、结算、实际付款金额、库存、积分、取消订单 | 必须保持库存、积分流水、订单快照和界面显示一致 | `docs/商品后台管理系统-规则与E2E设计.md` |
| 进货、供应商、欠款、敏感访问密码 | 角色权限和敏感密码是两层控制，欠款、库存、付款必须事务一致 | `docs/商品后台管理系统-规则与E2E设计.md`、`yudao-ui-admin-vue3/src/views/shop/AGENTS.md` |
| 仪表盘、统计、趋势、预警 | 手写 SQL 必须显式按当前租户过滤，不能混入其他租户数据 | `docs/商品后台管理系统-规则与E2E设计.md` |
| 定时任务、自动备份、日志清理、handler_param | Shop 任务复用底座 Infra 定时任务，不自建页面；用户自定义 cron 不能被覆盖 | `docs/商品后台管理系统-规则与E2E设计.md` |

非平凡改动动手前，应先在思路中明确任务类型、已读取的规则文档、识别到的权限/数据/租户边界和计划执行的验证命令；需求很小且上下文明确时可简化，但不能跳过高风险边界判断。

## 逻辑视图

Shop 是独立业务模块，不以 ERP、WMS、Member、Mall、MES 为主业务改造对象。

后端逻辑分层：

- System 底座：管理员、角色、菜单、权限、登录日志、操作日志。
- Infra 底座：文件上传、接口文档、定时任务、系统配置、访问日志、错误日志。
- Shop 模块：`controller/admin` 暴露管理后台接口，`service` 放事务和业务规则，`dal/dataobject` 映射表，`dal/mysql` 放 MyBatis-Plus Mapper，`framework/migration` 做数据库自检和版本迁移，`framework/security` 做敏感模块二次访问校验。
- SQL：当前初版 `shop_` 表结构、Shop 菜单、权限、默认配置、默认积分规则集中在 `yudao-module-shop/src/main/resources/db/shop/mysql/V1.0.0__init_shop_schema.sql`；本地 reset 工具在 `sql/mysql/shop/`。

前端逻辑分层：

- `src/api/shop/<domain>/index.ts`：定义 VO 和请求方法。
- `src/views/shop/<domain>/index.vue`：承载页面、查询、分页、权限按钮、弹窗或工作台流程。
- `src/hooks/web/useShop*.ts` 与 `src/utils/shop*.ts`：抽出 Shop 通用刷新、敏感访问、展示格式化和图片 URL 处理。
- 后端 `system_menu` 返回动态路由，前端页面路径必须和 SQL 菜单组件路径一致。

## 场景视图

商品与分类：

- 后端看 `ShopCategoryController`、`ShopProductController`、对应 Service/Mapper/DO。
- 前端看 `src/api/shop/category`、`src/api/shop/product`、`src/views/shop/category`、`src/views/shop/product`。
- 商品图片上传走 Shop 商品接口，底层可借 Infra 文件能力或现有 `ShopProductPictureStorage`。

购物车、出售记录、会员积分：

- 后端看 `ShopSaleOrderServiceImpl`、`ShopSaleOrderController`、`ShopMemberServiceImpl`、`ShopMemberPointRecordServiceImpl`、`ShopPointRuleServiceImpl`。
- 关键规则是订单明细保存商品和会员快照，结算使用实际付款单价，积分流水保存当时规则快照，取消订单按原订单积分回退。
- 前端看 `src/views/shop/cart`、`src/views/shop/sale-order`、`src/views/shop/member`、`src/views/shop/point-record`、`src/views/shop/point-rule`。

进货和供应商：

- 后端看 `ShopPurchaseOrderController`、`ShopSupplierController`、`ShopPurchaseOrderServiceImpl`、`ShopSupplierServiceImpl`。
- 进货、供应商的菜单可见性、按钮可见性和接口功能权限完全交给角色管理；敏感访问密码只做已有角色权限后的二次确认，不能替代角色权限。
- 进货、供应商属于敏感模块，后端必须有 `@ShopSensitiveAccess` 和权限码兜底，不能只靠前端隐藏。
- 前端看 `src/views/shop/purchase-order`、`src/views/shop/supplier`、`useShopSensitiveAccess`、`shopSensitiveAccess`。

数据安全：

- 后端看 `ShopBackupController`、`ShopRestoreController`、`ShopBackupServiceImpl`、`ShopRestoreServiceImpl`、`ShopBackupCrypto`。
- 前端看 `src/views/shop/backup`、`src/views/shop/restore`、`src/api/shop/backup`、`src/api/shop/restore`。
- 版本检查、首次初始化和后续升级看 `framework/migration` 与 `yudao-module-shop/src/main/resources/db/shop/mysql`；本地测试重置看 `sql/mysql/shop/reset-shop-database.ps1`、`reset-shop-database.sql` 和 `create-shop-schema-version.sql`。
- 备份恢复采用“记录归记录、文件归文件”：`shop_backup_record` 和 `shop_restore_record` 只做审计日志；租户页面的备份记录、恢复记录、备份文件列表和备份文件删除记录只展示当前租户可见数据；备份文件列表必须扫描磁盘真实存在且能匹配当前租户可见备份记录的 `.shopbak`，恢复和删除文件只能从当前租户可见真实文件列表发起。
- 新备份文件写入 `shop-backups/{manual,auto,before-restore}/yyyy-MM/*.shopbak`；旧根目录 `.shopbak` 只兼容扫描，不再写新文件；`.sql` 手工修复脚本不进入备份文件列表。
- 恢复图片资产时只补齐和隔离，不直接删除旧图片：不再引用的图片进入 `shop-backups/quarantine/product-picture/yyyy-MM/restore-*`，覆盖前旧文件进入 `shop-backups/quarantine/overwritten/yyyy-MM/restore-*`，临时解包目录为 `shop-backups/tmp/restore-*`。

管理系统和定时任务：

- Shop 不再自建文档、基础设施、配置管理、字典管理、操作日志、登录日志和定时任务页面；这些能力直接进入底座 System/Infra 已有页面查看和维护。
- 后端定时任务看 `ShopJobStartupScheduler`、`framework/job/ShopJobParamUtils` 和 `shop/job/*Job`。
- Shop 定时任务记录存放在底座 `infra_job`，管理员通过底座定时任务页面按 `handler_name` 搜索 `shop*Job`，调度日志直接走底座 `infra_job_log` 页面。
- 默认 Shop 定时任务由当前 `V1.0.0__init_shop_schema.sql` 初始化，并由 `ShopJobStartupScheduler` 在旧库启动时补齐缺失任务；已有任务的用户自定义 cron 和非空 `handler_param` 不应被启动同步覆盖。
- Shop 清理任务的过期时间写在底座定时任务的 `handler_param`：天数用 `retentionDays=N`，月份用 `retentionMonths=N`。
- 当前默认任务包括：`shopAutoBackupJob`、`shopAccessLogCleanJob`、`shopErrorLogCleanJob`、`shopBackupCleanupJob`、`shopOperateLogCleanJob`、`shopLoginLogCleanJob`、`shopBackupRecordCleanJob`、`shopBackupDeleteRecordCleanJob`、`shopRestoreRecordCleanJob`。
- `shopBackupCleanupJob` 即使没有删除任何备份文件，也必须写一条 `shop_backup_delete_record(source=20,file_count=0,file_list=[])`，作为备份文件删除日志和调度审计。

仪表盘：

- 后端看 `ShopDashboardController`、`ShopDashboardServiceImpl`。
- 前端看 `src/views/shop/dashboard` 和 `src/api/shop/dashboard`。

## 开发约束

- 不要把 Shop 核心业务散改到 ERP、WMS、Member、Mall、MES；这些模块优先作为参考和能力库。
- 后端表统一用 `shop_` 前缀，接口统一在 `/admin-api/shop/**` 下暴露，Controller 内部 `@RequestMapping` 使用 `/shop/**`。
- 权限统一用 `shop:资源:动作`，SQL 菜单、前端 `v-hasPermi`、后端 `@PreAuthorize` 必须一致。
- 普通 CRUD 和分页优先使用 MyBatis-Plus：`BaseMapperX`、`LambdaQueryWrapperX`、`PageParam`、`PageResult`。
- 涉及库存、积分、进货付款、取消订单、备份恢复记录的写操作必须后端事务化，不能只在前端拼状态。
- 订单、积分、进货等历史追溯字段必须保存快照；积分规则变更不能影响历史订单。
- 数据库初始化和升级不得清空、覆盖、重算或误改已有业务数据。自动升级脚本禁止危险 SQL；测试清库只能使用明确的 reset 脚本。
- 当前 `V1.0.0__init_shop_schema.sql` 放在 `ruoyi-vue-pro/yudao-module-shop/src/main/resources/db/shop/mysql/`，项目启动时用于首次创建 Shop 结构；它必须只包含 Shop 表、Shop 菜单、权限、默认配置和默认积分规则，不得管理开源底座结构。
- `shop.database.auto-init.enabled` 默认开启；没有 Shop 表时执行 V1.0 初始化，有 `shop_schema_version` 后只执行缺失的新版本 SQL。
- 已有 `shop_` 表但没有 `shop_schema_version` 时，启动必须失败并要求人工处理，不能自动覆盖已有数据。
- `shop.database.auto-init.fail-on-dangerous-sql` 默认开启；自动初始化和升级必须拦截 `DROP`、`TRUNCATE`、删除字段、无 WHERE 的 `DELETE` 和无 WHERE 的 `UPDATE` 等危险 SQL。
- 默认把当前最新 Shop SQL 视为正在开发的脚本；只有用户明确说“后续开发需要数据库升级”或“正在做 A 到 B 的升级”时，才新增或继续维护目标版本增量 SQL。
- SQL 例 1：当前最新脚本是 `V1.0.0__init_shop_schema.sql`，用户明确说“后续涉及 SQL 都直接更新 1.0.0 初始化结构”，则继续修改 `V1.0.0__init_shop_schema.sql`，不要新建 `V1.0.1`。
- SQL 例 2：当前最新脚本是 `V1.0.1__xxx.sql`，用户明确说“正在做 1.0.0 到 1.0.1 的升级”，则后续涉及 SQL 都继续维护 `V1.0.1__xxx.sql`，不要因为小改动新建 `V1.0.2`。
- 已经在共享环境、测试环境或生产环境成功执行并被 `shop_schema_version` 记录的脚本，不允许静默改写；后续变更必须进入更高版本脚本。升级 SQL 只表达相邻 Shop 版本之间的增量。
- 当前本地开发阶段如果仍在维护 `V1.0.0__init_shop_schema.sql`，但本地库已有 `shop_schema_version.version=1.0.0` 成功记录并因脚本继续修改出现 checksum 不一致，不要擅自新增 `V1.0.1`；按用户确认的本地处理方式，重跑 reset 或仅对齐本地版本表中 `1.0.0` 的 checksum，保持当前数据库版本仍为 `1.0.0`。
- `ruoyi-vue-pro/sql/mysql/shop/reset-shop-database.sql`、`create-shop-schema-version.sql` 和 `reset-shop-database.ps1` 只用于本地测试清库和重建 Shop 测试数据，不能被生产启动流程自动调用。
- 敏感模块访问密码当前开发配置为 `shop.security.sensitive-password=2026`；前端和 E2E 可以提示或默认输入 `2026`，但前端代码不能硬编码正确密码，必须只收集用户输入并通过请求头传给后端。
- 备份密码优先使用数据库密码或 `shop.security.backup-password`，不能复用进货/供应商敏感访问密码。
- 备份记录以 `shop_backup_record` 为准；系统自动备份必须写 `source=10` 的系统级记录，通常为 `tenant_id=0`，用于灾备和迁移审计；租户页面不能混入系统级记录或其他租户记录。用户只能删除当前租户可见且 `source=20` 的手动备份，新目录下缺失当前租户可见数据库记录的备份文件视为异常态，不在租户文件列表展示，也不能通过手工路径恢复或删除。
- Shop 前端功能新增、路由变更、权限按钮变更、备份恢复流程变更时，必须同步维护 `ruoyi-vue-pro/shop-e2e/tests/cases/`、`ruoyi-vue-pro/shop-e2e/tests/specs/` 和 `ruoyi-vue-pro/shop-e2e/tests/用例清单/` 中对应模块用例，确保后续回归报告能覆盖新增行为。
- 后续任何 Shop 业务场景变更、新需求设计、规则口径调整或用户明确要求“把某场景补充到端到端用例”时，都必须同步补充或更新端到端用例和测试脚本：先在 `shop-e2e/tests/cases/` 描述中文步骤和预期，再在 `shop-e2e/tests/specs/` 落地可执行 Playwright 脚本，最后同步 `shop-e2e/tests/用例清单/Shop-E2E-测试用例清单.md`；涉及跨模块后果的场景必须覆盖数据联动断言和测试数据清理。
- 备份恢复结构、目录策略、业务规则、页面数据来源或 E2E 判定口径变更时，必须同步维护 `docs/商品后台管理系统-规则与E2E设计.md`；只有代码路由、目录职责或开发限制变化时才同步维护本文件和相关子目录 `AGENTS.md`。
- 所有列表页必须有搜索、刷新、重置和分页；新增、编辑、删除、取消、还款、调积分、备份、恢复成功后自动刷新当前数据。
- 管理后台 UI 保持工具型和可扫描，不做营销页式布局。
- 不要删除上游未启用模块；是否启用模块通过 POM、配置、菜单和权限控制。
- 工作区有未提交改动时，只改任务相关文件，不执行 `git reset --hard`、`git checkout --` 等覆盖性命令。

## 编译与测试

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

如果需要先重新打包，再运行：

```powershell
cd E:\test\shop\ruoyi-vue-pro
$serverPid = (Get-NetTCPConnection -LocalPort 48080 -State Listen -ErrorAction SilentlyContinue).OwningProcess
if ($serverPid) { Stop-Process -Id $serverPid -Force }
D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-server -am -DskipTests package
java -jar .\yudao-server\target\yudao-server.jar --spring.profiles.active=local
```

重新打包 `yudao-server.jar` 前必须先停掉占用 `48080` 或正在运行旧 `yudao-server.jar` 的后端进程，否则 jar 文件会被 Windows 锁住，导致 Spring Boot repackage 无法重命名 `yudao-server.jar`，或启动后仍是旧代码。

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

默认访问 `http://localhost:3002`，默认租户和账号为 `测试 / admin / admin123`。不传 `-all` 或模块开关时脚本会提示选择全部或单模块；不传 `-SensitivePassword` 时脚本会提示输入进货/供应商访问密码，直接回车默认 `2026`。每次执行会在 `E:\test\shop\ruoyi-vue-pro\shop-e2e\reports\yyyyMMdd-HHmmss\` 生成中文报告、JSON、失败截图和 trace 等证据。

本地测试清空 Shop 业务数据：

```powershell
cd E:\test\shop\ruoyi-vue-pro
.\sql\mysql\shop\reset-shop-database.ps1 -Force
```

如果从 CMD 调用：

```cmd
cd /d E:\test\shop\ruoyi-vue-pro
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\sql\mysql\shop\reset-shop-database.ps1 -Force
```

执行前可先预览目标数据库和脚本路径，不真正清库：

```powershell
cd E:\test\shop\ruoyi-vue-pro
.\sql\mysql\shop\reset-shop-database.ps1 -DryRun
```

该脚本默认读取 `yudao-server/src/main/resources/application-local.yaml`，只允许重置 localhost 数据库；实际执行顺序为清空 Shop 菜单和 `shop_%` 表、执行 V1.0 初始化脚本、创建 `shop_schema_version`、写入 `1.0.0` 成功记录。

按任务类型选择最小验证集：

| 任务类型 | 最小验证 |
| --- | --- |
| 后端业务规则、事务、权限、租户隔离变更 | `D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-module-shop -am test`，必要时再编译 `yudao-server` |
| 数据库初始化、菜单权限、默认配置、定时任务变更 | 本地 reset 或校验初始化 SQL 后，运行 Shop 模块测试；涉及页面可见性时补 E2E |
| 前端页面、API 封装、路由、权限按钮变更 | `pnpm ts:check` 和 `pnpm build:local`；如项目已有无关类型错误，最终说明过滤后的相关结果 |
| 购物车结算、库存、积分、进货、供应商欠款等跨模块业务变更 | 后端 Shop 测试 + 对应 `shop-e2e` 场景；断言界面显示、数据库变化和跨页面联动 |
| 备份恢复、数据安全、文件目录策略变更 | 后端 Shop 测试 + 备份/恢复 E2E；验证真实 `.shopbak` 文件、审计记录、租户范围和恢复后数据 |
| 文档、AGENTS 或纯测试用例变更 | 不强制跑业务测试，但要检查相关文档路由、用例清单和命令是否仍一致 |

完成标准：

- 需求对应的代码、配置、SQL、文档或 E2E 用例已经同步修改；涉及新增能力和口径变化时，必须回写 `docs/商品后台管理系统-规则与E2E设计.md`。
- 已运行与任务风险匹配的最小验证集；确实无法运行时，最终回复必须说明原因、影响范围和建议补跑的命令。
- 最终回复包含修改摘要、关键文件、验证命令和结果、未验证项或剩余风险。
- 不包含无关格式化、无关重构、无关生成产物或对用户已有改动的覆盖。

## 如何借鉴已有能力

- 直接复用 System：管理员、角色、菜单、权限、登录日志、操作日志、字典。
- 直接复用 Infra：文件上传、接口文档、定时任务、系统配置、访问日志、错误日志。
- 参考 ERP：商品、供应商、采购、销售、库存和统计的建模方式，但不要把 Shop 主流程塞进 ERP。
- 参考 WMS：商品/SKU、库存流水、入库、出库、盘库设计；当前 Shop 先保持门店单库存模型。
- 参考 Member：会员和积分流水页面与模型；Shop 积分要自研，保证订单取消和积分回退在同一业务事务里。
- 参考 Mall：商品图片、SPU/SKU、订单详情、统计页面；当前不启用为线下门店主业务。
