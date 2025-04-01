package cn.iocoder.yudao.module.erp.controller.admin.stock;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockOutItemsQrDO;
import cn.iocoder.yudao.module.erp.service.stock.ErpStockOutItemsQrService;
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



@Tag(name = "管理后台 - ERP 其它出库项二维码")
@RestController
@RequestMapping("/erp/stock-out-items-qr")
@Validated
public class ErpStockOutItemsQrController {

    @Resource
    private ErpStockOutItemsQrService stockOutItemsQrService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 其它出库项二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-out-items-qr:create')")
    public CommonResult<Long> createStockOutItemsQr(@Valid @RequestBody ErpStockOutItemsQrSaveReqVO createReqVO) {
        return success(stockOutItemsQrService.createStockOutItemsQr(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 其它出库项二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-out-items-qr:update')")
    public CommonResult<Boolean> updateStockOutItemsQr(@Valid @RequestBody ErpStockOutItemsQrSaveReqVO updateReqVO) {
        stockOutItemsQrService.updateStockOutItemsQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 其它出库项二维码")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:stock-out-items-qr:delete')")
    public CommonResult<Boolean> deleteStockOutItemsQr(@RequestParam("id") Long id) {
        stockOutItemsQrService.deleteStockOutItemsQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 其它出库项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:stock-out-items-qr:query')")
    public CommonResult<ErpStockOutItemsQrRespVO> getStockOutItemsQr(@RequestParam("id") Long id) {
        ErpStockOutItemsQrDO stockOutItemsQr = stockOutItemsQrService.getStockOutItemsQr(id);
        return success(BeanUtils.toBean(stockOutItemsQr, ErpStockOutItemsQrRespVO.class));
    }
    @GetMapping("/list")
    @Operation(summary = "获得ERP 其它出库项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:stock-out-items-qr:query')")
    public CommonResult<List<ErpStockOutItemsQrRespVO>> getStockInItemsQrByItemsId(@RequestParam("itemsId") Long itemsId) {
        return success(stockOutItemsQrService.getStockOutItemsQrByItemsId(itemsId));

    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 其它出库项二维码分页")
    @PreAuthorize("@ss.hasPermission('erp:stock-out-items-qr:query')")
    public CommonResult<PageResult<ErpStockOutItemsQrRespVO>> getStockOutItemsQrPage(@Valid ErpStockOutItemsQrPageReqVO pageReqVO) {
        PageResult<ErpStockOutItemsQrDO> pageResult = stockOutItemsQrService.getStockOutItemsQrPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpStockOutItemsQrRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 其它出库项二维码 Excel")
    @PreAuthorize("@ss.hasPermission('erp:stock-out-items-qr:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStockOutItemsQrExcel(@Valid ErpStockOutItemsQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpStockOutItemsQrDO> list = stockOutItemsQrService.getStockOutItemsQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 其它出库项二维码.xls", "数据", ErpStockOutItemsQrRespVO.class,
                        BeanUtils.toBean(list, ErpStockOutItemsQrRespVO.class));
    }

}