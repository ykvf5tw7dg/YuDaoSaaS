package cn.iocoder.yudao.module.report.controller.admin.goview.version;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.version.vo.GoViewVersionRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.version.vo.GoViewVersionSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.version.GoViewVersionConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.version.GoViewVersionDO;
import cn.iocoder.yudao.module.report.service.goview.version.GoViewVersionService;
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

@Tag(name = "管理后台 - GoView 版本历史")
@RestController
@RequestMapping("/report/go-view/version")
@Validated
public class GoViewVersionController {

    @Resource
    private GoViewVersionService goViewVersionService;

    @PostMapping("/create")
    @Operation(summary = "创建版本快照")
    @PreAuthorize("@ss.hasPermission('report:go-view-version:create')")
    public CommonResult<Long> createVersion(@Valid @RequestBody GoViewVersionSaveReqVO reqVO) {
        return success(goViewVersionService.createVersion(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新版本")
    @PreAuthorize("@ss.hasPermission('report:go-view-version:update')")
    public CommonResult<Boolean> updateVersion(@Valid @RequestBody GoViewVersionSaveReqVO reqVO) {
        goViewVersionService.updateVersion(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除版本")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-version:delete')")
    public CommonResult<Boolean> deleteVersion(@RequestParam("id") Long id) {
        goViewVersionService.deleteVersion(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得版本详情")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-version:query')")
    public CommonResult<GoViewVersionRespVO> getVersion(@RequestParam("id") Long id) {
        GoViewVersionDO version = goViewVersionService.getVersion(id);
        return success(GoViewVersionConvert.INSTANCE.convert(version));
    }

    @GetMapping("/list-by-project-id")
    @Operation(summary = "获得指定项目的版本列表")
    @Parameter(name = "projectId", description = "大屏项目编号", required = true, example = "100")
    @PreAuthorize("@ss.hasPermission('report:go-view-version:query')")
    public CommonResult<List<GoViewVersionRespVO>> getVersionListByProjectId(@RequestParam("projectId") Long projectId) {
        return success(GoViewVersionConvert.INSTANCE.convertList(goViewVersionService.getVersionListByProjectId(projectId)));
    }

    @PostMapping("/restore")
    @Operation(summary = "回滚项目到指定版本")
    @PreAuthorize("@ss.hasPermission('report:go-view-version:update')")
    public CommonResult<Boolean> restoreVersion(@RequestBody java.util.Map<String, Long> body) {
        goViewVersionService.restoreVersion(body.get("id"));
        return success(true);
    }
}
