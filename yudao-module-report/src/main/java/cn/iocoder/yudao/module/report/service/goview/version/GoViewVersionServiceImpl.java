package cn.iocoder.yudao.module.report.service.goview.version;

import cn.iocoder.yudao.module.report.controller.admin.goview.version.vo.GoViewVersionSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.version.GoViewVersionConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.version.GoViewVersionDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.version.GoViewVersionMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.project.GoViewProjectMapper;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_VERSION_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 版本历史 Service 实现类
 *
 * 对标 avue-data blade_visual_version，提供版本快照的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewVersionServiceImpl implements GoViewVersionService {

    @Resource
    private GoViewVersionMapper goViewVersionMapper;
    @Resource
    private GoViewProjectMapper goViewProjectMapper;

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

    @Override
    public void restoreVersion(Long id) {
        GoViewVersionDO version = goViewVersionMapper.selectById(id);
        if (version == null) throw exception(GO_VIEW_VERSION_NOT_EXISTS);
        GoViewProjectDO project = goViewProjectMapper.selectById(version.getProjectId());
        if (project == null) throw exception(cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_PROJECT_NOT_EXISTS);
        // 回滚前自动保存当前内容，避免误操作导致现状丢失。
        GoViewVersionDO backup = GoViewVersionDO.builder().projectId(project.getId()).data(project.getContent())
                .versionNo("backup-" + System.currentTimeMillis()).remark("版本回滚前自动备份").build();
        goViewVersionMapper.insert(backup);
        project.setContent(version.getData());
        goViewProjectMapper.updateById(project);
    }

    private void validateVersionExists(Long id) {
        if (goViewVersionMapper.selectById(id) == null) {
            throw exception(GO_VIEW_VERSION_NOT_EXISTS);
        }
    }
}
