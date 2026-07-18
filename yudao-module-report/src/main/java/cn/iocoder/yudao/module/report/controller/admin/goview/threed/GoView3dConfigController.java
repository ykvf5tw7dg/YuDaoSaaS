package cn.iocoder.yudao.module.report.controller.admin.goview.threed;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dConfigRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dConfigSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.threed.GoView3dConfigConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dConfigDO;
import cn.iocoder.yudao.module.report.service.goview.threed.GoView3dConfigService;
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

@Tag(name = "管理后台 - GoView 3D配置")
@RestController
@RequestMapping("/report/go-view/3d-config")
@Validated
public class GoView3dConfigController {

    @Resource
    private GoView3dConfigService goView3dConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建3D配置")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-config:create')")
    public CommonResult<Long> create3dConfig(@Valid @RequestBody GoView3dConfigSaveReqVO reqVO) {
        return success(goView3dConfigService.create3dConfig(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新3D配置")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-config:update')")
    public CommonResult<Boolean> update3dConfig(@Valid @RequestBody GoView3dConfigSaveReqVO reqVO) {
        goView3dConfigService.update3dConfig(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除3D配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-config:delete')")
    public CommonResult<Boolean> delete3dConfig(@RequestParam("id") Long id) {
        goView3dConfigService.delete3dConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得3D配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-config:query')")
    public CommonResult<GoView3dConfigRespVO> get3dConfig(@RequestParam("id") Long id) {
        GoView3dConfigDO config = goView3dConfigService.get3dConfig(id);
        return success(GoView3dConfigConvert.INSTANCE.convert(config));
    }

    @GetMapping("/list")
    @Operation(summary = "获得3D配置列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-config:query')")
    public CommonResult<List<GoView3dConfigRespVO>> get3dConfigList() {
        return success(GoView3dConfigConvert.INSTANCE.convertList(goView3dConfigService.get3dConfigList()));
    }

    @GetMapping("/list-by-3d-id")
    @Operation(summary = "根据 3D大屏编号获得配置列表")
    @Parameter(name = "visual3dId", description = "3D大屏编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-3d-config:query')")
    public CommonResult<List<GoView3dConfigRespVO>> get3dConfigListBy3dId(@RequestParam("visual3dId") Long visual3dId) {
        return success(GoView3dConfigConvert.INSTANCE.convertList(goView3dConfigService.get3dConfigListBy3dId(visual3dId)));
    }
}
