package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.workspace.GoViewWorkspaceSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewWorkspaceConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewWorkspaceDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewWorkspaceMapper;
import cn.iocoder.yudao.module.report.enums.goview.GoViewWorkspaceTypeEnum;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_WORKSPACE_NOT_EXISTS;

/**
 * GoView 工作空间 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class GoViewWorkspaceServiceImpl implements GoViewWorkspaceService {

    @Resource
    private GoViewWorkspaceMapper goViewWorkspaceMapper;

    @Override
    public Long createWorkspace(GoViewWorkspaceSaveReqVO reqVO) {
        GoViewWorkspaceDO workspace = GoViewWorkspaceConvert.INSTANCE.convert(reqVO);
        workspace.setType(GoViewWorkspaceTypeEnum.SHARED.getType());
        workspace.setOwner(String.valueOf(SecurityFrameworkUtils.getLoginUserId()));
        workspace.setSort(0);
        goViewWorkspaceMapper.insert(workspace);
        return workspace.getId();
    }

    @Override
    public void updateWorkspace(GoViewWorkspaceSaveReqVO reqVO) {
        validateWorkspaceExists(reqVO.getId());
        GoViewWorkspaceDO updateObj = GoViewWorkspaceConvert.INSTANCE.convert(reqVO);
        goViewWorkspaceMapper.updateById(updateObj);
    }

    @Override
    public void deleteWorkspace(Long id) {
        validateWorkspaceExists(id);
        goViewWorkspaceMapper.deleteById(id);
    }

    @Override
    public GoViewWorkspaceDO getWorkspace(Long id) {
        return goViewWorkspaceMapper.selectById(id);
    }

    @Override
    public List<GoViewWorkspaceDO> getWorkspaceList() {
        return goViewWorkspaceMapper.selectList();
    }

    private void validateWorkspaceExists(Long id) {
        if (goViewWorkspaceMapper.selectById(id) == null) {
            throw exception(GO_VIEW_WORKSPACE_NOT_EXISTS);
        }
    }
}
