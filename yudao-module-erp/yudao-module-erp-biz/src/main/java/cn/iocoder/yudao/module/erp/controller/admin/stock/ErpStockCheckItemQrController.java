package cn.iocoder.yudao.module.erp.controller.admin.stock;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockCheckItemQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockCheckItemQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockCheckItemQrSaveReqVO;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockCheckItemQrDO;
import cn.iocoder.yudao.module.erp.service.stock.ErpStockCheckItemQrService;

@Tag(name = "管理后台 - ERP 库存盘点项二维码")
@RestController
@RequestMapping("/erp/stock-check-item-qr")
@Validated
public class ErpStockCheckItemQrController {

    @Resource
    private ErpStockCheckItemQrService stockCheckItemQrService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 库存盘点项二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-check-item-qr:create')")
    public CommonResult<Integer> createStockCheckItemQr(@Valid @RequestBody ErpStockCheckItemQrSaveReqVO createReqVO) {
        return success(stockCheckItemQrService.createStockCheckItemQr(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 库存盘点项二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-check-item-qr:update')")
    public CommonResult<Boolean> updateStockCheckItemQr(@Valid @RequestBody ErpStockCheckItemQrSaveReqVO updateReqVO) {
        stockCheckItemQrService.updateStockCheckItemQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 库存盘点项二维码")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:stock-check-item-qr:delete')")
    public CommonResult<Boolean> deleteStockCheckItemQr(@RequestParam("id") Integer id) {
        stockCheckItemQrService.deleteStockCheckItemQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 库存盘点项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:stock-check-item-qr:query')")
    public CommonResult<ErpStockCheckItemQrRespVO> getStockCheckItemQr(@RequestParam("id") Integer id) {
        ErpStockCheckItemQrDO stockCheckItemQr = stockCheckItemQrService.getStockCheckItemQr(id);
        return success(BeanUtils.toBean(stockCheckItemQr, ErpStockCheckItemQrRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 库存盘点项二维码分页")
    @PreAuthorize("@ss.hasPermission('erp:stock-check-item-qr:query')")
    public CommonResult<PageResult<ErpStockCheckItemQrRespVO>> getStockCheckItemQrPage(@Valid ErpStockCheckItemQrPageReqVO pageReqVO) {
        PageResult<ErpStockCheckItemQrDO> pageResult = stockCheckItemQrService.getStockCheckItemQrPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpStockCheckItemQrRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 库存盘点项二维码 Excel")
    @PreAuthorize("@ss.hasPermission('erp:stock-check-item-qr:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStockCheckItemQrExcel(@Valid ErpStockCheckItemQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpStockCheckItemQrDO> list = stockCheckItemQrService.getStockCheckItemQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 库存盘点项二维码.xls", "数据", ErpStockCheckItemQrRespVO.class,
                        BeanUtils.toBean(list, ErpStockCheckItemQrRespVO.class));
    }

}