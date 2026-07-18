package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.member.GoViewWorkspaceMemberSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewWorkspaceMemberConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewWorkspaceMemberDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewWorkspaceMemberMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.*;

/**
 * GoView 工作空间成员 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class GoViewWorkspaceMemberServiceImpl implements GoViewWorkspaceMemberService {

    @Resource
    private GoViewWorkspaceMemberMapper goViewWorkspaceMemberMapper;

    @Override
    public Long addMember(GoViewWorkspaceMemberSaveReqVO reqVO) {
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
        member.setRole(role);
        goViewWorkspaceMemberMapper.updateById(member);
    }

    @Override
    public void removeMember(Long id) {
        if (goViewWorkspaceMemberMapper.selectById(id) == null) {
            throw exception(GO_VIEW_WORKSPACE_MEMBER_NOT_EXISTS);
        }
        goViewWorkspaceMemberMapper.deleteById(id);
    }

    @Override
    public void leaveWorkspace(Long workspaceId) {
        String currentUserId = String.valueOf(SecurityFrameworkUtils.getLoginUserId());
        GoViewWorkspaceMemberDO member = goViewWorkspaceMemberMapper.selectOne(
                new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                        .eq(GoViewWorkspaceMemberDO::getWorkspaceId, workspaceId)
                        .eq(GoViewWorkspaceMemberDO::getUserId, currentUserId));
        if (member == null) {
            throw exception(GO_VIEW_WORKSPACE_MEMBER_NOT_EXISTS);
        }
        goViewWorkspaceMemberMapper.deleteById(member.getId());
    }

    @Override
    public List<GoViewWorkspaceMemberDO> getMemberList(Long workspaceId) {
        return goViewWorkspaceMemberMapper.selectList(
                new LambdaQueryWrapper<GoViewWorkspaceMemberDO>()
                        .eq(GoViewWorkspaceMemberDO::getWorkspaceId, workspaceId));
    }
}
