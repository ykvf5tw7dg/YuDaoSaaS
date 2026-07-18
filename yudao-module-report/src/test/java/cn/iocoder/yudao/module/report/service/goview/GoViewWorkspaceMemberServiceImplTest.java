package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.member.GoViewWorkspaceMemberSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewWorkspaceMemberDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewWorkspaceMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewWorkspaceMemberMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Import(GoViewWorkspaceMemberServiceImpl.class)
class GoViewWorkspaceMemberServiceImplTest extends BaseDbUnitTest {

    @Resource
    private GoViewWorkspaceMemberServiceImpl workspaceMemberService;
    @Resource
    private GoViewWorkspaceMemberMapper workspaceMemberMapper;

    @MockitoBean
    private GoViewWorkspaceMapper workspaceMapper;
    @MockitoBean
    private GoViewWorkspaceAccessService workspaceAccessService;

    @Test
    void removedMemberCanJoinSameWorkspaceAgain() {
        GoViewWorkspaceMemberDO oldMember = GoViewWorkspaceMemberDO.builder()
                .workspaceId(8L)
                .userId("2")
                .role("viewer")
                .build();
        workspaceMemberMapper.insert(oldMember);

        workspaceMemberService.removeMember(oldMember.getId());

        GoViewWorkspaceMemberSaveReqVO reqVO = new GoViewWorkspaceMemberSaveReqVO();
        reqVO.setWorkspaceId(8L);
        reqVO.setUserId("2");
        reqVO.setRole("viewer");
        Long newMemberId = assertDoesNotThrow(() -> workspaceMemberService.addMember(reqVO));
        assertNotNull(newMemberId);
    }

}
