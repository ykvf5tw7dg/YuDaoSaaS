package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.component.GoViewComponentSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewComponentConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewComponentDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewComponentMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_COMPONENT_NOT_EXISTS;

/**
 * GoView 自定义组件 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoViewComponentServiceImpl implements GoViewComponentService {

    @Resource
    private GoViewComponentMapper goViewComponentMapper;

    @Override
    public Long createComponent(GoViewComponentSaveReqVO reqVO) {
        GoViewComponentDO component = GoViewComponentConvert.INSTANCE.convert(reqVO);
        goViewComponentMapper.insert(component);
        return component.getId();
    }

    @Override
    public void updateComponent(GoViewComponentSaveReqVO reqVO) {
        validateComponentExists(reqVO.getId());
        GoViewComponentDO updateObj = GoViewComponentConvert.INSTANCE.convert(reqVO);
        goViewComponentMapper.updateById(updateObj);
    }

    @Override
    public void deleteComponent(Long id) {
        validateComponentExists(id);
        goViewComponentMapper.deleteById(id);
    }

    @Override
    public GoViewComponentDO getComponent(Long id) {
        return goViewComponentMapper.selectById(id);
    }

    @Override
    public List<GoViewComponentDO> getComponentList() {
        return goViewComponentMapper.selectList();
    }

    private void validateComponentExists(Long id) {
        if (goViewComponentMapper.selectById(id) == null) {
            throw exception(GO_VIEW_COMPONENT_NOT_EXISTS);
        }
    }
}
