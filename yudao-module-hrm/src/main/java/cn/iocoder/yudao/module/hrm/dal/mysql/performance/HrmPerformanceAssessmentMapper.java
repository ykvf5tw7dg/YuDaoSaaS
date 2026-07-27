package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchivePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.Collections;
import java.util.List;


@Mapper
public interface HrmPerformanceAssessmentMapper extends BaseMapperX<HrmPerformanceAssessmentDO> {

    default HrmPerformanceAssessmentDO selectByPlanIdAndEmployeeId(Long planId, Long employeeId) {
        return selectOne(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eq(HrmPerformanceAssessmentDO::getPlanId, planId)
                .eq(HrmPerformanceAssessmentDO::getEmployeeId, employeeId));
    }

    default List<HrmPerformanceAssessmentDO> selectListByPlanId(Long planId) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eq(HrmPerformanceAssessmentDO::getPlanId, planId)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    default List<HrmPerformanceAssessmentDO> selectListByEmployeeId(Long employeeId, int limit) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eq(HrmPerformanceAssessmentDO::getEmployeeId, employeeId)
                .orderByDesc(HrmPerformanceAssessmentDO::getId)
                // TODO @AI：limit 有工具类的
                .last("LIMIT " + limit));
    }

    default List<HrmPerformanceAssessmentDO> selectListByPlanIdsAndEmployeeIdsAndStatus(Collection<Long> planIds,
                                                                                          Collection<Long> employeeIds,
                                                                                          Integer status) {
        // TODO @AI：这个在 service 呀。另外要使用 collutil 判断空；
        if (planIds == null || planIds.isEmpty() || employeeIds == null || employeeIds.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .in(HrmPerformanceAssessmentDO::getPlanId, planIds)
                .in(HrmPerformanceAssessmentDO::getEmployeeId, employeeIds)
                .eqIfPresent(HrmPerformanceAssessmentDO::getStatus, status)
                .orderByDesc(HrmPerformanceAssessmentDO::getArchiveTime)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    default PageResult<HrmPerformanceAssessmentDO> selectPage(HrmPerformanceAssessmentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eqIfPresent(HrmPerformanceAssessmentDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(HrmPerformanceAssessmentDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmPerformanceAssessmentDO::getEmployeeId, reqVO.getEmployeeIds())
                .eqIfPresent(HrmPerformanceAssessmentDO::getStatus, reqVO.getStatus())
                .eqIfPresent(HrmPerformanceAssessmentDO::getStageType, reqVO.getStageType())
                .eqIfPresent(HrmPerformanceAssessmentDO::getAppealStatus, reqVO.getAppealStatus())
                .eqIfPresent(HrmPerformanceAssessmentDO::getResultLevel, reqVO.getResultLevel())
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    default PageResult<HrmPerformanceAssessmentDO> selectArchivePage(HrmPerformanceArchivePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eqIfPresent(HrmPerformanceAssessmentDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(HrmPerformanceAssessmentDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmPerformanceAssessmentDO::getEmployeeId, reqVO.getEmployeeIds())
                .eq(HrmPerformanceAssessmentDO::getStatus, HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())
                .orderByDesc(HrmPerformanceAssessmentDO::getArchiveTime)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    default List<HrmPerformanceAssessmentDO> selectArchiveReferenceList() {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .select(HrmPerformanceAssessmentDO::getPlanId, HrmPerformanceAssessmentDO::getEmployeeId)
                .eq(HrmPerformanceAssessmentDO::getStatus, HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())
                .orderByDesc(HrmPerformanceAssessmentDO::getArchiveTime)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    // TODO @AI：暂时没使用，是不是可以删除的
    default Long selectCountByPlanIdAndStatus(Long planId, Integer status) {
        return selectCount(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eq(HrmPerformanceAssessmentDO::getPlanId, planId)
                .eq(HrmPerformanceAssessmentDO::getStatus, status));
    }

    // TODO @AI：逻辑删除哈。
    @Delete("DELETE FROM hrm_performance_assessment WHERE id = #{id}")
    int deleteByIdPhysically(Long id);

    // TODO @AI：逻辑删除哈。
    default void deleteByIdsPhysically(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        ids.forEach(this::deleteByIdPhysically);
    }

}
