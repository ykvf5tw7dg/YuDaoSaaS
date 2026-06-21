# Shop 本地重置脚本 Agent 指南

## 适用范围

本文件覆盖 `ruoyi-vue-pro/sql/mysql/shop/`。这里只保留本地测试重置工具；这些文件不随 `yudao-module-shop` 打包，不参与项目启动迁移。

## 文件地图

- `reset-shop-database.sql`：本地测试清库 SQL，会删除 Shop 菜单和所有 `shop_%` 表，让本地库回到可重新执行 V1.0 初始化的状态。
- `create-shop-schema-version.sql`：本地 reset 专用版本表 SQL，会创建 `shop_schema_version`，表结构需要和 `yudao-module-shop/framework/migration` 中的 Java 迁移器保持一致；不属于正式 V1.0 初始化脚本，不随应用启动自动执行。
- `reset-shop-database.ps1`：本地开发测试重置脚本，会读取本地数据源配置，先执行 `reset-shop-database.sql`，再执行 `yudao-module-shop/src/main/resources/db/shop/mysql/V1.0.0__init_shop_schema.sql`，然后执行 `create-shop-schema-version.sql` 并写入 `shop_schema_version` 的 `1.0.0` 成功记录。只能在本地测试时明确执行。
- 本目录不随 `yudao-module-shop` 打包，不参与项目启动迁移。这里的 `.sql` 和 `.ps1` 只能人工执行，不能被 Maven、Spring Boot 或 Java 迁移器自动调用。

V1.0 初始化脚本实际位于 `yudao-module-shop/src/main/resources/db/shop/mysql/V1.0.0__init_shop_schema.sql`，包含的核心业务表：

- `shop_category`
- `shop_product`
- `shop_member`
- `shop_point_rule`
- `shop_setting`
- `shop_member_point_record`
- `shop_sale_order`
- `shop_sale_order_item`
- `shop_supplier`
- `shop_purchase_order`
- `shop_purchase_order_item`
- `shop_purchase_payment_record`
- `shop_backup_record`
- `shop_backup_delete_record`
- `shop_restore_record`

备份恢复相关表当前口径：

- `shop_backup_record` 保存每次备份尝试的审计记录，包含 `schema_version`、`backup_format_version`、`content_hash`、`asset_count`、`asset_missing_count`、文件路径和状态；文件被手动从目录删除后记录仍保留。
- `shop_restore_record.backup_record_id` 允许为空；从旧根目录兼容文件或孤立 `.shopbak` 恢复时，恢复记录只保存真实 `file_path`。
- `shop_backup_delete_record` 只记录系统内删除或自动清理产生的删除审计；用户直接从本地目录删除文件不会产生删除记录。

## 迁移规则

- 默认把当前最新 Shop SQL 视为正在开发的脚本。当前初版阶段继续维护 `yudao-module-shop/src/main/resources/db/shop/mysql/V1.0.0__init_shop_schema.sql`，它只包含 Shop 业务表、Shop 默认配置、Shop 默认积分规则、Shop 菜单和按钮权限；`shop_schema_version` 由 Java 迁移器或本地 reset 脚本维护。
- `create-shop-schema-version.sql` 只服务本地 reset，目的是让 Windows PowerShell 5.1 执行入口脚本时不需要在 `.ps1` 源码中内联中文 SQL；该 SQL 文件可以保留中文 `COMMENT`。`reset-shop-database.ps1` 执行 SQL 文件时必须按 UTF-8 文件字节写入 `mysql` 标准输入，不能再通过 PowerShell 字符串管道传输完整 SQL，避免中文初始化数据被替换成问号。
- 后续只有用户明确说“后续开发需要数据库升级”或“正在做 A 到 B 的升级”时，才在 `yudao-module-shop/src/main/resources/db/shop/mysql/` 新增或继续维护目标版本运行时升级 SQL。
- SQL 例 1：当前最新脚本是 `V1.0.0__init_shop_schema.sql`，用户明确说“后续涉及 SQL 都直接更新 1.0.0 初始化结构”，则继续修改 `V1.0.0__init_shop_schema.sql`，不要新建 `V1.0.1`。
- SQL 例 2：当前最新脚本是 `V1.0.1__xxx.sql`，用户明确说“正在做 1.0.0 到 1.0.1 的升级”，则后续涉及 SQL 都继续维护 `V1.0.1__xxx.sql`，不要因为小改动新建 `V1.0.2`。
- 已经在共享环境、测试环境或生产环境成功执行并被 `shop_schema_version` 记录的脚本，不允许静默改写；后续变更必须进入更高版本脚本。
- 新升级脚本必须能被 `yudao-module-shop/framework/migration` 按版本顺序识别和执行。
- 已执行脚本通过版本号、脚本名、checksum 记录，不允许重复执行或静默改写历史脚本。
- 开源底座数据库升级独立处理，不放入 Shop 迁移链。

## 数据安全硬约束

- 自动升级不得清空、覆盖、重算或误改已有业务数据。
- 自动升级脚本禁止 `DROP TABLE`、`DROP DATABASE`、`TRUNCATE TABLE`、删除字段、无 WHERE 的 `DELETE`、无 WHERE 的 `UPDATE`。
- 新增字段优先允许为空或给安全默认值，避免影响旧数据。
- 风险升级必须先备份并要求人工确认，不能在生产启动时静默执行。
- `reset-shop-database.ps1` 包含删除动作，只能用于本地测试清库，不能作为生产维护脚本。
- 不要把 `reset-shop-database.sql`、`create-shop-schema-version.sql`、`reset-shop-database.ps1` 或其他测试清库、手工修复、临时 SQL 脚本移动到 `src/main/resources`；resources 内只允许放 Shop 初始化/升级链路需要自动执行的正式 SQL。

## 菜单和权限

- Shop 菜单插入 `system_menu`，组件路径必须和前端 `src/views/shop/**/index.vue` 对齐。
- 权限码统一使用 `shop:资源:动作`。
- 新增后端接口时，必须同步：
  - SQL 菜单或按钮权限。
  - 后端 `@PreAuthorize`。
  - 前端 `v-hasPermi`。
  - `docs/商品后台管理系统-规则与E2E设计.md` 中对应模块的数据来源和 E2E 判定口径。

## 本地测试清库

建议先用 `-DryRun` 预览目标数据库、配置文件、reset SQL、版本表 SQL 和 V1.0 初始化脚本路径；`-DryRun` 不会真正清库：

```powershell
cd E:\test\shop\ruoyi-vue-pro
.\sql\mysql\shop\reset-shop-database.ps1 -DryRun
```

确认目标数据库是本地测试库后，再执行重置。Windows PowerShell：

```powershell
cd E:\test\shop\ruoyi-vue-pro
.\sql\mysql\shop\reset-shop-database.ps1 -Force
```

Windows CMD：

```cmd
cd /d E:\test\shop\ruoyi-vue-pro
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\sql\mysql\shop\reset-shop-database.ps1 -Force
```

Linux/macOS PowerShell 7：

```bash
cd /path/to/ruoyi-vue-pro
pwsh ./sql/mysql/shop/reset-shop-database.ps1 -Force
```

Linux/macOS 执行前需要安装 PowerShell 7、MySQL 客户端，并确保 `mysql` 命令在 `PATH` 中；如果不在 `PATH`，使用 `-MysqlExe /path/to/mysql` 指定客户端路径。

通用参数：

- `-Force`：跳过输入数据库名确认，适合明确的本地测试库。
- `-DryRun`：只打印目标数据库、配置文件、reset SQL、版本表 SQL 和初始化脚本信息，不真正清库。
- `-ConfigPath <path>`：指定要读取的数据源配置文件，默认读取 `yudao-server/src/main/resources/application-local.yaml`。
- `-MysqlExe <path>`：指定 MySQL 客户端路径。
- `-AllowNonLocalhost`：允许重置非本机 MySQL。默认禁止非 localhost，避免误删远程数据。

执行前确认连接的是本地 MySQL。脚本会读取配置文件中的数据库连接，默认只允许 `127.0.0.1`、`localhost` 或 `::1`；如果配置文件指向非本机地址，必须显式传入 `-AllowNonLocalhost`。

实际执行顺序：

1. 执行 `reset-shop-database.sql`，删除 Shop 菜单和所有 `shop_%` 表。
2. 执行 `yudao-module-shop/src/main/resources/db/shop/mysql/V1.0.0__init_shop_schema.sql`，重建 Shop 表、菜单、权限、默认配置和默认积分规则。
3. 执行 `create-shop-schema-version.sql`，重建 `shop_schema_version`。
4. 根据 V1.0 初始化脚本文件名和 SHA-256 写入 `1.0.0` 成功记录。

`mysql: [Warning] Using a password on the command line interface can be insecure.` 是 MySQL 客户端对命令行密码的固定警告；本地 reset 出现该警告不代表执行失败，是否失败以脚本退出码和错误信息为准。
