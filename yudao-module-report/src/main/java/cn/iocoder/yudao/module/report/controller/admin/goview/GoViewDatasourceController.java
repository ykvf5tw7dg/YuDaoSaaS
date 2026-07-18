package cn.iocoder.yudao.module.report.controller.admin.goview;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.datasource.GoViewDatasourceRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.datasource.GoViewDatasourceSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewDatasourceConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewDatasourceDO;
import cn.iocoder.yudao.module.report.service.goview.GoViewDatasourceService;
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

@Tag(name = "管理后台 - GoView 数据源")
@RestController
@RequestMapping("/report/go-view/datasource")
@Validated
public class GoViewDatasourceController {

    @Resource
    private GoViewDatasourceService goViewDatasourceService;

    @PostMapping("/create")
    @Operation(summary = "创建数据源")
    @PreAuthorize("@ss.hasPermission('report:go-view-datasource:create')")
    public CommonResult<Long> createDatasource(@Valid @RequestBody GoViewDatasourceSaveReqVO reqVO) {
        return success(goViewDatasourceService.createDatasource(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新数据源")
    @PreAuthorize("@ss.hasPermission('report:go-view-datasource:update')")
    public CommonResult<Boolean> updateDatasource(@Valid @RequestBody GoViewDatasourceSaveReqVO reqVO) {
        goViewDatasourceService.updateDatasource(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除数据源")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-datasource:delete')")
    public CommonResult<Boolean> deleteDatasource(@RequestParam("id") Long id) {
        goViewDatasourceService.deleteDatasource(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得数据源")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-datasource:query')")
    public CommonResult<GoViewDatasourceRespVO> getDatasource(@RequestParam("id") Long id) {
        GoViewDatasourceDO datasource = goViewDatasourceService.getDatasource(id);
        return success(GoViewDatasourceConvert.INSTANCE.convert(datasource));
    }

    @GetMapping("/list")
    @Operation(summary = "获得数据源列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-datasource:query')")
    public CommonResult<List<GoViewDatasourceRespVO>> getDatasourceList() {
        return success(GoViewDatasourceConvert.INSTANCE.convertList(goViewDatasourceService.getDatasourceList()));
    }

    @PostMapping("/test")
    @Operation(summary = "测试数据源连通性")
    @PreAuthorize("@ss.hasPermission('report:go-view-datasource:query')")
    public CommonResult<Boolean> testConnection(@Valid @RequestBody GoViewDatasourceSaveReqVO reqVO) {
        return success(goViewDatasourceService.testConnection(reqVO));
    }
}
