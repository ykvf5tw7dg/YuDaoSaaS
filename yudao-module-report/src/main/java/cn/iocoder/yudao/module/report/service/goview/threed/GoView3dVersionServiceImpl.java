package cn.iocoder.yudao.module.report.service.goview.threed;

import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dVersionSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.threed.GoView3dVersionConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dVersionDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.threed.GoView3dVersionMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.threed.GoView3dConfigMapper;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dConfigDO;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_3D_VERSION_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 3D版本 Service 实现类
 *
 * 对标 avue-data blade_visual_3d_version，提供 3D 版本的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoView3dVersionServiceImpl implements GoView3dVersionService {

    @Resource
    private GoView3dVersionMapper goView3dVersionMapper;
    @Resource private GoView3dConfigMapper goView3dConfigMapper;

    @Override
    public Long create3dVersion(GoView3dVersionSaveReqVO reqVO) {
        GoView3dVersionDO version = GoView3dVersionConvert.INSTANCE.convert(reqVO);
        goView3dVersionMapper.insert(version);
        return version.getId();
    }

    @Override
    public void update3dVersion(GoView3dVersionSaveReqVO reqVO) {
        validate3dVersionExists(reqVO.getId());
        GoView3dVersionDO updateObj = GoView3dVersionConvert.INSTANCE.convert(reqVO);
        goView3dVersionMapper.updateById(updateObj);
    }

    @Override
    public void delete3dVersion(Long id) {
        validate3dVersionExists(id);
        goView3dVersionMapper.deleteById(id);
    }

    @Override
    public GoView3dVersionDO get3dVersion(Long id) {
        return goView3dVersionMapper.selectById(id);
    }

    @Override
    public List<GoView3dVersionDO> get3dVersionList() {
        return goView3dVersionMapper.selectList();
    }

    @Override
    public List<GoView3dVersionDO> get3dVersionListBy3dId(Long visual3dId) {
        return goView3dVersionMapper.selectList(GoView3dVersionDO::getVisual3dId, visual3dId);
    }

    @Override
    public void restore3dVersion(Long id) {
        GoView3dVersionDO version = goView3dVersionMapper.selectById(id);
        if (version == null) throw exception(GO_VIEW_3D_VERSION_NOT_EXISTS);
        List<GoView3dConfigDO> configs = goView3dConfigMapper.selectList(GoView3dConfigDO::getVisual3dId, version.getVisual3dId());
        GoView3dConfigDO current = configs.isEmpty() ? null : configs.get(configs.size() - 1);
        if (current != null) {
            goView3dVersionMapper.insert(GoView3dVersionDO.builder().visual3dId(version.getVisual3dId()).data(current.getOptions())
                    .versionNo("backup-" + System.currentTimeMillis()).remark("3D 版本回滚前自动备份").build());
            current.setOptions(version.getData()); goView3dConfigMapper.updateById(current);
        } else {
            goView3dConfigMapper.insert(GoView3dConfigDO.builder().visual3dId(version.getVisual3dId()).options(version.getData()).remark("由版本恢复").build());
        }
    }

    private void validate3dVersionExists(Long id) {
        if (goView3dVersionMapper.selectById(id) == null) {
            throw exception(GO_VIEW_3D_VERSION_NOT_EXISTS);
        }
    }
}
