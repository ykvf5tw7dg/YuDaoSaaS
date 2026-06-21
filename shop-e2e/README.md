# Shop E2E 测试

本目录是 Shop 管理后台端到端测试入口，位于后端仓库 `ruoyi-vue-pro/shop-e2e/`。测试脚本和测试报告都放在这里，避免散落到前端仓库或业务文档目录。

## 运行方式

先确保后端和前端已经启动：

```powershell
cd E:\test\shop\ruoyi-vue-pro
java -jar .\yudao-server\target\yudao-server.jar --spring.profiles.active=local
```

```powershell
cd E:\test\shop\yudao-ui-admin-vue3
pnpm dev
```

执行全部模块：

```powershell
cd E:\test\shop\ruoyi-vue-pro\shop-e2e
.\run-shop-e2e.ps1 -all
```

如果是在 Windows CMD 或双击执行，使用 CMD 包装入口：

```cmd
cd /d E:\test\shop\ruoyi-vue-pro\shop-e2e
run-shop-e2e.cmd -all
```

说明：Windows 默认常把 `.ps1` 关联到记事本，直接双击或在 CMD 中直接输入 `.ps1` 可能会打开文本而不是执行脚本。PowerShell 中用 `.\run-shop-e2e.ps1`，CMD 中用 `run-shop-e2e.cmd`。

执行单个模块：

```powershell
.\run-shop-e2e.ps1 -purchase
.\run-shop-e2e.ps1 -security
```

如果不传 `-all` 或模块开关，脚本会提示选择全部或单模块；如果不传 `-SensitivePassword`，脚本会提示输入进货/供应商访问密码，直接回车默认使用当前开发配置 `2026`。数据恢复成功闭环需要备份/数据库密码，可通过 `-BackupPassword` 或环境变量 `E2E_SHOP_BACKUP_PASSWORD` 提供；未提供时该用例会明确跳过。

本地同一时间只执行一个 E2E 进程，避免多个浏览器会话同时登录、刷新菜单或写报告时互相干扰。

可选模块：

- `all`：全部模块。
- `base`：基础登录与路由。
- `dashboard`：仪表盘。
- `product`：商品管理、分类、出售记录。
- `member`：会员与积分。
- `cart`：购物车。
- `purchase`：进货与供应商。
- `security`：数据备份与恢复。

默认使用账号 `admin / admin123`。如需指定：

```powershell
.\run-shop-e2e.ps1 -all -Username admin -Password admin123 -SensitivePassword 2026 -BackupPassword 数据库密码
```

如果前端端口不是 `3002`：

```powershell
.\run-shop-e2e.ps1 -all -BaseUrl http://localhost:3003
```

如果后端接口地址不是默认的 `http://127.0.0.1:48080/admin-api`：

```powershell
.\run-shop-e2e.ps1 -all -ApiBaseUrl http://127.0.0.1:48081/admin-api
```

打开最近一次中文报告：

```powershell
cd E:\test\shop\ruoyi-vue-pro\shop-e2e
node .\open-latest-report.mjs
```

## 报告目录

每次执行都会在脚本目录下生成独立报告：

```text
shop-e2e/
└─ reports/
   └─ yyyyMMdd-HHmmss/
      ├─ index.html
      ├─ summary.json
      ├─ playwright-results.json
      └─ artifacts/
```

文件说明：

- `index.html`：中文总报告。显示总用例数、成功数、失败数；支持筛选全部、成功、失败；每条用例可展开查看测试步骤、预期结果、实际结果、失败原因和附件。
- `summary.json`：中文报告使用的结构化汇总，适合后续做自动统计或对比。
- `playwright-results.json`：Playwright 原始结果，适合排查框架层面的细节。
- `artifacts/`：失败用例的截图、trace、console 记录等证据。全部通过时可能只有少量运行状态文件。
- `open-latest-report.mjs`：不是测试产物，是便捷工具；它会自动找到最新的 `index.html` 并用浏览器打开。

更方便分析失败的方法：

1. 先执行 `node .\open-latest-report.mjs` 打开最近报告，或直接打开某次报告目录里的 `index.html`。
2. 展开失败用例，先看“失败原因”和“实际结果”。
3. 如果有 `trace.zip`，执行下面命令打开交互式回放：

```powershell
cd E:\test\shop\yudao-ui-admin-vue3
pnpm exec playwright show-trace E:\test\shop\ruoyi-vue-pro\shop-e2e\reports\yyyyMMdd-HHmmss\artifacts\...\trace.zip
```

4. 如果只是页面文案或路径变化，先同步更新对应模块的 `tests/cases/<module>.json` 和 `tests/specs/<module>.spec.js`；如果是真 bug，再回到前后端代码修复。

## 数据清理规则

用例分为两类：

- 只读巡检用例：只做登录、页面加载、刷新、敏感访问解锁和备份恢复入口检查，不创建业务数据。
- 业务链路用例：会创建 E2E 专用分类、商品、会员和出售订单，用例结束时先取消测试订单，再删除会员、商品和分类。

会写业务数据的用例必须在 `finally` 中登记清理动作，并把 `cleanup-results.txt` 作为报告附件，方便失败后确认现场是否已恢复。

## 维护规则

- `scripts/`：执行入口目录，实际 runner 放在这里；根目录 `run-shop-e2e.ps1`、`run-shop-e2e.cmd`、`run.mjs`、`open-latest-report.mjs` 只是兼容转发入口。
- `tests/cases/<module>.json`：按模块维护用例说明、步骤和预期结果。
- `tests/specs/<module>.spec.js`：按模块维护 Playwright 断言脚本。
- `tests/shared/shop-test-helper.cjs`：登录、控制台错误收集、敏感访问解锁等公共逻辑。
- `tests/用例清单/Shop-E2E-测试用例清单.md`：中文测试用例清单，给人阅读和评审；当前用 Markdown 表格维护，方便代码评审和版本对比。
- 新增 Shop 页面、路由、权限按钮或备份恢复流程时，同步维护对应模块的 `tests/cases/<module>.json`、`tests/specs/<module>.spec.js` 和中文用例清单。
- 测试只聚焦 Shop 模块，不验证租户新增、套餐等多租户管理功能；所有 Shop 业务场景默认在“测试”租户下执行，并按当前租户数据口径断言。
- 进货和供应商访问密码来自后端 `shop.security.sensitive-password` 配置；当前开发默认值是 `2026`。

## README 和 TESTING 的区别

- `README.md`：目录总览和长期维护入口，说明每个目录/文件做什么，以及后续如何新增用例。
- `TESTING.md`：执行手册，专门给“现在要跑测试的人”看，包含最短命令、报告位置和失败分析方法。

## 文件说明

- `AGENTS.md`：给后续 agent 看的本目录工作规则。
- `README.md`：本文件，说明目录结构、文件用途和维护规则。
- `TESTING.md`：测试执行手册。
- `run-shop-e2e.ps1`：PowerShell 兼容入口，转发到 `scripts/run-shop-e2e.ps1`。
- `run-shop-e2e.cmd`：Windows CMD 入口，避免 `.ps1` 被记事本打开。
- `run.mjs`：Node 兼容入口，转发到 `scripts/run.mjs`。
- `open-latest-report.mjs`：Node 兼容入口，转发到 `scripts/open-latest-report.mjs`。
- `playwright.config.cjs`：Playwright 配置，指定测试目录、浏览器、报告输出和进度 reporter。
- `scripts/run.mjs`：核心执行器，负责解析模块、选择用例、启动 Playwright、生成报告。
- `scripts/run-shop-e2e.ps1`：PowerShell 实际执行脚本，支持 `-all` 和模块开关。
- `scripts/run-shop-e2e.cmd`：CMD 实际执行脚本。
- `scripts/open-latest-report.mjs`：打开最新中文报告。
- `lib/cases.mjs`：加载 `tests/cases/*.json`。
- `lib/progress-reporter.cjs`：实时输出“共几个、当前第几个、成功/失败”。
- `lib/report.mjs`：把 Playwright 原始 JSON 生成中文 `index.html` 和 `summary.json`。
- `tests/cases/`：模块化用例定义。
- `tests/specs/`：模块化自动化脚本。
- `tests/shared/`：测试共享逻辑。
- `tests/用例清单/`：中文测试用例清单。
- `reports/`：新生成的测试报告目录。
- `report/`：旧版历史报告目录，仅兼容读取，不再写入新报告。
