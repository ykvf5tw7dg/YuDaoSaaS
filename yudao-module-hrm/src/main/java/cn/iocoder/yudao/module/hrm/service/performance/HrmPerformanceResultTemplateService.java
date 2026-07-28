package cn.iocoder.yudao.module.hrm.service.performance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.resulttemplate.HrmPerformanceResultTemplatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.resulttemplate.HrmPerformanceResultTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * HRM 绩效结果模板 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmPerformanceResultTemplateService {

    /**
     * 创建绩效结果模板
     *
     * @param createReqVO 创建信息
     * @return 模板编号
     */
    Long createResultTemplate(@Valid HrmPerformanceResultTemplateSaveReqVO createReqVO);

    /**
     * 更新绩效结果模板
     *
     * @param updateReqVO 更新信息
     */
    void updateResultTemplate(@Valid HrmPerformanceResultTemplateSaveReqVO updateReqVO);

    /**
     * 删除绩效结果模板
     *
     * @param id 模板编号
     */
    void deleteResultTemplate(Long id);

    /**
     * 批量删除绩效结果模板
     *
     * @param ids 模板编号列表
     */
    void deleteResultTemplateList(List<Long> ids);

    /**
     * 获得绩效结果模板
     *
     * @param id 模板编号
     * @return 绩效结果模板
     */
    HrmPerformanceResultTemplateDO getResultTemplate(Long id);

    /**
     * 获得绩效结果模板分页
     *
     * @param pageReqVO 分页查询
     * @return 绩效结果模板分页
     */
    PageResult<HrmPerformanceResultTemplateDO> getResultTemplatePage(
            HrmPerformanceResultTemplatePageReqVO pageReqVO);

    /**
     * 获得绩效结果模板列表
     *
     * @param status 状态
     * @return 绩效结果模板列表
     */
    List<HrmPerformanceResultTemplateDO> getResultTemplateList(Integer status);

    /**
     * 校验绩效结果模板存在
     *
     * @param id 模板编号
     * @return 绩效结果模板
     */
    HrmPerformanceResultTemplateDO validateResultTemplateExists(Long id);

}
