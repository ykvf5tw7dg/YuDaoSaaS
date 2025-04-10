package cn.iocoder.yudao.module.erp.controller.admin.purchase;

import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo.EepPurchaseInitmesByqrReturnVo;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo.ErpPurchaseInitmesByqrVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrCheckQrReqVo;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemsQrDO;
import cn.iocoder.yudao.module.erp.service.purchase.ErpPurchaseInItemsQrService;

@Tag(name = "管理后台 - ERP 采购入库设备二维码")
@RestController
@RequestMapping("/erp/purchase-in-items-qr")
@Validated
public class ErpPurchaseInItemsQrController {

    @Resource
    private ErpPurchaseInItemsQrService purchaseInItemsQrService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 采购入库设备二维码")
    public CommonResult<Long> createPurchaseInItemsQr(@Valid @RequestBody ErpPurchaseInItemsQrSaveReqVO createReqVO) {
        return success(purchaseInItemsQrService.createPurchaseInItemsQr(createReqVO));
    }
    @PostMapping("/create-qr")
    @Operation(summary = "根据items码创建ERP 采购入库二维码")
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:create')")
    public CommonResult<Long> createPurchaseInItemsQrByitems(@Valid @RequestBody ErpSaleOutItemsQrCheckQrReqVo createReqVO) {
        return success(purchaseInItemsQrService.createPurchaseInItemsQrByitems(createReqVO));
    }


    @PutMapping("/update")
    @Operation(summary = "更新ERP 采购入库设备二维码")
    public CommonResult<Boolean> updatePurchaseInItemsQr(@Valid @RequestBody ErpPurchaseInItemsQrSaveReqVO updateReqVO) {
        purchaseInItemsQrService.updatePurchaseInItemsQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 采购入库设备二维码")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deletePurchaseInItemsQr(@RequestParam("id") Long id) {
        purchaseInItemsQrService.deletePurchaseInItemsQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 采购入库设备二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<ErpPurchaseInItemsQrRespVO> getPurchaseInItemsQr(@RequestParam("id") Long id) {
        ErpPurchaseInItemsQrDO purchaseInItemsQr = purchaseInItemsQrService.getPurchaseInItemsQr(id);
        return success(BeanUtils.toBean(purchaseInItemsQr, ErpPurchaseInItemsQrRespVO.class));
    }

    @GetMapping("/get-qr")
    @Operation(summary = "获得ERP 采购入库设备二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<EepPurchaseInitmesByqrReturnVo> getPurchaseByQr(@Valid ErpPurchaseInitmesByqrVO vo) {
        return success(purchaseInItemsQrService.getErpPurchaseInItemsQrByQr(vo));
    }
    @GetMapping("/list")
    @Operation(summary = "采购入库项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<List<ErpPurchaseInItemsQrRespVO>> getPurchaseInItemsQrByitemsId(@RequestParam("itemsId") Long itemsId) {
        return success(purchaseInItemsQrService.getErpPurchaseReturnItemsQrRespVOByItemsId(itemsId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 采购入库设备二维码分页")
    public CommonResult<PageResult<ErpPurchaseInItemsQrRespVO>> getPurchaseInItemsQrPage(@Valid ErpPurchaseInItemsQrPageReqVO pageReqVO) {
        PageResult<ErpPurchaseInItemsQrDO> pageResult = purchaseInItemsQrService.getPurchaseInItemsQrPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpPurchaseInItemsQrRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 采购入库设备二维码 Excel")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPurchaseInItemsQrExcel(@Valid ErpPurchaseInItemsQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpPurchaseInItemsQrDO> list = purchaseInItemsQrService.getPurchaseInItemsQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 采购入库设备二维码.xls", "数据", ErpPurchaseInItemsQrRespVO.class,
                        BeanUtils.toBean(list, ErpPurchaseInItemsQrRespVO.class));
    }

}