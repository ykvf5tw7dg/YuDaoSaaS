package cn.iocoder.yudao.module.report.controller.admin.goview.assets;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo.GoViewAssetsRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo.GoViewAssetsSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo.GoViewAssetsImportReqVO;
import cn.iocoder.yudao.module.report.convert.goview.assets.GoViewAssetsConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.assets.GoViewAssetsDO;
import cn.iocoder.yudao.module.report.service.goview.assets.GoViewAssetsService;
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

@Tag(name = "管理后台 - GoView 资源")
@RestController
@RequestMapping("/report/go-view/assets")
@Validated
public class GoViewAssetsController {

    @Resource
    private GoViewAssetsService goViewAssetsService;

    @PostMapping("/create")
    @Operation(summary = "创建资源")
    @PreAuthorize("@ss.hasPermission('report:go-view-assets:create')")
    public CommonResult<Long> createAssets(@Valid @RequestBody GoViewAssetsSaveReqVO reqVO) {
        return success(goViewAssetsService.createAssets(reqVO));
    }

    @PostMapping("/import")
    @Operation(summary = "按来源标识批量、幂等导入资源")
    @PreAuthorize("@ss.hasPermission('report:go-view-assets:create')")
    public CommonResult<Integer> importAssets(@Valid @RequestBody GoViewAssetsImportReqVO reqVO) {
        return success(goViewAssetsService.importAssets(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资源")
    @PreAuthorize("@ss.hasPermission('report:go-view-assets:update')")
    public CommonResult<Boolean> updateAssets(@Valid @RequestBody GoViewAssetsSaveReqVO reqVO) {
        goViewAssetsService.updateAssets(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资源")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-assets:delete')")
    public CommonResult<Boolean> deleteAssets(@RequestParam("id") Long id) {
        goViewAssetsService.deleteAssets(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资源")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-assets:query')")
    public CommonResult<GoViewAssetsRespVO> getAssets(@RequestParam("id") Long id) {
        GoViewAssetsDO assets = goViewAssetsService.getAssets(id);
        return success(GoViewAssetsConvert.INSTANCE.convert(assets));
    }

    @GetMapping("/list")
    @Operation(summary = "获得资源列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-assets:query')")
    public CommonResult<List<GoViewAssetsRespVO>> getAssetsList(
            @RequestParam(value = "workspaceId", required = false) Long workspaceId) {
        return success(GoViewAssetsConvert.INSTANCE.convertList(goViewAssetsService.getAssetsList(workspaceId)));
    }
}
