package cn.iocoder.yudao.module.hrm.service.performance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * HRM 绩效考核模板 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmPerformanceAssessmentTemplateService {

    /**
     * 创建绩效考核模板
     *
     * @param createReqVO 创建信息
     * @return 模板编号
     */
    Long createAssessmentTemplate(@Valid HrmPerformanceAssessmentTemplateSaveReqVO createReqVO);

    /**
     * 更新绩效考核模板
     *
     * @param updateReqVO 更新信息
     */
    void updateAssessmentTemplate(@Valid HrmPerformanceAssessmentTemplateSaveReqVO updateReqVO);

    /**
     * 删除绩效考核模板
     *
     * @param id 模板编号
     */
    void deleteAssessmentTemplate(Long id);

    /**
     * 批量删除绩效考核模板
     *
     * @param ids 模板编号列表
     */
    void deleteAssessmentTemplateList(List<Long> ids);

    /**
     * 获得绩效考核模板
     *
     * @param id 模板编号
     * @return 绩效考核模板
     */
    HrmPerformanceAssessmentTemplateDO getAssessmentTemplate(Long id);

    /**
     * 获得绩效考核模板分页
     *
     * @param pageReqVO 分页查询
     * @return 绩效考核模板分页
     */
    PageResult<HrmPerformanceAssessmentTemplateDO> getAssessmentTemplatePage(
            HrmPerformanceAssessmentTemplatePageReqVO pageReqVO);

    // TODO @AI：按照别的模块风格，应该是 getAssessmentTemplateListByStatus(status)，而不是 getEnabledAssessmentTemplateList()，因为 status 是枚举类型，可能有多个状态需要查询。
    /**
     * 获得启用的绩效考核模板精简列表
     *
     * @return 绩效考核模板列表
     */
    List<HrmPerformanceAssessmentTemplateDO> getEnabledAssessmentTemplateList();

    /**
     * 校验绩效考核模板存在
     *
     * @param id 模板编号
     * @return 绩效考核模板
     */
    HrmPerformanceAssessmentTemplateDO validateAssessmentTemplateExists(Long id);

}
