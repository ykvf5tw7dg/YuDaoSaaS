package cn.iocoder.yudao.module.erp.controller.admin.stock;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMoveItemQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMoveItemQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMoveItemQrSaveReqVO;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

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

import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockMoveItemQrDO;
import cn.iocoder.yudao.module.erp.service.stock.ErpStockMoveItemQrService;

@Tag(name = "管理后台 - ERP 库存调拨项二维码")
@RestController
@RequestMapping("/erp/stock-move-item-qr")
@Validated
public class ErpStockMoveItemQrController {

    @Resource
    private ErpStockMoveItemQrService stockMoveItemQrService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 库存调拨项二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-move-item-qr:create')")
    public CommonResult<Long> createStockMoveItemQr(@Valid @RequestBody ErpStockMoveItemQrSaveReqVO createReqVO) {
        return success(stockMoveItemQrService.createStockMoveItemQr(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 库存调拨项二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-move-item-qr:update')")
    public CommonResult<Boolean> updateStockMoveItemQr(@Valid @RequestBody ErpStockMoveItemQrSaveReqVO updateReqVO) {
        stockMoveItemQrService.updateStockMoveItemQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 库存调拨项二维码")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:stock-move-item-qr:delete')")
    public CommonResult<Boolean> deleteStockMoveItemQr(@RequestParam("id") Long id) {
        stockMoveItemQrService.deleteStockMoveItemQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 库存调拨项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:stock-move-item-qr:query')")
    public CommonResult<ErpStockMoveItemQrRespVO> getStockMoveItemQr(@RequestParam("id") Long id) {
        ErpStockMoveItemQrDO stockMoveItemQr = stockMoveItemQrService.getStockMoveItemQr(id);
        return success(BeanUtils.toBean(stockMoveItemQr, ErpStockMoveItemQrRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 库存调拨项二维码分页")
    @PreAuthorize("@ss.hasPermission('erp:stock-move-item-qr:query')")
    public CommonResult<PageResult<ErpStockMoveItemQrRespVO>> getStockMoveItemQrPage(@Valid ErpStockMoveItemQrPageReqVO pageReqVO) {
        PageResult<ErpStockMoveItemQrDO> pageResult = stockMoveItemQrService.getStockMoveItemQrPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpStockMoveItemQrRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 库存调拨项二维码 Excel")
    @PreAuthorize("@ss.hasPermission('erp:stock-move-item-qr:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStockMoveItemQrExcel(@Valid ErpStockMoveItemQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpStockMoveItemQrDO> list = stockMoveItemQrService.getStockMoveItemQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 库存调拨项二维码.xls", "数据", ErpStockMoveItemQrRespVO.class,
                        BeanUtils.toBean(list, ErpStockMoveItemQrRespVO.class));
    }

}