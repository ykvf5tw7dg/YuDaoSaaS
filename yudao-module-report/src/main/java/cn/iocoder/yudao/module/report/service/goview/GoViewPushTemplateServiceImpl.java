package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.pushtemplate.GoViewPushTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewPushTemplateConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewPushTemplateDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewPushTemplateMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_PUSH_TEMPLATE_NOT_EXISTS;

/**
 * GoView 推送模板 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoViewPushTemplateServiceImpl implements GoViewPushTemplateService {

    @Resource
    private GoViewPushTemplateMapper goViewPushTemplateMapper;

    @Override
    public Long createPushTemplate(GoViewPushTemplateSaveReqVO reqVO) {
        GoViewPushTemplateDO pushTemplate = GoViewPushTemplateConvert.INSTANCE.convert(reqVO);
        goViewPushTemplateMapper.insert(pushTemplate);
        return pushTemplate.getId();
    }

    @Override
    public void updatePushTemplate(GoViewPushTemplateSaveReqVO reqVO) {
        validatePushTemplateExists(reqVO.getId());
        GoViewPushTemplateDO updateObj = GoViewPushTemplateConvert.INSTANCE.convert(reqVO);
        goViewPushTemplateMapper.updateById(updateObj);
    }

    @Override
    public void deletePushTemplate(Long id) {
        validatePushTemplateExists(id);
        goViewPushTemplateMapper.deleteById(id);
    }

    @Override
    public GoViewPushTemplateDO getPushTemplate(Long id) {
        return goViewPushTemplateMapper.selectById(id);
    }

    @Override
    public List<GoViewPushTemplateDO> getPushTemplateList() {
        return goViewPushTemplateMapper.selectList();
    }

    private void validatePushTemplateExists(Long id) {
        if (goViewPushTemplateMapper.selectById(id) == null) {
            throw exception(GO_VIEW_PUSH_TEMPLATE_NOT_EXISTS);
        }
    }
}
