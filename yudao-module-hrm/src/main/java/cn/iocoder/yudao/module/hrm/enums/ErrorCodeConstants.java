package cn.iocoder.yudao.module.hrm.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * HRM 错误码枚举类
 *
 * hrm 系统，使用 1-050-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== 员工档案（1-050-100-000） ==========
    ErrorCode EMPLOYEE_NOT_EXISTS = new ErrorCode(1_050_100_000, "员工档案不存在");
    ErrorCode EMPLOYEE_JOB_NUMBER_DUPLICATE = new ErrorCode(1_050_100_001, "员工工号已存在");
    ErrorCode EMPLOYEE_USER_DUPLICATE = new ErrorCode(1_050_100_002, "系统用户已绑定员工档案");
    ErrorCode EMPLOYEE_MOBILE_DUPLICATE = new ErrorCode(1_050_100_003, "手机号已绑定员工档案");
    ErrorCode EMPLOYEE_LIFECYCLE_RECORD_NOT_EXISTS = new ErrorCode(1_050_100_004, "员工生命周期记录不存在");
    ErrorCode EMPLOYEE_CANDIDATE_CONVERTED = new ErrorCode(1_050_100_005, "招聘候选人已转为员工档案");
    ErrorCode EMPLOYEE_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_050_100_006, "导入员工档案数据不能为空");
    ErrorCode EMPLOYEE_REHIRE_STATUS_INVALID = new ErrorCode(1_050_100_007, "只有已离职员工可以办理再入职");
    ErrorCode EMPLOYEE_REHIRE_DATA_INVALID = new ErrorCode(1_050_100_008, "再入职信息不合法");
    ErrorCode EMPLOYEE_CONFIRM_ENTRY_STATUS_INVALID = new ErrorCode(1_050_100_009, "只有待入职员工可以确认入职");
    ErrorCode EMPLOYEE_QUIT_STATUS_INVALID = new ErrorCode(1_050_100_010, "只有在职或待离职员工可以设置离职");
    ErrorCode EMPLOYEE_QUIT_CANCEL_STATUS_INVALID = new ErrorCode(1_050_100_011, "只有待离职员工可以取消离职");
    ErrorCode EMPLOYEE_ID_NUMBER_INVALID = new ErrorCode(1_050_100_012, "身份证号码【{}】不合法");
    ErrorCode EMPLOYEE_STATUS_INVALID = new ErrorCode(1_050_100_013, "员工状态与聘用形式不匹配");
    ErrorCode EMPLOYEE_LEADER_INVALID = new ErrorCode(1_050_100_014, "直属上级不能是员工本人");
    ErrorCode EMPLOYEE_EDUCATION_EXPERIENCE_NOT_EXISTS =
            new ErrorCode(1_050_100_016, "员工教育经历不存在");
    ErrorCode EMPLOYEE_WORK_EXPERIENCE_NOT_EXISTS = new ErrorCode(1_050_100_017, "员工工作经历不存在");
    ErrorCode EMPLOYEE_TRAINING_EXPERIENCE_NOT_EXISTS =
            new ErrorCode(1_050_100_018, "员工培训经历不存在");
    ErrorCode EMPLOYEE_CERTIFICATE_NOT_EXISTS = new ErrorCode(1_050_100_019, "员工证书不存在");
    ErrorCode EMPLOYEE_CONTACTS_NOT_EXISTS = new ErrorCode(1_050_100_020, "员工联系人不存在");
    ErrorCode EMPLOYEE_CONTRACT_NOT_EXISTS = new ErrorCode(1_050_100_021, "员工合同不存在");
    ErrorCode EMPLOYEE_CHANGE_RECORD_NOT_EXISTS = new ErrorCode(1_050_100_022, "员工异动记录不存在");
    ErrorCode EMPLOYEE_QUIT_INFO_NOT_EXISTS = new ErrorCode(1_050_100_023, "员工离职信息不存在");
    ErrorCode EMPLOYEE_FIELD_CONFIG_INVALID = new ErrorCode(1_050_100_024, "员工字段配置【{}】不合法");

    // ========== 招聘管理（1-050-200-000） ==========
    ErrorCode RECRUIT_POST_NOT_EXISTS = new ErrorCode(1_050_200_000, "招聘职位不存在");
    ErrorCode RECRUIT_CANDIDATE_NOT_EXISTS = new ErrorCode(1_050_200_001, "招聘候选人不存在");
    ErrorCode RECRUIT_INTERVIEW_NOT_EXISTS = new ErrorCode(1_050_200_002, "招聘面试不存在");
    ErrorCode RECRUIT_CHANNEL_NOT_EXISTS = new ErrorCode(1_050_200_003, "招聘渠道不存在");
    ErrorCode RECRUIT_POST_TYPE_NOT_EXISTS = new ErrorCode(1_050_200_004, "招聘职位类型不存在");
    ErrorCode RECRUIT_CHANNEL_SYSTEM_NAME_UPDATE_FORBIDDEN =
            new ErrorCode(1_050_200_005, "系统内置招聘渠道不允许修改名称");
    ErrorCode RECRUIT_CHANNEL_SYSTEM_DELETE_FORBIDDEN =
            new ErrorCode(1_050_200_006, "系统内置招聘渠道不允许删除");
    ErrorCode RECRUIT_CHANNEL_TRANSFER_SELF =
            new ErrorCode(1_050_200_007, "承接招聘渠道不能是待删除渠道");
    ErrorCode RECRUIT_CHANNEL_TRANSFER_DISABLED =
            new ErrorCode(1_050_200_008, "承接招聘渠道已停用");
    ErrorCode RECRUIT_INTERVIEW_FINISHED =
            new ErrorCode(1_050_200_009, "已完成的招聘面试不允许修改安排");
    ErrorCode RECRUIT_INTERVIEW_CANCEL_REASON_REQUIRED =
            new ErrorCode(1_050_200_010, "取消面试时必须填写取消原因");

    // ========== 考勤管理（1-050-300-000） ==========
    ErrorCode ATTENDANCE_SHIFT_NOT_EXISTS = new ErrorCode(1_050_300_000, "考勤班次不存在");
    ErrorCode ATTENDANCE_RULE_NOT_EXISTS = new ErrorCode(1_050_300_001, "考勤规则不存在");
    ErrorCode ATTENDANCE_GROUP_NOT_EXISTS = new ErrorCode(1_050_300_002, "考勤组不存在");
    ErrorCode ATTENDANCE_CLOCK_NOT_EXISTS = new ErrorCode(1_050_300_003, "打卡记录不存在");
    ErrorCode ATTENDANCE_POINT_NOT_EXISTS = new ErrorCode(1_050_300_004, "打卡地点不存在");
    ErrorCode ATTENDANCE_WIFI_NOT_EXISTS = new ErrorCode(1_050_300_005, "打卡 WiFi 不存在");
    ErrorCode ATTENDANCE_HOLIDAY_NOT_EXISTS = new ErrorCode(1_050_300_006, "考勤节假日不存在");
    ErrorCode ATTENDANCE_NAME_DUPLICATE = new ErrorCode(1_050_300_007, "考勤名称已存在");
    ErrorCode ATTENDANCE_DEFAULT_CANNOT_DELETE = new ErrorCode(1_050_300_008, "默认考勤配置不能删除");
    ErrorCode ATTENDANCE_USED_CANNOT_DELETE = new ErrorCode(1_050_300_009, "考勤配置已被使用，不能删除");
    ErrorCode ATTENDANCE_TIME_ILLEGAL = new ErrorCode(1_050_300_010, "考勤时间设置不合法");
    ErrorCode ATTENDANCE_LEAVE_RECORD_NOT_EXISTS = new ErrorCode(1_050_300_011, "请假记录不存在");
    ErrorCode ATTENDANCE_OVERTIME_RECORD_NOT_EXISTS = new ErrorCode(1_050_300_012, "加班记录不存在");
    ErrorCode ATTENDANCE_CLOCK_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_050_300_013, "导入打卡记录数据不能为空");
    ErrorCode ATTENDANCE_SELF_CLOCK_NOT_AVAILABLE = new ErrorCode(1_050_300_014, "当前不在可打卡时间范围内");
    ErrorCode ATTENDANCE_SELF_CLOCK_LOCATION_INVALID = new ErrorCode(1_050_300_015, "打卡定位无效或不在考勤点范围内");
    ErrorCode ATTENDANCE_SELF_CLOCK_METHOD_NOT_MATCH = new ErrorCode(1_050_300_016, "当前定位或 WiFi 未匹配考勤组配置");
    ErrorCode ATTENDANCE_SELF_CLOCK_OUT_WORK_INFO_REQUIRED = new ErrorCode(1_050_300_017, "外勤打卡必须提供有效定位、地址和说明");
    ErrorCode ATTENDANCE_SELF_CLOCK_CONFIG_INVALID = new ErrorCode(1_050_300_018, "考勤组已启用打卡校验，但未配置可用考勤点或 WiFi");
    ErrorCode ATTENDANCE_APPROVAL_RECORD_CANNOT_MODIFY = new ErrorCode(1_050_300_019, "审批申请不能由管理员直接修改或删除");
    ErrorCode ATTENDANCE_APPLICATION_TIME_OVERLAP = new ErrorCode(1_050_300_020, "申请时间与审批中或已生效的记录重叠");
    ErrorCode ATTENDANCE_APPLICATION_TIME_ILLEGAL = new ErrorCode(1_050_300_021, "申请开始时间、结束时间或时长不合法");
    ErrorCode ATTENDANCE_APPLICATION_CANNOT_CANCEL = new ErrorCode(1_050_300_022, "只有本人审批中的申请可以取消");
    ErrorCode ATTENDANCE_GROUP_SCOPE_REQUIRED = new ErrorCode(1_050_300_023, "考勤组至少需要选择一个适用部门或员工");
    ErrorCode ATTENDANCE_GROUP_POINT_INVALID = new ErrorCode(1_050_300_024, "定位打卡配置不完整或不合法");
    ErrorCode ATTENDANCE_GROUP_WIFI_INVALID = new ErrorCode(1_050_300_025, "WiFi 打卡配置不完整或不合法");
    ErrorCode ATTENDANCE_SHIFT_TYPE_UNSUPPORTED = new ErrorCode(1_050_300_026, "暂不支持新增或修改分段打卡班次");
    ErrorCode ATTENDANCE_RULE_PERSONALIZATION_INVALID = new ErrorCode(1_050_300_027,
            "个性化扣款上限与每月固定扣款不能同时启用，且迟到、早退上限必须大于 0");
    ErrorCode ATTENDANCE_CLOCK_NON_MANUAL_MODIFY_FORBIDDEN = new ErrorCode(1_050_300_028,
            "只有手工录入的打卡记录可以修改或删除");

    // ========== 薪资管理（1-050-400-000） ==========
    ErrorCode SALARY_CONFIG_NOT_EXISTS = new ErrorCode(1_050_400_000, "薪资配置不存在");
    ErrorCode SALARY_GROUP_NOT_EXISTS = new ErrorCode(1_050_400_001, "薪资组不存在");
    ErrorCode SALARY_GROUP_NAME_DUPLICATE = new ErrorCode(1_050_400_002, "薪资组名称已存在");
    ErrorCode SALARY_OPTION_NOT_EXISTS = new ErrorCode(1_050_400_003, "薪资项不存在");
    ErrorCode SALARY_OPTION_CODE_DUPLICATE = new ErrorCode(1_050_400_004, "薪资项编码已存在");
    ErrorCode SALARY_TAX_RULE_NOT_EXISTS = new ErrorCode(1_050_400_005, "计税规则不存在");
    ErrorCode SALARY_ARCHIVES_NOT_EXISTS = new ErrorCode(1_050_400_006, "薪资档案不存在");
    ErrorCode SALARY_CHANGE_RECORD_NOT_EXISTS = new ErrorCode(1_050_400_007, "定薪调薪记录不存在");
    ErrorCode SALARY_MONTH_RECORD_NOT_EXISTS = new ErrorCode(1_050_400_008, "月度工资表不存在");
    ErrorCode SALARY_MONTH_RECORD_EXISTS = new ErrorCode(1_050_400_009, "该月份工资表已存在");
    ErrorCode SALARY_MONTH_EMP_RECORD_NOT_EXISTS = new ErrorCode(1_050_400_010, "员工月度工资记录不存在");
    ErrorCode SALARY_SLIP_TEMPLATE_NOT_EXISTS = new ErrorCode(1_050_400_011, "工资条模板不存在");
    ErrorCode SALARY_SLIP_RECORD_NOT_EXISTS = new ErrorCode(1_050_400_012, "工资条发放记录不存在");
    ErrorCode SALARY_SLIP_NOT_EXISTS = new ErrorCode(1_050_400_013, "工资条不存在");
    ErrorCode SALARY_DATA_ILLEGAL = new ErrorCode(1_050_400_014, "薪资数据不合法");
    ErrorCode SALARY_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_050_400_015, "导入薪资档案数据不能为空");
    ErrorCode SALARY_PENDING_CHANGE_RECORD_EXISTS = new ErrorCode(1_050_400_016, "员工存在待生效的定薪调薪记录");
    ErrorCode SALARY_CHANGE_RECORD_STATUS_INVALID = new ErrorCode(1_050_400_017, "当前定薪调薪记录状态不允许执行该操作");
    ErrorCode SALARY_MONTH_RECORD_STATUS_INVALID = new ErrorCode(1_050_400_018, "当前工资表状态不允许执行该操作");
    ErrorCode SALARY_TAX_RULE_CANNOT_MODIFY = new ErrorCode(1_050_400_019, "只能修改工资薪金所得税的计税周期");
    ErrorCode SALARY_GROUP_EMPLOYEE_CONFLICT = new ErrorCode(1_050_400_020, "所选员工已属于其他薪资组");
    ErrorCode SALARY_GROUP_DEPT_CONFLICT = new ErrorCode(1_050_400_021, "所选部门或其上下级部门已属于其他薪资组");
    ErrorCode SALARY_CONFIG_INVALID = new ErrorCode(1_050_400_022, "首次设置计薪配置时，计薪周期和发薪设置不能为空");
    ErrorCode SALARY_GROUP_DEFAULT_CANNOT_DELETE = new ErrorCode(1_050_400_023, "默认薪资组不能删除");

    // ========== 社保管理（1-050-500-000） ==========
    ErrorCode INSURANCE_SCHEME_NOT_EXISTS = new ErrorCode(1_050_500_000, "社保方案不存在");
    ErrorCode INSURANCE_SCHEME_NAME_DUPLICATE = new ErrorCode(1_050_500_001, "社保方案名称已存在");
    ErrorCode INSURANCE_SCHEME_USED = new ErrorCode(1_050_500_002, "社保方案已被员工使用，不能删除");
    ErrorCode EMPLOYEE_SOCIAL_SECURITY_NOT_EXISTS = new ErrorCode(1_050_500_003, "员工社保信息不存在");
    ErrorCode INSURANCE_MONTH_RECORD_NOT_EXISTS = new ErrorCode(1_050_500_004, "月度社保表不存在");
    ErrorCode INSURANCE_MONTH_RECORD_EXISTS = new ErrorCode(1_050_500_005, "该月份社保表已存在");
    ErrorCode INSURANCE_MONTH_EMP_RECORD_NOT_EXISTS = new ErrorCode(1_050_500_006, "员工月度社保记录不存在");
    ErrorCode INSURANCE_DATA_ILLEGAL = new ErrorCode(1_050_500_007, "社保数据不合法");
    ErrorCode EMPLOYEE_SALARY_CARD_NOT_EXISTS = new ErrorCode(1_050_500_008, "员工工资卡不存在");
    ErrorCode INSURANCE_MONTH_RECORD_ARCHIVED = new ErrorCode(1_050_500_009, "月度社保表已归档，不能修改");
    ErrorCode INSURANCE_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_050_500_010, "导入月度社保数据不能为空");
    ErrorCode INSURANCE_SCHEME_PROJECT_EMPTY = new ErrorCode(1_050_500_011, "社保方案至少需要一个社保项目");
    ErrorCode INSURANCE_SCHEME_PROJECT_TYPE_DUPLICATE = new ErrorCode(1_050_500_012, "社保方案项目类型重复");
    ErrorCode INSURANCE_SCHEME_TYPE_ILLEGAL = new ErrorCode(1_050_500_013, "社保方案类型不合法");
    ErrorCode INSURANCE_PROJECT_TYPE_ILLEGAL = new ErrorCode(1_050_500_014, "社保项目类型不合法");
    ErrorCode EMPLOYEE_SOCIAL_SECURITY_EMPLOYEE_MISMATCH = new ErrorCode(1_050_500_015,
            "员工社保信息不能变更所属员工");
    ErrorCode EMPLOYEE_SALARY_CARD_EMPLOYEE_MISMATCH = new ErrorCode(1_050_500_016,
            "员工工资卡不能变更所属员工");
    ErrorCode INSURANCE_MONTH_YEAR_MONTH_ILLEGAL = new ErrorCode(1_050_500_017,
            "社保表年月不合法");
    ErrorCode INSURANCE_EMP_STATUS_ILLEGAL = new ErrorCode(1_050_500_018,
            "员工参保状态不合法");
    ErrorCode INSURANCE_MONTH_RECORD_NOT_READY = new ErrorCode(1_050_500_019,
            "社保表尚未核算或没有参保人员，不能归档");
    ErrorCode INSURANCE_MONTH_RECORD_NOT_LATEST = new ErrorCode(1_050_500_020,
            "只能删除最新的月度社保表");
    ErrorCode INSURANCE_MONTH_RECORD_CANNOT_DELETE_ONLY = new ErrorCode(1_050_500_021,
            "至少需要保留一张月度社保表");

    // ========== 绩效管理（1-050-600-000） ==========
    ErrorCode PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS = new ErrorCode(1_050_600_000, "绩效考核模板不存在");
    ErrorCode PERFORMANCE_ASSESSMENT_TEMPLATE_NAME_DUPLICATE = new ErrorCode(1_050_600_001, "绩效考核模板名称已存在");
    ErrorCode PERFORMANCE_RESULT_TEMPLATE_NOT_EXISTS = new ErrorCode(1_050_600_002, "绩效结果模板不存在");
    ErrorCode PERFORMANCE_RESULT_TEMPLATE_NAME_DUPLICATE = new ErrorCode(1_050_600_003, "绩效结果模板名称已存在");
    ErrorCode PERFORMANCE_PLAN_NOT_EXISTS = new ErrorCode(1_050_600_004, "绩效计划不存在");
    ErrorCode PERFORMANCE_PLAN_NAME_DUPLICATE = new ErrorCode(1_050_600_005, "绩效计划名称已存在");
    ErrorCode PERFORMANCE_PLAN_EMPLOYEE_NOT_EXISTS = new ErrorCode(1_050_600_006, "绩效参评员工不存在");
    ErrorCode PERFORMANCE_DATA_ILLEGAL = new ErrorCode(1_050_600_007, "绩效数据不合法");
    ErrorCode PERFORMANCE_STAGE_ACTION_INVALID = new ErrorCode(1_050_600_008, "当前绩效阶段不允许执行该操作");
    ErrorCode PERFORMANCE_PROCESS_RUNNING_CANNOT_MODIFY = new ErrorCode(1_050_600_009, "绩效审批进行中，不能修改当前记录");
    ErrorCode PERFORMANCE_APPEAL_CANNOT_CANCEL = new ErrorCode(1_050_600_010, "只有本人审批中的绩效申诉可以取消");
    ErrorCode PERFORMANCE_REVIEW_STAGE_CONFIG_INVALID = new ErrorCode(1_050_600_011, "绩效评分流程配置不合法");
    ErrorCode PERFORMANCE_REVIEW_STAGE_NOT_EXISTS = new ErrorCode(1_050_600_012, "绩效评分任务不存在");
    ErrorCode PERFORMANCE_REVIEW_STAGE_NO_PERMISSION = new ErrorCode(1_050_600_013, "当前用户不是该绩效阶段的评分人");
    ErrorCode PERFORMANCE_PLAN_STARTED_CANNOT_MODIFY = new ErrorCode(1_050_600_014, "绩效计划启动后不能修改计划配置或参评员工");
    ErrorCode PERFORMANCE_REVIEW_STAGE_REJECT_INVALID = new ErrorCode(1_050_600_015, "当前绩效评分阶段不能驳回上一阶段");
    ErrorCode PERFORMANCE_INTERVIEW_NOT_READY = new ErrorCode(1_050_600_016, "绩效结果审核尚未全部完成，无法发起绩效面谈");
    ErrorCode PERFORMANCE_ARCHIVE_NOT_READY = new ErrorCode(1_050_600_017, "绩效面谈或申诉尚未全部结束，无法归档");
    ErrorCode PERFORMANCE_SCORING_NOT_READY = new ErrorCode(1_050_600_018, "指标制定或目标确认尚未全部完成，无法开启评分");
    ErrorCode PERFORMANCE_QUOTA_SETTING_INVALID = new ErrorCode(1_050_600_019, "绩效指标制定数据不合法");
    ErrorCode PERFORMANCE_TARGET_CONFIRM_CONFIG_INVALID = new ErrorCode(1_050_600_020, "绩效目标确认人配置不合法");
    ErrorCode PERFORMANCE_TARGET_CONFIRM_NO_PERMISSION = new ErrorCode(1_050_600_021, "当前用户不是该绩效目标的确认人");
    ErrorCode PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID = new ErrorCode(1_050_600_022,
            "绩效考核模板配置不合法：{}");
    ErrorCode PERFORMANCE_RESULT_TEMPLATE_CONFIG_INVALID = new ErrorCode(1_050_600_023,
            "绩效结果模板配置不合法：{}");
    ErrorCode PERFORMANCE_PROCESS_CONFIG_INVALID = new ErrorCode(1_050_600_024, "绩效流程配置不合法");

    // ========== HRM 业务配置（1-050-800-000） ==========
    ErrorCode HRM_CONFIG_NOT_EXISTS = new ErrorCode(1_050_800_000, "HRM 配置不存在");
    ErrorCode SALARY_CHANGE_TEMPLATE_NOT_EXISTS = new ErrorCode(1_050_800_002, "调薪模板不存在");
    ErrorCode SALARY_CHANGE_TEMPLATE_DEFAULT_CANNOT_DELETE = new ErrorCode(1_050_800_003, "默认调薪模板不能删除");


    // ========== HRM 工作台（1-050-900-000） ==========
    ErrorCode WORKBENCH_NOTE_NOT_EXISTS = new ErrorCode(1_050_900_000, "工作台备忘不存在");
    ErrorCode WORKBENCH_DATE_RANGE_ILLEGAL = new ErrorCode(1_050_900_001, "工作台日期范围不合法");

}
