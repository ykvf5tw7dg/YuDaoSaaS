package cn.iocoder.yudao.module.oa.controller.admin.travel;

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
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.oa.controller.admin.travel.vo.*;
import cn.iocoder.yudao.module.oa.dal.dataobject.travel.TravelDO;
import cn.iocoder.yudao.module.oa.service.travel.TravelService;
import cn.iocoder.yudao.module.oa.convert.TravelConvert;

@Tag(name = "OA协同办公 - 出差管理")
@RestController
@RequestMapping("/oa/travel")
@Validated
public class TravelController {

    @Resource
    private TravelService travelService;

    @PostMapping("/create")
    @Operation(summary = "创建出差记录")
    @PreAuthorize("@ss.hasPermission('oa:travel:create')")
    public CommonResult<Long> createTravel(@Valid @RequestBody TravelSaveReqVO createReqVO) {
        return success(travelService.createTravel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新出差记录")
    @PreAuthorize("@ss.hasPermission('oa:travel:update')")
    public CommonResult<Boolean> updateTravel(@Valid @RequestBody TravelSaveReqVO updateReqVO) {
        travelService.updateTravel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除出差记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:travel:delete')")
    public CommonResult<Boolean> deleteTravel(@RequestParam("id") Long id) {
        travelService.deleteTravel(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除出差记录")
    @PreAuthorize("@ss.hasPermission('oa:travel:delete')")
    public CommonResult<Boolean> deleteTravelList(@RequestParam("ids") List<Long> ids) {
        travelService.deleteTravelListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得出差记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('oa:travel:query')")
    public CommonResult<TravelRespVO> getTravel(@RequestParam("id") Long id) {
        TravelDO travel = travelService.getTravel(id);
        return success(TravelConvert.INSTANCE.convert(travel));
    }

    @GetMapping("/page")
    @Operation(summary = "获得出差记录分页")
    @PreAuthorize("@ss.hasPermission('oa:travel:query')")
    public CommonResult<PageResult<TravelRespVO>> getTravelPage(@Valid TravelPageReqVO pageReqVO) {
        PageResult<TravelDO> pageResult = travelService.getTravelPage(pageReqVO);
        return success(TravelConvert.INSTANCE.convertPage(pageResult));
    }

    @PutMapping("/start")
    @Operation(summary = "出发（状态改为出差中）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:travel:update')")
    public CommonResult<Boolean> startTravel(@RequestParam("id") Long id) {
        travelService.startTravel(id);
        return success(true);
    }

    @PutMapping("/complete")
    @Operation(summary = "完成出差（状态改为已完成）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:travel:update')")
    public CommonResult<Boolean> completeTravel(@RequestParam("id") Long id) {
        travelService.completeTravel(id);
        return success(true);
    }

    @PutMapping("/cancel")
    @Operation(summary = "取消出差（状态改为已取消）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:travel:update')")
    public CommonResult<Boolean> cancelTravel(@RequestParam("id") Long id) {
        travelService.cancelTravel(id);
        return success(true);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出出差记录 Excel")
    @PreAuthorize("@ss.hasPermission('oa:travel:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportTravelExcel(@Valid TravelPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TravelDO> list = travelService.getTravelPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "出差记录.xls", "数据", TravelRespVO.class,
                        TravelConvert.INSTANCE.convertList(list));
    }

}
