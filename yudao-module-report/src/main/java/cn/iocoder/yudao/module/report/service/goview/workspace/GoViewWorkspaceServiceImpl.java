package cn.iocoder.yudao.module.report.service.goview.workspace;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.workspace.GoViewWorkspaceConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceMemberDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.workspace.GoViewWorkspaceMemberMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.workspace.GoViewWorkspaceMapper;
import cn.iocoder.yudao.module.report.enums.goview.GoViewWorkspaceTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_WORKSPACE_ACCESS_DENIED;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_WORKSPACE_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 工作空间 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class GoViewWorkspaceServiceImpl implements GoViewWorkspaceService {

    @Resource
    private GoViewWorkspaceMapper goViewWorkspaceMapper;

    @Resource
    private GoViewWorkspaceMemberMapper goViewWorkspaceMemberMapper;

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
    public void transferWorkspace(Long id, Long targetUserId) {
        GoViewWorkspaceDO workspace = goViewWorkspaceMapper.selectById(id);
        if (workspace == null) {
            throw exception(GO_VIEW_WORKSPACE_NOT_EXISTS);
        }
        String currentUserId = String.valueOf(SecurityFrameworkUtils.getLoginUserId());
        if (!currentUserId.equals(workspace.getOwner())) {
            throw exception(GO_VIEW_WORKSPACE_ACCESS_DENIED);
        }
        String nextOwner = String.valueOf(targetUserId);
        String previousOwner = workspace.getOwner();
        workspace.setOwner(nextOwner);
        goViewWorkspaceMapper.updateById(workspace);

        ensureWorkspaceMember(id, nextOwner, "admin");
        if (!nextOwner.equals(previousOwner)) {
            ensureWorkspaceMember(id, previousOwner, "admin");
        }
    }

    @Override
    public GoViewWorkspaceDO getWorkspace(Long id) {
        return goViewWorkspaceMapper.selectById(id);
    }

    @Override
    public List<GoViewWorkspaceDO> getWorkspaceList() {
        String currentUserId = String.valueOf(SecurityFrameworkUtils.getLoginUserId());
        List<GoViewWorkspaceDO> ownedWorkspaces = goViewWorkspaceMapper.selectList(
                new LambdaQueryWrapper<GoViewWorkspaceDO>()
                        .eq(GoViewWorkspaceDO::getOwner, currentUserId)
                        .orderByAsc(GoViewWorkspaceDO::getSort)
                        .orderByDesc(GoViewWorkspaceDO::getUpdateTime));
        List<Long> joinedWorkspaceIds = goViewWorkspaceMemberMapper.selectList(
                        new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                                .eq(GoViewWorkspaceMemberDO::getUserId, currentUserId))
                .stream()
                .map(GoViewWorkspaceMemberDO::getWorkspaceId)
                .distinct()
                .collect(Collectors.toList());
        if (joinedWorkspaceIds.isEmpty()) {
            return ownedWorkspaces;
        }
        List<GoViewWorkspaceDO> joinedWorkspaces = goViewWorkspaceMapper.selectList(
                new LambdaQueryWrapper<GoViewWorkspaceDO>()
                        .in(GoViewWorkspaceDO::getId, joinedWorkspaceIds)
                        .orderByAsc(GoViewWorkspaceDO::getSort)
                        .orderByDesc(GoViewWorkspaceDO::getUpdateTime));
        Map<Long, GoViewWorkspaceDO> merged = new LinkedHashMap<>();
        ownedWorkspaces.forEach(workspace -> merged.put(workspace.getId(), workspace));
        joinedWorkspaces.forEach(workspace -> merged.put(workspace.getId(), workspace));
        return List.copyOf(merged.values());
    }

    @Override
    public Long getOrCreatePersonalWorkspaceId(Long userId) {
        String owner = String.valueOf(userId);
        GoViewWorkspaceDO workspace = goViewWorkspaceMapper.selectPersonalByOwner(
                owner, GoViewWorkspaceTypeEnum.PERSONAL.getType());
        if (workspace != null) {
            return workspace.getId();
        }

        workspace = new GoViewWorkspaceDO();
        workspace.setName("我的空间");
        workspace.setDescription("个人大屏项目空间");
        workspace.setType(GoViewWorkspaceTypeEnum.PERSONAL.getType());
        workspace.setOwner(owner);
        workspace.setSort(0);
        goViewWorkspaceMapper.insert(workspace);
        return workspace.getId();
    }

    private void validateWorkspaceExists(Long id) {
        if (goViewWorkspaceMapper.selectById(id) == null) {
            throw exception(GO_VIEW_WORKSPACE_NOT_EXISTS);
        }
    }

    private void ensureWorkspaceMember(Long workspaceId, String userId, String role) {
        GoViewWorkspaceMemberDO existing = goViewWorkspaceMemberMapper.selectOne(
                new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                        .eq(GoViewWorkspaceMemberDO::getWorkspaceId, workspaceId)
                        .eq(GoViewWorkspaceMemberDO::getUserId, userId));
        if (existing != null) {
            existing.setRole(role);
            goViewWorkspaceMemberMapper.updateById(existing);
            return;
        }
        GoViewWorkspaceMemberDO member = new GoViewWorkspaceMemberDO();
        member.setWorkspaceId(workspaceId);
        member.setUserId(userId);
        member.setRole(role);
        goViewWorkspaceMemberMapper.insert(member);
    }
}
