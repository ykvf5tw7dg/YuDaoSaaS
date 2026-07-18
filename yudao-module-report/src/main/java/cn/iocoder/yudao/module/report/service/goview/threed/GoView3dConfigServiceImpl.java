package cn.iocoder.yudao.module.report.service.goview.threed;

import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dConfigSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.threed.GoView3dConfigConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dConfigDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.threed.GoView3dConfigMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_3D_CONFIG_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 3D配置 Service 实现类
 *
 * 对标 avue-data blade_visual_3d_config，提供 3D 配置的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoView3dConfigServiceImpl implements GoView3dConfigService {

    @Resource
    private GoView3dConfigMapper goView3dConfigMapper;

    @Override
    public Long create3dConfig(GoView3dConfigSaveReqVO reqVO) {
        GoView3dConfigDO config = GoView3dConfigConvert.INSTANCE.convert(reqVO);
        goView3dConfigMapper.insert(config);
        return config.getId();
    }

    @Override
    public void update3dConfig(GoView3dConfigSaveReqVO reqVO) {
        validate3dConfigExists(reqVO.getId());
        GoView3dConfigDO updateObj = GoView3dConfigConvert.INSTANCE.convert(reqVO);
        goView3dConfigMapper.updateById(updateObj);
    }

    @Override
    public void delete3dConfig(Long id) {
        validate3dConfigExists(id);
        goView3dConfigMapper.deleteById(id);
    }

    @Override
    public GoView3dConfigDO get3dConfig(Long id) {
        return goView3dConfigMapper.selectById(id);
    }

    @Override
    public List<GoView3dConfigDO> get3dConfigList() {
        return goView3dConfigMapper.selectList();
    }

    @Override
    public List<GoView3dConfigDO> get3dConfigListBy3dId(Long visual3dId) {
        return goView3dConfigMapper.selectList(GoView3dConfigDO::getVisual3dId, visual3dId);
    }

    private void validate3dConfigExists(Long id) {
        if (goView3dConfigMapper.selectById(id) == null) {
            throw exception(GO_VIEW_3D_CONFIG_NOT_EXISTS);
        }
    }
}
