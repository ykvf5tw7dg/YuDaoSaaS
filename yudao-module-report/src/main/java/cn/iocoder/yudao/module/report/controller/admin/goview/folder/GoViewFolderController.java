package cn.iocoder.yudao.module.report.controller.admin.goview.folder;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderCreateReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderMoveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderRenameReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderRespVO;
import cn.iocoder.yudao.module.report.convert.goview.folder.GoViewFolderConvert;
import cn.iocoder.yudao.module.report.service.goview.folder.GoViewFolderService;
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

@Tag(name = "管理后台 - GoView 文件夹")
@RestController
@RequestMapping("/report/go-view/folder")
@Validated
public class GoViewFolderController {

    @Resource
    private GoViewFolderService goViewFolderService;

    @PostMapping("/create")
    @Operation(summary = "创建文件夹")
    @PreAuthorize("@ss.hasPermission('report:go-view-folder:create')")
    public CommonResult<Long> createFolder(@Valid @RequestBody GoViewFolderCreateReqVO reqVO) {
        return success(goViewFolderService.createFolder(reqVO));
    }

    @PutMapping("/rename")
    @Operation(summary = "重命名文件夹")
    @PreAuthorize("@ss.hasPermission('report:go-view-folder:update')")
    public CommonResult<Boolean> renameFolder(@Valid @RequestBody GoViewFolderRenameReqVO reqVO) {
        goViewFolderService.renameFolder(reqVO);
        return success(true);
    }

    @PutMapping("/move")
    @Operation(summary = "移动文件夹")
    @PreAuthorize("@ss.hasPermission('report:go-view-folder:update')")
    public CommonResult<Boolean> moveFolder(@Valid @RequestBody GoViewFolderMoveReqVO reqVO) {
        goViewFolderService.moveFolder(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除文件夹")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-folder:delete')")
    public CommonResult<Boolean> deleteFolder(
            @RequestParam("id") Long id,
            @RequestParam(name = "cascade", defaultValue = "false") boolean cascade) {
        goViewFolderService.deleteFolder(id, cascade);
        return success(true);
    }

    @GetMapping("/list")
    @Operation(summary = "获得文件夹列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-folder:query')")
    public CommonResult<List<GoViewFolderRespVO>> getFolderList(
            @RequestParam("workspaceId") Long workspaceId,
            @RequestParam(name = "parentId", defaultValue = "0") Long parentId) {
        return success(GoViewFolderConvert.INSTANCE.convertList(
                goViewFolderService.getFolderList(workspaceId, parentId)));
    }
}
