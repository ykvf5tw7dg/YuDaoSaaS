package cn.iocoder.yudao.module.report.controller.admin.goview.map;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.map.vo.GoViewMapRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.map.vo.GoViewMapSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.map.GoViewMapConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.map.GoViewMapDO;
import cn.iocoder.yudao.module.report.service.goview.map.GoViewMapService;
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

@Tag(name = "管理后台 - GoView 地图")
@RestController
@RequestMapping("/report/go-view/map")
@Validated
public class GoViewMapController {

    @Resource
    private GoViewMapService goViewMapService;

    @PostMapping("/create")
    @Operation(summary = "创建地图")
    @PreAuthorize("@ss.hasPermission('report:go-view-map:create')")
    public CommonResult<Long> createMap(@Valid @RequestBody GoViewMapSaveReqVO reqVO) {
        return success(goViewMapService.createMap(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新地图")
    @PreAuthorize("@ss.hasPermission('report:go-view-map:update')")
    public CommonResult<Boolean> updateMap(@Valid @RequestBody GoViewMapSaveReqVO reqVO) {
        goViewMapService.updateMap(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除地图")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-map:delete')")
    public CommonResult<Boolean> deleteMap(@RequestParam("id") Long id) {
        goViewMapService.deleteMap(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得地图")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-map:query')")
    public CommonResult<GoViewMapRespVO> getMap(@RequestParam("id") Long id) {
        GoViewMapDO map = goViewMapService.getMap(id);
        return success(GoViewMapConvert.INSTANCE.convert(map));
    }

    @GetMapping("/list")
    @Operation(summary = "获得地图列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-map:query')")
    public CommonResult<List<GoViewMapRespVO>> getMapList() {
        return success(GoViewMapConvert.INSTANCE.convertList(goViewMapService.getMapList()));
    }
}
