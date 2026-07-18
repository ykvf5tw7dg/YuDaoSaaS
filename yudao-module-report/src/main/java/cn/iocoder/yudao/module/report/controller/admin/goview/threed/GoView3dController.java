package cn.iocoder.yudao.module.report.controller.admin.goview.threed;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.threed.GoView3dConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dDO;
import cn.iocoder.yudao.module.report.service.goview.threed.GoView3dService;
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

@Tag(name = "管理后台 - GoView 3D大屏")
@RestController
@RequestMapping("/report/go-view/3d")
@Validated
public class GoView3dController {

    @Resource
    private GoView3dService goView3dService;

    @PostMapping("/create")
    @Operation(summary = "创建3D大屏")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d:create')")
    public CommonResult<Long> create3d(@Valid @RequestBody GoView3dSaveReqVO reqVO) {
        return success(goView3dService.create3d(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新3D大屏")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d:update')")
    public CommonResult<Boolean> update3d(@Valid @RequestBody GoView3dSaveReqVO reqVO) {
        goView3dService.update3d(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除3D大屏")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d:delete')")
    public CommonResult<Boolean> delete3d(@RequestParam("id") Long id) {
        goView3dService.delete3d(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得3D大屏")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d:query')")
    public CommonResult<GoView3dRespVO> get3d(@RequestParam("id") Long id) {
        GoView3dDO visual3d = goView3dService.get3d(id);
        return success(GoView3dConvert.INSTANCE.convert(visual3d));
    }

    @GetMapping("/list")
    @Operation(summary = "获得3D大屏列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d:query')")
    public CommonResult<List<GoView3dRespVO>> get3dList(
            @RequestParam(value = "workspaceId", required = false) Long workspaceId) {
        return success(GoView3dConvert.INSTANCE.convertList(goView3dService.get3dList(workspaceId)));
    }
}
