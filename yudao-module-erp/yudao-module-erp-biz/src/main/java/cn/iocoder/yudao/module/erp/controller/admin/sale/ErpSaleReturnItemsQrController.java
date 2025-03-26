package cn.iocoder.yudao.module.erp.controller.admin.sale;

import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnItemsQrSaveReqVO;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleReturnItemsQrDO;
import cn.iocoder.yudao.module.erp.service.sale.ErpSaleReturnItemsQrService;

@Tag(name = "管理后台 - ERP 销售退货二维码")
@RestController
@RequestMapping("/erp/sale-return-items-qr")
@Validated
public class ErpSaleReturnItemsQrController {

    @Resource
    private ErpSaleReturnItemsQrService saleReturnItemsQrService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 销售退货二维码")
    @PreAuthorize("@ss.hasPermission('erp:sale-return-items-qr:create')")
    public CommonResult<Long> createSaleReturnItemsQr(@Valid @RequestBody ErpSaleReturnItemsQrSaveReqVO createReqVO) {
        return success(saleReturnItemsQrService.createSaleReturnItemsQr(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 销售退货二维码")
    @PreAuthorize("@ss.hasPermission('erp:sale-return-items-qr:update')")
    public CommonResult<Boolean> updateSaleReturnItemsQr(@Valid @RequestBody ErpSaleReturnItemsQrSaveReqVO updateReqVO) {
        saleReturnItemsQrService.updateSaleReturnItemsQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 销售退货二维码")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:sale-return-items-qr:delete')")
    public CommonResult<Boolean> deleteSaleReturnItemsQr(@RequestParam("id") Long id) {
        saleReturnItemsQrService.deleteSaleReturnItemsQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 销售退货二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:sale-return-items-qr:query')")
    public CommonResult<ErpSaleReturnItemsQrRespVO> getSaleReturnItemsQr(@RequestParam("id") Long id) {
        ErpSaleReturnItemsQrDO saleReturnItemsQr = saleReturnItemsQrService.getSaleReturnItemsQr(id);
        return success(BeanUtils.toBean(saleReturnItemsQr, ErpSaleReturnItemsQrRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 销售退货二维码分页")
    @PreAuthorize("@ss.hasPermission('erp:sale-return-items-qr:query')")
    public CommonResult<PageResult<ErpSaleReturnItemsQrRespVO>> getSaleReturnItemsQrPage(@Valid ErpSaleReturnItemsQrPageReqVO pageReqVO) {
        PageResult<ErpSaleReturnItemsQrDO> pageResult = saleReturnItemsQrService.getSaleReturnItemsQrPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpSaleReturnItemsQrRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 销售退货二维码 Excel")
    @PreAuthorize("@ss.hasPermission('erp:sale-return-items-qr:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleReturnItemsQrExcel(@Valid ErpSaleReturnItemsQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpSaleReturnItemsQrDO> list = saleReturnItemsQrService.getSaleReturnItemsQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 销售退货二维码.xls", "数据", ErpSaleReturnItemsQrRespVO.class,
                        BeanUtils.toBean(list, ErpSaleReturnItemsQrRespVO.class));
    }

}