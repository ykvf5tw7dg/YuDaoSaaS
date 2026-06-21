# Shop 后端模块 Agent 指南

## 适用范围

本文件覆盖 `ruoyi-vue-pro/yudao-module-shop/`。这是当前后端业务开发主目录。

## 模块职责

`yudao-module-shop` 是线下门店商品后台管理系统的独立后端模块，包含：

- 商品分类、商品信息和商品图片。
- 会员、积分规则、积分流水。
- 购物车结算、出售订单、订单取消、库存回退、积分回退。
- 进货记录、供应商、供应商欠款和还款。
- 仪表盘汇总、趋势、库存预警。
- 数据备份、数据恢复、备份删除记录。
- Shop 数据库版本检查、后续升级能力、危险 SQL 校验。
- 进货和供应商等敏感模块的二次访问校验。

## 目录地图

- `src/main/java/cn/iocoder/yudao/module/shop/controller/admin/`：管理后台 REST 接口，按业务域分包。
- `controller/admin/**/vo/`：请求和响应 VO。新增分页查询 VO 继承 `PageParam`。
- `service/`：业务接口和实现。事务、幂等、跨表一致性写在 Service Impl。
- `dal/dataobject/`：数据库 DO，和 `shop_` 表一一对应。
- `dal/mysql/`：MyBatis-Plus Mapper，普通分页和 CRUD 优先放这里。
- `enums/`：状态枚举、业务类型枚举、错误码。
- `framework/migration/`：提供 Shop 启动时数据库检查、首次初始化、后续升级、危险 SQL 校验和结构一致性校验。
- `framework/job/`：Shop 默认定时任务同步器，负责旧库启动时补齐缺失的 `shop*Job` 并同步到 Quartz。
- `framework/security/`：`@ShopSensitiveAccess`、请求头校验和敏感访问切面。
- `job/`：Shop 自有 Quartz `JobHandler`，包括自动备份、过期备份文件清理、API 日志清理、操作/登录日志清理、备份/删除/恢复记录日志清理。
- `framework/web/`：Shop Web 配置，例如商品图片访问相关配置。
- `src/main/resources/db/shop/mysql/`：Shop 模块随应用打包的数据库脚本目录；当前 `V1.0.0__init_shop_schema.sql` 用于新环境首次创建 Shop 表、默认配置、默认积分规则、Shop 菜单和按钮权限，后续明确进入升级阶段才新增增量 SQL。
- `../sql/mysql/shop/`：本地测试重置工具目录；`reset-shop-database.sql` 和 `reset-shop-database.ps1` 只用于清空本地 Shop 表和菜单后重新执行 V1.0 初始化，不参与项目启动。
- `src/test/java/.../shop/`：Shop 单元测试和框架测试。

## 业务域路由

- 分类：`controller/admin/category`、`service/category`、`dal/*/category`。
- 商品：`controller/admin/product`、`service/product`、`dal/*/product`、`ShopProductPictureStorage`。
- 会员：`controller/admin/member`、`service/member`、`dal/*/member`。
- 积分：`controller/admin/point`、`service/point`、`dal/*/point`。
- 出售订单：`controller/admin/sale`、`service/sale`、`dal/*/sale`。
- 进货：`controller/admin/purchase`、`service/purchase`、`dal/*/purchase`。
- 供应商：`controller/admin/supplier`、`service/supplier`、`dal/*/supplier`。
- 设置：`controller/admin/setting`、`service/setting`、`dal/*/setting`。
- 仪表盘：`controller/admin/dashboard`、`service/dashboard`。
- 备份恢复：`controller/admin/security`、`service/security`、`dal/*/security`。
- 迁移：`framework/migration`。
- 敏感访问：`framework/security`。

## 备份恢复目录与职责

备份恢复采用“记录归记录、文件归文件”：

- `shop_backup_record`、`shop_restore_record` 只做审计日志，不能因为磁盘文件被删除而删除历史记录。
- 备份文件列表扫描磁盘真实存在的 `.shopbak`，恢复和删除备份文件都必须基于真实文件路径。
- 新备份统一写入 `shop-backups/{manual,auto,before-restore}/yyyy-MM/*.shopbak`；旧根目录 `.shopbak` 仅兼容读取和列表展示，新代码不再写根目录。
- `.sql` 手工修复脚本不是标准备份包，不进入备份文件列表，也不能作为恢复源。
- 系统自动清理只删除过期 `.shopbak` 文件并写 `shop_backup_delete_record`，不得删除备份记录。
- 系统自动清理即使没有删除任何 `.shopbak` 文件，也必须写一条 `shop_backup_delete_record(source=20,file_count=0,file_list=[])`，作为备份文件删除日志和调度审计。
- 恢复前自动备份按内容 hash 去重；已有同内容且文件存在的备份时复用，不重复生成文件。
- 备份 manifest/记录必须保存备份文件格式版本、Shop 数据库版本、来源、年月、内容 hash、文件大小和图片资产统计。

运行时目录结构：

```text
shop-backups/
├─ manual/yyyy-MM/*.shopbak
├─ auto/yyyy-MM/*.shopbak
├─ before-restore/yyyy-MM/*.shopbak
├─ quarantine/product-picture/yyyy-MM/restore-*/
├─ quarantine/overwritten/yyyy-MM/restore-*/
└─ tmp/restore-*/
```

恢复版本策略：

- 备份文件格式版本高于当前程序支持版本时禁止恢复。
- 当前阶段只允许恢复和当前 Shop schema version 一致的备份；低版本或高版本备份只允许后续通过只读解密查看能力预览内容，不允许直接替换当前库。
- 商品图片随备份包保存；恢复时补齐图片，恢复后不再被数据库引用或被覆盖的旧图片移动到 `quarantine`，不要直接删除。

## Clean Code 约束

- Controller 只做参数接收、权限声明、调用 Service、VO 转换；不要在 Controller 写业务事务。
- Service Impl 中先校验再写库；跨表写操作必须使用事务。
- 出售订单创建必须保存商品名称、图片、分类、售价、实际单价等快照。
- 积分流水必须保存规则编号、规则名称、比例、舍入方式、实付金额和规则快照。
- 取消出售订单必须幂等防重，回退库存和积分不能按当前规则重算。
- 进货付款、供应商欠款、取消进货必须保持供应商欠款一致。
- 进货、供应商等敏感模块的菜单可见性、按钮可见性和接口功能权限完全交给角色管理；敏感访问密码只做已有角色权限后的二次确认，不能替代 `@PreAuthorize`。
- 敏感模块不能只靠前端隐藏；后端 Controller 或方法必须加 `@ShopSensitiveAccess`，同时保留 `@PreAuthorize`。
- 进货、供应商等敏感模块访问密码从 `shop.security.sensitive-password` 配置读取，当前开发默认写在 `yudao-server/src/main/resources/application.yaml` 为 `2026`；不要在前端硬编码正确密码。
- 错误通过 `ErrorCodeConstants` 声明，使用 `ServiceExceptionUtil.exception(...)` 抛出。
- 金额使用 `BigDecimal`；库存当前使用整数件口径时保持 `Integer`，不要混用小数库存。
- 普通 CRUD Mapper 使用 `BaseMapperX`、`LambdaQueryWrapperX`、`PageResult`。
- 当前阶段新增表字段、菜单、权限和默认数据必须同步到 `src/main/resources/db/shop/mysql/V1.0.0__init_shop_schema.sql`、前端 VO 和 `docs/商品后台管理系统-规则与E2E设计.md`。
- Shop 不再提供自有文档、基础设施、配置、字典、操作日志、登录日志和定时任务 Controller；这些页面与接口直接复用底座 System/Infra。
- Shop 默认定时任务仍写入底座 `infra_job`，由底座定时任务页面维护；清理任务过期时间从 `handler_param` 读取，天数用 `retentionDays=N`，月份用 `retentionMonths=N`。
- `ShopJobStartupScheduler` 只能补齐缺失的 `shop*Job` 和空 `handler_param` 默认值，不能覆盖管理员已修改的 cron 或非空 `handler_param`。
- `shop.database.auto-init.enabled` 默认开启：没有任何 `shop_` 表时执行 V1.0 初始化；已有 `shop_schema_version` 时只执行缺失版本；已有 Shop 表但没有版本表时中止启动，禁止覆盖旧数据。
- 默认把当前最新 Shop SQL 视为正在开发的脚本。除非用户明确说“后续开发需要数据库升级”或“正在做 A 到 B 的升级”，否则继续修改当前最新脚本，不要新增或切换到下一个版本脚本。
- SQL 例 1：当前最新脚本是 `V1.0.0__init_shop_schema.sql`，用户明确说“后续涉及 SQL 都直接更新 1.0.0 初始化结构”，则继续修改 `V1.0.0__init_shop_schema.sql`，不要新建 `V1.0.1`。
- SQL 例 2：当前最新脚本是 `V1.0.1__xxx.sql`，用户明确说“正在做 1.0.0 到 1.0.1 的升级”，则后续涉及 SQL 都继续维护 `V1.0.1__xxx.sql`，不要因为小改动新建 `V1.0.2`。
- 已经在共享环境、测试环境或生产环境成功执行并被 `shop_schema_version` 记录的脚本，不允许静默改写；后续变更必须进入更高版本脚本。升级脚本只表达相邻 Shop 版本之间的增量，不管理开源底座升级。
- 自动初始化和升级都不得清空、覆盖、重算或误改已有业务数据；`sql/mysql/shop/reset-shop-database.*` 只能本地测试手工执行。

## 测试建议

已有测试覆盖方向：

- 分类、商品图片、会员、积分规则、出售订单、进货订单、仪表盘。
- 备份、恢复、加密、敏感访问。
- 数据库迁移脚本解析、迁移服务、危险 SQL。

优先运行：

```powershell
cd E:\test\shop\ruoyi-vue-pro
D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-module-shop -am test
```

编译联动服务：

```powershell
cd E:\test\shop\ruoyi-vue-pro
D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-server -am -DskipTests compile
```

## 可借鉴后端能力

- 文件上传和文件配置：优先看 `yudao-module-infra` 的 `FileController`、`FileApi`、文件配置相关 Service。
- 管理员、角色、菜单、权限：看 `yudao-module-system` 的 Auth、User、Role、Menu、Permission Controller 和 Service。
- 采购、供应商、库存：参考 `yudao-module-erp` 和 `yudao-module-wms` 的模型和 Mapper 写法，不直接耦合到它们的主流程。
- 会员积分：参考 `yudao-module-member`，但 Shop 积分规则和订单回退逻辑保持模块内闭环。
