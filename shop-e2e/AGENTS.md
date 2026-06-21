# Shop E2E Agent 指南

## 适用范围

本文件覆盖 `ruoyi-vue-pro/shop-e2e/`。这里存放 Shop 管理后台端到端测试脚本、模块化用例和报告生成器。

## 目录职责

- `scripts/`：实际执行入口。`run.mjs` 负责选择模块、设置环境变量、调用 Playwright、生成中文报告；`run-shop-e2e.ps1` 和 `run-shop-e2e.cmd` 是 Windows 执行入口；`open-latest-report.mjs` 打开最新报告。
- `tests/cases/`：按模块拆分的用例定义。每个 JSON 文件只维护对应模块的用例标题、步骤和预期结果。
- `tests/specs/`：按模块拆分的 Playwright 脚本。后续新增某模块用例时，只改对应模块 spec。
- `tests/shared/`：登录、敏感访问、控制台错误收集、证据附件等共享逻辑。
- `tests/用例清单/`：中文测试用例清单，给人阅读和评审。
- `lib/`：报告生成、用例加载和进度 reporter。
- `reports/`：每次执行生成的时间戳报告目录，属于本地运行产物，不纳入代码变更。

## 执行方式

PowerShell：

```powershell
cd E:\test\shop\ruoyi-vue-pro\shop-e2e
.\run-shop-e2e.ps1 -all
.\run-shop-e2e.ps1 -purchase
```

Windows CMD：

```cmd
cd /d E:\test\shop\ruoyi-vue-pro\shop-e2e
run-shop-e2e.cmd -all
```

如果 `.ps1` 被记事本打开，说明当前是在 CMD、资源管理器或文件关联场景里打开了 PowerShell 脚本；改用 PowerShell 执行 `.\run-shop-e2e.ps1`，或在 CMD 中执行 `run-shop-e2e.cmd`。

## 维护规则

- 总脚本支持 `-all` 全跑，也支持 `-purchase` 等模块开关单模块执行。
- 本地同一时间只运行一个 E2E 进程，避免多个浏览器会话同时登录、刷新菜单或写报告时互相干扰。
- 新增模块时，同步新增 `tests/cases/<module>.json` 和 `tests/specs/<module>.spec.js`，并更新 `tests/用例清单/Shop-E2E-测试用例清单.md`。
- 后续任何 Shop 业务场景变更、新需求设计、规则口径调整，或用户明确给出场景并要求“补充到端到端用例”时，都必须在本目录同步更新：`tests/cases/` 维护中文步骤和预期，`tests/specs/` 维护可执行 Playwright 脚本，`tests/用例清单/Shop-E2E-测试用例清单.md` 维护人工评审清单；涉及库存、积分、欠款、订单、图片文件、仪表盘等跨模块后果的场景，必须增加真实数据联动断言。
- 新增用例必须在报告中能看到步骤、预期、实际结果和失败原因。
- 会写业务数据的用例必须在用例结束后清理本次数据，并在报告中说明清理结果。
- 报告目录固定为 `reports/yyyyMMdd-HHmmss/`，每次执行只有一个总报告 `index.html`。
