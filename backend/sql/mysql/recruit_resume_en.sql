-- =============================================
-- 招聘模块 - 英文简历表
-- 创建时间：2026-04-26
-- =============================================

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
