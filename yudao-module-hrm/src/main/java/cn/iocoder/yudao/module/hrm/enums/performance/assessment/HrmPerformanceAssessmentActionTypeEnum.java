package cn.iocoder.yudao.module.hrm.enums.performance.assessment;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HRM 员工绩效考核动作类型枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceAssessmentActionTypeEnum {

    // TODO @AI：尾注释下，更好理解哈。
    FILL_QUOTA("FILL_QUOTA"),
    CONFIRM_TARGET("CONFIRM_TARGET"),
    SCORE("SCORE"),
    REJECT_SCORE("REJECT_SCORE"),
    CONFIRM_RESULT("CONFIRM_RESULT"),
    SUBMIT_APPEAL("SUBMIT_APPEAL"),
    START_RESULT_AUDIT("START_RESULT_AUDIT"),
    HANDLE_RESULT_AUDIT("HANDLE_RESULT_AUDIT"),
    HANDLE_APPEAL("HANDLE_APPEAL"),
    APPEAL_TIMEOUT("APPEAL_TIMEOUT");

    /**
     * 动作类型
     */
    private final String type;

}
