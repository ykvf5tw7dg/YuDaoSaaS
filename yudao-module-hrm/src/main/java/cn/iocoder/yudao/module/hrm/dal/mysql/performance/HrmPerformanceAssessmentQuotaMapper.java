package cn.iocoder.yudao.module.hrm.dal.mysql.performance;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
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
        delete(new LambdaQueryWrapperX<HrmPerformanceAssessmentQuotaDO>()
                .in(HrmPerformanceAssessmentQuotaDO::getAssessmentId, assessmentIds));
    }

}
