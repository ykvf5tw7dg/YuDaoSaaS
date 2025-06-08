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
    `min_education` VARCHAR(50) DEFAULT NULL COMMENT '最低学历要求',
    `required_major` VARCHAR(100) DEFAULT NULL COMMENT '专业要求',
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
);

CREATE TABLE `pelegant_qa_record` (
    `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `question` text NOT NULL COMMENT '用户问题',
    `context` text COMMENT '向量库匹配的上下文',
    `answer` text COMMENT '大模型返回的答案',
    `user_id` int(11) DEFAULT NULL COMMENT '用户ID',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` varchar(64) DEFAULT NULL COMMENT '更新人',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` int(11) DEFAULT '0' COMMENT '删除标记(0:未删除,1:已删除)',
    `tenant_id` int(11) DEFAULT NULL COMMENT '租户ID',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_tenant_id` (`tenant_id`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问答记录表';

-- 学生信息表
CREATE TABLE `pelegant_student` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `student_id` VARCHAR(50) NOT NULL COMMENT '学号',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `email` VARCHAR(100) NOT NULL COMMENT '邮箱',
    `major` VARCHAR(100) NOT NULL COMMENT '专业',
    `grade` VARCHAR(20) NOT NULL COMMENT '年级',
    `gender` VARCHAR(10) COMMENT '性别',
    `status` INTEGER COMMENT '状态: 1-active, 2-inactive, 3-graduated',
    `employment_status` VARCHAR(50) COMMENT '就业状态',
    `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
    `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
    PRIMARY KEY (`id`),
    UNIQUE KEY `idx_student_id` (`student_id`),
    KEY `idx_name` (`name`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '学生信息表';

-- 添加学生表新字段
ALTER TABLE `pelegant_student` 
ADD COLUMN `gender` VARCHAR(10) COMMENT '性别',
ADD COLUMN `status` INTEGER COMMENT '状态: 1-active, 2-inactive, 3-graduated',
ADD COLUMN `employment_status` VARCHAR(50) COMMENT '就业状态';
