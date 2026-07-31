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

    /**
     * 站内信模板参数
     */
    // TODO @AI：这个就不用枚举把。。。貌似项目没这个规范哈；
    interface NotifyTemplateParams {

        String EMPLOYEE_NAME = "employeeName";
        String YEAR = "year";
        String MONTH = "month";
        String REAL_SALARY = "realSalary";

        String CANDIDATE_NAME = "candidateName";
        String STAGE_NUMBER = "stageNumber";
        String INTERVIEW_TIME = "interviewTime";

        String PLAN_NAME = "planName";
        String STAGE_NAME = "stageName";
        String ACTION_NAME = "actionName";
        String RESULT = "result";
        String ASSESSMENT_ID = "assessmentId";

        String ROUTE = "route";

    }

    /**
     * 站内信固定跳转地址
     */
    // TODO @AI：这个就不用枚举把。。。貌似项目没这个规范哈；
    interface NotifyTemplateRoutes {

        String PORTAL_INSURANCE = "/hrm/portal/insurance";
        String PORTAL_PERFORMANCE_ASSESSMENT = "/hrm/portal/performance/assessment";

    }

}
