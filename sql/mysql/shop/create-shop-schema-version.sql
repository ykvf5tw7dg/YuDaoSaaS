SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS shop_schema_version (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '版本记录编号',
  version varchar(50) NOT NULL COMMENT '数据库版本号',
  script_name varchar(200) NOT NULL COMMENT 'SQL脚本名称',
  checksum varchar(64) NOT NULL COMMENT 'SQL脚本校验和',
  status tinyint NOT NULL COMMENT '执行状态：10执行中 20成功 30失败',
  executed_time datetime NOT NULL COMMENT '执行时间',
  execution_millis bigint DEFAULT NULL COMMENT '执行耗时，毫秒',
  error_message varchar(2000) DEFAULT NULL COMMENT '失败原因',
  creator varchar(64) DEFAULT NULL COMMENT '创建者',
  create_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updater varchar(64) DEFAULT NULL COMMENT '更新者',
  update_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  deleted bit NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (id),
  UNIQUE KEY uk_version (version),
  UNIQUE KEY uk_script_name (script_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Shop数据库版本表';
