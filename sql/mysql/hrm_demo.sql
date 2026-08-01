-- HRM 演示数据
-- 用途：为默认租户补齐管理、团队和员工端工作台演示数据，可重复执行。

SET NAMES utf8mb4;

START TRANSACTION;

SET @demo_tenant_id = 1;
SET @admin_user_id = (
  SELECT `id`
  FROM `system_users`
  WHERE `username` = 'admin' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
  LIMIT 1
);
SET @team_user_id = (
  SELECT `id`
  FROM `system_users`
  WHERE `username` = 'hrmteam' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
  LIMIT 1
);
SET @admin_employee_id = (
  SELECT `id`
  FROM `hrm_employee`
  WHERE `user_id` = @admin_user_id AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
  LIMIT 1
);

INSERT INTO `hrm_employee` (
  `name`, `job_number`, `user_id`, `mobile`, `sex`, `email`, `birthday`,
  `age`, `highest_education`, `dept_id`, `entry_status`, `status`, `type`, `entry_time`,
  `probation`, `regular_time`, `post_name`, `post_level`, `work_city`, `work_address`, `company_age_start_time`,
  `company_age`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT
  `nickname`, 'ADMIN-001', `id`, `mobile`, 1, 'admin@example.com', '1990-07-18 00:00:00',
  36, 8, `dept_id`, 1, 2, 1, DATE_SUB(CURDATE(), INTERVAL 90 DAY),
  4, DATE_ADD(CURDATE(), INTERVAL 30 DAY), '项目经理', 'P6', '深圳市', '深圳总公司',
  DATE_SUB(NOW(), INTERVAL 90 DAY), 0, 'admin 员工端演示档案', 'admin', NOW(), 'admin', NOW(), b'0', `tenant_id`
FROM `system_users`
WHERE `id` = @admin_user_id AND @admin_employee_id IS NULL;

SET @admin_employee_id = COALESCE(@admin_employee_id, LAST_INSERT_ID());

SET @demo_leader_employee_id = (
  SELECT `id`
  FROM `hrm_employee`
  WHERE `job_number` = 'DEMO-LEADER-001' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
  LIMIT 1
);

INSERT INTO `hrm_employee` (
  `name`, `job_number`, `user_id`, `dept_id`, `entry_status`, `status`, `type`, `entry_time`,
  `post_name`, `post_level`, `work_city`, `work_address`, `remark`, `creator`, `create_time`, `updater`,
  `update_time`, `deleted`, `tenant_id`
)
SELECT
  '研发负责人', 'DEMO-LEADER-001', @team_user_id, 103, 1, 1, 1, DATE_SUB(CURDATE(), INTERVAL 5 YEAR),
  '研发负责人', 'P8', '深圳市', '深圳总公司', 'admin 员工端演示直属上级',
  'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL AND @demo_leader_employee_id IS NULL;

SET @demo_leader_employee_id = COALESCE(@demo_leader_employee_id, LAST_INSERT_ID());

UPDATE `hrm_employee` `leader`
LEFT JOIN `hrm_employee` `bound_employee`
       ON `bound_employee`.`user_id` = @team_user_id
      AND `bound_employee`.`id` <> @demo_leader_employee_id
      AND `bound_employee`.`tenant_id` = @demo_tenant_id
      AND `bound_employee`.`deleted` = b'0'
SET `leader`.`user_id` = @team_user_id
WHERE `leader`.`id` = @demo_leader_employee_id AND @team_user_id IS NOT NULL
  AND `bound_employee`.`id` IS NULL;

UPDATE `hrm_employee`
SET `leader_employee_id` = NULL
WHERE `id` = @admin_employee_id AND `remark` = 'admin 员工端演示档案';

-- admin 展示管理工作台，hrmteam 绑定研发负责人并展示其直属团队。
UPDATE `hrm_employee`
SET `leader_employee_id` = @admin_employee_id
WHERE `id` = @demo_leader_employee_id;

-- ==================== 员工档案状态演示数据 ====================
-- 覆盖正式、试用、实习、兼职、劳务、顾问、返聘、外包，以及待离职、已离职页签。
INSERT INTO `hrm_employee` (
  `name`, `job_number`, `mobile`, `sex`, `email`, `age`, `highest_education`, `dept_id`,
  `leader_employee_id`, `entry_status`, `status`, `type`, `entry_time`, `probation`, `regular_time`, `leave_time`,
  `post_name`, `post_level`, `work_city`, `work_address`, `company_age_start_time`, `company_age`, `remark`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT
  `demo`.`name`, `demo`.`job_number`, `demo`.`mobile`, `demo`.`sex`, `demo`.`email`, `demo`.`age`,
  `demo`.`highest_education`, `demo`.`dept_id`, @demo_leader_employee_id, `demo`.`entry_status`, `demo`.`status`,
  `demo`.`type`, DATE_SUB(CURDATE(), INTERVAL `demo`.`entry_days` DAY), `demo`.`probation`,
  CASE
    WHEN `demo`.`status` = 1 THEN DATE_SUB(CURDATE(), INTERVAL 1 YEAR)
    WHEN `demo`.`status` = 2 THEN DATE_ADD(CURDATE(), INTERVAL 2 MONTH)
    ELSE NULL
  END,
  CASE
    WHEN `demo`.`entry_status` = 3 THEN DATE_ADD(NOW(), INTERVAL 20 DAY)
    WHEN `demo`.`entry_status` = 4 THEN DATE_SUB(NOW(), INTERVAL 30 DAY)
    ELSE NULL
  END,
  `demo`.`post_name`, `demo`.`post_level`, '深圳市', '深圳总公司',
  DATE_SUB(NOW(), INTERVAL `demo`.`entry_days` DAY),
  GREATEST(FLOOR(`demo`.`entry_days` / 365), 0), '员工档案页签演示数据',
  'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
FROM (
  SELECT '周正阳' AS `name`, 'DEMO-EMP-STATUS-01' AS `job_number`, '13910002001' AS `mobile`,
         1 AS `sex`, 'zhou.zhengyang@example.com' AS `email`, 32 AS `age`, 8 AS `highest_education`,
         103 AS `dept_id`, 1 AS `entry_status`, 1 AS `status`, 1 AS `type`, 1280 AS `entry_days`,
         3 AS `probation`, '高级开发工程师' AS `post_name`, 'P6' AS `post_level`
  UNION ALL
  SELECT '林予安', 'DEMO-EMP-STATUS-02', '13910002002', 2, 'lin.yuan@example.com', 25, 8,
         103, 1, 2, 1, 35, 3, '产品助理', 'P3'
  UNION ALL
  SELECT '陈星妍', 'DEMO-EMP-STATUS-03', '13910002003', 2, 'chen.xingyan@example.com', 22, 8,
         103, 1, 3, 2, 60, 0, '研发实习生', '实习'
  UNION ALL
  SELECT '许安然', 'DEMO-EMP-STATUS-04', '13910002004', 2, 'xu.anran@example.com', 28, 8,
         103, 1, 4, 2, 190, 0, '视觉设计师', '兼职'
  UNION ALL
  SELECT '赵启航', 'DEMO-EMP-STATUS-05', '13910002005', 1, 'zhao.qihang@example.com', 35, 7,
         103, 1, 5, 2, 520, 0, '运维工程师', '劳务'
  UNION ALL
  SELECT '苏明远', 'DEMO-EMP-STATUS-06', '13910002006', 1, 'su.mingyuan@example.com', 41, 8,
         103, 1, 6, 2, 730, 0, '管理顾问', '顾问'
  UNION ALL
  SELECT '顾嘉禾', 'DEMO-EMP-STATUS-07', '13910002007', 1, 'gu.jiahe@example.com', 58, 8,
         103, 1, 7, 2, 420, 0, '技术顾问', '返聘'
  UNION ALL
  SELECT '韩景行', 'DEMO-EMP-STATUS-08', '13910002008', 1, 'han.jingxing@example.com', 30, 7,
         103, 1, 8, 2, 260, 0, '测试工程师', '外包'
  UNION ALL
  SELECT '叶知秋', 'DEMO-EMP-ENTRY-03', '13910002009', 2, 'ye.zhiqiu@example.com', 33, 8,
         103, 3, 1, 1, 860, 3, '人力资源专员', 'P5'
  UNION ALL
  SELECT '唐婉清', 'DEMO-EMP-ENTRY-04', '13910002010', 2, 'tang.wanqing@example.com', 37, 8,
         103, 4, 1, 1, 1680, 3, '财务主管', 'P6'
) AS `demo`
WHERE @demo_leader_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1
    FROM `hrm_employee` AS `employee`
    WHERE `employee`.`job_number` = `demo`.`job_number`
      AND `employee`.`tenant_id` = @demo_tenant_id
      AND `employee`.`deleted` = b'0'
  );

UPDATE `hrm_employee`
SET `leader_employee_id` = @demo_leader_employee_id
WHERE `remark` = '员工档案页签演示数据'
  AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0';

INSERT INTO `hrm_employee_personal_note` (
  `employee_id`, `content`, `reminder_time`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, '完善本月工作总结', TIMESTAMP(CURDATE(), '17:30:00'),
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_employee_personal_note`
    WHERE `employee_id` = @admin_employee_id AND `content` = '完善本月工作总结'
      AND `reminder_time` = TIMESTAMP(CURDATE(), '17:30:00') AND `deleted` = b'0'
  );

INSERT INTO `hrm_employee_personal_note` (
  `employee_id`, `content`, `reminder_time`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, '参加研发部门周会', TIMESTAMP(DATE_ADD(CURDATE(), INTERVAL 3 DAY), '10:00:00'),
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_employee_personal_note`
    WHERE `employee_id` = @admin_employee_id AND `content` = '参加研发部门周会'
      AND `reminder_time` = TIMESTAMP(DATE_ADD(CURDATE(), INTERVAL 3 DAY), '10:00:00') AND `deleted` = b'0'
  );

INSERT INTO `hrm_employee_personal_note` (
  `employee_id`, `content`, `reminder_time`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, '确认下月绩效目标', TIMESTAMP(DATE_ADD(CURDATE(), INTERVAL 7 DAY), '09:30:00'),
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_employee_personal_note`
    WHERE `employee_id` = @admin_employee_id AND `content` = '确认下月绩效目标'
      AND `reminder_time` = TIMESTAMP(DATE_ADD(CURDATE(), INTERVAL 7 DAY), '09:30:00') AND `deleted` = b'0'
  );

INSERT INTO `hrm_attendance_clock` (
  `employee_id`, `clock_time`, `type`, `attendance_time`, `source_type`, `status`, `stage`,
  `address`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, TIMESTAMP(CURDATE(), '08:56:00'), 1, TIMESTAMP(CURDATE(), '09:00:00'), 1, 0, 1,
       '深圳总公司', 'admin 员工端演示打卡', 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_attendance_clock`
    WHERE `employee_id` = @admin_employee_id AND `type` = 1
      AND DATE(`clock_time`) = CURDATE() AND `deleted` = b'0'
  );

INSERT INTO `hrm_attendance_clock` (
  `employee_id`, `clock_time`, `type`, `attendance_time`, `source_type`, `status`, `stage`,
  `address`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, TIMESTAMP(CURDATE(), '18:06:00'), 2, TIMESTAMP(CURDATE(), '18:00:00'), 1, 0, 1,
       '深圳总公司', 'admin 员工端演示打卡', 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_attendance_clock`
    WHERE `employee_id` = @admin_employee_id AND `type` = 2
      AND DATE(`clock_time`) = CURDATE() AND `deleted` = b'0'
  );

UPDATE `hrm_employee`
SET `country` = COALESCE(`country`, '中国'),
    `nation` = COALESCE(`nation`, '汉族'),
    `id_type` = COALESCE(`id_type`, 1),
    `id_number` = COALESCE(`id_number`, '44030019900718001X'),
    `native_place` = COALESCE(`native_place`, '广东深圳'),
    `address` = COALESCE(`address`, '广东省深圳市南山区'),
    `work_detail_address` = COALESCE(`work_detail_address`, '科技园芋道大厦 18 层'),
    `highest_education` = 8
WHERE `id` = @admin_employee_id AND `remark` = 'admin 员工端演示档案';

UPDATE `hrm_employee_education_experience`
SET `education` = 8
WHERE `employee_id` = @admin_employee_id AND `graduate_school` = '深圳大学' AND `deleted` = b'0';

INSERT INTO `hrm_employee_education_experience` (
  `employee_id`, `education`, `graduate_school`, `major`, `admission_time`, `graduation_time`,
  `teaching_methods`, `first_degree`, `sort`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, 8, '深圳大学', '计算机科学与技术', '2008-09-01', '2012-06-30',
       1, 1, 1, 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_employee_education_experience`
    WHERE `employee_id` = @admin_employee_id AND `graduate_school` = '深圳大学' AND `deleted` = b'0'
  );

INSERT INTO `hrm_employee_work_experience` (
  `employee_id`, `work_unit`, `post_name`, `start_time`, `end_time`, `reason`, `witness_name`,
  `witness_phone`, `remark`, `sort`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, '深圳示例科技有限公司', '高级开发工程师', '2018-03-01', '2026-04-15',
       '职业发展', '示例联系人', '13800138001', '负责企业管理平台研发', 1,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_employee_work_experience`
    WHERE `employee_id` = @admin_employee_id AND `work_unit` = '深圳示例科技有限公司' AND `deleted` = b'0'
  );

INSERT INTO `hrm_employee_training_experience` (
  `employee_id`, `course`, `organization_name`, `start_time`, `end_time`, `duration`,
  `result`, `certificate_name`, `remark`, `sort`, `creator`, `create_time`, `updater`,
  `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, '项目管理实战', '芋道企业大学', '2025-09-01', '2025-09-05', '5 天',
       '优秀', '项目管理结业证书', '员工端演示培训经历', 1,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_employee_training_experience`
    WHERE `employee_id` = @admin_employee_id AND `course` = '项目管理实战' AND `deleted` = b'0'
  );

INSERT INTO `hrm_employee_certificate` (
  `employee_id`, `name`, `level`, `no`, `start_time`, `end_time`,
  `issuing_authority`, `issuing_time`, `remark`, `sort`, `creator`, `create_time`, `updater`, `update_time`,
  `deleted`, `tenant_id`
)
SELECT @admin_employee_id, '信息系统项目管理师', '高级', 'DEMO-PM-2025-001', '2025-05-25', '2030-05-24',
       '人力资源和社会保障部', '2025-05-25', '员工端演示证书', 1,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_employee_certificate`
    WHERE `employee_id` = @admin_employee_id AND `no` = 'DEMO-PM-2025-001' AND `deleted` = b'0'
  );

INSERT INTO `hrm_employee_contact` (
  `employee_id`, `name`, `relation`, `phone`, `work_unit`, `post_name`,
  `address`, `sort`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, '演示联系人', '家属', '13800138002', '深圳示例服务有限公司', '行政专员',
       '广东省深圳市南山区', 1, 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_employee_contact`
    WHERE `employee_id` = @admin_employee_id AND `phone` = '13800138002' AND `deleted` = b'0'
  );

SET @demo_year = YEAR(CURDATE());
SET @demo_month = MONTH(CURDATE());

INSERT INTO `hrm_salary_month_record` (
  `title`, `year`, `month`, `employee_count`, `start_time`, `end_time`, `expected_pay_salary`,
  `personal_tax`, `real_pay_salary`, `personal_insurance_amount`, `personal_provident_fund_amount`,
  `corporate_insurance_amount`, `corporate_provident_fund_amount`, `status`, `creator`, `create_time`,
  `updater`, `update_time`, `deleted`, `tenant_id`
)
VALUES (
  CONCAT(@demo_year, '年', @demo_month, '月演示工资表'), @demo_year, @demo_month, 1,
  DATE_FORMAT(CURDATE(), '%Y-%m-01'), LAST_DAY(CURDATE()), 28500.00, 1450.00, 24950.00,
  1100.00, 1000.00, 2750.00, 1000.00, 5, 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
)
ON DUPLICATE KEY UPDATE `id` = LAST_INSERT_ID(`id`);
SET @salary_month_record_id = LAST_INSERT_ID();

INSERT INTO `hrm_salary_month_employee_record` (
  `month_record_id`, `employee_id`, `actual_work_day`, `need_work_day`, `year`, `month`,
  `expected_pay_salary`, `taxable_salary`, `personal_tax`, `real_pay_salary`, `creator`, `create_time`,
  `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @salary_month_record_id, @admin_employee_id, 22.00, 22.00, @demo_year, @demo_month,
       28500.00, 25400.00, 1450.00, 24950.00, 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_salary_month_employee_record`
    WHERE `employee_id` = @admin_employee_id AND `year` = @demo_year AND `month` = @demo_month
      AND `deleted` = b'0'
  );
SET @salary_month_emp_record_id = (
  SELECT `id` FROM `hrm_salary_month_employee_record`
  WHERE `employee_id` = @admin_employee_id AND `year` = @demo_year AND `month` = @demo_month
    AND `deleted` = b'0'
  ORDER BY `id` DESC LIMIT 1
);

INSERT INTO `hrm_salary_slip_send_record` (
  `month_record_id`, `employee_count`, `send_employee_count`, `year`, `month`, `creator`, `create_time`, `updater`,
  `update_time`, `deleted`, `tenant_id`
)
SELECT @salary_month_record_id, 1, 1, @demo_year, @demo_month,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE NOT EXISTS (
  SELECT 1 FROM `hrm_salary_slip_send_record`
  WHERE `month_record_id` = @salary_month_record_id AND `year` = @demo_year AND `month` = @demo_month
    AND `deleted` = b'0'
);
SET @salary_slip_record_id = (
  SELECT `id` FROM `hrm_salary_slip_send_record`
  WHERE `month_record_id` = @salary_month_record_id AND `year` = @demo_year AND `month` = @demo_month
    AND `deleted` = b'0'
  ORDER BY `id` DESC LIMIT 1
);

INSERT INTO `hrm_salary_slip` (
  `send_record_id`, `month_employee_record_id`, `employee_id`, `year`, `month`, `read_status`, `real_pay_salary`,
  `remark`, `options`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @salary_slip_record_id, @salary_month_emp_record_id, @admin_employee_id, @demo_year, @demo_month,
       0, 24950.00, 'admin 员工端演示工资条',
       '[{"name":"应发工资","type":1,"code":-1,"value":0,"remark":"工资收入项目","sort":1,"children":[{"name":"基本工资","type":2,"code":10101,"value":25000.00,"remark":"本月基本工资","sort":1,"children":[]},{"name":"岗位工资","type":2,"code":10102,"value":2000.00,"remark":"本月岗位工资","sort":2,"children":[]},{"name":"绩效工资","type":2,"code":30101,"value":1500.00,"remark":"本月绩效工资","sort":3,"children":[]}]},{"name":"扣款合计","type":1,"code":-2,"value":0,"remark":"个人承担及税费项目","sort":2,"children":[{"name":"个人社保","type":2,"code":100101,"value":1100.00,"remark":"个人承担社保","sort":4,"children":[]},{"name":"个人公积金","type":2,"code":100102,"value":1000.00,"remark":"个人承担公积金","sort":5,"children":[]},{"name":"个人所得税","type":2,"code":230101,"value":1450.00,"remark":"本月个人所得税","sort":6,"children":[]}]},{"name":"实发工资","type":2,"code":240101,"value":24950.00,"remark":null,"sort":3,"children":[]}]',
       '薪酬专员', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_salary_slip`
    WHERE `employee_id` = @admin_employee_id AND `year` = @demo_year AND `month` = @demo_month
      AND `deleted` = b'0'
  );
SET @salary_slip_id = (
  SELECT `id` FROM `hrm_salary_slip`
  WHERE `employee_id` = @admin_employee_id AND `year` = @demo_year AND `month` = @demo_month
    AND `deleted` = b'0'
  ORDER BY `id` DESC LIMIT 1
);

INSERT INTO `hrm_insurance_scheme` (
  `name`, `area_id`, `household_type`, `type`, `creator`, `create_time`, `updater`, `update_time`,
  `deleted`, `tenant_id`
)
SELECT '深圳员工标准比例方案', 440300, '不限', 1,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE NOT EXISTS (
  SELECT 1 FROM `hrm_insurance_scheme`
  WHERE `name` = '深圳员工标准比例方案' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
);
SET @insurance_scheme_id = (
  SELECT `id` FROM `hrm_insurance_scheme`
  WHERE `name` = '深圳员工标准比例方案' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
  ORDER BY `id` DESC LIMIT 1
);
INSERT INTO `hrm_insurance_scheme_project` (
  `scheme_id`, `type`, `name`, `base_amount`, `corporate_rate`, `personal_rate`,
  `corporate_amount`, `personal_amount`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @insurance_scheme_id, 1, '养老保险', 10000.00, 16.00, 8.00, 1600.00, 800.00,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @insurance_scheme_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_insurance_scheme_project`
  WHERE `scheme_id` = @insurance_scheme_id AND `name` = '养老保险' AND `deleted` = b'0'
)
UNION ALL SELECT @insurance_scheme_id, 2, '医疗保险', 10000.00, 10.00, 2.00, 1000.00, 200.00,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @insurance_scheme_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_insurance_scheme_project`
  WHERE `scheme_id` = @insurance_scheme_id AND `name` = '医疗保险' AND `deleted` = b'0'
)
UNION ALL SELECT @insurance_scheme_id, 3, '失业保险', 10000.00, 0.50, 0.50, 50.00, 50.00,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @insurance_scheme_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_insurance_scheme_project`
  WHERE `scheme_id` = @insurance_scheme_id AND `name` = '失业保险' AND `deleted` = b'0'
)
UNION ALL SELECT @insurance_scheme_id, 10, '住房公积金', 10000.00, 10.00, 10.00, 1000.00, 1000.00,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @insurance_scheme_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_insurance_scheme_project`
  WHERE `scheme_id` = @insurance_scheme_id AND `name` = '住房公积金' AND `deleted` = b'0'
)
UNION ALL SELECT @insurance_scheme_id, 4, '工伤保险', 10000.00, 1.00, 0.50, 100.00, 50.00,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @insurance_scheme_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_insurance_scheme_project`
  WHERE `scheme_id` = @insurance_scheme_id AND `name` = '工伤保险' AND `deleted` = b'0'
);
UPDATE `hrm_insurance_scheme_project`
SET `type` = CASE `name`
  WHEN '养老保险' THEN 1 WHEN '医疗保险' THEN 2 WHEN '失业保险' THEN 3
  WHEN '工伤保险' THEN 4 WHEN '住房公积金' THEN 10 ELSE `type` END
WHERE `scheme_id` = @insurance_scheme_id
  AND `name` IN ('养老保险', '医疗保险', '失业保险', '工伤保险', '住房公积金')
  AND `deleted` = b'0';

INSERT INTO `hrm_insurance_employee_info` (
  `employee_id`, `first_social_security`, `first_accumulation_fund`, `social_security_number`,
  `accumulation_fund_number`, `social_security_start_month`, `scheme_id`, `creator`, `create_time`,
  `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, b'0', b'0', 'DEMO-SOCIAL-001', 'DEMO-FUND-001',
       STR_TO_DATE(CONCAT(@demo_year, '-01-01'), '%Y-%m-%d'), @insurance_scheme_id,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL AND @insurance_scheme_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_insurance_employee_info`
  WHERE `employee_id` = @admin_employee_id AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
);

INSERT INTO `hrm_employee_salary_card` (
  `employee_id`, `bank_card_number`, `bank_area_id`, `bank_name`, `bank_branch_name`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, '6225888888888888', 440300, '招商银行', '深圳科技园支行',
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_employee_salary_card`
  WHERE `employee_id` = @admin_employee_id AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
);

INSERT INTO `hrm_insurance_month_record` (
  `title`, `year`, `month`, `insured_employee_count`, `stopped_employee_count`, `status`, `personal_insurance_amount`,
  `personal_provident_fund_amount`, `corporate_insurance_amount`, `corporate_provident_fund_amount`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT CONCAT(@demo_year, '年', @demo_month, '月演示社保表'), @demo_year, @demo_month, 1, 0, 1,
       1100.00, 1000.00, 2750.00, 1000.00, 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE NOT EXISTS (
  SELECT 1 FROM `hrm_insurance_month_record`
  WHERE `year` = @demo_year AND `month` = @demo_month AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
);
SET @insurance_month_record_id = (
  SELECT `id` FROM `hrm_insurance_month_record`
  WHERE `year` = @demo_year AND `month` = @demo_month AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
  ORDER BY `id` DESC LIMIT 1
);

INSERT INTO `hrm_insurance_month_employee_record` (
  `month_record_id`, `employee_id`, `scheme_id`, `year`, `month`, `personal_insurance_amount`,
  `personal_provident_fund_amount`, `corporate_insurance_amount`, `corporate_provident_fund_amount`,
  `status`, `projects`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @insurance_month_record_id, @admin_employee_id, @insurance_scheme_id, @demo_year, @demo_month,
       1100.00, 1000.00, 2750.00, 1000.00, 1,
       JSON_ARRAY(
         JSON_OBJECT('schemeProjectId', (SELECT `id` FROM `hrm_insurance_scheme_project`
                                          WHERE `scheme_id` = @insurance_scheme_id AND `name` = '养老保险'
                                            AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1),
                     'type', 1, 'name', '养老保险', 'baseAmount', 10000.00,
                     'corporateRate', 16.00, 'personalRate', 8.00,
                     'corporateAmount', 1600.00, 'personalAmount', 800.00),
         JSON_OBJECT('schemeProjectId', (SELECT `id` FROM `hrm_insurance_scheme_project`
                                          WHERE `scheme_id` = @insurance_scheme_id AND `name` = '医疗保险'
                                            AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1),
                     'type', 2, 'name', '医疗保险', 'baseAmount', 10000.00,
                     'corporateRate', 10.00, 'personalRate', 2.00,
                     'corporateAmount', 1000.00, 'personalAmount', 200.00),
         JSON_OBJECT('schemeProjectId', (SELECT `id` FROM `hrm_insurance_scheme_project`
                                          WHERE `scheme_id` = @insurance_scheme_id AND `name` = '失业保险'
                                            AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1),
                     'type', 3, 'name', '失业保险', 'baseAmount', 10000.00,
                     'corporateRate', 0.50, 'personalRate', 0.50,
                     'corporateAmount', 50.00, 'personalAmount', 50.00),
         JSON_OBJECT('schemeProjectId', (SELECT `id` FROM `hrm_insurance_scheme_project`
                                          WHERE `scheme_id` = @insurance_scheme_id AND `name` = '工伤保险'
                                            AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1),
                     'type', 4, 'name', '工伤保险', 'baseAmount', 10000.00,
                     'corporateRate', 1.00, 'personalRate', 0.50,
                     'corporateAmount', 100.00, 'personalAmount', 50.00),
         JSON_OBJECT('schemeProjectId', (SELECT `id` FROM `hrm_insurance_scheme_project`
                                          WHERE `scheme_id` = @insurance_scheme_id AND `name` = '住房公积金'
                                            AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1),
                     'type', 10, 'name', '住房公积金', 'baseAmount', 10000.00,
                     'corporateRate', 10.00, 'personalRate', 10.00,
                     'corporateAmount', 1000.00, 'personalAmount', 1000.00)
       ),
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_insurance_month_employee_record`
    WHERE `employee_id` = @admin_employee_id AND `year` = @demo_year AND `month` = @demo_month
      AND `deleted` = b'0'
  );

-- 考勤报表：补充最近两个工作日的打卡记录，使月历能展示连续日报。
INSERT INTO `hrm_attendance_clock` (
  `employee_id`, `clock_time`, `type`, `attendance_time`, `source_type`, `status`, `stage`,
  `address`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT @admin_employee_id, TIMESTAMP(DATE_SUB(CURDATE(), INTERVAL 2 DAY), '08:52:00'), 1,
       TIMESTAMP(DATE_SUB(CURDATE(), INTERVAL 2 DAY), '09:00:00'), 1, 0, 1, '深圳总公司',
       'admin 员工端演示打卡', 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_attendance_clock` WHERE `employee_id` = @admin_employee_id
    AND `type` = 1 AND DATE(`clock_time`) = DATE_SUB(CURDATE(), INTERVAL 2 DAY) AND `deleted` = b'0'
)
UNION ALL
SELECT @admin_employee_id, TIMESTAMP(DATE_SUB(CURDATE(), INTERVAL 2 DAY), '18:08:00'), 2,
       TIMESTAMP(DATE_SUB(CURDATE(), INTERVAL 2 DAY), '18:00:00'), 1, 0, 1, '深圳总公司',
       'admin 员工端演示打卡', 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_attendance_clock` WHERE `employee_id` = @admin_employee_id
    AND `type` = 2 AND DATE(`clock_time`) = DATE_SUB(CURDATE(), INTERVAL 2 DAY) AND `deleted` = b'0'
)
UNION ALL
SELECT @admin_employee_id, TIMESTAMP(DATE_SUB(CURDATE(), INTERVAL 1 DAY), '09:12:00'), 1,
       TIMESTAMP(DATE_SUB(CURDATE(), INTERVAL 1 DAY), '09:00:00'), 1, 1, 1, '深圳总公司',
       'admin 员工端演示迟到打卡', 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_attendance_clock` WHERE `employee_id` = @admin_employee_id
    AND `type` = 1 AND DATE(`clock_time`) = DATE_SUB(CURDATE(), INTERVAL 1 DAY) AND `deleted` = b'0'
)
UNION ALL
SELECT @admin_employee_id, TIMESTAMP(DATE_SUB(CURDATE(), INTERVAL 1 DAY), '18:02:00'), 2,
       TIMESTAMP(DATE_SUB(CURDATE(), INTERVAL 1 DAY), '18:00:00'), 1, 0, 1, '深圳总公司',
       'admin 员工端演示打卡', 'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
WHERE @admin_employee_id IS NOT NULL AND NOT EXISTS (
  SELECT 1 FROM `hrm_attendance_clock` WHERE `employee_id` = @admin_employee_id
    AND `type` = 2 AND DATE(`clock_time`) = DATE_SUB(CURDATE(), INTERVAL 1 DAY) AND `deleted` = b'0'
);


-- ==================== 绩效管理演示数据 ====================
-- 使用九表运行模型，覆盖员工填写、目标确认、评分、结果审核、结果确认、申诉和归档场景。
SET @performance_audit_user = CAST(@admin_user_id AS CHAR);
SET @performance_dimensions = JSON_ARRAY(
  JSON_OBJECT(
    'name', '工作目标', 'quotaType', 1, 'weight', 100.00, 'remark', '员工端演示绩效维度',
    'allowEdit', TRUE,
    'quotas', JSON_ARRAY(
      JSON_OBJECT('name', '项目交付', 'illustrate', '完成核心项目里程碑',
                  'standard', '按期交付且质量达标', 'weight', 40.00, 'scoreType', 1),
      JSON_OBJECT('name', '质量改进', 'illustrate', '降低线上缺陷并推进复盘',
                  'standard', '关键缺陷闭环率达到 95%', 'weight', 35.00, 'scoreType', 1),
      JSON_OBJECT('name', '团队协作', 'illustrate', '支持跨团队协作与知识分享',
                  'standard', '完成至少 2 次分享或评审', 'weight', 25.00, 'scoreType', 1)
    )
  )
);
SET @performance_assessment_config = JSON_OBJECT(
  'name', '员工端演示 KPI 模板', 'scoreCalculation', 1, 'upperLimitType', 1,
  'upperLimitScore', 100.00, 'dimensions', JSON_EXTRACT(@performance_dimensions, '$')
);
INSERT INTO `hrm_performance_assessment_template` (
  `name`, `illustrate`, `score_calculation`, `upper_limit_type`, `upper_limit_score`,
  `dimension_count`, `quota_count`, `dimensions`, `status`, `creator`, `create_time`, `updater`, `update_time`,
  `deleted`, `tenant_id`
)
SELECT '员工端演示 KPI 模板', '用于 admin 员工端绩效演示', 1, 1, 100.00, 1, 3,
       JSON_EXTRACT(@performance_dimensions, '$'), 0,
       @performance_audit_user, NOW(), @performance_audit_user, NOW(), b'0', @demo_tenant_id
WHERE NOT EXISTS (
  SELECT 1 FROM `hrm_performance_assessment_template`
  WHERE `name` = '员工端演示 KPI 模板' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
);
SET @performance_assessment_template_id = (
  SELECT `id` FROM `hrm_performance_assessment_template`
  WHERE `name` = '员工端演示 KPI 模板' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
  ORDER BY `id` DESC LIMIT 1
);

SET @performance_levels = JSON_ARRAY(
  JSON_OBJECT('name', 'A', 'minScore', 90.00, 'maxScore', 100.00, 'coefficient', 1.20),
  JSON_OBJECT('name', 'B+', 'minScore', 80.00, 'maxScore', 89.99, 'coefficient', 1.10),
  JSON_OBJECT('name', 'C', 'minScore', 0.00, 'maxScore', 79.99, 'coefficient', 0.80)
);
INSERT INTO `hrm_performance_result_template` (
  `name`, `levels`, `status`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT '员工端演示结果模板', JSON_EXTRACT(@performance_levels, '$'), 0,
       @performance_audit_user, NOW(), @performance_audit_user, NOW(), b'0', @demo_tenant_id
WHERE NOT EXISTS (
  SELECT 1 FROM `hrm_performance_result_template`
  WHERE `name` = '员工端演示结果模板' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
);
SET @performance_result_template_id = (
  SELECT `id` FROM `hrm_performance_result_template`
  WHERE `name` = '员工端演示结果模板' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'
  ORDER BY `id` DESC LIMIT 1
);
SET @performance_result_config = JSON_OBJECT(
  'name', '员工端演示结果模板', 'levels', JSON_EXTRACT(@performance_levels, '$')
);
SET @performance_scopes = JSON_ARRAY(
  JSON_OBJECT('type', 1, 'employeeIds', JSON_ARRAY(@admin_employee_id), 'deptIds', JSON_ARRAY())
);
SET @performance_handler = JSON_OBJECT('type', 3, 'employeeId', @admin_employee_id);
SET @performance_review_stages = JSON_ARRAY(
  JSON_OBJECT('name', '指定员工评分', 'rater', JSON_EXTRACT(@performance_handler, '$'),
              'weight', 100.00, 'scoringType', 1, 'visibleContent', 2,
              'requiredSetting', TRUE, 'rejectAuthority', FALSE)
);
SET @performance_audit_stages = JSON_ARRAY(JSON_EXTRACT(@performance_handler, '$'));
SET @performance_appeal_stages = JSON_ARRAY(JSON_EXTRACT(@performance_handler, '$'));

SET @performance_archived_plan_name = CONVERT(
  CONCAT(@demo_year, '年', @demo_month, '月研发绩效考核') USING utf8mb4
) COLLATE utf8mb4_unicode_ci;
SET @performance_result_plan_name = CONVERT(
  CONCAT(@demo_year, '年', @demo_month, '月绩效结果待确认') USING utf8mb4
) COLLATE utf8mb4_unicode_ci;
SET @performance_audit_plan_name = CONVERT(
  CONCAT(@demo_year, '年', @demo_month, '月绩效结果待审核') USING utf8mb4
) COLLATE utf8mb4_unicode_ci;
SET @performance_appeal_plan_name = CONVERT(
  CONCAT(@demo_year, '年', @demo_month, '月绩效申诉待处理') USING utf8mb4
) COLLATE utf8mb4_unicode_ci;
SET @performance_target_plan_name = CONVERT(
  CONCAT(@demo_year, '年', @demo_month, '月绩效目标待确认') USING utf8mb4
) COLLATE utf8mb4_unicode_ci;
SET @performance_fill_plan_name = CONVERT(
  CONCAT(@demo_year, '年', @demo_month, '月绩效指标待填写') USING utf8mb4
) COLLATE utf8mb4_unicode_ci;
SET @performance_review_plan_name = CONVERT(
  CONCAT(@demo_year, '年', @demo_month, '月绩效评分待处理') USING utf8mb4
) COLLATE utf8mb4_unicode_ci;

INSERT INTO `hrm_performance_plan` (
  `name`, `cycle_type`, `cycle`, `start_time`, `end_time`, `description`, `scopes`,
  `assessment_template_id`, `assessment_config`, `quota_setting_type`,
  `target_confirmation`, `target_confirmation_stage`, `review_stages`,
  `result_audit`, `result_audit_stages`, `result_confirmation`, `appeal_stages`,
  `appeal_timeout_days`, `appeal_timeout_action`, `result_template_id`, `result_config`,
  `sync_to_salary`, `paid_for_month`, `stage_type`, `status`, `operation_type`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `seed`.`name`, 1, DATE_FORMAT(CURDATE(), '%Y-%m'), DATE_FORMAT(CURDATE(), '%Y-%m-01'),
       LAST_DAY(CURDATE()), `seed`.`description`, JSON_EXTRACT(@performance_scopes, '$'),
       @performance_assessment_template_id, JSON_EXTRACT(@performance_assessment_config, '$'),
       `seed`.`quota_setting_type`, `seed`.`target_confirmation`,
       IF(`seed`.`target_confirmation` = 1, JSON_EXTRACT(@performance_handler, '$'), NULL),
       JSON_EXTRACT(@performance_review_stages, '$'), 1, JSON_EXTRACT(@performance_audit_stages, '$'),
       1, JSON_EXTRACT(@performance_appeal_stages, '$'), 2, 1,
       @performance_result_template_id, JSON_EXTRACT(@performance_result_config, '$'),
       IF(`seed`.`status` = 4, 1, 0), IF(`seed`.`status` = 4, DATE_FORMAT(CURDATE(), '%Y-%m'), NULL),
       `seed`.`stage_type`, `seed`.`status`, NULL,
       @performance_audit_user, NOW(), @performance_audit_user, NOW(), b'0', @demo_tenant_id
FROM (
  SELECT @performance_archived_plan_name AS `name`, 'admin 员工端已归档绩效演示' AS `description`,
         1 AS `quota_setting_type`, 0 AS `target_confirmation`, 8 AS `stage_type`, 4 AS `status`
  UNION ALL SELECT @performance_result_plan_name, '等待 admin 确认绩效结果', 1, 0, 6, 3
  UNION ALL SELECT @performance_audit_plan_name, '等待 admin 审核绩效结果', 1, 0, 5, 3
  UNION ALL SELECT @performance_appeal_plan_name, '等待 admin 处理绩效申诉', 1, 0, 7, 3
  UNION ALL SELECT @performance_target_plan_name, '等待 admin 确认绩效目标', 2, 1, 2, 3
  UNION ALL SELECT @performance_fill_plan_name, '等待 admin 制定个人绩效指标', 2, 0, 1, 3
  UNION ALL SELECT @performance_review_plan_name, '等待 admin 完成绩效评分', 1, 0, 4, 3
) `seed`
WHERE @performance_assessment_template_id IS NOT NULL
  AND @performance_result_template_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_performance_plan` `existing`
    WHERE `existing`.`name` = `seed`.`name` AND `existing`.`tenant_id` = @demo_tenant_id
      AND `existing`.`deleted` = b'0'
  );

SET @performance_archived_plan_id = (SELECT `id` FROM `hrm_performance_plan` WHERE `name` = @performance_archived_plan_name AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_result_plan_id = (SELECT `id` FROM `hrm_performance_plan` WHERE `name` = @performance_result_plan_name AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_audit_plan_id = (SELECT `id` FROM `hrm_performance_plan` WHERE `name` = @performance_audit_plan_name AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_appeal_plan_id = (SELECT `id` FROM `hrm_performance_plan` WHERE `name` = @performance_appeal_plan_name AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_target_plan_id = (SELECT `id` FROM `hrm_performance_plan` WHERE `name` = @performance_target_plan_name AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_fill_plan_id = (SELECT `id` FROM `hrm_performance_plan` WHERE `name` = @performance_fill_plan_name AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_review_plan_id = (SELECT `id` FROM `hrm_performance_plan` WHERE `name` = @performance_review_plan_name AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);

INSERT INTO `hrm_performance_assessment` (
  `plan_id`, `employee_id`, `status`, `process_status`, `stage_type`, `stage_sort`,
  `score`, `result_level`, `coefficient`, `result_confirmation_time`,
  `result_audit_status`, `result_audit_time`, `result_audit_reason`,
  `appeal_reason`, `appeal_submit_time`, `appeal_status`, `archive_time`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `seed`.`plan_id`, @admin_employee_id, `seed`.`status`, `seed`.`process_status`,
       `seed`.`stage_type`, `seed`.`stage_sort`, `seed`.`score`, `seed`.`result_level`,
       `seed`.`coefficient`, `seed`.`result_confirmation_time`, `seed`.`result_audit_status`,
       `seed`.`result_audit_time`, `seed`.`result_audit_reason`, `seed`.`appeal_reason`,
       `seed`.`appeal_submit_time`, `seed`.`appeal_status`, `seed`.`archive_time`,
       @performance_audit_user, NOW(), @performance_audit_user, NOW(), b'0', @demo_tenant_id
FROM (
  SELECT @performance_archived_plan_id AS `plan_id`, 4 AS `status`, 2 AS `process_status`,
         8 AS `stage_type`, 5 AS `stage_sort`, 92.50 AS `score`, 'A' AS `result_level`,
         1.20 AS `coefficient`, NOW() AS `result_confirmation_time`, 2 AS `result_audit_status`,
         NOW() AS `result_audit_time`, '审核通过' AS `result_audit_reason`, NULL AS `appeal_reason`,
         NULL AS `appeal_submit_time`, 0 AS `appeal_status`, NOW() AS `archive_time`
  UNION ALL SELECT @performance_result_plan_id, 3, 1, 6, 3, 88.00, 'B+', 1.10, NULL, 2, NOW(), '审核通过', NULL, NULL, 0, NULL
  UNION ALL SELECT @performance_audit_plan_id, 3, 1, 5, 2, 89.00, 'B+', 1.10, NULL, 1, NULL, NULL, NULL, NULL, 0, NULL
  UNION ALL SELECT @performance_appeal_plan_id, 3, 1, 7, 4, 85.00, 'B+', 1.10, NOW(), 2, NOW(), '审核通过', '对绩效结果存在异议', NOW(), 1, NULL
  UNION ALL SELECT @performance_target_plan_id, 3, 1, 2, 2, 0.00, NULL, 1.00, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL
  UNION ALL SELECT @performance_fill_plan_id, 3, 1, 1, 1, 0.00, NULL, 1.00, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL
  UNION ALL SELECT @performance_review_plan_id, 3, 1, 4, 1, 0.00, NULL, 1.00, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL
) `seed`
WHERE `seed`.`plan_id` IS NOT NULL AND @admin_employee_id IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_performance_assessment` `existing`
    WHERE `existing`.`plan_id` = `seed`.`plan_id` AND `existing`.`employee_id` = @admin_employee_id
      AND `existing`.`deleted` = b'0'
  );

SET @performance_archived_assessment_id = (SELECT `id` FROM `hrm_performance_assessment` WHERE `plan_id` = @performance_archived_plan_id AND `employee_id` = @admin_employee_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_result_assessment_id = (SELECT `id` FROM `hrm_performance_assessment` WHERE `plan_id` = @performance_result_plan_id AND `employee_id` = @admin_employee_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_audit_assessment_id = (SELECT `id` FROM `hrm_performance_assessment` WHERE `plan_id` = @performance_audit_plan_id AND `employee_id` = @admin_employee_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_appeal_assessment_id = (SELECT `id` FROM `hrm_performance_assessment` WHERE `plan_id` = @performance_appeal_plan_id AND `employee_id` = @admin_employee_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_target_assessment_id = (SELECT `id` FROM `hrm_performance_assessment` WHERE `plan_id` = @performance_target_plan_id AND `employee_id` = @admin_employee_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_fill_assessment_id = (SELECT `id` FROM `hrm_performance_assessment` WHERE `plan_id` = @performance_fill_plan_id AND `employee_id` = @admin_employee_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);
SET @performance_review_assessment_id = (SELECT `id` FROM `hrm_performance_assessment` WHERE `plan_id` = @performance_review_plan_id AND `employee_id` = @admin_employee_id AND `deleted` = b'0' ORDER BY `id` DESC LIMIT 1);

INSERT INTO `hrm_performance_assessment_dimension` (
  `assessment_id`, `name`, `quota_type`, `weight`, `remark`, `allow_edit`, `sort`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `assessment`.`id`, '工作目标', 1, 100.00, '员工端演示绩效维度', b'1', 1,
       @performance_audit_user, NOW(), @performance_audit_user, NOW(), b'0', @demo_tenant_id
FROM `hrm_performance_assessment` `assessment`
WHERE `assessment`.`id` IN (
    @performance_archived_assessment_id, @performance_result_assessment_id,
    @performance_audit_assessment_id, @performance_appeal_assessment_id,
    @performance_target_assessment_id, @performance_fill_assessment_id,
    @performance_review_assessment_id
  )
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_performance_assessment_dimension` `existing`
    WHERE `existing`.`assessment_id` = `assessment`.`id` AND `existing`.`deleted` = b'0'
  );

INSERT INTO `hrm_performance_assessment_quota` (
  `assessment_id`, `dimension_id`, `preset`, `name`, `description`, `standard`, `weight`, `score_type`,
  `target_value`, `actual_value`, `self_score`, `reviewer_score`, `final_score`, `sort`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `dimension`.`assessment_id`, `dimension`.`id`, b'1', `quota`.`name`, `quota`.`description`,
       `quota`.`standard`, `quota`.`weight`, 1, `quota`.`target_value`, `quota`.`actual_value`,
       IF(`assessment`.`score` > 0, `assessment`.`score`, 0),
       IF(`assessment`.`score` > 0, `assessment`.`score`, 0),
       IF(`assessment`.`score` > 0, `assessment`.`score`, 0), `quota`.`sort`,
       @performance_audit_user, NOW(), @performance_audit_user, NOW(), b'0', @demo_tenant_id
FROM `hrm_performance_assessment_dimension` `dimension`
JOIN `hrm_performance_assessment` `assessment` ON `assessment`.`id` = `dimension`.`assessment_id`
CROSS JOIN (
  SELECT '项目交付' AS `name`, '完成核心项目里程碑' AS `description`,
         '按期交付且质量达标' AS `standard`, 40.00 AS `weight`, '按期完成核心项目交付' AS `target_value`,
         '核心项目已按期交付' AS `actual_value`, 1 AS `sort`
  UNION ALL SELECT '质量改进', '降低线上缺陷并推进复盘', '关键缺陷闭环率达到 95%', 35.00,
                   '关键缺陷闭环率达到 95%', '关键缺陷闭环率达到 96%', 2
  UNION ALL SELECT '团队协作', '支持跨团队协作与知识分享', '完成至少 2 次分享或评审', 25.00,
                   '完成至少 2 次分享或评审', '已完成 3 次分享和评审', 3
) `quota`
WHERE `dimension`.`assessment_id` IN (
    @performance_archived_assessment_id, @performance_result_assessment_id,
    @performance_audit_assessment_id, @performance_appeal_assessment_id,
    @performance_target_assessment_id, @performance_fill_assessment_id,
    @performance_review_assessment_id
  )
  AND `dimension`.`deleted` = b'0'
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_performance_assessment_quota` `existing`
    WHERE `existing`.`dimension_id` = `dimension`.`id` AND `existing`.`name` = `quota`.`name`
      AND `existing`.`deleted` = b'0'
  );

INSERT INTO `hrm_performance_assessment_stage` (
  `assessment_id`, `type`, `name`, `handler_employee_id`, `rater_type`, `weight`,
  `scoring_type`, `visible_content`, `required_setting`, `reject_authority`, `sort`, `status`,
  `score`, `result_level`, `comment`, `submit_time`, `deadline_time`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `seed`.`assessment_id`, `seed`.`type`,
       CASE `seed`.`type` WHEN 1 THEN '员工填写' WHEN 2 THEN '目标确认' WHEN 4 THEN '指定员工评分'
         WHEN 5 THEN '结果审核' WHEN 6 THEN '结果确认' WHEN 7 THEN '申诉确认' ELSE '结束' END,
       IF(`seed`.`type` = 10, NULL, @admin_employee_id),
       IF(`seed`.`type` = 4, 3, NULL), IF(`seed`.`type` = 4, 100.00, NULL),
       IF(`seed`.`type` = 4, 1, NULL), IF(`seed`.`type` = 4, 2, NULL),
       IF(`seed`.`type` = 4, b'1', NULL), IF(`seed`.`type` = 4, b'0', NULL),
       `seed`.`sort`, `seed`.`status`,
       IF(`seed`.`type` = 4 AND `seed`.`status` = 1, `assessment`.`score`, NULL),
       IF(`seed`.`type` = 4 AND `seed`.`status` = 1, `assessment`.`result_level`, NULL),
       IF(`seed`.`status` = 1, '演示节点已完成', NULL),
       IF(`seed`.`status` = 1, NOW(), NULL),
       IF(`seed`.`type` = 7 AND `seed`.`status` = 2, DATE_ADD(NOW(), INTERVAL 2 DAY), NULL),
       @performance_audit_user, NOW(), @performance_audit_user, NOW(), b'0', @demo_tenant_id
FROM (
  SELECT @performance_archived_assessment_id AS `assessment_id`, 4 AS `type`, 1 AS `sort`, 1 AS `status`
  UNION ALL SELECT @performance_archived_assessment_id, 5, 2, 1
  UNION ALL SELECT @performance_archived_assessment_id, 6, 3, 1
  UNION ALL SELECT @performance_archived_assessment_id, 7, 4, 0
  UNION ALL SELECT @performance_archived_assessment_id, 10, 5, 1
  UNION ALL SELECT @performance_result_assessment_id, 4, 1, 1
  UNION ALL SELECT @performance_result_assessment_id, 5, 2, 1
  UNION ALL SELECT @performance_result_assessment_id, 6, 3, 2
  UNION ALL SELECT @performance_result_assessment_id, 7, 4, 0
  UNION ALL SELECT @performance_result_assessment_id, 10, 5, 0
  UNION ALL SELECT @performance_audit_assessment_id, 4, 1, 1
  UNION ALL SELECT @performance_audit_assessment_id, 5, 2, 2
  UNION ALL SELECT @performance_audit_assessment_id, 6, 3, 0
  UNION ALL SELECT @performance_audit_assessment_id, 7, 4, 0
  UNION ALL SELECT @performance_audit_assessment_id, 10, 5, 0
  UNION ALL SELECT @performance_appeal_assessment_id, 4, 1, 1
  UNION ALL SELECT @performance_appeal_assessment_id, 5, 2, 1
  UNION ALL SELECT @performance_appeal_assessment_id, 6, 3, 5
  UNION ALL SELECT @performance_appeal_assessment_id, 7, 4, 2
  UNION ALL SELECT @performance_appeal_assessment_id, 10, 5, 0
  UNION ALL SELECT @performance_target_assessment_id, 1, 1, 1
  UNION ALL SELECT @performance_target_assessment_id, 2, 2, 2
  UNION ALL SELECT @performance_target_assessment_id, 4, 3, 0
  UNION ALL SELECT @performance_target_assessment_id, 5, 4, 0
  UNION ALL SELECT @performance_target_assessment_id, 6, 5, 0
  UNION ALL SELECT @performance_target_assessment_id, 7, 6, 0
  UNION ALL SELECT @performance_target_assessment_id, 10, 7, 0
  UNION ALL SELECT @performance_fill_assessment_id, 1, 1, 2
  UNION ALL SELECT @performance_fill_assessment_id, 4, 2, 0
  UNION ALL SELECT @performance_fill_assessment_id, 5, 3, 0
  UNION ALL SELECT @performance_fill_assessment_id, 6, 4, 0
  UNION ALL SELECT @performance_fill_assessment_id, 7, 5, 0
  UNION ALL SELECT @performance_fill_assessment_id, 10, 6, 0
  UNION ALL SELECT @performance_review_assessment_id, 4, 1, 2
  UNION ALL SELECT @performance_review_assessment_id, 5, 2, 0
  UNION ALL SELECT @performance_review_assessment_id, 6, 3, 0
  UNION ALL SELECT @performance_review_assessment_id, 7, 4, 0
  UNION ALL SELECT @performance_review_assessment_id, 10, 5, 0
) `seed`
JOIN `hrm_performance_assessment` `assessment` ON `assessment`.`id` = `seed`.`assessment_id`
WHERE `seed`.`assessment_id` IS NOT NULL
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_performance_assessment_stage` `existing`
    WHERE `existing`.`assessment_id` = `seed`.`assessment_id` AND `existing`.`type` = `seed`.`type`
      AND `existing`.`sort` = `seed`.`sort` AND `existing`.`deleted` = b'0'
  );

INSERT INTO `hrm_performance_assessment_quota_score` (
  `assessment_stage_id`, `assessment_quota_id`, `score`, `comment`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `stage`.`id`, `quota`.`id`, `assessment`.`score`, '演示评分已完成',
       @performance_audit_user, NOW(), @performance_audit_user, NOW(), b'0', @demo_tenant_id
FROM `hrm_performance_assessment_stage` `stage`
JOIN `hrm_performance_assessment` `assessment` ON `assessment`.`id` = `stage`.`assessment_id`
JOIN `hrm_performance_assessment_quota` `quota` ON `quota`.`assessment_id` = `assessment`.`id`
WHERE `stage`.`type` = 4 AND `stage`.`status` = 1 AND `assessment`.`score` > 0
  AND `stage`.`deleted` = b'0' AND `quota`.`deleted` = b'0'
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_performance_assessment_quota_score` `existing`
    WHERE `existing`.`assessment_stage_id` = `stage`.`id`
      AND `existing`.`assessment_quota_id` = `quota`.`id` AND `existing`.`deleted` = b'0'
  );

INSERT INTO `hrm_performance_assessment_appeal_record` (
  `assessment_id`, `stage_id`, `status`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `assessment`.`id`, `stage`.`id`, 0, @performance_audit_user, NOW(),
       @performance_audit_user, NOW(), b'0', @demo_tenant_id
FROM `hrm_performance_assessment` `assessment`
JOIN `hrm_performance_assessment_stage` `stage`
  ON `stage`.`assessment_id` = `assessment`.`id` AND `stage`.`type` = 4 AND `stage`.`deleted` = b'0'
WHERE `assessment`.`id` = @performance_appeal_assessment_id
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_performance_assessment_appeal_record` `existing`
    WHERE `existing`.`assessment_id` = `assessment`.`id` AND `existing`.`stage_id` = `stage`.`id`
      AND `existing`.`deleted` = b'0'
  );

-- ==================== 招聘候选人演示数据 ====================
-- 补齐候选人 1 至 8 的业务状态，每个状态至少 10 条；脚本重复执行时不会继续堆叠数据。
INSERT INTO `hrm_recruit_post` (
  `post_name`, `dept_id`, `job_nature`, `area_id`, `recruit_num`, `reason`, `work_time`, `education_require`,
  `min_salary`, `max_salary`, `salary_unit`, `min_age`, `max_age`, `latest_entry_time`, `owner_employee_id`,
  `interview_employee_ids`, `description`, `emergency_level`, `post_type_id`, `status`, `creator`, `create_time`,
  `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `seed`.`post_name`, `seed`.`dept_id`, `seed`.`job_nature`, 440300, `seed`.`recruit_num`, '业务发展补充人员',
       `seed`.`work_time`, `seed`.`education_require`, `seed`.`min_salary`, `seed`.`max_salary`, 2, 20, 38,
       DATE_ADD(NOW(), INTERVAL 45 DAY), @admin_employee_id, CAST(@demo_leader_employee_id AS CHAR),
       `seed`.`description`, `seed`.`emergency_level`, `seed`.`post_type_id`, 1,
       'admin', NOW(), 'admin', NOW(), b'0', @demo_tenant_id
FROM (
  SELECT 'Java 后端工程师' AS `post_name`, 103 AS `dept_id`, 1 AS `job_nature`, 5 AS `recruit_num`,
         4 AS `work_time`, 4 AS `education_require`, 18000.00 AS `min_salary`, 30000.00 AS `max_salary`,
         '负责企业应用后端架构与业务研发' AS `description`, 1 AS `emergency_level`, 4 AS `post_type_id`
  UNION ALL
  SELECT '前端开发工程师', 103, 1, 4, 3, 4, 16000.00, 26000.00, '负责中后台产品的前端研发与体验优化', 1, 5
  UNION ALL
  SELECT '测试工程师', 103, 1, 3, 3, 3, 13000.00, 22000.00, '负责产品质量保障、自动化测试与交付验收', 2, 6
  UNION ALL
  SELECT '产品经理', 102, 1, 2, 4, 4, 18000.00, 28000.00, '负责人力资源产品规划、需求分析与项目推进', 2, 7
  UNION ALL
  SELECT '数据分析实习生', 105, 2, 3, 1, 3, 5000.00, 7000.00, '协助完成业务数据分析、报表搭建与专题研究', 2, 12
  UNION ALL
  SELECT '人力资源专员', 102, 1, 2, 3, 4, 10000.00, 16000.00, '负责招聘、员工关系与人力资源运营支持', 2, 10
) `seed`
WHERE NOT EXISTS (
  SELECT 1 FROM `hrm_recruit_post` `existing`
  WHERE `existing`.`post_name` = `seed`.`post_name` AND `existing`.`tenant_id` = @demo_tenant_id
    AND `existing`.`deleted` = b'0'
);

SET @demo_candidate_post_1 = (SELECT `id` FROM `hrm_recruit_post` WHERE `post_name` = 'Java 后端工程师' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` LIMIT 1);
SET @demo_candidate_post_2 = (SELECT `id` FROM `hrm_recruit_post` WHERE `post_name` = '前端开发工程师' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` LIMIT 1);
SET @demo_candidate_post_3 = (SELECT `id` FROM `hrm_recruit_post` WHERE `post_name` = '测试工程师' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` LIMIT 1);
SET @demo_candidate_post_4 = (SELECT `id` FROM `hrm_recruit_post` WHERE `post_name` = '产品经理' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` LIMIT 1);
SET @demo_candidate_post_5 = (SELECT `id` FROM `hrm_recruit_post` WHERE `post_name` = '数据分析实习生' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` LIMIT 1);
SET @demo_candidate_post_6 = (SELECT `id` FROM `hrm_recruit_post` WHERE `post_name` = '人力资源专员' AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0' ORDER BY `id` LIMIT 1);

SET @demo_candidate_missing_1 = GREATEST(0, 10 - (SELECT COUNT(*) FROM `hrm_recruit_candidate` WHERE `status` = 1 AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'));
SET @demo_candidate_missing_2 = GREATEST(0, 10 - (SELECT COUNT(*) FROM `hrm_recruit_candidate` WHERE `status` = 2 AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'));
SET @demo_candidate_missing_3 = GREATEST(0, 10 - (SELECT COUNT(*) FROM `hrm_recruit_candidate` WHERE `status` = 3 AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'));
SET @demo_candidate_missing_4 = GREATEST(0, 10 - (SELECT COUNT(*) FROM `hrm_recruit_candidate` WHERE `status` = 4 AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'));
SET @demo_candidate_missing_5 = GREATEST(0, 10 - (SELECT COUNT(*) FROM `hrm_recruit_candidate` WHERE `status` = 5 AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'));
SET @demo_candidate_missing_6 = GREATEST(0, 10 - (SELECT COUNT(*) FROM `hrm_recruit_candidate` WHERE `status` = 6 AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'));
SET @demo_candidate_missing_7 = GREATEST(0, 10 - (SELECT COUNT(*) FROM `hrm_recruit_candidate` WHERE `status` = 7 AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'));
SET @demo_candidate_missing_8 = GREATEST(0, 10 - (SELECT COUNT(*) FROM `hrm_recruit_candidate` WHERE `status` = 8 AND `tenant_id` = @demo_tenant_id AND `deleted` = b'0'));

INSERT INTO `hrm_recruit_candidate` (
  `name`, `mobile`, `sex`, `age`, `email`, `post_id`, `stage_number`, `work_time`, `education`,
  `graduate_school`, `latest_work_place`, `channel_id`, `remark`, `status`, `eliminate`,
  `status_update_time`, `entry_time`, `resume_urls`, `creator`, `create_time`, `updater`, `update_time`,
  `deleted`, `tenant_id`
)
SELECT CONCAT(`seed`.`surname`, `seed`.`given_name`),
       CONCAT('139', LPAD(`seed`.`status`, 2, '0'), LPAD(`seed`.`seq`, 6, '0')),
       IF(MOD(`seed`.`status` + `seed`.`seq`, 2) = 0, 1, 2),
       22 + MOD(`seed`.`status` * 3 + `seed`.`seq`, 14),
       CONCAT('candidate.', `seed`.`status`, '.', `seed`.`seq`, '@example.com'),
       ELT(MOD(`seed`.`status` + `seed`.`seq` - 2, 6) + 1,
           @demo_candidate_post_1, @demo_candidate_post_2, @demo_candidate_post_3,
           @demo_candidate_post_4, @demo_candidate_post_5, @demo_candidate_post_6),
       IF(`seed`.`status` >= 3, 1, NULL), MOD(`seed`.`status` + `seed`.`seq`, 9),
       4 + MOD(`seed`.`status` + `seed`.`seq`, 4),
       ELT(MOD(`seed`.`seq` - 1, 10) + 1, '深圳大学', '华南理工大学', '中山大学', '暨南大学', '广东工业大学',
           '南方科技大学', '武汉大学', '湖南大学', '厦门大学', '电子科技大学'),
       ELT(MOD(`seed`.`status` + `seed`.`seq` - 2, 8) + 1, '南山科技', '鹏城信息', '湾区智能', '前海数科',
           '深圳创新研究院', '未来网络', '云端互联', '南方数据'),
       MOD(`seed`.`status` + `seed`.`seq` - 2, 14) + 1,
       CONCAT('HRM 候选人状态演示数据（', `seed`.`status_name`, '）'), `seed`.`status`,
       IF(`seed`.`status` = 7, ELT(MOD(`seed`.`seq` - 1, 4) + 1, '简历不匹配', '薪资不匹配', '面试未通过', '候选人放弃'), NULL),
       DATE_SUB(NOW(), INTERVAL (`seed`.`status` * 2 + `seed`.`seq`) DAY),
       CASE `seed`.`status`
         WHEN 6 THEN DATE_ADD(CURDATE(), INTERVAL `seed`.`seq` DAY)
         WHEN 8 THEN DATE_SUB(CURDATE(), INTERVAL `seed`.`seq` DAY)
         ELSE NULL
       END,
       NULL, CAST(@admin_user_id AS CHAR),
       DATE_SUB(NOW(), INTERVAL (60 + `seed`.`status` * 2 + `seed`.`seq`) DAY),
       CAST(@admin_user_id AS CHAR), NOW(), b'0', @demo_tenant_id
FROM (
  SELECT `status_seed`.`status`, `status_seed`.`status_name`, `status_seed`.`given_name`,
         `person_seed`.`seq`, `person_seed`.`surname`
  FROM (
    SELECT 1 AS `status`, '新候选人' AS `status_name`, '语桐' AS `given_name`
    UNION ALL SELECT 2, '初选通过', '子轩'
    UNION ALL SELECT 3, '安排面试', '思远'
    UNION ALL SELECT 4, '面试通过', '嘉宁'
    UNION ALL SELECT 5, '已发 offer', '若琳'
    UNION ALL SELECT 6, '待入职', '俊杰'
    UNION ALL SELECT 7, '已淘汰', '晨曦'
    UNION ALL SELECT 8, '已入职', '宇航'
  ) `status_seed`
  CROSS JOIN (
    SELECT 1 AS `seq`, '陈' AS `surname`
    UNION ALL SELECT 2, '林'
    UNION ALL SELECT 3, '黄'
    UNION ALL SELECT 4, '赵'
    UNION ALL SELECT 5, '周'
    UNION ALL SELECT 6, '吴'
    UNION ALL SELECT 7, '徐'
    UNION ALL SELECT 8, '孙'
    UNION ALL SELECT 9, '胡'
    UNION ALL SELECT 10, '朱'
  ) `person_seed`
) `seed`
WHERE `seed`.`seq` <= CASE `seed`.`status`
        WHEN 1 THEN @demo_candidate_missing_1 WHEN 2 THEN @demo_candidate_missing_2
        WHEN 3 THEN @demo_candidate_missing_3 WHEN 4 THEN @demo_candidate_missing_4
        WHEN 5 THEN @demo_candidate_missing_5 WHEN 6 THEN @demo_candidate_missing_6
        WHEN 7 THEN @demo_candidate_missing_7 WHEN 8 THEN @demo_candidate_missing_8
      END
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_recruit_candidate` `existing`
    WHERE `existing`.`mobile` = CONCAT('139', LPAD(`seed`.`status`, 2, '0'), LPAD(`seed`.`seq`, 6, '0'))
      AND `existing`.`tenant_id` = @demo_tenant_id AND `existing`.`deleted` = b'0'
  );

-- 面试相关状态补齐当前轮次记录，便于演示面试时间、面试官和结果筛选。
INSERT INTO `hrm_recruit_interview` (
  `candidate_id`, `type`, `stage_number`, `interview_employee_id`, `other_interview_employee_ids`,
  `interview_time`, `address`, `remark`, `result`, `evaluate`, `cancel_reason`, `creator`, `create_time`,
  `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `candidate`.`id`, MOD(CAST(RIGHT(`candidate`.`mobile`, 2) AS UNSIGNED), 3) + 1, 1,
       @admin_employee_id, IF(@demo_leader_employee_id IS NULL, NULL, CAST(@demo_leader_employee_id AS CHAR)),
       CASE `candidate`.`status`
         WHEN 3 THEN DATE_ADD(NOW(), INTERVAL (CAST(RIGHT(`candidate`.`mobile`, 2) AS UNSIGNED) + 1) DAY)
         ELSE DATE_SUB(NOW(), INTERVAL (CAST(RIGHT(`candidate`.`mobile`, 2) AS UNSIGNED) + 1) DAY)
       END,
       '深圳总公司 18 层会议室', '候选人状态演示面试记录',
       CASE
         WHEN `candidate`.`status` = 3 AND MOD(CAST(RIGHT(`candidate`.`mobile`, 2) AS UNSIGNED), 5) = 0 THEN 4
         WHEN `candidate`.`status` = 3 THEN 1 WHEN `candidate`.`status` = 7 THEN 3 ELSE 2
       END,
       CASE `candidate`.`status`
         WHEN 3 THEN NULL WHEN 7 THEN '专业经验与当前职位要求尚有差距'
         ELSE '专业基础扎实，沟通和逻辑表达良好' END,
       IF(`candidate`.`status` = 3 AND MOD(CAST(RIGHT(`candidate`.`mobile`, 2) AS UNSIGNED), 5) = 0,
          '候选人时间冲突，本轮面试取消', NULL),
       CAST(@admin_user_id AS CHAR), NOW(), CAST(@admin_user_id AS CHAR), NOW(), b'0', @demo_tenant_id
FROM `hrm_recruit_candidate` `candidate`
WHERE `candidate`.`tenant_id` = @demo_tenant_id AND `candidate`.`deleted` = b'0'
  AND `candidate`.`status` IN (3, 4, 5, 6, 7, 8)
  AND `candidate`.`mobile` REGEXP '^1390[1-9][0-9]{6}$'
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_recruit_interview` `existing`
    WHERE `existing`.`candidate_id` = `candidate`.`id` AND `existing`.`stage_number` = 1
      AND `existing`.`tenant_id` = @demo_tenant_id AND `existing`.`deleted` = b'0'
  );

-- 待入职和已入职候选人同步生成员工档案，保持招聘状态与员工数据一致。
INSERT INTO `hrm_employee` (
  `name`, `job_number`, `mobile`, `sex`, `email`, `age`, `highest_education`, `dept_id`,
  `entry_status`, `status`, `type`, `entry_time`, `probation`, `regular_time`, `post_name`, `work_city`,
  `work_address`, `channel_id`, `company_age_start_time`, `company_age`, `candidate_id`, `remark`,
  `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`
)
SELECT `candidate`.`name`, CONCAT('DEMO-C-', `candidate`.`status`, '-', RIGHT(`candidate`.`mobile`, 6)),
       `candidate`.`mobile`, `candidate`.`sex`, `candidate`.`email`, `candidate`.`age`,
       CASE `candidate`.`education` WHEN 4 THEN 7 WHEN 5 THEN 8 WHEN 6 THEN 9 WHEN 7 THEN 10 END,
       `post`.`dept_id`, IF(`candidate`.`status` = 6, 2, 1), 2, 1, `candidate`.`entry_time`, 3,
       DATE_ADD(`candidate`.`entry_time`, INTERVAL 3 MONTH), `post`.`post_name`, '深圳市', '深圳总公司',
       `candidate`.`channel_id`, `candidate`.`entry_time`, 0, `candidate`.`id`, '由 HRM 候选人演示数据生成',
       CAST(@admin_user_id AS CHAR), NOW(), CAST(@admin_user_id AS CHAR), NOW(), b'0', @demo_tenant_id
FROM `hrm_recruit_candidate` `candidate`
LEFT JOIN `hrm_recruit_post` `post` ON `post`.`id` = `candidate`.`post_id` AND `post`.`deleted` = b'0'
WHERE `candidate`.`tenant_id` = @demo_tenant_id AND `candidate`.`deleted` = b'0'
  AND `candidate`.`status` IN (6, 8) AND `candidate`.`mobile` REGEXP '^1390[1-9][0-9]{6}$'
  AND NOT EXISTS (
    SELECT 1 FROM `hrm_employee` `existing`
    WHERE `existing`.`candidate_id` = `candidate`.`id` AND `existing`.`tenant_id` = @demo_tenant_id
      AND `existing`.`deleted` = b'0'
  );

COMMIT;
