package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Mapper
public interface HrmPerformanceAssessmentStageMapper
        extends BaseMapperX<HrmPerformanceAssessmentStageDO> {

    default List<HrmPerformanceAssessmentStageDO> selectListByAssessmentId(Long assessmentId) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getAssessmentId, assessmentId)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getSort)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getId));
    }

    default List<HrmPerformanceAssessmentStageDO> selectListByAssessmentIds(
            Collection<Long> assessmentIds) {
        // TODO @AI：service 里面处理呀；不要在 mapper 处理这个；
        if (assessmentIds == null || assessmentIds.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .in(HrmPerformanceAssessmentStageDO::getAssessmentId, assessmentIds)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getAssessmentId)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getSort));
    }

    // TODO @AI：是不是清理掉噢？
    default List<HrmPerformanceAssessmentStageDO> selectListByHandlerUserIdAndStatus(
            Long handlerUserId, Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getHandlerUserId, handlerUserId)
                .eq(HrmPerformanceAssessmentStageDO::getStatus, status)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getDeadlineTime)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getId));
    }

    default List<HrmPerformanceAssessmentStageDO> selectListByHandlerUserIdAndTypesAndStatus(
            Long handlerUserId, Collection<Integer> types, Integer status) {
        // TODO @AI：service 里面处理呀；不要在 mapper 处理这个；
        if (types == null || types.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getHandlerUserId, handlerUserId)
                .in(HrmPerformanceAssessmentStageDO::getType, types)
                .eq(HrmPerformanceAssessmentStageDO::getStatus, status)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getDeadlineTime)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getId));
    }

    default List<HrmPerformanceAssessmentStageDO> selectListByHandlerUserIdAndTypeAndStatus(
            Long handlerUserId, Integer type, Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getHandlerUserId, handlerUserId)
                .eq(HrmPerformanceAssessmentStageDO::getType, type)
                .eq(HrmPerformanceAssessmentStageDO::getStatus, status)
                .orderByDesc(HrmPerformanceAssessmentStageDO::getSubmitTime)
                .orderByDesc(HrmPerformanceAssessmentStageDO::getId));
    }

    default List<HrmPerformanceAssessmentStageDO> selectListByAssessmentIdAndType(
            Long assessmentId, Integer type) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getAssessmentId, assessmentId)
                .eq(HrmPerformanceAssessmentStageDO::getType, type)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getSort)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getId));
    }

    default List<HrmPerformanceAssessmentStageDO> selectListByAssessmentIdAndTypes(
            Long assessmentId, Collection<Integer> types) {
        // TODO @AI：service 里面处理呀；不要在 mapper 处理这个；
        if (types == null || types.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getAssessmentId, assessmentId)
                .in(HrmPerformanceAssessmentStageDO::getType, types)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getSort)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getId));
    }

    default List<HrmPerformanceAssessmentStageDO> selectListByTypeAndStatusAndDeadlineTimeBefore(
            Integer type, Integer status, LocalDateTime deadlineTime) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getType, type)
                .eq(HrmPerformanceAssessmentStageDO::getStatus, status)
                .le(HrmPerformanceAssessmentStageDO::getDeadlineTime, deadlineTime)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getDeadlineTime)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getId));
    }

    default void deleteByAssessmentId(Long assessmentId) {
        delete(HrmPerformanceAssessmentStageDO::getAssessmentId, assessmentId);
    }

    default void deleteByAssessmentIds(Collection<Long> assessmentIds) {
        // TODO @AI：service 里面处理呀；不要在 mapper 处理这个；
        if (assessmentIds == null || assessmentIds.isEmpty()) {
            return;
        }
        delete(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .in(HrmPerformanceAssessmentStageDO::getAssessmentId, assessmentIds));
    }

}
