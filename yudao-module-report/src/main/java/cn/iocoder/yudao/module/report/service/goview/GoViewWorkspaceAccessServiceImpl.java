package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewWorkspaceDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewWorkspaceMemberDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewWorkspaceMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewWorkspaceMemberMapper;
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
        resolveAccess(workspaceId, false);
    }

    @Override
    public void checkWritable(Long workspaceId) {
        resolveAccess(workspaceId, true);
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

    private void resolveAccess(Long workspaceId, boolean writable) {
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
        if (role == null || writable && role == GoViewWorkspaceRoleEnum.VIEWER) {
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

}
