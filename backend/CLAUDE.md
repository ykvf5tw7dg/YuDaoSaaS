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

## Code Conventions

- Use MapStruct for object conversion (see `convert/` packages)
- Entity classes use `@KeySequence` for Oracle/PostgreSQL ID generation
- Logical delete: `deleted=1` (deleted), `deleted=0` (active)
- API responses wrapped in `CommonResult<T>` from framework
- Error codes defined in `*ErrorCodeConstants.java` enums

## Testing

Tests use JUnit 5 + Mockito. Integration tests are located in `src/test/java/` within each module's biz layer.