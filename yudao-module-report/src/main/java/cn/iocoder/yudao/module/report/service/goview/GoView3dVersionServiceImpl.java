package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.threedversion.GoView3dVersionSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoView3dVersionConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoView3dVersionDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoView3dVersionMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_3D_VERSION_NOT_EXISTS;

/**
 * GoView 3D版本 Service 实现类
 *
 * 对标 avue-data blade_visual_3d_version，提供 3D 版本的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoView3dVersionServiceImpl implements GoView3dVersionService {

    @Resource
    private GoView3dVersionMapper goView3dVersionMapper;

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

    private void validate3dVersionExists(Long id) {
        if (goView3dVersionMapper.selectById(id) == null) {
            throw exception(GO_VIEW_3D_VERSION_NOT_EXISTS);
        }
    }
}
