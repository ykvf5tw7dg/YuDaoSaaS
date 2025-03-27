package cn.iocoder.yudao.module.map.controller.admin.pois;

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

import cn.iocoder.yudao.module.map.controller.admin.pois.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisBusinessDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisNaviDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisPhotosDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisIndoorDO;
import cn.iocoder.yudao.module.map.service.pois.PoisService;

@Tag(name = "管理后台 - 高德POI基础信息")
@RestController
@RequestMapping("/map/pois")
@Validated
public class PoisController {

    @Resource
    private PoisService poisService;

    @PostMapping("/create")
    @Operation(summary = "创建高德POI基础信息")
    @PreAuthorize("@ss.hasPermission('map:pois:create')")
    public CommonResult<Long> createPois(@Valid @RequestBody PoisSaveReqVO createReqVO) {
        return success(poisService.createPois(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新高德POI基础信息")
    @PreAuthorize("@ss.hasPermission('map:pois:update')")
    public CommonResult<Boolean> updatePois(@Valid @RequestBody PoisSaveReqVO updateReqVO) {
        poisService.updatePois(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除高德POI基础信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('map:pois:delete')")
    public CommonResult<Boolean> deletePois(@RequestParam("id") Long id) {
        poisService.deletePois(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得高德POI基础信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('map:pois:query')")
    public CommonResult<PoisRespVO> getPois(@RequestParam("id") Long id) {
        PoisDO pois = poisService.getPois(id);
        return success(BeanUtils.toBean(pois, PoisRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得高德POI基础信息分页")
    @PreAuthorize("@ss.hasPermission('map:pois:query')")
    public CommonResult<PageResult<PoisRespVO>> getPoisPage(@Valid PoisPageReqVO pageReqVO) {
        PageResult<PoisDO> pageResult = poisService.getPoisPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PoisRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出高德POI基础信息 Excel")
    @PreAuthorize("@ss.hasPermission('map:pois:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPoisExcel(@Valid PoisPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PoisDO> list = poisService.getPoisPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "高德POI基础信息.xls", "数据", PoisRespVO.class,
                        BeanUtils.toBean(list, PoisRespVO.class));
    }

    // ==================== 子表（高德POI室内信息） ====================

    @GetMapping("/pois-indoor/get-by-pois-id")
    @Operation(summary = "获得高德POI室内信息")
    @Parameter(name = "poisId", description = "pois表ID")
    @PreAuthorize("@ss.hasPermission('map:pois:query')")
    public CommonResult<PoisIndoorDO> getPoisIndoorByPoisId(@RequestParam("poisId") Long poisId) {
        return success(poisService.getPoisIndoorByPoisId(poisId));
    }

    // ==================== 子表（高德POI商业信息） ====================

    @GetMapping("/pois-business/get-by-pois-id")
    @Operation(summary = "获得高德POI商业信息")
    @Parameter(name = "poisId", description = "pois表ID")
    @PreAuthorize("@ss.hasPermission('map:pois:query')")
    public CommonResult<PoisBusinessDO> getPoisBusinessByPoisId(@RequestParam("poisId") Long poisId) {
        return success(poisService.getPoisBusinessByPoisId(poisId));
    }

    // ==================== 子表（高德POI导航信息） ====================

    @GetMapping("/pois-navi/get-by-pois-id")
    @Operation(summary = "获得高德POI导航信息")
    @Parameter(name = "poisId", description = "pois表ID")
    @PreAuthorize("@ss.hasPermission('map:pois:query')")
    public CommonResult<PoisNaviDO> getPoisNaviByPoisId(@RequestParam("poisId") Long poisId) {
        return success(poisService.getPoisNaviByPoisId(poisId));
    }

    // ==================== 子表（高德POI图片信息） ====================

    @GetMapping("/pois-photos/get-by-pois-id")
    @Operation(summary = "获得高德POI图片信息")
    @Parameter(name = "poisId", description = "pois表ID")
    @PreAuthorize("@ss.hasPermission('map:pois:query')")
    public CommonResult<PoisPhotosDO> getPoisPhotosByPoisId(@RequestParam("poisId") Long poisId) {
        return success(poisService.getPoisPhotosByPoisId(poisId));
    }

}