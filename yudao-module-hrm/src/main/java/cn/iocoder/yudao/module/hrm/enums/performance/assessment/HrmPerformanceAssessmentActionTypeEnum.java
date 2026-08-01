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

    // TODO DONE @AI：每个动作枚举值补充尾注释，明确对应的绩效业务行为。
    FILL_QUOTA("FILL_QUOTA"), // 填写考核指标
    CONFIRM_TARGET("CONFIRM_TARGET"), // 确认考核目标
    SCORE("SCORE"), // 绩效评分
    REJECT_SCORE("REJECT_SCORE"), // 驳回绩效评分
    CONFIRM_RESULT("CONFIRM_RESULT"), // 确认绩效结果
    SUBMIT_APPEAL("SUBMIT_APPEAL"), // 提交绩效申诉
    START_RESULT_AUDIT("START_RESULT_AUDIT"), // 发起结果审核
    HANDLE_RESULT_AUDIT("HANDLE_RESULT_AUDIT"), // 处理结果审核
    HANDLE_APPEAL("HANDLE_APPEAL"), // 处理绩效申诉
    APPEAL_TIMEOUT("APPEAL_TIMEOUT"); // 申诉处理超时

    /**
     * 动作类型
     */
    private final String type;

}
