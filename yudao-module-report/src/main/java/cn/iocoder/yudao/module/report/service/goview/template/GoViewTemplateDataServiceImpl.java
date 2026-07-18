package cn.iocoder.yudao.module.report.service.goview.template;

import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateDataSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.template.GoViewTemplateDataConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDataDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.template.GoViewTemplateDataMapper;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_TEMPLATE_DATA_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 模板数据 Service 实现类
 *
 * 对标 avue-data blade_visual_template_data，提供模板配置数据的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewTemplateDataServiceImpl implements GoViewTemplateDataService {

    @Resource
    private GoViewTemplateDataMapper goViewTemplateDataMapper;

    @Override
    public Long createTemplateData(GoViewTemplateDataSaveReqVO reqVO) {
        GoViewTemplateDataDO data = GoViewTemplateDataConvert.INSTANCE.convert(reqVO);
        goViewTemplateDataMapper.insert(data);
        return data.getId();
    }

    @Override
    public void updateTemplateData(GoViewTemplateDataSaveReqVO reqVO) {
        validateTemplateDataExists(reqVO.getId());
        GoViewTemplateDataDO updateObj = GoViewTemplateDataConvert.INSTANCE.convert(reqVO);
        goViewTemplateDataMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplateData(Long id) {
        validateTemplateDataExists(id);
        goViewTemplateDataMapper.deleteById(id);
    }

    @Override
    public GoViewTemplateDataDO getTemplateData(Long id) {
        return goViewTemplateDataMapper.selectById(id);
    }

    @Override
    public List<GoViewTemplateDataDO> getTemplateDataListByTemplateId(Long templateId) {
        return goViewTemplateDataMapper.selectList(
                new LambdaQueryWrapperX<GoViewTemplateDataDO>()
                        .eq(GoViewTemplateDataDO::getTemplateId, templateId)
                        .orderByDesc(GoViewTemplateDataDO::getId));
    }

    private void validateTemplateDataExists(Long id) {
        if (goViewTemplateDataMapper.selectById(id) == null) {
            throw exception(GO_VIEW_TEMPLATE_DATA_NOT_EXISTS);
        }
    }
}
