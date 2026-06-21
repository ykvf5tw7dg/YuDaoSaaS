# Shop Module Resources Agent 指南

## 适用范围

本文件覆盖 `ruoyi-vue-pro/yudao-module-shop/src/main/resources/db/shop/`。

## 目录职责

- `mysql/`：Shop 模块随应用打包的数据库脚本目录。当前 `V1.0.0__init_shop_schema.sql` 用于新环境首次创建 Shop 表、默认配置、默认积分规则、Shop 菜单和按钮权限；后续只有用户明确要求“后续开发需要数据库升级”时，才新增 `V1.1.0`、`V1.2.0` 等增量 SQL。

## 关键边界

- 本目录属于应用运行资源，会随 `yudao-module-shop` 打包。
- 只能放 Shop 启动时需要自动识别和执行的初始化/升级 SQL。
- 不要在本目录放本地测试清库脚本、手工修复脚本、临时 SQL 或任何带删除语义的测试工具。
- 当前 `V1.0.0__init_shop_schema.sql` 是首次安装脚本，只能包含 Shop 模块相关表、默认配置、默认积分规则、Shop 菜单和按钮权限；不得创建 MySQL database，不得创建或升级开源底座表。
- 本地测试清空并重建 Shop 数据时，使用 `ruoyi-vue-pro/sql/mysql/shop/reset-shop-database.ps1`。

## SQL 规则

- Shop 初始化和升级 SQL 只管理 Shop 模块内容，不管理开源底座表结构升级。
- 当前初版开发阶段，除非用户明确说“后续开发需要数据库升级”，否则继续维护 `mysql/V1.0.0__init_shop_schema.sql`，不要新增 `V1.1.0`、`V1.2.0` 等升级 SQL。
- 自动升级脚本不得清空、覆盖、重算或误改已有业务数据。
- 自动升级脚本禁止 `DROP TABLE`、`DROP DATABASE`、`TRUNCATE TABLE`、删除字段、无 WHERE 的 `DELETE`、无 WHERE 的 `UPDATE`。
