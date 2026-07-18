# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run Commands

```bash
# Build the entire project (skip tests for speed)
mvn compile
mvn package -Dmaven.test.skip=true

# Run all tests
mvn test

# Run a single test class
mvn test -pl yudao-module-system -Dtest=TenantServiceImplTest

# Run a specific test method
mvn test -pl yudao-module-system -Dtest=TenantServiceImplTest#testCreateTenant

# Run the server (port 48080, profile: local)
mvn spring-boot:run -pl yudao-server
# Or run cn.iocoder.yudao.server.YudaoServerApplication in IDE

# MySQL initialization (pick one database type)
# Run scripts in sql/mysql/ directory sequentially
```

- **Java 17**, **Spring Boot 3.5.x**, **Maven** (no `mvnw` wrapper — use system `mvn`)
- Local MySQL on `localhost:33306`, database `system-pro`, user `root` / `datavdb@168`
- Local Redis on `localhost:63792`
- Active Spring profile: `local` (`application-local.yaml`)
- Server base URL: `http://localhost:48080`

## Module Architecture

```
ruoyi-vue-pro/
├── yudao-dependencies/       # BOM — all dependency versions
├── yudao-framework/          # ~15 custom Spring Boot starters
│   ├── yudao-common/                    # Shared enums, exceptions, utils, CommonResult
│   ├── yudao-spring-boot-starter-web/   # Global exception/response handlers, XSS, desensitization
│   ├── yudao-spring-boot-starter-security/ # Token auth, SSO, permission checks
│   ├── yudao-spring-boot-starter-mybatis/ # MyBatis Plus, Druid, multi-datasource
│   ├── yudao-spring-boot-starter-redis/   # Redisson, caching
│   ├── yudao-spring-boot-starter-mq/      # Redis/RabbitMQ/Kafka/RocketMQ abstraction
│   ├── yudao-spring-boot-starter-job/     # Quartz scheduling
│   ├── yudao-spring-boot-starter-excel/   # Excel import/export
│   ├── yudao-spring-boot-starter-monitor/ # SkyWalking, Spring Boot Admin
│   ├── yudao-spring-boot-starter-protection/ # Distributed lock, idempotency, rate limiting
│   ├── yudao-spring-boot-starter-test/    # Base test classes (BaseDbUnitTest, etc.)
│   ├── yudao-spring-boot-starter-websocket/
│   ├── yudao-spring-boot-starter-biz-tenant/     # Multi-tenant SaaS
│   ├── yudao-spring-boot-starter-biz-data-permission/ # Row-level data permissions
│   └── yudao-spring-boot-starter-biz-ip/         # IP region resolution
├── yudao-server/             # Spring Boot main app — aggregates module dependencies
├── yudao-module-system/      # Users, roles, menus, tenants, auth, OAuth2, SMS, mail
├── yudao-module-infra/       # Code gen, file storage, config, scheduled tasks, API logging, WebSocket
├── yudao-module-bpm/         # Flowable-based workflows (BPMN + simple designer)
├── yudao-module-report/      # Report designer, dashboard designer
├── yudao-module-crm/         # CRM (customers, leads, opportunities)
├── yudao-module-erp/         # ERP (purchase, sales, inventory, finance)
├── yudao-module-mes/         # Manufacturing execution
├── yudao-module-wms/         # Warehouse management
├── yudao-module-ai/          # AI models (LLM chat, image, music, knowledge base, MCP)
├── yudao-module-iot/         # IoT (devices, rules, TDengine)
├── yudao-module-im/          # Instant messaging (WebSocket, LiveKit)
└── yudao-module-{member,mp,pay,mall}/ # Commented out by default; uncomment in pom.xml
```

The `yudao-server` is a thin shell — it only contains the `@SpringBootApplication` main class
and pulls in desired `yudao-module-*` dependencies. Modules to include are toggled in
`yudao-server/pom.xml` by commenting/uncommenting dependencies.

## Module Internal Structure

Every `yudao-module-*` follows the same layered pattern under `cn.iocoder.yudao.module.<name>`:

| Package | Purpose |
|---------|---------|
| `controller/admin/<feature>/` | REST controllers; sub-package `vo/` holds request/response VOs |
| `service/<feature>/` | Service interfaces + `*ServiceImpl` classes |
| `dal/dataobject/<feature>/` | `*DO.java` — MyBatis Plus entities (table mapping) |
| `dal/mysql/<feature>/` | `*Mapper.java` — MyBatis Plus BaseMapper interfaces |
| `dal/redis/` | Redis DAOs (cached data access) |
| `convert/<feature>/` | MapStruct `*Convert` interfaces for DO ↔ VO conversion |
| `enums/` | Enums, dict constants, and `ErrorCodeConstants` per module |
| `api/` | Feign-style API interfaces exposed for cross-module calls |
| `job/` | Quartz `@JobHandler` classes |
| `mq/` | Message queue producers and consumers |

### Key Coding Conventions

- **API response**: Controllers return `CommonResult<T>`. `GlobalResponseBodyHandler` auto-wraps
  non-`CommonResult` returns. Use `success(getWxBookList())` from `cn.iocoder.yudao.framework.common.pojo.CommonResult`.
- **Error handling**: Throw `ServiceException` with error codes from module-specific
  `ErrorCodeConstants` enums. `GlobalExceptionHandler` handles them.
- **Validation**: Jakarta Bean Validation annotations on VO classes.
- **DO ↔ VO conversion**: MapStruct interfaces in `convert/` package. Use `@Mapper` annotation.
- **MyBatis Plus**: `id-type: NONE` (auto-adapts per DB), logical delete enabled (`1`/`0`),
  encryptor for encrypted fields.
- **Multi-tenant**: `yudao.tenant.enable: true` by default. Tenant ID handled transparently by
  the tenant starter. Use `@TenantIgnore` to bypass.
- **API doc**: Knife4j (Swagger) at `/swagger-ui`, OpenAPI at `/v3/api-docs`.
- **Security**: `YudaoWebSecurityConfigurerAdapter` configures Spring Security with token-based auth.
  Permit-all URLs in `yudao.security.permit-all_urls`.

## Testing

Tests live in `src/test/java/` mirroring the main source package structure. Base classes in
`yudao-framework/yudao-spring-boot-starter-test`:

| Base Class | When to Use |
|------------|-------------|
| `BaseDbUnitTest` | Service/DAO tests needing H2 in-memory DB + MyBatis |
| `BaseDbAndRedisUnitTest` | Same as above + embedded Redis mock |
| `BaseRedisUnitTest` | Redis-only tests |
| `BaseMockitoUnitTest` | Pure Mockito, no Spring context |

- Test SQL cleanup scripts: each module has `src/test/resources/sql/clean.sql`
- `@Sql(scripts = "/sql/clean.sql", executionPhase = AFTER_TEST_METHOD)` cleans DB after each test
- Profile `unit-test` is active during tests (H2 datasource, mocked external services)
- Mock dependencies with `@MockitoBean` (Spring Boot 3.4+ replacement for `@MockBean`)
- `cn.iocoder.yudao.framework.test.core.util.RandomUtils` and `AssertUtils` for test data and assertions

## Key Configuration Files

- `application.yaml` — shared config (Knife4j, MyBatis Plus, Flowable, security, AI, etc.)
- `application-local.yaml` — local dev overrides (DB, Redis, MQ addresses, port 48080)
- `application-unit-test.yaml` — test profile (H2 in-memory DB)
- `yudao-dependencies/pom.xml` — central version BOM for all dependencies

## Database

- SQL scripts per DB type in `sql/<db-type>/` (mysql, postgresql, oracle, sqlserver, dm, kingbase, opengauss, db2)
- Run MySQL scripts in order: `sql/mysql/ruoyi-vue-pro.sql` then data patch scripts
