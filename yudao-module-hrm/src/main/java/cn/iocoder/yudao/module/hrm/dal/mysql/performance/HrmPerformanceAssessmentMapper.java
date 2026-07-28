package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchivePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmPerformanceAssessmentMapper extends BaseMapperX<HrmPerformanceAssessmentDO> {

    default List<HrmPerformanceAssessmentDO> selectListByPlanId(Long planId) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eq(HrmPerformanceAssessmentDO::getPlanId, planId)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    default List<HrmPerformanceAssessmentDO> selectListByPlanIds(Collection<Long> planIds) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .in(HrmPerformanceAssessmentDO::getPlanId, planIds)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    default List<HrmPerformanceAssessmentDO> selectListByEmployeeId(Long employeeId, int limit) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eq(HrmPerformanceAssessmentDO::getEmployeeId, employeeId)
                .orderByDesc(HrmPerformanceAssessmentDO::getId)
                .last("LIMIT " + limit));
    }

    default List<HrmPerformanceAssessmentDO> selectListByPlanIdsAndEmployeeIdsAndStatus(Collection<Long> planIds,
                                                                                          Collection<Long> employeeIds,
                                                                                          Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .in(HrmPerformanceAssessmentDO::getPlanId, planIds)
                .in(HrmPerformanceAssessmentDO::getEmployeeId, employeeIds)
                .eqIfPresent(HrmPerformanceAssessmentDO::getStatus, status)
                .orderByDesc(HrmPerformanceAssessmentDO::getArchiveTime)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    default List<HrmPerformanceAssessmentDO> selectListByEmployeeIdsAndStatus(
            Collection<Long> employeeIds, Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .in(HrmPerformanceAssessmentDO::getEmployeeId, employeeIds)
                .eq(HrmPerformanceAssessmentDO::getStatus, status)
                .orderByDesc(HrmPerformanceAssessmentDO::getArchiveTime)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    default PageResult<HrmPerformanceAssessmentDO> selectPage(HrmPerformanceAssessmentPageReqVO reqVO) {
        LambdaQueryWrapperX<HrmPerformanceAssessmentDO> query = new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eqIfPresent(HrmPerformanceAssessmentDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(HrmPerformanceAssessmentDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmPerformanceAssessmentDO::getEmployeeId, reqVO.getEmployeeIds())
                .eqIfPresent(HrmPerformanceAssessmentDO::getStatus, reqVO.getStatus())
                .eqIfPresent(HrmPerformanceAssessmentDO::getStageType, reqVO.getStageType())
                .eqIfPresent(HrmPerformanceAssessmentDO::getAppealStatus, reqVO.getAppealStatus())
                .eqIfPresent(HrmPerformanceAssessmentDO::getResultLevel, reqVO.getResultLevel());
        if (Boolean.TRUE.equals(reqVO.getResultLevelEmpty())) {
            query.isNull(HrmPerformanceAssessmentDO::getResultLevel);
        }
        return selectPage(reqVO, query.orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    // TODO DONE @AI：归档分页有固定的归档状态和归档时间排序，保留独立的 selectArchivePage。
    // TODO @AI：selectPageByXXX
    default PageResult<HrmPerformanceAssessmentDO> selectArchivePage(HrmPerformanceArchivePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eqIfPresent(HrmPerformanceAssessmentDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(HrmPerformanceAssessmentDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmPerformanceAssessmentDO::getEmployeeId, reqVO.getEmployeeIds())
                .eq(HrmPerformanceAssessmentDO::getStatus, HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())
                .orderByDesc(HrmPerformanceAssessmentDO::getArchiveTime)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

    // TODO DONE @AI：该查询只投影归档关联所需的计划和员工编号，方法名按业务用途命名。
    // TODO @AI：selectListByXXX 更符合项目的风格；
    default List<HrmPerformanceAssessmentDO> selectArchiveReferenceList() {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .select(HrmPerformanceAssessmentDO::getPlanId, HrmPerformanceAssessmentDO::getEmployeeId)
                .eq(HrmPerformanceAssessmentDO::getStatus, HrmPerformancePlanStatusEnum.ARCHIVED.getStatus())
                .orderByDesc(HrmPerformanceAssessmentDO::getArchiveTime)
                .orderByDesc(HrmPerformanceAssessmentDO::getId));
    }

}
