package cn.iocoder.yudao.module.hrm.service.performance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO;

import java.util.List;

// TODO @AI：缺少注释；
/**
 * HRM 绩效考核模板 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmPerformanceAssessmentTemplateService {

    Long createAssessmentTemplate(HrmPerformanceAssessmentTemplateSaveReqVO createReqVO);

    void updateAssessmentTemplate(HrmPerformanceAssessmentTemplateSaveReqVO updateReqVO);

    void deleteAssessmentTemplate(Long id);

    void deleteAssessmentTemplateList(List<Long> ids);

    HrmPerformanceAssessmentTemplateDO getAssessmentTemplate(Long id);

    PageResult<HrmPerformanceAssessmentTemplateDO> getAssessmentTemplatePage(
            HrmPerformanceAssessmentTemplatePageReqVO pageReqVO);

    List<HrmPerformanceAssessmentTemplateDO> getAssessmentTemplateList();

    HrmPerformanceAssessmentTemplateDO validateAssessmentTemplateExists(Long id);

}
