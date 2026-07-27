package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Mapper
public interface HrmPerformanceAssessmentQuotaMapper extends BaseMapperX<HrmPerformanceAssessmentQuotaDO> {

    default List<HrmPerformanceAssessmentQuotaDO> selectListByAssessmentId(Long assessmentId) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentQuotaDO>()
                .eq(HrmPerformanceAssessmentQuotaDO::getAssessmentId, assessmentId)
                .orderByAsc(HrmPerformanceAssessmentQuotaDO::getSort)
                .orderByAsc(HrmPerformanceAssessmentQuotaDO::getId));
    }

    default List<HrmPerformanceAssessmentQuotaDO> selectListByAssessmentIds(
            Collection<Long> assessmentIds) {
        // TODO @AI：service 里面处理呀；不要在 mapper 处理这个；
        if (assessmentIds == null || assessmentIds.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentQuotaDO>()
                .in(HrmPerformanceAssessmentQuotaDO::getAssessmentId, assessmentIds)
                .orderByAsc(HrmPerformanceAssessmentQuotaDO::getAssessmentId)
                .orderByAsc(HrmPerformanceAssessmentQuotaDO::getSort)
                .orderByAsc(HrmPerformanceAssessmentQuotaDO::getId));
    }

    default void deleteByAssessmentId(Long assessmentId) {
        delete(HrmPerformanceAssessmentQuotaDO::getAssessmentId, assessmentId);
    }

    default void deleteByAssessmentIds(Collection<Long> assessmentIds) {
        // TODO @AI：service 里面处理呀；不要在 mapper 处理这个；
        if (assessmentIds == null || assessmentIds.isEmpty()) {
            return;
        }
        delete(new LambdaQueryWrapperX<HrmPerformanceAssessmentQuotaDO>()
                .in(HrmPerformanceAssessmentQuotaDO::getAssessmentId, assessmentIds));
    }

}
