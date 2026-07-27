package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentAppealRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Collection;

@Mapper
public interface HrmPerformanceAssessmentAppealRecordMapper
        extends BaseMapperX<HrmPerformanceAssessmentAppealRecordDO> {

    default List<HrmPerformanceAssessmentAppealRecordDO> selectListByAssessmentIdAndStatus(
            Long assessmentId, Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentAppealRecordDO>()
                .eq(HrmPerformanceAssessmentAppealRecordDO::getAssessmentId, assessmentId)
                .eqIfPresent(HrmPerformanceAssessmentAppealRecordDO::getStatus, status)
                .orderByAsc(HrmPerformanceAssessmentAppealRecordDO::getId));
    }

    default void deleteByAssessmentId(Long assessmentId) {
        delete(HrmPerformanceAssessmentAppealRecordDO::getAssessmentId, assessmentId);
    }

    default void deleteByAssessmentIds(Collection<Long> assessmentIds) {
        delete(new LambdaQueryWrapperX<HrmPerformanceAssessmentAppealRecordDO>()
                .in(HrmPerformanceAssessmentAppealRecordDO::getAssessmentId, assessmentIds));
    }

}
