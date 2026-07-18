package cn.iocoder.yudao.module.report.controller.admin.goview.project;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.*;
import cn.iocoder.yudao.module.report.convert.goview.project.GoViewProjectConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import cn.iocoder.yudao.module.report.service.goview.project.GoViewProjectService;
import cn.iocoder.yudao.module.report.service.goview.project.GoViewProjectMemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - GoView 项目")
@RestController
@RequestMapping("/report/go-view/project")
@Validated
public class GoViewProjectController {

    @Resource
    private GoViewProjectService goViewProjectService;
    @Resource
    private GoViewProjectMemberService goViewProjectMemberService;

    @PostMapping("/create")
    @Operation(summary = "创建项目")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:create')")
    public CommonResult<Long> createProject(@Valid @RequestBody GoViewProjectCreateReqVO createReqVO) {
        return success(goViewProjectService.createProject(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新项目")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:update')")
    public CommonResult<Boolean> updateProject(@Valid @RequestBody GoViewProjectUpdateReqVO updateReqVO) {
        goViewProjectService.updateProject(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除 GoView 项目")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:delete')")
    public CommonResult<Boolean> deleteProject(@RequestParam("id") Long id) {
        goViewProjectService.deleteProject(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:query')")
    public CommonResult<GoViewProjectRespVO> getProject(@RequestParam("id") Long id) {
        goViewProjectMemberService.checkProjectReadable(id);
        GoViewProjectDO project = goViewProjectService.getProject(id);
        return success(fillPermission(GoViewProjectConvert.INSTANCE.convert(project)));
    }

    @GetMapping("/my-page")
    @Operation(summary = "获得我的项目分页")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:query')")
    public CommonResult<PageResult<GoViewProjectRespVO>> getMyProjectPage(@Valid PageParam pageVO) {
        PageResult<GoViewProjectDO> pageResult = goViewProjectService.getMyProjectPage(pageVO, getLoginUserId());
        return success(fillPermissions(GoViewProjectConvert.INSTANCE.convertPage(pageResult)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目分页（按空间/文件夹）")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:query')")
    public CommonResult<PageResult<GoViewProjectRespVO>> getProjectPage(
            @RequestParam(value = "workspaceId", required = false) Long workspaceId,
            @RequestParam(value = "folderId", required = false) Long folderId,
            @RequestParam(value = "keyword", required = false) String keyword,
            @Valid PageParam pageVO) {
        PageResult<GoViewProjectDO> pageResult = goViewProjectService.getProjectPage(
                workspaceId, folderId, keyword, pageVO);
        return success(fillPermissions(GoViewProjectConvert.INSTANCE.convertPage(pageResult)));
    }

    @PostMapping("/copy")
    @Operation(summary = "复制项目")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:copy')")
    public CommonResult<Long> copyProject(@Valid @RequestBody GoViewProjectCopyReqVO reqVO) {
        return success(goViewProjectService.copyProject(reqVO));
    }

    @PutMapping("/move")
    @Operation(summary = "移动项目")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:move')")
    public CommonResult<Boolean> moveProject(@Valid @RequestBody GoViewProjectMoveReqVO reqVO) {
        goViewProjectService.moveProject(reqVO);
        return success(true);
    }

    @PutMapping("/rename")
    @Operation(summary = "重命名项目")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:update')")
    public CommonResult<Boolean> renameProject(@Valid @RequestBody GoViewProjectRenameReqVO reqVO) {
        goViewProjectService.renameProject(reqVO);
        return success(true);
    }

    @PutMapping("/publish")
    @Operation(summary = "发布项目")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:publish')")
    public CommonResult<GoViewProjectPublishRespVO> publishProject(@Valid @RequestBody GoViewProjectPublishReqVO reqVO) {
        return success(goViewProjectService.publishProject(reqVO));
    }

    @PutMapping("/unpublish")
    @Operation(summary = "取消发布")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:publish')")
    public CommonResult<Boolean> unpublishProject(@RequestParam("id") Long id) {
        goViewProjectService.unpublishProject(id);
        return success(true);
    }

    @PostMapping("/convert-template")
    @Operation(summary = "转成模板")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:update')")
    public CommonResult<Long> convertToTemplate(@Valid @RequestBody GoViewProjectConvertTemplateReqVO reqVO) {
        return success(goViewProjectService.convertToTemplate(reqVO));
    }

    @PutMapping("/update-preview-image")
    @Operation(summary = "更新预览图")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:update')")
    public CommonResult<Boolean> updatePreviewImage(@RequestParam("id") Long id,
                                                     @RequestParam("picUrl") String picUrl) {
        goViewProjectService.updatePreviewImage(id, picUrl);
        return success(true);
    }

    private PageResult<GoViewProjectRespVO> fillPermissions(PageResult<GoViewProjectRespVO> page) {
        page.getList().forEach(this::fillPermission);
        return page;
    }

    private GoViewProjectRespVO fillPermission(GoViewProjectRespVO project) {
        GoViewProjectMemberService.ProjectAccess access = goViewProjectMemberService.getCurrentAccess(project.getId());
        project.setPermission(access.permission());
        project.setCanManage(access.manageable());
        return project;
    }
}
