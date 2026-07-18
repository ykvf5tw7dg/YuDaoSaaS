package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.template.GoViewTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewTemplateConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewTemplateDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewTemplateMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_TEMPLATE_NOT_EXISTS;

/**
 * GoView 模板 Service 实现类
 *
 * 对标 avue-data blade_visual_template，提供大屏模板的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoViewTemplateServiceImpl implements GoViewTemplateService {

    @Resource
    private GoViewTemplateMapper goViewTemplateMapper;

    @Override
    public Long createTemplate(GoViewTemplateSaveReqVO reqVO) {
        GoViewTemplateDO template = GoViewTemplateConvert.INSTANCE.convert(reqVO);
        template.setUseCount(0);
        goViewTemplateMapper.insert(template);
        return template.getId();
    }

    @Override
    public void updateTemplate(GoViewTemplateSaveReqVO reqVO) {
        validateTemplateExists(reqVO.getId());
        GoViewTemplateDO updateObj = GoViewTemplateConvert.INSTANCE.convert(reqVO);
        goViewTemplateMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplate(Long id) {
        validateTemplateExists(id);
        goViewTemplateMapper.deleteById(id);
    }

    @Override
    public GoViewTemplateDO getTemplate(Long id) {
        return goViewTemplateMapper.selectById(id);
    }

    @Override
    public List<GoViewTemplateDO> getTemplateList() {
        return goViewTemplateMapper.selectList();
    }

    private void validateTemplateExists(Long id) {
        if (goViewTemplateMapper.selectById(id) == null) {
            throw exception(GO_VIEW_TEMPLATE_NOT_EXISTS);
        }
    }
}
