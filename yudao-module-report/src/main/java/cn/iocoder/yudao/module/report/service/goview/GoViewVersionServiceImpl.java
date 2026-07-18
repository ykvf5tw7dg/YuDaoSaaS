package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.version.GoViewVersionSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewVersionConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewVersionDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewVersionMapper;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_VERSION_NOT_EXISTS;

/**
 * GoView 版本历史 Service 实现类
 *
 * 对标 avue-data blade_visual_version，提供版本快照的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoViewVersionServiceImpl implements GoViewVersionService {

    @Resource
    private GoViewVersionMapper goViewVersionMapper;

    @Override
    public Long createVersion(GoViewVersionSaveReqVO reqVO) {
        GoViewVersionDO version = GoViewVersionConvert.INSTANCE.convert(reqVO);
        goViewVersionMapper.insert(version);
        return version.getId();
    }

    @Override
    public void updateVersion(GoViewVersionSaveReqVO reqVO) {
        validateVersionExists(reqVO.getId());
        GoViewVersionDO updateObj = GoViewVersionConvert.INSTANCE.convert(reqVO);
        goViewVersionMapper.updateById(updateObj);
    }

    @Override
    public void deleteVersion(Long id) {
        validateVersionExists(id);
        goViewVersionMapper.deleteById(id);
    }

    @Override
    public GoViewVersionDO getVersion(Long id) {
        return goViewVersionMapper.selectById(id);
    }

    @Override
    public List<GoViewVersionDO> getVersionListByProjectId(Long projectId) {
        return goViewVersionMapper.selectList(
                new LambdaQueryWrapperX<GoViewVersionDO>()
                        .eq(GoViewVersionDO::getProjectId, projectId)
                        .orderByDesc(GoViewVersionDO::getId));
    }

    private void validateVersionExists(Long id) {
        if (goViewVersionMapper.selectById(id) == null) {
            throw exception(GO_VIEW_VERSION_NOT_EXISTS);
        }
    }
}
