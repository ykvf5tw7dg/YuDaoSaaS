CREATE TABLE IF NOT EXISTS `sys_org_sync_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `mode` varchar(16) NOT NULL COMMENT '同步模式 increment/full',
  `code_check` varchar(255) NOT NULL DEFAULT '' COMMENT '编码校验结果',
  `created` int(11) NOT NULL DEFAULT 0 COMMENT '新增数量',
  `updated` int(11) NOT NULL DEFAULT 0 COMMENT '修改数量',
  `disabled` int(11) NOT NULL DEFAULT 0 COMMENT '失效数量',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  PRIMARY KEY (`id`),
  KEY `idx_create_time` (`create_time`),
  KEY `idx_tenant_id` (`tenant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='组织 HR 同步日志表';
