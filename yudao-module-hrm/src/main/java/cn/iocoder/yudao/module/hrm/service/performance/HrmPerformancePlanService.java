package cn.iocoder.yudao.module.hrm.service.performance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.plan.HrmPerformancePlanSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentBatchReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;

// TODO @AI：命名是不是要带上 PerformancePlan
/**
 * HRM 绩效计划 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmPerformancePlanService {

    Long createPlan(@Valid HrmPerformancePlanSaveReqVO reqVO);

    void updatePlan(@Valid HrmPerformancePlanSaveReqVO reqVO);

    void deletePlan(Long id);

    HrmPerformancePlanDO getPlan(Long id);

    PageResult<HrmPerformancePlanDO> getPlanPage(HrmPerformancePlanPageReqVO reqVO);

    /**
     * 获得绩效计划列表
     *
     * @param ids 计划编号集合
     * @return 绩效计划列表
     */
    List<HrmPerformancePlanDO> getPlanList(Collection<Long> ids);

    /**
     * 获得绩效计划 Map
     *
     * @param ids 计划编号集合
     * @return 绩效计划 Map
     */
    default Map<Long, HrmPerformancePlanDO> getPlanMap(Collection<Long> ids) {
        return convertMap(getPlanList(ids), HrmPerformancePlanDO::getId);
    }

    /**
     * 获得绩效计划进度 Map
     *
     * @param ids 计划编号集合
     * @return 计划编号与进度的映射
     */
    Map<Long, HrmPerformancePlanProgress> getPlanProgressMap(Collection<Long> ids);

    // TODO @AI：这个是不是可以拿到 HrmPerformanceAssessmentService 里噢？包括相关的 controller
    void addAssessments(HrmPerformanceAssessmentBatchReqVO reqVO);

    // TODO @AI：这个是不是可以拿到 HrmPerformanceAssessmentService 里噢？包括相关的 controller
    void removeAssessments(HrmPerformanceAssessmentBatchReqVO reqVO);

    void startPlan(Long id);

    void openScoring(Long id);

    void startInterview(Long id);

    void archivePlan(Long id);

    void terminatePlan(Long id);

    Map<Integer, Long> getPlanStatusCount(HrmPerformancePlanPageReqVO reqVO);

    // TODO DONE @AI：模板引用统计归入绩效计划 Service，不再维护独立 ReferenceService。
    /**
     * 获得使用指定考核模板的绩效计划数量
     *
     * @param assessmentTemplateId 考核模板编号
     * @return 绩效计划数量
     */
    long getPlanCountByAssessmentTemplateId(Long assessmentTemplateId);

    /**
     * 获得使用指定结果模板的绩效计划数量
     *
     * @param resultTemplateId 结果模板编号
     * @return 绩效计划数量
     */
    long getPlanCountByResultTemplateId(Long resultTemplateId);

    Map<Integer, Long> getPlanStageCount(Long planId);

    Map<String, Long> getPlanLevelCount(Long planId);

}
