package cn.iocoder.yudao.module.report.controller.admin.goview.threed;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dVersionRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dVersionSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.threed.GoView3dVersionConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dVersionDO;
import cn.iocoder.yudao.module.report.service.goview.threed.GoView3dVersionService;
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

@Tag(name = "管理后台 - GoView 3D版本")
@RestController
@RequestMapping("/report/go-view/3d-version")
@Validated
public class GoView3dVersionController {

    @Resource
    private GoView3dVersionService goView3dVersionService;

    @PostMapping("/create")
    @Operation(summary = "创建3D版本")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-version:create')")
    public CommonResult<Long> create3dVersion(@Valid @RequestBody GoView3dVersionSaveReqVO reqVO) {
        return success(goView3dVersionService.create3dVersion(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新3D版本")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-version:update')")
    public CommonResult<Boolean> update3dVersion(@Valid @RequestBody GoView3dVersionSaveReqVO reqVO) {
        goView3dVersionService.update3dVersion(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除3D版本")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-version:delete')")
    public CommonResult<Boolean> delete3dVersion(@RequestParam("id") Long id) {
        goView3dVersionService.delete3dVersion(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得3D版本")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-version:query')")
    public CommonResult<GoView3dVersionRespVO> get3dVersion(@RequestParam("id") Long id) {
        GoView3dVersionDO version = goView3dVersionService.get3dVersion(id);
        return success(GoView3dVersionConvert.INSTANCE.convert(version));
    }

    @GetMapping("/list")
    @Operation(summary = "获得3D版本列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-version:query')")
    public CommonResult<List<GoView3dVersionRespVO>> get3dVersionList() {
        return success(GoView3dVersionConvert.INSTANCE.convertList(goView3dVersionService.get3dVersionList()));
    }

    @GetMapping("/list-by-3d-id")
    @Operation(summary = "根据 3D大屏编号获得版本列表")
    @Parameter(name = "visual3dId", description = "3D大屏编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-version:query')")
    public CommonResult<List<GoView3dVersionRespVO>> get3dVersionListBy3dId(@RequestParam("visual3dId") Long visual3dId) {
        return success(GoView3dVersionConvert.INSTANCE.convertList(goView3dVersionService.get3dVersionListBy3dId(visual3dId)));
    }
    @PostMapping("/restore")
    @Operation(summary = "回滚3D场景版本")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-version:update')")
    public CommonResult<Boolean> restore(@RequestBody java.util.Map<String, Long> body) {
        goView3dVersionService.restore3dVersion(body.get("id")); return success(true);
    }
}
