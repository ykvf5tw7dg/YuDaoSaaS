package cn.iocoder.yudao.module.report.service.goview.workspace;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceMemberDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.workspace.GoViewWorkspaceMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.workspace.GoViewWorkspaceMemberMapper;
import cn.iocoder.yudao.module.report.enums.goview.GoViewWorkspaceRoleEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_WORKSPACE_ACCESS_DENIED;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_WORKSPACE_NOT_EXISTS;

@Service
public class GoViewWorkspaceAccessServiceImpl implements GoViewWorkspaceAccessService {

    @Resource
    private GoViewWorkspaceMapper workspaceMapper;
    @Resource
    private GoViewWorkspaceMemberMapper workspaceMemberMapper;

    @Override
    public void checkReadable(Long workspaceId) {
        resolveAccess(workspaceId, AccessLevel.READ);
    }

    @Override
    public void checkWritable(Long workspaceId) {
        resolveAccess(workspaceId, AccessLevel.WRITE);
    }

    @Override
    public void checkManageable(Long workspaceId) {
        resolveAccess(workspaceId, AccessLevel.MANAGE);
    }

    @Override
    public List<Long> getReadableWorkspaceIds() {
        String userId = currentUserId();
        Set<Long> ids = new LinkedHashSet<>();
        workspaceMapper.selectList(new LambdaQueryWrapper<GoViewWorkspaceDO>()
                        .eq(GoViewWorkspaceDO::getOwner, userId))
                .forEach(workspace -> ids.add(workspace.getId()));
        workspaceMemberMapper.selectList(new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                        .eq(GoViewWorkspaceMemberDO::getUserId, userId))
                .forEach(member -> ids.add(member.getWorkspaceId()));
        return List.copyOf(ids);
    }

    private void resolveAccess(Long workspaceId, AccessLevel level) {
        if (workspaceId == null) {
            throw exception(GO_VIEW_WORKSPACE_ACCESS_DENIED);
        }
        GoViewWorkspaceDO workspace = workspaceMapper.selectById(workspaceId);
        if (workspace == null) {
            throw exception(GO_VIEW_WORKSPACE_NOT_EXISTS);
        }
        String userId = currentUserId();
        if (userId.equals(workspace.getOwner())) {
            return;
        }
        GoViewWorkspaceMemberDO member = workspaceMemberMapper.selectOne(
                new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                        .eq(GoViewWorkspaceMemberDO::getWorkspaceId, workspaceId)
                        .eq(GoViewWorkspaceMemberDO::getUserId, userId));
        if (member == null) {
            throw exception(GO_VIEW_WORKSPACE_ACCESS_DENIED);
        }
        GoViewWorkspaceRoleEnum role = GoViewWorkspaceRoleEnum.valueOfRole(member.getRole());
        if (role == null
                || (level == AccessLevel.WRITE && role == GoViewWorkspaceRoleEnum.VIEWER)
                || (level == AccessLevel.MANAGE && role != GoViewWorkspaceRoleEnum.ADMIN
                        && role != GoViewWorkspaceRoleEnum.OWNER)) {
            throw exception(GO_VIEW_WORKSPACE_ACCESS_DENIED);
        }
    }

    private String currentUserId() {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        if (userId == null) {
            throw exception(GO_VIEW_WORKSPACE_ACCESS_DENIED);
        }
        return String.valueOf(userId);
    }

    private enum AccessLevel {
        READ, WRITE, MANAGE
    }

}
