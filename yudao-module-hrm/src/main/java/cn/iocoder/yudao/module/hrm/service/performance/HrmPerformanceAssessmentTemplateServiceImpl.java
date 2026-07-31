package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentTemplateMapper;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.HashSet;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_TEMPLATE_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_DATA_ILLEGAL;

/**
 * HRM 绩效考核模板 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmPerformanceAssessmentTemplateServiceImpl implements HrmPerformanceAssessmentTemplateService {

    @Resource
    private HrmPerformanceAssessmentTemplateMapper assessmentTemplateMapper;

    @Resource
    @Lazy
    private HrmPerformancePlanService performancePlanService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createAssessmentTemplate(HrmPerformanceAssessmentTemplateSaveReqVO createReqVO) {
        // 1. 校验模板名称唯一
        validateAssessmentTemplateNameUnique(null, createReqVO.getName());

        // 2. 创建考核模板
        HrmPerformanceAssessmentTemplateDO template = buildAssessmentTemplateDO(createReqVO)
                .setStatus(CommonStatusEnum.ENABLE.getStatus());
        normalizeAssessmentTemplate(template);
        assessmentTemplateMapper.insert(template);
        return template.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateAssessmentTemplate(HrmPerformanceAssessmentTemplateSaveReqVO updateReqVO) {
        // 1.1 校验模板存在
        validateAssessmentTemplateExists(updateReqVO.getId());
        // 1.2 校验模板未被绩效计划使用
        if (performancePlanService.getPlanCountByAssessmentTemplateId(updateReqVO.getId()) > 0) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }
        // 1.3 校验模板名称唯一
        validateAssessmentTemplateNameUnique(updateReqVO.getId(), updateReqVO.getName());

        // 2. 更新考核模板
        HrmPerformanceAssessmentTemplateDO template = buildAssessmentTemplateDO(updateReqVO);
        normalizeAssessmentTemplate(template);
        assessmentTemplateMapper.updateById(template);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAssessmentTemplate(Long id) {
        // 1.1 校验模板存在
        validateAssessmentTemplateExists(id);
        // 1.2 校验模板未被绩效计划使用
        if (performancePlanService.getPlanCountByAssessmentTemplateId(id) > 0) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }

        // 2. 删除考核模板
        assessmentTemplateMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAssessmentTemplateList(List<Long> ids) {
        // 1.1 校验模板全部存在
        List<HrmPerformanceAssessmentTemplateDO> templates = assessmentTemplateMapper.selectByIds(ids);
        if (templates.size() != new HashSet<>(ids).size()) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS);
        }
        // 1.2 校验模板未被绩效计划使用
        for (HrmPerformanceAssessmentTemplateDO template : templates) {
            if (performancePlanService.getPlanCountByAssessmentTemplateId(template.getId()) > 0) {
                throw exception(PERFORMANCE_DATA_ILLEGAL);
            }
        }

        // 2. 批量删除考核模板
        assessmentTemplateMapper.deleteByIds(ids);
    }

    @Override
    public HrmPerformanceAssessmentTemplateDO getAssessmentTemplate(Long id) {
        return assessmentTemplateMapper.selectById(id);
    }

    @Override
    public PageResult<HrmPerformanceAssessmentTemplateDO> getAssessmentTemplatePage(
            HrmPerformanceAssessmentTemplatePageReqVO pageReqVO) {
        return assessmentTemplateMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmPerformanceAssessmentTemplateDO> getAssessmentTemplateListByStatus(Integer status) {
        return assessmentTemplateMapper.selectListByStatus(status);
    }

    @Override
    public HrmPerformanceAssessmentTemplateDO validateAssessmentTemplateExists(Long id) {
        HrmPerformanceAssessmentTemplateDO template = assessmentTemplateMapper.selectById(id);
        if (template == null) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    private void validateAssessmentTemplateNameUnique(Long id, String name) {
        HrmPerformanceAssessmentTemplateDO template = assessmentTemplateMapper.selectByName(name);
        if (template != null && ObjectUtil.notEqual(template.getId(), id)) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_NAME_DUPLICATE);
        }
    }

    // TODO @AI：是不是直接 tobean 拷贝就好了？不用这么复杂？
    /**
     * 构建考核模板持久化对象
     *
     * @param reqVO 考核模板保存参数
     * @return 考核模板持久化对象
     */
    private HrmPerformanceAssessmentTemplateDO buildAssessmentTemplateDO(
            HrmPerformanceAssessmentTemplateSaveReqVO reqVO) {
        HrmPerformanceAssessmentTemplateDO template = BeanUtils.toBean(reqVO,
                HrmPerformanceAssessmentTemplateDO.class);
        template.setDimensions(convertList(reqVO.getDimensions(), dimension ->
                BeanUtils.toBean(dimension, HrmPerformanceAssessmentTemplateDO.Dimension.class)
                        .setQuotas(BeanUtils.toBean(dimension.getQuotas(),
                                HrmPerformanceAssessmentTemplateDO.Quota.class))));
        return template;
    }

    /**
     * 规范化考核模板，并重新计算维度、指标数量
     *
     * @param template 考核模板
     */
    private void normalizeAssessmentTemplate(HrmPerformanceAssessmentTemplateDO template) {
        template.setName(template.getName().trim()).setIllustrate(StringUtils.trimToNull(template.getIllustrate()));
        int quotaCount = 0;
        for (HrmPerformanceAssessmentTemplateDO.Dimension dimension : template.getDimensions()) {
            dimension.setName(dimension.getName().trim()).setRemark(StringUtils.trimToNull(dimension.getRemark()))
                    .setAllowEdit(Boolean.TRUE.equals(dimension.getAllowEdit()));
            for (HrmPerformanceAssessmentTemplateDO.Quota quota : dimension.getQuotas()) {
                quota.setName(quota.getName().trim())
                        .setIllustrate(StringUtils.trimToNull(quota.getIllustrate()))
                        .setStandard(StringUtils.trimToNull(quota.getStandard()));
                quotaCount++;
            }
        }
        template.setDimensionCount(template.getDimensions().size()).setQuotaCount(quotaCount);
    }

}
