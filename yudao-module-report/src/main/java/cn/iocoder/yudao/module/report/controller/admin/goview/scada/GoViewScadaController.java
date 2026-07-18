package cn.iocoder.yudao.module.report.controller.admin.goview.scada;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.scada.vo.GoViewScadaRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.scada.vo.GoViewScadaSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.scada.GoViewScadaConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.scada.GoViewScadaDO;
import cn.iocoder.yudao.module.report.service.goview.scada.GoViewScadaService;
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

@Tag(name = "管理后台 - GoView 组态设备")
@RestController
@RequestMapping("/report/go-view/scada")
@Validated
public class GoViewScadaController {

    @Resource
    private GoViewScadaService goViewScadaService;

    @PostMapping("/create")
    @Operation(summary = "创建组态设备")
    @PreAuthorize("@ss.hasPermission('report:go-view-scada:create')")
    public CommonResult<Long> createScada(@Valid @RequestBody GoViewScadaSaveReqVO reqVO) {
        return success(goViewScadaService.createScada(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新组态设备")
    @PreAuthorize("@ss.hasPermission('report:go-view-scada:update')")
    public CommonResult<Boolean> updateScada(@Valid @RequestBody GoViewScadaSaveReqVO reqVO) {
        goViewScadaService.updateScada(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除组态设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-scada:delete')")
    public CommonResult<Boolean> deleteScada(@RequestParam("id") Long id) {
        goViewScadaService.deleteScada(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得组态设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-scada:query')")
    public CommonResult<GoViewScadaRespVO> getScada(@RequestParam("id") Long id) {
        GoViewScadaDO scada = goViewScadaService.getScada(id);
        return success(GoViewScadaConvert.INSTANCE.convert(scada));
    }

    @GetMapping("/list")
    @Operation(summary = "获得组态设备列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-scada:query')")
    public CommonResult<List<GoViewScadaRespVO>> getScadaList() {
        return success(GoViewScadaConvert.INSTANCE.convertList(goViewScadaService.getScadaList()));
    }

    @PostMapping("/test")
    @Operation(summary = "测试组态设备连接")
    @PreAuthorize("@ss.hasPermission('report:go-view-scada:update')")
    public CommonResult<Boolean> testConnection(@RequestBody java.util.Map<String, Long> body) {
        return success(goViewScadaService.testConnection(body.get("id")));
    }
}
