package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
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
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .in(HrmPerformanceAssessmentStageDO::getAssessmentId, assessmentIds)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getAssessmentId)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getSort));
    }

    default List<HrmPerformanceAssessmentStageDO> selectListByHandlerEmployeeIdAndTypesAndStatus(
            Long handlerEmployeeId, Collection<Integer> types, Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getHandlerEmployeeId, handlerEmployeeId)
                .in(HrmPerformanceAssessmentStageDO::getType, types)
                .eq(HrmPerformanceAssessmentStageDO::getStatus, status)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getDeadlineTime)
                .orderByAsc(HrmPerformanceAssessmentStageDO::getId));
    }

    default List<HrmPerformanceAssessmentStageDO> selectListByHandlerEmployeeIdAndTypeAndStatus(
            Long handlerEmployeeId, Integer type, Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getHandlerEmployeeId, handlerEmployeeId)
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

    default void deleteByAssessmentIds(Collection<Long> assessmentIds) {
        delete(new LambdaQueryWrapperX<HrmPerformanceAssessmentStageDO>()
                .in(HrmPerformanceAssessmentStageDO::getAssessmentId, assessmentIds));
    }

    // TODO DONE @AI：Mapper 更新方法统一使用 update 前缀。
    default int updateToResetByAssessmentIdAndType(Long assessmentId, Integer type, Integer status) {
        return update(new LambdaUpdateWrapper<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getAssessmentId, assessmentId)
                .eq(HrmPerformanceAssessmentStageDO::getType, type)
                .set(HrmPerformanceAssessmentStageDO::getStatus, status)
                .set(HrmPerformanceAssessmentStageDO::getComment, null)
                .set(HrmPerformanceAssessmentStageDO::getRejectReason, null)
                .set(HrmPerformanceAssessmentStageDO::getSubmitTime, null)
                .set(HrmPerformanceAssessmentStageDO::getDeadlineTime, null));
    }

    // TODO DONE @AI：Mapper 更新方法统一使用 update 前缀。
    default int updateToResetByIds(Collection<Long> ids, Integer status) {
        return update(new LambdaUpdateWrapper<HrmPerformanceAssessmentStageDO>()
                .in(HrmPerformanceAssessmentStageDO::getId, ids)
                .set(HrmPerformanceAssessmentStageDO::getStatus, status)
                .set(HrmPerformanceAssessmentStageDO::getScore, null)
                .set(HrmPerformanceAssessmentStageDO::getComment, null)
                .set(HrmPerformanceAssessmentStageDO::getRejectReason, null)
                .set(HrmPerformanceAssessmentStageDO::getSubmitTime, null));
    }

    // TODO DONE @AI：Mapper 更新方法统一使用 update 前缀。
    default int updateToResetForReject(Long id, Integer status, String rejectReason) {
        return update(new LambdaUpdateWrapper<HrmPerformanceAssessmentStageDO>()
                .eq(HrmPerformanceAssessmentStageDO::getId, id)
                .set(HrmPerformanceAssessmentStageDO::getStatus, status)
                .set(HrmPerformanceAssessmentStageDO::getScore, null)
                .set(HrmPerformanceAssessmentStageDO::getComment, null)
                .set(HrmPerformanceAssessmentStageDO::getRejectReason, rejectReason)
                .set(HrmPerformanceAssessmentStageDO::getSubmitTime, null));
    }

}
