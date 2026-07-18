package cn.iocoder.yudao.module.report.service.goview.template;

import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.template.GoViewTemplateConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.template.GoViewTemplateMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_TEMPLATE_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 模板 Service 实现类
 *
 * 对标 avue-data blade_visual_template，提供大屏模板的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewTemplateServiceImpl implements GoViewTemplateService {

    @Resource
    private GoViewTemplateMapper goViewTemplateMapper;

    @Override
    public Long createTemplate(GoViewTemplateSaveReqVO reqVO) {
        // 校验模板名称唯一
        validateTemplateNameUnique(reqVO.getName(), null);
        GoViewTemplateDO template = GoViewTemplateConvert.INSTANCE.convert(reqVO);
        template.setUseCount(0);
        goViewTemplateMapper.insert(template);
        log.info("创建模板成功, id={}, name={}", template.getId(), template.getName());
        return template.getId();
    }

    @Override
    public void updateTemplate(GoViewTemplateSaveReqVO reqVO) {
        validateTemplateExists(reqVO.getId());
        // 校验模板名称唯一
        validateTemplateNameUnique(reqVO.getName(), reqVO.getId());
        GoViewTemplateDO updateObj = GoViewTemplateConvert.INSTANCE.convert(reqVO);
        goViewTemplateMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplate(Long id) {
        validateTemplateExists(id);
        goViewTemplateMapper.deleteById(id);
        log.info("删除模板成功, id={}", id);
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

    /**
     * 校验模板名称唯一
     */
    private void validateTemplateNameUnique(String name, Long excludeId) {
        GoViewTemplateDO existing = goViewTemplateMapper.selectOne(
                new LambdaQueryWrapper<GoViewTemplateDO>()
                        .eq(GoViewTemplateDO::getName, name));
        if (existing != null && !existing.getId().equals(excludeId)) {
            throw exception(GO_VIEW_TEMPLATE_NOT_EXISTS);
        }
    }
}
