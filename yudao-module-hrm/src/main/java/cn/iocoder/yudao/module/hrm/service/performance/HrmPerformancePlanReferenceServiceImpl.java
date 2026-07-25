package cn.iocoder.yudao.module.hrm.service.performance;

import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformancePlanMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * HRM 绩效计划引用 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmPerformancePlanReferenceServiceImpl implements HrmPerformancePlanReferenceService {

    @Resource
    private HrmPerformancePlanMapper performancePlanMapper;

    @Override
    public boolean hasPlanByAssessmentTemplateId(Long assessmentTemplateId) {
        return performancePlanMapper.selectCount(
                HrmPerformancePlanDO::getAssessmentTemplateId, assessmentTemplateId) > 0;
    }

    @Override
    public boolean hasPlanByResultTemplateId(Long resultTemplateId) {
        return performancePlanMapper.selectCount(HrmPerformancePlanDO::getResultTemplateId, resultTemplateId) > 0;
    }

}
