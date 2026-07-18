-- GoView 资源来源与 S3 迁移字段升级
-- 执行一次即可；过程会检查字段和索引，可重复执行。

DELIMITER //

DROP PROCEDURE IF EXISTS patch_report_go_view_assets_source //
CREATE PROCEDURE patch_report_go_view_assets_source()
BEGIN
  IF NOT EXISTS (
    SELECT 1 FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_assets' AND COLUMN_NAME = 'assets_category'
  ) THEN
    ALTER TABLE report_go_view_assets ADD COLUMN assets_category VARCHAR(100) NULL COMMENT '资源二级分类' AFTER assets_module;
  END IF;

  IF NOT EXISTS (
    SELECT 1 FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_assets' AND COLUMN_NAME = 'thumbnail_url'
  ) THEN
    ALTER TABLE report_go_view_assets ADD COLUMN thumbnail_url VARCHAR(1000) NULL COMMENT '缩略图 URL' AFTER assets_category;
  END IF;

  IF NOT EXISTS (
    SELECT 1 FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_assets' AND COLUMN_NAME = 'source_url'
  ) THEN
    ALTER TABLE report_go_view_assets ADD COLUMN source_url VARCHAR(1000) NULL COMMENT '原始来源 URL' AFTER thumbnail_url;
  END IF;

  IF NOT EXISTS (
    SELECT 1 FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_assets' AND COLUMN_NAME = 'source_key'
  ) THEN
    ALTER TABLE report_go_view_assets ADD COLUMN source_key VARCHAR(160) NULL COMMENT '来源侧稳定标识' AFTER source_url;
  END IF;

  IF NOT EXISTS (
    SELECT 1 FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_assets' AND COLUMN_NAME = 'storage_key'
  ) THEN
    ALTER TABLE report_go_view_assets ADD COLUMN storage_key VARCHAR(500) NULL COMMENT 'S3 对象存储键' AFTER source_key;
  END IF;

  IF NOT EXISTS (
    SELECT 1 FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_assets' AND COLUMN_NAME = 'source_provider'
  ) THEN
    ALTER TABLE report_go_view_assets ADD COLUMN source_provider VARCHAR(50) NULL COMMENT '来源提供方' AFTER storage_key;
  END IF;

  IF NOT EXISTS (
    SELECT 1 FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_assets' AND COLUMN_NAME = 'component_config'
  ) THEN
    ALTER TABLE report_go_view_assets ADD COLUMN component_config LONGTEXT NULL COMMENT '模块/组合资源组件配置（JSON）' AFTER source_provider;
  END IF;

  IF NOT EXISTS (
    SELECT 1 FROM information_schema.STATISTICS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_assets' AND INDEX_NAME = 'uk_goview_assets_source'
  ) THEN
    CREATE UNIQUE INDEX uk_goview_assets_source
      ON report_go_view_assets (tenant_id, workspace_id, source_provider, source_key, deleted);
  END IF;

  IF NOT EXISTS (
    SELECT 1 FROM information_schema.STATISTICS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_assets' AND INDEX_NAME = 'idx_goview_assets_library'
  ) THEN
    CREATE INDEX idx_goview_assets_library
      ON report_go_view_assets (tenant_id, workspace_id, assets_module, assets_category, deleted, sort);
  END IF;
END //

DELIMITER ;

CALL patch_report_go_view_assets_source();
DROP PROCEDURE IF EXISTS patch_report_go_view_assets_source;
