-- HRM 增量初始化脚本
-- 适用范围：HRM 业务模块及其复用的芋道 BPM 基础表。

SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS `hrm_employee` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '员工编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '员工姓名',
  `job_number` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工号',
  `user_id` bigint DEFAULT NULL COMMENT '系统用户编号',
  `mobile` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `country` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '国家地区',
  `nation` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '民族',
  `id_type` tinyint DEFAULT NULL COMMENT '证件类型：1 身份证，2 港澳通行证，3 台湾通行证，4 护照，5 其他',
  `id_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '证件号码',
  `sex` tinyint DEFAULT NULL COMMENT '性别，字典 system_user_sex',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `native_place` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '籍贯',
  `birthday` datetime DEFAULT NULL COMMENT '出生日期',
  `age` int DEFAULT NULL COMMENT '年龄',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '户籍地址',
  `highest_education` tinyint DEFAULT NULL COMMENT '最高学历',
  `dept_id` bigint DEFAULT NULL COMMENT '部门编号',
  `leader_employee_id` bigint DEFAULT NULL COMMENT '直属上级员工编号',
  `entry_status` tinyint DEFAULT NULL COMMENT '入职状态：1 在职，2 待入职，3 待离职，4 离职',
  `status` tinyint DEFAULT NULL COMMENT '员工状态：1 正式，2 试用，3 实习，4 兼职，5 劳务，6 顾问，7 返聘，8 外包',
  `type` tinyint DEFAULT NULL COMMENT '聘用形式：1 正式，2 非正式',
  `entry_time` datetime DEFAULT NULL COMMENT '入职时间',
  `probation` int DEFAULT NULL COMMENT '试用期，单位月；0 表示无试用期',
  `regular_time` datetime DEFAULT NULL COMMENT '转正时间',
  `leave_time` datetime DEFAULT NULL COMMENT '离职时间',
  `post_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '职位名称',
  `post_level` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '岗位职级',
  `work_city` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工作城市',
  `work_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工作地址',
  `work_detail_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工作详细地址',
  `channel_id` bigint DEFAULT NULL COMMENT '招聘渠道编号',
  `company_age_start_time` datetime DEFAULT NULL COMMENT '司龄开始时间',
  `company_age` int DEFAULT NULL COMMENT '司龄，单位年',
  `candidate_id` bigint DEFAULT NULL COMMENT '关联招聘候选人编号',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_job_number` (`job_number`) USING BTREE,
  KEY `idx_hrm_employee_user_id` (`user_id`) USING BTREE,
  KEY `idx_hrm_employee_mobile` (`mobile`) USING BTREE,
  KEY `idx_hrm_employee_dept_id` (`dept_id`) USING BTREE,
  KEY `idx_hrm_employee_candidate_id` (`candidate_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工档案表';

CREATE TABLE IF NOT EXISTS `hrm_employee_education_experience` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '教育经历编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `education` tinyint DEFAULT NULL COMMENT '学历',
  `graduate_school` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '毕业院校',
  `major` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '专业',
  `admission_time` datetime DEFAULT NULL COMMENT '入学时间',
  `graduation_time` datetime DEFAULT NULL COMMENT '毕业时间',
  `teaching_methods` tinyint DEFAULT NULL COMMENT '教学方式',
  `first_degree` bit(1) DEFAULT NULL COMMENT '是否第一学历',
  `sort` int DEFAULT NULL COMMENT '排序',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_education_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工教育经历表';

CREATE TABLE IF NOT EXISTS `hrm_employee_work_experience` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '工作经历编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `work_unit` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工作单位',
  `post_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '职务',
  `start_time` datetime DEFAULT NULL COMMENT '工作开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '工作结束时间',
  `reason` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '离职原因',
  `witness_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '证明人',
  `witness_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '证明人手机号',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工作备注',
  `sort` int DEFAULT NULL COMMENT '排序',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_work_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工工作经历表';

CREATE TABLE IF NOT EXISTS `hrm_employee_training_experience` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '培训经历编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `course` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '培训课程',
  `organization_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '培训机构名称',
  `start_time` datetime DEFAULT NULL COMMENT '培训开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '培训结束时间',
  `duration` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '培训时长',
  `result` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '培训成绩',
  `certificate_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '培训证书名称',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `sort` int DEFAULT NULL COMMENT '排序',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_training_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工培训经历表';

CREATE TABLE IF NOT EXISTS `hrm_employee_certificate` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '证书编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '证书名称',
  `level` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '证书级别',
  `no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '证书编号',
  `start_time` datetime DEFAULT NULL COMMENT '有效起始日期',
  `end_time` datetime DEFAULT NULL COMMENT '有效结束日期',
  `issuing_authority` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '发证机构',
  `issuing_time` datetime DEFAULT NULL COMMENT '发证日期',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `sort` int DEFAULT NULL COMMENT '排序',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_certificate_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工证书表';

CREATE TABLE IF NOT EXISTS `hrm_employee_contact` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '联系人编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系人名称',
  `relation` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '关系',
  `phone` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系人电话',
  `work_unit` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系人工作单位',
  `post_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系人职务',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系人地址',
  `sort` int DEFAULT NULL COMMENT '排序',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_contact_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工联系人表';

CREATE TABLE IF NOT EXISTS `hrm_employee_contract` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '合同编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `no` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '合同编号',
  `type` tinyint DEFAULT NULL COMMENT '合同类型',
  `start_time` datetime DEFAULT NULL COMMENT '合同开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '合同结束时间',
  `term` int DEFAULT NULL COMMENT '期限',
  `status` tinyint DEFAULT NULL COMMENT '合同状态',
  `sign_company` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '签约公司',
  `sign_time` datetime DEFAULT NULL COMMENT '合同签订日期',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `expire_remind` bit(1) DEFAULT NULL COMMENT '是否到期提醒',
  `sort` int DEFAULT NULL COMMENT '排序',
  `file_urls` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '附件地址数组',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_contract_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工合同表';

CREATE TABLE IF NOT EXISTS `hrm_employee_file` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '附件编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `type` tinyint NOT NULL COMMENT '附件类型',
  `url` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '附件地址',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_file_employee_id_type` (`employee_id`, `type`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工材料附件表';

CREATE TABLE IF NOT EXISTS `hrm_employee_change_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '异动记录编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `type` tinyint DEFAULT NULL COMMENT '变动类型',
  `reason` tinyint DEFAULT NULL COMMENT '异动原因',
  `old_dept_id` bigint DEFAULT NULL COMMENT '原部门编号',
  `new_dept_id` bigint DEFAULT NULL COMMENT '新部门编号',
  `old_post_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '原岗位名称',
  `new_post_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '新岗位名称',
  `old_post_level` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '原职级',
  `new_post_level` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '新职级',
  `old_work_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '原工作地点',
  `new_work_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '新工作地点',
  `old_leader_employee_id` bigint DEFAULT NULL COMMENT '原直属上级员工编号',
  `new_leader_employee_id` bigint DEFAULT NULL COMMENT '新直属上级员工编号',
  `probation` int DEFAULT NULL COMMENT '试用期',
  `effect_time` datetime DEFAULT NULL COMMENT '生效时间',
  `applied_time` datetime DEFAULT NULL COMMENT '实际生效时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_change_employee_id` (`employee_id`) USING BTREE,
  KEY `idx_hrm_employee_change_applied_effect_time` (`applied_time`, `effect_time`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工异动记录表';

CREATE TABLE IF NOT EXISTS `hrm_employee_quit_info` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '离职信息编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `plan_quit_time` datetime DEFAULT NULL COMMENT '计划离职时间',
  `apply_quit_time` datetime DEFAULT NULL COMMENT '申请离职日期',
  `salary_settlement_time` datetime DEFAULT NULL COMMENT '薪资结算日期',
  `type` tinyint DEFAULT NULL COMMENT '离职类型',
  `reason` tinyint DEFAULT NULL COMMENT '离职原因',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `old_employee_status` tinyint DEFAULT NULL COMMENT '离职前员工状态',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_quit_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工离职信息表';

CREATE TABLE IF NOT EXISTS `hrm_attendance_leave` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '请假记录编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请假类型',
  `start_time` datetime DEFAULT NULL COMMENT '请假开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '请假结束时间',
  `day` decimal(10,2) DEFAULT NULL COMMENT '请假时长',
  `reason` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请假理由',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `approval_status` tinyint NOT NULL COMMENT '审批状态：1 审批中，2 通过，3 拒绝，4 取消',
  `process_instance_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'BPM 流程实例编号',
  `approval_time` datetime DEFAULT NULL COMMENT '审批完成时间',
  `approval_reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '审批或取消原因',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_attendance_leave_employee_id` (`employee_id`) USING BTREE,
  KEY `idx_hrm_attendance_leave_approval_status` (`approval_status`) USING BTREE,
  UNIQUE KEY `uk_hrm_attendance_leave_process_instance_id` (`process_instance_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 考勤请假记录表';

CREATE TABLE IF NOT EXISTS `hrm_config` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '配置编号',
  `type` tinyint NOT NULL COMMENT '配置类型：1 招聘淘汰原因，2 新建在职员工字段，3 新建待入职员工字段，4 员工档案字段',
  `value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '配置值',
  `sort` int DEFAULT NULL COMMENT '排序',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_config_type` (`type`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 通用业务配置表';


CREATE TABLE IF NOT EXISTS `hrm_employee_personal_note` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '备忘编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `content` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '备忘内容',
  `reminder_time` datetime NOT NULL COMMENT '提醒时间',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_personal_note_employee_time` (`employee_id`, `reminder_time`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工个人备忘表';

-- 菜单：HRM / 员工管理
DELETE FROM `system_menu` WHERE `id` BETWEEN 6800 AND 6809;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(6800, '人力资源', '', 1, 65, 0, '/hrm', 'ep:office-building', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6801, '员工管理', '', 1, 20, 6800, 'employee', 'ep:user-filled', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6802, '员工档案', 'hrm:employee:query', 2, 1, 6801, 'list', 'ep:user', 'hrm/employee/index', 'HrmEmployee', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6803, '员工查询', 'hrm:employee:query', 3, 1, 6802, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6804, '员工新增', 'hrm:employee:create', 3, 2, 6802, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6805, '员工修改', 'hrm:employee:update', 3, 3, 6802, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6806, '员工删除', 'hrm:employee:delete', 3, 4, 6802, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6807, '员工导入', 'hrm:employee:import', 3, 5, 6802, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6808, '员工导出', 'hrm:employee:export', 3, 6, 6802, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6809, '员工设置', 'hrm:employee:config:query', 2, 2, 6801, 'config', 'ep:setting', 'hrm/employee/config/index', 'HrmEmployeeConfig', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 菜单：HRM / 组织管理
DELETE FROM `system_menu` WHERE `id` BETWEEN 7140 AND 7141;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(7140, '组织管理', 'hrm:employee:query', 2, 8, 6800, 'dept', 'ep:share', 'hrm/dept/index', 'HrmDept', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7141, '组织员工查询', 'hrm:employee:query', 3, 1, 7140, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 已有员工档案权限的普通角色同步获得组织管理入口
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `employee_menu`.`role_id`, 7140, 'admin', NOW(), 'admin', NOW(), b'0',
                `employee_menu`.`tenant_id`
FROM `system_role_menu` `employee_menu`
WHERE `employee_menu`.`menu_id` = 6802
  AND `employee_menu`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `dept_menu`
                  WHERE `dept_menu`.`role_id` = `employee_menu`.`role_id`
                    AND `dept_menu`.`menu_id` = 7140
                    AND `dept_menu`.`tenant_id` = `employee_menu`.`tenant_id`
                    AND `dept_menu`.`deleted` = b'0');

INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `employee_menu`.`role_id`, 7141, 'admin', NOW(), 'admin', NOW(), b'0',
                `employee_menu`.`tenant_id`
FROM `system_role_menu` `employee_menu`
WHERE `employee_menu`.`menu_id` = 6802
  AND `employee_menu`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `dept_query`
                  WHERE `dept_query`.`role_id` = `employee_menu`.`role_id`
                    AND `dept_query`.`menu_id` = 7141
                    AND `dept_query`.`tenant_id` = `employee_menu`.`tenant_id`
                    AND `dept_query`.`deleted` = b'0');

-- 菜单：HRM 工作台
-- 兼容曾将团队工作台收拢到统一入口的版本：按团队查询权限恢复独立团队工作台菜单。
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT `role_menu`.`role_id`, 7072, 'admin', NOW(), 'admin', NOW(), b'0', `role_menu`.`tenant_id`
FROM `system_role_menu` `role_menu`
WHERE `role_menu`.`menu_id` = 7073 AND `role_menu`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `role_menu`.`role_id`
                    AND `existing`.`menu_id` = 7072
                    AND `existing`.`tenant_id` = `role_menu`.`tenant_id`
                    AND `existing`.`deleted` = b'0');

DELETE `workbench_menu`
FROM `system_role_menu` `workbench_menu`
INNER JOIN `system_role_menu` `team_query`
        ON `team_query`.`role_id` = `workbench_menu`.`role_id`
       AND `team_query`.`menu_id` = 7073
       AND `team_query`.`tenant_id` = `workbench_menu`.`tenant_id`
       AND `team_query`.`deleted` = b'0'
LEFT JOIN `system_role_menu` `home_query`
       ON `home_query`.`role_id` = `workbench_menu`.`role_id`
      AND `home_query`.`menu_id` = 7071
      AND `home_query`.`tenant_id` = `workbench_menu`.`tenant_id`
      AND `home_query`.`deleted` = b'0'
WHERE `workbench_menu`.`menu_id` = 7070
  AND `workbench_menu`.`deleted` = b'0'
  AND `home_query`.`role_id` IS NULL;

DELETE FROM `system_menu` WHERE `id` BETWEEN 7070 AND 7079;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(7070, 'HR 工作台', 'hrm:home:hr-query', 2, 5, 6800, 'home', 'ep:data-analysis', 'hrm/home/hr/index', 'HrmHrHome', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7071, 'HR 工作台查询', 'hrm:home:hr-query', 3, 1, 7070, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7072, '团队工作台', 'hrm:home:team-query', 2, 6, 6800, 'team-home', 'ep:user-filled', 'hrm/home/team/index', 'HrmTeamHome', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7073, '团队工作台查询', 'hrm:home:team-query', 3, 1, 7072, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');


-- 菜单：HRM 员工端工作台
DELETE FROM `system_menu` WHERE `id` BETWEEN 7100 AND 7109;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(7100, '个人工作台', 'hrm:portal:query', 2, 10, 7090, 'home', 'ep:calendar', 'hrm/portal/home/index', 'HrmPortalHome', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7101, '个人工作台查询', 'hrm:portal:query', 3, 1, 7100, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7102, '备忘新增', 'hrm:employee:personal-note:create', 3, 2, 7100, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7103, '备忘删除', 'hrm:employee:personal-note:delete', 3, 3, 7100, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 菜单：HRM / HRM 员工端
DELETE FROM `system_menu` WHERE `id` BETWEEN 7090 AND 7099;
DELETE FROM `system_menu` WHERE `id` BETWEEN 7120 AND 7121;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(7090, 'HRM 员工端', '', 1, 70, 6800, 'portal', 'ep:user', NULL, 'HrmPortal', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7091, '我的档案', 'hrm:portal:query', 2, 20, 7090, 'employee', 'ep:collection', 'hrm/portal/employee/index', 'HrmPortalEmployee', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7092, '我的社保', 'hrm:portal:query', 2, 30, 7090, 'insurance', 'ep:umbrella', 'hrm/portal/insurance/record/index', 'HrmPortalInsurance', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7093, '我的工资条', 'hrm:portal:query', 2, 40, 7090, 'salary/slip', 'ep:tickets', 'hrm/portal/salary/slip/index', 'HrmPortalSalarySlip', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7094, '考勤报表', 'hrm:portal:query', 2, 50, 7090, 'attendance/report', 'ep:calendar', 'hrm/portal/attendance/report/index', 'HrmPortalAttendanceReport', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7095, '绩效管理', '', 1, 60, 7090, 'performance', 'ep:histogram', NULL, 'HrmPortalPerformance', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7098, 'KPI 考核', 'hrm:portal:query', 2, 10, 7095, 'assessment', 'ep:data-analysis', 'hrm/portal/performance/assessment/index', 'HrmPortalPerformanceAssessment', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7121, '我的绩效档案', 'hrm:portal:query', 2, 20, 7095, 'history', 'ep:collection', 'hrm/portal/performance/assessment/history/index', 'HrmPortalPerformanceHistory', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7096, '员工档案修改', 'hrm:portal:employee:update', 3, 1, 7091, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7097, '员工请假申请', 'hrm:portal:attendance:leave', 3, 1, 7094, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7120, '我的流程查询', 'bpm:process-instance:query', 3, 3, 7094, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7099, '员工绩效操作', 'hrm:portal:performance:action', 3, 1, 7098, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 原绩效管理页面拆分为两个子菜单，已有绩效菜单角色同步获得两个入口
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT `role_menu`.`role_id`, 7098, 'admin', NOW(), 'admin', NOW(), b'0', `role_menu`.`tenant_id`
FROM `system_role_menu` `role_menu`
WHERE `role_menu`.`menu_id` = 7095
  AND `role_menu`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `role_menu`.`role_id`
                    AND `existing`.`menu_id` = 7098
                    AND `existing`.`tenant_id` = `role_menu`.`tenant_id`
                    AND `existing`.`deleted` = b'0');

INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT `role_menu`.`role_id`, 7121, 'admin', NOW(), 'admin', NOW(), b'0', `role_menu`.`tenant_id`
FROM `system_role_menu` `role_menu`
WHERE `role_menu`.`menu_id` = 7095
  AND `role_menu`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `role_menu`.`role_id`
                    AND `existing`.`menu_id` = 7121
                    AND `existing`.`tenant_id` = `role_menu`.`tenant_id`
                    AND `existing`.`deleted` = b'0');

INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT `role_menu`.`role_id`, 7097, 'admin', NOW(), 'admin', NOW(), b'0', `role_menu`.`tenant_id`
FROM `system_role_menu` `role_menu`
WHERE `role_menu`.`menu_id` = 7094
  AND `role_menu`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `role_menu`.`role_id`
                    AND `existing`.`menu_id` = 7097
                    AND `existing`.`tenant_id` = `role_menu`.`tenant_id`
                    AND `existing`.`deleted` = b'0');

-- 菜单：HRM / 员工管理 / 档案附属资料及设置权限
DELETE FROM `system_menu` WHERE `id` BETWEEN 7060 AND 7069;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(7065, '员工设置查询', 'hrm:employee:config:query', 3, 1, 6809, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7066, '员工设置修改', 'hrm:employee:config:update', 3, 2, 6809, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 清理旧版 HRM 通用业务配置菜单
-- 早期迁移版本曾临时复用 7080-7084 作为调薪模板；先迁移到独立编号，避免旧“业务配置”角色关系语义串用
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `role_menu`.`role_id`, `role_menu`.`menu_id` + 50, 'admin', NOW(), 'admin', NOW(), b'0',
                `role_menu`.`tenant_id`
FROM `system_role_menu` `role_menu`
WHERE `role_menu`.`menu_id` BETWEEN 7080 AND 7084
  AND `role_menu`.`deleted` = b'0'
  AND EXISTS (SELECT 1
              FROM `system_menu` `menu`
              WHERE `menu`.`id` = 7080
                AND `menu`.`component` = 'hrm/salary/change-template/index'
                AND `menu`.`deleted` = b'0')
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `role_menu`.`role_id`
                    AND `existing`.`menu_id` = `role_menu`.`menu_id` + 50
                    AND `existing`.`tenant_id` = `role_menu`.`tenant_id`
                    AND `existing`.`deleted` = b'0');
DELETE FROM `system_role_menu` WHERE `menu_id` BETWEEN 7080 AND 7089;
DELETE FROM `system_menu` WHERE `id` BETWEEN 7080 AND 7089;

-- 定时任务：HRM 业务生效
DELETE FROM `system_menu` WHERE `id` BETWEEN 7110 AND 7119;
DELETE FROM `infra_job` WHERE `id` BETWEEN 7110 AND 7112;

INSERT INTO `infra_job` (`id`, `name`, `status`, `handler_name`, `handler_param`, `cron_expression`, `retry_count`, `retry_interval`, `monitor_timeout`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(7110, 'HRM 员工异动生效', 1, 'hrmEmployeeChangeJob', '', '0 */5 * * * ?', 3, 60000, 1800000, 'admin', NOW(), 'admin', NOW(), b'0'),
(7111, 'HRM 薪资调整生效', 1, 'hrmSalaryChangeJob', '', '0 10 0 * * ?', 3, 60000, 1800000, 'admin', NOW(), 'admin', NOW(), b'0'),
(7112, 'HRM 绩效申诉超期处理', 2, 'hrmPerformanceAppealTimeoutJob', '', '0 */5 * * * ?', 3, 60000, 1800000, 'admin', NOW(), 'admin', NOW(), b'0');

INSERT INTO `hrm_config` (`id`, `type`, `value`, `sort`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`) VALUES
(1, 1, '沟通表达能力差', 1, 'admin', NOW(), 'admin', NOW(), b'0', 1),
(2, 1, '候选人放弃', 2, 'admin', NOW(), 'admin', NOW(), b'0', 1),
(3, 1, '薪资要求过高', 3, 'admin', NOW(), 'admin', NOW(), b'0', 1),
(4, 1, '稳定性较差', 4, 'admin', NOW(), 'admin', NOW(), b'0', 1),
(5, 1, '相关经验少', 5, 'admin', NOW(), 'admin', NOW(), b'0', 1)
ON DUPLICATE KEY UPDATE `type` = VALUES(`type`), `value` = VALUES(`value`), `sort` = VALUES(`sort`);

-- 字典：员工入职状态、员工状态、聘用形式、最高学历、证件类型；同时清理已废弃的生日历法字典
DELETE FROM `system_dict_data`
WHERE `dict_type` IN (
  'hrm_employee_entry_status', 'hrm_employee_status', 'hrm_employee_type', 'hrm_employee_education',
  'hrm_employee_id_type', 'hrm_employee_birthday_type'
);
DELETE FROM `system_dict_type`
WHERE `type` IN (
  'hrm_employee_entry_status', 'hrm_employee_status', 'hrm_employee_type', 'hrm_employee_education',
  'hrm_employee_id_type', 'hrm_employee_birthday_type'
);

INSERT INTO `system_dict_type` (`id`, `name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES
(1062000, 'HRM 员工入职状态', 'hrm_employee_entry_status', 0, '1 在职，2 待入职，3 待离职，4 离职', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062001, 'HRM 员工状态', 'hrm_employee_status', 0, 'Wukong 员工 status 字段', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062002, 'HRM 聘用形式', 'hrm_employee_type', 0, '1 正式，2 非正式', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062003, 'HRM 员工最高学历', 'hrm_employee_education', 0, 'Wukong 员工 highest_education 字段', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062004, 'HRM 员工证件类型', 'hrm_employee_id_type', 0, 'Wukong 员工 id_type 字段', 'admin', NOW(), 'admin', NOW(), b'0', NULL);

INSERT INTO `system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062000, 1, '在职', '1', 'hrm_employee_entry_status', 0, 'success', '', 'Wukong entry_status=1', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062001, 2, '待入职', '2', 'hrm_employee_entry_status', 0, 'primary', '', 'Wukong entry_status=2', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062002, 3, '待离职', '3', 'hrm_employee_entry_status', 0, 'warning', '', 'Wukong entry_status=3', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062003, 4, '离职', '4', 'hrm_employee_entry_status', 0, 'info', '', 'Wukong entry_status=4', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062010, 1, '正式', '1', 'hrm_employee_status', 0, 'success', '', 'Wukong status=1', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062011, 2, '试用', '2', 'hrm_employee_status', 0, 'primary', '', 'Wukong status=2', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062012, 3, '实习', '3', 'hrm_employee_status', 0, 'warning', '', 'Wukong status=3', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062013, 4, '兼职', '4', 'hrm_employee_status', 0, 'info', '', 'Wukong status=4', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062014, 5, '劳务', '5', 'hrm_employee_status', 0, 'info', '', 'Wukong status=5', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062015, 6, '顾问', '6', 'hrm_employee_status', 0, 'info', '', 'Wukong status=6', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062016, 7, '返聘', '7', 'hrm_employee_status', 0, 'warning', '', 'Wukong status=7', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062017, 8, '外包', '8', 'hrm_employee_status', 0, 'danger', '', 'Wukong status=8', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062020, 1, '正式', '1', 'hrm_employee_type', 0, 'success', '', 'Wukong employment_forms=1', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062021, 2, '非正式', '2', 'hrm_employee_type', 0, 'warning', '', 'Wukong employment_forms=2', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062610, 1, '小学', '1', 'hrm_employee_education', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062611, 2, '初中', '2', 'hrm_employee_education', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062612, 3, '中专', '3', 'hrm_employee_education', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062613, 4, '中职', '4', 'hrm_employee_education', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062614, 5, '技校', '5', 'hrm_employee_education', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062615, 6, '高中', '6', 'hrm_employee_education', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062616, 7, '大专', '7', 'hrm_employee_education', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062617, 8, '本科', '8', 'hrm_employee_education', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062618, 9, '硕士', '9', 'hrm_employee_education', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062619, 10, '博士', '10', 'hrm_employee_education', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062620, 11, '博士后', '11', 'hrm_employee_education', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062621, 12, '其他', '12', 'hrm_employee_education', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062630, 1, '身份证', '1', 'hrm_employee_id_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062631, 2, '港澳通行证', '2', 'hrm_employee_id_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062632, 3, '台湾通行证', '3', 'hrm_employee_id_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062633, 4, '护照', '4', 'hrm_employee_id_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062634, 5, '其他', '5', 'hrm_employee_id_type', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0');

-- 招聘管理：职位、候选人、面试、渠道、职位类型
CREATE TABLE IF NOT EXISTS `hrm_recruit_post_type` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '职位类型编号',
  `name` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '类型名称',
  `parent_id` bigint DEFAULT NULL COMMENT '父类型编号',
  `sort` int DEFAULT NULL COMMENT '排序',
  `status` tinyint DEFAULT NULL COMMENT '状态，参见 common_status',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_recruit_post_type_parent_id` (`parent_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 招聘职位类型表';

CREATE TABLE IF NOT EXISTS `hrm_recruit_channel` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '招聘渠道编号',
  `system_flag` bit(1) DEFAULT b'0' COMMENT '是否系统内置',
  `status` tinyint DEFAULT NULL COMMENT '状态，参见 common_status',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '渠道名称',
  `sort` int DEFAULT NULL COMMENT '排序',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_recruit_channel_status` (`status`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 招聘渠道表';

CREATE TABLE IF NOT EXISTS `hrm_recruit_post` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '招聘职位编号',
  `post_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '职位名称',
  `dept_id` bigint DEFAULT NULL COMMENT '部门编号',
  `job_nature` tinyint DEFAULT NULL COMMENT '工作性质：1 全职，2 实习，3 兼职',
  `area_id` int DEFAULT NULL COMMENT '工作城市地区编号',
  `recruit_num` int DEFAULT NULL COMMENT '招聘人数',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '招聘原因',
  `work_time` tinyint DEFAULT NULL COMMENT '工作经验：1 不限，2 一年以内，3 一至三年，4 三至五年，5 五至十年，6 十年以上',
  `education_require` tinyint DEFAULT NULL COMMENT '学历要求：1 不限，2 高中及以上，3 大专及以上，4 本科及以上，5 硕士及以上，6 博士',
  `min_salary` decimal(10,2) DEFAULT NULL COMMENT '最低薪资',
  `max_salary` decimal(10,2) DEFAULT NULL COMMENT '最高薪资',
  `salary_unit` tinyint DEFAULT NULL COMMENT '薪资单位：1 元/年，2 元/月',
  `min_age` int DEFAULT NULL COMMENT '最小年龄',
  `max_age` int DEFAULT NULL COMMENT '最大年龄',
  `latest_entry_time` datetime DEFAULT NULL COMMENT '最迟到岗时间',
  `owner_employee_id` bigint DEFAULT NULL COMMENT '负责人员工编号',
  `interview_employee_ids` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '面试官员工编号，逗号分隔',
  `description` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci COMMENT '职位描述',
  `emergency_level` tinyint DEFAULT NULL COMMENT '紧急程度：1 紧急，2 一般',
  `post_type_id` bigint DEFAULT NULL COMMENT '职位类型编号',
  `status` tinyint DEFAULT NULL COMMENT '职位状态：0 停止招聘，1 招聘中',
  `stop_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '停止原因',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_recruit_post_name` (`post_name`) USING BTREE,
  KEY `idx_hrm_recruit_post_dept_id` (`dept_id`) USING BTREE,
  KEY `idx_hrm_recruit_post_status` (`status`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 招聘职位表';

CREATE TABLE IF NOT EXISTS `hrm_recruit_candidate` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '候选人编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '候选人姓名',
  `mobile` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机',
  `sex` tinyint NOT NULL COMMENT '性别，字典 system_user_sex',
  `age` int DEFAULT NULL COMMENT '年龄',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `post_id` bigint NOT NULL COMMENT '应聘职位编号',
  `stage_number` int DEFAULT NULL COMMENT '面试轮次',
  `work_time` int DEFAULT NULL COMMENT '工作年限',
  `education` tinyint NOT NULL COMMENT '学历：1 小学，2 初中，3 高中，4 大专，5 本科，6 硕士，7 博士',
  `graduate_school` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '毕业院校',
  `latest_work_place` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '最近工作单位',
  `channel_id` bigint DEFAULT NULL COMMENT '招聘渠道编号',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `status` tinyint DEFAULT NULL COMMENT '候选人状态：1 新候选人，2 初选通过，3 安排面试，4 面试通过，5 已发 offer，6 待入职，7 已淘汰，8 已入职',
  `eliminate` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '淘汰原因',
  `status_update_time` datetime DEFAULT NULL COMMENT '状态更新时间',
  `entry_time` datetime DEFAULT NULL COMMENT '入职时间',
  `resume_urls` varchar(4000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '简历附件地址，逗号分隔',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_recruit_candidate_name` (`name`) USING BTREE,
  KEY `idx_hrm_recruit_candidate_mobile` (`mobile`) USING BTREE,
  KEY `idx_hrm_recruit_candidate_post_id` (`post_id`) USING BTREE,
  KEY `idx_hrm_recruit_candidate_status` (`status`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 招聘候选人表';

CREATE TABLE IF NOT EXISTS `hrm_recruit_interview` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '面试编号',
  `candidate_id` bigint NOT NULL COMMENT '候选人编号',
  `type` tinyint DEFAULT NULL COMMENT '面试方式：1 现场面试，2 电话面试，3 视频面试',
  `stage_number` int DEFAULT NULL COMMENT '面试轮次',
  `interview_employee_id` bigint DEFAULT NULL COMMENT '主面试官员工编号',
  `other_interview_employee_ids` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '其他面试官员工编号，逗号分隔',
  `interview_time` datetime DEFAULT NULL COMMENT '面试时间',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '面试地址',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `result` tinyint DEFAULT NULL COMMENT '面试结果：1 未完成，2 通过，3 未通过，4 取消',
  `evaluate` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '评价',
  `cancel_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '取消原因',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_recruit_interview_candidate_id` (`candidate_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 招聘面试表';

-- 招聘菜单
DELETE FROM `system_menu` WHERE `id` BETWEEN 6810 AND 6835;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(6810, '招聘管理', '', 1, 10, 6800, 'recruit', 'ep:suitcase', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6811, '招聘职位', 'hrm:recruit:post:query', 2, 20, 6810, 'post', 'ep:collection-tag', 'hrm/recruit/post/index', 'HrmRecruitPost', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6812, '职位查询', 'hrm:recruit:post:query', 3, 1, 6811, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6813, '职位新增', 'hrm:recruit:post:create', 3, 2, 6811, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6814, '职位修改', 'hrm:recruit:post:update', 3, 3, 6811, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6816, '候选人', 'hrm:recruit:candidate:query', 2, 10, 6810, 'candidate', 'ep:user', 'hrm/recruit/candidate/index', 'HrmRecruitCandidate', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6817, '候选人查询', 'hrm:recruit:candidate:query', 3, 1, 6816, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6818, '候选人新增', 'hrm:recruit:candidate:create', 3, 2, 6816, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6819, '候选人修改', 'hrm:recruit:candidate:update', 3, 3, 6816, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6820, '候选人删除', 'hrm:recruit:candidate:delete', 3, 4, 6816, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6830, '招聘设置', '', 1, 30, 6810, 'settings', 'ep:setting', NULL, 'HrmRecruitSettings', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6821, '招聘渠道', 'hrm:recruit:channel:query', 2, 10, 6830, 'channel', 'ep:connection', 'hrm/recruit/channel/index', 'HrmRecruitChannel', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6822, '渠道查询', 'hrm:recruit:channel:query', 3, 1, 6821, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6823, '渠道新增', 'hrm:recruit:channel:create', 3, 2, 6821, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6824, '渠道修改', 'hrm:recruit:channel:update', 3, 3, 6821, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6825, '渠道删除', 'hrm:recruit:channel:delete', 3, 4, 6821, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6831, '淘汰原因', 'hrm:recruit:config:query', 2, 20, 6830, 'eliminate-reason', 'ep:circle-close', 'hrm/recruit/setting/eliminate/index', 'HrmRecruitEliminateReason', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6832, '淘汰原因查询', 'hrm:recruit:config:query', 3, 1, 6831, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6833, '淘汰原因修改', 'hrm:recruit:config:update', 3, 2, 6831, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6826, '面试查询', 'hrm:recruit:interview:query', 3, 5, 6816, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6827, '面试新增', 'hrm:recruit:interview:create', 3, 6, 6816, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6828, '面试修改', 'hrm:recruit:interview:update', 3, 7, 6816, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6829, '面试删除', 'hrm:recruit:interview:delete', 3, 8, 6816, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 招聘字典
DELETE FROM `system_dict_data`
WHERE `dict_type` IN (
  'hrm_recruit_post_status',
  'hrm_recruit_job_nature',
  'hrm_recruit_work_time',
  'hrm_recruit_post_education',
  'hrm_recruit_salary_unit',
  'hrm_recruit_emergency_level',
  'hrm_recruit_candidate_status',
  'hrm_recruit_candidate_education',
  'hrm_recruit_interview_type',
  'hrm_recruit_interview_result'
);
DELETE FROM `system_dict_type`
WHERE `type` IN (
  'hrm_recruit_post_status',
  'hrm_recruit_job_nature',
  'hrm_recruit_work_time',
  'hrm_recruit_post_education',
  'hrm_recruit_salary_unit',
  'hrm_recruit_emergency_level',
  'hrm_recruit_candidate_status',
  'hrm_recruit_candidate_education',
  'hrm_recruit_interview_type',
  'hrm_recruit_interview_result'
);

INSERT INTO `system_dict_type` (`id`, `name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES
(1062030, 'HRM 招聘职位状态', 'hrm_recruit_post_status', 0, '0 停止招聘，1 招聘中', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062031, 'HRM 招聘工作性质', 'hrm_recruit_job_nature', 0, '1 全职，2 实习，3 兼职', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062032, 'HRM 招聘工作经验', 'hrm_recruit_work_time', 0, 'Wukong recruit work_time', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062033, 'HRM 招聘职位学历要求', 'hrm_recruit_post_education', 0, 'Wukong recruit education_require', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062034, 'HRM 招聘薪资单位', 'hrm_recruit_salary_unit', 0, '1 元/年，2 元/月', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062035, 'HRM 招聘紧急程度', 'hrm_recruit_emergency_level', 0, '1 紧急，2 一般', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062036, 'HRM 招聘候选人状态', 'hrm_recruit_candidate_status', 0, 'Wukong candidate status', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062037, 'HRM 招聘候选人学历', 'hrm_recruit_candidate_education', 0, 'Wukong candidate education', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062038, 'HRM 招聘面试方式', 'hrm_recruit_interview_type', 0, '1 现场，2 电话，3 视频', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062039, 'HRM 招聘面试结果', 'hrm_recruit_interview_result', 0, '1 未完成，2 通过，3 未通过，4 取消', 'admin', NOW(), 'admin', NOW(), b'0', NULL);

INSERT INTO `system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062031, 1, '招聘中', '1', 'hrm_recruit_post_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062030, 2, '停止招聘', '0', 'hrm_recruit_post_status', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062040, 1, '全职', '1', 'hrm_recruit_job_nature', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062041, 2, '实习', '2', 'hrm_recruit_job_nature', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062042, 3, '兼职', '3', 'hrm_recruit_job_nature', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062050, 1, '不限', '1', 'hrm_recruit_work_time', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062051, 2, '1 年以下', '2', 'hrm_recruit_work_time', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062052, 3, '1-3 年', '3', 'hrm_recruit_work_time', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062053, 4, '3-5 年', '4', 'hrm_recruit_work_time', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062054, 5, '5-10 年', '5', 'hrm_recruit_work_time', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062055, 6, '10 年以上', '6', 'hrm_recruit_work_time', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062060, 1, '不限', '1', 'hrm_recruit_post_education', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062061, 2, '高中及以上', '2', 'hrm_recruit_post_education', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062062, 3, '大专及以上', '3', 'hrm_recruit_post_education', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062063, 4, '本科及以上', '4', 'hrm_recruit_post_education', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062064, 5, '硕士及以上', '5', 'hrm_recruit_post_education', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062065, 6, '博士', '6', 'hrm_recruit_post_education', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062070, 1, '元/年', '1', 'hrm_recruit_salary_unit', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062071, 2, '元/月', '2', 'hrm_recruit_salary_unit', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062080, 1, '紧急', '1', 'hrm_recruit_emergency_level', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062081, 2, '一般', '2', 'hrm_recruit_emergency_level', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062090, 1, '新候选人', '1', 'hrm_recruit_candidate_status', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062091, 2, '初选通过', '2', 'hrm_recruit_candidate_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062092, 3, '安排面试', '3', 'hrm_recruit_candidate_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062093, 4, '面试通过', '4', 'hrm_recruit_candidate_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062094, 5, '已发 offer', '5', 'hrm_recruit_candidate_status', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062095, 6, '待入职', '6', 'hrm_recruit_candidate_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062096, 7, '已淘汰', '7', 'hrm_recruit_candidate_status', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062097, 8, '已入职', '8', 'hrm_recruit_candidate_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062100, 1, '小学', '1', 'hrm_recruit_candidate_education', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062101, 2, '初中', '2', 'hrm_recruit_candidate_education', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062102, 3, '高中', '3', 'hrm_recruit_candidate_education', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062103, 4, '大专', '4', 'hrm_recruit_candidate_education', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062104, 5, '本科', '5', 'hrm_recruit_candidate_education', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062105, 6, '硕士', '6', 'hrm_recruit_candidate_education', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062106, 7, '博士', '7', 'hrm_recruit_candidate_education', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062110, 1, '现场面试', '1', 'hrm_recruit_interview_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062111, 2, '电话面试', '2', 'hrm_recruit_interview_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062112, 3, '视频面试', '3', 'hrm_recruit_interview_type', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062120, 1, '面试未完成', '1', 'hrm_recruit_interview_result', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062121, 2, '面试通过', '2', 'hrm_recruit_interview_result', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062122, 3, '面试未通过', '3', 'hrm_recruit_interview_result', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062123, 4, '面试取消', '4', 'hrm_recruit_interview_result', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0');

INSERT INTO `system_notify_template` (`id`, `name`, `code`, `nickname`, `content`, `type`, `params`, `status`, `remark`,
                                      `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062130, '招聘面试安排通知', 'hrm_recruit_interview_arranged', 'HRM',
 '候选人【{candidateName}】的第 {stageNumber} 轮面试安排在 {interviewTime}，请及时处理。', 2,
 '["candidateName","stageNumber","interviewTime"]', 0, '通知已绑定后台账号的面试官',
 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `content` = VALUES(`content`), `params` = VALUES(`params`),
                        `status` = VALUES(`status`), `remark` = VALUES(`remark`), `deleted` = b'0';

INSERT INTO `system_notify_template` (`id`, `name`, `code`, `nickname`, `content`, `type`, `params`, `status`, `remark`,
                                      `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062131, '员工端开通通知', 'hrm_employee_opened', 'HRM',
 '您的 HRM 员工端已开通，可前往员工工作台查看和维护个人档案。', 2,
 '[]', 0, '创建员工档案后通知已绑定后台账号的员工',
 'admin', NOW(), 'admin', NOW(), b'0'),
(1062132, '填写员工档案通知', 'hrm_employee_archive_fill', 'HRM',
 '请及时完善员工【{employeeName}】的个人档案信息。', 2,
 '["employeeName"]', 0, '管理员邀请已绑定后台账号的员工填写档案',
 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `content` = VALUES(`content`), `params` = VALUES(`params`),
                        `status` = VALUES(`status`), `remark` = VALUES(`remark`), `deleted` = b'0';

INSERT INTO `hrm_recruit_channel` (`id`, `system_flag`, `status`, `name`, `sort`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`) VALUES
(1, b'1', 0, '前程无忧', 1, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(2, b'1', 0, '智联招聘', 2, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(3, b'1', 0, '拉勾网', 3, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(4, b'1', 0, '猎聘网', 4, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(5, b'1', 0, '中国人才热线', 5, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(6, b'1', 0, '58同城', 6, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(7, b'1', 0, '赶集网', 7, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(8, b'1', 0, 'BOSS直聘', 8, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(9, b'1', 0, '大街网', 9, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(10, b'1', 0, '中华英才网', 10, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(11, b'1', 0, '内部举荐', 11, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(12, b'1', 0, '员工推荐', 12, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(13, b'1', 0, '微信招聘', 13, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1),
(14, b'1', 0, '其他', 14, 'Wukong 默认招聘渠道', 'admin', NOW(), 'admin', NOW(), b'0', 1)
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `status` = VALUES(`status`), `sort` = VALUES(`sort`),
                        `tenant_id` = VALUES(`tenant_id`);

-- 将旧版 12 条简化职位类型引用迁移到 Wukong 完整职位树；按旧名称限制以保证脚本可重复执行
UPDATE `hrm_recruit_post` `post`
JOIN `hrm_recruit_post_type` `post_type` ON `post_type`.`id` = `post`.`post_type_id`
SET `post`.`post_type_id` = CASE
  WHEN `post_type`.`id` = 2 AND `post_type`.`name` = '技术' THEN 12
  WHEN `post_type`.`id` = 3 AND `post_type`.`name` = '后端开发' THEN 13
  WHEN `post_type`.`id` = 4 AND `post_type`.`name` = 'Java' THEN 15
  WHEN `post_type`.`id` = 5 AND `post_type`.`name` = '前端开发' THEN 98
  WHEN `post_type`.`id` = 6 AND `post_type`.`name` = '测试' THEN 48
  WHEN `post_type`.`id` = 7 AND `post_type`.`name` = '产品' THEN 153
  WHEN `post_type`.`id` = 8 AND `post_type`.`name` = '运营' THEN 230
  WHEN `post_type`.`id` = 9 AND `post_type`.`name` = '销售' THEN 388
  WHEN `post_type`.`id` = 10 AND `post_type`.`name` = '人力资源' THEN 343
  WHEN `post_type`.`id` = 11 AND `post_type`.`name` = '财务' THEN 365
  WHEN `post_type`.`id` = 12 AND `post_type`.`name` = '其他' THEN 1038
  ELSE `post`.`post_type_id`
END
WHERE (`post_type`.`id` = 2 AND `post_type`.`name` = '技术')
   OR (`post_type`.`id` = 3 AND `post_type`.`name` = '后端开发')
   OR (`post_type`.`id` = 4 AND `post_type`.`name` = 'Java')
   OR (`post_type`.`id` = 5 AND `post_type`.`name` = '前端开发')
   OR (`post_type`.`id` = 6 AND `post_type`.`name` = '测试')
   OR (`post_type`.`id` = 7 AND `post_type`.`name` = '产品')
   OR (`post_type`.`id` = 8 AND `post_type`.`name` = '运营')
   OR (`post_type`.`id` = 9 AND `post_type`.`name` = '销售')
   OR (`post_type`.`id` = 10 AND `post_type`.`name` = '人力资源')
   OR (`post_type`.`id` = 11 AND `post_type`.`name` = '财务')
   OR (`post_type`.`id` = 12 AND `post_type`.`name` = '其他');

INSERT INTO `hrm_recruit_post_type` (`id`, `name`, `parent_id`, `sort`, `status`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`) VALUES
(1, '高级管理', 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(2, '高级管理职位', 1, 2, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(3, '高级管理职位', 2, 3, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(4, '总裁/总经理/CEO', 2, 4, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(5, '副总裁/副总经理/VP', 2, 5, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(6, '分公司/代表处负责人', 2, 6, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(7, '区域负责人(辖多个分公司)', 2, 7, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(8, '总助/CEO助理/董事长助理', 2, 8, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(9, '合伙人', 2, 9, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(10, '联合创始人', 2, 10, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(11, '董事会秘书', 2, 11, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(12, '技术', 0, 12, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(13, '后端开发', 12, 13, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(14, '后端开发', 13, 14, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(15, 'Java', 13, 15, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(16, 'C++', 13, 16, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(17, 'PHP', 13, 17, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(18, '数据挖掘', 13, 18, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(19, 'C', 13, 19, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(20, 'C#', 13, 20, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(21, '.NET', 13, 21, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(22, 'Hadoop', 13, 22, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(23, 'Python', 13, 23, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(24, 'Delphi', 13, 24, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(25, 'VB', 13, 25, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(26, 'Perl', 13, 26, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(27, 'Ruby', 13, 27, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(28, 'Node.js', 13, 28, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(29, '搜索算法', 13, 29, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(30, 'Golang', 13, 30, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(31, '推荐算法', 13, 31, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(32, 'Erlang', 13, 32, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(33, '算法工程师', 13, 33, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(34, '语音/视频/图形开发', 13, 34, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(35, '数据采集', 13, 35, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(36, '移动开发', 12, 36, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(37, 'UE4', 36, 37, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(38, '移动开发', 36, 38, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(39, 'HTML5', 36, 39, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(40, 'Android', 36, 40, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(41, 'iOS', 36, 41, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(42, 'WP', 36, 42, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(43, '移动web前端', 36, 43, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(44, 'Flash开发', 36, 44, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(45, 'JavaScript', 36, 45, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(46, 'U3D', 36, 46, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(47, 'COCOS2DX', 36, 47, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(48, '测试', 12, 48, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(49, '测试工程师', 48, 49, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(50, '自动化测试', 48, 50, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(51, '功能测试', 48, 51, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(52, '性能测试', 48, 52, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(53, '测试开发', 48, 53, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(54, '移动端测试', 48, 54, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(55, '游戏测试', 48, 55, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(56, '硬件测试', 48, 56, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(57, '软件测试', 48, 57, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(58, '运维/技术支持', 12, 58, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(59, '运维工程师', 58, 59, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(60, '运维开发工程师', 58, 60, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(61, '网络工程师', 58, 61, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(62, '系统工程师', 58, 62, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(63, 'IT技术支持', 58, 63, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(64, '系统管理员', 58, 64, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(65, '网络安全', 58, 65, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(66, '系统安全', 58, 66, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(67, 'DBA', 58, 67, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(68, '数据', 12, 68, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(69, '数据', 68, 69, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(70, 'ETL工程师', 68, 70, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(71, '数据仓库', 68, 71, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(72, '数据开发', 68, 72, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(73, '数据挖掘', 68, 73, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(74, '数据分析师', 68, 74, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(75, '数据架构师', 68, 75, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(76, '算法研究员', 68, 76, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(77, '项目管理', 12, 77, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(78, '项目经理', 77, 78, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(79, '项目主管', 77, 79, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(80, '项目助理', 77, 80, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(81, '项目专员', 77, 81, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(82, '实施顾问', 77, 82, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(83, '实施工程师', 77, 83, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(84, '需求分析工程师', 77, 84, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(85, '硬件开发', 12, 85, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(86, '硬件', 85, 86, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(87, '嵌入式', 85, 87, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(88, '自动化', 85, 88, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(89, '单片机', 85, 89, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(90, '电路设计', 85, 90, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(91, '驱动开发', 85, 91, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(92, '系统集成', 85, 92, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(93, 'FPGA开发', 85, 93, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(94, 'DSP开发', 85, 94, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(95, 'ARM开发', 85, 95, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(96, 'PCB工艺', 85, 96, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(97, '射频工程师', 85, 97, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(98, '前端开发', 12, 98, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(99, '前端开发', 98, 99, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(100, 'web前端', 98, 100, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(101, 'JavaScript', 98, 101, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(102, 'Flash开发', 98, 102, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(103, 'HTML5', 98, 103, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(104, '通信', 12, 104, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(105, '通信技术工程师', 104, 105, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(106, '通信研发工程师', 104, 106, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(107, '数据通信工程师', 104, 107, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(108, '移动通信工程师', 104, 108, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(109, '电信网络工程师', 104, 109, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(110, '电信交换工程师', 104, 110, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(111, '有线传输工程师', 104, 111, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(112, '无线射频工程师', 104, 112, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(113, '通信电源工程师', 104, 113, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(114, '通信标准化工程师', 104, 114, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(115, '通信项目专员', 104, 115, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(116, '通信项目经理', 104, 116, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(117, '核心网工程师', 104, 117, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(118, '通信测试工程师', 104, 118, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(119, '通信设备工程师', 104, 119, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(120, '光通信工程师', 104, 120, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(121, '光传输工程师', 104, 121, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(122, '光网络工程师', 104, 122, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(123, '电子/半导体', 12, 123, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(124, '电子工程师', 123, 124, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(125, '电气工程师', 123, 125, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(126, 'FAE', 123, 126, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(127, '电气设计工程师', 123, 127, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(128, '高端技术职位', 12, 128, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(129, '高端技术职位', 128, 129, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(130, '技术经理', 128, 130, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(131, '技术总监', 128, 131, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(132, '测试经理', 128, 132, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(133, '架构师', 128, 133, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(134, 'CTO', 128, 134, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(135, '运维总监', 128, 135, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(136, '技术合伙人', 128, 136, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(137, '人工智能', 12, 137, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(138, '智能驾驶系统工程师', 137, 138, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(139, '反欺诈/风控算法', 137, 139, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(140, '人工智能', 137, 140, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(141, '自然语言处理', 137, 141, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(142, '机器学习', 137, 142, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(143, '深度学习', 137, 143, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(144, '语音识别', 137, 144, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(145, '图像识别', 137, 145, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(146, '算法研究员', 137, 146, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(147, '销售技术支持', 12, 147, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(148, '销售技术支持', 147, 148, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(149, '售前工程师', 147, 149, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(150, '售后工程师', 147, 150, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(151, '其他技术职位', 12, 151, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(152, '其他技术职位', 151, 152, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(153, '产品', 0, 153, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(154, '产品经理', 153, 154, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(155, '硬件产品经理', 154, 155, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(156, '产品经理', 154, 156, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(157, '网页产品经理', 154, 157, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(158, '移动产品经理', 154, 158, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(159, '产品助理', 154, 159, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(160, '数据产品经理', 154, 160, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(161, '电商产品经理', 154, 161, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(162, '游戏策划', 154, 162, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(163, '产品专员', 154, 163, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(164, '高端产品职位', 153, 164, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(165, '高端产品职位', 164, 165, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(166, '产品总监', 164, 166, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(167, '游戏制作人', 164, 167, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(168, '产品VP', 164, 168, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(169, '其他产品职位', 153, 169, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(170, '其他产品职位', 169, 170, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(171, '设计', 0, 171, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(172, '视觉设计', 171, 172, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(173, '漫画师', 172, 173, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(174, '人像修图师', 172, 174, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(175, '视觉设计', 172, 175, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(176, '视觉设计师', 172, 176, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(177, '网页设计师', 172, 177, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(178, 'Flash设计师', 172, 178, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(179, 'APP设计师', 172, 179, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(180, 'UI设计师', 172, 180, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(181, '平面设计师', 172, 181, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(182, '美术设计师（2D/3D）', 172, 182, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(183, '广告设计师', 172, 183, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(184, '多媒体设计师', 172, 184, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(185, '原画师', 172, 185, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(186, '游戏特效', 172, 186, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(187, '游戏界面设计师', 172, 187, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(188, '游戏场景', 172, 188, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(189, '游戏角色', 172, 189, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(190, '游戏动作', 172, 190, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(191, 'CAD设计/制图', 172, 191, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(192, '美工', 172, 192, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(193, '包装设计', 172, 193, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(194, '设计师助理', 172, 194, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(195, '动画设计师', 172, 195, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(196, '插画师', 172, 196, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(197, '交互设计', 171, 197, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(198, '交互设计师', 197, 198, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(199, '无线交互设计师', 197, 199, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(200, '网页交互设计师', 197, 200, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(201, '硬件交互设计师', 197, 201, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(202, '用户研究', 171, 202, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(203, '数据分析师', 202, 203, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(204, '用户研究员', 202, 204, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(205, '游戏数值策划', 202, 205, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(206, 'UX设计师', 202, 206, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(207, '用户研究经理', 202, 207, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(208, '用户研究总监', 202, 208, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(209, '高端设计职位', 171, 209, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(210, '高端设计职位', 209, 210, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(211, '设计经理/主管', 209, 211, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(212, '设计总监', 209, 212, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(213, '视觉设计经理', 209, 213, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(214, '视觉设计总监', 209, 214, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(215, '交互设计经理/主管', 209, 215, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(216, '交互设计总监', 209, 216, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(217, '非视觉设计', 171, 217, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(218, '展览/展示设计', 217, 218, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(219, '非视觉设计', 217, 219, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(220, '服装/纺织设计', 217, 220, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(221, '工业设计', 217, 221, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(222, '橱柜设计', 217, 222, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(223, '家具设计', 217, 223, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(224, '家居设计', 217, 224, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(225, '珠宝设计', 217, 225, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(226, '室内设计', 217, 226, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(227, '陈列设计', 217, 227, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(228, '其他设计职位', 171, 228, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(229, '其他设计职位', 228, 229, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(230, '运营', 0, 230, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(231, '运营', 230, 231, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(232, '数据标注', 231, 232, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(233, '直播运营', 231, 233, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(234, '车辆运营', 231, 234, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(235, '跨境电商运营', 231, 235, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(236, '网店店长', 231, 236, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(237, '运营', 231, 237, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(238, '用户运营', 231, 238, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(239, '产品运营', 231, 239, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(240, '数据运营', 231, 240, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(241, '内容运营', 231, 241, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(242, '活动运营', 231, 242, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(243, '商家运营', 231, 243, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(244, '品类运营', 231, 244, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(245, '游戏运营', 231, 245, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(246, '网络推广', 231, 246, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(247, '网站运营', 231, 247, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(248, '新媒体运营', 231, 248, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(249, '社区运营', 231, 249, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(250, '微信运营', 231, 250, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(251, '微博运营', 231, 251, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(252, '策略运营', 231, 252, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(253, '线下拓展运营', 231, 253, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(254, '电商运营', 231, 254, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(255, '运营助理/专员', 231, 255, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(256, '内容审核', 231, 256, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(257, '销售运营', 231, 257, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(258, '编辑', 230, 258, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(259, '编辑', 258, 259, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(260, '副主编', 258, 260, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(261, '内容编辑', 258, 261, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(262, '文案策划', 258, 262, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(263, '网站编辑', 258, 263, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(264, '记者', 258, 264, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(265, '采编', 258, 265, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(266, '客服', 230, 266, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(267, '售前咨询', 266, 267, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(268, '售后咨询', 266, 268, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(269, '网络客服', 266, 269, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(270, '客服经理', 266, 270, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(271, '客服专员/助理', 266, 271, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(272, '客服主管', 266, 272, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(273, '客服总监', 266, 273, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(274, '电话客服', 266, 274, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(275, '咨询热线/呼叫中心客服', 266, 275, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(276, '高端运营职位', 230, 276, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(277, '高端运营职位', 276, 277, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(278, '主编', 276, 278, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(279, '运营总监', 276, 279, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(280, 'COO', 276, 280, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(281, '客服总监', 276, 281, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(282, '运营经理/主管', 276, 282, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(283, '其他运营职位', 230, 283, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(284, '其他运营职位', 283, 284, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(285, '市场', 0, 285, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(286, '政府事务', 285, 286, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(287, '政策研究', 286, 287, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(288, '企业党建', 286, 288, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(289, '政府关系', 286, 289, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(290, '市场/营销', 285, 290, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(291, '选址开发', 290, 291, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(292, '游戏推广', 290, 292, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(293, '市场营销', 290, 293, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(294, '市场策划', 290, 294, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(295, '市场顾问', 290, 295, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(296, '市场推广', 290, 296, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(297, 'SEO', 290, 297, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(298, 'SEM', 290, 298, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(299, '商务渠道', 290, 299, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(300, '商业数据分析', 290, 300, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(301, '活动策划', 290, 301, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(302, '网络营销', 290, 302, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(303, '海外市场', 290, 303, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(304, 'APP推广', 290, 304, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(305, '公关媒介', 285, 305, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(306, '公关媒介', 305, 306, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(307, '媒介经理', 305, 307, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(308, '广告协调', 305, 308, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(309, '品牌公关', 305, 309, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(310, '媒介专员', 305, 310, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(311, '活动策划执行', 305, 311, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(312, '媒介策划', 305, 312, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(313, '会务会展', 285, 313, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(314, '会务会展', 313, 314, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(315, '会议活动销售', 313, 315, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(316, '会议活动策划', 313, 316, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(317, '会议活动执行', 313, 317, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(318, '会展活动销售', 313, 318, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(319, '会展活动策划', 313, 319, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(320, '会展活动执行', 313, 320, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(321, '广告', 285, 321, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(322, '广告', 321, 322, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(323, '广告创意', 321, 323, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(324, '美术指导', 321, 324, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(325, '广告设计师', 321, 325, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(326, '策划经理', 321, 326, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(327, '文案', 321, 327, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(328, '广告制作', 321, 328, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(329, '媒介投放', 321, 329, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(330, '媒介合作', 321, 330, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(331, '媒介顾问', 321, 331, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(332, '广告审核', 321, 332, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(333, '高端市场职位', 285, 333, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(334, '高端市场职位', 333, 334, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(335, '市场总监', 333, 335, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(336, 'CMO', 333, 336, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(337, '公关总监', 333, 337, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(338, '媒介总监', 333, 338, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(339, '创意总监', 333, 339, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(340, '其他市场职位', 285, 340, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(341, '其他市场职位', 340, 341, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(342, '人事/财务/行政', 0, 342, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(343, '人力资源', 342, 343, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(344, '人力资源主管', 343, 344, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(345, '招聘', 343, 345, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(346, 'HRBP', 343, 346, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(347, '人力资源专员/助理', 343, 347, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(348, '培训', 343, 348, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(349, '薪资福利', 343, 349, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(350, '绩效考核', 343, 350, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(351, '人力资源经理', 343, 351, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(352, '人力资源VP/CHO', 343, 352, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(353, '人力资源总监', 343, 353, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(354, '员工关系', 343, 354, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(355, '组织发展', 343, 355, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(356, '行政', 342, 356, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(357, '行政专员/助理', 356, 357, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(358, '前台', 356, 358, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(359, '行政主管', 356, 359, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(360, '经理助理', 356, 360, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(361, '后勤', 356, 361, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(362, '商务司机', 356, 362, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(363, '行政经理', 356, 363, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(364, '行政总监', 356, 364, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(365, '财务', 342, 365, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(366, '成本', 365, 366, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(367, '财务', 365, 367, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(368, '会计', 365, 368, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(369, '出纳', 365, 369, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(370, '财务顾问', 365, 370, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(371, '结算', 365, 371, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(372, '税务', 365, 372, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(373, '审计', 365, 373, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(374, '风控', 365, 374, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(375, '财务经理', 365, 375, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(376, 'CFO', 365, 376, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(377, '财务总监', 365, 377, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(378, '财务主管', 365, 378, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(379, '法务', 342, 379, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(380, '法务专员/助理', 379, 380, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(381, '律师', 379, 381, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(382, '法律顾问', 379, 382, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(383, '法务主管', 379, 383, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(384, '法务经理', 379, 384, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(385, '法务总监', 379, 385, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(386, '其他职能职位', 342, 386, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(387, '其他职能职位', 386, 387, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(388, '销售', 0, 388, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(389, '销售', 388, 389, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(390, '销售', 389, 390, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(391, '销售专员', 389, 391, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(392, '销售经理', 389, 392, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(393, '客户代表', 389, 393, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(394, '大客户代表', 389, 394, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(395, 'BD经理', 389, 395, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(396, '商务渠道', 389, 396, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(397, '渠道销售', 389, 397, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(398, '代理商销售', 389, 398, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(399, '销售助理', 389, 399, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(400, '电话销售', 389, 400, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(401, '销售顾问', 389, 401, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(402, '商品经理', 389, 402, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(403, '广告销售', 389, 403, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(404, '网络营销', 389, 404, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(405, '营销主管', 389, 405, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(406, '销售工程师', 389, 406, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(407, '客户经理', 389, 407, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(408, '销售管理', 388, 408, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(409, '销售管理', 408, 409, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(410, '销售总监', 408, 410, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(411, '商务总监', 408, 411, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(412, '区域总监', 408, 412, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(413, '城市经理', 408, 413, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(414, '销售VP', 408, 414, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(415, '团队经理', 408, 415, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(416, '其他销售职位', 388, 416, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(417, '其他销售职位', 416, 417, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(418, '传媒', 0, 418, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(419, '采编/写作/出版', 418, 419, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(420, '采编/写作/出版', 419, 420, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(421, '记者', 419, 421, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(422, '编辑', 419, 422, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(423, '采编', 419, 423, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(424, '撰稿人', 419, 424, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(425, '出版发行', 419, 425, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(426, '校对录入', 419, 426, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(427, '总编', 419, 427, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(428, '自媒体', 419, 428, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(429, '公关媒介', 418, 429, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(430, '公关媒介', 429, 430, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(431, '媒介经理', 429, 431, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(432, '媒介专员', 429, 432, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(433, '广告协调', 429, 433, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(434, '品牌公关', 429, 434, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(435, '活动策划执行', 429, 435, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(436, '媒介策划', 429, 436, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(437, '会务会展', 418, 437, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(438, '会务会展', 437, 438, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(439, '会议活动销售', 437, 439, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(440, '会议活动策划', 437, 440, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(441, '会议活动执行', 437, 441, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(442, '会展活动销售', 437, 442, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(443, '会展活动策划', 437, 443, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(444, '会展活动执行', 437, 444, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(445, '广告', 418, 445, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(446, '广告', 445, 446, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(447, '广告创意', 445, 447, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(448, '美术指导', 445, 448, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(449, '广告设计师', 445, 449, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(450, '策划经理', 445, 450, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(451, '文案', 445, 451, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(452, '广告制作', 445, 452, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(453, '媒介投放', 445, 453, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(454, '媒介合作', 445, 454, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(455, '媒介顾问', 445, 455, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(456, '广告审核', 445, 456, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(457, '影视媒体', 418, 457, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(458, '主持人/DJ', 457, 458, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(459, '主播助理', 457, 459, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(460, '灯光师', 457, 460, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(461, '剪辑师', 457, 461, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(462, '影视特效', 457, 462, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(463, '影视媒体', 457, 463, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(464, '艺人助理', 457, 464, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(465, '统筹制片人', 457, 465, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(466, '执行制片人', 457, 466, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(467, '导演/编导', 457, 467, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(468, '摄影/摄像', 457, 468, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(469, '视频编辑', 457, 469, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(470, '音频编辑', 457, 470, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(471, '经纪人', 457, 471, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(472, '后期制作', 457, 472, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(473, '影视制作', 457, 473, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(474, '影视发行', 457, 474, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(475, '影视策划', 457, 475, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(476, '主播', 457, 476, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(477, '演员/配音/模特', 457, 477, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(478, '化妆/造型/服装', 457, 478, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(479, '放映管理', 457, 479, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(480, '录音/音效', 457, 480, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(481, '制片人', 457, 481, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(482, '编剧', 457, 482, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(483, '其他传媒职位', 418, 483, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(484, '其他传媒职位', 483, 484, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(485, '金融', 0, 485, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(486, '投融资', 485, 486, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(487, '投融资', 486, 487, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(488, '投资经理', 486, 488, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(489, '行业研究', 486, 489, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(490, '资产管理', 486, 490, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(491, '投资总监', 486, 491, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(492, '投资VP', 486, 492, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(493, '投资合伙人', 486, 493, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(494, '融资', 486, 494, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(495, '并购', 486, 495, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(496, '投后管理', 486, 496, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(497, '投资助理', 486, 497, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(498, '其他投融资职位', 486, 498, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(499, '投资顾问', 486, 499, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(500, '风控', 485, 500, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(501, '风控', 500, 501, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(502, '律师', 500, 502, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(503, '资信评估', 500, 503, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(504, '合规稽查', 500, 504, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(505, '税务审计', 485, 505, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(506, '审计', 505, 506, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(507, '法务', 505, 507, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(508, '会计', 505, 508, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(509, '清算', 505, 509, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(510, '银行', 485, 510, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(511, '银行', 510, 511, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(512, '信用卡销售', 510, 512, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(513, '分析师', 510, 513, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(514, '柜员', 510, 514, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(515, '商务渠道', 510, 515, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(516, '大堂经理', 510, 516, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(517, '理财顾问', 510, 517, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(518, '客户经理', 510, 518, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(519, '信贷管理', 510, 519, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(520, '风控', 510, 520, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(521, '互联网金融', 485, 521, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(522, '互联网金融', 521, 522, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(523, '金融产品经理', 521, 523, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(524, '风控', 521, 524, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(525, '催收员', 521, 525, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(526, '分析师', 521, 526, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(527, '投资经理', 521, 527, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(528, '交易员', 521, 528, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(529, '理财顾问', 521, 529, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(530, '合规稽查', 521, 530, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(531, '审计', 521, 531, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(532, '清算', 521, 532, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(533, '保险', 485, 533, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(534, '保险业务', 533, 534, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(535, '精算师', 533, 535, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(536, '保险理赔', 533, 536, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(537, '证券', 485, 537, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(538, '证券', 537, 538, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(539, '证券经纪人', 537, 539, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(540, '证券分析师', 537, 540, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(541, '其他金融职位', 485, 541, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(542, '其他金融职位', 541, 542, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(543, '教育培训', 0, 543, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(544, '教育产品研发', 543, 544, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(545, '教育产品研发', 544, 545, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(546, '课程设计', 544, 546, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(547, '课程编辑', 544, 547, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(548, '教师', 544, 548, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(549, '培训研究', 544, 549, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(550, '培训师', 544, 550, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(551, '培训策划', 544, 551, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(552, '其他教育产品研发职位', 544, 552, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(553, '教育行政', 543, 553, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(554, '园长/副园长', 553, 554, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(555, '教育行政', 553, 555, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(556, '校长/副校长', 553, 556, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(557, '教务管理', 553, 557, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(558, '教学管理', 553, 558, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(559, '班主任/辅导员', 553, 559, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(560, '教师', 543, 560, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(561, '日语教师', 560, 561, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(562, '其他外语教师', 560, 562, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(563, '语文教师', 560, 563, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(564, '数学教师', 560, 564, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(565, '物理教师', 560, 565, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(566, '化学教师', 560, 566, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(567, '生物教师', 560, 567, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(568, '教师', 560, 568, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(569, '助教', 560, 569, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(570, '高中教师', 560, 570, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(571, '初中教师', 560, 571, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(572, '小学教师', 560, 572, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(573, '幼教', 560, 573, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(574, '理科教师', 560, 574, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(575, '文科教师', 560, 575, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(576, '英语教师', 560, 576, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(577, '音乐教师', 560, 577, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(578, '美术教师', 560, 578, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(579, '体育教师', 560, 579, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(580, '就业老师', 560, 580, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(581, 'IT培训', 543, 581, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(582, 'IT培训', 581, 582, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(583, 'JAVA培训讲师', 581, 583, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(584, 'Android培训讲师', 581, 584, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(585, 'iOS培训讲师', 581, 585, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(586, 'PHP培训讲师', 581, 586, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(587, '.NET培训讲师', 581, 587, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(588, 'C++培训讲师', 581, 588, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(589, 'Unity 3D培训讲师', 581, 589, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(590, 'Web前端培训讲师', 581, 590, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(591, '软件测试培训讲师', 581, 591, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(592, '动漫培训讲师', 581, 592, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(593, 'UI设计培训讲师', 581, 593, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(594, '职业培训', 543, 594, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(595, '财会培训讲师', 594, 595, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(596, 'HR培训讲师', 594, 596, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(597, '培训师', 594, 597, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(598, '拓展培训', 594, 598, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(599, '招生', 543, 599, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(600, '课程顾问', 599, 600, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(601, '招生顾问', 599, 601, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(602, '留学顾问', 599, 602, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(603, '特长培训', 543, 603, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(604, '武术教练', 603, 604, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(605, '轮滑教练', 603, 605, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(606, '表演教师', 603, 606, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(607, '机器人教师', 603, 607, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(608, '书法教师', 603, 608, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(609, '钢琴教师', 603, 609, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(610, '吉他教师', 603, 610, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(611, '古筝教师', 603, 611, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(612, '教练', 603, 612, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(613, '舞蹈教练', 603, 613, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(614, '瑜伽教练', 603, 614, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(615, '瘦身顾问', 603, 615, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(616, '游泳教练', 603, 616, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(617, '健身教练', 603, 617, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(618, '篮球/羽毛球教练', 603, 618, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(619, '跆拳道教练', 603, 619, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(620, '其他教育培训职位', 543, 620, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(621, '其他教育培训职位', 620, 621, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(622, '医疗健康', 0, 622, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(623, '临床试验', 622, 623, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(624, '临床研究', 623, 624, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(625, '临床协调', 623, 625, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(626, '临床数据分析', 623, 626, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(627, '医学总监', 623, 627, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(628, '医生/医技', 622, 628, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(629, '医生助理', 628, 629, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(630, '医学影像', 628, 630, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(631, 'B超医生', 628, 631, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(632, '中医', 628, 632, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(633, '医师', 628, 633, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(634, '心理医生', 628, 634, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(635, '药剂师', 628, 635, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(636, '牙科医生', 628, 636, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(637, '康复治疗师', 628, 637, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(638, '验光师', 628, 638, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(639, '放射科医师', 628, 639, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(640, '检验科医师', 628, 640, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(641, '其他医生职位', 628, 641, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(642, '护士/护理', 622, 642, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(643, '护士长', 642, 643, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(644, '护士/护理', 642, 644, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(645, '导医', 642, 645, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(646, '健康整形', 622, 646, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(647, '健康整形', 646, 647, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(648, '营养师', 646, 648, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(649, '整形师', 646, 649, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(650, '理疗师', 646, 650, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(651, '针灸推拿', 646, 651, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(652, '生物制药', 622, 652, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(653, '生物制药', 652, 653, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(654, '药品注册', 652, 654, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(655, '药品生产', 652, 655, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(656, '医学总监', 652, 656, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(657, '医药研发', 652, 657, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(658, '医疗器械', 622, 658, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(659, '医疗器械注册', 658, 659, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(660, '医疗器械生产/质量管理', 658, 660, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(661, '医疗器械研发', 658, 661, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(662, '药店', 622, 662, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(663, '药店店长', 662, 663, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(664, '执业药师/驻店药师', 662, 664, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(665, '药店店员', 662, 665, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(666, '医学营销/媒体', 622, 666, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(667, '医学营销/媒体', 666, 667, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(668, '医疗器械销售', 666, 668, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(669, '医学编辑', 666, 669, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(670, '药学编辑', 666, 670, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(671, '医药代表', 666, 671, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(672, '健康顾问', 666, 672, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(673, '医美咨询', 666, 673, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(674, '其他医疗健康职位', 622, 674, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(675, '其他医疗健康职位', 674, 675, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(676, '采购/贸易', 0, 676, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(677, '采购', 676, 677, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(678, '采购', 677, 678, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(679, '采购总监', 677, 679, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(680, '采购经理', 677, 680, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(681, '采购专员', 677, 681, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(682, '买手', 677, 682, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(683, '采购工程师', 677, 683, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(684, '采购主管', 677, 684, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(685, '采购助理', 677, 685, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(686, '进出口贸易', 676, 686, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(687, '进出口贸易', 686, 687, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(688, '外贸经理', 686, 688, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(689, '外贸专员', 686, 689, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(690, '外贸业务员', 686, 690, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(691, '贸易跟单', 686, 691, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(692, '其他采购/贸易职位', 676, 692, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(693, '其他采购/贸易类职位', 692, 693, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(694, '供应链/物流', 0, 694, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(695, '物流', 694, 695, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(696, '物流', 695, 696, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(697, '供应链专员', 695, 697, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(698, '供应链经理', 695, 698, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(699, '物流专员', 695, 699, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(700, '物流经理', 695, 700, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(701, '物流运营', 695, 701, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(702, '物流跟单', 695, 702, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(703, '贸易跟单', 695, 703, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(704, '物仓调度', 695, 704, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(705, '物仓项目', 695, 705, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(706, '运输经理/主管', 695, 706, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(707, '货运代理专员', 695, 707, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(708, '货运代理经理', 695, 708, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(709, '水/空/陆运操作', 695, 709, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(710, '报关员', 695, 710, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(711, '报检员', 695, 711, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(712, '核销员', 695, 712, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(713, '单证员', 695, 713, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(714, '仓储', 694, 714, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(715, '仓储', 714, 715, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(716, '仓储物料经理', 714, 716, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(717, '仓储物料专员', 714, 717, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(718, '仓储物料项目', 714, 718, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(719, '仓储管理', 714, 719, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(720, '仓库文员', 714, 720, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(721, '配/理/拣/发货', 714, 721, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(722, '运输', 694, 722, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(723, '运输', 722, 723, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(724, '货运司机', 722, 724, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(725, '集装箱管理', 722, 725, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(726, '配送', 722, 726, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(727, '快递', 722, 727, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(728, '高端供应链职位', 694, 728, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(729, '高端供应链职位', 728, 729, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(730, '供应链总监', 728, 730, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(731, '物流总监', 728, 731, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(732, '其他供应链职位', 694, 732, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(733, '其他供应链职位', 732, 733, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(734, '房地产/建筑', 0, 734, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(735, '房地产规划开发', 734, 735, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(736, '房地产规划开发', 735, 736, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(737, '房产策划', 735, 737, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(738, '地产项目管理', 735, 738, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(739, '地产招投标', 735, 739, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(740, '设计装修与市政建设', 734, 740, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(741, '弱电工程师', 740, 741, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(742, '给排水工程师', 740, 742, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(743, '暖通工程师', 740, 743, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(744, '幕墙工程师', 740, 744, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(745, '软装设计师', 740, 745, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(746, '施工员', 740, 746, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(747, '测绘/测量', 740, 747, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(748, '材料员', 740, 748, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(749, 'BIM工程师', 740, 749, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(750, '装修项目经理', 740, 750, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(751, '设计装修与市政建设', 740, 751, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(752, '高级建筑工程师', 740, 752, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(753, '建筑工程师', 740, 753, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(754, '建筑设计师', 740, 754, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(755, '土木/土建/结构工程师', 740, 755, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(756, '室内设计', 740, 756, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(757, '园林设计', 740, 757, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(758, '城市规划设计', 740, 758, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(759, '工程监理', 740, 759, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(760, '工程造价', 740, 760, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(761, '预结算', 740, 761, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(762, '工程资料管理', 740, 762, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(763, '建筑施工现场管理', 740, 763, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(764, '景观设计', 740, 764, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(765, '房地产经纪', 734, 765, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(766, '房地产经纪', 765, 766, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(767, '地产置业顾问', 765, 767, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(768, '地产评估', 765, 768, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(769, '地产中介', 765, 769, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(770, '物业管理', 734, 770, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(771, '物业维修', 770, 771, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(772, '绿化工', 770, 772, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(773, '物业管家', 770, 773, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(774, '物业经理', 770, 774, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(775, '物业租赁销售 ', 770, 775, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(776, '物业招商管理', 770, 776, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(777, '高端房地产职位', 734, 777, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(778, '高端房地产职位', 777, 778, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(779, '地产项目总监', 777, 779, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(780, '地产策划总监', 777, 780, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(781, '地产招投标总监', 777, 781, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(782, '物业总监', 777, 782, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(783, '房地产销售总监', 777, 783, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(784, '其他房地产职位', 734, 784, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(785, '其他房地产职位', 784, 785, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(786, '咨询/翻译/法律', 0, 786, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(787, '咨询/调研', 786, 787, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(788, '知识产权/专利/商标代理人', 787, 788, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(789, '心理咨询', 787, 789, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(790, '婚恋咨询', 787, 790, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(791, '咨询/调研', 787, 791, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(792, '企业管理咨询', 787, 792, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(793, '咨询总监', 787, 793, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(794, '数据分析师', 787, 794, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(795, '咨询经理', 787, 795, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(796, '财务咨询顾问', 787, 796, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(797, 'IT咨询顾问', 787, 797, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(798, '人力资源顾问', 787, 798, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(799, '咨询项目管理', 787, 799, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(800, '战略咨询', 787, 800, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(801, '猎头顾问', 787, 801, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(802, '市场调研', 787, 802, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(803, '其他咨询顾问', 787, 803, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(804, '律师', 786, 804, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(805, '知识产权律师', 804, 805, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(806, '律师助理', 804, 806, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(807, '专利律师', 804, 807, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(808, '事务所律师', 804, 808, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(809, '公司法务', 804, 809, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(810, '翻译', 786, 810, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(811, '英语翻译', 810, 811, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(812, '日语翻译', 810, 812, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(813, '韩语/朝鲜语翻译', 810, 813, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(814, '法语翻译', 810, 814, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(815, '同声传译  ', 810, 815, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(816, '德语翻译', 810, 816, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(817, '俄语翻译', 810, 817, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(818, '西班牙语翻译', 810, 818, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(819, '其他语种翻译', 810, 819, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(820, '其他咨询类职位', 786, 820, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(821, '其他咨询/翻译类职位', 820, 821, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(822, '管培生/储备干部', 0, 822, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(823, '管培生', 822, 823, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(824, '管理培训生', 823, 824, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(825, '储备干部', 823, 825, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(826, '其他管培生职位', 822, 826, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(827, '其他实习/培训/储备职位', 826, 827, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(828, '旅游', 0, 828, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(829, '旅游服务', 828, 829, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(830, '旅游服务', 829, 830, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(831, '计调', 829, 831, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(832, '签证', 829, 832, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(833, '旅游顾问', 829, 833, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(834, '导游', 829, 834, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(835, '预定票务', 829, 835, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(836, '旅游产品开发/策划', 828, 836, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(837, '旅游产品开发/策划', 836, 837, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(838, '旅游产品经理', 836, 838, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(839, '旅游策划师', 836, 839, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(840, '其他旅游职位', 828, 840, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(841, '其他旅游职位', 840, 841, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(842, '服务业', 0, 842, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(843, '安保/家政/维修', 842, 843, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(844, '保安', 843, 844, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(845, '保洁', 843, 845, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(846, '保姆', 843, 846, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(847, '月嫂', 843, 847, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(848, '育婴师', 843, 848, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(849, '护工', 843, 849, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(850, '安检员', 843, 850, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(851, '手机维修', 843, 851, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(852, '家电维修', 843, 852, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(853, '保安经理', 843, 853, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(854, '宠物服务', 842, 854, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(855, '宠物美容', 854, 855, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(856, '宠物医生', 854, 856, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(857, '婚礼/花艺', 842, 857, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(858, '花艺师', 857, 858, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(859, '婚礼策划师', 857, 859, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(860, '美容保健', 842, 860, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(861, '彩妆顾问', 860, 861, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(862, '纹绣师', 860, 862, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(863, '美体师', 860, 863, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(864, '美发学徒', 860, 864, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(865, '美容店长', 860, 865, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(866, '足疗师', 860, 866, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(867, '按摩师', 860, 867, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(868, '发型师', 860, 868, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(869, '美甲师', 860, 869, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(870, '化妆师', 860, 870, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(871, '养发师', 860, 871, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(872, '美容师/顾问', 860, 872, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(873, '酒店', 842, 873, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(874, '礼仪迎宾', 873, 874, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(875, '前厅经理', 873, 875, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(876, '客房经理', 873, 876, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(877, '收银', 873, 877, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(878, '酒店前台', 873, 878, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(879, '客房服务员', 873, 879, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(880, '酒店经理', 873, 880, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(881, '餐饮', 842, 881, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(882, '后厨', 881, 882, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(883, '配菜打荷', 881, 883, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(884, '茶艺师', 881, 884, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(885, '西点师', 881, 885, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(886, '餐饮学徒', 881, 886, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(887, '面点师', 881, 887, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(888, '行政总厨', 881, 888, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(889, '厨师长', 881, 889, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(890, '传菜员', 881, 890, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(891, '洗碗工', 881, 891, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(892, '凉菜厨师', 881, 892, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(893, '中餐厨师', 881, 893, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(894, '西餐厨师', 881, 894, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(895, '日式厨师', 881, 895, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(896, '烧烤师傅', 881, 896, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(897, '餐饮', 881, 897, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(898, '收银', 881, 898, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(899, '服务员', 881, 899, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(900, '厨师', 881, 900, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(901, '咖啡师', 881, 901, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(902, '送餐员', 881, 902, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(903, '餐饮店长', 881, 903, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(904, '领班', 881, 904, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(905, '零售', 842, 905, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(906, '督导/巡店', 905, 906, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(907, '陈列员', 905, 907, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(908, '理货员', 905, 908, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(909, '防损员', 905, 909, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(910, '卖场经理', 905, 910, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(911, '收银', 905, 911, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(912, '导购', 905, 912, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(913, '店员/营业员', 905, 913, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(914, '门店店长', 905, 914, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(915, '运动健身', 842, 915, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(916, '会籍顾问', 915, 916, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(917, '救生员', 915, 917, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(918, '健身', 915, 918, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(919, '瑜伽教练', 915, 919, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(920, '瘦身顾问', 915, 920, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(921, '游泳教练', 915, 921, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(922, '美体教练', 915, 922, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(923, '舞蹈教练', 915, 923, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(924, '健身教练', 915, 924, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(925, '其他服务业职位', 842, 925, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(926, '其他服务业职位', 925, 926, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(927, '生产制造', 0, 927, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(928, '生产营运', 927, 928, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(929, '生产营运', 928, 929, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(930, '厂长/工厂经理', 928, 930, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(931, '生产总监', 928, 931, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(932, '生产经理/车间主任', 928, 932, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(933, '生产组长/拉长', 928, 933, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(934, '生产员', 928, 934, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(935, '生产设备管理', 928, 935, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(936, '生产计划/物料控制', 928, 936, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(937, '生产跟单', 928, 937, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(938, '质量安全', 927, 938, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(939, '质检员', 938, 939, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(940, '质量管理/测试', 938, 940, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(941, '可靠度工程师', 938, 941, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(942, '故障分析师', 938, 942, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(943, '认证工程师', 938, 943, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(944, '体系工程师', 938, 944, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(945, '审核员', 938, 945, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(946, '安全员', 938, 946, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(947, '汽车质量工程师', 938, 947, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(948, '新能源', 927, 948, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(949, '电池工程师', 948, 949, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(950, '电机工程师', 948, 950, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(951, '线束设计', 948, 951, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(952, '充电桩设计', 948, 952, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(953, '汽车制造', 927, 953, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(954, '汽车设计', 953, 954, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(955, '车身/造型设计', 953, 955, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(956, '底盘工程师', 953, 956, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(957, '动力系统工程师', 953, 957, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(958, '汽车电子工程师', 953, 958, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(959, '汽车零部件设计', 953, 959, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(960, '汽车项目管理', 953, 960, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(961, '内外饰设计工程师', 953, 961, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(962, '总装工程师', 953, 962, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(963, '汽车销售与服务', 927, 963, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(964, '汽车销售', 963, 964, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(965, '汽车配件销售', 963, 965, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(966, '汽车服务顾问', 963, 966, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(967, '汽车维修', 963, 967, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(968, '汽车美容', 963, 968, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(969, '汽车定损理赔', 963, 969, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(970, '二手车评估师', 963, 970, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(971, '4S店店长/维修站长', 963, 971, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(972, '汽车改装工程师', 963, 972, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(973, '机械设计/制造', 927, 973, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(974, '机械设计/制造', 973, 974, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(975, '热传导', 973, 975, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(976, '精益工程师', 973, 976, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(977, '机械工程师', 973, 977, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(978, '机械设计师', 973, 978, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(979, '机械设备工程师', 973, 979, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(980, '机械维修/保养', 973, 980, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(981, '机械制图', 973, 981, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(982, '机械结构工程师', 973, 982, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(983, '工业工程师', 973, 983, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(984, '工艺/制程工程师', 973, 984, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(985, '材料工程师', 973, 985, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(986, '机电工程师', 973, 986, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(987, 'CNC/数控', 973, 987, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(988, '冲压工程师', 973, 988, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(989, '夹具工程师', 973, 989, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(990, '模具工程师', 973, 990, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(991, '焊接工程师', 973, 991, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(992, '注塑工程师', 973, 992, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(993, '铸造/锻造工程师', 973, 993, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(994, '化工', 927, 994, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(995, '化工工程师', 994, 995, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(996, '实验室技术员', 994, 996, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(997, '化学分析', 994, 997, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(998, '涂料研发', 994, 998, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(999, '化妆品研发', 994, 999, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1000, '食品/饮料研发', 994, 1000, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1001, '服装/纺织/皮革', 927, 1001, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1002, '服装/纺织设计', 1001, 1002, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1003, '面料辅料开发', 1001, 1003, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1004, '打样/制版', 1001, 1004, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1005, '服装/纺织/皮革跟单', 1001, 1005, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1006, '技工/普工', 927, 1006, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1007, '缝纫工', 1006, 1007, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1008, '搬运工', 1006, 1008, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1009, '普工/操作工', 1006, 1009, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1010, '叉车', 1006, 1010, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1011, '铲车', 1006, 1011, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1012, '焊工', 1006, 1012, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1013, '氩弧焊工', 1006, 1013, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1014, '电工', 1006, 1014, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1015, '木工', 1006, 1015, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1016, '漆工', 1006, 1016, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1017, '车工', 1006, 1017, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1018, '磨工', 1006, 1018, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1019, '铣工', 1006, 1019, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1020, '钳工', 1006, 1020, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1021, '钻工', 1006, 1021, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1022, '铆工', 1006, 1022, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1023, '钣金', 1006, 1023, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1024, '抛光', 1006, 1024, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1025, '机修工', 1006, 1025, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1026, '折弯工', 1006, 1026, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1027, '电镀工', 1006, 1027, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1028, '喷塑工', 1006, 1028, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1029, '注塑工', 1006, 1029, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1030, '组装工', 1006, 1030, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1031, '包装工', 1006, 1031, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1032, '空调工', 1006, 1032, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1033, '电梯工', 1006, 1033, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1034, '锅炉工', 1006, 1034, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1035, '学徒工', 1006, 1035, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1036, '其他生产制造职位', 927, 1036, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1037, '其他生产制造职位', 1036, 1037, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1038, '其他', 0, 1038, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1039, '其他职位类别', 1038, 1039, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(1040, '其他职位', 1039, 1040, 0, 'admin', NOW(), 'admin', NOW(), b'0', 0)
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `parent_id` = VALUES(`parent_id`), `sort` = VALUES(`sort`),
                        `status` = VALUES(`status`), `deleted` = b'0', `tenant_id` = VALUES(`tenant_id`);

-- 考勤管理：Wukong attendance 业务表，复用 Yudao 员工、部门、权限、字典体系
CREATE TABLE IF NOT EXISTS `hrm_attendance_group` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '考勤组编号',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `dept_ids` varchar(4000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用部门编号数组',
  `employee_ids` varchar(4000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用员工编号数组',
  `open_wifi_card` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否开启 WiFi 打卡',
  `open_point_card` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否开启定位打卡',
  `shifts` json NOT NULL COMMENT '班次配置',
  `rest` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否法定节假日休息',
  `special_dates` json NOT NULL COMMENT '特殊日期配置',
  `points` json NOT NULL COMMENT '打卡地点配置',
  `wifis` json NOT NULL COMMENT 'WiFi 打卡配置',
  `deduct_rule` json NOT NULL COMMENT '扣款规则',
  `default_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否默认配置',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 考勤组表';

CREATE TABLE IF NOT EXISTS `hrm_attendance_holiday` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '节假日编号',
  `date` datetime NOT NULL COMMENT '日期',
  `type` tinyint DEFAULT 2 COMMENT '类型：1 上班，2 休息',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_attendance_holiday_tenant_date` (`tenant_id`, `date`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 考勤节假日表';

CREATE TABLE IF NOT EXISTS `hrm_attendance_clock` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '打卡记录编号',
  `employee_id` bigint DEFAULT NULL COMMENT '打卡员工编号',
  `clock_time` datetime NOT NULL COMMENT '打卡时间',
  `type` tinyint NOT NULL COMMENT '打卡类型：1 上班，2 下班',
  `attendance_time` datetime NOT NULL COMMENT '应打卡时间',
  `source_type` tinyint NOT NULL DEFAULT 2 COMMENT '来源：1 手机端，2 手工录入',
  `status` tinyint DEFAULT 0 COMMENT '打卡状态：0 正常，1 迟到，2 早退，3 缺卡',
  `stage` int DEFAULT 1 COMMENT '打卡阶段',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '考勤地址',
  `longitude` decimal(10,6) DEFAULT NULL COMMENT '经度',
  `latitude` decimal(10,6) DEFAULT NULL COMMENT '纬度',
  `ssid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'WiFi 名称',
  `mac` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'MAC 地址',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_attendance_clock_employee_id` (`employee_id`) USING BTREE,
  KEY `idx_hrm_attendance_clock_time` (`clock_time`) USING BTREE,
  KEY `idx_hrm_attendance_clock_attendance_time` (`attendance_time`) USING BTREE,
  KEY `idx_hrm_attendance_clock_source_type` (`source_type`) USING BTREE,
  KEY `idx_hrm_attendance_clock_status` (`status`) USING BTREE,
  KEY `idx_hrm_attendance_clock_stage` (`stage`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 打卡记录表';

-- 考勤菜单
-- 将旧独立“打卡地点/考勤 WiFi”角色权限并入考勤组，再清理已移除菜单关系
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `legacy`.`role_id`, 6846, 'admin', NOW(), 'admin', NOW(), b'0', `legacy`.`tenant_id`
FROM `system_role_menu` `legacy`
WHERE `legacy`.`menu_id` BETWEEN 6871 AND 6880
  AND `legacy`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `legacy`.`role_id`
                    AND `existing`.`menu_id` = 6846
                    AND `existing`.`tenant_id` = `legacy`.`tenant_id`
                    AND `existing`.`deleted` = b'0');
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `legacy`.`role_id`, 6849, 'admin', NOW(), 'admin', NOW(), b'0', `legacy`.`tenant_id`
FROM `system_role_menu` `legacy`
WHERE `legacy`.`menu_id` IN (6873, 6874, 6875, 6878, 6879, 6880)
  AND `legacy`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `legacy`.`role_id`
                    AND `existing`.`menu_id` = 6849
                    AND `existing`.`tenant_id` = `legacy`.`tenant_id`
                    AND `existing`.`deleted` = b'0');
-- 将旧“节假日”菜单权限迁移到“考勤设置/节假日设置”下的新菜单编号
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `legacy`.`role_id`, 6885 + (`legacy`.`menu_id` - 6861), 'admin', NOW(), 'admin', NOW(), b'0',
                `legacy`.`tenant_id`
FROM `system_role_menu` `legacy`
WHERE `legacy`.`menu_id` BETWEEN 6861 AND 6865
  AND `legacy`.`deleted` = b'0'
  AND EXISTS (SELECT 1 FROM `system_menu` `legacy_page`
              WHERE `legacy_page`.`id` = 6861 AND `legacy_page`.`name` = '节假日')
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `legacy`.`role_id`
                    AND `existing`.`menu_id` = 6885 + (`legacy`.`menu_id` - 6861)
                    AND `existing`.`tenant_id` = `legacy`.`tenant_id`
                    AND `existing`.`deleted` = b'0');
DELETE `role_menu`
FROM `system_role_menu` `role_menu`
         INNER JOIN `system_menu` `menu` ON `menu`.`id` = 6861 AND `menu`.`name` = '节假日'
WHERE `role_menu`.`menu_id` = 6861;
DELETE FROM `system_role_menu` WHERE `menu_id` BETWEEN 6862 AND 6865 OR `menu_id` BETWEEN 6871 AND 6880;
DELETE FROM `system_menu` WHERE `id` BETWEEN 6840 AND 6899;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(6840, '考勤管理', '', 1, 30, 6800, 'attendance', 'ep:calendar', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6841, '打卡记录', 'hrm:attendance:clock:query', 2, 10, 6840, 'clock', 'ep:timer', 'hrm/attendance/clock/index', 'HrmAttendanceClock', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6842, '打卡查询', 'hrm:attendance:clock:query', 3, 1, 6841, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6843, '打卡新增', 'hrm:attendance:clock:create', 3, 2, 6841, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6844, '打卡修改', 'hrm:attendance:clock:update', 3, 3, 6841, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6845, '打卡删除', 'hrm:attendance:clock:delete', 3, 4, 6841, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6898, '打卡导出', 'hrm:attendance:clock:export', 3, 5, 6841, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6866, '请假记录', 'hrm:attendance:leave:query', 2, 20, 6840, 'leave', 'ep:calendar', 'hrm/attendance/leave/index', 'HrmAttendanceLeave', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6867, '请假记录查询', 'hrm:attendance:leave:query', 3, 1, 6866, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6881, '请假记录导出', 'hrm:attendance:leave:export', 3, 5, 6866, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6882, '月度汇总', 'hrm:attendance:statistics:query', 2, 30, 6840, 'month', 'ep:data-analysis', 'hrm/attendance/month/index', 'HrmAttendanceMonth', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6883, '月度汇总查询', 'hrm:attendance:statistics:query', 3, 1, 6882, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6884, '月度汇总导出', 'hrm:attendance:statistics:export', 3, 2, 6882, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6861, '考勤设置', '', 1, 40, 6840, 'config', 'ep:setting', NULL, 'HrmAttendanceConfig', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6846, '考勤组设置', 'hrm:attendance:group:query', 2, 10, 6861, 'group', 'ep:office-building', 'hrm/attendance/config/group/index', 'HrmAttendanceGroup', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6847, '考勤组查询', 'hrm:attendance:group:query', 3, 1, 6846, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6848, '考勤组新增', 'hrm:attendance:group:create', 3, 2, 6846, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6849, '考勤组修改', 'hrm:attendance:group:update', 3, 3, 6846, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6850, '考勤组删除', 'hrm:attendance:group:delete', 3, 4, 6846, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6885, '节假日设置', 'hrm:attendance:holiday:query', 2, 20, 6861, 'holiday', 'ep:sunny', 'hrm/attendance/config/holiday/index', 'HrmAttendanceHoliday', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6886, '节假日查询', 'hrm:attendance:holiday:query', 3, 1, 6885, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6887, '节假日新增', 'hrm:attendance:holiday:create', 3, 2, 6885, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6888, '节假日修改', 'hrm:attendance:holiday:update', 3, 3, 6885, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6889, '节假日删除', 'hrm:attendance:holiday:delete', 3, 4, 6885, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 子权限需同时拥有节假日页面菜单
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `child`.`role_id`, 6885, 'admin', NOW(), 'admin', NOW(), b'0', `child`.`tenant_id`
FROM `system_role_menu` `child`
WHERE `child`.`menu_id` BETWEEN 6886 AND 6889
  AND `child`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `parent`
                  WHERE `parent`.`role_id` = `child`.`role_id`
                    AND `parent`.`menu_id` = 6885
                    AND `parent`.`tenant_id` = `child`.`tenant_id`
                    AND `parent`.`deleted` = b'0');

-- 为已有考勤设置权限的普通角色补齐新增父菜单
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `child`.`role_id`, 6861, 'admin', NOW(), 'admin', NOW(), b'0', `child`.`tenant_id`
FROM `system_role_menu` `child`
WHERE (`child`.`menu_id` BETWEEN 6846 AND 6850 OR `child`.`menu_id` BETWEEN 6885 AND 6889)
  AND `child`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `parent`
                  WHERE `parent`.`role_id` = `child`.`role_id`
                    AND `parent`.`menu_id` = 6861
                    AND `parent`.`tenant_id` = `child`.`tenant_id`
                    AND `parent`.`deleted` = b'0');

-- 考勤字典
DELETE FROM `system_dict_data`
WHERE `dict_type` IN (
  'hrm_attendance_shift_type',
  'hrm_attendance_rule_method',
  'hrm_attendance_clock_type',
  'hrm_attendance_clock_source',
  'hrm_attendance_clock_status',
  'hrm_attendance_holiday_type',
  'hrm_attendance_leave_type',
  'hrm_attendance_yes_no',
  'hrm_attendance_late_early_deduct_method',
  'hrm_attendance_absenteeism_deduct_method',
  'hrm_attendance_misscard_deduct_method'
);
DELETE FROM `system_dict_type`
WHERE `type` IN (
  'hrm_attendance_shift_type',
  'hrm_attendance_rule_method',
  'hrm_attendance_clock_type',
  'hrm_attendance_clock_source',
  'hrm_attendance_clock_status',
  'hrm_attendance_holiday_type',
  'hrm_attendance_leave_type',
  'hrm_attendance_yes_no',
  'hrm_attendance_late_early_deduct_method',
  'hrm_attendance_absenteeism_deduct_method',
  'hrm_attendance_misscard_deduct_method'
);

INSERT INTO `system_dict_type` (`id`, `name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES
(1062132, 'HRM 打卡类型', 'hrm_attendance_clock_type', 0, '1 上班，2 下班', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062133, 'HRM 打卡来源', 'hrm_attendance_clock_source', 0, '1 手机端，2 手工录入', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062134, 'HRM 打卡状态', 'hrm_attendance_clock_status', 0, 'Wukong attendance clock_status', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062135, 'HRM 考勤节假日类型', 'hrm_attendance_holiday_type', 0, '1 上班，2 休息', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062136, 'HRM 考勤是否', 'hrm_attendance_yes_no', 0, '0 否，1 是', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062137, 'HRM 请假类型', 'hrm_attendance_leave_type', 0, '请假记录筛选与展示', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062138, 'HRM 迟到早退扣款方式', 'hrm_attendance_late_early_deduct_method', 0, '考勤组迟到早退扣款方式', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062139, 'HRM 旷工扣款方式', 'hrm_attendance_absenteeism_deduct_method', 0, '考勤组旷工扣款方式', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062141, 'HRM 缺卡扣款方式', 'hrm_attendance_misscard_deduct_method', 0, '考勤组缺卡扣款方式', 'admin', NOW(), 'admin', NOW(), b'0', NULL);

INSERT INTO `system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062150, 1, '上班打卡', '1', 'hrm_attendance_clock_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062151, 2, '下班打卡', '2', 'hrm_attendance_clock_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062160, 1, '手机端打卡', '1', 'hrm_attendance_clock_source', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062161, 2, '手工录入', '2', 'hrm_attendance_clock_source', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062170, 1, '正常', '0', 'hrm_attendance_clock_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062171, 2, '迟到', '1', 'hrm_attendance_clock_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062172, 3, '早退', '2', 'hrm_attendance_clock_status', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062173, 4, '缺卡', '3', 'hrm_attendance_clock_status', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062180, 1, '上班', '1', 'hrm_attendance_holiday_type', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062181, 2, '休息', '2', 'hrm_attendance_holiday_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062190, 1, '否', '0', 'hrm_attendance_yes_no', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062191, 2, '是', '1', 'hrm_attendance_yes_no', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062200, 1, '年假', '年假', 'hrm_attendance_leave_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062201, 2, '事假', '事假', 'hrm_attendance_leave_type', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062202, 3, '病假', '病假', 'hrm_attendance_leave_type', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062203, 4, '调休', '调休', 'hrm_attendance_leave_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062210, 1, '每月固定扣款', '1', 'hrm_attendance_late_early_deduct_method', 0, 'default', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062211, 2, '按分钟扣款', '2', 'hrm_attendance_late_early_deduct_method', 0, 'default', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062212, 3, '按次数扣款', '3', 'hrm_attendance_late_early_deduct_method', 0, 'default', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062213, 1, '按旷工天数扣款', '1', 'hrm_attendance_absenteeism_deduct_method', 0, 'default', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062214, 1, '按缺卡次数扣款', '1', 'hrm_attendance_misscard_deduct_method', 0, 'default', '', '', 'admin', NOW(), 'admin', NOW(), b'0');

INSERT INTO `hrm_attendance_group` (`id`, `name`, `open_wifi_card`, `open_point_card`, `shifts`, `rest`,
                                    `special_dates`, `points`, `wifis`, `deduct_rule`, `default_status`, `creator`,
                                    `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`) VALUES
(1, '默认考勤组', 0, 0,
 JSON_ARRAY(JSON_OBJECT('weeks', JSON_ARRAY(1, 2, 3, 4, 5),
                        'startTime', '09:00', 'endTime', '18:00',
                        'clockInStartTime', '05:00', 'clockInEndTime', '17:59',
                        'clockOutStartTime', '09:01', 'clockOutEndTime', '04:59',
                        'restStartTime', '12:00', 'restEndTime', '13:00',
                        'excludeRestTime', FALSE)),
 1, JSON_ARRAY(), JSON_ARRAY(), JSON_ARRAY(),
 JSON_OBJECT('lateMethod', 1, 'lateDeductMoney', 0,
             'earlyMethod', 1, 'earlyDeductMoney', 0,
             'absenteeismMethod', 1, 'absenteeismDeductMoney', 0,
             'misscardMethod', 1, 'misscardDeductMoney', 0), 1,
 'admin', NOW(), 'admin', NOW(), b'0', 0)
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `shifts` = VALUES(`shifts`),
`default_status` = VALUES(`default_status`);

-- 薪资管理：Wukong salary 业务表，复用 Yudao 员工、部门、权限、字典体系
CREATE TABLE IF NOT EXISTS `hrm_salary_config` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `cycle_start_day` int DEFAULT NULL COMMENT '计薪周期开始日',
  `cycle_end_day` int DEFAULT NULL COMMENT '计薪周期结束日',
  `social_security_month_type` tinyint DEFAULT NULL COMMENT '社保对应月份类型',
  `start_year` int DEFAULT NULL COMMENT '薪资启用年份',
  `start_month` int DEFAULT NULL COMMENT '薪资启用月份',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_hrm_salary_config_tenant_id` (`tenant_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 薪资配置表';

CREATE TABLE IF NOT EXISTS `hrm_salary_tax_rule` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '计税规则名称',
  `type` tinyint DEFAULT NULL COMMENT '计税类型',
  `tax_enabled` bit(1) DEFAULT NULL COMMENT '是否计税',
  `threshold` decimal(12,2) DEFAULT NULL COMMENT '起征阈值',
  `decimal_scale` int DEFAULT NULL COMMENT '小数位数',
  `cycle_type` tinyint DEFAULT NULL COMMENT '计税周期',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_salary_tax_rule_name` (`name`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 薪资计税规则表';

CREATE TABLE IF NOT EXISTS `hrm_salary_group` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '薪资组名称',
  `salary_standard` decimal(12,2) DEFAULT 21.75 COMMENT '计薪标准',
  `change_rule` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '调薪规则',
  `dept_ids` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用部门编号列表，逗号分隔',
  `employee_ids` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '适用员工编号列表，逗号分隔',
  `tax_rule_id` bigint DEFAULT NULL COMMENT '计税规则编号',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_salary_group_tax_rule_id` (`tax_rule_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 薪资组表';

CREATE TABLE IF NOT EXISTS `hrm_salary_option_template` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` int NOT NULL COMMENT '薪资项编码',
  `parent_code` int NOT NULL DEFAULT 0 COMMENT '父级编码',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '薪资项名称',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `system_flag` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否系统默认项',
  `type` tinyint NOT NULL DEFAULT 1 COMMENT '薪资项类型：0 减项，1 加项，2 计算项',
  `tax_enabled` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否计税',
  `visible` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否显示',
  `calculate_enabled` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否参与计算',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_hrm_salary_option_template_code` (`code`) USING BTREE,
  KEY `idx_hrm_salary_option_template_parent_code` (`parent_code`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 标准薪资项目录表';

CREATE TABLE IF NOT EXISTS `hrm_salary_option` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` int NOT NULL COMMENT '薪资项编码',
  `parent_code` int NOT NULL DEFAULT 0 COMMENT '父级编码',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '薪资项名称',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `system_flag` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否系统默认项',
  `template_id` bigint DEFAULT NULL COMMENT '标准薪资项目录编号',
  `type` tinyint NOT NULL DEFAULT 1 COMMENT '薪资项类型：0 减项，1 加项，2 计算项',
  `tax_enabled` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否计税',
  `visible` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否显示',
  `calculate_enabled` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否参与计算',
  `enabled` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否启用',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_hrm_salary_option_tenant_code` (`tenant_id`, `code`) USING BTREE,
  KEY `idx_hrm_salary_option_template_id` (`template_id`) USING BTREE,
  KEY `idx_hrm_salary_option_parent_code` (`parent_code`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 薪资项表';

CREATE TABLE IF NOT EXISTS `hrm_salary_employee_info` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `change_reason` tinyint DEFAULT NULL COMMENT '定薪/调薪原因',
  `effect_time` datetime DEFAULT NULL COMMENT '生效时间',
  `change_type` tinyint DEFAULT 0 COMMENT '薪资状态',
  `probation_salary` decimal(12,2) DEFAULT 0.00 COMMENT '试用期工资',
  `regular_salary` decimal(12,2) DEFAULT 0.00 COMMENT '正式工资',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `salary_options` json DEFAULT NULL COMMENT '正式薪资项',
  `probation_salary_options` json DEFAULT NULL COMMENT '试用期薪资项',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_hrm_salary_employee_info_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工薪资信息表';

CREATE TABLE IF NOT EXISTS `hrm_salary_change_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `type` tinyint DEFAULT NULL COMMENT '记录类型：1 定薪，2 调薪',
  `reason` tinyint DEFAULT NULL COMMENT '原因',
  `effect_time` datetime DEFAULT NULL COMMENT '生效时间',
  `before_total` decimal(12,2) DEFAULT 0.00 COMMENT '调整前正式薪资',
  `after_total` decimal(12,2) DEFAULT 0.00 COMMENT '调整后正式薪资',
  `probation_before_total` decimal(12,2) DEFAULT 0.00 COMMENT '调整前试用期薪资',
  `probation_after_total` decimal(12,2) DEFAULT 0.00 COMMENT '调整后试用期薪资',
  `salary_options` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci COMMENT '正式薪资项 JSON',
  `probation_salary_options` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci COMMENT '试用期薪资项 JSON',
  `status` tinyint DEFAULT 1 COMMENT '状态',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_salary_change_record_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 定薪/调薪记录表';

CREATE TABLE IF NOT EXISTS `hrm_salary_change_template` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '调薪模板编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '模板名称',
  `default_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否默认模板',
  `options` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci COMMENT '调薪项配置 JSON',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 调薪模板表';

CREATE TABLE IF NOT EXISTS `hrm_salary_month_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工资表标题',
  `year` int NOT NULL COMMENT '年份',
  `month` int NOT NULL COMMENT '月份',
  `employee_count` int DEFAULT 0 COMMENT '员工数',
  `start_time` datetime DEFAULT NULL COMMENT '周期开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '周期结束时间',
  `expected_pay_salary` decimal(12,2) DEFAULT 0.00 COMMENT '应发工资',
  `personal_tax` decimal(12,2) DEFAULT 0.00 COMMENT '个人所得税',
  `real_pay_salary` decimal(12,2) DEFAULT 0.00 COMMENT '实发工资',
  `personal_insurance_amount` decimal(12,2) DEFAULT 0.00 COMMENT '个人社保',
  `personal_provident_fund_amount` decimal(12,2) DEFAULT 0.00 COMMENT '个人公积金',
  `corporate_insurance_amount` decimal(12,2) DEFAULT 0.00 COMMENT '公司社保',
  `corporate_provident_fund_amount` decimal(12,2) DEFAULT 0.00 COMMENT '公司公积金',
  `option_headers` json DEFAULT NULL COMMENT '薪资项表头快照',
  `status` tinyint DEFAULT 5 COMMENT '核算状态',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_hrm_salary_month_record_tenant_year_month` (`tenant_id`, `year`, `month`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 月度工资表';

CREATE TABLE IF NOT EXISTS `hrm_salary_month_employee_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `month_record_id` bigint NOT NULL COMMENT '月度工资表编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `actual_work_day` decimal(10,2) DEFAULT 0.00 COMMENT '实际工作天数',
  `need_work_day` decimal(10,2) DEFAULT 0.00 COMMENT '应工作天数',
  `year` int NOT NULL COMMENT '年份',
  `month` int NOT NULL COMMENT '月份',
  `expected_pay_salary` decimal(12,2) DEFAULT 0.00 COMMENT '应发工资',
  `taxable_salary` decimal(12,2) DEFAULT 0.00 COMMENT '应税工资',
  `personal_tax` decimal(12,2) DEFAULT 0.00 COMMENT '个人所得税',
  `real_pay_salary` decimal(12,2) DEFAULT 0.00 COMMENT '实发工资',
  `option_values` json DEFAULT NULL COMMENT '薪资项值 JSON',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_salary_month_employee_record_month_record_id` (`month_record_id`) USING BTREE,
  KEY `idx_hrm_salary_month_employee_record_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工月度工资表';

CREATE TABLE IF NOT EXISTS `hrm_salary_slip_template` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '模板名称',
  `hide_empty` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否隐藏空项',
  `default_status` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否默认模板',
  `options` json NOT NULL COMMENT '工资条模板项',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 工资条模板表';

CREATE TABLE IF NOT EXISTS `hrm_salary_slip_send_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `month_record_id` bigint NOT NULL COMMENT '月度工资表编号',
  `employee_count` int DEFAULT 0 COMMENT '工资表人数',
  `send_employee_count` int DEFAULT 0 COMMENT '发放人数',
  `year` int NOT NULL COMMENT '年份',
  `month` int NOT NULL COMMENT '月份',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_salary_slip_send_record_month_record_id` (`month_record_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 工资条发放记录表';

CREATE TABLE IF NOT EXISTS `hrm_salary_slip` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `send_record_id` bigint NOT NULL COMMENT '工资条发放记录编号',
  `month_employee_record_id` bigint NOT NULL COMMENT '员工月度工资记录编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `year` int NOT NULL COMMENT '年份',
  `month` int NOT NULL COMMENT '月份',
  `read_status` tinyint DEFAULT 0 COMMENT '阅读状态',
  `real_pay_salary` decimal(12,2) DEFAULT 0.00 COMMENT '实发工资',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `options` json NOT NULL COMMENT '工资条项',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_salary_slip_send_record_id` (`send_record_id`) USING BTREE,
  KEY `idx_hrm_salary_slip_month_employee_record_id` (`month_employee_record_id`) USING BTREE,
  KEY `idx_hrm_salary_slip_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 工资条表';

-- 薪资菜单
-- 旧薪资设置页 6931 调整为父菜单后，将原角色权限迁移到新的计薪设置页 6939
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `legacy`.`role_id`, 6939, 'admin', NOW(), 'admin', NOW(), b'0', `legacy`.`tenant_id`
FROM `system_role_menu` `legacy`
         INNER JOIN `system_menu` `menu`
                    ON `menu`.`id` = 6931 AND `menu`.`component` = 'hrm/salary/config/index'
WHERE `legacy`.`menu_id` = 6931
  AND `legacy`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `existing`
                  WHERE `existing`.`role_id` = `legacy`.`role_id`
                    AND `existing`.`menu_id` = 6939
                    AND `existing`.`tenant_id` = `legacy`.`tenant_id`
                    AND `existing`.`deleted` = b'0');
DELETE FROM `system_menu` WHERE `id` BETWEEN 6900 AND 6939;
DELETE FROM `system_menu` WHERE `id` BETWEEN 7130 AND 7134;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(6900, '薪资管理', '', 1, 50, 6800, 'salary', 'ep:money', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6901, '月度工资表', 'hrm:salary:month-record:query', 2, 10, 6900, 'month-record', 'ep:document', 'hrm/salary/month-record/index', 'HrmSalaryMonthRecord', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6902, '月度工资表查询', 'hrm:salary:month-record:query', 3, 1, 6901, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6903, '月度工资表新增', 'hrm:salary:month-record:create', 3, 2, 6901, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6904, '月度工资表修改', 'hrm:salary:month-record:update', 3, 3, 6901, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6905, '月度工资表删除', 'hrm:salary:month-record:delete', 3, 4, 6901, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6906, '月度工资表核算', 'hrm:salary:month-record:compute', 3, 5, 6901, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6907, '薪资档案', 'hrm:salary:employee-info:query', 2, 30, 6900, 'employee-info', 'ep:collection', 'hrm/salary/employee-info/index', 'HrmSalaryEmployeeInfo', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6908, '薪资档案查询', 'hrm:salary:employee-info:query', 3, 1, 6907, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6909, '定薪调薪', 'hrm:salary:employee-info:update', 3, 2, 6907, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6910, '调薪记录删除', 'hrm:salary:change-record:delete', 3, 3, 6907, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6937, '定薪调薪导入', 'hrm:salary:employee-info:import', 3, 5, 6907, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6911, '发放记录', 'hrm:salary:slip:query', 2, 40, 6900, 'slip', 'ep:tickets', 'hrm/salary/slip/send-record/index', 'HrmSalarySlipSendRecord', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6912, '工资条查询', 'hrm:salary:slip:query', 3, 1, 6911, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6913, '工资条发放', 'hrm:salary:slip:create', 3, 2, 6911, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6914, '工资条修改', 'hrm:salary:slip:update', 3, 3, 6911, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6915, '工资条删除', 'hrm:salary:slip:delete', 3, 4, 6911, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6916, '薪资组设置', 'hrm:salary:group:query', 2, 10, 6931, 'group', 'ep:office-building', 'hrm/salary/config/group/index', 'HrmSalaryGroup', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6917, '薪资组查询', 'hrm:salary:group:query', 3, 1, 6916, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6918, '薪资组新增', 'hrm:salary:group:create', 3, 2, 6916, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6919, '薪资组修改', 'hrm:salary:group:update', 3, 3, 6916, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6920, '薪资组删除', 'hrm:salary:group:delete', 3, 4, 6916, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6921, '工资表设置', 'hrm:salary:option:query', 2, 40, 6931, 'option', 'ep:grid', 'hrm/salary/config/option/index', 'HrmSalaryOption', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6922, '薪资项查询', 'hrm:salary:option:query', 3, 1, 6921, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6923, '薪资项新增', 'hrm:salary:option:create', 3, 2, 6921, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6924, '薪资项修改', 'hrm:salary:option:update', 3, 3, 6921, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6925, '薪资项删除', 'hrm:salary:option:delete', 3, 4, 6921, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6926, '计税规则', 'hrm:salary:tax-rule:query', 2, 20, 6931, 'tax-rule', 'ep:coin', 'hrm/salary/config/tax-rule/index', 'HrmSalaryTaxRule', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6927, '计税规则查询', 'hrm:salary:tax-rule:query', 3, 1, 6926, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6928, '计税规则新增', 'hrm:salary:tax-rule:create', 3, 2, 6926, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6929, '计税规则修改', 'hrm:salary:tax-rule:update', 3, 3, 6926, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6930, '计税规则删除', 'hrm:salary:tax-rule:delete', 3, 4, 6926, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6931, '薪资设置', '', 1, 50, 6900, 'config', 'ep:setting', NULL, 'HrmSalaryConfig', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6939, '计薪设置', 'hrm:salary:config:query', 2, 30, 6931, 'config', 'ep:calendar', 'hrm/salary/config/config/index', 'HrmSalaryConfigConfig', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6932, '薪资设置查询', 'hrm:salary:config:query', 3, 1, 6939, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6933, '薪资设置修改', 'hrm:salary:config:update', 3, 2, 6939, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6934, '历史工资表', 'hrm:salary:month-record:query', 2, 20, 6900, 'history', 'ep:histogram', 'hrm/salary/month-record/history/index', 'HrmSalaryHistory', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6935, '历史工资表查询', 'hrm:salary:month-record:query', 3, 1, 6934, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 菜单：HRM / 薪资管理 / 薪资设置 / 调薪模板
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(7130, '调薪模板', 'hrm:salary:change-template:query', 2, 50, 6931, 'change-template', 'ep:document-copy', 'hrm/salary/config/change-template/index', 'HrmSalaryChangeTemplate', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7131, '调薪模板查询', 'hrm:salary:change-template:query', 3, 1, 7130, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7132, '调薪模板新增', 'hrm:salary:change-template:create', 3, 2, 7130, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7133, '调薪模板修改', 'hrm:salary:change-template:update', 3, 3, 7130, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7134, '调薪模板删除', 'hrm:salary:change-template:delete', 3, 4, 7130, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 为已有薪资设置权限的普通角色补齐新增父菜单
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `child`.`role_id`, 6931, 'admin', NOW(), 'admin', NOW(), b'0', `child`.`tenant_id`
FROM `system_role_menu` `child`
WHERE (`child`.`menu_id` BETWEEN 6916 AND 6930
       OR `child`.`menu_id` BETWEEN 6932 AND 6933
       OR `child`.`menu_id` = 6939
       OR `child`.`menu_id` BETWEEN 7130 AND 7134)
  AND `child`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `parent`
                  WHERE `parent`.`role_id` = `child`.`role_id`
                    AND `parent`.`menu_id` = 6931
                    AND `parent`.`tenant_id` = `child`.`tenant_id`
                    AND `parent`.`deleted` = b'0');

-- 薪资字典
DELETE FROM `system_dict_data`
WHERE `dict_type` IN (
  'hrm_salary_change_reason',
  'hrm_salary_change_type',
  'hrm_salary_change_record_status',
  'hrm_salary_month_status',
  'hrm_salary_tax_type',
  'hrm_salary_option_type',
  'hrm_salary_slip_read_status',
  'hrm_salary_yes_no'
);
DELETE FROM `system_dict_type`
WHERE `type` IN (
  'hrm_salary_change_reason',
  'hrm_salary_change_type',
  'hrm_salary_change_record_status',
  'hrm_salary_month_status',
  'hrm_salary_tax_type',
  'hrm_salary_option_type',
  'hrm_salary_slip_read_status',
  'hrm_salary_yes_no'
);

INSERT INTO `system_dict_type` (`id`, `name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES
(1062300, 'HRM 薪资调整原因', 'hrm_salary_change_reason', 0, '定薪/调薪原因', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062301, 'HRM 员工薪资状态', 'hrm_salary_change_type', 0, '0 未定薪，1 已定薪，2 已调薪', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062302, 'HRM 薪资调整记录状态', 'hrm_salary_change_record_status', 0, '0 待生效，1 生效，2 已取消', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062303, 'HRM 工资表状态', 'hrm_salary_month_status', 0, '5 待核算，11 已核算，10 历史', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062304, 'HRM 薪资计税类型', 'hrm_salary_tax_type', 0, '计税规则类型', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062305, 'HRM 薪资项类型', 'hrm_salary_option_type', 0, '0 减项，1 加项，2 计算项', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062306, 'HRM 工资条阅读状态', 'hrm_salary_slip_read_status', 0, '0 未读，1 已读', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062307, 'HRM 薪资是否', 'hrm_salary_yes_no', 0, '0 否，1 是', 'admin', NOW(), 'admin', NOW(), b'0', NULL);

INSERT INTO `system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062300, 1, '入职定薪', '0', 'hrm_salary_change_reason', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062301, 2, '入职核定', '1', 'hrm_salary_change_reason', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062302, 3, '转正', '2', 'hrm_salary_change_reason', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062303, 4, '晋升', '3', 'hrm_salary_change_reason', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062304, 5, '调动', '4', 'hrm_salary_change_reason', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062305, 6, '年中调薪', '5', 'hrm_salary_change_reason', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062306, 7, '年度调薪', '6', 'hrm_salary_change_reason', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062307, 8, '特别调薪', '7', 'hrm_salary_change_reason', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062308, 9, '其他', '8', 'hrm_salary_change_reason', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062310, 1, '未定薪', '0', 'hrm_salary_change_type', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062311, 2, '已定薪', '1', 'hrm_salary_change_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062312, 3, '已调薪', '2', 'hrm_salary_change_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062319, 1, '待生效', '0', 'hrm_salary_change_record_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062320, 2, '生效', '1', 'hrm_salary_change_record_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062321, 3, '已取消', '2', 'hrm_salary_change_record_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062330, 1, '待核算', '5', 'hrm_salary_month_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062331, 2, '已核算', '11', 'hrm_salary_month_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062332, 3, '历史工资表', '10', 'hrm_salary_month_status', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062340, 1, '工资薪金所得税', '1', 'hrm_salary_tax_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062341, 2, '劳务报酬所得税', '2', 'hrm_salary_tax_type', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062342, 3, '不计税', '3', 'hrm_salary_tax_type', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062350, 1, '减项', '0', 'hrm_salary_option_type', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062351, 2, '加项', '1', 'hrm_salary_option_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062352, 3, '计算项', '2', 'hrm_salary_option_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062360, 1, '未读', '0', 'hrm_salary_slip_read_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062361, 2, '已读', '1', 'hrm_salary_slip_read_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062370, 1, '否', '0', 'hrm_salary_yes_no', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062371, 2, '是', '1', 'hrm_salary_yes_no', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0');

INSERT INTO `system_notify_template` (`id`, `name`, `code`, `nickname`, `content`, `type`, `params`, `status`, `remark`,
                                      `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062140, '工资条发放通知', 'hrm_salary_slip_sent', 'HRM',
 '您的 {year} 年 {month} 月工资条已发放，实发工资为 {realSalary} 元，请前往“我的工资条”查看。', 2,
 '["employeeName","year","month","realSalary"]', 0, '通知已绑定后台账号的员工',
 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `content` = VALUES(`content`), `params` = VALUES(`params`),
                        `status` = VALUES(`status`), `remark` = VALUES(`remark`), `deleted` = b'0';

INSERT INTO `hrm_salary_option_template` (`code`, `parent_code`, `name`, `remark`, `system_flag`, `type`, `tax_enabled`, `visible`, `calculate_enabled`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(10, 0, '基本工资', NULL, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(10101, 10, '基本工资', '劳动合同中约定的标准工资。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(10102, 10, '岗位工资', '根据岗位、责任、技能要求等，不同岗位，工资不同。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(10103, 10, '职务工资', '根据职务高低、业务技术水平等因素的不同，工资不同，随职务变动而变动。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(20, 0, '津补贴', '企业给员工提供的福利', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(20101, 20, '住房补贴', '为职工解决住房问题而给予的补贴资助。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(20102, 20, '高温津贴', '用人单位安排劳动者在高温天气下工作，当温度高于33℃，应支付高温补贴。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(20103, 20, '交通补贴', '企业按月按标准支付的交通补贴', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(20104, 20, '餐补', '企业不统一供餐，而是按月按标准支付的午饭或晚餐补贴', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(30, 0, '浮动工资', '浮动工资需要在每月算薪前手工录入', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(30101, 30, '绩效工资', '以员工的实际劳动成果或表现为考核标准，支付一定的奖励工资。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(40, 0, '奖金', NULL, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(40101, 40, '季度奖', '对于表现优秀的员工，按季度给予一定的奖励工资。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(40102, 40, '全勤奖', '对于按公司规定到岗工作，未出现任何迟到、早退的员工给予的奖励，一般以月度为考核期限。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(40103, 40, '推荐奖', '企业在招揽人才的过程中，对推荐人才并顺利入职的内部员工，给予的奖励工资。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(50, 0, '提成工资', NULL, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(50101, 50, '销售提成', '对于销售或业务人员，通常按照一定的比例，企业和员工之间对盈利进行分成。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(60, 0, '计件工资', NULL, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(60101, 60, '计件工资', '根据职工完成的劳动数量和按事先规定的计件单价计算和支付的工资。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(70, 0, '计时工资', NULL, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(70101, 70, '计时工资', '根据职工的工作时间,按照工资标准、等级计算和支付的工资', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(80, 0, '工龄/司龄工资', NULL, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(80101, 80, '工龄工资', '企业按照员工的工作年数，即员工的工作经验和劳动贡献的积累给予的经济补偿。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(80102, 80, '司龄工资', '司龄工资是按照劳动者在在公司做的时间的长短进行相应工资的计算。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(90, 0, '职称工资', NULL, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(90101, 90, '职称工资', '工资高低与职称挂钩，职称越高，工资越高。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(90102, 90, '技能工资', '以员工个人所掌握的知识、技术和所具备的能力为基础来进行工资报酬的支付。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(90103, 90, '学历工资', '根据员工在教育机构取得的学历而给予适当的津贴。', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(100, 0, '代扣代缴', '公司代替个人缴纳的费用，如个人社保、个人公积金。该类别下的薪酬项，将从应纳税所得额中扣除，影响个税计算', 0, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(100101, 100, '个人社保', '社保中个人缴纳的部分', 0, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(100102, 100, '个人公积金', '公积金中个人缴纳的部分', 0, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(110, 0, '企业社保', '该类别下的薪酬项，不参与工资计算，只参与企业成本统计或社保成本分析', 0, 1, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(110101, 110, '企业社保', '企业承担的社保费用', 0, 1, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(120, 0, '企业公积金', '该类别下的薪酬项，不参与工资计算，只参与企业成本统计或社保成本分析', 0, 1, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(120101, 120, '企业公积金', '企业承担的公积金费用', 0, 1, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(130, 0, '税前补发', '税前补发，与该月的工资一起发放，需参与计税', 0, 1, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(130101, 130, '税前补发', '如上月漏发，这月补发的工资', 0, 1, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(140, 0, '税前补扣', '税前从该月的工资中补扣的金额，会影响本月的应税工资总额', 0, 0, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(140101, 140, '税前补扣', '如上月未扣，这月补扣的扣款；', 0, 0, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(150, 0, '税后补发', '税后补发，不参与该月工资计算，会影响当月的实际所得', 0, 1, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(150101, 150, '税后补发', '其它税后补发', 0, 1, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(160, 0, '税后补扣', '从税后的工资中补扣的款项，不参与该月的工资计税', 0, 0, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(160101, 160, '党费', '向党组织交纳的用于党的事业和党的活动的经费，由公司代收。', 0, 0, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(160102, 160, '工会费', '员工缴纳的，工会组织开展各项活动所需要的费用', 0, 0, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(160103, 160, '补充医疗', '企业在基本医疗保险的基础上，为员工缴纳的额外补充医疗保险。', 0, 0, 0, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(170, 0, '特殊计税项', '其它里的科目不参与工资计算，但要计税', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(170101, 170, '商业保险金', '商业保险金不参与计算，但要计税', 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(180, 0, '加班工资', '公司按员工加班时长计算的加班报酬', 1, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(180101, 180, '加班工资', '按一定的比例，按加班时长计算加班工资', 1, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(190, 0, '考勤扣款明细', NULL, 1, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(190101, 190, '迟到扣款', '员工无故迟到，需扣除一定的工资作为惩戒', 1, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(190102, 190, '早退扣款', '员工无故早退，需扣除一定的工资作为惩戒', 1, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(190103, 190, '旷工扣款', '员工无故旷工，需扣除一定的工资作为惩戒', 1, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(190104, 190, '假期扣款', '员工因请事假、病假等，工作日未能到岗，需扣除一定的工资', 1, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(190105, 190, '缺卡扣款', '员工无故缺卡，需扣除一定的金额作为惩戒', 1, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(190106, 190, '综合扣款', '按月累计迟到和早退时长或次数，计算的考勤扣款金额', 1, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0'),
(200, 0, '考勤扣款合计', NULL, 1, 0, 1, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(200101, 200, '考勤扣款合计', '迟到、早退、旷工、缺卡、请假等6中异常考勤的扣款合计', 1, 0, 1, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(210, 0, '应发工资', NULL, 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(210101, 210, '应发工资', '应发工资=员工工资总额-请假扣款-考勤扣款等', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(220, 0, '应税工资', NULL, 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(220101, 220, '应税工资', '应税工资=应发工资-个人社保-个人公积金-每月减除费用', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(230, 0, '个人所得税', NULL, 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(230101, 230, '个人所得税', '根据个税计算规则，计算的每月应缴纳个税', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(240, 0, '实发工资', NULL, 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(240101, 240, '实发工资', '员工每月获得的实际收入。', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(250, 0, '上月个税累计信息', '上月个税累计信息，将影响当月个税的计算。与税务系统不一致时可手动调整', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(250101, 250, '累计收入额（截至上月）', '同一个纳税年度内，员工在该企业累计至上个月份的收入额（收入额=应发工资-税后补发+其它）', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(250102, 250, '累计减除费用（截至上月）', '同一个纳税年度内，员工在该企业累计至上一个月份的基本减除，按5000每月扣除标准计算', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(250103, 250, '累计专项扣除（截至上月）', '同一个纳税年度内，员工在该企业累计至上个月份的个人社保费用、个人公积金等费用', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(250105, 250, '累计已预缴税额', '同一个纳税年度内，员工在该企业累计至上个月份（含）的累计已缴纳个税', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(260, 0, '个税专项附加扣除累计', '个税抵扣项目，将影响个税的计算', 1, 0, 1, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(260101, 260, '累计子女教育', '同一个纳税年度内，员工在该企业累计至当前月份的子女教育扣除', 1, 0, 1, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(260102, 260, '累计住房租金', '同一个纳税年度内，员工在该企业累计至当前月份的住房租金扣除', 1, 0, 1, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(260103, 260, '累计住房贷款利息', '同一个纳税年度内，员工在该企业累计至当前月份的住房贷款利息扣除', 1, 0, 1, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(260104, 260, '累计赡养老人', '同一个纳税年度内，员工在该企业累计至当前月份的赡养老人扣除', 1, 0, 1, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(260105, 260, '累计继续教育', '同一个纳税年度内，员工在该企业累计至当前月份的继续教育扣除', 1, 0, 1, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(270, 0, '个税累计信息', '使用累计预扣法计算个税时，需要使用的个税累计信息', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(270101, 270, '累计收入额', '同一个纳税年度内，员工在该企业累计至当前月份的收入额（收入额=应发工资-税后补发+其它）', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(270102, 270, '累计减除费用', '同一个纳税年度内，员工在该企业累计至当前月份的基本减除，按5000每月扣除标准计算', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(270103, 270, '累计专项扣除', '同一个纳税年度内，员工在该企业累计至当前月份的个人社保、个人公积金等费用', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(270104, 270, '累计专项附加扣除', '同一个纳税年度内，员工在该企业累计至当前月份的五项专项附加扣除合计', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(270105, 270, '累计应纳税所得额', '同一个纳税年度内，员工在该企业累计至当前月份的应税工资', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0'),
(270106, 270, '累计应纳税额', '同一个纳税年度内，员工在该企业累计至当前月份的累计应缴个税', 1, 2, 0, 1, 0, 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `parent_code` = VALUES(`parent_code`), `name` = VALUES(`name`),
                        `remark` = VALUES(`remark`), `system_flag` = VALUES(`system_flag`),
                        `type` = VALUES(`type`), `tax_enabled` = VALUES(`tax_enabled`),
                        `visible` = VALUES(`visible`), `calculate_enabled` = VALUES(`calculate_enabled`),
                        `deleted` = b'0';

INSERT INTO `hrm_salary_tax_rule` (`id`, `name`, `type`, `tax_enabled`, `threshold`, `decimal_scale`, `cycle_type`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`) VALUES
(1, '工资薪金所得税', 1, b'1', 5000.00, 2, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(2, '劳务报酬所得税', 2, b'1', 800.00, 2, NULL, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(3, '不计税', 3, b'0', 0.00, NULL, NULL, 'admin', NOW(), 'admin', NOW(), b'0', 0)
ON DUPLICATE KEY UPDATE `id` = VALUES(`id`);

INSERT INTO `hrm_salary_option` (`id`, `code`, `parent_code`, `name`, `remark`, `system_flag`, `type`, `tax_enabled`, `visible`, `calculate_enabled`, `enabled`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`) VALUES
(1, 10, 0, '基本工资', '', 0, 1, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(2, 10101, 10, '基本工资', '', 0, 1, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(3, 10102, 10, '岗位工资', '', 0, 1, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(4, 20, 0, '津补贴', '', 0, 1, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(5, 20104, 20, '餐补', '', 0, 1, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(6, 180, 0, '加班工资', '', 1, 1, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(7, 180101, 180, '加班工资', '', 1, 1, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(8, 190, 0, '考勤扣款明细', '', 1, 0, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(9, 190101, 190, '迟到扣款', '', 1, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(10, 190102, 190, '早退扣款', '', 1, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(11, 190103, 190, '旷工扣款', '', 1, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(12, 190104, 190, '假期扣款', '', 1, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(13, 190105, 190, '缺卡扣款', '', 1, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(14, 190106, 190, '综合扣款', '', 1, 0, 1, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(15, 200, 0, '考勤扣款合计', '', 1, 0, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(16, 200101, 200, '考勤扣款合计', '', 1, 0, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(30, 100, 0, '代扣代缴', '', 0, 0, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(31, 100101, 100, '个人社保', '', 0, 0, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(32, 100102, 100, '个人公积金', '', 0, 0, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(33, 210, 0, '应发工资', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(34, 210101, 210, '应发工资', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(35, 220, 0, '应税工资', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(36, 220101, 220, '应税工资', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(37, 230, 0, '个人所得税', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(38, 230101, 230, '个人所得税', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(39, 240, 0, '实发工资', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(40, 240101, 240, '实发工资', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(19, 250, 0, '上月个税累计', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(20, 250101, 250, '累计收入额（截至上月）', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(21, 250102, 250, '累计减除费用（截至上月）', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(22, 250103, 250, '累计专项扣除（截至上月）', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(23, 250105, 250, '累计已预缴税额', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(24, 260, 0, '专项附加扣除', '', 1, 0, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(25, 260101, 260, '累计子女教育', '', 1, 0, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(26, 260102, 260, '累计住房租金', '', 1, 0, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(27, 260103, 260, '累计住房贷款利息', '', 1, 0, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(28, 260104, 260, '累计赡养老人', '', 1, 0, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(29, 260105, 260, '累计继续教育', '', 1, 0, 1, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(41, 270, 0, '本月个税累计', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(42, 270101, 270, '累计收入额', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(43, 270102, 270, '累计减除费用', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(44, 270103, 270, '累计专项扣除', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(45, 270104, 270, '累计专项附加扣除', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(46, 270105, 270, '累计应纳税所得额', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0),
(47, 270106, 270, '累计应纳税额', '', 1, 2, 0, 1, 0, 1, 'admin', NOW(), 'admin', NOW(), b'0', 0)
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `parent_code` = VALUES(`parent_code`),
                        `system_flag` = VALUES(`system_flag`), `type` = VALUES(`type`),
                        `tax_enabled` = VALUES(`tax_enabled`), `calculate_enabled` = VALUES(`calculate_enabled`),
                        `enabled` = VALUES(`enabled`);

UPDATE `hrm_salary_option` salary_option
    INNER JOIN `hrm_salary_option_template` template ON template.`code` = salary_option.`code`
        AND template.`deleted` = b'0'
SET salary_option.`template_id` = template.`id`;

INSERT INTO `hrm_salary_option` (`template_id`, `code`, `parent_code`, `name`, `remark`, `system_flag`,
                                 `type`, `tax_enabled`, `visible`, `calculate_enabled`, `enabled`,
                                 `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT template.`id`, template.`code`, template.`parent_code`, template.`name`, template.`remark`,
       template.`system_flag`, template.`type`, template.`tax_enabled`, template.`visible`,
       template.`calculate_enabled`, b'1', 'admin', NOW(), 'admin', NOW(), b'0', 0
FROM `hrm_salary_option_template` template
WHERE template.`deleted` = b'0'
ON DUPLICATE KEY UPDATE `template_id` = VALUES(`template_id`), `name` = VALUES(`name`),
                        `parent_code` = VALUES(`parent_code`), `system_flag` = VALUES(`system_flag`),
                        `type` = VALUES(`type`), `tax_enabled` = VALUES(`tax_enabled`),
                        `visible` = VALUES(`visible`), `calculate_enabled` = VALUES(`calculate_enabled`),
                        `enabled` = b'1', `deleted` = b'0';

INSERT INTO `hrm_salary_change_template` (`id`, `name`, `default_status`, `options`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`) VALUES
(1, '默认调薪模板', b'1', '[{"name":"基本工资","code":10101},{"name":"岗位工资","code":10102},{"name":"餐补","code":20104}]', 'admin', NOW(), 'admin', NOW(), b'0', 1)
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `default_status` = VALUES(`default_status`), `options` = VALUES(`options`);

INSERT INTO `hrm_salary_slip_template` (`id`, `name`, `hide_empty`, `default_status`, `options`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`) VALUES
(1, '默认工资条模板', b'0', b'1', '[{"name":"基本工资","type":2,"code":10101,"remark":"","hidden":false,"sort":10101,"children":[]},{"name":"岗位工资","type":2,"code":10102,"remark":"","hidden":false,"sort":10102,"children":[]},{"name":"应发工资","type":2,"code":210101,"remark":"","hidden":false,"sort":210101,"children":[]},{"name":"个人所得税","type":2,"code":230101,"remark":"","hidden":false,"sort":230101,"children":[]},{"name":"实发工资","type":2,"code":240101,"remark":"","hidden":false,"sort":240101,"children":[]}]', 'admin', NOW(), 'admin', NOW(), b'0', 0)
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `default_status` = VALUES(`default_status`), `options` = VALUES(`options`);

CREATE TABLE IF NOT EXISTS `hrm_insurance_scheme` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '方案名称',
  `area_id` int DEFAULT NULL COMMENT '参保地区编号',
  `household_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '户籍类型',
  `type` tinyint NOT NULL COMMENT '方案类型：1 比例，2 金额',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_insurance_scheme_name` (`name`) USING BTREE,
  KEY `idx_hrm_insurance_scheme_area_id` (`area_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 社保方案表';

CREATE TABLE IF NOT EXISTS `hrm_insurance_scheme_project` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `scheme_id` bigint NOT NULL COMMENT '方案编号',
  `type` tinyint NOT NULL COMMENT '项目类型',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '项目名称',
  `base_amount` decimal(12,2) DEFAULT 0.00 COMMENT '缴纳基数',
  `corporate_rate` decimal(10,2) DEFAULT 0.00 COMMENT '公司比例',
  `personal_rate` decimal(10,2) DEFAULT 0.00 COMMENT '个人比例',
  `corporate_amount` decimal(12,2) DEFAULT 0.00 COMMENT '公司金额',
  `personal_amount` decimal(12,2) DEFAULT 0.00 COMMENT '个人金额',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_insurance_scheme_project_scheme_id` (`scheme_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 社保方案项目表';

CREATE TABLE IF NOT EXISTS `hrm_insurance_employee_info` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `first_social_security` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否首次参保',
  `first_accumulation_fund` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否首次缴纳公积金',
  `social_security_number` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '社保账号',
  `accumulation_fund_number` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '公积金账号',
  `social_security_start_month` datetime DEFAULT NULL COMMENT '参保开始月',
  `scheme_id` bigint DEFAULT NULL COMMENT '默认社保方案编号',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_insurance_employee_info_employee_id` (`employee_id`) USING BTREE,
  KEY `idx_hrm_insurance_employee_info_scheme_id` (`scheme_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工参保信息表';

CREATE TABLE IF NOT EXISTS `hrm_employee_salary_card` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `bank_card_number` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '银行卡号',
  `bank_area_id` int DEFAULT NULL COMMENT '开户地区编号',
  `bank_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '银行名称',
  `bank_branch_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '开户支行名称',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_employee_salary_card_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工工资卡表';

CREATE TABLE IF NOT EXISTS `hrm_insurance_month_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '标题',
  `year` int NOT NULL COMMENT '年份',
  `month` int NOT NULL COMMENT '月份',
  `insured_employee_count` int DEFAULT 0 COMMENT '参保人数',
  `stopped_employee_count` int DEFAULT 0 COMMENT '停保人数',
  `status` tinyint DEFAULT 0 COMMENT '状态：0 未归档，1 已归档',
  `personal_insurance_amount` decimal(12,2) DEFAULT 0.00 COMMENT '个人社保',
  `personal_provident_fund_amount` decimal(12,2) DEFAULT 0.00 COMMENT '个人公积金',
  `corporate_insurance_amount` decimal(12,2) DEFAULT 0.00 COMMENT '公司社保',
  `corporate_provident_fund_amount` decimal(12,2) DEFAULT 0.00 COMMENT '公司公积金',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_insurance_month_record_year_month` (`year`, `month`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 月度社保表';

CREATE TABLE IF NOT EXISTS `hrm_insurance_month_employee_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `month_record_id` bigint NOT NULL COMMENT '月度社保表编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `scheme_id` bigint DEFAULT NULL COMMENT '社保方案编号',
  `year` int NOT NULL COMMENT '年份',
  `month` int NOT NULL COMMENT '月份',
  `personal_insurance_amount` decimal(12,2) DEFAULT 0.00 COMMENT '个人社保',
  `personal_provident_fund_amount` decimal(12,2) DEFAULT 0.00 COMMENT '个人公积金',
  `corporate_insurance_amount` decimal(12,2) DEFAULT 0.00 COMMENT '公司社保',
  `corporate_provident_fund_amount` decimal(12,2) DEFAULT 0.00 COMMENT '公司公积金',
  `status` tinyint DEFAULT 1 COMMENT '参保状态：0 停保，1 正常',
  `projects` json NOT NULL COMMENT '参保项目快照',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_insurance_month_employee_record_month_record_id` (`month_record_id`) USING BTREE,
  KEY `idx_hrm_insurance_month_employee_record_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工月度社保记录表';

-- 社保菜单
DELETE FROM `system_role_menu` WHERE `menu_id` IN (6946, 6947, 6948, 6949);
DELETE FROM `system_menu` WHERE `id` BETWEEN 6940 AND 6979;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(6940, '社保管理', '', 1, 40, 6800, 'insurance', 'ep:umbrella', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6941, '社保表', 'hrm:insurance:month-record:query', 2, 10, 6940, 'month-record', 'ep:document', 'hrm/insurance/month-record/index', 'HrmInsuranceMonthRecord', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6942, '社保表查询', 'hrm:insurance:month-record:query', 3, 1, 6941, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6943, '社保表新增', 'hrm:insurance:month-record:create', 3, 2, 6941, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6944, '社保表修改', 'hrm:insurance:month-record:update', 3, 3, 6941, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6945, '社保表删除', 'hrm:insurance:month-record:delete', 3, 4, 6941, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6946, '员工参保信息查询', 'hrm:insurance:employee-info:query', 3, 20, 6802, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6947, '员工参保信息修改', 'hrm:insurance:employee-info:update', 3, 21, 6802, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6958, '社保配置', '', 1, 20, 6940, 'config', 'ep:setting', NULL, 'HrmInsuranceConfig', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6950, '社保方案', 'hrm:insurance:scheme:query', 2, 10, 6958, 'scheme', 'ep:set-up', 'hrm/insurance/scheme/index', 'HrmInsuranceScheme', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6951, '社保方案查询', 'hrm:insurance:scheme:query', 3, 1, 6950, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6952, '社保方案新增', 'hrm:insurance:scheme:create', 3, 2, 6950, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6953, '社保方案修改', 'hrm:insurance:scheme:update', 3, 3, 6950, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6954, '社保方案删除', 'hrm:insurance:scheme:delete', 3, 4, 6950, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 为已有社保方案权限的普通角色补齐父菜单
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `child`.`role_id`, 6958, 'admin', NOW(), 'admin', NOW(), b'0', `child`.`tenant_id`
FROM `system_role_menu` `child`
WHERE `child`.`menu_id` BETWEEN 6950 AND 6954
  AND `child`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `parent`
                  WHERE `parent`.`role_id` = `child`.`role_id`
                    AND `parent`.`menu_id` = 6958
                    AND `parent`.`tenant_id` = `child`.`tenant_id`
                    AND `parent`.`deleted` = b'0');

-- 社保字典；同时清理已废弃的 hrm_insurance_yes_no，布尔字段复用 infra_boolean_string
DELETE FROM `system_dict_data`
WHERE `dict_type` IN (
  'hrm_insurance_scheme_type',
  'hrm_insurance_project_type',
  'hrm_insurance_month_status',
  'hrm_insurance_emp_status',
  'hrm_insurance_yes_no'
);
DELETE FROM `system_dict_type`
WHERE `type` IN (
  'hrm_insurance_scheme_type',
  'hrm_insurance_project_type',
  'hrm_insurance_month_status',
  'hrm_insurance_emp_status',
  'hrm_insurance_yes_no'
);

INSERT INTO `system_dict_type` (`id`, `name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES
(1062400, 'HRM 社保方案类型', 'hrm_insurance_scheme_type', 0, '1 比例，2 金额', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062401, 'HRM 社保项目类型', 'hrm_insurance_project_type', 0, '社保/公积金项目类型', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062402, 'HRM 社保表状态', 'hrm_insurance_month_status', 0, '0 未归档，1 已归档', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062403, 'HRM 参保状态', 'hrm_insurance_emp_status', 0, '0 停保，1 正常', 'admin', NOW(), 'admin', NOW(), b'0', NULL);

INSERT INTO `system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062400, 1, '比例', '1', 'hrm_insurance_scheme_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062401, 2, '金额', '2', 'hrm_insurance_scheme_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062410, 1, '养老保险', '1', 'hrm_insurance_project_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062411, 2, '医疗保险', '2', 'hrm_insurance_project_type', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062412, 3, '失业保险', '3', 'hrm_insurance_project_type', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062413, 4, '工伤保险', '4', 'hrm_insurance_project_type', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062414, 5, '生育保险', '5', 'hrm_insurance_project_type', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062415, 6, '补充大病医疗', '6', 'hrm_insurance_project_type', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062416, 7, '补充养老', '7', 'hrm_insurance_project_type', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062417, 8, '残保金', '8', 'hrm_insurance_project_type', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062418, 9, '社保自定义', '9', 'hrm_insurance_project_type', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062419, 10, '公积金', '10', 'hrm_insurance_project_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062420, 11, '公积金自定义', '11', 'hrm_insurance_project_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062430, 1, '未归档', '0', 'hrm_insurance_month_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062431, 2, '已归档', '1', 'hrm_insurance_month_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062440, 1, '停保', '0', 'hrm_insurance_emp_status', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062441, 2, '正常', '1', 'hrm_insurance_emp_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0');

INSERT INTO `system_notify_template` (`id`, `name`, `code`, `nickname`, `content`, `type`, `params`, `status`, `remark`,
                                      `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062450, '月度社保表生成通知', 'hrm_insurance_month_record_created', 'HRM',
 '您的 {year} 年 {month} 月社保记录已生成，请前往“我的社保”查看。', 2,
 '["year","month"]', 0, '通知已绑定后台账号的员工',
 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `content` = VALUES(`content`), `params` = VALUES(`params`),
                        `status` = VALUES(`status`), `remark` = VALUES(`remark`), `deleted` = b'0';

INSERT INTO `system_notify_template` (`id`, `name`, `code`, `nickname`, `content`, `type`, `params`, `status`, `remark`,
                                      `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062460, '绩效待办通知', 'hrm_performance_task_pending', 'HRM',
 '绩效计划【{planName}】有一项【{stageName}】任务待处理，请及时处理。', 2,
 '["planName","stageName"]', 0, '通知已绑定后台账号的绩效阶段处理人',
 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `content` = VALUES(`content`), `params` = VALUES(`params`),
                        `status` = VALUES(`status`), `remark` = VALUES(`remark`), `deleted` = b'0';

INSERT INTO `system_notify_template` (`id`, `name`, `code`, `nickname`, `content`, `type`, `params`, `status`, `remark`,
                                      `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062461, '绩效处理结果通知', 'hrm_performance_process_result', 'HRM',
 '绩效计划【{planName}】的【{actionName}】处理结果：{result}。', 2,
 '["planName","actionName","result"]', 0, '通知已绑定后台账号的相关员工',
 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `content` = VALUES(`content`), `params` = VALUES(`params`),
                        `status` = VALUES(`status`), `remark` = VALUES(`remark`), `deleted` = b'0';

-- 绩效管理：考核模板、结果模板、考核计划、参评员工、员工指标
CREATE TABLE IF NOT EXISTS `hrm_performance_assessment_template` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '模板名称',
  `illustrate` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '模板说明',
  `score_calculation` tinyint DEFAULT 1 COMMENT '计分方式：1 加权计算',
  `upper_limit_type` tinyint DEFAULT 1 COMMENT '上限类型：1 统一上限',
  `upper_limit_score` decimal(10,2) DEFAULT 100.00 COMMENT '分数上限',
  `dimension_count` int DEFAULT 0 COMMENT '维度数',
  `quota_count` int DEFAULT 0 COMMENT '指标数',
  `dimensions` json NOT NULL COMMENT '考核维度配置',
  `status` tinyint DEFAULT 0 COMMENT '状态，参见 common_status',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_template_name` (`name`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 绩效考核模板表';

CREATE TABLE IF NOT EXISTS `hrm_performance_result_template` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '结果模板名称',
  `levels` json NOT NULL COMMENT '结果等级配置',
  `status` tinyint DEFAULT 0 COMMENT '状态，参见 common_status',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_result_template_name` (`name`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 绩效结果模板表';

CREATE TABLE IF NOT EXISTS `hrm_performance_plan` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '计划名称',
  `cycle_type` tinyint DEFAULT NULL COMMENT '考核周期类型',
  `cycle` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '考核周期',
  `quarter` tinyint DEFAULT NULL COMMENT '季度',
  `start_time` datetime DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  `description` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '考核说明',
  `scopes` json NOT NULL COMMENT '考评范围配置',
  `assessment_template_id` bigint NOT NULL COMMENT '考核模板编号',
  `assessment_config` json NOT NULL COMMENT '考核配置快照',
  `result_template_id` bigint NOT NULL COMMENT '结果模板编号',
  `result_config` json NOT NULL COMMENT '结果配置快照',
  `quota_setting_type` tinyint NOT NULL DEFAULT 1 COMMENT '指标制定类型：1 系统制定，2 员工填写',
  `target_confirmation` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否开启目标确认',
  `target_confirmation_stage` json DEFAULT NULL COMMENT '目标确认节点配置',
  `review_stages` json NOT NULL COMMENT '评分阶段配置',
  `result_audit` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否开启结果审核',
  `result_audit_stages` json DEFAULT NULL COMMENT '结果审核节点配置',
  `result_confirmation` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否开启结果确认',
  `appeal_stages` json DEFAULT NULL COMMENT '申诉处理节点配置',
  `appeal_timeout_days` int NOT NULL DEFAULT 2 COMMENT '绩效申诉超期天数',
  `appeal_timeout_action` tinyint NOT NULL DEFAULT 1 COMMENT '绩效申诉超期处理动作：1 自动拒绝，2 自动通过',
  `sync_to_salary` bit(1) DEFAULT b'0' COMMENT '是否同步到薪资',
  `paid_for_month` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '计薪月份',
  `stage_type` tinyint DEFAULT 0 COMMENT '当前业务阶段类型',
  `status` tinyint DEFAULT 2 COMMENT '计划状态',
  `operation_type` tinyint DEFAULT NULL COMMENT '当前可执行操作类型：1 开启评分，2 发起绩效面谈，3 归档',
  `terminate_time` datetime DEFAULT NULL COMMENT '终止时间',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_plan_name` (`name`) USING BTREE,
  KEY `idx_hrm_performance_plan_template_id` (`assessment_template_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 绩效计划表';

CREATE TABLE IF NOT EXISTS `hrm_performance_assessment` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `plan_id` bigint NOT NULL COMMENT '计划编号',
  `employee_id` bigint NOT NULL COMMENT '员工编号',
  `status` tinyint DEFAULT 2 COMMENT '考核状态',
  `process_status` tinyint DEFAULT 1 COMMENT '流程处理状态：1 进行中，2 已完成',
  `stage_type` tinyint DEFAULT 0 COMMENT '当前业务阶段类型',
  `stage_sort` int DEFAULT 0 COMMENT '阶段排序',
  `score` decimal(10,2) DEFAULT 0.00 COMMENT '得分',
  `result_level` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '结果等级',
  `coefficient` decimal(10,2) DEFAULT 1.00 COMMENT '绩效系数',
  `target_confirmation_result` tinyint DEFAULT NULL COMMENT '目标确认结果：0 驳回，1 通过',
  `target_confirmation_comment` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '目标确认意见',
  `target_confirmation_time` datetime DEFAULT NULL COMMENT '目标确认时间',
  `self_comment` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '自评说明',
  `reviewer_comment` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '评分说明',
  `result_comment` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '结果说明',
  `result_confirmation_time` datetime DEFAULT NULL COMMENT '结果确认时间',
  `result_audit_status` tinyint DEFAULT NULL COMMENT '结果审核状态：1 审批中，2 通过，3 驳回，4 取消',
  `result_audit_time` datetime DEFAULT NULL COMMENT '结果审核完成时间',
  `result_audit_reason` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '结果审核意见',
  `appeal_reason` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '申诉原因',
  `appeal_file_urls` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '申诉附件地址列表',
  `appeal_submit_time` datetime DEFAULT NULL COMMENT '申诉提交时间',
  `appeal_status` tinyint DEFAULT 0 COMMENT '申诉状态',
  `appeal_time` datetime DEFAULT NULL COMMENT '申诉完成时间',
  `appeal_comment` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '申诉审批意见',
  `archive_time` datetime DEFAULT NULL COMMENT '归档时间',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_plan_employee` (`plan_id`, `employee_id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_employee_id` (`employee_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工绩效考核表';

CREATE TABLE IF NOT EXISTS `hrm_performance_assessment_appeal_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `assessment_id` bigint NOT NULL COMMENT '员工绩效考核编号',
  `stage_id` bigint NOT NULL COMMENT '员工绩效考核阶段编号',
  `status` tinyint NOT NULL COMMENT '处理状态',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_appeal_record_assessment_id` (`assessment_id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_appeal_record_stage_id` (`stage_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工绩效考核申诉记录表';

CREATE TABLE IF NOT EXISTS `hrm_performance_assessment_action_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `assessment_id` bigint NOT NULL COMMENT '员工绩效考核编号',
  `stage_id` bigint DEFAULT NULL COMMENT '员工绩效考核阶段编号',
  `employee_id` bigint DEFAULT NULL COMMENT '操作员工编号',
  `type` tinyint NOT NULL COMMENT '动作类型',
  `title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '动作标题',
  `content` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '动作内容',
  `file_urls` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '附件地址列表',
  `status` tinyint DEFAULT NULL COMMENT '动作完成后的阶段状态',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_action_record_assessment_id` (`assessment_id`, `create_time`) USING BTREE,
  KEY `idx_hrm_performance_assessment_action_record_stage_id` (`stage_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工绩效考核动作记录表';

CREATE TABLE IF NOT EXISTS `hrm_performance_assessment_stage` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `assessment_id` bigint NOT NULL COMMENT '员工绩效考核编号',
  `type` tinyint NOT NULL COMMENT '业务阶段类型',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '阶段名称',
  `handler_employee_id` bigint DEFAULT NULL COMMENT '实际处理员工编号',
  `rater_type` tinyint DEFAULT NULL COMMENT '评分人类型',
  `weight` decimal(10,2) DEFAULT NULL COMMENT '评分权重快照',
  `scoring_type` tinyint DEFAULT NULL COMMENT '评分方式',
  `visible_content` tinyint DEFAULT NULL COMMENT '可见内容',
  `required_setting` bit(1) DEFAULT NULL COMMENT '评语是否必填',
  `reject_authority` bit(1) DEFAULT NULL COMMENT '是否允许驳回',
  `sort` int NOT NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态：0 未处理，1 已处理，2 待处理，3 已驳回，4 处理中，5 已申诉',
  `score` decimal(10,2) DEFAULT NULL COMMENT '阶段综合得分',
  `result_level` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '阶段结果等级',
  `comment` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '阶段评语',
  `reject_reason` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '最近一次驳回原因',
  `submit_time` datetime DEFAULT NULL COMMENT '提交时间',
  `deadline_time` datetime DEFAULT NULL COMMENT '截止时间',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_stage_assessment_id` (`assessment_id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_stage_handler` (`handler_employee_id`, `type`, `status`) USING BTREE,
  KEY `idx_hrm_performance_assessment_stage_deadline` (`type`, `status`, `deadline_time`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工绩效考核阶段表';

CREATE TABLE IF NOT EXISTS `hrm_performance_assessment_quota_score` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `assessment_stage_id` bigint NOT NULL COMMENT '员工绩效考核阶段编号',
  `assessment_quota_id` bigint NOT NULL COMMENT '员工绩效考核指标编号',
  `score` decimal(10,2) NOT NULL COMMENT '指标得分',
  `comment` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '指标评语',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_quota_score_stage_quota` (`assessment_stage_id`, `assessment_quota_id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_quota_score_quota_id` (`assessment_quota_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工绩效考核指标评分表';

CREATE TABLE IF NOT EXISTS `hrm_performance_assessment_dimension` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `assessment_id` bigint NOT NULL COMMENT '员工绩效考核编号',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '维度名称',
  `quota_type` tinyint DEFAULT NULL COMMENT '指标类型',
  `weight` decimal(10,2) DEFAULT NULL COMMENT '维度权重',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `allow_edit` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否允许员工编辑指标',
  `sort` int NOT NULL DEFAULT 0 COMMENT '排序',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_dimension_assessment_id` (`assessment_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工绩效考核维度表';

CREATE TABLE IF NOT EXISTS `hrm_performance_assessment_quota` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `assessment_id` bigint NOT NULL COMMENT '员工绩效考核编号',
  `dimension_id` bigint NOT NULL COMMENT '员工绩效考核维度编号',
  `preset` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否预置指标',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '指标名称',
  `description` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '指标说明',
  `standard` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '评分标准',
  `weight` decimal(10,2) DEFAULT 100.00 COMMENT '指标权重',
  `score_type` tinyint DEFAULT NULL COMMENT '评分类型',
  `target_value` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '目标值',
  `actual_value` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实际值',
  `self_score` decimal(10,2) DEFAULT 0.00 COMMENT '自评分',
  `reviewer_score` decimal(10,2) DEFAULT 0.00 COMMENT '评分人分数',
  `final_score` decimal(10,2) DEFAULT 0.00 COMMENT '最终分',
  `sort` int DEFAULT 0 COMMENT '排序',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_quota_dimension_id` (`dimension_id`) USING BTREE,
  KEY `idx_hrm_performance_assessment_quota_assessment_id` (`assessment_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='HRM 员工绩效考核指标表';

-- 清理已被新版 performance 取代的旧版 achievement 表
DROP TABLE IF EXISTS `hrm_achievement_employee_evaluation`;
DROP TABLE IF EXISTS `hrm_achievement_result_confirmer`;
DROP TABLE IF EXISTS `hrm_achievement_reviewer_config`;
DROP TABLE IF EXISTS `hrm_achievement_employee_appraisal`;
DROP TABLE IF EXISTS `hrm_achievement_relation_dept`;
DROP TABLE IF EXISTS `hrm_achievement_relation_employee`;
DROP TABLE IF EXISTS `hrm_achievement_score_level`;
DROP TABLE IF EXISTS `hrm_achievement_appraisal`;
DROP TABLE IF EXISTS `hrm_achievement_seg_item`;
DROP TABLE IF EXISTS `hrm_achievement_seg`;
DROP TABLE IF EXISTS `hrm_achievement_table`;

-- 绩效菜单
DELETE FROM `system_menu` WHERE `id` BETWEEN 6980 AND 7039;
DELETE FROM `system_role_menu` WHERE `menu_id` BETWEEN 7040 AND 7059;
DELETE FROM `system_menu` WHERE `id` BETWEEN 7040 AND 7059;

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(6980, '绩效管理', '', 1, 60, 6800, 'performance', 'ep:histogram', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6981, 'KPI 考核', 'hrm:performance:plan:query', 2, 10, 6980, 'plan', 'ep:calendar', 'hrm/performance/plan/index', 'HrmPerformancePlan', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6982, '绩效计划查询', 'hrm:performance:plan:query', 3, 1, 6981, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6983, '绩效计划新增', 'hrm:performance:plan:create', 3, 2, 6981, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6984, '绩效计划修改', 'hrm:performance:plan:update', 3, 3, 6981, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6985, '绩效计划删除', 'hrm:performance:plan:delete', 3, 4, 6981, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6989, 'KPI 考核设置', '', 1, 30, 6980, 'config', 'ep:setting', NULL, 'HrmPerformanceConfig', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6990, '考核指标模板', 'hrm:performance:assessment-template:query', 2, 10, 6989, 'assessment-template', 'ep:document-checked', 'hrm/performance/config/assessment-template/index', 'HrmPerformanceAssessmentTemplate', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6991, '考核模板查询', 'hrm:performance:assessment-template:query', 3, 1, 6990, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6992, '考核模板新增', 'hrm:performance:assessment-template:create', 3, 2, 6990, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6993, '考核模板修改', 'hrm:performance:assessment-template:update', 3, 3, 6990, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(6994, '考核模板删除', 'hrm:performance:assessment-template:delete', 3, 4, 6990, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7000, '考核结果设置', 'hrm:performance:result-template:query', 2, 20, 6989, 'result-template', 'ep:medal', 'hrm/performance/config/result-template/index', 'HrmPerformanceResultTemplate', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7001, '结果模板查询', 'hrm:performance:result-template:query', 3, 1, 7000, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7002, '结果模板新增', 'hrm:performance:result-template:create', 3, 2, 7000, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7003, '结果模板修改', 'hrm:performance:result-template:update', 3, 3, 7000, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7004, '结果模板删除', 'hrm:performance:result-template:delete', 3, 4, 7000, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7010, '绩效档案', 'hrm:performance:archive:query', 2, 20, 6980, 'assessment', 'ep:collection', 'hrm/performance/assessment/index', 'HrmPerformanceAssessment', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7011, '绩效档案查询', 'hrm:performance:archive:query', 3, 1, 7010, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
(7012, '绩效档案删除', 'hrm:performance:archive:delete', 3, 2, 7010, '', '', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 为已有绩效设置权限的普通角色补齐新增父菜单
INSERT INTO `system_role_menu` (`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT DISTINCT `child`.`role_id`, 6989, 'admin', NOW(), 'admin', NOW(), b'0', `child`.`tenant_id`
FROM `system_role_menu` `child`
WHERE `child`.`menu_id` BETWEEN 6990 AND 7004
  AND `child`.`deleted` = b'0'
  AND NOT EXISTS (SELECT 1
                  FROM `system_role_menu` `parent`
                  WHERE `parent`.`role_id` = `child`.`role_id`
                    AND `parent`.`menu_id` = 6989
                    AND `parent`.`tenant_id` = `child`.`tenant_id`
                    AND `parent`.`deleted` = b'0');

-- 绩效字典
DELETE FROM `system_dict_data`
WHERE `dict_type` IN (
  'hrm_performance_plan_status',
  'hrm_performance_stage_status',
  'hrm_performance_assessment_stage_status',
  'hrm_performance_appeal_status',
  'hrm_performance_score_calculation',
  'hrm_performance_upper_limit_type',
  'hrm_performance_yes_no'
);
DELETE FROM `system_dict_type`
WHERE `type` IN (
  'hrm_performance_plan_status',
  'hrm_performance_stage_status',
  'hrm_performance_assessment_stage_status',
  'hrm_performance_appeal_status',
  'hrm_performance_score_calculation',
  'hrm_performance_upper_limit_type',
  'hrm_performance_yes_no'
);

INSERT INTO `system_dict_type` (`id`, `name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES
(1062500, 'HRM 绩效计划状态', 'hrm_performance_plan_status', 0, '1 草稿，2 未开始，3 进行中，4 已归档，5 已终止', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062501, 'HRM 绩效阶段状态', 'hrm_performance_stage_status', 0, '悟空绩效阶段状态', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062502, 'HRM 绩效申诉状态', 'hrm_performance_appeal_status', 0, '0 无，1 待处理，2 通过，3 驳回，4 已取消', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062503, 'HRM 绩效计分方式', 'hrm_performance_score_calculation', 0, '1 加权计算', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062504, 'HRM 绩效上限类型', 'hrm_performance_upper_limit_type', 0, '1 统一上限', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062505, 'HRM 绩效是否', 'hrm_performance_yes_no', 0, '0 否，1 是', 'admin', NOW(), 'admin', NOW(), b'0', NULL),
(1062506, 'HRM 绩效考核阶段处理状态', 'hrm_performance_assessment_stage_status', 0,
 '0 未处理，1 已处理，2 待处理，3 已驳回，4 处理中，5 已申诉', 'admin', NOW(), 'admin', NOW(), b'0', NULL);

INSERT INTO `system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062500, 1, '草稿', '1', 'hrm_performance_plan_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062501, 2, '未开始', '2', 'hrm_performance_plan_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062502, 3, '进行中', '3', 'hrm_performance_plan_status', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062503, 4, '已归档', '4', 'hrm_performance_plan_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062504, 5, '已终止', '5', 'hrm_performance_plan_status', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062510, 1, '未开始', '0', 'hrm_performance_stage_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062511, 2, '员工填写', '1', 'hrm_performance_stage_status', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062512, 3, '目标确认', '2', 'hrm_performance_stage_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062513, 4, '自评', '3', 'hrm_performance_stage_status', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062514, 5, '他人评分', '4', 'hrm_performance_stage_status', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062515, 6, '结果审核', '5', 'hrm_performance_stage_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062516, 7, '结果确认', '6', 'hrm_performance_stage_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062517, 8, '申诉确认', '7', 'hrm_performance_stage_status', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062518, 9, '归档', '8', 'hrm_performance_stage_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062525, 10, '执行中', '9', 'hrm_performance_stage_status', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062519, 10, '结束', '10', 'hrm_performance_stage_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062520, 1, '无申诉', '0', 'hrm_performance_appeal_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062521, 2, '待处理', '1', 'hrm_performance_appeal_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062522, 3, '已通过', '2', 'hrm_performance_appeal_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062523, 4, '已驳回', '3', 'hrm_performance_appeal_status', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062524, 5, '已取消', '4', 'hrm_performance_appeal_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062530, 1, '加权计算', '1', 'hrm_performance_score_calculation', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062540, 1, '统一上限', '1', 'hrm_performance_upper_limit_type', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062550, 1, '否', '0', 'hrm_performance_yes_no', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062551, 2, '是', '1', 'hrm_performance_yes_no', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062560, 1, '未处理', '0', 'hrm_performance_assessment_stage_status', 0, 'info', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062561, 2, '已处理', '1', 'hrm_performance_assessment_stage_status', 0, 'success', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062562, 3, '待处理', '2', 'hrm_performance_assessment_stage_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062563, 4, '已驳回', '3', 'hrm_performance_assessment_stage_status', 0, 'danger', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062564, 5, '处理中', '4', 'hrm_performance_assessment_stage_status', 0, 'primary', '', '', 'admin', NOW(), 'admin', NOW(), b'0'),
(1062565, 6, '已申诉', '5', 'hrm_performance_assessment_stage_status', 0, 'warning', '', '', 'admin', NOW(), 'admin', NOW(), b'0');

-- 芋道 BPM 自定义表；Flowable ACT_* 引擎表由 flowable.database-schema-update 自动维护
CREATE TABLE IF NOT EXISTS `bpm_user_group` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户组编号',
  `name` varchar(63) NOT NULL COMMENT '组名',
  `description` varchar(255) DEFAULT NULL COMMENT '描述',
  `status` tinyint NOT NULL COMMENT '状态',
  `user_ids` text COMMENT '成员用户编号数组',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='BPM 用户组表';

CREATE TABLE IF NOT EXISTS `bpm_category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类编号',
  `name` varchar(63) NOT NULL COMMENT '分类名称',
  `code` varchar(63) NOT NULL COMMENT '分类编码',
  `description` varchar(255) DEFAULT NULL COMMENT '分类描述',
  `status` tinyint NOT NULL COMMENT '状态',
  `sort` int NOT NULL DEFAULT 0 COMMENT '排序',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_bpm_category_code` (`code`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='BPM 流程分类表';

CREATE TABLE IF NOT EXISTS `bpm_form` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '表单编号',
  `name` varchar(63) NOT NULL COMMENT '表单名称',
  `status` tinyint NOT NULL COMMENT '状态',
  `conf` longtext NOT NULL COMMENT '表单配置',
  `fields` longtext NOT NULL COMMENT '表单字段',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='BPM 动态表单表';

CREATE TABLE IF NOT EXISTS `bpm_process_definition_info` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `process_definition_id` varchar(128) NOT NULL COMMENT 'Flowable 流程定义编号',
  `model_id` varchar(64) NOT NULL COMMENT 'Flowable 模型编号',
  `model_type` tinyint NOT NULL COMMENT '模型类型',
  `category` varchar(64) DEFAULT NULL COMMENT '流程分类编码',
  `icon` varchar(255) DEFAULT NULL COMMENT '图标',
  `description` varchar(500) DEFAULT NULL COMMENT '描述',
  `form_type` tinyint NOT NULL COMMENT '表单类型',
  `form_id` bigint DEFAULT NULL COMMENT '动态表单编号',
  `form_conf` longtext COMMENT '表单配置快照',
  `form_fields` longtext COMMENT '表单字段快照',
  `form_custom_create_path` varchar(255) DEFAULT NULL COMMENT '业务表单创建路径',
  `form_custom_view_path` varchar(255) DEFAULT NULL COMMENT '业务表单查看路径',
  `simple_model` longtext COMMENT '简易流程设计快照',
  `visible` bit(1) NOT NULL DEFAULT b'1' COMMENT '是否可见',
  `sort` bigint NOT NULL DEFAULT 0 COMMENT '排序',
  `start_user_ids` text COMMENT '可发起用户编号',
  `start_dept_ids` text COMMENT '可发起部门编号',
  `manager_user_ids` text NOT NULL COMMENT '流程管理员编号',
  `allow_cancel_running_process` bit(1) DEFAULT b'1' COMMENT '是否允许发起人取消审批中流程',
  `allow_withdraw_task` bit(1) DEFAULT b'0' COMMENT '是否允许审批人撤回任务',
  `process_id_rule` text COMMENT '流程编号规则',
  `auto_approval_type` tinyint DEFAULT 0 COMMENT '自动审批去重类型',
  `title_setting` text COMMENT '标题设置',
  `summary_setting` text COMMENT '摘要设置',
  `process_before_trigger_setting` text COMMENT '流程前置通知设置',
  `process_after_trigger_setting` text COMMENT '流程后置通知设置',
  `task_before_trigger_setting` text COMMENT '任务前置通知设置',
  `task_after_trigger_setting` text COMMENT '任务后置通知设置',
  `print_template_setting` longtext COMMENT '打印模板设置',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_bpm_process_definition_id` (`process_definition_id`) USING BTREE,
  KEY `idx_bpm_process_definition_model_id` (`model_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='BPM 流程定义扩展信息表';

CREATE TABLE IF NOT EXISTS `bpm_process_listener` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '监听器编号',
  `name` varchar(63) NOT NULL COMMENT '名称',
  `status` tinyint NOT NULL COMMENT '状态',
  `type` varchar(32) NOT NULL COMMENT '监听器类型',
  `event` varchar(32) NOT NULL COMMENT '监听事件',
  `value_type` varchar(32) NOT NULL COMMENT '值类型',
  `value` varchar(500) NOT NULL COMMENT '值',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='BPM 流程监听器模板表';

CREATE TABLE IF NOT EXISTS `bpm_process_expression` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '表达式编号',
  `name` varchar(63) NOT NULL COMMENT '名称',
  `status` tinyint NOT NULL COMMENT '状态',
  `expression` varchar(500) NOT NULL COMMENT '表达式',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='BPM 流程表达式模板表';

CREATE TABLE IF NOT EXISTS `bpm_process_instance_copy` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '抄送编号',
  `start_user_id` bigint NOT NULL COMMENT '发起人用户编号',
  `process_instance_name` varchar(255) DEFAULT NULL COMMENT '流程实例名称',
  `process_instance_id` varchar(64) NOT NULL COMMENT '流程实例编号',
  `process_definition_id` varchar(128) NOT NULL COMMENT '流程定义编号',
  `category` varchar(64) DEFAULT NULL COMMENT '流程分类',
  `activity_id` varchar(128) DEFAULT NULL COMMENT '流程活动编号',
  `activity_name` varchar(255) DEFAULT NULL COMMENT '流程活动名称',
  `task_id` varchar(64) DEFAULT NULL COMMENT '任务编号',
  `user_id` bigint NOT NULL COMMENT '被抄送用户编号',
  `reason` varchar(500) DEFAULT NULL COMMENT '抄送意见',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_bpm_process_copy_user_id` (`user_id`) USING BTREE,
  KEY `idx_bpm_process_copy_instance_id` (`process_instance_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='BPM 流程抄送表';

CREATE TABLE IF NOT EXISTS `bpm_oa_leave` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '请假单编号',
  `user_id` bigint NOT NULL COMMENT '申请人用户编号',
  `type` tinyint NOT NULL COMMENT '请假类型',
  `reason` varchar(255) NOT NULL COMMENT '请假原因',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NOT NULL COMMENT '结束时间',
  `day` bigint NOT NULL COMMENT '请假天数',
  `status` tinyint NOT NULL COMMENT '审批状态',
  `process_instance_id` varchar(64) DEFAULT NULL COMMENT '流程实例编号',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_bpm_oa_leave_user_id` (`user_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='BPM OA 请假示例表';

INSERT INTO `bpm_category` (`id`, `name`, `code`, `description`, `status`, `sort`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
(1062600, '人力资源', 'hrm', 'HRM 员工端审批流程', 0, 10, 'admin', NOW(), 'admin', NOW(), b'0')
ON DUPLICATE KEY UPDATE `name` = VALUES(`name`), `description` = VALUES(`description`), `status` = VALUES(`status`), `sort` = VALUES(`sort`);
