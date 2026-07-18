package cn.iocoder.yudao.module.report.service.goview.nav;

import cn.iocoder.yudao.module.report.controller.admin.goview.nav.vo.GoViewNavSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.nav.GoViewNavConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.nav.GoViewNavDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.nav.GoViewNavMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_NAV_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 导航菜单 Service 实现类
 *
 * 对标 avue-data blade_visual_nav，提供导航菜单的全生命周期管理，支持树形层级结构
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewNavServiceImpl implements GoViewNavService {

    @Resource
    private GoViewNavMapper goViewNavMapper;

    @Override
    public Long createNav(GoViewNavSaveReqVO reqVO) {
        GoViewNavDO nav = GoViewNavConvert.INSTANCE.convert(reqVO);
        goViewNavMapper.insert(nav);
        return nav.getId();
    }

    @Override
    public void updateNav(GoViewNavSaveReqVO reqVO) {
        validateNavExists(reqVO.getId());
        GoViewNavDO updateObj = GoViewNavConvert.INSTANCE.convert(reqVO);
        goViewNavMapper.updateById(updateObj);
    }

    @Override
    public void deleteNav(Long id) {
        validateNavExists(id);
        goViewNavMapper.deleteById(id);
    }

    @Override
    public GoViewNavDO getNav(Long id) {
        return goViewNavMapper.selectById(id);
    }

    @Override
    public List<GoViewNavDO> getNavList() {
        return goViewNavMapper.selectList();
    }

    private void validateNavExists(Long id) {
        if (goViewNavMapper.selectById(id) == null) {
            throw exception(GO_VIEW_NAV_NOT_EXISTS);
        }
    }
}
