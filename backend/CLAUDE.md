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

### 环境变量

启动后端时需要设置以下环境变量。项目根目录已有 `backend/.env` 文件（已被 `.gitignore` 忽略），包含所有环境变量。

```bash
# 数据库
DB_MASTER_URL=jdbc:mysql://127.0.0.1:3306/RUOYI-VUE-PRO?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&nullCatalogMeansCurrent=true
DB_MASTER_USERNAME=root
DB_MASTER_PASSWORD=1qaz@WSX

# Redis
REDIS_HOST=127.0.0.1
REDIS_PASSWORD=
REDIS_PORT=6379

# LLM API Keys（按需配置，未使用的填 sk-xxx）
DEEPSEEK_API_KEY=sk-xxx
OPENAI_API_KEY=sk-xxx
HUNYUAN_API_KEY=<your-key>

# 阿里云 OSS / OCR
OSS_ACCESS_KEY_ID=<your-key>
OSS_ACCESS_KEY_SECRET=<your-secret>
ALIYUN_ACCESS_KEY_ID=<your-key>
ALIYUN_ACCESS_KEY_SECRET=<your-secret>

# OCR 提供商: ALIYUN / TENCENT / MOCK
OCR_PROVIDER=ALIYUN

# 腾讯地图 / LBS
TENCENT_GIS_KEY=<your-key>
TENCENT_GIS_SECRET=<your-secret>
TENCENT_LBS_KEY=<your-key>

# 企业微信
WECHAT_WORK_CORP_ID=<your-corp-id>
WECHAT_WORK_AGENT_ID=<your-agent-id>
WECHAT_WORK_SECRET=<your-secret>
WECHAT_WORK_TOKEN=<your-token>
WECHAT_WORK_AES_KEY=<your-aes-key>

# 微信小程序 / 公众号
WX_MINI_APP_ID=<your-app-id>
WX_MINI_APP_SECRET=<your-secret>
WX_MP_APP_ID=<your-app-id>
WX_MP_SECRET=<your-secret>

# 钉钉
DINGTALK_CLIENT_ID=<your-client-id>
DINGTALK_CLIENT_SECRET=<your-secret>

# 快递鸟
KD_NIAO_API_KEY=<your-key>
KD_NIAO_BUSINESS_ID=<your-id>

# MyBatis 加密
MYBATIS_ENCRYPTOR_PASSWORD=<your-password>
```

**启动命令示例**（从 `.env` 加载环境变量后启动）：
```bash
cd backend
export $(cat .env | xargs) && mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=prod
```

**IDE 配置**：在 IntelliJ IDEA 的 Run Configuration → Environment variables 中粘贴上述变量。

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

## Code Review Checklist

提交代码前必须逐项检查：

### 前后端接口一致性
- [ ] 后端 Controller 参数名与前端 API 调用参数名一致（驼峰 vs 下划线）
- [ ] 后端 DTO 字段类型与前端 TypeScript 接口定义匹配（特别注意 `Integer` vs `String`、`Long` vs `number`）
- [ ] 后端 DO 字段类型与数据库实际存储一致（如 `headcount` 是 `String` 而非 `Integer`）
- [ ] 前端 API 路径使用 `/recruit-api/` 前缀（vite 代理会 rewrite 为 `/admin-api/recruit/`），**不是** `/recruit/`

### 数据类型安全
- [ ] SQL 查询结果字段类型与 DTO/VO 定义匹配（`GROUP BY` 统计查询中 `COUNT(*)` 返回 `Long`、`SUM()` 返回 `BigDecimal`）
- [ ] MyBatis XML 中 `resultType` 指向正确的 VO 类全限定名
- [ ] 日期字段在 DTO 中用 `String`（LLM/fastjson 可能返回不完整日期如 "2025-07"），在 DO 中用 `LocalDate`，Service 层做灵活解析
- [ ] MySQL `GROUP BY` 查询的 `CASE WHEN` 表达式返回类型统一

### Lombok & MapStruct
- [ ] 项目配置了 `lombok.accessors.chain=true`（setter 返回 `this` 而非 `void`），接口定义中 setter 返回类型必须匹配
- [ ] MapStruct `@Mapping(target = "xxx", ignore = true)` 标记的字段需在 Service 层手动赋值
- [ ] `@RequiredArgsConstructor` 生成的构造器不传播 `@Lazy`，循环依赖需改为显式构造器 + `@Lazy` 参数注解

### 前端规范
- [ ] 使用 `<Echart>` 组件（非 `<Echarts>`），位于 `@/components/Echart/src/Echart.vue`
- [ ] 避免同一 API 重复调用，`Promise.all` 中不应有重复的请求
- [ ] 未使用的 import 必须清理
- [ ] Element Plus 组件宽度用 `style="width: 240px"` 而非 `class="!240px"`

### 幂等与并发
- [ ] 数据插入前检查是否已存在（upsert 模式：先查后更新/插入），避免唯一键冲突
- [ ] 异步回调（`CompletableFuture.runAsync`）中保存结果的方法需独立处理异常，不影响主流程

## Testing

Tests use JUnit 5 + Mockito. Integration tests are located in `src/test/java/` within each module's biz layer.