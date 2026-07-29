package cn.iocoder.yudao.module.hrm.service.performance;

import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentProcessRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceAppealReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceConfirmReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceHandleStageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.performance.HrmPortalPerformanceProcessRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;

import java.time.LocalDateTime;
import java.util.List;

/**
 * HRM 绩效流程 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmPerformanceAssessmentProcessService {

    /**
     * 获得用户可访问的员工绩效考核
     *
     * @param id 员工绩效考核编号
     * @return 员工绩效考核
     */
    HrmPerformanceAssessmentDO getAssessmentForProcess(Long id);

    /**
     * 初始化员工绩效考核阶段
     *
     * @param plan 绩效计划
     * @param assessment 员工绩效考核
     */
    void initializeAssessmentStages(
            HrmPerformancePlanDO plan, HrmPerformanceAssessmentDO assessment);

    /**
     * 激活首个绩效评分阶段
     *
     * @param assessment 员工绩效考核
     * @return 激活的绩效考核阶段
     */
    HrmPerformanceAssessmentStageDO activateFirstReviewStage(
            HrmPerformanceAssessmentDO assessment);

    /**
     * 激活指定类型的绩效考核阶段
     *
     * @param assessment 员工绩效考核
     * @param type 阶段类型
     * @return 激活的绩效考核阶段
     */
    HrmPerformanceAssessmentStageDO activateAssessmentStage(
            HrmPerformanceAssessmentDO assessment, Integer type);

    /**
     * 获得绩效流程记录列表
     *
     * @param assessmentId 员工绩效考核编号
     * @return 绩效流程记录列表
     */
    List<HrmPerformanceAssessmentProcessRecordRespVO> getProcessRecordList(Long assessmentId);

    /**
     * 获得待当前用户确认的绩效目标列表
     *
     * @param userId 用户编号
     * @return 员工绩效考核列表
     */
    List<HrmPerformanceAssessmentDO> getMyTargetConfirmationTaskList(Long userId);

    /**
     * 获得待当前用户确认的绩效目标
     *
     * @param userId 用户编号
     * @param id 员工绩效考核编号
     * @return 员工绩效考核
     */
    HrmPerformanceAssessmentDO getTargetConfirmationTask(Long userId, Long id);

    /**
     * 获得待当前用户审核的绩效结果列表
     *
     * @param userId 用户编号
     * @return 员工绩效考核列表
     */
    List<HrmPerformanceAssessmentDO> getMyResultAuditTaskList(Long userId);

    /**
     * 获得待当前用户审核的绩效结果
     *
     * @param userId 用户编号
     * @param id 员工绩效考核编号
     * @return 员工绩效考核
     */
    HrmPerformanceAssessmentDO getResultAuditTask(Long userId, Long id);

    /**
     * 获得待当前用户确认的绩效结果列表
     *
     * @param userId 用户编号
     * @return 员工绩效考核列表
     */
    List<HrmPerformanceAssessmentDO> getMyResultConfirmationTaskList(Long userId);

    /**
     * 获得待当前用户处理的绩效申诉列表
     *
     * @param userId 用户编号
     * @return 员工绩效考核列表
     */
    List<HrmPerformanceAssessmentDO> getMyAppealTaskList(Long userId);

    /**
     * 获得待当前用户处理的绩效申诉
     *
     * @param userId 用户编号
     * @param id 员工绩效考核编号
     * @return 员工绩效考核
     */
    HrmPerformanceAssessmentDO getAppealTask(Long userId, Long id);

    /**
     * 确认绩效目标
     *
     * @param userId 用户编号
     * @param reqVO 确认信息
     */
    void confirmTarget(Long userId, HrmPortalPerformanceConfirmReqVO reqVO);

    /**
     * 确认绩效结果
     *
     * @param userId 用户编号
     * @param reqVO 确认信息
     */
    void confirmResult(Long userId, HrmPortalPerformanceConfirmReqVO reqVO);

    /**
     * 提交绩效申诉
     *
     * @param userId 用户编号
     * @param reqVO 申诉信息
     * @return 流程处理结果
     */
    HrmPortalPerformanceProcessRespVO submitAppeal(Long userId, HrmPortalPerformanceAppealReqVO reqVO);

    /**
     * 启动绩效结果审核
     *
     * @param assessmentId 员工绩效考核编号
     * @return 流程处理结果
     */
    HrmPortalPerformanceProcessRespVO startResultAudit(Long assessmentId);

    /**
     * 处理绩效结果审核
     *
     * @param userId 用户编号
     * @param reqVO 阶段处理信息
     */
    void handleResultAudit(Long userId, HrmPortalPerformanceHandleStageReqVO reqVO);

    /**
     * 处理绩效申诉
     *
     * @param userId 用户编号
     * @param reqVO 阶段处理信息
     */
    void handleAppeal(Long userId, HrmPortalPerformanceHandleStageReqVO reqVO);

    /**
     * 刷新绩效计划的完成状态
     *
     * @param planId 绩效计划编号
     */
    void refreshPlanCompletionState(Long planId);

    /**
     * 获得超时的绩效申诉阶段列表
     *
     * @param deadlineTime 截止时间
     * @return 绩效申诉阶段列表
     */
    List<HrmPerformanceAssessmentStageDO> getAppealTimeoutStageList(LocalDateTime deadlineTime);

    /**
     * 处理超时的绩效申诉
     *
     * @param stageId 绩效阶段编号
     * @return 是否处理成功
     */
    boolean processAppealTimeout(Long stageId);

}
