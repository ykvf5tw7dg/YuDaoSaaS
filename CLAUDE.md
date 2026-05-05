# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is the **ruoyi-vue-pro** enterprise management platform based on the Yudao framework, extended with custom HR/labor/recruit modules. It's a full-stack monolithic application with separate backend and frontend.

- **Backend**: Spring Boot 2.7.18 + JDK 8 + MyBatis Plus + MySQL/H2 + Redis + Flowable workflow
- **Frontend**: Vue 3.4 + Vite 5 + TypeScript 5.3 + Element Plus + pnpm
- **Server Port**: `48080` (backend), `80` (frontend dev)

## Branch Convention

**All development on `dev` branch.** Never commit directly to `master`.

## Backend Commands

Run from `backend/` directory:

```bash
mvn clean install -DskipTests                    # Build all modules
mvn test                                          # Run all tests
mvn test -Dtest=ClassName                         # Single test class
mvn test -pl jyc-module-recruit/jyc-module-recruit-biz  # Module tests
mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=local   # Local (H2, no external deps)
export $(cat .env | xargs) && mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=dev  # Dev (MySQL+Redis)
```

Swagger UI at `/swagger-ui`. H2 console at `/h2-console` (local profile).

## Frontend Commands

Run from `frontend/` directory with **pnpm** (>=8.6.0, node >=16):

```bash
pnpm install          # Install dependencies
pnpm dev              # Dev server (localdev mode, mocks backend)
pnpm dev-server       # Dev server (dev mode, proxies to real backend at VITE_BASE_URL)
pnpm ts:check         # TypeScript validation (vue-tsc --noEmit)
pnpm build:prod       # Production build
pnpm lint:eslint      # ESLint fix
pnpm lint:format      # Prettier format
```

## Vite Proxy Rewrites (Critical)

Frontend API calls must use these proxy prefixes (not raw backend paths):

| Frontend Path | Backend Path After Rewrite |
|---|---|
| `/admin-api/...` | passthrough |
| `/recruit-api/...` | `/admin-api/recruit/...` |
| `/labor-api/...` | `/admin-api/labor/...` |
| `/assistant-api/...` | `/admin-api/assistant/...` |

Example: Frontend calls `/recruit-api/job-requirements/page` → Backend receives `/admin-api/recruit/job-requirements/page`.

## Module Structure

### Backend Modules
- **yudao-module-system**: Users, roles, permissions, multi-tenancy
- **yudao-module-infra**: Code generation, file storage, scheduled jobs
- **yudao-module-bpm**: Flowable workflow engine
- **yudao-module-crm**: CRM system
- **jyc-module-pms**: Personnel management
- **jyc-module-labor**: Labor/workforce with WeChat Work integration
- **jyc-module-recruit**: Recruitment with AI assistant (LLM resume parsing)

Each module follows **api/biz** split:
- `*-api`: DTOs, enums, interfaces (shared between modules)
- `*-biz`: Controllers, services, DAL, implementation

### Backend Package Structure (within biz)
```
com.jyc.module.{module}/
├── controller/     # REST controllers (admin/app subdirs)
├── service/        # Interface + impl/
├── dal/
│   ├── dataobject/ # Entity classes (DO)
│   └── mysql/      # MyBatis mappers
├── convert/        # MapStruct converters
├── dto/            # Transfer objects
└── client/         # External HTTP clients
```

### Frontend Structure
```
src/
├── api/            # HTTP request modules (per domain)
├── views/          # Page components (recruit/, labor/, pms/, system/, etc.)
├── components/     # Shared components (Echart, Form, etc.)
├── router/         # Vue Router config (modules/ for domain routes)
├── store/          # Pinia state modules
└── utils/          # Helpers (routerHelper, dateUtil, etc.)
```

## Key Conventions

### Backend
- **Lombok**: `lombok.config` sets `accessors.chain=true` — setters return `this`, not `void`. Interface definitions must match.
- **MapStruct**: Converters in `convert/` packages. `@Mapping(ignore=true)` fields must be set manually in service layer.
- **Error throwing**: `import static ...ServiceExceptionUtil.exception;` + `throw exception(ERROR_CODE)`
- **Pagination**: Controller params are `page`/`limit` (defaults: page=1, limit=20), NOT `pageNo`/`pageSize`
- **Logical delete**: `deleted=1` (deleted) / `deleted=0` (active)
- **API response**: Wrapped in `CommonResult<T>`
- **Recruit controllers**: Path `/recruit/...` directly (no `/admin-api` prefix), unlike other modules

### Frontend
- **Echart component**: Use `<Echart>` (from `@/components/Echart/src/Echart.vue`), not `<Echarts>`
- **Element Plus width**: Use `style="width: 240px"` instead of `class="!240px"`
- **Pagination in dialogs**: May need float handling fixes
- **API base URL**: Always use proxy prefix (`/recruit-api/`, `/labor-api/`), never backend path directly

### SQL Types
- `COUNT(*)` → `Long` in MyBatis result types
- `SUM()` → `BigDecimal` in MyBatis result types
- Date fields: `String` in DTOs (LLM may return incomplete dates like "2025-07"), `LocalDate` in DOs

## Python HR Assistant Service

Full API docs: `/Users/liuqingen/joyang-hr-assistant/docs/api-matching-api.md`

Base URL: `http://{host}:{port}/recruit` (dev default `http://localhost:5001/recruit`)
Java client: `RecruitAssistantClient.java` + `RecruitAssistantWebClientConfig.java` in `jyc-module-recruit-biz`
Response envelope: `{ "code": int, "data": object, "msg": string }` — Java controller extracts `data` to forward.

### Endpoints

| # | Method | Path | Description |
|---|--------|------|-------------|
| 1 | POST | `/recruit/resumes/{resumeId}/standardize` | Resume → LLM structured profile |
| 2 | POST | `/recruit/positions/{jobId}/standardize` | Position → LLM structured profile |
| 3 | GET | `/recruit/positions/{jobId}/match-resumes?topK=10&ensureStandardized=true` | Position → matched resumes |
| 4 | GET | `/recruit/resumes/{resumeId}/match-positions?topK=10&ensureStandardized=true` | Resume → matched positions |

### Key constraints
- Standardization takes **10-20s** (LLM call) — set read timeout >= 180s
- Matching is **milliseconds** if both sides are already standardized (vector search)
- `ensureStandardized=true` auto-triggers standardization when not done yet
- Java uses Spring WebFlux WebClient with connection pool (max 50), read timeout 180s
- In Spring MVC controllers, `.block()` is used on Mono — this is intentional

### match_details 6 matching dimensions

| Dimension key | Weight | Description |
|---|---|---|
| `技能要求.核心技能` | 0.30 | Core professional skills |
| `技能要求.技术栈` | 0.20 | Tech tools/frameworks |
| `经验要求.行业背景` | 0.15 | Industry/functional experience |
| `教育要求.学历要求` | 0.15 | Education level |
| `经验要求.工作年限` | 0.10 | Years of experience |
| `软性要求.软技能` | 0.10 | Soft skills |

Score = Σ(dimension_score × weight), range 0~1.

## Environment Variables

Backend requires `backend/.env` (gitignored, copy from `.env.example`):

```bash
# Database
DB_MASTER_URL=jdbc:mysql://127.0.0.1:3306/RUOYI-VUE-PRO...
DB_MASTER_USERNAME=root
DB_MASTER_PASSWORD=...

# Redis
REDIS_HOST=127.0.0.1
REDIS_PORT=6379

# LLM API Keys (for resume parsing)
DEEPSEEK_API_KEY=sk-xxx
OPENAI_API_KEY=sk-xxx

# Aliyun OSS/OCR
OSS_ACCESS_KEY_ID=...
ALIYUN_ACCESS_KEY_SECRET=...
OCR_PROVIDER=ALIYUN

# WeChat Work/Mini Program
WECHAT_WORK_CORP_ID=...
WX_MINI_APP_ID=...
```

Frontend uses `.env.local` (localdev mock mode) or `.env.dev` (proxy to real backend).

## Code Review Checklist

Before committing, verify:

1. **Frontend API paths**: Use `/recruit-api/` prefix (not `/recruit/` or `/admin-api/recruit/`)
2. **Param names**: Backend `page/limit` matches frontend, not `pageNo/pageSize`
3. **Type alignment**: DTO `Integer` ↔ TypeScript `number`, DTO `Long` ↔ TypeScript `number`
4. **SQL result types**: `COUNT(*)` returns `Long`, `SUM()` returns `BigDecimal`
5. **MyBatis XML**: `resultType` points to correct VO class
6. **Date handling**: DTO uses `String`, DO uses `LocalDate`, Service parses flexibly
7. **Lombok chain**: Setter return types match in interfaces
8. **MapStruct ignore**: Fields marked `ignore=true` set manually in Service
9. **No unused imports**: Clean up before commit
10. **Echart spelling**: Use `<Echart>` not `<Echarts>`
11. **Avoid duplicate API calls**: Check `Promise.all` for duplicates

## Testing

- Backend: JUnit 5 + Mockito, tests in `src/test/java/` within each module's biz layer
- Run single test: `mvn test -Dtest=ClassName -pl module-path`

## CI/CD

Gitee Go pipelines in `.workflow/`. Build commands:
- Backend: `cd backend && mvn -B clean package -Dmaven.test.skip=true`
- Frontend: `cd frontend && npm install --legacy-peer-deps && npm run build:prod`