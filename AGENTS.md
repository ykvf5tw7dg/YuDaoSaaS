# 后端仓库 Agent 指南

## 适用范围

本文件覆盖 `ruoyi-vue-pro/` 后端仓库。进入 `yudao-module-shop/`、`yudao-module-shop/src/main/resources/db/shop/`、`sql/mysql/shop/` 或 `shop-e2e/` 时继续读取更近的 `AGENTS.md`。

## 后端代码地图

- `pom.xml`：后端多模块聚合 POM。当前启用 `yudao-dependencies`、`yudao-framework`、`yudao-server`、`yudao-module-system`、`yudao-module-infra`、`yudao-module-shop`。
- `yudao-server/`：启动容器，入口是 `src/main/java/cn/iocoder/yudao/server/YudaoServerApplication.java`。`yudao-server/pom.xml` 当前引入 System、Infra、Shop。
- `yudao-module-shop/`：当前业务开发主目录，线下门店商品后台管理系统。
- `yudao-module-shop/src/main/resources/db/shop/mysql/`：Shop 模块随应用打包的数据库脚本目录。当前 `V1.0.0__init_shop_schema.sql` 用于新环境首次创建 Shop 表、默认配置、默认积分规则、Shop 菜单和按钮权限；后续只有用户明确要求“后续开发需要数据库升级”时，才新增 `V1.1.0`、`V1.2.0` 等增量 SQL。
- `sql/mysql/shop/`：Shop 本地测试重置工具目录；`reset-shop-database.ps1` 负责读取本地数据源配置并编排重置流程，`reset-shop-database.sql` 负责清空 Shop 菜单和 `shop_%` 表，`create-shop-schema-version.sql` 负责重建 `shop_schema_version`，只能用于本地测试，不能用于生产。
- `shop-e2e/`：Shop 管理后台端到端测试目录；用例、脚本、中文报告生成器和执行报告都放在这里。
- `yudao-module-system/`：管理员、角色、菜单、权限、登录日志、操作日志、字典等底座能力。
- `yudao-module-infra/`：文件上传、接口文档、定时任务、系统配置、访问日志、错误日志等底座能力。
- `yudao-module-erp/`、`yudao-module-wms/`、`yudao-module-member/`、`yudao-module-mall/`、`yudao-module-mes/`：代码存在但当前不是 Shop 主业务。默认不要启用或改造，除非任务明确要求。

## 运行时入口

- 后端端口：`48080`。
- 本地配置优先看 `yudao-server/src/main/resources/application-local.yaml`。
- 全局基础包配置在 `yudao-server/src/main/resources/application.yaml`，`yudao.info.base-package: cn.iocoder.yudao`。
- 启动类扫描 `${yudao.info.base-package}.server` 和 `${yudao.info.base-package}.module`。

## 开发约束

- Shop 后端新增能力优先放在 `yudao-module-shop`，不要把业务逻辑散改进 ERP/WMS/Member/Mall。
- Controller 对外路径使用 `/shop/**`，前端实际通过网关前缀 `/admin-api/shop/**` 访问。
- Controller 使用 `@Tag`、`@RestController`、`@RequestMapping`、`@Validated`、`@Operation`、`CommonResult.success(...)`。
- 写接口请求体使用 `@Valid @RequestBody`；分页查询使用 `PageParam` / `PageResult`。
- 权限必须加 `@PreAuthorize("@ss.hasPermission('shop:资源:动作')")`，并和 SQL 菜单、前端 `v-hasPermi` 保持一致。
- Service 负责事务、校验和状态流转；库存、积分、付款、取消、备份恢复必须使用 `@Transactional(rollbackFor = Exception.class)`。
- Mapper 普通 CRUD 使用 MyBatis-Plus；复杂统计或聚合可以使用 XML，但要保持参数和结果 VO 清晰。
- 表和字段要有中文 `COMMENT`；业务含义、金额单位、积分规则等关键 Java 字段和方法要有中文注释。
- 不要删除上游未启用模块；需要启用模块时同时检查根 POM、`yudao-server/pom.xml`、数据库表、菜单权限和前端页面。
- Shop 数据库启动自检默认开启：没有任何 `shop_` 表时执行 `classpath:db/shop/mysql/V1.0.0__init_shop_schema.sql`；已有 `shop_schema_version` 时只执行缺失版本；已有 Shop 表但没有版本表时中止启动，禁止覆盖旧数据。
- 默认把当前最新 Shop SQL 视为正在开发的脚本。当前阶段所有 Shop 表结构、菜单、权限、默认数据变化都同步维护 `yudao-module-shop/src/main/resources/db/shop/mysql/V1.0.0__init_shop_schema.sql`。除非用户明确说“后续开发需要数据库升级”或“正在做 A 到 B 的升级”，不要新增或切换到下一个版本脚本。
- SQL 例 1：当前最新脚本是 `V1.0.0__init_shop_schema.sql`，用户明确说“后续涉及 SQL 都直接更新 1.0.0 初始化结构”，则继续修改 `V1.0.0__init_shop_schema.sql`，不要新建 `V1.0.1`。
- SQL 例 2：当前最新脚本是 `V1.0.1__xxx.sql`，用户明确说“正在做 1.0.0 到 1.0.1 的升级”，则后续涉及 SQL 都继续维护 `V1.0.1__xxx.sql`，不要因为小改动新建 `V1.0.2`。
- 已经在共享环境、测试环境或生产环境成功执行并被 `shop_schema_version` 记录的脚本，不允许静默改写；后续变更必须进入更高版本脚本。
- 当前本地开发阶段如果仍在维护 `V1.0.0__init_shop_schema.sql`，但本地库已有 `shop_schema_version.version=1.0.0` 成功记录并因脚本继续修改出现 checksum 不一致，不要擅自新增 `V1.0.1`；按用户确认的本地处理方式，重跑 reset 或仅对齐本地版本表中 `1.0.0` 的 checksum，保持当前数据库版本仍为 `1.0.0`。
- `sql/mysql/shop/reset-shop-database.ps1`、`reset-shop-database.sql` 和 `create-shop-schema-version.sql` 只用于本地测试清库和重建，不参与 Spring Boot 启动迁移。
- 后续任何 Shop 业务场景变更、新需求设计、规则口径调整或用户明确要求“把某场景补充到端到端用例”时，都必须同步补充或更新端到端用例和测试脚本：先在 `shop-e2e/tests/cases/` 描述中文步骤和预期，再在 `shop-e2e/tests/specs/` 落地可执行 Playwright 脚本，最后同步 `shop-e2e/tests/用例清单/Shop-E2E-测试用例清单.md`；涉及跨模块后果的场景必须覆盖数据联动断言和测试数据清理。

## 编译与测试

编译后端服务：

```powershell
D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-server -am -DskipTests compile
```

运行后端服务：

```powershell
java -jar .\yudao-server\target\yudao-server.jar --spring.profiles.active=local
```

如果需要先重新打包，再运行：

```powershell
$serverPid = (Get-NetTCPConnection -LocalPort 48080 -State Listen -ErrorAction SilentlyContinue).OwningProcess
if ($serverPid) { Stop-Process -Id $serverPid -Force }
D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-server -am -DskipTests package
java -jar .\yudao-server\target\yudao-server.jar --spring.profiles.active=local
```

重新打包 `yudao-server.jar` 前必须先停掉占用 `48080` 或正在运行旧 `yudao-server.jar` 的后端进程；否则 Windows 会锁住 jar，导致 `spring-boot:repackage` 无法把 `yudao-server.jar` 重命名为 `.original`，或者后续验证仍命中旧进程。

运行 Shop 模块测试：

```powershell
D:\maven\apache-maven-3.9.12\bin\mvn.cmd -pl yudao-module-shop -am test
```

本地测试清空并重建 Shop 数据：

```powershell
cd E:\test\shop\ruoyi-vue-pro
.\sql\mysql\shop\reset-shop-database.ps1 -Force
```

从 CMD 调用时使用：

```cmd
cd /d E:\test\shop\ruoyi-vue-pro
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\sql\mysql\shop\reset-shop-database.ps1 -Force
```

执行前预览目标数据库和脚本路径：

```powershell
cd E:\test\shop\ruoyi-vue-pro
.\sql\mysql\shop\reset-shop-database.ps1 -DryRun
```

reset 脚本默认读取 `yudao-server/src/main/resources/application-local.yaml`，默认只允许 localhost 数据库。实际执行顺序为清空 Shop 菜单和 `shop_%` 表、执行 V1.0 初始化脚本、执行 `create-shop-schema-version.sql`、写入 `1.0.0` 成功记录。

运行 Shop 端到端测试：

```powershell
cd E:\test\shop\ruoyi-vue-pro\shop-e2e
.\run-shop-e2e.ps1 -all
```

默认访问 `http://localhost:3002`，默认账号 `admin/admin123`。不传 `-all` 或模块开关时脚本会提示选择全部或单模块；不传 `-SensitivePassword` 时脚本会提示输入进货/供应商访问密码，直接回车默认使用 `2026`。报告写入 `shop-e2e/reports/yyyyMMdd-HHmmss/`。

接口文档：

- Knife4j UI：`http://localhost:48080/doc.html`
- OpenAPI JSON：`http://localhost:48080/v3/api-docs`
- Swagger UI：`http://localhost:48080/swagger-ui`

## 借鉴已有能力

- System：登录、管理员、角色、菜单、按钮权限、登录日志、操作日志、字典。Shop 不重复开发这些能力。
- Infra：文件上传、文件配置、定时任务、接口文档、系统配置、API 日志、错误日志。商品图片和备份定时任务优先借鉴这里。
- ERP：供应商、采购、销售、库存、统计的模型和接口风格可参考。
- WMS：库存流水、入库、出库、盘库、SKU 设计可参考。
- Member：会员和积分流水可参考，但 Shop 积分必须保留订单规则快照并保证取消回退事务一致。
- Mall：商品图片、订单明细、统计页面可参考，当前不作为线下门店主业务。
