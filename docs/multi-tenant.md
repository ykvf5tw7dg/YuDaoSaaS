# 多租户 (SaaS Tenant) 实现与使用文档

## 1. 架构概览

```
前端请求 Header (tenant-id)
    │
    ▼
TenantContextWebFilter ──► TenantContextHolder (TransmittableThreadLocal)
    │                              │
    ▼                              ▼
TenantSecurityWebFilter     TenantRedisCacheManager
(校验越权/租户合法性)        (缓存 Key 自动拼接租户后缀)
    │
    ▼
MyBatis Plus TenantLineInnerInterceptor
(TenantDatabaseInterceptor)
    │
    ▼
SQL 自动拼接 tenant_id 条件
```

### 1.1 核心模块

多租户功能由 **`yudao-spring-boot-starter-biz-tenant`** 这个 starter 实现，位于：

```
yudao-framework/yudao-spring-boot-starter-biz-tenant/
```

### 1.2 开关控制

通过配置文件控制，默认**开启**：

```yaml
yudao:
  tenant:
    enable: true  # 设为 false 可关闭多租户
```

---

## 2. 租户编号的传递链路

### 2.1 前端 → 后端

前端在每个 HTTP 请求的 Header 中携带租户编号：

```typescript
// system-ui-admin-vue3: src/config/axios/service.ts (请求拦截器)
config.headers['tenant-id'] = getTenantId()

// yudao-ui-admin-vben: apps/web-antdv-next/src/api/request.ts
config.headers['tenant-id'] = tenantEnable ? accessStore.tenantId : undefined
```

Header 名称为 **`tenant-id`**，定义在 `WebFrameworkUtils.java:26`：

```java
public static final String HEADER_TENANT_ID = "tenant-id";
```

### 2.2 后端 Filter → Context

**TenantContextWebFilter** (`yudao-spring-boot-starter-biz-tenant/.../core/web/TenantContextWebFilter.java`)

```java
// 从请求 Header 中获取 tenant-id，设置到 TenantContextHolder
Long tenantId = WebFrameworkUtils.getTenantId(request);
if (tenantId != null) {
    TenantContextHolder.setTenantId(tenantId);
}
// 请求结束后 finally 中 clear()
```

### 2.3 TenantContextHolder

使用 **TransmittableThreadLocal** (Alibaba TTL)，支持线程池间传递：

```java
public class TenantContextHolder {
    private static final ThreadLocal<Long> TENANT_ID = new TransmittableThreadLocal<>();
    private static final ThreadLocal<Boolean> IGNORE = new TransmittableThreadLocal<>();

    public static Long getTenantId() { return TENANT_ID.get(); }
    public static Long getRequiredTenantId() { ... }  // 为空时抛异常
    public static void setTenantId(Long tenantId) { TENANT_ID.set(tenantId); }
    public static boolean isIgnore() { ... }
    public static void setIgnore(Boolean ignore) { IGNORE.set(ignore); }
    public static void clear() { TENANT_ID.remove(); IGNORE.remove(); }
}
```

### 2.4 安全校验

**TenantSecurityWebFilter** (`.../core/security/TenantSecurityWebFilter.java`) 在 `TenantContextWebFilter` 之后执行：

1. **已登录用户**：校验其是否有权访问该租户（防止越权）
   - 如果请求没带 `tenant-id`，自动使用登录用户的 `tenantId`
   - 如果带了但与登录用户的 `tenantId` 不一致，返回 403 "您无权访问该租户的数据"
2. **未带租户编号**：如果不是忽略 URL，则拒绝访问
3. **租户合法性**：校验租户未被禁用、未过期
4. **忽略租户的 URL**：若未传递 `tenant-id`，自动设置 `ignore=true`

### 2.5 跨租户访问

**TenantVisitContextInterceptor** (`.../core/web/TenantVisitContextInterceptor.java`)

有 `system:tenant:visit` 权限的用户可以通过 Header `visit-tenant-id` 切换到其他租户视角：

```java
// 从 Header 获取 visit-tenant-id
Long visitTenantId = WebFrameworkUtils.getVisitTenantId(request);
// 校验用户是否有 system:tenant:visit 权限
if (!securityFrameworkService.hasAnyPermissions("system:tenant:visit")) {
    throw exception0(FORBIDDEN.getCode(), "您无权切换租户");
}
// 切换租户
TenantContextHolder.setTenantId(visitTenantId);
```

---

## 3. 数据库层面的多租户

### 3.1 MyBatis Plus 拦截器

**TenantDatabaseInterceptor** (`.../core/db/TenantDatabaseInterceptor.java`) 实现了 MyBatis Plus 的 `TenantLineHandler`：

```java
// 获取当前租户 ID，拼接到 SQL 中
public Expression getTenantId() {
    return new LongValue(TenantContextHolder.getRequiredTenantId());
}
```

**自动在 SQL 中追加 `AND tenant_id = ?` 条件。**

### 3.2 哪些表被多租户过滤？

判断逻辑在 `ignoreTable(String tableName)` 方法：

1. **全局忽略**：如果 `TenantContextHolder.isIgnore()` 为 true，忽略所有表
2. **配置忽略**：`yudao.tenant.ignore-tables` 配置的表名
3. **继承 TenantBaseDO**：所有继承了 `TenantBaseDO` 的实体，**不忽略**（会被自动过滤）
4. **@TenantIgnore 注解**：DO 类上有 `@TenantIgnore` 注解的，忽略租户过滤

### 3.3 TenantBaseDO

需要多租户隔离的实体直接继承 `TenantBaseDO`：

```java
public abstract class TenantBaseDO extends BaseDO {
    private Long tenantId;  // 多租户编号
}
```

**使用示例**：

```java
// AdminUserDO — 继承 TenantBaseDO，自动拥有 tenantId 字段
public class AdminUserDO extends TenantBaseDO { ... }

// RoleDO — 继承 TenantBaseDO
public class RoleDO extends TenantBaseDO { ... }
```

### 3.4 @TenantIgnore 注解

用于标记不需要租户隔离的地方：

| 作用位置 | 效果 |
|----------|------|
| Controller 方法/类 | 该 URL 自动加入忽略列表，请求不校验租户 |
| DO 实体类 | 该表不拼接 `tenant_id` 过滤条件 |
| Service 方法 | 该方法内执行的 SQL 忽略租户过滤 |
| 定时任务 | 任务执行时忽略租户（配合 `@TenantJob` 使用） |

支持 Spring EL 表达式动态判断：

```java
@TenantIgnore(enable = "#result != null")  // 根据返回值决定是否忽略
```

### 3.5 TenantUtils 工具类

手动控制租户上下文的工具方法：

```java
// 以指定租户执行
TenantUtils.execute(tenantId, () -> { ... });

// 忽略租户执行
TenantUtils.executeIgnore(() -> { ... });

// 给 HTTP 请求 Header 添加 tenant-id
TenantUtils.addTenantHeader(headers, tenantId);
```

---

## 4. 数据库表结构

### 4.1 system_tenant（租户表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 租户编号，自增 |
| name | varchar(30) | 租户名，唯一 |
| contact_user_id | bigint | 联系人用户编号 |
| contact_name | varchar(30) | 联系人 |
| contact_mobile | varchar(500) | 联系手机 |
| status | tinyint | 租户状态（0正常 1停用） |
| websites | varchar(1024) | 绑定域名数组（逗号分隔） |
| package_id | bigint | 租户套餐编号 |
| expire_time | datetime | 过期时间 |
| account_count | int | 账号数量上限 |

**该表加了 `@TenantIgnore` 注解，因为租户表本身不能被租户过滤。**

### 4.2 system_tenant_package（租户套餐表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 套餐编号，自增 |
| name | varchar(30) | 套餐名 |
| status | tinyint | 状态（0正常 1停用） |
| remark | varchar(256) | 备注 |
| menu_ids | varchar(4096) | 关联的菜单编号（JSON 数组） |

**该表也加了 `@TenantIgnore` 注解。**

### 4.3 租户数据隔离表

以下表继承了 `TenantBaseDO`，数据自动按租户隔离：

- **system_users** — 用户表（`tenant_id` 字段）
- **system_role** — 角色表（`tenant_id` 字段）
- **system_dept** — 部门表（`tenant_id` 字段）
- **system_post** — 岗位表（`tenant_id` 字段）
- **system_menu** — 菜单表（`tenant_id` 字段）
- 其他业务表根据是否继承 `TenantBaseDO` 决定

---

## 5. 租户套餐机制

### 5.1 套餐与权限的关系

```
租户套餐 (TenantPackageDO)
    ├── menuIds: Set<Long>  ← 该套餐拥有的菜单权限列表
    │
租户 (TenantDO)
    ├── packageId → 关联套餐
    └── accountCount → 账号数量限制
```

### 5.2 创建租户流程

`TenantServiceImpl.createTenant()`:

1. 校验租户名、域名不重复
2. 校验套餐存在且未被禁用
3. 插入租户记录
4. **切换租户上下文** `TenantUtils.execute(tenant.getId(), ...)`：
   - 创建该租户的**管理员角色**（角色编码 `tenant_admin`）
   - 将该套餐的 `menuIds` 分配给管理员角色
   - 创建该租户的**管理员用户**，并分配管理员角色
   - 更新租户的 `contactUserId`

### 5.3 修改租户套餐

修改租户套餐时，会自动更新该租户下所有角色的权限：

```java
// 如果套餐变化，修改该租户下所有角色的权限
if (ObjectUtil.notEqual(tenant.getPackageId(), updateReqVO.getPackageId())) {
    updateTenantRoleMenu(tenant.getId(), tenantPackage.getMenuIds());
}
```

`updateTenantRoleMenu` 逻辑：
- 遍历租户下所有角色
- **租户管理员角色**：重置为套餐的 menuIds
- **其他角色**：取角色现有权限与套餐 menuIds 的**交集**（不会超出套餐范围）

### 5.4 系统租户

`packageId = 0` 的是**系统租户**，拥有全部菜单权限，不受套餐限制。

---

## 6. 前端实现

### 6.1 登录时获取租户

登录页面支持输入**租户名**（或通过域名自动识别），调用接口获取 `tenantId`：

```
GET /system/tenant/get-id-by-name?name=xxx
GET /system/tenant/get-by-website?website=xxx
```

获取到 `tenantId` 后，存入 `wsCache`（localStorage），后续所有请求自动在 Header 携带。

### 6.2 前端如何知道自己是哪个租户？

#### Vue3 (system-ui-admin-vue3)

在顶部导航栏有**租户切换下拉框**：

**`src/layout/components/TenantVisit/index.vue`**：

```vue
<el-select v-model="value" @change="handleChange" placeholder="请选择租户">
  <el-option v-for="item in tenants" :key="item.id"
    :label="item.name" :value="item.id" />
</el-select>
```

- 页面加载时调用 `GET /system/tenant/simple-list` 获取所有启用租户的列表
- 下拉框显示当前租户名，用户可选择切换
- 切换租户时设置 `visit-tenant-id` 到 cache，并刷新页面

#### Vben (yudao-ui-admin-vben)

在**顶部导航栏右侧**显示 `TenantDropdown` 组件：

**`apps/web-antdv-next/src/layouts/basic.vue`**：

```vue
<TenantDropdown
  :tenant-list="tenants"
  :visit-tenant-id="accessStore.visitTenantId"
  @success="handleTenantChange"
/>
```

- 只有拥有 `system:tenant:visit` 权限的用户才显示
- 切换时更新 `accessStore.visitTenantId`，关闭其他 Tab，刷新当前页面

#### 请求拦截器自动携带租户 ID

```typescript
// 所有请求自动添加 tenant-id
config.headers['tenant-id'] = tenantEnable ? accessStore.tenantId : undefined;
// 如果有跨租户访问，额外添加 visit-tenant-id
config.headers['visit-tenant-id'] = tenantEnable ? accessStore.visitTenantId : undefined;
```

### 6.3 租户管理页面

**后端 Controller**：`TenantController.java` — `/system/tenant/*`

| 接口 | 权限 | 说明 |
|------|------|------|
| POST `/create` | `system:tenant:create` | 创建租户（自动创建管理员账号和角色） |
| PUT `/update` | `system:tenant:update` | 更新租户 |
| DELETE `/delete` | `system:tenant:delete` | 删除租户 |
| GET `/page` | `system:tenant:query` | 分页查询租户列表 |
| GET `/get` | `system:tenant:query` | 获取单个租户详情 |
| GET `/simple-list` | 无需登录 | 获取启用的租户精简列表（用于切换） |
| GET `/get-id-by-name` | 无需登录 | 根据租户名获取租户 ID（登录用） |
| GET `/get-by-website` | 无需登录 | 根据域名获取租户信息（登录用） |

前端页面：
- Vue3: `src/views/system/tenant/index.vue` — 搜索栏 + 表格 + 分页
- Vben: `apps/web-antdv-next/src/views/system/tenant/index.vue`

### 6.4 租户套餐管理页面

**后端 Controller**：`TenantPackageController.java` — `/system/tenant-package/*`

| 接口 | 权限 | 说明 |
|------|------|------|
| POST `/create` | `system:tenant-package:create` | 创建套餐 |
| PUT `/update` | `system:tenant-package:update` | 更新套餐 |
| DELETE `/delete` | `system:tenant-package:delete` | 删除套餐 |
| GET `/page` | `system:tenant-package:query` | 分页查询套餐 |
| GET `/simple-list` | 登录即可 | 获取启用套餐列表（下拉选项） |

---

## 7. 用户管理、角色管理与租户的关系

### 7.1 隐式绑定（非显式绑定）

用户、角色与租户的关系**不是通过前端页面显式绑定的**，而是通过数据库隔离机制自动实现的：

- **AdminUserDO** 继承 `TenantBaseDO`，拥有 `tenant_id` 字段
- **RoleDO** 继承 `TenantBaseDO`，拥有 `tenant_id` 字段
- 在**创建用户/角色时**，当前请求上下文的 `tenant-id` 会自动作为值写入 `tenant_id` 字段
- 在**查询用户/角色时**，MyBatis Plus 拦截器自动拼接 `AND tenant_id = ?` 条件

### 7.2 用户/角色管理的租户隔离效果

在**用户管理页面**、**角色管理页面**中：
- 用户看不到其他租户的用户和角色（SQL 自动过滤）
- 创建用户/角色时自动归属到当前租户
- **页面上不会显示"所属租户"字段**，因为当前登录用户本身就已在某个租户的上下文中

### 7.3 租户列表页面也没有"绑定用户/角色"的功能

租户列表（`system/tenant`）只是管理租户基础信息的 CRUD，**不在该页面绑定用户或角色**。创建租户时，系统会：

1. 自动创建该租户的管理员用户
2. 自动创建 `tenant_admin` 角色
3. 自动将套餐菜单权限分配给该角色
4. 自动将管理员用户关联该角色

---

## 8. 其他层面的多租户处理

### 8.1 Redis 缓存

**TenantRedisCacheManager**：自动在缓存 Key 后拼接 `:tenantId`：

```java
// 原始 key: "user:1"
// 实际 key: "user:1:123"  (123 为 tenantId)
name = name + ":" + TenantContextHolder.getTenantId();
```

可通过 `yudao.tenant.ignore-caches` 配置忽略特定缓存。

### 8.2 定时任务

**TenantJobAspect**：标注 `@TenantJob` 的 Job 会**按租户逐个执行**：

```java
// 获取所有租户
List<Long> tenantIds = tenantFrameworkService.getTenantIds();
// 并行执行
tenantIds.parallelStream().forEach(tenantId -> {
    TenantUtils.execute(tenantId, () -> joinPoint.proceed());
});
```

### 8.3 消息队列

支持 Redis/RabbitMQ/RocketMQ/Kafka 的租户信息传递：

- **生产**：自动在消息中注入当前 `tenantId`
- **消费**：自动从消息中恢复 `tenantId` 到上下文

---

## 9. 配置项参考

```yaml
yudao:
  tenant:
    enable: true                    # 是否开启多租户，默认 true
    ignore-urls:                    # 忽略租户校验的 URL
      - /system/tenant/get-id-by-name
      - /system/tenant/simple-list
    ignore-visit-urls:              # 忽略跨租户访问校验的 URL
      - /system/tenant/get-id-by-name
    ignore-tables:                  # 忽略租户隔离的表名
      - system_tenant
      - system_tenant_package
      - system_dict_data
      - system_error_code
    ignore-caches:                  # 忽略租户后缀的缓存名
      - user
```

**注意**：`@TenantIgnore` 注解在 Controller 上的 URL 会自动加入 `ignore-urls`，在 DO 类上的表会自动加入 `ignore-tables`。

---

## 10. 总结

| 维度 | 实现方式 |
|------|----------|
| 请求传递 | HTTP Header `tenant-id` |
| 上下文存储 | `TenantContextHolder` (TransmittableThreadLocal) |
| SQL 隔离 | MyBatis Plus `TenantLineInnerInterceptor` + `TenantDatabaseInterceptor` |
| 实体标识 | 继承 `TenantBaseDO`（自动在 SQL 拼接 `tenant_id`） |
| 缓存隔离 | `TenantRedisCacheManager`（自动 Key 拼接 `:tenantId`） |
| 定时任务 | `@TenantJob` AOP（按租户逐个执行） |
| 消息队列 | MQ 拦截器（生产注入、消费恢复） |
| 权限控制 | 套餐 `menuIds` → 角色权限 → 用户 |
| 跨租户访问 | Header `visit-tenant-id` + 权限 `system:tenant:visit` |
| 前端感知 | URL 参数/登录缓存 → 顶栏租户选择器 |
