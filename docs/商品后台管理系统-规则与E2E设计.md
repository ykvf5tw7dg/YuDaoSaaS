# 商品后台管理系统规则与 E2E 设计

本文是 Shop 管理系统唯一需要持续维护的业务规则与 E2E 设计资料，用于后续开发、文档更新和端到端测试覆盖检查。早期 PRD、设计草案、数据库设计、接口设计、开发计划和原始需求已合并进本文后删除，后续以本文和当前代码实现为准。

## 1. 使用方式

- 新窗口需要快速理解当前系统规则时，先读根目录 `AGENTS.md`、`docs/README.md` 和本文；不要再全量读取或同步维护多份历史资料。
- 业务变化、新模块、新流程、字段来源、架构决策或 E2E 判定口径变化时，只维护本文这一份规则与 E2E 设计资料；AGENTS 只维护代码路由、目录职责和开发限制。
- 本文同时作为 Shop 管理系统当前架构设计归档入口；不要另起长期维护的“临时设计稿”，新增能力和口径变更必须回写本文。
- 做 E2E 覆盖检查时，同时按三类证据设计断言：数据库是否按预期更新，前端界面显示是否正常，界面/API 获取数据的数据源是否正确。
- E2E 首选从界面观察变化，例如列表刷新、数量变化、状态变化、弹窗内容、仪表盘联动；数据库或接口查询用于验证业务不变量、数据源正确性和定位失败原因。
- 涉及字段、表、权限和接口的细节，继续参考初始化 SQL、Controller、前端 API 和页面源码；本文记录的是测试和开发需要稳定理解的业务语义。

## 2. 当前菜单和页面

当前 Shop 菜单由 `V1.0.0__init_shop_schema.sql` 写入 `system_menu`，前端由后端菜单动态生成路由。

```text
Shop 管理系统
├─ 仪表盘
├─ 商品管理
│  ├─ 分类管理
│  ├─ 商品信息
│  ├─ 购物车
│  ├─ 出售记录
│  └─ 库存预警设置
├─ 会员中心
│  ├─ 会员管理
│  ├─ 积分规则
│  └─ 积分记录
├─ 进货管理
│  ├─ 进货记录
│  └─ 供应商管理
├─ 数据安全
│  ├─ 数据备份
│  └─ 数据恢复
```

文档、基础设施、配置、字典、定时任务和审计日志不再作为 Shop 自有菜单显示；需要时直接使用底座 System/Infra 入口并筛选 Shop 相关数据。

页面和接口路径必须保持三方一致：

- 初始化 SQL：`system_menu.component`、`system_menu.permission`。
- 前端页面：`yudao-ui-admin-vue3/src/views/shop/**/index.vue`。
- 后端接口：`yudao-module-shop/src/main/java/.../controller/admin/**`。

## 3. 数据库脚本开发口径

Shop 正式 SQL 位于 `ruoyi-vue-pro/yudao-module-shop/src/main/resources/db/shop/mysql/`。本地 reset 工具位于 `ruoyi-vue-pro/sql/mysql/shop/`，只能用于本地测试清库，不能进入生产启动链路。

默认规则：

- 当前还没有进入一个明确的“已发布版本到下一版本”的升级阶段时，最新 SQL 脚本视为正在开发的脚本，后续表结构、默认数据、菜单和权限变化继续改这个脚本。
- 只有用户明确说明“开始做从版本 A 到版本 B 的数据库升级”或“后续开发需要数据库升级脚本”时，才新建或继续维护 `V<目标版本>__*.sql` 增量脚本。
- 一旦某个 SQL 脚本已经在共享环境、测试环境或生产环境作为成功版本执行，不允许静默改写；后续变更必须放到更高版本脚本。
- 自动初始化和升级不得清空、覆盖、重算或误改已有业务数据；测试清库只能调用 `sql/mysql/shop/reset-shop-database.ps1`。
- 当前开发阶段如果继续维护 `V1.0.0__init_shop_schema.sql`，而本地库已经有 `shop_schema_version` 的 `1.0.0` 成功记录，启动时出现 checksum 不一致，不能因此新建 `1.0.1`；本地处理方式是重跑 reset，或在用户确认后仅把本地 `shop_schema_version` 的 `1.0.0` checksum 对齐到当前脚本，保持数据库当前版本仍为 `1.0.0`。

例子：

- 当前最新脚本是 `V1.0.0__init_shop_schema.sql`，用户说“后续开发涉及 SQL 都直接更新 1.0.0 的初始化结构”，则继续修改 `V1.0.0__init_shop_schema.sql`，不要新建 `V1.0.1`。
- 当前最新脚本是 `V1.0.1__xxx.sql`，用户说“我们正在做 1.0.0 到 1.0.1 的升级”，则后续涉及 SQL 都继续维护 `V1.0.1__xxx.sql`，不要因为又有小改动就新建 `V1.0.2`。
- 当前 `V1.0.1` 已经发布或被版本表记录为成功，用户说“下一阶段升级到 1.0.2”，才新建 `V1.0.2__xxx.sql`。

## 4. 端到端测试判定原则

E2E 断言分两层：

- 界面判定：用户操作后，页面是否自动刷新、列表是否新增或消失、状态是否变化、弹窗详情是否展示快照、仪表盘是否联动。这是首选断言。
- 逻辑判定：通过接口或数据库检查订单、库存、积分、欠款、备份文件和日志是否一致。这是业务不变量保障，适合在关键链路和失败定位中使用。

写 E2E 用例时，先写中文步骤和预期，再落 Playwright 脚本：

1. `ruoyi-vue-pro/shop-e2e/tests/cases/<module>.json`
2. `ruoyi-vue-pro/shop-e2e/tests/specs/<module>.spec.js`
3. `ruoyi-vue-pro/shop-e2e/tests/用例清单/Shop-E2E-测试用例清单.md`

涉及跨模块后果的场景必须断言联动结果，例如购物车结算后断言出售记录、库存、会员积分、积分流水和仪表盘；进货后断言库存、供应商欠款和还款记录；恢复后断言文件、记录、图片隔离和业务表状态。

每条关键 E2E 用例至少说明：

- 操作前置数据：需要哪些商品、会员、供应商、备份文件或设置。
- 操作入口和界面断言：在哪个页面操作，成功后页面哪些数字、状态、列表或弹窗应变化。
- 数据库断言：涉及哪些 `shop_` 表，新增、更新、删除或文件存在状态应如何变化。
- 数据源断言：界面展示来自哪个接口和表，避免页面只显示前端缓存或错误数据源。
- 清理策略：测试结束后如何恢复设置、删除测试数据或隔离备份文件。

## 5. 公共业务规则

- 接口统一暴露在 `/admin-api/shop/**`，Controller 内部路径为 `/shop/**`。
- 权限统一使用 `shop:资源:动作`，后端 `@PreAuthorize`、前端 `v-hasPermi`、SQL 菜单按钮权限必须一致。
- 除系统级自动备份、底座任务和明确标记为系统范围的审计记录外，Shop 业务表、列表、详情、统计和联动展示都必须按当前登录租户隔离。
- 进货记录和供应商管理的菜单可见性、按钮可见性和接口功能权限完全由角色菜单/按钮权限控制；敏感访问密码不是授权来源，不能让未授权角色看见菜单或绕过接口权限。
- 普通 CRUD 和分页优先使用 MyBatis-Plus Mapper；复杂统计可以使用明确 SQL。
- 所有列表页应有搜索、刷新、重置和分页；成功新增、编辑、删除、取消、还款、调积分、备份、恢复后应刷新当前数据。
- 写操作必须在后端完成校验和事务，不能只靠前端状态。
- 订单、进货、积分流水必须保存业务快照；后续主数据变化不能影响历史追溯。
- 库存、会员积分、供应商累计进货额和欠款必须保持“主表当前值 + 明细流水/记录 + 业务单据快照”一致：销售、取消销售、进货、取消进货、付款、退款或失败请求都不能只改其中一边。
- 关键操作审计必须能让管理员看懂影响范围：备份、恢复、结算、取消订单、调积分、进货、取消进货和供应商还款应保存操作前后核心摘要、业务单号、影响行数、失败原因或跳过原因。
- 失败恢复和重复提交按业务幂等设计：事务失败必须回滚；重复取消、重复还款、重复删除、重复恢复同一范围时不得重复扣库存、加积分、减欠款或破坏备份文件。
- 进货记录和供应商管理属于敏感模块，后端通过 `@ShopSensitiveAccess` 校验短时敏感访问 token；token 由 `/shop/sensitive-access/unlock` 使用 `shop.security.sensitive-password` 换取，当前开发默认密码 `2026`。旧 `X-Shop-Sensitive-Password` 请求头只做兼容兜底，前端不保存原始密码。
- 数据恢复使用数据库密码或备份密码解密 `.shopbak`，不复用进货/供应商敏感访问密码。

## 6. 多租户、角色权限和范围控制

多租户设计：

- 租户是系统级隔离边界，由底座 `system_tenant` 管理。登录时前端通过租户名换取 `tenant-id`，后端登录态和请求上下文通过 `TenantContextHolder` 传递当前租户。
- 用户属于租户，`system_users.tenant_id` 决定用户在哪个租户下登录和访问数据；部门只是组织和数据权限维度，不是租户绑定关系，也不应作为新增用户的强制前置条件。
- Shop 业务表统一带 `tenant_id`；商品、分类、会员、积分、订单、库存流水、供应商、进货、备份/恢复审计等实体通过 `TenantBaseDO` 或显式 SQL 按当前租户隔离。
- `shop_setting` 是混合配置表：当前租户的 `default_warning_stock_count` 按租户读写；系统级定时任务配置仍使用 `tenant_id=0` 的全局配置。
- `shop_schema_version` 是数据库版本表，不属于租户业务数据，不按租户隔离。
- 仪表盘和其他手写 SQL 必须显式加当前租户条件；普通 Mapper 查询依赖租户拦截器兜底。
- Shop E2E 默认在“测试”租户执行，默认登录为 `测试 / admin / admin123`，用于验证当前租户业务数据口径。
- 多租户穿透检查优先扫所有手写 SQL、统计接口、备份恢复、定时任务、导出/列表接口和 E2E 直连接口；除系统级任务、完整系统备份和明确 `tenant_id=0` 的系统记录外，任何 Shop 业务数据展示与写入都必须能解释其当前租户来源。

角色权限设计：

- 菜单可见、按钮可见和接口能力都交给底座角色管理控制，不按用户名硬编码。
- 普通备份权限是 `shop:backup:create`；普通恢复权限是 `shop:restore:create`。
- 完整系统备份权限是按钮权限 `shop:backup:create-system`，位于角色管理菜单树 `Shop 管理系统 / 数据安全 / 数据备份 / 完整系统备份`。
- 完整系统恢复权限是按钮权限 `shop:restore:create-system`，位于角色管理菜单树 `Shop 管理系统 / 数据安全 / 数据恢复 / 完整系统恢复`。
- 拥有完整系统按钮权限的账号可以在弹窗中看到并选择“完整系统数据”；没有该权限的用户只能看到 Shop 系统数据和允许范围内的自定义模块。
- 前端通过 `checkPermi` 隐藏完整系统入口；后端服务层再次通过 `SecurityFrameworkService.hasPermission` 校验，直接调用接口也不能绕过。
- 如果角色管理里看不到“完整系统备份/完整系统恢复”按钮，优先检查本地库是否已执行最新 `V1.0.0__init_shop_schema.sql` 中的 `system_menu` 初始化，或是否存在历史乱码/旧菜单未清理。

备份和恢复范围设计：

- 默认普通用户手动备份使用 `backupScope=shop_system`，默认模块为 `shop_business` 和 `shop_security`，即当前租户 Shop 业务数据和 Shop 安全审计数据；用户可以切到自定义模块，但无完整系统权限时仍只能在允许的 Shop 模块内编辑选择。
- 拥有 `shop:backup:create-system` 的用户可以选择 `backupScope=full_system`，生成包含全库可识别表的完整系统备份。
- 默认普通用户恢复使用 `restoreMode=shop_system`，默认全选 Shop 管理系统相关模块；用户可以切到自定义模块编辑选择，但实际恢复仍只作用于当前租户 Shop 数据和允许的 Shop 范围。
- 普通用户即使从完整系统备份文件发起恢复，也不能恢复系统表或其他租户数据。
- 拥有完整系统恢复权限的用户如果选择 `restoreMode=shop_system`，也不允许输入或覆盖 Shop 租户；页面展示当前租户名和租户 ID，后端一律按当前登录租户恢复选中的 Shop 数据。
- 拥有完整系统恢复权限的用户如果选择 `restoreMode=custom`，可以在“Shop 恢复租户”中模糊搜索选择单个租户，或显式选择“全部租户”；无完整系统恢复权限的用户切到自定义模块时仍只能恢复当前租户数据。
- 拥有 `shop:restore:create-system` 的用户可以选择 `restoreMode=full_system`，并在“Shop 恢复租户”中模糊搜索选择单个租户，或显式选择“全部租户”；系统表按完整系统恢复，Shop 带租户表按所选单租户或全部租户恢复。
- 这种“xx 账户可完整系统、xx 用户只当前租户 Shop”的预期，应通过给不同角色分配或移除 `shop:backup:create-system`、`shop:restore:create-system` 两个按钮权限实现。

备份设备和节点口径：

- 当前没有单独的“设备 ID”或“节点 ID”业务概念；备份文件归属于运行后端的服务器本地 `shop-backups` 目录。
- 备份文件通过目录、来源、年月、文件名、记录 ID、文件绝对路径、内容 hash、备份范围 `backupScope`、模块清单 `moduleKeys` 和表级 `scoped` 标识区分。
- 目录按来源区分：`manual` 为用户主动备份，`auto` 为系统定时自动备份，`before-restore` 为恢复前保护性备份。
- 文件列表匹配备份记录时先按标准化绝对路径匹配；如果更换服务器、盘符或运行目录导致路径变化，再按 `source + year_value + month_value + file_name` 兜底。
- 如果未来需要多设备集中备份管理，应新增备份节点字段，例如 `node_id`、`host_name`、`storage_id` 或远端对象存储标识；当前设计只保证单后端运行目录内的备份文件可审计、可恢复、可清理。

## 7. 表与模块关系

| 模块 | 主要表或文件 | 说明 |
| --- | --- | --- |
| 分类管理 | `shop_category` | 分类树、排序、状态和备注。 |
| 商品信息 | `shop_product`、商品图片目录 | 商品图片、名称、分类、售价、库存、预警库存、状态。 |
| 库存预警设置 | `shop_setting` | 当前使用 `default_warning_stock_count` 保存当前租户默认预警库存；系统级任务配置仍使用 tenant_id=0 的全局配置。 |
| 会员管理 | `shop_member` | 会员姓名、手机号、积分和状态。 |
| 积分规则 | `shop_point_rule` | 当前仍有独立积分规则页面，同一时间只应有一个启用规则。 |
| 积分记录 | `shop_member_point_record` | 销售赠送、取消回退、手动增加、手动扣减流水和规则快照。 |
| 购物车/出售记录 | `shop_sale_order`、`shop_sale_order_item`、`shop_product`、`shop_stock_record`、`shop_member`、`shop_member_point_record` | 结算、订单快照、库存扣减、库存流水、积分赠送和取消回退。 |
| 供应商管理 | `shop_supplier` | 供应商资料、累计进货额和欠款。 |
| 进货记录 | `shop_purchase_order`、`shop_purchase_order_item`、`shop_purchase_payment_record`、`shop_product`、`shop_stock_record`、`shop_supplier` | 进货入库、库存流水、首付款、后续还款、取消进货和欠款联动。 |
| 仪表盘 | `shop_product`、`shop_member`、`shop_sale_order`、`shop_category`、`shop_setting` | KPI、销售趋势、库存预警和活跃出售记录。 |
| 数据备份 | `shop_backup_record`、`shop_backup_delete_record`、`shop-backups/**/*.shopbak` | 备份审计、真实文件列表、备份文件删除日志。 |
| 数据恢复 | `shop_restore_record`、备份文件、商品图片目录、隔离目录 | 从真实 `.shopbak` 恢复 Shop 业务表和图片资产。 |
| 文档/基础设施/审计 | `shop_setting`、`infra_*`、`system_*`、Quartz 任务表 | Shop 范围内包装底座能力，只展示或操作 Shop 相关数据。 |
| 数据库版本 | `shop_schema_version` | 由迁移器或本地 reset 脚本维护，不放入 V1.0 初始化脚本。 |

## 8. 仪表盘

页面：`src/views/shop/dashboard/index.vue`。接口：`/shop/dashboard/**`。

数据来源：

- 仪表盘所有 KPI、趋势、库存预警和活跃订单只展示当前登录租户数据。
- 汇总卡片：当前租户 `shop_product` 商品数、`shop_member` 会员数、`shop_sale_order` 的今日/月度/季度/年度销售额。
- 销售趋势：按日期或月份聚合当前租户 `shop_sale_order`，排除已取消订单。
- 库存预警：当前租户 `shop_product` 左连同租户 `shop_category`，预警阈值来自当前租户 `shop_setting.default_warning_stock_count`；租户未配置时使用后端默认值 10。
- 活跃出售记录：当前租户 `shop_sale_order` 中未取消订单。

E2E 重点：

- 页面刷新后 KPI、趋势、库存预警和活跃订单区域仍正常展示。
- 在“测试”租户创建出售订单后，活跃订单列表能按订单号查到；取消后从活跃订单移除。
- 商品库存低于或等于当前租户预警库存时，库存预警列表应出现该商品。

## 9. 分类管理

页面：`src/views/shop/category/index.vue`。接口：`/shop/category/**`。表：`shop_category`。

流程：

- 新增分类：校验名称唯一和父分类有效，写入 `shop_category`。
- 编辑分类：更新名称、父级、排序、状态和备注。
- 删除分类：存在子分类或被商品占用时禁止删除；删除后列表和分类下拉应刷新。
- 批量删除：逐个按同样规则校验。

E2E 重点：

- 新增、编辑、删除后列表数据变化可见。
- 名称重复、父分类存在子分类、分类被商品占用时应被拦截。
- 商品删除后，原被占用分类可删除。

## 10. 商品信息和商品图片

页面：`src/views/shop/product/index.vue`。接口：`/shop/product/**`。表和文件：`shop_product`、商品图片目录。

数据来源：

- 商品列表从 `shop_product` 查询，展示分类名称时关联 `shop_category`。
- 商品新增时未传预警库存则使用 `shop_setting.default_warning_stock_count`。
- 图片 URL 由前端 `formatShopPictureUrl` 格式化，文件由 `ShopProductPictureStorage` 管理。

流程：

- 新增商品：校验分类存在，写入 `shop_product`。
- 编辑商品：更新基础字段；商品图片通过单独上传/删除接口处理。
- 上传图片：保存新图片文件，更新 `shop_product.image_url`，替换时删除旧图片文件。
- 删除图片：清空 `shop_product.image_url` 并删除当前图片文件。
- 删除商品/批量删除：删除商品记录，并清理商品图片文件。
- 停用商品或库存不足商品不能出售，失败时不得扣减库存。

E2E 重点：

- 商品新增/编辑/删除后列表可见变化。
- 上传、替换、删除图片后，页面图片和后端文件生命周期一致。
- 低库存商品在商品页、购物车和仪表盘中按预警规则展示。

## 11. 库存预警设置、积分规则和积分记录

库存预警设置页面：`src/views/shop/settings/index.vue`。接口：`/shop/setting/get`、`/shop/setting/update`。表：`shop_setting`。

当前实现口径：

- 设置页只维护当前租户默认库存预警数量。
- `ShopSetting` 后端 VO 预留了积分规则字段，并能在提交完整积分字段时更新启用积分规则；但当前前端设置页不提交这些字段。
- 当前可见积分规则仍由会员中心下的 `积分规则` 页面维护，表为 `shop_point_rule`。

积分规则页面：`src/views/shop/point-rule/index.vue`。接口：`/shop/point-rule/**`。表：`shop_point_rule`。

积分记录页面：`src/views/shop/point-record/index.vue`。接口：`/shop/member-point-record/page`。表：`shop_member_point_record`。

流程：

- 手动调整会员积分写 `shop_member.point` 和 `shop_member_point_record`。
- 出售订单赠送积分时保存规则编号、规则名称、比例、舍入方式、实付金额和完整规则快照。
- 取消出售订单按原订单 `give_point` 回退，不按当前积分规则重算。
- 积分规则新增、编辑、启用、删除应保持同一时间只有一个启用规则。

E2E 重点：

- 调积分后会员当前积分和积分流水同步变化。
- 积分不足扣减被拦截。
- 规则变更后，新订单使用新规则，历史订单和取消回退仍按原快照。
- 当前租户库存预警设置变更后，新商品默认预警库存继承新值；测试结束必须恢复设置。

## 12. 会员管理

页面：`src/views/shop/member/index.vue`。接口：`/shop/member/**`。表：`shop_member`。

流程：

- 新增会员：手机号必须唯一，初始积分按表单或默认值保存。
- 编辑会员：手机号仍需唯一，更新基础资料和状态。
- 删除/批量删除：从会员列表移除。
- 手动调整积分：增加或减少积分，填写原因，写积分流水。
- 禁用会员不能参与出售结算，失败时不生成订单、不扣库存。

E2E 重点：

- 新增、编辑、手机号搜索、删除完整闭环。
- 重复手机号新增和编辑均被拦截。
- 禁用会员结算失败且商品库存不变。

## 13. 购物车和出售记录

购物车页面：`src/views/shop/cart/index.vue`。出售记录页面：`src/views/shop/sale-order/index.vue`。接口：`/shop/sale-order/**`。核心表：`shop_sale_order`、`shop_sale_order_item`、`shop_product`、`shop_member`、`shop_member_point_record`、`shop_point_rule`。

结算前数据：

- 商品选择来自启用商品列表，展示图片、名称、库存、售价和预警状态。
- 老会员从 `shop_member` 查询；新会员结算时会创建会员；无会员结算不创建会员、不赠送积分。
- 前端允许修改每个商品实际付款单价，也允许调整最终实付合计。
- 最终实付合计与明细实付合计不一致时，必须填写改价原因；订单保存改价差额和原因，便于后续审计。

结算流程：

1. 校验商品明细不能为空。
2. 校验商品存在、启用且库存充足。
3. 根据会员模式读取老会员、创建新会员或保持无会员。
4. 计算商品原价合计、明细实付合计和最终实付合计。
5. 读取当前启用积分规则；仅有会员时计算赠送积分。
6. 写入 `shop_sale_order`，保存会员快照、最终实付金额、赠送积分、积分规则快照、改价差额和改价原因。
7. 写入 `shop_sale_order_item`，保存商品名称、图片、分类、售价、实际单价、数量和金额快照。
8. 扣减 `shop_product.stock_count`，并写 `shop_stock_record` 出库流水。
9. 有会员且有积分规则时，原子更新 `shop_member.point` 并写 `shop_member_point_record`。
10. 页面显示结算成功，购物车和相关列表刷新。

取消出售订单流程：

1. 校验订单存在且未取消。
2. 将 `shop_sale_order.status` 更新为已取消，写取消时间和原因。
3. 按订单明细逐项回退 `shop_product.stock_count`，并写 `shop_stock_record` 取消回退流水。
4. 有会员且原订单赠送积分大于 0 时，按原订单 `give_point` 扣回会员积分并写取消回退流水。
5. 再次取消同一订单必须失败，不得重复回退库存或积分。

界面预期变化：

- 购物车结算成功后，出售记录新增订单，商品库存减少，会员积分变化，仪表盘活跃订单和销售额联动。
- 取消订单后，出售记录状态变为已取消，库存恢复，会员积分回退，仪表盘活跃订单不再展示该订单。
- 手动调整最终实付金额后，出售记录必须能追溯改价差额和改价原因，会员积分按最终实付金额和当时生效积分规则计算。

E2E 重点：

- 老会员、新会员、无会员三种结算模式都要覆盖。
- 多商品结算要覆盖各商品库存扣减和取消逐项回退。
- 空商品明细、停用商品、库存不足、禁用会员必须失败且不产生副作用。
- 详情弹窗应展示历史快照，而不是当前商品或会员资料。

## 14. 进货记录和供应商

页面：`src/views/shop/purchase-order/index.vue`、`src/views/shop/supplier/index.vue`。接口：`/shop/purchase-order/**`、`/shop/supplier/**`。核心表：`shop_purchase_order`、`shop_purchase_order_item`、`shop_purchase_payment_record`、`shop_supplier`、`shop_product`。

敏感访问：

- 进货记录和供应商管理是否在菜单中可见、按钮是否可见、接口是否允许调用，完全由角色管理决定。
- 已有进货或供应商角色权限的用户进入页面后，还需要输入敏感访问密码，用于共用电脑或临时离席场景的二次确认。
- 未分配进货或供应商角色权限的用户，即使知道敏感访问密码，也不能看到对应菜单或调用对应接口。
- 前端只在输入密码后换取短时 token，并把 token 保存到本次会话的 `sessionStorage`，请求时带 `X-Shop-Sensitive-Token`。
- 离开进货/供应商模块后清理 token；后端每次敏感接口都校验 token 或兼容密码头。

供应商流程：

- 新增供应商：写入 `shop_supplier`，累计进货额和欠款初始化为 0。
- 编辑供应商：更新基础资料和状态。
- 删除/批量删除：从供应商列表移除。
- 禁用供应商不能创建进货单。

进货创建流程：

1. 校验供应商存在且启用。
2. 校验首付款不超过进货总额。
3. 每条明细可以选择已有商品，也可以创建新商品。
4. 已有商品进货增加 `shop_product.stock_count`；新商品先写 `shop_product`，库存为进货数量；两种情况都写 `shop_stock_record` 入库流水。
5. 写 `shop_purchase_order`，保存供应商快照、总额、已付、欠款和状态。
6. 写 `shop_purchase_order_item`，保存商品快照、进价、数量和金额。
7. 首付款大于 0 时写 `shop_purchase_payment_record`。
8. 原子更新 `shop_supplier.total_purchase_amount` 和 `shop_supplier.debt_amount`。

还款流程：

- 新增还款：写 `shop_purchase_payment_record`，原子增加进货单已付金额，减少进货单欠款和供应商欠款。
- 编辑还款：按新旧金额差额原子重算进货单和供应商欠款。
- 删除还款：按负差额原子回退进货单和供应商欠款。
- 超额首付款、超额还款、取消后的还款变更必须失败且不改数据。

取消进货流程：

1. 校验进货单未取消。
2. 按明细回退商品库存，并写 `shop_stock_record` 取消入库回退流水。
3. 原子回退供应商累计进货额和欠款。
4. 将 `shop_purchase_order.status` 更新为已取消，写取消时间和原因。
5. 重复取消必须失败，不得重复回退库存或欠款。

E2E 重点：

- 进货后商品库存、供应商累计进货额、供应商欠款、进货单已付/欠款同步变化。
- 进货、取消进货、销售和取消销售都必须能在库存流水中找到对应业务单据。
- 还款新增、编辑、删除后页面和接口数据一致。
- 新商品进货后商品档案保留；取消进货只回退库存，不删除商品档案。

## 15. 数据备份

页面：`src/views/shop/backup/index.vue`。接口：`/shop/backup/**`。表和文件：`shop_backup_record`、`shop_backup_delete_record`、`shop-backups/**/*.shopbak`。

当前规则：

- 备份文件列表扫描磁盘真实存在的 `.shopbak` 文件，但只展示能匹配当前租户可见 `shop_backup_record` 的文件；`.sql` 手工修复脚本不进入列表。
- 备份记录只做审计日志，文件被手工删除后记录仍保留，并通过 `fileExists` 提示；备份记录日志、备份文件列表和备份文件删除日志均只展示当前租户数据，不把 `tenant_id=0` 系统级记录混入租户页面。
- 新备份写入 `shop-backups/{manual,auto,before-restore}/yyyy-MM/*.shopbak`。
- 自动备份通过 `shopAutoBackupJob` 调用 `createAutoBackup`，必须先写入 `shop_backup_record`，`source=10`、状态为处理中；文件生成成功后回写成功状态、`schema_version`、`backup_format_version`、内容 hash、文件大小和图片资产统计。失败时也应保留失败记录和失败原因。
- 定时自动备份和过期清理是系统级任务，按 `@TenantIgnore` 全局执行一次，记录通常写入 `tenant_id=0`；租户数据安全页面不展示系统级备份记录、系统级备份文件或系统级清理记录，系统级记录用于灾备、迁移和底座调度审计。
- 备份记录日志来自 `shop_backup_record`。如果定时任务生成了 `.shopbak` 文件但备份记录日志没有新增记录，说明自动备份写库链路或任务配置异常，不能解释为正常的文件列表元数据缺失。
- 文件列表中的数据库版本、格式版本和删除权限优先来自当前租户可见的 `shop_backup_record`；备份范围、模块清单和具体备份内容从加密 `.shopbak` 快照中读取摘要后展示，读取失败时不影响文件列表基础展示。
- 文件列表匹配备份记录时，先按标准化绝对 `file_path` 查找；如果运行目录、盘符或路径分隔符变化导致绝对路径不一致，再按 `source + year_value + month_value + file_name` 兜底匹配。
- 新目录结构 `manual/auto/before-restore/yyyy-MM/*.shopbak` 下的文件如果没有匹配当前租户可见备份记录，租户页面不展示；直接通过文件路径调用删除或恢复接口也必须被后端拒绝。兼容旧根目录 `.shopbak` 只保留人工排查和历史迁移能力，不作为租户页面恢复入口。
- 手动备份 6 小时内已有未删除手动备份时，必须提供数据库密码；如果该手动备份文件已被删除，可再次触发。
- 用户只能从界面删除数据库记录中 `source=20` 的用户手动备份和兼容旧根目录文件；`source=10` 系统自动备份、`source=30` 恢复前自动备份以及新目录下缺失数据库记录的文件都不允许用户直接删除，只能由系统自动清理、恢复失败清理或人工排查处理。
- 普通用户主动触发手动备份时，默认且只能备份当前租户的 Shop 相关数据；带 `tenant_id` 的 Shop 表按当前租户过滤，不保存其他租户数据。
- 具备 `shop:backup:create-system` 权限的用户可以选择“完整系统数据”手动备份，系统自动备份仍由定时任务保存全系统数据，作为灾备和整机迁移来源。
- 恢复前自动备份跟随本次恢复选择：普通恢复只保护当前租户 Shop 数据，完整系统恢复才按完整系统数据保护。
- 备份弹窗提供“完整系统数据、Shop 系统数据、自定义模块”三种模式；完整系统数据只对具备 `shop:backup:create-system` 权限的角色可见，缺少完整系统备份/恢复权限时后端模块清单也只返回普通租户可操作的 Shop 业务数据和 Shop 安全审计数据，避免通过元数据暴露完整系统模块。
- 备份弹窗的三种模式模块清单、恢复弹窗的处理模块清单，以及备份文件列表“备份范围”点击后的具体内容明细都必须分页展示，避免模块和表数量增加后挤压弹窗。
- 备份文件列表必须展示“备份范围”列，范围为“完整系统数据、Shop 数据、自定义”；点击范围可查看本备份实际包含的模块、表名、表数和行数。
- 备份模块清单由 `/shop/backup/modules` 提供，当前包括完整系统数据、Shop 业务数据、Shop 安全审计数据、Shop 底座配置、系统组织与权限、系统字典数据、基础设施配置和系统日志数据；业务表分组由后端模块注册表统一维护，备份和恢复复用同一份清单。
- 备份包为加密 `.shopbak`，保存表结构、表数据、Shop schema version、备份文件格式版本、备份范围 `backupScope`、模块清单 `moduleKeys`、每张表的 `moduleKey`、内容 hash 和商品图片资产。
- 内容 hash 必须纳入 schema version、备份范围、模块清单、表数据和图片资产；同一数据库内容但备份范围不同，不能被误判为同一份备份。
- 过期备份清理由 `shopBackupCleanupJob` 执行，默认 cron 为每月 1 日 00:00；保留月份优先读取底座定时任务 `handler_param` 的 `retentionMonths=N`，为空时回退到 `shop_setting.shop.backup.retention-months`，默认 `2`，即保留当前月和上月，只删除更早月份的 `.shopbak` 文件并写备份文件删除日志，不删除备份记录。
- 过期备份清理每次触发都必须写 `shop_backup_delete_record`：有删除文件时记录实际文件列表和数量；没有过期文件或没有实际删除文件时也写一条 `source=20`、`file_count=0`、`file_list=[]` 的备份文件删除日志，作为调度审计证据。
- Shop 启动时会同步默认 Shop 定时任务；旧库如果缺少 `shopBackupCleanupJob` 或任一 Shop 日志清理任务，启动同步只补缺失任务或空 `handler_param` 默认值，不覆盖已有任务的用户自定义 cron 和非空参数。
- 清理以真实文件目录为准，不把 `shop_backup_record` 标记为“待清理”。设计原因是备份恢复采用“记录归记录、文件归文件”：文件列表看磁盘真实存在文件，记录日志用于审计；文件被清理后，对应备份记录继续保留并显示 `fileExists=false`。

E2E 重点：

- 普通手动备份后文件列表出现真实文件，备份记录状态成功且范围为 Shop 数据，并且备份内容只包含当前租户 Shop 数据。
- 创建备份弹窗应展示备份模式、模块开关、模块表名和执行进度；普通角色不显示完整系统模式，具备 `shop:backup:create-system` 权限时完整系统模式会创建包含全库表的 `.shopbak`。
- 定时触发系统自动备份后，磁盘 `auto/yyyy-MM` 目录应出现系统级完整数据 `.shopbak` 文件；当前租户备份文件列表和备份记录日志不展示该系统级文件或记录。
- 系统自动备份、其他租户备份、恢复前自动备份和新目录下记录缺失的文件不出现在当前租户文件列表；直接调用删除或恢复接口也应被后端拒绝，且文件仍存在。
- 删除备份文件后，文件列表不再展示，备份记录仍存在且 `fileExists=false`，备份文件删除日志新增。
- 6 小时重复手动备份无数据库密码时失败且不破坏已有文件。
- 在底座定时任务中手动执行或按 cron 执行过期清理时，超过保留月份的真实 `.shopbak` 被删除，系统级备份文件删除日志写入来源为系统自动清理；无过期文件时也新增系统级 `file_count=0` 的备份文件删除日志，当前租户删除日志页面不展示这些系统级清理记录。

## 16. 数据恢复

页面：`src/views/shop/restore/index.vue`。接口：`/shop/restore/**`。表和文件：`shop_restore_record`、`shop_backup_record`、备份文件、商品图片目录、隔离目录。

当前规则：

- 恢复只能从真实存在且能匹配当前租户可见 `shop_backup_record` 的 `.shopbak` 文件发起，`filePath` 是主要恢复源，`backupRecordId` 只用于关联审计记录；没有当前租户可见备份记录的文件即使真实存在，也不能通过手工路径绕过恢复。
- 恢复前必须验证数据库密码，错误密码不会产生恢复记录。
- 备份文件格式版本高于当前程序支持版本时禁止恢复。
- 当前阶段只允许恢复与当前 `shop_schema_version` 一致的备份；schema version 不一致时禁止恢复。
- 恢复前密码验证通过后，管理员需要选择“Shop 系统数据、完整系统数据、自定义模块”恢复模式；完整系统数据只对具备 `shop:restore:create-system` 权限的角色可见。
- 恢复记录日志只展示当前租户 `shop_restore_record`；系统级、其他租户或无当前租户可见备份记录的恢复来源不出现在当前租户页面。
- 普通用户不管选择的是全量系统备份文件还是当前租户 Shop 备份文件，都只能选择恢复 Shop 模块，默认全选 Shop 业务数据和 Shop 安全审计数据，且只恢复当前租户数据，不恢复系统表或其他租户数据。
- Shop 系统数据恢复不需要输入租户 ID，页面展示当前租户名和租户 ID；即使请求体携带 `restoreTenantId`，后端也只按当前登录租户恢复选中的 Shop 数据。
- 自定义模块恢复在无完整系统恢复权限时仍只能恢复当前租户数据；在具备 `shop:restore:create-system` 权限时，页面支持模糊搜索选择单个租户，也支持选择“全部租户”。选择单租户时，Shop 表只恢复所选租户的数据；选择全部租户时，Shop 表恢复备份内所有租户的数据。
- 具备 `shop:restore:create-system` 权限的用户可以选择完整系统恢复，完整系统恢复模式也需要选择 Shop 恢复租户；页面支持模糊搜索选择单个租户，也支持选择“全部租户”。选择单租户时，系统表按完整系统数据恢复，Shop 表只恢复所选租户的数据；选择全部租户时，系统表按完整系统数据恢复，Shop 表恢复备份内所有租户的数据。
- 恢复前确认信息应展示恢复文件、备份范围、恢复模式、当前租户、目标 Shop 租户或全部租户、选中模块、将处理的表、预估行数、将跳过的系统表/其他租户数据和恢复前备份策略，避免误把 Shop 范围恢复理解成全库恢复。
- 恢复前自动创建 `before-restore` 备份；该保护性备份跟随本次恢复选择，同内容、同范围且文件存在时复用，恢复本身仍按管理员选择的恢复模式和模块开关执行。
- 恢复完整系统数据时，系统表按备份文件整体恢复；Shop 带租户表如果选择单租户，则按所选租户删除并重插，如果选择全部租户，则按备份文件整体恢复所有租户行。恢复 Shop 系统数据时，Shop 带租户表按当前租户删除并重插。恢复自定义模块时，无完整系统恢复权限按当前租户删除并重插；有完整系统恢复权限则按所选单租户或全部租户恢复。`system_menu`、`system_role_menu`、`infra_job`、`system_dict_type`、`system_dict_data` 等共享底座表只删除并重插 Shop 相关行。
- 恢复时先导入临时表，成功后切换正式表；失败只能清理临时表，并删除本次刚创建且未复用的恢复前备份。
- 商品图片恢复只补齐和隔离：备份内图片写回商品图片目录；被覆盖旧图片进入 `shop-backups/quarantine/overwritten/yyyy-MM/restore-*`；恢复后不再引用的旧图片进入 `shop-backups/quarantine/product-picture/yyyy-MM/restore-*`。

E2E 重点：

- 错误密码校验失败且不新增恢复记录。
- 恢复弹窗应展示恢复模式、当前租户名和租户 ID、分页模块清单、模块开关、模块表名和执行进度；普通角色不显示完整系统模式，选择 Shop 系统数据时不能恢复 `system_users` 等未选模块表。
- 普通角色从全量备份发起恢复也只能恢复当前租户 Shop 数据；超级管理员完整系统恢复或自定义模块跨租户恢复时必须选择单个 Shop 租户或“全部租户”，单租户恢复不能把其他租户 Shop 数据覆盖到目标租户。
- 具备完整系统恢复权限的账号在 Shop 系统数据模式下传入其他 `restoreTenantId` 时，后端也必须忽略该参数，只恢复当前登录租户数据；自定义模块模式则应尊重页面选择的单租户或全部租户目标。
- 成功恢复应新增恢复记录，选定租户业务表回到备份快照，商品图片补齐，旧图片进入隔离目录。
- 版本不一致、格式不支持、文件不存在或文件损坏必须失败并保留可诊断失败原因。

## 17. 底座系统能力和 Shop 定时任务

Shop 不再在自身菜单下实现文档、基础设施、配置、字典、定时任务和审计日志页面。管理员需要查看接口文档、API 访问日志、API 错误日志、操作日志、登录日志、系统配置、字典和定时任务时，直接进入底座 System/Infra 已有页面，并按路径、处理器名称或关键字筛选 Shop 相关数据。

维护边界：

- Shop API 访问日志、API 错误日志底层仍在底座 `infra_api_access_log`、`infra_api_error_log`，清理任务只按 `request_url` 包含 `/shop/` 筛选；更换服务器或重新初始化新库时，这些运行日志不属于 Shop 必须迁移的数据。
- Shop 操作日志底层在 `system_operate_log`，清理任务只删除 `request_url` 包含 `/shop/` 且超过保留天数的记录；登录日志底层在 `system_login_log`，因为登录记录没有 Shop URL，只按管理后台登录日志的保留天数清理超期记录。
- Shop 备份记录日志、备份文件删除记录日志、恢复记录日志分别来自 `shop_backup_record`、`shop_backup_delete_record`、`shop_restore_record`，清理任务只删除超过保留月份的数据库审计记录，不删除仍在保留期内的数据。
- Shop 定时任务记录存放在底座 `infra_job`，实际调度同步到 Quartz 表；初版新库由 `V1.0.0__init_shop_schema.sql` 插入默认 `shop*Job`，旧库启动时由 `ShopJobStartupScheduler` 补齐缺失任务并同步到 Quartz。
- Shop 清理任务的过期时间由底座定时任务行的 `handler_param` 维护，支持 `retentionDays=N` 或 `retentionMonths=N`。底座定时任务表单中，Shop 任务的参数名前缀不可编辑，只允许修改等号后的数值。`ShopJobStartupScheduler` 只会给缺失任务或空参数补默认值，不覆盖管理员已经修改过的 cron 或 `handler_param`，避免底座升级或应用重启影响自定义保留期。
- 定时任务手动“执行一次”不会清空对应表，只会按 `handler_param` 中的保留期清理超期数据；如果当前数据都在保留期内，调度结果会是删除 0 条。
- 备份页不再提供“清理过期文件”手动按钮；过期备份文件清理统一通过底座定时任务 `shopBackupCleanupJob` 执行并写 `shop_backup_delete_record`。
- Shop 字典不再维护单独页面，展示值来自前端枚举和后端枚举约定，例如备份来源为 `10=系统自动备份`、`20=用户手动备份`、`30=恢复前自动备份`。

E2E 重点：

- Shop E2E 不再覆盖自有文档、基础设施、配置、字典、定时任务和审计日志页面；这些能力由底座模块回归。
- 备份相关 E2E 触发 `shop*Job` 时走底座 `/infra/job/**` 接口，并按 `handler_name` 查找 Shop 任务。
- 手动触发日志清理任务时，E2E 不能期待保留期内数据被删除；需要构造超过保留期的数据，或临时修改底座任务 `handler_param` 后再断言删除数量，并在用例结束后恢复原参数。

Shop 默认定时任务：

| 任务 | 处理器 | 默认 cron | 默认处理器参数 | 处理内容 |
| --- | --- | --- | --- | --- |
| Shop 数据定时备份 | `shopAutoBackupJob` | `0 0 2 * * ?` | 空 | 生成系统自动备份，写 `shop_backup_record(source=10)` 和 `.shopbak` 文件。 |
| Shop API 访问日志清理 | `shopAccessLogCleanJob` | `0 30 3 * * ?` | `retentionDays=30` | 清理 `infra_api_access_log` 中 `request_url` 包含 `/shop/` 且超过保留天数的记录。 |
| Shop API 错误日志清理 | `shopErrorLogCleanJob` | `0 45 3 * * ?` | `retentionDays=90` | 清理 `infra_api_error_log` 中 `request_url` 包含 `/shop/` 且超过保留天数的记录。 |
| Shop 过期备份文件清理 | `shopBackupCleanupJob` | `0 0 0 1 * ?` | `retentionMonths=2` | 清理超过保留月份的 `.shopbak` 文件并写备份文件删除日志。 |
| Shop 操作日志清理 | `shopOperateLogCleanJob` | `0 10 0 1 * ?` | `retentionDays=180` | 清理 `system_operate_log` 中 `request_url` 包含 `/shop/` 且超过保留天数的记录。 |
| Shop 登录日志清理 | `shopLoginLogCleanJob` | `0 20 0 1 * ?` | `retentionDays=180` | 清理当前登录日志页同源的 `system_login_log`。 |
| Shop 备份记录日志清理 | `shopBackupRecordCleanJob` | `0 30 0 1 * ?` | `retentionMonths=12` | 清理超过保留月份的 `shop_backup_record` 审计记录，不删除备份文件。 |
| Shop 备份文件删除记录清理 | `shopBackupDeleteRecordCleanJob` | `0 40 0 1 * ?` | `retentionMonths=12` | 清理超过保留月份的 `shop_backup_delete_record`。 |
| Shop 恢复记录日志清理 | `shopRestoreRecordCleanJob` | `0 50 0 1 * ?` | `retentionMonths=12` | 清理超过保留月份的 `shop_restore_record`。 |

以上清理任务都只删除“超过保留期”的记录。以 `2026-06-15` 为例，默认 `180` 天保留期的日志只会删除早于 `2025-12-17` 的记录；默认 `12` 个月保留期的备份/恢复审计只会删除早于 `2025-07-01` 的记录。

## 18. 文档去重和维护规则

当前只维护一个业务规格资料，不再把同一段细节复制到多个文件。

- `docs/商品后台管理系统-规则与E2E设计.md`：唯一持续维护的业务规则、系统结构、架构设计、多租户与角色权限、备份恢复范围、模块流程、界面数据来源、操作后变化和 E2E 设计入口。
- `AGENTS.md` 和各子目录 `AGENTS.md`：只维护代码路由、目录职责、开发限制、测试命令、SQL 脚本策略和协作约束。
- 早期资料已合并并删除，不再作为后续业务变化的维护面。

新窗口最小阅读集合：

1. 根目录 `AGENTS.md`
2. `docs/README.md`
3. 本文
4. 当前任务所在子目录的 `AGENTS.md`

需要字段、接口、迁移、历史原因或底座复用细节时，优先查当前代码、SQL 和对应目录 `AGENTS.md`；需要沉淀成规格时写回本文。
