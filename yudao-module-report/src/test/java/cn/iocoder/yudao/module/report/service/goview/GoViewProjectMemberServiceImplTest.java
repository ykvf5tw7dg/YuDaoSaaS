package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.projectmember.GoViewProjectMemberSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewProjectDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewWorkspaceDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewWorkspaceMemberDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewProjectMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewWorkspaceMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewWorkspaceMemberMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collections;

import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_PROJECT_ACCESS_DENIED;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_PROJECT_MEMBER_NOT_IN_WORKSPACE;
import static org.junit.jupiter.api.Assertions.*;

@Import(GoViewProjectMemberServiceImpl.class)
class GoViewProjectMemberServiceImplTest extends BaseDbUnitTest {

    @Resource
    private GoViewProjectMemberServiceImpl projectMemberService;
    @Resource
    private GoViewWorkspaceMapper workspaceMapper;
    @Resource
    private GoViewWorkspaceMemberMapper workspaceMemberMapper;
    @Resource
    private GoViewProjectMapper projectMapper;

    private Long workspaceId;
    private Long projectId;

    @BeforeEach
    void setUp() {
        setLoginUser(1L);
        GoViewWorkspaceDO workspace = GoViewWorkspaceDO.builder()
                .name("共享空间")
                .type(2)
                .owner("1")
                .sort(0)
                .build();
        workspaceMapper.insert(workspace);
        workspaceId = workspace.getId();

        GoViewProjectDO project = new GoViewProjectDO();
        project.setName("协作大屏");
        project.setStatus(1);
        project.setWorkspaceId(workspaceId);
        project.setFolderId(0L);
        project.setCreator("1");
        projectMapper.insert(project);
        projectId = project.getId();

        workspaceMemberMapper.insert(GoViewWorkspaceMemberDO.builder()
                .workspaceId(workspaceId)
                .userId("2")
                .role("viewer")
                .build());
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void ownerCanAddAndUpdateProjectCollaborator() {
        Long memberId = projectMemberService.addMember(saveReq("2", "edit"));

        assertNotNull(memberId);
        assertEquals("2", projectMemberService.getMemberList(projectId).get(0).getUserId());
        projectMemberService.updateMemberPermission(memberId, "view");
        assertEquals("view", projectMemberService.getMemberList(projectId).get(0).getPermission());
    }

    @Test
    void projectPermissionOverridesWorkspaceViewer() {
        projectMemberService.addMember(saveReq("2", "edit"));
        setLoginUser(2L);

        assertDoesNotThrow(() -> projectMemberService.checkProjectWritable(projectId));
        assertEquals("edit", projectMemberService.getCurrentPermission(projectId));
        assertFalse(projectMemberService.canManage(projectId));
    }

    @Test
    void workspaceViewerCannotEditWithoutProjectPermission() {
        setLoginUser(2L);

        assertDoesNotThrow(() -> projectMemberService.checkProjectReadable(projectId));
        assertServiceException(() -> projectMemberService.checkProjectWritable(projectId),
                GO_VIEW_PROJECT_ACCESS_DENIED);
    }

    @Test
    void cannotAddUserOutsideWorkspace() {
        assertServiceException(() -> projectMemberService.addMember(saveReq("3", "view")),
                GO_VIEW_PROJECT_MEMBER_NOT_IN_WORKSPACE);
    }

    private GoViewProjectMemberSaveReqVO saveReq(String userId, String permission) {
        GoViewProjectMemberSaveReqVO reqVO = new GoViewProjectMemberSaveReqVO();
        reqVO.setProjectId(projectId);
        reqVO.setUserId(userId);
        reqVO.setPermission(permission);
        return reqVO;
    }

    private void setLoginUser(Long userId) {
        LoginUser loginUser = new LoginUser();
        loginUser.setId(userId);
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                loginUser, null, Collections.emptyList());
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }
}
