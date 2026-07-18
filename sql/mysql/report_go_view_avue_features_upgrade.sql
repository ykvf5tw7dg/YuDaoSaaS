-- GoView 对齐 Avue Data 功能增量升级脚本
-- 基线：/Users/gnomeshgh/Downloads/report_go_view.sql
-- 特点：不删除现有业务表和数据；可重复执行。
-- 当前批次：数据集扩展、数据填报、数据工作流运行记录。

CREATE TABLE IF NOT EXISTS `report_go_view_fill` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `workspace_id` bigint NOT NULL DEFAULT '0' COMMENT '工作空间编号',
  `category_id` bigint DEFAULT NULL COMMENT '分类编号',
  `name` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '填报名称',
  `options` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '动态表单/表格配置 JSON',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态：0-停用 1-启用',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `remark` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT '0' COMMENT '租户编号',
  PRIMARY KEY (`id`),
  KEY `idx_goview_fill_workspace` (`tenant_id`,`workspace_id`,`status`,`deleted`,`sort`),
  KEY `idx_goview_fill_category` (`tenant_id`,`category_id`,`deleted`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='GoView 数据填报定义表';

CREATE TABLE IF NOT EXISTS `report_go_view_fill_data` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `fill_id` bigint NOT NULL COMMENT '填报编号',
  `data_json` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '动态填报数据 JSON',
  `submitter_id` bigint DEFAULT NULL COMMENT '提交人编号',
  `submitter_name` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '提交人名称快照',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态：0-草稿 1-已提交',
  `version` int NOT NULL DEFAULT '1' COMMENT '数据版本',
  `remark` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT '0' COMMENT '租户编号',
  PRIMARY KEY (`id`),
  KEY `idx_goview_fill_data` (`tenant_id`,`fill_id`,`status`,`deleted`,`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='GoView 数据填报明细表';

CREATE TABLE IF NOT EXISTS `report_go_view_flow_execution` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `flow_id` bigint NOT NULL COMMENT '流程编号',
  `trigger_type` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'manual' COMMENT '触发方式',
  `input_data` longtext COLLATE utf8mb4_unicode_ci COMMENT '输入数据 JSON',
  `output_data` longtext COLLATE utf8mb4_unicode_ci COMMENT '输出数据 JSON',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态：0-运行中 1-成功 2-失败 3-取消',
  `current_node_id` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '当前节点编号',
  `error_message` text COLLATE utf8mb4_unicode_ci COMMENT '错误信息',
  `started_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '开始时间',
  `finished_at` datetime DEFAULT NULL COMMENT '结束时间',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT '0' COMMENT '租户编号',
  PRIMARY KEY (`id`),
  KEY `idx_goview_flow_execution` (`tenant_id`,`flow_id`,`status`,`deleted`,`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='GoView 数据工作流执行记录表';

CREATE TABLE IF NOT EXISTS `report_go_view_flow_node_log` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `execution_id` bigint NOT NULL COMMENT '执行记录编号',
  `node_id` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '节点编号',
  `node_type` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '节点类型',
  `node_name` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '节点名称',
  `input_data` longtext COLLATE utf8mb4_unicode_ci COMMENT '节点输入 JSON',
  `output_data` longtext COLLATE utf8mb4_unicode_ci COMMENT '节点输出 JSON',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态：0-运行中 1-成功 2-失败 3-跳过',
  `error_message` text COLLATE utf8mb4_unicode_ci COMMENT '错误信息',
  `started_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '开始时间',
  `finished_at` datetime DEFAULT NULL COMMENT '结束时间',
  `duration_ms` bigint DEFAULT NULL COMMENT '耗时毫秒',
  `creator` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT '0' COMMENT '租户编号',
  PRIMARY KEY (`id`),
  KEY `idx_goview_flow_node_log` (`tenant_id`,`execution_id`,`node_id`,`deleted`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='GoView 数据工作流节点日志表';

DELIMITER //
DROP PROCEDURE IF EXISTS patch_report_go_view_avue_features //
CREATE PROCEDURE patch_report_go_view_avue_features()
BEGIN
  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_record' AND COLUMN_NAME = 'workspace_id') THEN
    ALTER TABLE report_go_view_record ADD COLUMN workspace_id BIGINT NOT NULL DEFAULT 0 COMMENT '工作空间编号' AFTER id;
  END IF;
  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_record' AND COLUMN_NAME = 'category_id') THEN
    ALTER TABLE report_go_view_record ADD COLUMN category_id BIGINT NULL COMMENT '分类编号' AFTER workspace_id;
  END IF;
  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_record' AND COLUMN_NAME = 'datasource_id') THEN
    ALTER TABLE report_go_view_record ADD COLUMN datasource_id BIGINT NULL COMMENT '数据库数据源编号' AFTER data_type;
  END IF;
  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_record' AND COLUMN_NAME = 'source_config') THEN
    ALTER TABLE report_go_view_record ADD COLUMN source_config LONGTEXT NULL COMMENT '统一数据源配置 JSON' AFTER mqtt_config;
  END IF;
  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_record' AND COLUMN_NAME = 'status') THEN
    ALTER TABLE report_go_view_record ADD COLUMN status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用 1-启用' AFTER source_config;
  END IF;
  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_record' AND COLUMN_NAME = 'sort') THEN
    ALTER TABLE report_go_view_record ADD COLUMN sort INT NOT NULL DEFAULT 0 COMMENT '排序' AFTER status;
  END IF;
  ALTER TABLE report_go_view_record
    MODIFY COLUMN data_header LONGTEXT NULL COMMENT '请求头 JSON',
    MODIFY COLUMN data_data LONGTEXT NULL COMMENT 'SQL、静态数据或请求体',
    MODIFY COLUMN data_query LONGTEXT NULL COMMENT 'Query 参数或数据查询表达式',
    MODIFY COLUMN mqtt_config LONGTEXT NULL COMMENT 'MQTT 配置 JSON';
  IF NOT EXISTS (SELECT 1 FROM information_schema.STATISTICS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_record' AND INDEX_NAME = 'idx_goview_record_workspace') THEN
    CREATE INDEX idx_goview_record_workspace ON report_go_view_record (tenant_id, workspace_id, status, deleted, sort);
  END IF;

  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_flow' AND COLUMN_NAME = 'workspace_id') THEN
    ALTER TABLE report_go_view_flow ADD COLUMN workspace_id BIGINT NOT NULL DEFAULT 0 COMMENT '工作空间编号' AFTER id;
  END IF;
  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_flow' AND COLUMN_NAME = 'category_id') THEN
    ALTER TABLE report_go_view_flow ADD COLUMN category_id BIGINT NULL COMMENT '分类编号' AFTER workspace_id;
  END IF;
  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_flow' AND COLUMN_NAME = 'version') THEN
    ALTER TABLE report_go_view_flow ADD COLUMN version INT NOT NULL DEFAULT 1 COMMENT 'DSL 版本' AFTER status;
  END IF;
  IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_flow' AND COLUMN_NAME = 'sort') THEN
    ALTER TABLE report_go_view_flow ADD COLUMN sort INT NOT NULL DEFAULT 0 COMMENT '排序' AFTER version;
  END IF;
  IF NOT EXISTS (SELECT 1 FROM information_schema.STATISTICS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'report_go_view_flow' AND INDEX_NAME = 'idx_goview_flow_workspace') THEN
    CREATE INDEX idx_goview_flow_workspace ON report_go_view_flow (tenant_id, workspace_id, status, deleted, sort);
  END IF;
END //
DELIMITER ;

CALL patch_report_go_view_avue_features();
DROP PROCEDURE IF EXISTS patch_report_go_view_avue_features;
