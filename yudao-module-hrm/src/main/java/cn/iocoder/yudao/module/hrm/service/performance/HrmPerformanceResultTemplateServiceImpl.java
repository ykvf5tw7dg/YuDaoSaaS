package cn.iocoder.yudao.module.hrm.service.performance;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.resulttemplate.HrmPerformanceResultTemplatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.resulttemplate.HrmPerformanceResultTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.performance.HrmPerformanceResultTemplateMapper;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.HashSet;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_RESULT_TEMPLATE_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.PERFORMANCE_RESULT_TEMPLATE_NOT_EXISTS;

/**
 * HRM 绩效结果模板 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmPerformanceResultTemplateServiceImpl implements HrmPerformanceResultTemplateService {

    @Resource
    private HrmPerformanceResultTemplateMapper resultTemplateMapper;

    @Resource
    @Lazy
    private HrmPerformancePlanService performancePlanService;

    @Override
    public Long createResultTemplate(HrmPerformanceResultTemplateSaveReqVO createReqVO) {
        // 1. 校验结果模板名称唯一
        validateResultTemplateNameUnique(null, createReqVO.getName());

        // 2. 创建结果模板
        HrmPerformanceResultTemplateDO template = buildResultTemplateDO(createReqVO)
                .setStatus(CommonStatusEnum.ENABLE.getStatus());
        resultTemplateMapper.insert(template);
        return template.getId();
    }

    @Override
    public void updateResultTemplate(HrmPerformanceResultTemplateSaveReqVO updateReqVO) {
        // 1.1 校验结果模板存在
        validateResultTemplateExists(updateReqVO.getId());
        // 1.2 校验结果模板未被绩效计划使用
        if (performancePlanService.getPlanCountByResultTemplateId(updateReqVO.getId()) > 0) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }
        // 1.3 校验结果模板名称唯一
        validateResultTemplateNameUnique(updateReqVO.getId(), updateReqVO.getName());

        // 2. 更新结果模板
        HrmPerformanceResultTemplateDO template = buildResultTemplateDO(updateReqVO);
        resultTemplateMapper.updateById(template);
    }

    @Override
    public void deleteResultTemplate(Long id) {
        // 1.1 校验结果模板存在
        validateResultTemplateExists(id);
        // 1.2 校验结果模板未被绩效计划使用
        if (performancePlanService.getPlanCountByResultTemplateId(id) > 0) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }

        // 2. 删除结果模板
        resultTemplateMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteResultTemplateList(List<Long> ids) {
        // 1.1 校验结果模板全部存在
        List<HrmPerformanceResultTemplateDO> templates = resultTemplateMapper.selectByIds(ids);
        if (templates.size() != new HashSet<>(ids).size()) {
            throw exception(PERFORMANCE_RESULT_TEMPLATE_NOT_EXISTS);
        }
        // 1.2 校验结果模板未被绩效计划使用
        for (HrmPerformanceResultTemplateDO template : templates) {
            if (performancePlanService.getPlanCountByResultTemplateId(template.getId()) > 0) {
                throw exception(PERFORMANCE_DATA_ILLEGAL);
            }
        }

        // 2. 批量删除结果模板
        resultTemplateMapper.deleteByIds(ids);
    }

    @Override
    public HrmPerformanceResultTemplateDO getResultTemplate(Long id) {
        return resultTemplateMapper.selectById(id);
    }

    @Override
    public PageResult<HrmPerformanceResultTemplateDO> getResultTemplatePage(
            HrmPerformanceResultTemplatePageReqVO pageReqVO) {
        return resultTemplateMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmPerformanceResultTemplateDO> getResultTemplateList(Integer status) {
        return resultTemplateMapper.selectListByStatus(status);
    }

    @Override
    public HrmPerformanceResultTemplateDO validateResultTemplateExists(Long id) {
        HrmPerformanceResultTemplateDO template = resultTemplateMapper.selectById(id);
        if (template == null) {
            throw exception(PERFORMANCE_RESULT_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    private void validateResultTemplateNameUnique(Long id, String name) {
        HrmPerformanceResultTemplateDO template = resultTemplateMapper.selectByName(name);
        if (template != null && ObjectUtil.notEqual(template.getId(), id)) {
            throw exception(PERFORMANCE_RESULT_TEMPLATE_NAME_DUPLICATE);
        }
    }

    // TODO @AI：// TODO @AI：是不是直接 tobean 拷贝就好了？不用这么复杂？
    /**
     * 构建结果模板持久化对象
     *
     * @param reqVO 结果模板保存参数
     * @return 结果模板持久化对象
     */
    private HrmPerformanceResultTemplateDO buildResultTemplateDO(
            HrmPerformanceResultTemplateSaveReqVO reqVO) {
        return BeanUtils.toBean(reqVO, HrmPerformanceResultTemplateDO.class)
                .setLevels(BeanUtils.toBean(reqVO.getLevels(), HrmPerformanceResultTemplateDO.Level.class));
    }

}
