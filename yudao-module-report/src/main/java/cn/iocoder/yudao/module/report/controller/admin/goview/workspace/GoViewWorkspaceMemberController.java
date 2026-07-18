package cn.iocoder.yudao.module.report.controller.admin.goview.workspace;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceMemberRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceMemberSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceMemberUpdateRoleReqVO;
import cn.iocoder.yudao.module.report.convert.goview.workspace.GoViewWorkspaceMemberConvert;
import cn.iocoder.yudao.module.report.service.goview.workspace.GoViewWorkspaceMemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView 工作空间成员")
@RestController
@RequestMapping("/report/go-view/workspace-member")
@Validated
public class GoViewWorkspaceMemberController {

    @Resource
    private GoViewWorkspaceMemberService goViewWorkspaceMemberService;

    @PostMapping("/add")
    @Operation(summary = "添加成员")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace-member:manage')")
    public CommonResult<Long> addMember(@Valid @RequestBody GoViewWorkspaceMemberSaveReqVO reqVO) {
        return success(goViewWorkspaceMemberService.addMember(reqVO));
    }

    @PutMapping("/update-role")
    @Operation(summary = "修改成员角色")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace-member:manage')")
    public CommonResult<Boolean> updateMemberRole(@Valid @RequestBody GoViewWorkspaceMemberUpdateRoleReqVO reqVO) {
        goViewWorkspaceMemberService.updateMemberRole(reqVO.getId(), reqVO.getRole());
        return success(true);
    }

    @DeleteMapping("/remove")
    @Operation(summary = "移除成员")
    @Parameter(name = "id", description = "成员编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace-member:manage')")
    public CommonResult<Boolean> removeMember(@RequestParam("id") Long id) {
        goViewWorkspaceMemberService.removeMember(id);
        return success(true);
    }

    @DeleteMapping("/leave")
    @Operation(summary = "退出空间")
    @Parameter(name = "workspaceId", description = "工作空间编号", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace-member:leave')")
    public CommonResult<Boolean> leaveWorkspace(@RequestParam("workspaceId") Long workspaceId) {
        goViewWorkspaceMemberService.leaveWorkspace(workspaceId);
        return success(true);
    }

    @GetMapping("/list")
    @Operation(summary = "获得空间成员列表")
    @Parameter(name = "workspaceId", description = "工作空间编号", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace-member:query')")
    public CommonResult<List<GoViewWorkspaceMemberRespVO>> getMemberList(@RequestParam("workspaceId") Long workspaceId) {
        return success(GoViewWorkspaceMemberConvert.INSTANCE.convertList(
                goViewWorkspaceMemberService.getMemberList(workspaceId)));
    }
}
