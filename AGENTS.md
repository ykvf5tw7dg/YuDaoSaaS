# AGENTS.md

## Project Structure

Two independent subprojects — no monorepo tooling:

- `backend/` — Java Spring Boot 2.7.18 + JDK 8, Maven multi-module (Yudao platform + JYC business modules)
- `frontend/` — Vue 3.4 + Vite 5 + TypeScript 5.3 + Element Plus, pnpm

See `backend/CLAUDE.md` for full backend details (modules, patterns, review checklist, code review checklist).

## Branch Convention

**All development on `dev` branch.** Never commit directly to `master`.

## Backend Commands

All run from `backend/`:

```bash
mvn clean install -DskipTests                    # Build
mvn test                                          # All tests
mvn test -Dtest=ClassName                         # Single test
mvn test -pl jyc-module-recruit/jyc-module-recruit-biz  # Module tests
mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=local   # Local (H2, no deps)
export $(cat .env | xargs) && mvn spring-boot:run -pl yudao-server -Dspring-boot.run.profiles=dev  # Dev (needs MySQL+Redis)
```

Server port: `48080`. Swagger at `/swagger-ui`. H2 console at `/h2-console` (local profile).

## Frontend Commands

All run from `frontend/`, use **pnpm** (>=8.6.0, node >=16):

```bash
pnpm install          # Install deps
pnpm dev              # Dev server (targets VITE_BASE_URL=localhost:48080)
pnpm dev-server       # Dev server (--mode dev, proxies to remote backend)
pnpm ts:check         # TypeScript check (vue-tsc --noEmit)
pnpm build:prod       # Production build
pnpm lint:eslint      # ESLint fix
pnpm lint:format      # Prettier format
pnpm lint:style       # Stylelint fix
```

## Vite Proxy Rewrites (Critical)

The dev server rewrites these paths. **Frontend API calls must use the proxy prefixes, not backend paths:**

| Frontend Path | Proxied To |
|---|---|
| `/admin-api/...` | `VITE_BASE_URL` (passthrough) |
| `/recruit-api/...` | `VITE_BASE_URL` → `/admin-api/recruit/...` |
| `/labor-api/...` | `VITE_BASE_URL` → `/admin-api/labor/...` |
| `/assistant-api/...` | `VITE_QA_API_BASE_URL` → `/admin-api/assistant/...` (separate host) |
| `/infra/ws` | WebSocket upgrade to `VITE_BASE_URL` |

Example: call `/recruit-api/job-requirements/page`, not `/recruit/job-requirements/page`.

## Key Conventions

### Backend
- **Pagination**: params are `page`/`limit` (NOT `pageNo`/`pageSize`), defaults `page=1, limit=20`
- **Error throwing**: `import static ...ServiceExceptionUtil.exception;` + `throw exception(ERROR_CODE)`
- **MapStruct**: `convert/` packages. `@Mapping(ignore=true)` fields must be set manually in service layer
- **Lombok**: `accessors.chain=true` — setters return `this`, not `void`. Interfaces must match. `@RequiredArgsConstructor` does not propagate `@Lazy` — use explicit constructor + `@Lazy` for circular deps
- **Logical delete**: `deleted=1` (deleted) / `deleted=0` (active)
- **API responses**: wrapped in `CommonResult<T>`
- **Recruit controllers**: use path `/recruit/...` directly (no `/admin-api` prefix), unlike other modules
- **SQL result types**: `COUNT(*)` → `Long`, `SUM()` → `BigDecimal`
- **Date fields**: `String` in DTOs, `LocalDate` in DOs (service layer does flexible parsing for partial dates like "2025-07")

### Frontend
- **Echart**: use `<Echart>` from `@/components/Echart/src/Echart.vue`, NOT `<Echarts>`
- **Element Plus width**: use `style="width: 240px"`, not `class="!240px"`

## Env Variables

`backend/.env` contains required env vars (DB, Redis, API keys). Gitignored — copy from `.env.example` and fill in values. Must be exported before running backend in dev/prod mode.

Frontend env files: `.env`, `.env.local`, `.env.dev`, `.env.prod` etc. in `frontend/`. Vite loads them per mode — `.env.local` for local backend, `.env.dev` for remote dev.

## CI/CD

Gitee Go pipelines (not GitHub Actions) in `.workflow/`. Build commands:
- Backend: `cd backend && mvn -B clean package -Dmaven.test.skip=true`
- Frontend: `cd frontend && npm install --legacy-peer-deps && npm run build:prod`
