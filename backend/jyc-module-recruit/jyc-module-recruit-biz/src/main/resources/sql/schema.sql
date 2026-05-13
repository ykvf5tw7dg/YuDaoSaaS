-- 招聘系统数据库表结构
-- 注意：使用 UTF8MB4 字符集，支持表情符号

-- 删除已存在的表（如果存在）
DROP TABLE IF EXISTS `recruit_user`;
DROP TABLE IF EXISTS `recruit_message`;

-- 1. 求职者表
CREATE TABLE `recruit_user` (
    `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` varchar(50) DEFAULT NULL COMMENT '用户名',
    `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
    `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
    `avatar` varchar(500) DEFAULT NULL COMMENT '头像',
    `status` tinyint(4) NOT NULL DEFAULT '1' COMMENT '状态：1正常，0禁用',
    `creator` varchar(64) NOT NULL DEFAULT '' COMMENT '创建人',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` varchar(64) DEFAULT '' COMMENT '更新人',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint(4) NOT NULL DEFAULT '0' COMMENT '删除标记：0未删除，1已删除',
    `tenant_id` int(11) NOT NULL DEFAULT '0' COMMENT '租户ID',
    PRIMARY KEY (`id`),
    KEY `idx_username` (`username`),
    KEY `idx_phone` (`phone`),
    KEY `idx_email` (`email`),
    KEY `idx_status` (`status`),
    KEY `idx_create_time` (`create_time`),
    KEY `idx_tenant_id` (`tenant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='求职者表';

-- 2. 系统消息表
CREATE TABLE `recruit_message` (
    `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` int(11) NOT NULL COMMENT '用户ID',
    `title` varchar(200) NOT NULL COMMENT '消息标题',
    `content` text NOT NULL COMMENT '消息内容',
    `message_type` varchar(20) NOT NULL DEFAULT 'SYSTEM' COMMENT '消息类型：SYSTEM, APPLICATION, INTERVIEW, REMINDER, ADMIN',
    `status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '状态：0未读，1已读',
    `related_id` int(11) DEFAULT NULL COMMENT '关联的业务ID（如投递ID）',
    `read_time` datetime DEFAULT NULL COMMENT '阅读时间',
    `creator` varchar(64) NOT NULL DEFAULT '' COMMENT '创建人',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` varchar(64) DEFAULT '' COMMENT '更新人',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint(4) NOT NULL DEFAULT '0' COMMENT '删除标记：0未删除，1已删除',
    `tenant_id` int(11) NOT NULL DEFAULT '0' COMMENT '租户ID',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_message_type` (`message_type`),
    KEY `idx_status` (`status`),
    KEY `idx_create_time` (`create_time`),
    KEY `idx_tenant_id` (`tenant_id`),
    CONSTRAINT `fk_message_user` FOREIGN KEY (`user_id`) REFERENCES `recruit_user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统消息表';

-- 3. 插入测试数据
INSERT INTO `recruit_user` (`id`, `username`, `phone`, `email`, `avatar`, `status`, `creator`, `updater`, `tenant_id`) VALUES
(1, '张三', '13800138000', 'zhangsan@example.com', '/avatars/default.png', 1, 'admin', 'admin', 1),
(2, '李四', '13800138001', 'lisi@example.com', '/avatars/default.png', 1, 'admin', 'admin', 1),
(3, '王五', '13800138002', 'wangwu@example.com', '/avatars/default.png', 0, 'admin', 'admin', 1),
(4, '赵六', '13800138003', 'zhaoliu@example.com', '/avatars/default.png', 1, 'admin', 'admin', 1);

INSERT INTO `recruit_message` (`id`, `user_id`, `title`, `content`, `message_type`, `status`, `related_id`, `creator`, `tenant_id`) VALUES
(1, 1, '面试通知', '请于明天上午10点参加面试', 'INTERVIEW', 0, NULL, 'admin', 1),
(2, 2, '投递反馈', '您的简历已通过初筛', 'APPLICATION', 0, 1001, 'admin', 1),
(3, 3, '系统通知', '您的账号已被禁用', 'SYSTEM', 1, NULL, 'admin', 1);

-- 4. 英文简历表
-- 通过 resume_id 一对一关联中文简历表 recruit_resume
CREATE TABLE `recruit_resume_en` (
    `id` int NOT NULL AUTO_INCREMENT,
    `resume_id` int NOT NULL COMMENT '关联的中文简历ID',
    `name` varchar(255) DEFAULT NULL COMMENT '姓名（保留原文）',
    `gender` varchar(10) DEFAULT NULL,
    `birth_date` date DEFAULT NULL,
    `applied_position` varchar(255) DEFAULT NULL,
    `graduate_school` varchar(255) DEFAULT NULL,
    `graduation_date` date DEFAULT NULL,
    `education_level` varchar(50) DEFAULT NULL,
    `major` varchar(255) DEFAULT NULL,
    `phone` varchar(50) DEFAULT NULL,
    `email` varchar(255) DEFAULT NULL,
    `work_experience` text COMMENT '工作经历（英文，JSON字符串）',
    `education` text COMMENT '教育背景（英文，JSON字符串）',
    `project_experience` text COMMENT '项目经历（英文，JSON字符串）',
    `research_achievements` text COMMENT '科研成果（英文，JSON字符串）',
    `certifications` text COMMENT '荣誉与奖励（英文，JSON字符串）',
    `skills` text COMMENT '专业技能（英文，JSON字符串）',
    `creator` varchar(64) DEFAULT NULL,
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
    `updater` varchar(64) DEFAULT NULL,
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` int DEFAULT 0,
    `tenant_id` int DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_resume_id` (`resume_id`,`deleted`),
    KEY `idx_resume_id` (`resume_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='英文简历表';

-- 5. 简历LLM标准化分析结果表
-- 存储简历的核心能力和经验分析，用于后续向量化和岗位匹配
CREATE TABLE `recruit_resume_llm_standardize` (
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

-- 6. 匹配维度配置表
CREATE TABLE `recruit_matching_config` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `config_name` VARCHAR(128) NOT NULL DEFAULT '默认配置' COMMENT '配置名称',
    `entity_type` VARCHAR(32) NOT NULL COMMENT '实体类型: resume|position',
    `section` VARCHAR(64) NOT NULL COMMENT '标准化section',
    `field_key` VARCHAR(64) NOT NULL COMMENT '标准化field',
    `field_label` VARCHAR(64) COMMENT '前端显示名称',
    `prompt_template` TEXT COMMENT 'LLM标准化prompt模板(预留)',
    `enabled_standardize` INT DEFAULT 1 COMMENT '启用标准化',
    `enabled_match` INT DEFAULT 1 COMMENT '启用匹配',
    `weight` DOUBLE DEFAULT 0.1 COMMENT '匹配权重',
    `match_mapping_json` TEXT COMMENT '匹配映射JSON',
    `sort_order` INT DEFAULT 0 COMMENT '排序',
    `is_default` INT DEFAULT 0 COMMENT '系统默认',
    `creator` VARCHAR(64) DEFAULT 'system',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updater` VARCHAR(64),
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` INT DEFAULT 0,
    `tenant_id` BIGINT DEFAULT 1,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='匹配维度配置表';

-- 7. 匹配校准表
CREATE TABLE `recruit_match_calibration` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `resume_id` BIGINT NOT NULL COMMENT '简历ID',
    `job_id` BIGINT NOT NULL COMMENT '岗位ID',
    `direction` VARCHAR(16) DEFAULT 'resume_to_job' COMMENT '方向',
    `match_score` DOUBLE COMMENT '算法原始匹配分',
    `calibrated_score` DOUBLE COMMENT 'HR校准分数',
    `calibrator` VARCHAR(64) COMMENT '校准人',
    `calibrate_reason` TEXT COMMENT '校准原因',
    `is_cross_industry` INT DEFAULT 0 COMMENT '跨行业标志',
    `cross_industry_note` TEXT COMMENT '跨行业说明',
    `creator` VARCHAR(64) DEFAULT 'system',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updater` VARCHAR(64),
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `deleted` INT DEFAULT 0,
    `tenant_id` BIGINT DEFAULT 1,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_resume_job_direction` (`resume_id`, `job_id`, `direction`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='匹配校准记录';

-- 8. 插入默认匹配维度配置（幂等：INSERT IGNORE 跳过已存在记录）
INSERT IGNORE `recruit_matching_config` (`config_name`, `entity_type`, `section`, `field_key`, `field_label`, `enabled_standardize`, `enabled_match`, `weight`, `sort_order`, `is_default`, `match_mapping_json`, `tenant_id`, `creator`) VALUES
('默认配置', 'position', '技能要求', '核心技能', '核心技能', 1, 1, 0.30, 1, 1, '[{"resume_section":"能力评估","resume_field":"核心技能"},{"resume_section":"能力评估","resume_field":"技术栈"}]', 1, 'system'),
('默认配置', 'position', '技能要求', '技术栈', '技术栈', 1, 1, 0.20, 2, 1, '[{"resume_section":"能力评估","resume_field":"技术栈"},{"resume_section":"能力评估","resume_field":"核心技能"}]', 1, 'system'),
('默认配置', 'position', '经验要求', '行业背景', '行业背景', 1, 1, 0.15, 3, 1, '[{"resume_section":"经验分析","resume_field":"行业背景"},{"resume_section":"经验分析","resume_field":"职能经历"}]', 1, 'system'),
('默认配置', 'position', '经验要求', '工作年限', '工作年限', 1, 1, 0.10, 4, 1, '[{"resume_section":"基本信息摘要","resume_field":"工作年限"}]', 1, 'system'),
('默认配置', 'position', '教育要求', '学历要求', '学历要求', 1, 1, 0.15, 5, 1, '[{"resume_section":"教育背景","resume_field":"最高学历"},{"resume_section":"基本信息摘要","resume_field":"学历"}]', 1, 'system'),
('默认配置', 'position', '软性要求', '软技能', '软技能', 1, 1, 0.10, 6, 1, '[{"resume_section":"能力评估","resume_field":"软技能"}]', 1, 'system');

