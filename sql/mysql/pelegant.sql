-- pelegent模块表结构

-- 招聘岗位表
CREATE TABLE `pelegant_job_description` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `company_id` BIGINT NOT NULL COMMENT '公司ID',
    `job_title` VARCHAR(100) NOT NULL COMMENT '职位名称',
    `location` VARCHAR(100) DEFAULT NULL COMMENT '工作地点',
    `summary` TEXT COMMENT '职位简介',
    `responsibilities` TEXT COMMENT '岗位职责（JSON数组）',
    `requirements` TEXT COMMENT '任职要求（JSON数组）',
    `preferred_qualifications` TEXT COMMENT '加分项（JSON数组）',
    `compensation` VARCHAR(255) DEFAULT NULL COMMENT '薪资说明',
    `employment_type` VARCHAR(50) DEFAULT NULL COMMENT '职位类型，如全职、实习等',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '岗位描述 JD 表';

DROP TABLE  `pelegant_resume`;
CREATE TABLE `pelegant_resume` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '简历ID',
    `job_seeker_id` bigint NOT NULL COMMENT '求职者ID',
    `personal_info` json DEFAULT NULL COMMENT '个人信息(JSON格式)',
    `work_experience` json DEFAULT NULL COMMENT '工作经历(JSON数组)',
    `education` json DEFAULT NULL COMMENT '教育背景(JSON数组)',
    `certifications` json DEFAULT NULL COMMENT '证书(JSON数组)',
    `skills` json DEFAULT NULL COMMENT '技能(JSON数组)',
    `file_path` varchar(255) DEFAULT NULL COMMENT '简历文件路径',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`),
    INDEX `idx_job_seeker_id` (`job_seeker_id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '个人简历表';

CREATE TABLE `pelegant_resume_education` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `resume_id` BIGINT NOT NULL COMMENT '简历ID',
    `school` VARCHAR(100) NOT NULL COMMENT '学校名称',
    `major` VARCHAR(100) DEFAULT NULL COMMENT '专业',
    `degree` VARCHAR(50) DEFAULT NULL COMMENT '学历',
    `start_date` DATE NOT NULL COMMENT '开始日期',
    `end_date` DATE DEFAULT NULL COMMENT '结束日期',
    `description` TEXT COMMENT '描述',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`),
    INDEX `idx_resume_id` (`resume_id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '简历教育经历表';

CREATE TABLE `pelegant_resume_experience` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `resume_id` BIGINT NOT NULL COMMENT '简历ID',
    `company` VARCHAR(100) NOT NULL COMMENT '公司名称',
    `position` VARCHAR(100) NOT NULL COMMENT '职位',
    `start_date` DATE NOT NULL COMMENT '开始日期',
    `end_date` DATE DEFAULT NULL COMMENT '结束日期',
    `description` TEXT COMMENT '工作描述',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`),
    INDEX `idx_resume_id` (`resume_id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '简历工作经历表';

CREATE TABLE `pelegant_company` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(200) NOT NULL COMMENT '公司名称',
    `short_name` VARCHAR(100) DEFAULT NULL COMMENT '公司简称',
    `logo` VARCHAR(500) DEFAULT NULL COMMENT '公司 logo 链接',
    `website` VARCHAR(255) DEFAULT NULL COMMENT '公司官网',
    `scale` VARCHAR(50) DEFAULT NULL COMMENT '公司规模',
    `industry` VARCHAR(100) DEFAULT NULL COMMENT '行业',
    `country` VARCHAR(100) DEFAULT NULL COMMENT '国家',
    `province` VARCHAR(100) DEFAULT NULL COMMENT '省份',
    `city` VARCHAR(100) DEFAULT NULL COMMENT '城市',
    `district` VARCHAR(100) DEFAULT NULL COMMENT '区县',
    `address` VARCHAR(200) DEFAULT NULL COMMENT '详细地址',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `description` TEXT COMMENT '公司简介',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '公司信息表';

DROP TABLE IF EXISTS `pelegant_job_seeker`;

CREATE TABLE `pelegant_job_seeker` (
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '编号',
    `nickname` varchar(30) NOT NULL DEFAULT '' COMMENT '用户昵称',
    `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '用户邮箱',
    `name` varchar(30) NULL COMMENT '真实名字',
    `sex` tinyint null comment '性别',
    `birthday` datetime null comment '出生日期',
    `avatar` varchar(255) NOT NULL DEFAULT '' COMMENT '头像',
    `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态',
    `mobile` varchar(11) NOT NULL COMMENT '手机号',
    `password` varchar(100) NOT NULL DEFAULT '' COMMENT '密码',
    `password_update_time` datetime DEFAULT NULL COMMENT '密码更新时间',
    `resume_id` BIGINT DEFAULT NULL COMMENT '简历ID',
    `saved_jobs` VARCHAR(200) DEFAULT '' COMMENT '保存的职位ID列表',
    `applied_jobs` VARCHAR(200) DEFAULT '' COMMENT '申请的职位ID列表',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`)
)
