package cn.iocoder.yudao.module.report.service.goview.workspace;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceMemberSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.workspace.GoViewWorkspaceMemberConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceMemberDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.workspace.GoViewWorkspaceMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.workspace.GoViewWorkspaceMemberMapper;
import cn.iocoder.yudao.module.report.enums.goview.GoViewWorkspaceRoleEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.*;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 工作空间成员 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class GoViewWorkspaceMemberServiceImpl implements GoViewWorkspaceMemberService {

    @Resource
    private GoViewWorkspaceMemberMapper goViewWorkspaceMemberMapper;

    @Resource
    private GoViewWorkspaceMapper goViewWorkspaceMapper;
    @Resource
    private GoViewWorkspaceAccessService workspaceAccessService;

    @Override
    public Long addMember(GoViewWorkspaceMemberSaveReqVO reqVO) {
        workspaceAccessService.checkManageable(reqVO.getWorkspaceId());
        checkAssignableRole(reqVO.getRole());
        // 校验是否已存在
        GoViewWorkspaceMemberDO existing = goViewWorkspaceMemberMapper.selectOne(
                new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                        .eq(GoViewWorkspaceMemberDO::getWorkspaceId, reqVO.getWorkspaceId())
                        .eq(GoViewWorkspaceMemberDO::getUserId, reqVO.getUserId()));
        if (existing != null) {
            throw exception(GO_VIEW_WORKSPACE_MEMBER_EXISTS);
        }
        GoViewWorkspaceMemberDO member = GoViewWorkspaceMemberConvert.INSTANCE.convert(reqVO);
        goViewWorkspaceMemberMapper.insert(member);
        return member.getId();
    }

    @Override
    public void updateMemberRole(Long id, String role) {
        GoViewWorkspaceMemberDO member = goViewWorkspaceMemberMapper.selectById(id);
        if (member == null) {
            throw exception(GO_VIEW_WORKSPACE_MEMBER_NOT_EXISTS);
        }
        workspaceAccessService.checkManageable(member.getWorkspaceId());
        checkAssignableRole(role);
        member.setRole(role);
        goViewWorkspaceMemberMapper.updateById(member);
    }

    @Override
    public void removeMember(Long id) {
        GoViewWorkspaceMemberDO member = goViewWorkspaceMemberMapper.selectById(id);
        if (member == null) {
            throw exception(GO_VIEW_WORKSPACE_MEMBER_NOT_EXISTS);
        }
        workspaceAccessService.checkManageable(member.getWorkspaceId());
        goViewWorkspaceMemberMapper.deleteByIdPhysically(id);
    }

    @Override
    public void leaveWorkspace(Long workspaceId) {
        String currentUserId = String.valueOf(SecurityFrameworkUtils.getLoginUserId());
        GoViewWorkspaceDO workspace = goViewWorkspaceMapper.selectById(workspaceId);
        if (workspace != null && currentUserId.equals(workspace.getOwner())) {
            throw exception(GO_VIEW_WORKSPACE_ACCESS_DENIED);
        }
        GoViewWorkspaceMemberDO member = goViewWorkspaceMemberMapper.selectOne(
                new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                        .eq(GoViewWorkspaceMemberDO::getWorkspaceId, workspaceId)
                        .eq(GoViewWorkspaceMemberDO::getUserId, currentUserId));
        if (member == null) {
            throw exception(GO_VIEW_WORKSPACE_MEMBER_NOT_EXISTS);
        }
        goViewWorkspaceMemberMapper.deleteByIdPhysically(member.getId());
    }

    @Override
    public List<GoViewWorkspaceMemberDO> getMemberList(Long workspaceId) {
        workspaceAccessService.checkReadable(workspaceId);
        return goViewWorkspaceMemberMapper.selectList(
                new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                        .eq(GoViewWorkspaceMemberDO::getWorkspaceId, workspaceId));
    }

    private void checkAssignableRole(String role) {
        GoViewWorkspaceRoleEnum roleEnum = GoViewWorkspaceRoleEnum.valueOfRole(role);
        if (roleEnum == null || roleEnum == GoViewWorkspaceRoleEnum.OWNER) {
            throw exception(GO_VIEW_WORKSPACE_ACCESS_DENIED);
        }
    }
}
