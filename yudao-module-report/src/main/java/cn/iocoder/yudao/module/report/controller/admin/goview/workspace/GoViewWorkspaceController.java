package cn.iocoder.yudao.module.report.controller.admin.goview.workspace;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceTransferReqVO;
import cn.iocoder.yudao.module.report.convert.goview.workspace.GoViewWorkspaceConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceDO;
import cn.iocoder.yudao.module.report.service.goview.workspace.GoViewWorkspaceService;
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

@Tag(name = "管理后台 - GoView 工作空间")
@RestController
@RequestMapping("/report/go-view/workspace")
@Validated
public class GoViewWorkspaceController {

    @Resource
    private GoViewWorkspaceService goViewWorkspaceService;

    @PostMapping("/create")
    @Operation(summary = "创建空间")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace:create')")
    public CommonResult<Long> createWorkspace(@Valid @RequestBody GoViewWorkspaceSaveReqVO reqVO) {
        return success(goViewWorkspaceService.createWorkspace(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新空间")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace:update')")
    public CommonResult<Boolean> updateWorkspace(@Valid @RequestBody GoViewWorkspaceSaveReqVO reqVO) {
        goViewWorkspaceService.updateWorkspace(reqVO);
        return success(true);
    }

    @PutMapping("/transfer")
    @Operation(summary = "转让空间")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace:update')")
    public CommonResult<Boolean> transferWorkspace(@Valid @RequestBody GoViewWorkspaceTransferReqVO reqVO) {
        goViewWorkspaceService.transferWorkspace(reqVO.getId(), reqVO.getTargetUserId());
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除空间")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace:delete')")
    public CommonResult<Boolean> deleteWorkspace(@RequestParam("id") Long id) {
        goViewWorkspaceService.deleteWorkspace(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得空间")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace:query')")
    public CommonResult<GoViewWorkspaceRespVO> getWorkspace(@RequestParam("id") Long id) {
        GoViewWorkspaceDO workspace = goViewWorkspaceService.getWorkspace(id);
        return success(GoViewWorkspaceConvert.INSTANCE.convert(workspace));
    }

    @GetMapping("/list")
    @Operation(summary = "获得空间列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-workspace:query')")
    public CommonResult<List<GoViewWorkspaceRespVO>> getWorkspaceList() {
        return success(GoViewWorkspaceConvert.INSTANCE.convertList(goViewWorkspaceService.getWorkspaceList()));
    }
}
