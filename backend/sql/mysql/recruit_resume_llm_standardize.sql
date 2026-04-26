-- =============================================
-- 招聘模块 - 简历LLM标准化分析结果表
-- 创建时间：2026-04-26
-- =============================================

CREATE TABLE IF NOT EXISTS `recruit_resume_llm_standardize` (
    `id` int NOT NULL AUTO_INCREMENT,
    `resume_id` int NOT NULL COMMENT '关联的简历ID',
    `analysis_data` text NOT NULL COMMENT 'LLM分析结果JSON数据',
    `analysis_version` varchar(64) DEFAULT '1.0' NOT NULL COMMENT '分析版本',
    `analysis_timestamp` datetime NOT NULL COMMENT '分析时间',
    `creator` varchar(64) DEFAULT NULL COMMENT '创建人',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` varchar(64) DEFAULT NULL COMMENT '更新人',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` int DEFAULT 0 NOT NULL COMMENT '删除标记',
    `tenant_id` int DEFAULT NULL COMMENT '租户ID',
    PRIMARY KEY (`id`),
    KEY `idx_resume_id` (`resume_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='简历LLM标准化分析结果表';
