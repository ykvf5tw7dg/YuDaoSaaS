package cn.iocoder.yudao.module.map.controller.admin.poitypes;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.map.controller.admin.poitypes.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.poitypes.PoiTypesDO;
import cn.iocoder.yudao.module.map.service.poitypes.PoiTypesService;

@Tag(name = "管理后台 - POI类型")
@RestController
@RequestMapping("/map/poi-types")
@Validated
public class PoiTypesController {

    @Resource
    private PoiTypesService poiTypesService;

    @PostMapping("/create")
    @Operation(summary = "创建POI类型")
    @PreAuthorize("@ss.hasPermission('map:poi-types:create')")
    public CommonResult<Long> createPoiTypes(@Valid @RequestBody PoiTypesSaveReqVO createReqVO) {
        return success(poiTypesService.createPoiTypes(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新POI类型")
    @PreAuthorize("@ss.hasPermission('map:poi-types:update')")
    public CommonResult<Boolean> updatePoiTypes(@Valid @RequestBody PoiTypesSaveReqVO updateReqVO) {
        poiTypesService.updatePoiTypes(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除POI类型")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('map:poi-types:delete')")
    public CommonResult<Boolean> deletePoiTypes(@RequestParam("id") Long id) {
        poiTypesService.deletePoiTypes(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得POI类型")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('map:poi-types:query')")
    public CommonResult<PoiTypesRespVO> getPoiTypes(@RequestParam("id") Long id) {
        PoiTypesDO poiTypes = poiTypesService.getPoiTypes(id);
        return success(BeanUtils.toBean(poiTypes, PoiTypesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得POI类型分页")
    @PreAuthorize("@ss.hasPermission('map:poi-types:query')")
    public CommonResult<PageResult<PoiTypesRespVO>> getPoiTypesPage(@Valid PoiTypesPageReqVO pageReqVO) {
        PageResult<PoiTypesDO> pageResult = poiTypesService.getPoiTypesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PoiTypesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出POI类型 Excel")
    @PreAuthorize("@ss.hasPermission('map:poi-types:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPoiTypesExcel(@Valid PoiTypesPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PoiTypesDO> list = poiTypesService.getPoiTypesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "POI类型.xls", "数据", PoiTypesRespVO.class,
                        BeanUtils.toBean(list, PoiTypesRespVO.class));
    }

}