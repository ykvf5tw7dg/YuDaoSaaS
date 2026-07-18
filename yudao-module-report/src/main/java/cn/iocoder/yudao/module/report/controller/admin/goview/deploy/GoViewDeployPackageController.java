package cn.iocoder.yudao.module.report.controller.admin.goview.deploy;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.deploy.vo.GoViewDeployPackageReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.deploy.vo.GoViewDeployPackageRespVO;
import cn.iocoder.yudao.module.report.convert.goview.deploy.GoViewDeployPackageConvert;
import cn.iocoder.yudao.module.report.service.goview.deploy.GoViewDeployPackageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView 部署管理")
@RestController
@RequestMapping("/report/go-view/project")
@Validated
public class GoViewDeployPackageController {

    @Resource
    private GoViewDeployPackageService goViewDeployPackageService;

    @PostMapping("/package")
    @Operation(summary = "打包部署")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:deploy')")
    public CommonResult<GoViewDeployPackageRespVO> deployPackage(@Valid @RequestBody GoViewDeployPackageReqVO reqVO) {
        return success(GoViewDeployPackageConvert.INSTANCE.convert(
                goViewDeployPackageService.deployPackage(reqVO)));
    }

    @GetMapping("/package/list")
    @Operation(summary = "部署包列表")
    @Parameter(name = "projectId", description = "项目编号", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:query')")
    public CommonResult<List<GoViewDeployPackageRespVO>> getPackageList(
            @RequestParam("projectId") Long projectId) {
        return success(GoViewDeployPackageConvert.INSTANCE.convertList(
                goViewDeployPackageService.getPackageList(projectId)));
    }

    @GetMapping("/package/download")
    @Operation(summary = "下载离线部署包")
    @PreAuthorize("@ss.hasPermission('report:go-view-project:deploy')")
    public void downloadPackage(@RequestParam("id") Long id, HttpServletResponse response) throws java.io.IOException {
        response.setContentType("application/zip");
        response.setHeader("Content-Disposition", "attachment; filename=goview-package-" + id + ".zip");
        goViewDeployPackageService.writePackage(id, response.getOutputStream());
    }
}
