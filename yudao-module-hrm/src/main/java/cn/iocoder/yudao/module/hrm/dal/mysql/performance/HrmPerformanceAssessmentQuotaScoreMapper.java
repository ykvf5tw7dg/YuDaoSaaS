package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaScoreDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmPerformanceAssessmentQuotaScoreMapper
        extends BaseMapperX<HrmPerformanceAssessmentQuotaScoreDO> {

    default List<HrmPerformanceAssessmentQuotaScoreDO> selectListByAssessmentStageId(Long assessmentStageId) {
        return selectList(HrmPerformanceAssessmentQuotaScoreDO::getAssessmentStageId, assessmentStageId);
    }

    default List<HrmPerformanceAssessmentQuotaScoreDO> selectListByAssessmentStageIds(
            Collection<Long> assessmentStageIds) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentQuotaScoreDO>()
                .in(HrmPerformanceAssessmentQuotaScoreDO::getAssessmentStageId,
                        assessmentStageIds));
    }

    // TODO DONE @AI：评分驳回后允许同一阶段和指标重新评分，物理删除用于避免
    // uk_hrm_performance_assessment_quota_score_stage_quota 的 deleted 布尔位重复冲突。
    // TODO @AI：不要创建唯一索引。。
    @Delete("DELETE FROM hrm_performance_assessment_quota_score "
            + "WHERE assessment_stage_id = #{assessmentStageId}")
    void deleteByAssessmentStageId(Long assessmentStageId);

    default void deleteByAssessmentStageIds(Collection<Long> assessmentStageIds) {
        delete(new LambdaQueryWrapperX<HrmPerformanceAssessmentQuotaScoreDO>()
                .in(HrmPerformanceAssessmentQuotaScoreDO::getAssessmentStageId,
                        assessmentStageIds));
    }

}
