-- 劳务派遣单位表
DROP TABLE IF EXISTS `labor_client_company`;
-- CREATE TABLE `labor_client_company` (
CREATE TABLE `labor_client_company` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(100) NOT NULL COMMENT '单位名称',
  `leader` varchar(50) DEFAULT NULL COMMENT '负责人',
  `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱地址',
  `address` varchar(200) DEFAULT NULL COMMENT '单位地址',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注信息',
  `employee_count` int DEFAULT 0 COMMENT '员工数量',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id`      bigint                                                        NULL     DEFAULT 0 COMMENT '租户ID',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='劳务派遣单位表';
-- 劳务考勤表
DROP TABLE IF EXISTS `labor_attendance`;
CREATE TABLE `labor_attendance` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '考勤ID',
  `employee_id` varchar(16) NOT NULL COMMENT '员工编号',
  `id_card_number` varchar(18) NOT NULL COMMENT '身份证号码',
  `username` varchar(50) NOT NULL COMMENT '员工姓名',
  `dispatch_company` varchar(100) DEFAULT NULL COMMENT '派遣单位',
  `entry_date` date DEFAULT NULL COMMENT '入职时间',
  `attendance_period` varchar(20) NOT NULL COMMENT '考勤周期(格式:YYYY-MM)',
  `standard_hours` decimal(10,2) DEFAULT 0 COMMENT '标准工时(小时)',
  `overtime_hours` decimal(10,2) DEFAULT 0 COMMENT '加班时间(小时)',
  `absence_hours` decimal(10,2) DEFAULT 0 COMMENT '缺勤时间(小时)',
  `annual_leave_standard` decimal(10,2) DEFAULT 0 COMMENT '年假标准(天)',
  `used_leave_days` decimal(10,2) DEFAULT 0 COMMENT '已请天数(天)',
  `remaining_leave_days` decimal(10,2) DEFAULT 0 COMMENT '剩余年假(天)',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NULL DEFAULT 0 COMMENT '租户ID',
  PRIMARY KEY (`id`),
  KEY `idx_id_card_number` (`id_card_number`),
  KEY `idx_attendance_period` (`attendance_period`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='劳务考勤表';

-- 社保信息表
DROP TABLE IF EXISTS `labor_insurance`;
CREATE TABLE `labor_insurance` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `employee_id` bigint NOT NULL COMMENT '员工ID',
  `company` varchar(100) DEFAULT NULL COMMENT '用工单位',
  `name` varchar(50) DEFAULT NULL COMMENT '姓名',
  `id_number` varchar(18) DEFAULT NULL COMMENT '身份证号',
  `entry_date` date DEFAULT NULL COMMENT '入职日期',
  -- 社保基数
  `pension_base` decimal(10,2) DEFAULT NULL COMMENT '社保基数*养老',
  `other_insurance_base` decimal(10,2) DEFAULT NULL COMMENT '社保基数*其他',
  `housing_fund_base` decimal(10,2) DEFAULT NULL COMMENT '公积金基数',
  `housing_fund` decimal(10,2) DEFAULT NULL COMMENT '住房公积金',
  -- 社保扣款
  `pension_insurance` decimal(10,2) DEFAULT NULL COMMENT '养老保险',
  `medical_insurance` decimal(10,2) DEFAULT NULL COMMENT '医疗保险',
  `unemployment_insurance` decimal(10,2) DEFAULT NULL COMMENT '失业保险',
  `total_insurance_deduction` decimal(10,2) DEFAULT NULL COMMENT '社保和公积金代扣小计',
  -- 税金
  `current_month_tax` decimal(10,2) DEFAULT NULL COMMENT '当月应缴税金',
  -- 单位缴纳部分
  `company_pension` decimal(10,2) DEFAULT NULL COMMENT '养老保险(单位)',
  `local_pension_supplement` decimal(10,2) DEFAULT NULL COMMENT '地补养老保险',
  `company_medical` decimal(10,2) DEFAULT NULL COMMENT '医疗保险(单位)',
  `company_unemployment` decimal(10,2) DEFAULT NULL COMMENT '失业保险(单位)',
  `work_injury_insurance` decimal(10,2) DEFAULT NULL COMMENT '工伤保险',
  `maternity_insurance` decimal(10,2) DEFAULT NULL COMMENT '生育保险',
  `company_housing_fund` decimal(10,2) DEFAULT NULL COMMENT '住房公积金(单位)',
  `total_company_contribution` decimal(10,2) DEFAULT NULL COMMENT '社保和公积金小计',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NULL DEFAULT 0 COMMENT '租户ID',
  PRIMARY KEY (`id`),
  KEY `idx_employee_id` (`employee_id`),
  KEY `idx_id_number` (`id_number`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社保信息表';

-- 薪资表
DROP TABLE IF EXISTS `labor_salary`;
CREATE TABLE `labor_salary` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '薪资ID',
  `employee_id` bigint NOT NULL COMMENT '员工ID',
  `company` varchar(100) DEFAULT NULL COMMENT '用工单位',
  `position` varchar(100) DEFAULT NULL COMMENT '岗位',
  `name` varchar(50) DEFAULT NULL COMMENT '姓名',
  `id_number` varchar(18) DEFAULT NULL COMMENT '身份证号',
  `entry_date` date DEFAULT NULL COMMENT '入职日期',
  -- 薪资信息
  `monthly_salary` decimal(10,2) DEFAULT NULL COMMENT '月薪',
  `overtime_pay` decimal(10,2) DEFAULT NULL COMMENT '加班费',
  `allowance` decimal(10,2) DEFAULT NULL COMMENT '津贴',
  `other_subsidies` decimal(10,2) DEFAULT NULL COMMENT '其他补贴',
  `deductions` decimal(10,2) DEFAULT NULL COMMENT '扣款',
  `gross_salary` decimal(10,2) DEFAULT NULL COMMENT '应发工资',
  -- 社保信息
  `pension_base` decimal(10,2) DEFAULT NULL COMMENT '社保基数(养老)',
  `other_insurance_base` decimal(10,2) DEFAULT NULL COMMENT '社保基数(其他)',
  `housing_fund_base` decimal(10,2) DEFAULT NULL COMMENT '公积金基数',
  `housing_fund` decimal(10,2) DEFAULT NULL COMMENT '住房公积金',
  `pension_insurance` decimal(10,2) DEFAULT NULL COMMENT '养老保险',
  `medical_insurance` decimal(10,2) DEFAULT NULL COMMENT '医疗保险',
  `unemployment_insurance` decimal(10,2) DEFAULT NULL COMMENT '失业保险',
  `total_insurance_deduction` decimal(10,2) DEFAULT NULL COMMENT '社保公积金扣款合计',
  -- 税务信息
  `pretax_salary` decimal(10,2) DEFAULT NULL COMMENT '税前工资',
  `accumulated_salary` decimal(10,2) DEFAULT NULL COMMENT '累计收入',
  `tax_deductions` decimal(10,2) DEFAULT NULL COMMENT '专项扣除',
  `tax_threshold` decimal(10,2) DEFAULT NULL COMMENT '起征点',
  `taxable_salary` decimal(10,2) DEFAULT NULL COMMENT '应纳税所得额',
  `total_tax` decimal(10,2) DEFAULT NULL COMMENT '累计税额',
  `paid_tax` decimal(10,2) DEFAULT NULL COMMENT '已缴税额',
  `current_month_tax` decimal(10,2) DEFAULT NULL COMMENT '本月税额',
  `post_tax_adjustment` decimal(10,2) DEFAULT NULL COMMENT '税后调整',
  `net_salary` decimal(10,2) DEFAULT NULL COMMENT '实发工资',
  -- 单位缴纳部分
  `pension_insurance2` decimal(10,2) DEFAULT NULL COMMENT '养老保险(单位)',
  `local_pension_supplement` decimal(10,2) DEFAULT NULL COMMENT '地方养老补充',
  `medical_insurance2` decimal(10,2) DEFAULT NULL COMMENT '医疗保险(单位)',
  `unemployment_insurance2` decimal(10,2) DEFAULT NULL COMMENT '失业保险(单位)',
  `work_injury_insurance` decimal(10,2) DEFAULT NULL COMMENT '工伤保险',
  `maternity_insurance` decimal(10,2) DEFAULT NULL COMMENT '生育保险',
  `housing_fund2` decimal(10,2) DEFAULT NULL COMMENT '住房公积金(单位)',
  `total_insurance` decimal(10,2) DEFAULT NULL COMMENT '社保公积金合计',
  `total_labor_cost` decimal(10,2) DEFAULT NULL COMMENT '用工成本合计',
  -- 银行信息
  `bank_card_number` varchar(20) DEFAULT NULL COMMENT '银行卡号',
  `bank_name` varchar(50) DEFAULT NULL COMMENT '银行名称',
  -- 其他费用
  `operation_fee` decimal(10,2) DEFAULT NULL COMMENT '操作费',
  `vat_and_surcharge` decimal(10,2) DEFAULT NULL COMMENT '增值税及附加',
  `remarks` varchar(500) DEFAULT NULL COMMENT '备注',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NULL DEFAULT 0 COMMENT '租户ID',
  PRIMARY KEY (`id`),
  KEY `idx_employee_id` (`employee_id`),
  KEY `idx_id_number` (`id_number`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='薪资表';

-- 员工信息表
DROP TABLE IF EXISTS `labor_employee`;
CREATE TABLE `labor_employee` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号，主键自增',
  `employee_id` varchar(16) NOT NULL COMMENT '员工ID',
  `username` varchar(50) DEFAULT NULL COMMENT '员工姓名',
  `dispatch_company` varchar(100) DEFAULT NULL COMMENT '派遣单位',
  `client_company_id` bigint NOT NULL COMMENT '用工单位',
  `dispatch_position` varchar(100) DEFAULT NULL COMMENT '派遣岗位',
  `id_number` varchar(18) DEFAULT NULL COMMENT '身份证号码',
  `hire_date` date DEFAULT NULL COMMENT '入职日期',
  `dispatch_months` int DEFAULT NULL COMMENT '派遣期限',
  `probation_months` int DEFAULT NULL COMMENT '试用期(月)',
  `education_background` varchar(50) DEFAULT NULL COMMENT '学历',
  `major` varchar(100) DEFAULT NULL COMMENT '专业',
  `year_of_graduation` varchar(10) DEFAULT NULL COMMENT '毕业年限',
  `previous_employer` varchar(100) DEFAULT NULL COMMENT '前任雇主',
  `mobile` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `emergency_contact` varchar(50) DEFAULT NULL COMMENT '紧急联系人',
  `bank_card_number` varchar(20) DEFAULT NULL COMMENT '银行卡号',
  `creator` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id` bigint NULL DEFAULT 0 COMMENT '租户ID',
  PRIMARY KEY (`id`),
  KEY `idx_id_number` (`id_number`),
  KEY `idx_mobile` (`mobile`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='员工信息表';
