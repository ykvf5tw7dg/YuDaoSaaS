# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Java Spring Boot backend based on the **芋道 (Yudao)** open-source rapid development platform (ruoyi-vue-pro). It's a multi-module monolithic architecture with custom business modules added for HR/labor management functionality.

- **Framework**: Spring Boot 2.7.18, JDK 8
- **Database**: MySQL (production), H2 (local development mode)
- **ORM**: MyBatis Plus
- **Auth**: Spring Security + Token + Redis
- **Workflow**: Flowable
- **API Docs**: Swagger/Knife4j at `/swagger-ui`

## Build & Run Commands

```bash
# Build the project
mvn clean install -DskipTests

# Run tests
mvn test

# Run a single test class
mvn test -Dtest=ClassName

# Run specific module tests
mvn test -pl yudao-module-system/yudao-module-system-biz

# Start the application (local mode with H2 database)
mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=local

# Start in production mode (requires MySQL + Redis)
mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=prod
```

The main application entry point is `yudao-server/src/main/java/cn/iocoder/yudao/server/YudaoServerApplication.java`.

Server runs on port **48080** by default.

## Module Structure

### Core Yudao Modules (from upstream)
| Module | Purpose |
|--------|---------|
| `yudao-module-system` | System functions (users, roles, permissions, tenants) |
| `yudao-module-infra` | Infrastructure (code generation, file storage, jobs, config) |
| `yudao-module-member` | Member center (C-end user management) |
| `yudao-module-bpm` | Business Process Management (Flowable workflow) |
| `yudao-module-crm` | CRM system |
| `yudao-module-mp` | WeChat public account integration |

### Custom JYC Business Modules
| Module | Purpose |
|--------|---------|
| `jyc-module-pms` | Personnel Management System |
| `jyc-module-labor` | Labor/Workforce management with WeChat Work integration |
| `jyc-module-recruit` | Recruitment system with AI assistant integration |

Each module follows the **api/biz** split pattern:
- `*-api`: Contains DTOs, enums, and interfaces shared between modules
- `*-biz`: Contains implementation, controllers, services, and DAL

### Framework Layer (`yudao-framework/`)
Custom Spring Boot starters for cross-cutting concerns:
- `yudao-spring-boot-starter-security`: Authentication & authorization
- `yudao-spring-boot-starter-mybatis`: MyBatis Plus extensions
- `yudao-spring-boot-starter-redis`: Redis/Redisson integration
- `yudao-spring-boot-starter-web`: Web MVC configuration
- `yudao-spring-boot-starter-excel`: Excel import/export
- `yudao-spring-boot-starter-biz-tenant`: Multi-tenant support

## Key Architectural Patterns

### Package Structure (within each module's biz layer)
```
com.jyc.module.{module}/
├── controller/     # REST API controllers (admin/app endpoints)
├── service/        # Business logic (interface + impl subdirectory)
├── dal/            # Data Access Layer
│   ├── dataobject/ # Entity classes (DO)
│   └── mysql/      # MyBatis mappers
├── convert/        # MapStruct converters (DO ↔ DTO/VO)
├── dto/            # Data transfer objects
├── client/         # External service clients (HTTP calls)
├── config/         # Module-specific Spring configuration
└── framework/      # Module-specific framework extensions
```

### Controller URL Patterns
- Admin API: `/admin-api/{module}/{function}` - Requires authentication, tenant-aware
- App API: `/app-api/{module}/{function}` - For C-end users (member auth)
- **Recruit 模块特殊路径**：`/recruit/{module}/{function}`（如 `/recruit/application/create`、`/recruit/job-requirements/page`），**不带** `/admin-api` 前缀

### Multi-Tenancy
The system supports SaaS multi-tenancy. Tenant ID is passed via header `tenant-id`. Tables without tenant isolation are listed in `yudao.tenant.ignore-tables`.

### Authentication
Uses token-based auth with Redis storage. Mock mode (`yudao.security.mock-enable=true`) allows bypassing auth in local development.

## Database

### SQL Scripts Location
`sql/mysql/` contains schema scripts:
- `ruoyi-vue-pro.sql`: Core system tables
- `quartz.sql`: Scheduled job tables
- `bpm.sql`: Workflow tables
- `labor.sql`: Labor module tables
- `pms.sql`: PMS tables

### Local Development with H2
When running with `local` profile, the app uses embedded H2 database in MySQL compatibility mode. H2 console is available at `/h2-console`.

## External Integrations

### WeChat Work (企业微信)
Configuration in `wechat.cp` and `wx.cp`. Used for labor module callbacks.

### AI Assistant Services
Recruit and Labor modules call external Python/Flask AI services:
- `recruit.assistant.python-service.url`
- `labor.assistant.flask-service.url`

## Development Workflow

- **所有代码修改必须在 `dev` 分支上进行**，禁止在其他分支（如 `master`）上直接开发。
- 修改代码前，必须先确认当前处于 `dev` 分支；若不在，需先切换：`git checkout dev`。
- **提交代码到仓库之前，必须做代码检视（Code Review）**，检查点包括：
  - 前后端接口参数名是否一致（如分页参数 `page/limit` vs `pageNo/pageSize`）
  - DTO/VO 字段结构是否与前端类型定义匹配（扁平字段 vs 嵌套对象）
  - 枚举/字典值类型是否一致（后端 Integer vs 前端 string）
  - 分页组件使用是否正确（确认 Pagination 事件参数被实际使用）
  - el-dialog 内使用 Pagination 时需处理浮动问题

## Code Conventions

- Use MapStruct for object conversion (see `convert/` packages)
- Entity classes use `@KeySequence` for Oracle/PostgreSQL ID generation
- Logical delete: `deleted=1` (deleted), `deleted=0` (active)
- API responses wrapped in `CommonResult<T>` from framework
- Error codes defined in `*ErrorCodeConstants.java` enums
- **抛异常模式**：`import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;` + `throw exception(ERROR_CODE)`
- **分页参数**：Controller 使用 `page`/`limit`（非 `pageNo`/`pageSize`），默认值 `page=1, limit=20`
- **JobRequirementWithCompanyDTO**：公司字段是扁平的 `companyName` 字符串，不是嵌套的 `companyInfo` 对象

## Testing

Tests use JUnit 5 + Mockito. Integration tests are located in `src/test/java/` within each module's biz layer.