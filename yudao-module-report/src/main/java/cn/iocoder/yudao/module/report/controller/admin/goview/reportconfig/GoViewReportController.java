package cn.iocoder.yudao.module.report.controller.admin.goview.reportconfig;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.reportconfig.vo.GoViewReportRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.reportconfig.vo.GoViewReportSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.reportconfig.GoViewReportConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.reportconfig.GoViewReportDO;
import cn.iocoder.yudao.module.report.service.goview.reportconfig.GoViewReportService;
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

@Tag(name = "管理后台 - GoView 报表")
@RestController
@RequestMapping("/report/go-view/report")
@Validated
public class GoViewReportController {

    @Resource
    private GoViewReportService goViewReportService;

    @PostMapping("/create")
    @Operation(summary = "创建报表")
    @PreAuthorize("@ss.hasPermission('report:go-view-report:create')")
    public CommonResult<Long> createReport(@Valid @RequestBody GoViewReportSaveReqVO reqVO) {
        return success(goViewReportService.createReport(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新报表")
    @PreAuthorize("@ss.hasPermission('report:go-view-report:update')")
    public CommonResult<Boolean> updateReport(@Valid @RequestBody GoViewReportSaveReqVO reqVO) {
        goViewReportService.updateReport(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除报表")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-report:delete')")
    public CommonResult<Boolean> deleteReport(@RequestParam("id") Long id) {
        goViewReportService.deleteReport(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得报表")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-report:query')")
    public CommonResult<GoViewReportRespVO> getReport(@RequestParam("id") Long id) {
        GoViewReportDO report = goViewReportService.getReport(id);
        return success(GoViewReportConvert.INSTANCE.convert(report));
    }

    @GetMapping("/list")
    @Operation(summary = "获得报表列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-report:query')")
    public CommonResult<List<GoViewReportRespVO>> getReportList() {
        return success(GoViewReportConvert.INSTANCE.convertList(goViewReportService.getReportList()));
    }
}
