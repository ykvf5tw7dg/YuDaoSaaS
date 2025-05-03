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
  `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='岗位描述 JD 表';

CREATE TABLE `pelegant_resume` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `name` VARCHAR(50) NOT NULL COMMENT '姓名',
  `gender` TINYINT DEFAULT 0 COMMENT '性别(0未知 1男 2女)',
  `birthday` DATE DEFAULT NULL COMMENT '出生日期',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `education` VARCHAR(50) DEFAULT NULL COMMENT '最高学历',
  `work_years` INT DEFAULT 0 COMMENT '工作年限',
  `current_salary` VARCHAR(50) DEFAULT NULL COMMENT '当前薪资',
  `expected_salary` VARCHAR(50) DEFAULT NULL COMMENT '期望薪资',
  `skills` TEXT COMMENT '技能特长',
  `self_evaluation` TEXT COMMENT '自我评价',
  `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`),
  INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='个人简历表';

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
  `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`),
  INDEX `idx_resume_id` (`resume_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='简历教育经历表';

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
  `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`),
  INDEX `idx_resume_id` (`resume_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='简历工作经历表';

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
  `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公司信息表';

DROP TABLE IF EXISTS `pelegant_job_seeker`;
CREATE TABLE `pelegant_job_seeker`(
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `resume_id` BIGINT DEFAULT NULL COMMENT '简历ID',
  `saved_jobs` VARCHAR(200) DEFAULT '' COMMENT '保存的职位ID列表',
  `applied_jobs` VARCHAR(200) DEFAULT '' COMMENT '申请的职位ID列表',
  `creator` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` BIT(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` BIGINT NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`user_id`)
)