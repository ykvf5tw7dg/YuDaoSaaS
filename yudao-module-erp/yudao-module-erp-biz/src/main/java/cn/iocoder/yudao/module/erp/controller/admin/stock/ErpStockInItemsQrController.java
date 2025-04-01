package cn.iocoder.yudao.module.erp.controller.admin.stock;

import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockInItemsQrDO;
import cn.iocoder.yudao.module.erp.service.stock.ErpStockInItemsQrService;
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



@Tag(name = "管理后台 - ERP 其它入库项二维码")
@RestController
@RequestMapping("/erp/stock-in-items-qr")
@Validated
public class ErpStockInItemsQrController {

    @Resource
    private ErpStockInItemsQrService stockInItemsQrService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 其它入库项二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-in-items-qr:create')")
    public CommonResult<Long> createStockInItemsQr(@Valid @RequestBody ErpStockInItemsQrSaveReqVO createReqVO) {
        return success(stockInItemsQrService.createStockInItemsQr(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 其它入库项二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-in-items-qr:update')")
    public CommonResult<Boolean> updateStockInItemsQr(@Valid @RequestBody ErpStockInItemsQrSaveReqVO updateReqVO) {
        stockInItemsQrService.updateStockInItemsQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 其它入库项二维码")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:stock-in-items-qr:delete')")
    public CommonResult<Boolean> deleteStockInItemsQr(@RequestParam("id") Long id) {
        stockInItemsQrService.deleteStockInItemsQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 其它入库项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:stock-in-items-qr:query')")
    public CommonResult<ErpStockInItemsQrRespVO> getStockInItemsQr(@RequestParam("id") Long id) {
        ErpStockInItemsQrDO stockInItemsQr = stockInItemsQrService.getStockInItemsQr(id);
        return success(BeanUtils.toBean(stockInItemsQr, ErpStockInItemsQrRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得ERP 其它入库项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:stock-in-items-qr:query')")
    public CommonResult<List<ErpStockInItemsQrRespVO>> getStockInItemsQrByItemsId(@RequestParam("itemsId") Long itemsId) {
        return success(stockInItemsQrService.getStockInItemsQrByItemsId(itemsId));

    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 其它入库项二维码分页")
    @PreAuthorize("@ss.hasPermission('erp:stock-in-items-qr:query')")
    public CommonResult<PageResult<ErpStockInItemsQrRespVO>> getStockInItemsQrPage(@Valid ErpStockInItemsQrPageReqVO pageReqVO) {
        PageResult<ErpStockInItemsQrDO> pageResult = stockInItemsQrService.getStockInItemsQrPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpStockInItemsQrRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 其它入库项二维码 Excel")
    @PreAuthorize("@ss.hasPermission('erp:stock-in-items-qr:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStockInItemsQrExcel(@Valid ErpStockInItemsQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpStockInItemsQrDO> list = stockInItemsQrService.getStockInItemsQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 其它入库项二维码.xls", "数据", ErpStockInItemsQrRespVO.class,
                        BeanUtils.toBean(list, ErpStockInItemsQrRespVO.class));
    }

}