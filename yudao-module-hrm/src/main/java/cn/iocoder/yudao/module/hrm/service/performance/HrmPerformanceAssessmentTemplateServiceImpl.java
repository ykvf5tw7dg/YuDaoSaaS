package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate.HrmPerformanceAssessmentTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceAssessmentTemplateMapper;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceScoreCalculationEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceUpperLimitTypeEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_TEMPLATE_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceConstants.HUNDRED;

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
    private HrmPerformancePlanReferenceService planReferenceService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createAssessmentTemplate(HrmPerformanceAssessmentTemplateSaveReqVO createReqVO) {
        // 1. 校验模板名称和配置
        validateAssessmentTemplateNameUnique(null, createReqVO.getName());
        validateAssessmentTemplateConfig(createReqVO.getDimensions());

        // 2. 创建考核模板
        // TODO @AI：链式调用
        HrmPerformanceAssessmentTemplateDO template = BeanUtils.toBean(createReqVO,
                HrmPerformanceAssessmentTemplateDO.class);
        template.setStatus(CommonStatusEnum.ENABLE.getStatus());
        normalizeAssessmentTemplate(template);
        fillAssessmentTemplateDefaults(template);
        assessmentTemplateMapper.insert(template);
        return template.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateAssessmentTemplate(HrmPerformanceAssessmentTemplateSaveReqVO updateReqVO) {
        // 1.1 校验模板存在
        validateAssessmentTemplateExists(updateReqVO.getId());
        // 1.2 校验模板未被绩效计划使用
        if (planReferenceService.hasPlanByAssessmentTemplateId(updateReqVO.getId())) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }
        // 1.3 校验模板名称和配置
        validateAssessmentTemplateNameUnique(updateReqVO.getId(), updateReqVO.getName());
        validateAssessmentTemplateConfig(updateReqVO.getDimensions());

        // 2. 更新考核模板
        // TODO @AI：链式调用
        HrmPerformanceAssessmentTemplateDO template = BeanUtils.toBean(updateReqVO,
                HrmPerformanceAssessmentTemplateDO.class);
        normalizeAssessmentTemplate(template);
        fillAssessmentTemplateDefaults(template);
        assessmentTemplateMapper.updateById(template);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAssessmentTemplate(Long id) {
        // 1.1 校验模板存在
        validateAssessmentTemplateExists(id);
        // 1.2 校验模板未被绩效计划使用
        if (planReferenceService.hasPlanByAssessmentTemplateId(id)) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }

        // 2. 删除考核模板
        assessmentTemplateMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAssessmentTemplateList(List<Long> ids) {
        for (Long id : ids) {
            deleteAssessmentTemplate(id);
        }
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
    public List<HrmPerformanceAssessmentTemplateDO> getAssessmentTemplateList() {
        return assessmentTemplateMapper.selectListByStatus(CommonStatusEnum.ENABLE.getStatus());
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
        // TODO @AI：notEquals
        if (template != null && !Objects.equals(template.getId(), id)) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_NAME_DUPLICATE);
        }
    }

    // TODO @AI：validator 校验；看看能不能尽量在 validator 校验掉；service 只校验逻辑；
    private void validateAssessmentTemplateConfig(
            List<HrmPerformanceAssessmentTemplateDO.Dimension> dimensions) {
        // TODO @AI：validator 校验
        if (CollUtil.isEmpty(dimensions)) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID, "至少需要一个考核维度");
        }
        Set<String> dimensionNames = new HashSet<>();
        Set<String> quotaNames = new HashSet<>();
        BigDecimal dimensionTotalWeight = BigDecimal.ZERO;
        for (HrmPerformanceAssessmentTemplateDO.Dimension dimension : dimensions) {
            String dimensionName = trimToNull(dimension.getName());
            // TODO @AI：validator 校验
            if (dimensionName == null) {
                throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID, "维度名称不能为空");
            }
            // TODO @AI：validator 校验
            if (!dimensionNames.add(dimensionName)) {
                throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID,
                        "维度名称（" + dimensionName + "）重复");
            }
            // TODO @AI：validator 校验
            validateWeight(dimension.getWeight(), "维度（" + dimensionName + "）权重");
            dimensionTotalWeight = dimensionTotalWeight.add(dimension.getWeight());
            // TODO @AI：validator 校验
            if (CollUtil.isEmpty(dimension.getQuotas())) {
                throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID,
                        "维度（" + dimensionName + "）至少需要一个指标");
            }
            // TODO @AI：validator 校验
            BigDecimal quotaTotalWeight = BigDecimal.ZERO;
            for (HrmPerformanceAssessmentTemplateDO.Quota quota : dimension.getQuotas()) {
                String quotaName = trimToNull(quota.getName());
                if (quotaName == null) {
                    throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID, "指标名称不能为空");
                }
                if (!quotaNames.add(quotaName)) {
                    throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID,
                            "指标名称（" + quotaName + "）重复");
                }
                validateWeight(quota.getWeight(), "指标（" + quotaName + "）权重");
                quotaTotalWeight = quotaTotalWeight.add(quota.getWeight());
            }
            if (Boolean.TRUE.equals(dimension.getAllowEdit())) {
                if (quotaTotalWeight.compareTo(HUNDRED) > 0) {
                    throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID,
                            "可编辑维度（" + dimensionName + "）指标权重总和不能大于 100%");
                }
            } else if (quotaTotalWeight.compareTo(HUNDRED) != 0) {
                throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID,
                        "维度（" + dimensionName + "）指标权重总和必须等于 100%");
            }
        }
        if (dimensionTotalWeight.compareTo(HUNDRED) != 0) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID, "维度权重总和必须等于 100%");
        }
    }

    private void validateWeight(BigDecimal weight, String fieldName) {
        if (weight == null) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID, fieldName + "不能为空");
        }
        if (weight.compareTo(BigDecimal.ZERO) < 0 || weight.compareTo(HUNDRED) > 0) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_CONFIG_INVALID,
                    fieldName + "必须在 0% 到 100% 之间");
        }
    }

    // TODO @AI：已经有通用的全局方法，不要抽取；
    private String trimToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }

    // TODO @AI：链式调用；方法注释；
    private void normalizeAssessmentTemplate(HrmPerformanceAssessmentTemplateDO template) {
        template.setName(template.getName().trim());
        template.setIllustrate(trimToNull(template.getIllustrate()));
        int quotaCount = 0;
        for (HrmPerformanceAssessmentTemplateDO.Dimension dimension : template.getDimensions()) {
            dimension.setName(dimension.getName().trim());
            dimension.setRemark(trimToNull(dimension.getRemark()));
            dimension.setAllowEdit(Boolean.TRUE.equals(dimension.getAllowEdit()));
            for (HrmPerformanceAssessmentTemplateDO.Quota quota : dimension.getQuotas()) {
                quota.setName(quota.getName().trim());
                quota.setIllustrate(trimToNull(quota.getIllustrate()));
                quota.setStandard(trimToNull(quota.getStandard()));
                quotaCount++;
            }
        }
        template.setDimensionCount(template.getDimensions().size());
        template.setQuotaCount(quotaCount);
    }

    // TODO @AI：链式调用，方法注释；
    // TODO @AI：一些你看看，是不是改成前端的必传参数。没必要后端 default 这么多噢。
    private void fillAssessmentTemplateDefaults(HrmPerformanceAssessmentTemplateDO template) {
        template.setScoreCalculation(nvl(template.getScoreCalculation(), HrmPerformanceScoreCalculationEnum.WEIGHTED.getCalculation()));
        template.setUpperLimitType(nvl(template.getUpperLimitType(), HrmPerformanceUpperLimitTypeEnum.NONE.getType()));
        template.setUpperLimitScore(nvl(template.getUpperLimitScore(), HUNDRED));
        template.setStatus(nvl(template.getStatus(), CommonStatusEnum.ENABLE.getStatus()));
    }

    // TODO @AI：hutool 有合适的 工具方法；
    private static <T> T nvl(T value, T defaultValue) {
        return value == null ? defaultValue : value;
    }

}
