package cn.iocoder.yudao.module.report.service.goview.project;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.GoViewProjectMemberSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.project.GoViewProjectMemberConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectMemberDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceMemberDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.project.GoViewProjectMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.project.GoViewProjectMemberMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.workspace.GoViewWorkspaceMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.workspace.GoViewWorkspaceMemberMapper;
import cn.iocoder.yudao.module.report.enums.goview.GoViewProjectPermissionEnum;
import cn.iocoder.yudao.module.report.enums.goview.GoViewWorkspaceRoleEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.*;

@Service
@Validated
public class GoViewProjectMemberServiceImpl implements GoViewProjectMemberService {

    @Resource
    private GoViewProjectMemberMapper projectMemberMapper;
    @Resource
    private GoViewProjectMapper projectMapper;
    @Resource
    private GoViewWorkspaceMapper workspaceMapper;
    @Resource
    private GoViewWorkspaceMemberMapper workspaceMemberMapper;

    @Override
    public Long addMember(GoViewProjectMemberSaveReqVO reqVO) {
        checkProjectManageable(reqVO.getProjectId());
        checkPermission(reqVO.getPermission());
        GoViewProjectDO project = getProject(reqVO.getProjectId());
        if (reqVO.getUserId().equals(project.getCreator()) || !isWorkspaceUser(project.getWorkspaceId(), reqVO.getUserId())) {
            throw exception(GO_VIEW_PROJECT_MEMBER_NOT_IN_WORKSPACE);
        }
        GoViewProjectMemberDO existing = selectMember(reqVO.getProjectId(), reqVO.getUserId());
        if (existing != null) {
            throw exception(GO_VIEW_PROJECT_MEMBER_EXISTS);
        }
        GoViewProjectMemberDO member = GoViewProjectMemberConvert.INSTANCE.convert(reqVO);
        projectMemberMapper.insert(member);
        return member.getId();
    }

    @Override
    public void updateMemberPermission(Long id, String permission) {
        checkPermission(permission);
        GoViewProjectMemberDO member = projectMemberMapper.selectById(id);
        if (member == null) {
            throw exception(GO_VIEW_PROJECT_MEMBER_NOT_EXISTS);
        }
        checkProjectManageable(member.getProjectId());
        member.setPermission(permission);
        projectMemberMapper.updateById(member);
    }

    @Override
    public void removeMember(Long id) {
        GoViewProjectMemberDO member = projectMemberMapper.selectById(id);
        if (member == null) {
            throw exception(GO_VIEW_PROJECT_MEMBER_NOT_EXISTS);
        }
        checkProjectManageable(member.getProjectId());
        projectMemberMapper.deletePermanentlyById(id);
    }

    @Override
    public List<GoViewProjectMemberDO> getMemberList(Long projectId) {
        checkProjectReadable(projectId);
        return projectMemberMapper.selectList(new LambdaQueryWrapper<GoViewProjectMemberDO>()
                .eq(GoViewProjectMemberDO::getProjectId, projectId)
                .orderByAsc(GoViewProjectMemberDO::getCreateTime));
    }

    @Override
    public String getProjectOwnerUserId(Long projectId) {
        return getProject(projectId).getCreator();
    }

    @Override
    public String getCurrentPermission(Long projectId) {
        return getCurrentAccess(projectId).permission();
    }

    @Override
    public boolean canManage(Long projectId) {
        return getCurrentAccess(projectId).manageable();
    }

    @Override
    public ProjectAccess getCurrentAccess(Long projectId) {
        return resolveAccess(getProject(projectId), currentUserId());
    }

    @Override
    public void checkProjectReadable(Long projectId) {
        ProjectAccess access = resolveAccess(getProject(projectId), currentUserId());
        if (access.permission() == null) {
            throw exception(GO_VIEW_PROJECT_ACCESS_DENIED);
        }
    }

    @Override
    public void checkProjectWritable(Long projectId) {
        ProjectAccess access = resolveAccess(getProject(projectId), currentUserId());
        if (!access.writable()) {
            throw exception(GO_VIEW_PROJECT_ACCESS_DENIED);
        }
    }

    @Override
    public void checkProjectManageable(Long projectId) {
        ProjectAccess access = resolveAccess(getProject(projectId), currentUserId());
        if (!access.manageable()) {
            throw exception(GO_VIEW_PROJECT_ACCESS_DENIED);
        }
    }

    private ProjectAccess resolveAccess(GoViewProjectDO project, String userId) {
        GoViewWorkspaceDO workspace = workspaceMapper.selectById(project.getWorkspaceId());
        if (workspace == null) {
            throw exception(GO_VIEW_WORKSPACE_NOT_EXISTS);
        }
        if (userId.equals(project.getCreator()) || userId.equals(workspace.getOwner())) {
            return new ProjectAccess("owner", true, true);
        }
        GoViewWorkspaceMemberDO workspaceMember = selectWorkspaceMember(project.getWorkspaceId(), userId);
        if (workspaceMember == null) {
            return ProjectAccess.NONE;
        }
        GoViewWorkspaceRoleEnum role = GoViewWorkspaceRoleEnum.valueOfRole(workspaceMember.getRole());
        if (role == GoViewWorkspaceRoleEnum.ADMIN || role == GoViewWorkspaceRoleEnum.OWNER) {
            return new ProjectAccess("edit", true, true);
        }
        GoViewProjectMemberDO projectMember = selectMember(project.getId(), userId);
        if (projectMember != null) {
            boolean editable = GoViewProjectPermissionEnum.EDIT.getPermission().equals(projectMember.getPermission());
            return new ProjectAccess(projectMember.getPermission(), editable, false);
        }
        if (role == GoViewWorkspaceRoleEnum.EDITOR) {
            return new ProjectAccess("edit", true, false);
        }
        if (role == GoViewWorkspaceRoleEnum.VIEWER) {
            return new ProjectAccess("view", false, false);
        }
        return ProjectAccess.NONE;
    }

    private boolean isWorkspaceUser(Long workspaceId, String userId) {
        GoViewWorkspaceDO workspace = workspaceMapper.selectById(workspaceId);
        return workspace != null && (userId.equals(workspace.getOwner()) || selectWorkspaceMember(workspaceId, userId) != null);
    }

    private GoViewWorkspaceMemberDO selectWorkspaceMember(Long workspaceId, String userId) {
        return workspaceMemberMapper.selectOne(new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                .eq(GoViewWorkspaceMemberDO::getWorkspaceId, workspaceId)
                .eq(GoViewWorkspaceMemberDO::getUserId, userId));
    }

    private GoViewProjectMemberDO selectMember(Long projectId, String userId) {
        return projectMemberMapper.selectOne(new LambdaQueryWrapper<GoViewProjectMemberDO>()
                .eq(GoViewProjectMemberDO::getProjectId, projectId)
                .eq(GoViewProjectMemberDO::getUserId, userId));
    }

    private GoViewProjectDO getProject(Long projectId) {
        GoViewProjectDO project = projectMapper.selectById(projectId);
        if (project == null) {
            throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        }
        return project;
    }

    private void checkPermission(String permission) {
        if (GoViewProjectPermissionEnum.valueOfPermission(permission) == null) {
            throw exception(GO_VIEW_PROJECT_PERMISSION_INVALID);
        }
    }

    private String currentUserId() {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        if (userId == null) {
            throw exception(GO_VIEW_PROJECT_ACCESS_DENIED);
        }
        return String.valueOf(userId);
    }

}
