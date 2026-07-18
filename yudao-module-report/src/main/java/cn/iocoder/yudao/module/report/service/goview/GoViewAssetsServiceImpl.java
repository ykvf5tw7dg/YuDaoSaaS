package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.assets.GoViewAssetsSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewAssetsConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewAssetsDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewAssetsMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_ASSETS_NOT_EXISTS;

/**
 * GoView 资源管理 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoViewAssetsServiceImpl implements GoViewAssetsService {

    @Resource
    private GoViewAssetsMapper goViewAssetsMapper;

    @Override
    public Long createAssets(GoViewAssetsSaveReqVO reqVO) {
        GoViewAssetsDO assets = GoViewAssetsConvert.INSTANCE.convert(reqVO);
        goViewAssetsMapper.insert(assets);
        return assets.getId();
    }

    @Override
    public void updateAssets(GoViewAssetsSaveReqVO reqVO) {
        validateAssetsExists(reqVO.getId());
        GoViewAssetsDO updateObj = GoViewAssetsConvert.INSTANCE.convert(reqVO);
        goViewAssetsMapper.updateById(updateObj);
    }

    @Override
    public void deleteAssets(Long id) {
        validateAssetsExists(id);
        goViewAssetsMapper.deleteById(id);
    }

    @Override
    public GoViewAssetsDO getAssets(Long id) {
        return goViewAssetsMapper.selectById(id);
    }

    @Override
    public List<GoViewAssetsDO> getAssetsList() {
        return goViewAssetsMapper.selectList();
    }

    private void validateAssetsExists(Long id) {
        if (goViewAssetsMapper.selectById(id) == null) {
            throw exception(GO_VIEW_ASSETS_NOT_EXISTS);
        }
    }
}
