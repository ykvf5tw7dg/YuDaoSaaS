-- 招聘申请表
-- 如果表已存在，请先备份再执行

CREATE TABLE IF NOT EXISTS `recruit_application` (
    `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '申请ID',
    `company_name` varchar(200) DEFAULT NULL COMMENT '公司名称',
    `job_id` int(11) DEFAULT NULL COMMENT '职位ID（关联recruit_job_requirement）',
    `position_name` varchar(100) DEFAULT NULL COMMENT '申请岗位名称',
    `user_id` int(11) DEFAULT NULL COMMENT '求职者ID（关联recruit_user）',
    `applicant_name` varchar(50) DEFAULT NULL COMMENT '求职者姓名',
    `applicant_phone` varchar(20) DEFAULT NULL COMMENT '求职者联系方式',
    `applicant_email` varchar(100) DEFAULT NULL COMMENT '求职者邮箱',
    `resume_id` int(11) DEFAULT NULL COMMENT '简历ID（关联recruit_resume）',
    `status` tinyint(4) NOT NULL DEFAULT '0' COMMENT '申请状态：0-待处理，1-已通过，2-已拒绝，3-已撤销',
    `apply_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
    `process_time` datetime DEFAULT NULL COMMENT '处理时间',
    `process_user` varchar(64) DEFAULT NULL COMMENT '处理人',
    `remark` varchar(500) DEFAULT NULL COMMENT '备注',
    `creator` varchar(64) NOT NULL DEFAULT '' COMMENT '创建人',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater` varchar(64) DEFAULT '' COMMENT '更新人',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint(4) NOT NULL DEFAULT '0' COMMENT '删除标记：0未删除，1已删除',
    `tenant_id` int(11) NOT NULL DEFAULT '0' COMMENT '租户ID',
    PRIMARY KEY (`id`),
    KEY `idx_company_name` (`company_name`),
    KEY `idx_job_id` (`job_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_status` (`status`),
    KEY `idx_apply_time` (`apply_time`),
    KEY `idx_tenant_id` (`tenant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='招聘申请表';