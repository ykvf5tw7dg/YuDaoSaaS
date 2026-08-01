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

    JOIN_PLAN("JOIN_PLAN", "加入绩效计划", "已加入绩效考核"), // 加入绩效计划
    FILL_QUOTA("FILL_QUOTA", "提交绩效指标", "填写并提交了绩效指标"), // 填写考核指标
    CONFIRM_TARGET("CONFIRM_TARGET", "确认绩效目标", "确认了绩效目标%s"), // 确认考核目标
    REJECT_TARGET("REJECT_TARGET", "驳回绩效目标", "驳回了绩效目标%s"), // 驳回考核目标
    SCORE("SCORE", "提交绩效评分", "填写并提交了评分，阶段得分：%s%s"), // 绩效评分
    REJECT_SCORE("REJECT_SCORE", "驳回绩效评分", "驳回到【%s】，原因：%s"), // 驳回绩效评分
    CONFIRM_RESULT("CONFIRM_RESULT", "确认绩效结果", "确认了绩效结果%s"), // 确认绩效结果
    SUBMIT_APPEAL("SUBMIT_APPEAL", "提交绩效申诉", "提交了绩效申诉，原因：%s"), // 提交绩效申诉
    START_RESULT_AUDIT("START_RESULT_AUDIT", "发起结果审核", "发起了绩效结果审核"), // 发起结果审核
    SKIP_RESULT_AUDIT("SKIP_RESULT_AUDIT", "发起结果审核", "无需结果审核，直接通过"), // 跳过结果审核
    PASS_RESULT_AUDIT("PASS_RESULT_AUDIT", "通过绩效结果审核", "通过了绩效结果审核%s"), // 通过结果审核
    REJECT_RESULT_AUDIT("REJECT_RESULT_AUDIT", "驳回绩效结果审核", "驳回了绩效结果审核%s"), // 驳回结果审核
    PASS_APPEAL("PASS_APPEAL", "通过绩效申诉", "通过了绩效申诉%s"), // 通过绩效申诉
    REJECT_APPEAL("REJECT_APPEAL", "驳回绩效申诉", "驳回了绩效申诉%s"), // 驳回绩效申诉
    APPEAL_TIMEOUT_PASS("APPEAL_TIMEOUT_PASS", "自动通过绩效申诉", "通过了绩效申诉%s"), // 超时自动通过申诉
    APPEAL_TIMEOUT_REJECT("APPEAL_TIMEOUT_REJECT", "自动驳回绩效申诉", "驳回了绩效申诉%s"), // 超时自动驳回申诉
    ARCHIVE("ARCHIVE", "绩效归档", "绩效考核已归档"), // 绩效归档
    TERMINATE("TERMINATE", "终止绩效考核", "终止了绩效考核"); // 终止绩效考核

    // TODO @AI：type 还是 int 值，更符合芋道的风格；
    /**
     * 动作类型
     */
    private final String type;
    /**
     * 动作标题
     */
    private final String title;
    /**
     * 动作内容模板
     */
    private final String contentTemplate;

    /**
     * 格式化动作内容
     *
     * @param args 内容参数
     * @return 动作内容
     */
    public String formatContent(Object... args) {
        return String.format(contentTemplate, args);
    }

}
