-- 邮件配置表（如果不存在则创建）
-- 注意：此表可能已存在，请根据实际情况调整

CREATE TABLE IF NOT EXISTS `labor_mail_config` (
    `id` int auto_increment COMMENT '主键ID' PRIMARY KEY,
    `server` varchar(255) NOT NULL COMMENT '邮件服务器地址',
    `port` int DEFAULT NULL COMMENT '邮件服务器端口',
    `username` varchar(255) NOT NULL COMMENT '邮件服务器用户名',
    `password` varchar(255) NOT NULL COMMENT '邮件服务器密码',
    `from_address` varchar(255) NOT NULL COMMENT '发件人邮箱地址',
    `ssl_enabled` tinyint(1) DEFAULT 1 COMMENT '是否启用SSL (0: 否, 1: 是)',
    `is_default` tinyint(1) DEFAULT 0 COMMENT '是否为默认配置 (0: 否, 1: 是)',
    `creator` varchar(64) DEFAULT '' COMMENT '创建人',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` varchar(64) DEFAULT '' COMMENT '更新人',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` int DEFAULT 0 COMMENT '删除标志 (0: 未删除, 1: 已删除)',
    `tenant_id` int DEFAULT NULL COMMENT '租户ID'
) COMMENT '邮件服务器配置表';

-- 索引
CREATE INDEX IF NOT EXISTS `idx_create_time` ON `labor_mail_config` (`create_time`);
CREATE INDEX IF NOT EXISTS `idx_deleted` ON `labor_mail_config` (`deleted`);
CREATE INDEX IF NOT EXISTS `idx_is_default` ON `labor_mail_config` (`is_default`);
CREATE INDEX IF NOT EXISTS `idx_tenant_id` ON `labor_mail_config` (`tenant_id`);