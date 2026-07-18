package cn.iocoder.yudao.module.report.controller.admin.goview.datasource;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceSchemaRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceTypeRespVO;
import cn.iocoder.yudao.module.report.convert.goview.datasource.GoViewDatasourceConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.datasource.GoViewDatasourceDO;
import cn.iocoder.yudao.module.report.service.goview.datasource.GoViewDatasourceService;
import cn.iocoder.yudao.framework.idempotent.core.annotation.Idempotent;
import cn.iocoder.yudao.framework.idempotent.core.keyresolver.impl.UserIdempotentKeyResolver;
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
    @Idempotent(timeout = 5, keyResolver = UserIdempotentKeyResolver.class,
        message = "请勿重复提交")
    public CommonResult<Long> createDatasource(@Valid @RequestBody GoViewDatasourceSaveReqVO reqVO) {
        return success(goViewDatasourceService.createDatasource(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新数据源")
    @PreAuthorize("@ss.hasPermission('report:go-view-datasource:update')")
    @Idempotent(timeout = 5, keyResolver = UserIdempotentKeyResolver.class,
        message = "请勿重复提交")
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
    public CommonResult<List<GoViewDatasourceRespVO>> getDatasourceList(
            @RequestParam(value = "workspaceId", required = false) Long workspaceId) {
        return success(GoViewDatasourceConvert.INSTANCE.convertList(goViewDatasourceService.getDatasourceList(workspaceId)));
    }

    @PostMapping("/test")
    @Operation(summary = "测试数据源连通性")
    @PreAuthorize("@ss.hasAnyPermissions('report:go-view-datasource:create', 'report:go-view-datasource:update')")
    public CommonResult<Boolean> testConnection(@Valid @RequestBody GoViewDatasourceSaveReqVO reqVO) {
        return success(goViewDatasourceService.testConnection(reqVO));
    }

    @PostMapping("/sync-schema")
    @Operation(summary = "同步数据源表字段结构")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-datasource:update')")
    public CommonResult<GoViewDatasourceSchemaRespVO> syncSchema(@RequestParam("id") Long id) {
        return success(goViewDatasourceService.syncSchema(id));
    }

    @GetMapping("/type-list")
    @Operation(summary = "获得数据库类型列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-datasource:query')")
    public CommonResult<List<GoViewDatasourceTypeRespVO>> getDatasourceTypeList() {
        return success(goViewDatasourceService.getDatasourceTypeList());
    }
}
