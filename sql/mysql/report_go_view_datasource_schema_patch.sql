-- GoView 数据源结构同步补丁
-- 原 options/dsl 为 TEXT，整库字段元数据 JSON 容易超过 64KB，导致 sync-schema 更新失败。

ALTER TABLE report_go_view_datasource
  MODIFY COLUMN options LONGTEXT NULL COMMENT '数据库结构可视化配置（JSON）',
  MODIFY COLUMN dsl LONGTEXT NULL COMMENT '数据库 DSL 配置（JSON）';
