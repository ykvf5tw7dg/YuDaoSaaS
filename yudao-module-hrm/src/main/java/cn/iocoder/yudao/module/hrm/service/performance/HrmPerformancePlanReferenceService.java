package cn.iocoder.yudao.module.hrm.service.performance;

// TODO @AI：不用愁个单独的这样的，直接还是在对应的 performancePlanService 呀。
/**
 * HRM 绩效计划引用 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmPerformancePlanReferenceService {

    // TODO @AI：getCount，不要 has；对齐别的模块
    /**
     * 判断是否存在使用指定考核模板的绩效计划
     *
     * @param assessmentTemplateId 考核模板编号
     * @return 是否存在
     */
    boolean hasPlanByAssessmentTemplateId(Long assessmentTemplateId);

    // TODO @AI：getCount，不要 has；对齐别的模块
    /**
     * 判断是否存在使用指定结果模板的绩效计划
     *
     * @param resultTemplateId 结果模板编号
     * @return 是否存在
     */
    boolean hasPlanByResultTemplateId(Long resultTemplateId);

}
