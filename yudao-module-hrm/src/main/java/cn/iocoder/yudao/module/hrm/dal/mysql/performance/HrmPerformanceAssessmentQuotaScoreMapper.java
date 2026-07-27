package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaScoreDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Mapper
public interface HrmPerformanceAssessmentQuotaScoreMapper
        extends BaseMapperX<HrmPerformanceAssessmentQuotaScoreDO> {

    default List<HrmPerformanceAssessmentQuotaScoreDO> selectListByAssessmentStageId(Long assessmentStageId) {
        return selectList(HrmPerformanceAssessmentQuotaScoreDO::getAssessmentStageId, assessmentStageId);
    }

    default List<HrmPerformanceAssessmentQuotaScoreDO> selectListByAssessmentStageIds(
            Collection<Long> assessmentStageIds) {
        if (assessmentStageIds == null || assessmentStageIds.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentQuotaScoreDO>()
                .in(HrmPerformanceAssessmentQuotaScoreDO::getAssessmentStageId,
                        assessmentStageIds));
    }

    // TODO @AI：逻辑删除噢
    @Delete("DELETE FROM hrm_performance_assessment_quota_score "
            + "WHERE assessment_stage_id = #{assessmentStageId}")
    void deleteByAssessmentStageId(Long assessmentStageId);

    default void deleteByAssessmentStageIds(Collection<Long> assessmentStageIds) {
        // TODO @AI：这个 service 里面处理呀；不要在 mapper 处理这个；
        if (assessmentStageIds == null || assessmentStageIds.isEmpty()) {
            return;
        }
        delete(new LambdaQueryWrapperX<HrmPerformanceAssessmentQuotaScoreDO>()
                .in(HrmPerformanceAssessmentQuotaScoreDO::getAssessmentStageId,
                        assessmentStageIds));
    }

}
