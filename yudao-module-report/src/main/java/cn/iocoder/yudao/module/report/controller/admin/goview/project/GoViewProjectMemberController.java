package cn.iocoder.yudao.module.report.controller.admin.goview.project;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.GoViewProjectMemberRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.GoViewProjectMemberSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.GoViewProjectMemberUpdateReqVO;
import cn.iocoder.yudao.module.report.convert.goview.project.GoViewProjectMemberConvert;
import cn.iocoder.yudao.module.report.service.goview.project.GoViewProjectMemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView 项目协作")
@RestController
@RequestMapping("/report/go-view/project-member")
@Validated
public class GoViewProjectMemberController {

    @Resource
    private GoViewProjectMemberService projectMemberService;

    @PostMapping("/add")
    @Operation(summary = "添加项目协作者")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:update')")
    public CommonResult<Long> addMember(@Valid @RequestBody GoViewProjectMemberSaveReqVO reqVO) {
        return success(projectMemberService.addMember(reqVO));
    }

    @PutMapping("/update-permission")
    @Operation(summary = "修改项目协作权限")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:update')")
    public CommonResult<Boolean> updatePermission(@Valid @RequestBody GoViewProjectMemberUpdateReqVO reqVO) {
        projectMemberService.updateMemberPermission(reqVO.getId(), reqVO.getPermission());
        return success(true);
    }

    @DeleteMapping("/remove")
    @Operation(summary = "移除项目协作者")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:update')")
    public CommonResult<Boolean> removeMember(@RequestParam("id") Long id) {
        projectMemberService.removeMember(id);
        return success(true);
    }

    @GetMapping("/list")
    @Operation(summary = "获得项目协作者列表")
    @Parameter(name = "projectId", description = "项目编号", required = true)
    @PreAuthorize("@ss.hasPermission('report:go-view-project:query')")
    public CommonResult<List<GoViewProjectMemberRespVO>> getMemberList(@RequestParam("projectId") Long projectId) {
        List<GoViewProjectMemberRespVO> result = new ArrayList<>();
        GoViewProjectMemberRespVO owner = new GoViewProjectMemberRespVO();
        owner.setProjectId(projectId);
        owner.setUserId(projectMemberService.getProjectOwnerUserId(projectId));
        owner.setPermission("owner");
        owner.setOwner(true);
        result.add(owner);
        List<GoViewProjectMemberRespVO> members = GoViewProjectMemberConvert.INSTANCE.convertList(
                projectMemberService.getMemberList(projectId));
        members.forEach(member -> member.setOwner(false));
        result.addAll(members);
        return success(result);
    }
}
