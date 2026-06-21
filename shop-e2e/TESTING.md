# Shop E2E 执行说明

## 前置条件

先启动后端和前端：

```powershell
cd E:\test\shop\ruoyi-vue-pro
java -jar .\yudao-server\target\yudao-server.jar --spring.profiles.active=local
```

```powershell
cd E:\test\shop\yudao-ui-admin-vue3
pnpm dev
```

默认前端地址是 `http://localhost:3002`，默认登录租户和账号是 `测试 / admin / admin123`。

## 执行全部用例

```powershell
cd E:\test\shop\ruoyi-vue-pro\shop-e2e
.\run-shop-e2e.ps1 -all
```

Windows CMD 或双击场景使用：

```cmd
cd /d E:\test\shop\ruoyi-vue-pro\shop-e2e
run-shop-e2e.cmd -all
```

`.ps1` 在 CMD 或资源管理器里可能会被 Windows 按文件关联交给记事本打开；这是 Windows 的默认安全行为，不代表脚本内容有问题。

## 执行单个模块

```powershell
.\run-shop-e2e.ps1 -product
.\run-shop-e2e.ps1 -purchase
.\run-shop-e2e.ps1 -security
```

可选开关：`-all`、`-base`、`-dashboard`、`-product`、`-member`、`-cart`、`-purchase`、`-security`。

如果不传模块开关，脚本会提示选择全部或单模块。如果不传 `-SensitivePassword`，脚本会要求输入进货/供应商访问密码，直接回车默认使用当前开发配置 `2026`。恢复成功闭环需要备份/数据库密码，可通过 `-BackupPassword 数据库密码` 或环境变量 `E2E_SHOP_BACKUP_PASSWORD` 提供；未提供时该用例会跳过。

本地同一时间只执行一个 E2E 进程，避免多个浏览器会话同时登录、刷新菜单或写报告时互相干扰。

如果后端接口地址不是默认的 `http://127.0.0.1:48080/admin-api`，通过 `-ApiBaseUrl` 指定：

```powershell
.\run-shop-e2e.ps1 -cart -ApiBaseUrl http://127.0.0.1:48081/admin-api
```

## 报告位置

每次执行后都会生成：

```text
E:\test\shop\ruoyi-vue-pro\shop-e2e\reports\yyyyMMdd-HHmmss\
```

报告目录内主要文件：

- `index.html`：中文总报告，可筛选全部、成功、失败，并展开查看步骤、预期结果、实际结果和失败原因。
- `summary.json`：中文报告的结构化汇总，方便后续做统计。
- `playwright-results.json`：Playwright 原始结果。
- `artifacts/`：失败截图、trace、console 记录等证据。

打开最新报告：

```powershell
cd E:\test\shop\ruoyi-vue-pro\shop-e2e
node .\open-latest-report.mjs
```

## 失败分析

先看 `index.html` 的失败筛选，再展开失败用例看失败原因。如果报告里有 `trace.zip`，使用：

```powershell
cd E:\test\shop\yudao-ui-admin-vue3
pnpm exec playwright show-trace E:\test\shop\ruoyi-vue-pro\shop-e2e\reports\yyyyMMdd-HHmmss\artifacts\...\trace.zip
```

当前用例只聚焦 Shop 模块，不测试租户新增、套餐等多租户管理功能；所有 Shop 业务场景默认在“测试”租户下执行，并按当前租户数据口径断言。只读巡检用例不创建业务数据；购物车、商品 CRUD 和仪表盘联动等业务链路用例会创建 E2E 专用数据，并在用例结束时取消测试订单、删除会员、商品和分类。报告附件中的 `cleanup-results.txt` 会记录清理结果。

## 用例目录

- `scripts/`：实际执行脚本目录。
- `tests/cases/`：按模块拆分的用例定义。
- `tests/specs/`：按模块拆分的 Playwright 测试脚本。
- `tests/shared/`：登录、敏感访问、证据收集等共享逻辑。
- `tests/用例清单/`：中文测试用例清单，给人阅读和评审；当前用 Markdown 表格维护，方便代码评审和版本对比。

新增模块用例时，优先只改对应模块的 case JSON 和 spec 文件；总脚本会自动读取全部模块。
