package cn.iocoder.yudao.module.hrm.enums;

/**
 * HRM 消息模板常量
 *
 * @author 芋道源码
 */
public interface MessageTemplateConstants {

    // ======================= 站内信模板 =======================

    String RECRUIT_INTERVIEW_ARRANGED = "hrm_recruit_interview_arranged"; // 招聘面试安排通知
    String INSURANCE_MONTH_RECORD_CREATED = "hrm_insurance_month_record_created"; // 月度社保表生成通知
    String PERFORMANCE_TASK_PENDING = "hrm_performance_task_pending"; // 绩效待办通知
    String PERFORMANCE_PROCESS_RESULT = "hrm_performance_process_result"; // 绩效处理结果通知
    String SALARY_SLIP_SENT = "hrm_salary_slip_sent"; // 工资条发放通知

    // TODO DONE @AI：模板参数键不建立嵌套常量，按项目惯例在各消息发送场景直接声明。
    // TODO DONE @AI：固定跳转地址不建立嵌套常量，避免维护脱离使用场景的通用路由集合。

}
