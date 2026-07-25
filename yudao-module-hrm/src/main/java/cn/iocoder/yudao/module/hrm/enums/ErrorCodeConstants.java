package cn.iocoder.yudao.module.hrm.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * HRM 错误码枚举类
 *
 * HRM 系统，使用 1-050-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== 员工档案 1-050-100-000 ==========
    ErrorCode EMPLOYEE_NOT_EXISTS = new ErrorCode(1_050_100_000, "员工档案不存在");
    ErrorCode EMPLOYEE_JOB_NUMBER_DUPLICATE = new ErrorCode(1_050_100_001, "员工工号已存在");
    ErrorCode EMPLOYEE_USER_DUPLICATE = new ErrorCode(1_050_100_002, "系统用户已绑定员工档案");
    ErrorCode EMPLOYEE_MOBILE_DUPLICATE = new ErrorCode(1_050_100_003, "手机号已绑定员工档案");
    ErrorCode EMPLOYEE_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_050_100_006, "导入员工档案数据不能为空");
    ErrorCode EMPLOYEE_ID_NUMBER_INVALID = new ErrorCode(1_050_100_012, "身份证号码【{}】不合法");
    ErrorCode EMPLOYEE_STATUS_INVALID = new ErrorCode(1_050_100_013, "员工状态与聘用形式不匹配");
    ErrorCode EMPLOYEE_LEADER_INVALID = new ErrorCode(1_050_100_014, "直属上级不能是员工本人");

    // ========== 员工生命周期 1-050-100-004 ==========
    ErrorCode EMPLOYEE_CANDIDATE_CONVERTED = new ErrorCode(1_050_100_005, "招聘候选人已转为员工档案");
    ErrorCode EMPLOYEE_REHIRE_STATUS_INVALID = new ErrorCode(1_050_100_007, "只有已离职员工可以办理再入职");
    ErrorCode EMPLOYEE_REHIRE_DATA_INVALID = new ErrorCode(1_050_100_008, "再入职信息不合法");
    ErrorCode EMPLOYEE_CONFIRM_ENTRY_STATUS_INVALID = new ErrorCode(1_050_100_009, "只有待入职员工可以确认入职");
    ErrorCode EMPLOYEE_QUIT_STATUS_INVALID = new ErrorCode(1_050_100_010, "只有在职或待离职员工可以设置离职");
    ErrorCode EMPLOYEE_QUIT_CANCEL_STATUS_INVALID = new ErrorCode(1_050_100_011, "只有待离职员工可以取消离职");
    ErrorCode EMPLOYEE_CHANGE_STATUS_INVALID = new ErrorCode(1_050_100_025, "员工当前状态不允许办理【{}】");
    ErrorCode EMPLOYEE_CHANGE_REASON_INVALID = new ErrorCode(1_050_100_026, "【{}】的异动原因不合法");
    ErrorCode EMPLOYEE_QUIT_REASON_INVALID = new ErrorCode(1_050_100_027, "离职原因与离职类型不匹配");
    ErrorCode EMPLOYEE_QUIT_TIME_INVALID = new ErrorCode(1_050_100_028, "离职时间范围不合法");
    ErrorCode EMPLOYEE_RESOURCE_BELONG_INVALID = new ErrorCode(1_050_100_029, "员工{}不属于指定员工");
    ErrorCode EMPLOYEE_TIME_RANGE_INVALID = new ErrorCode(1_050_100_030, "{}的结束时间不能早于开始时间");
    ErrorCode EMPLOYEE_CONTRACT_DATA_INVALID = new ErrorCode(1_050_100_031, "员工合同信息不合法：{}");
    ErrorCode EMPLOYEE_CONFIRM_ENTRY_DATA_INVALID = new ErrorCode(1_050_100_032, "确认入职信息不合法");

    // ========== 员工教育经历 1-050-100-016 ==========
    ErrorCode EMPLOYEE_EDUCATION_EXPERIENCE_NOT_EXISTS =
            new ErrorCode(1_050_100_016, "员工教育经历不存在");

    // ========== 员工工作经历 1-050-100-017 ==========
    ErrorCode EMPLOYEE_WORK_EXPERIENCE_NOT_EXISTS = new ErrorCode(1_050_100_017, "员工工作经历不存在");

    // ========== 员工培训经历 1-050-100-018 ==========
    ErrorCode EMPLOYEE_TRAINING_EXPERIENCE_NOT_EXISTS =
            new ErrorCode(1_050_100_018, "员工培训经历不存在");

    // ========== 员工证书 1-050-100-019 ==========
    ErrorCode EMPLOYEE_CERTIFICATE_NOT_EXISTS = new ErrorCode(1_050_100_019, "员工证书不存在");

    // ========== 员工联系人 1-050-100-020 ==========
    ErrorCode EMPLOYEE_CONTACT_NOT_EXISTS = new ErrorCode(1_050_100_020, "员工联系人不存在");

    // ========== 员工合同 1-050-100-021 ==========
    ErrorCode EMPLOYEE_CONTRACT_NOT_EXISTS = new ErrorCode(1_050_100_021, "员工合同不存在");

    // ========== 员工离职信息 1-050-100-023 ==========
    ErrorCode EMPLOYEE_QUIT_INFO_NOT_EXISTS = new ErrorCode(1_050_100_023, "员工离职信息不存在");

    // ========== 员工字段配置 1-050-100-024 ==========
    ErrorCode EMPLOYEE_FIELD_CONFIG_INVALID = new ErrorCode(1_050_100_024, "员工字段配置【{}】不合法");

    // ========== 招聘职位 1-050-200-000 ==========
    ErrorCode RECRUIT_POST_NOT_EXISTS = new ErrorCode(1_050_200_000, "招聘职位不存在");

    // ========== 招聘候选人 1-050-200-001 ==========
    ErrorCode RECRUIT_CANDIDATE_NOT_EXISTS = new ErrorCode(1_050_200_001, "招聘候选人不存在");

    // ========== 招聘面试 1-050-200-002 ==========
    ErrorCode RECRUIT_INTERVIEW_NOT_EXISTS = new ErrorCode(1_050_200_002, "招聘面试不存在");
    ErrorCode RECRUIT_INTERVIEW_FINISHED = new ErrorCode(1_050_200_009, "已完成的招聘面试不允许修改安排");
    ErrorCode RECRUIT_INTERVIEW_CANCEL_REASON_REQUIRED =
            new ErrorCode(1_050_200_010, "取消面试时必须填写取消原因");

    // ========== 招聘渠道 1-050-200-003 ==========
    ErrorCode RECRUIT_CHANNEL_NOT_EXISTS = new ErrorCode(1_050_200_003, "招聘渠道不存在");
    ErrorCode RECRUIT_CHANNEL_SYSTEM_NAME_UPDATE_FORBIDDEN =
            new ErrorCode(1_050_200_005, "系统内置招聘渠道不允许修改名称");
    ErrorCode RECRUIT_CHANNEL_SYSTEM_DELETE_FORBIDDEN =
            new ErrorCode(1_050_200_006, "系统内置招聘渠道不允许删除");
    ErrorCode RECRUIT_CHANNEL_TRANSFER_SELF =
            new ErrorCode(1_050_200_007, "承接招聘渠道不能是待删除渠道");
    ErrorCode RECRUIT_CHANNEL_TRANSFER_DISABLED = new ErrorCode(1_050_200_008, "承接招聘渠道已停用");

    // ========== 招聘职位类型 1-050-200-004 ==========
    ErrorCode RECRUIT_POST_TYPE_NOT_EXISTS = new ErrorCode(1_050_200_004, "招聘职位类型不存在");

    // ========== 考勤组 1-050-300-002 ==========
    ErrorCode ATTENDANCE_GROUP_NOT_EXISTS = new ErrorCode(1_050_300_002, "考勤组不存在");
    ErrorCode ATTENDANCE_NAME_DUPLICATE = new ErrorCode(1_050_300_007, "考勤名称已存在");
    ErrorCode ATTENDANCE_DEFAULT_CANNOT_DELETE = new ErrorCode(1_050_300_008, "默认考勤配置不能删除");

    // ========== 考勤打卡 1-050-300-003 ==========
    ErrorCode ATTENDANCE_CLOCK_NOT_EXISTS = new ErrorCode(1_050_300_003, "打卡记录不存在");
    ErrorCode ATTENDANCE_CLOCK_NON_MANUAL_MODIFY_FORBIDDEN = new ErrorCode(1_050_300_028,
            "只有手工录入的打卡记录可以修改或删除");

    // ========== 考勤节假日 1-050-300-006 ==========
    ErrorCode ATTENDANCE_HOLIDAY_NOT_EXISTS = new ErrorCode(1_050_300_006, "考勤节假日不存在");
    ErrorCode ATTENDANCE_HOLIDAY_DATE_DUPLICATE = new ErrorCode(1_050_300_029, "该日期已配置为考勤节假日");

    // ========== 薪资配置 1-050-400-000 ==========
    ErrorCode SALARY_CONFIG_NOT_EXISTS = new ErrorCode(1_050_400_000, "薪资配置不存在");
    ErrorCode SALARY_CONFIG_INVALID = new ErrorCode(1_050_400_022,
            "首次设置计薪配置时，计薪周期、发薪设置和启用月份不能为空");

    // ========== 薪资组 1-050-400-001 ==========
    ErrorCode SALARY_GROUP_NOT_EXISTS = new ErrorCode(1_050_400_001, "薪资组不存在");
    ErrorCode SALARY_GROUP_NAME_DUPLICATE = new ErrorCode(1_050_400_002, "薪资组名称已存在");
    ErrorCode SALARY_GROUP_EMPLOYEE_CONFLICT = new ErrorCode(1_050_400_020, "所选员工已属于其他薪资组");
    ErrorCode SALARY_GROUP_DEPT_CONFLICT = new ErrorCode(1_050_400_021, "所选部门或其上下级部门已属于其他薪资组");

    // ========== 薪资项 1-050-400-003 ==========
    ErrorCode SALARY_OPTION_NOT_EXISTS = new ErrorCode(1_050_400_003, "薪资项不存在");
    ErrorCode SALARY_OPTION_CODE_DUPLICATE = new ErrorCode(1_050_400_004, "薪资项编码已存在");

    // ========== 薪资计税规则 1-050-400-005 ==========
    ErrorCode SALARY_TAX_RULE_NOT_EXISTS = new ErrorCode(1_050_400_005, "计税规则不存在");
    ErrorCode SALARY_TAX_RULE_CANNOT_MODIFY = new ErrorCode(1_050_400_019, "只能修改工资薪金所得税的计税周期");

    // ========== 薪资档案 1-050-400-006 ==========
    ErrorCode SALARY_ARCHIVES_NOT_EXISTS = new ErrorCode(1_050_400_006, "薪资档案不存在");
    ErrorCode SALARY_DATA_ILLEGAL = new ErrorCode(1_050_400_014, "薪资数据不合法");
    ErrorCode SALARY_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_050_400_015, "导入薪资档案数据不能为空");

    // ========== 定薪调薪记录 1-050-400-007 ==========
    ErrorCode SALARY_CHANGE_RECORD_NOT_EXISTS = new ErrorCode(1_050_400_007, "定薪调薪记录不存在");
    ErrorCode SALARY_PENDING_CHANGE_RECORD_EXISTS = new ErrorCode(1_050_400_016, "员工存在待生效的定薪调薪记录");
    ErrorCode SALARY_CHANGE_RECORD_STATUS_INVALID = new ErrorCode(1_050_400_017, "当前定薪调薪记录状态不允许执行该操作");

    // ========== 月度工资表 1-050-400-008 ==========
    ErrorCode SALARY_MONTH_RECORD_NOT_EXISTS = new ErrorCode(1_050_400_008, "月度工资表不存在");
    ErrorCode SALARY_MONTH_RECORD_EXISTS = new ErrorCode(1_050_400_009, "该月份工资表已存在");
    ErrorCode SALARY_MONTH_EMP_RECORD_NOT_EXISTS = new ErrorCode(1_050_400_010, "员工月度工资记录不存在");
    ErrorCode SALARY_MONTH_RECORD_STATUS_INVALID = new ErrorCode(1_050_400_018, "当前工资表状态不允许执行该操作");
    ErrorCode SALARY_MONTH_RECORD_APPROVAL_NOT_PASSED =
            new ErrorCode(1_050_400_024, "工资表审批通过后才能执行当前操作");
    ErrorCode SALARY_MONTH_RECORD_APPROVAL_RUNNING =
            new ErrorCode(1_050_400_025, "工资表审批进行中，不能修改当前工资表");
    ErrorCode SALARY_MONTH_RECORD_NOT_READY =
            new ErrorCode(1_050_400_026, "工资表尚未核算或没有计薪人员，不能提交审批");

    // ========== 工资条 1-050-400-011 ==========
    ErrorCode SALARY_SLIP_TEMPLATE_NOT_EXISTS = new ErrorCode(1_050_400_011, "工资条模板不存在");
    ErrorCode SALARY_SLIP_RECORD_NOT_EXISTS = new ErrorCode(1_050_400_012, "工资条发放记录不存在");
    ErrorCode SALARY_SLIP_NOT_EXISTS = new ErrorCode(1_050_400_013, "工资条不存在");

    // ========== 社保方案 1-050-500-000 ==========
    ErrorCode INSURANCE_SCHEME_NOT_EXISTS = new ErrorCode(1_050_500_000, "社保方案不存在");
    ErrorCode INSURANCE_SCHEME_NAME_DUPLICATE = new ErrorCode(1_050_500_001, "社保方案名称已存在");
    ErrorCode INSURANCE_SCHEME_USED = new ErrorCode(1_050_500_002, "社保方案已被员工使用，不能删除");
    ErrorCode INSURANCE_SCHEME_PROJECT_EMPTY = new ErrorCode(1_050_500_011, "社保方案至少需要一个社保项目");
    ErrorCode INSURANCE_SCHEME_PROJECT_TYPE_DUPLICATE = new ErrorCode(1_050_500_012, "社保方案项目类型重复");
    ErrorCode INSURANCE_SCHEME_TYPE_ILLEGAL = new ErrorCode(1_050_500_013, "社保方案类型不合法");
    ErrorCode INSURANCE_PROJECT_TYPE_ILLEGAL = new ErrorCode(1_050_500_014, "社保项目类型不合法");

    // ========== 员工社保信息 1-050-500-003 ==========
    ErrorCode EMPLOYEE_SOCIAL_SECURITY_NOT_EXISTS = new ErrorCode(1_050_500_003, "员工社保信息不存在");
    ErrorCode EMPLOYEE_SOCIAL_SECURITY_EMPLOYEE_MISMATCH = new ErrorCode(1_050_500_015,
            "员工社保信息不能变更所属员工");
    ErrorCode INSURANCE_EMP_STATUS_ILLEGAL = new ErrorCode(1_050_500_018, "员工参保状态不合法");

    // ========== 月度社保表 1-050-500-004 ==========
    ErrorCode INSURANCE_MONTH_RECORD_NOT_EXISTS = new ErrorCode(1_050_500_004, "月度社保表不存在");
    ErrorCode INSURANCE_MONTH_RECORD_EXISTS = new ErrorCode(1_050_500_005, "该月份社保表已存在");
    ErrorCode INSURANCE_MONTH_EMP_RECORD_NOT_EXISTS = new ErrorCode(1_050_500_006, "员工月度社保记录不存在");
    ErrorCode INSURANCE_DATA_ILLEGAL = new ErrorCode(1_050_500_007, "社保数据不合法");
    ErrorCode INSURANCE_MONTH_RECORD_ARCHIVED = new ErrorCode(1_050_500_009, "月度社保表已归档，不能修改");
    ErrorCode INSURANCE_MONTH_YEAR_MONTH_ILLEGAL = new ErrorCode(1_050_500_017, "社保表年月不合法");
    ErrorCode INSURANCE_MONTH_RECORD_NOT_READY = new ErrorCode(1_050_500_019,
            "社保表尚未核算或没有参保人员，不能归档");
    ErrorCode INSURANCE_MONTH_RECORD_NOT_LATEST = new ErrorCode(1_050_500_020, "只能删除最新的月度社保表");
    ErrorCode INSURANCE_MONTH_RECORD_CANNOT_DELETE_ONLY = new ErrorCode(1_050_500_021,
            "至少需要保留一张月度社保表");
    ErrorCode INSURANCE_INITIALIZATION_INCOMPLETE = new ErrorCode(1_050_500_022,
            "请先配置参保方案、员工参保方案和社保起始月份");
    ErrorCode INSURANCE_START_MONTH_CANNOT_UPDATE = new ErrorCode(1_050_500_023,
            "已生成社保表，不能修改社保起始月份");

    // ========== 员工工资卡 1-050-500-008 ==========
    ErrorCode EMPLOYEE_SALARY_CARD_NOT_EXISTS = new ErrorCode(1_050_500_008, "员工工资卡不存在");
    ErrorCode EMPLOYEE_SALARY_CARD_EMPLOYEE_MISMATCH = new ErrorCode(1_050_500_016,
            "员工工资卡不能变更所属员工");

    // ========== 绩效考核模板 1-050-600-000 ==========
    ErrorCode PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS = new ErrorCode(1_050_600_000, "绩效考核模板不存在");
    ErrorCode PERFORMANCE_ASSESSMENT_TEMPLATE_NAME_DUPLICATE =
            new ErrorCode(1_050_600_001, "绩效考核模板名称已存在");
    ErrorCode PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID =
            new ErrorCode(1_050_600_022, "绩效考核模板配置不合法：{}");

    // ========== 绩效结果模板 1-050-600-002 ==========
    ErrorCode PERFORMANCE_RESULT_TEMPLATE_NOT_EXISTS = new ErrorCode(1_050_600_002, "绩效结果模板不存在");
    ErrorCode PERFORMANCE_RESULT_TEMPLATE_NAME_DUPLICATE =
            new ErrorCode(1_050_600_003, "绩效结果模板名称已存在");
    ErrorCode PERFORMANCE_RESULT_TEMPLATE_CONFIG_INVALID =
            new ErrorCode(1_050_600_023, "绩效结果模板配置不合法：{}");

    // ========== 绩效计划 1-050-600-004 ==========
    ErrorCode PERFORMANCE_PLAN_NOT_EXISTS = new ErrorCode(1_050_600_004, "绩效计划不存在");
    ErrorCode PERFORMANCE_PLAN_NAME_DUPLICATE = new ErrorCode(1_050_600_005, "绩效计划名称已存在");
    ErrorCode PERFORMANCE_PLAN_STARTED_CANNOT_MODIFY =
            new ErrorCode(1_050_600_014, "绩效计划启动后不能修改计划配置或参评员工");

    // ========== 绩效参评员工 1-050-600-006 ==========
    ErrorCode PERFORMANCE_PLAN_EMPLOYEE_NOT_EXISTS = new ErrorCode(1_050_600_006, "绩效参评员工不存在");
    ErrorCode PERFORMANCE_DATA_ILLEGAL = new ErrorCode(1_050_600_007, "绩效数据不合法");

    // ========== 绩效流程 1-050-600-008 ==========
    ErrorCode PERFORMANCE_STAGE_ACTION_INVALID = new ErrorCode(1_050_600_008, "当前绩效阶段不允许执行该操作");
    ErrorCode PERFORMANCE_PROCESS_RUNNING_CANNOT_MODIFY =
            new ErrorCode(1_050_600_009, "绩效审批进行中，不能修改当前记录");
    ErrorCode PERFORMANCE_PROCESS_CONFIG_INVALID =
            new ErrorCode(1_050_600_024, "绩效流程配置不合法");

    // ========== 绩效评分阶段 1-050-600-011 ==========
    ErrorCode PERFORMANCE_REVIEW_STAGE_CONFIG_INVALID = new ErrorCode(1_050_600_011, "绩效评分流程配置不合法");
    ErrorCode PERFORMANCE_REVIEW_STAGE_NOT_EXISTS = new ErrorCode(1_050_600_012, "绩效评分任务不存在");
    ErrorCode PERFORMANCE_REVIEW_STAGE_NO_PERMISSION =
            new ErrorCode(1_050_600_013, "当前用户不是该绩效阶段的评分人");
    ErrorCode PERFORMANCE_REVIEW_STAGE_REJECT_INVALID =
            new ErrorCode(1_050_600_015, "当前绩效评分阶段不能驳回上一阶段");

    // ========== 绩效阶段流转 1-050-600-016 ==========
    ErrorCode PERFORMANCE_INTERVIEW_NOT_READY =
            new ErrorCode(1_050_600_016, "绩效结果审核尚未全部完成，无法发起绩效面谈");
    ErrorCode PERFORMANCE_ARCHIVE_NOT_READY =
            new ErrorCode(1_050_600_017, "绩效面谈或申诉尚未全部结束，无法归档");
    ErrorCode PERFORMANCE_SCORING_NOT_READY =
            new ErrorCode(1_050_600_018, "指标制定或目标确认尚未全部完成，无法开启评分");

    // ========== 绩效指标 1-050-600-019 ==========
    ErrorCode PERFORMANCE_QUOTA_SETTING_INVALID =
            new ErrorCode(1_050_600_019, "绩效指标制定数据不合法");

    // ========== 绩效目标确认 1-050-600-020 ==========
    ErrorCode PERFORMANCE_TARGET_CONFIRM_CONFIG_INVALID =
            new ErrorCode(1_050_600_020, "绩效目标确认人配置不合法");
    ErrorCode PERFORMANCE_TARGET_CONFIRM_NO_PERMISSION =
            new ErrorCode(1_050_600_021, "当前用户不是该绩效目标的确认人");

    // ========== HRM 配置 1-050-800-000 ==========
    ErrorCode HRM_CONFIG_NOT_EXISTS = new ErrorCode(1_050_800_000, "HRM 配置不存在");

    // ========== 调薪模板 1-050-800-002 ==========
    ErrorCode SALARY_CHANGE_TEMPLATE_NOT_EXISTS = new ErrorCode(1_050_800_002, "调薪模板不存在");
    ErrorCode SALARY_CHANGE_TEMPLATE_DEFAULT_CANNOT_DELETE =
            new ErrorCode(1_050_800_003, "默认调薪模板不能删除");

    // ========== 工作台备忘 1-050-900-000 ==========
    ErrorCode WORKBENCH_NOTE_NOT_EXISTS = new ErrorCode(1_050_900_000, "工作台备忘不存在");

    // ========== 工作台统计 1-050-900-001 ==========
    ErrorCode WORKBENCH_DATE_RANGE_ILLEGAL = new ErrorCode(1_050_900_001, "工作台日期范围不合法");

}
