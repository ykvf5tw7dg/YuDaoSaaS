package cn.iocoder.yudao.module.erp.controller.admin.purchase;

import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.*;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrCheckQrReqVo;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrRespVO;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseReturnItemsQrDO;
import cn.iocoder.yudao.module.erp.service.purchase.ErpPurchaseReturnItemsQrService;

@Tag(name = "管理后台 - ERP 销售退货项二维码")
@RestController
@RequestMapping("/erp/purchase-return-items-qr")
@Validated
public class ErpPurchaseReturnItemsQrController {

    @Resource
    private ErpPurchaseReturnItemsQrService purchaseReturnItemsQrService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 销售退货项二维码")
    @PreAuthorize("@ss.hasPermission('erp:purchase-return-items-qr:create')")
    public CommonResult<Long> createPurchaseReturnItemsQr(@Valid @RequestBody ErpPurchaseReturnItemsQrSaveReqVO createReqVO) {
        return success(purchaseReturnItemsQrService.createPurchaseReturnItemsQr(createReqVO));
    }
    @PostMapping("/create-qr")
    @Operation(summary = "根据items码创建ERP 采购退货二维码")
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:create')")
    public CommonResult<Long> createSaleOutItemsQr(@Valid @RequestBody ErpSaleOutItemsQrCheckQrReqVo createReqVO) {
        return success(purchaseReturnItemsQrService.createPurchaseReturnItemsQrByitems(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 销售退货项二维码")
    @PreAuthorize("@ss.hasPermission('erp:purchase-return-items-qr:update')")
    public CommonResult<Boolean> updatePurchaseReturnItemsQr(@Valid @RequestBody ErpPurchaseReturnItemsQrSaveReqVO updateReqVO) {
        purchaseReturnItemsQrService.updatePurchaseReturnItemsQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 销售退货项二维码")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:purchase-return-items-qr:delete')")
    public CommonResult<Boolean> deletePurchaseReturnItemsQr(@RequestParam("id") Long id) {
        purchaseReturnItemsQrService.deletePurchaseReturnItemsQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 销售退货项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:purchase-return-items-qr:query')")
    public CommonResult<ErpPurchaseReturnItemsQrRespVO> getPurchaseReturnItemsQr(@RequestParam("id") Long id) {
        ErpPurchaseReturnItemsQrDO purchaseReturnItemsQr = purchaseReturnItemsQrService.getPurchaseReturnItemsQr(id);
        return success(BeanUtils.toBean(purchaseReturnItemsQr, ErpPurchaseReturnItemsQrRespVO.class));
    }
    @GetMapping("/list")
    @Operation(summary = "采购入库项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:purchase-return-items-qr:query')")
    public CommonResult<List<ErpPurchaseReturnItemsQrRespVO>> getSaleOutItemsQrBybody(@RequestParam("itemsId") Long itemsId) {
        return success(purchaseReturnItemsQrService.getErpPurchaseReturnItemsQrRespVOByItemsId(itemsId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 销售退货项二维码分页")
    @PreAuthorize("@ss.hasPermission('erp:purchase-return-items-qr:query')")
    public CommonResult<PageResult<ErpPurchaseReturnItemsQrRespVO>> getPurchaseReturnItemsQrPage(@Valid ErpPurchaseReturnItemsQrPageReqVO pageReqVO) {
        PageResult<ErpPurchaseReturnItemsQrDO> pageResult = purchaseReturnItemsQrService.getPurchaseReturnItemsQrPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpPurchaseReturnItemsQrRespVO.class));
    }

    @GetMapping("/scan-code")
    @Operation(summary = "扫码添加")
    @PreAuthorize("@ss.hasPermission('erp:purchase-return-items-qr:query')")
    public CommonResult<ErpPurchaseReturnItemsScanCodeVO> getPurchaseReturnItemsQrPage(@Valid ErpPurchaseInScanCodeVO vo) {

        return success(purchaseReturnItemsQrService.getScanCode(vo));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 销售退货项二维码 Excel")
    @PreAuthorize("@ss.hasPermission('erp:purchase-return-items-qr:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPurchaseReturnItemsQrExcel(@Valid ErpPurchaseReturnItemsQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpPurchaseReturnItemsQrDO> list = purchaseReturnItemsQrService.getPurchaseReturnItemsQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 销售退货项二维码.xls", "数据", ErpPurchaseReturnItemsQrRespVO.class,
                        BeanUtils.toBean(list, ErpPurchaseReturnItemsQrRespVO.class));
    }

}