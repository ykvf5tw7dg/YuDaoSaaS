package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchivePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformancePlanStatusEnum;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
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

    // TODO @AI：select list 更合理噢？不然多一次 count
    default List<HrmPerformanceAssessmentDO> selectListByEmployeeId(Long employeeId, int limit) {
        return selectPage(new Page<>(1, limit, false),
                new LambdaQueryWrapperX<HrmPerformanceAssessmentDO>()
                .eq(HrmPerformanceAssessmentDO::getEmployeeId, employeeId)
                .orderByDesc(HrmPerformanceAssessmentDO::getId)).getRecords();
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

    // TODO DONE @AI：未使用的 selectCountByPlanIdAndStatus 已删除。
    // TODO DONE @AI：参评员工支持重复移除、重新加入，物理删除用于避免
    // uk_hrm_performance_assessment_plan_employee 的 deleted 布尔位重复冲突。
    // TODO @AI：不要创建唯一索引。。。
    @Delete("DELETE FROM hrm_performance_assessment WHERE id = #{id}")
    int deleteByIdPhysically(Long id);

    default void deleteByIdsPhysically(Collection<Long> ids) {
        ids.forEach(this::deleteByIdPhysically);
    }

}
