package cn.iocoder.yudao.module.oa.controller.admin.officesupply;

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

import cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.*;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeStockRecordDO;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeSupplyDO;
import cn.iocoder.yudao.module.oa.service.officesupply.OfficeSupplyService;
import cn.iocoder.yudao.module.oa.convert.OfficeSupplyConvert;

@Tag(name = "OA协同办公 - 办公用品管理")
@RestController
@RequestMapping("/oa/office-supply")
@Validated
public class OfficeSupplyController {

    @Resource
    private OfficeSupplyService officeSupplyService;

    @PostMapping("/create")
    @Operation(summary = "创建办公用品")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:create')")
    public CommonResult<Long> createSupply(@Valid @RequestBody OfficeSupplySaveReqVO createReqVO) {
        return success(officeSupplyService.createSupply(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新办公用品")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:update')")
    public CommonResult<Boolean> updateSupply(@Valid @RequestBody OfficeSupplySaveReqVO updateReqVO) {
        officeSupplyService.updateSupply(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除办公用品")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:office-supply:delete')")
    public CommonResult<Boolean> deleteSupply(@RequestParam("id") Long id) {
        officeSupplyService.deleteSupply(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除办公用品")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:delete')")
    public CommonResult<Boolean> deleteSupplyList(@RequestParam("ids") List<Long> ids) {
        officeSupplyService.deleteSupplyListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得办公用品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:query')")
    public CommonResult<OfficeSupplyRespVO> getSupply(@RequestParam("id") Long id) {
        OfficeSupplyDO supply = officeSupplyService.getSupply(id);
        return success(OfficeSupplyConvert.INSTANCE.convert(supply));
    }

    @GetMapping("/page")
    @Operation(summary = "获得办公用品分页")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:query')")
    public CommonResult<PageResult<OfficeSupplyRespVO>> getSupplyPage(@Valid OfficeSupplyPageReqVO pageReqVO) {
        PageResult<OfficeSupplyDO> pageResult = officeSupplyService.getSupplyPage(pageReqVO);
        return success(OfficeSupplyConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出办公用品 Excel")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSupplyExcel(@Valid OfficeSupplyPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OfficeSupplyDO> list = officeSupplyService.getSupplyPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "办公用品.xls", "数据", OfficeSupplyRespVO.class,
                        OfficeSupplyConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/stock-stats")
    @Operation(summary = "获得库存统计")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:query')")
    public CommonResult<OfficeSupplyStockStatsRespVO> getStockStats() {
        return success(officeSupplyService.getStockStats());
    }

    @PostMapping("/inbound")
    @Operation(summary = "入库")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:update')")
    public CommonResult<Boolean> inbound(
            @RequestParam("supplyId") Long supplyId,
            @RequestParam("quantity") Integer quantity,
            @RequestParam(value = "remark", required = false) String remark) {
        officeSupplyService.inbound(supplyId, quantity, remark);
        return success(true);
    }

    @PostMapping("/outbound")
    @Operation(summary = "出库（领用）")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:update')")
    public CommonResult<Boolean> outbound(@Valid @RequestBody OfficeStockRecordSaveReqVO reqVO) {
        officeSupplyService.outbound(reqVO);
        return success(true);
    }

    @GetMapping("/stock-record-page")
    @Operation(summary = "获得出入库记录分页")
    @PreAuthorize("@ss.hasPermission('oa:office-supply:query')")
    public CommonResult<PageResult<OfficeStockRecordRespVO>> getStockRecordPage(@Valid OfficeStockRecordPageReqVO pageReqVO) {
        PageResult<OfficeStockRecordDO> pageResult = officeSupplyService.getStockRecordPage(pageReqVO);
        return success(OfficeSupplyConvert.INSTANCE.convertPage02(pageResult));
    }

}
