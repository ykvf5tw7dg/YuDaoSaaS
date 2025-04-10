package cn.iocoder.yudao.module.erp.controller.admin.sale;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrCheckQrReqVo;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.in.ErpStockInRespVO;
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

import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOutItemsQrDO;
import cn.iocoder.yudao.module.erp.service.sale.ErpSaleOutItemsQrService;

@Tag(name = "管理后台 - ERP 销售出库项二维码")
@RestController
@RequestMapping("/erp/sale-out-items-qr")
@Validated
public class ErpSaleOutItemsQrController {

    @Resource
    private ErpSaleOutItemsQrService saleOutItemsQrService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 销售出库项二维码")
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:create')")
    public CommonResult<Long> createSaleOutItemsQr(@Valid @RequestBody ErpSaleOutItemsQrSaveReqVO createReqVO) {
        return success(saleOutItemsQrService.createSaleOutItemsQr(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 销售出库项二维码")
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:update')")
    public CommonResult<Boolean> updateSaleOutItemsQr(@Valid @RequestBody ErpSaleOutItemsQrSaveReqVO updateReqVO) {
        saleOutItemsQrService.updateSaleOutItemsQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 销售出库项二维码")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:delete')")
    public CommonResult<Boolean> deleteSaleOutItemsQr(@RequestParam("id") Long id) {
        saleOutItemsQrService.deleteSaleOutItemsQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 销售出库项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:query')")
    public CommonResult<ErpSaleOutItemsQrRespVO> getSaleOutItemsQr(@RequestParam("id") Long id) {
        ErpSaleOutItemsQrDO saleOutItemsQr = saleOutItemsQrService.getSaleOutItemsQr(id);
        return success(BeanUtils.toBean(saleOutItemsQr, ErpSaleOutItemsQrRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得ERP 销售出库项二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:query')")
    public CommonResult<List<ErpSaleOutItemsQrRespVO>> getSaleOutItemsQrBybody(@RequestParam("itemsId") Long itemsId) {
        return success(saleOutItemsQrService.getSaleOutItemsQrByBo(itemsId));

    }

    @PostMapping("/create-qr")
    @Operation(summary = "根据items码创建ERP 销售出库项二维码")
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:create')")
    public CommonResult<Long> createSaleOutItemsQr(@Valid @RequestBody ErpSaleOutItemsQrCheckQrReqVo createReqVO) {
        return success(saleOutItemsQrService.createSaleOutItemsQrByitems(createReqVO));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 销售出库项二维码分页")
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:query')")
    public CommonResult<PageResult<ErpSaleOutItemsQrRespVO>> getSaleOutItemsQrPage(@Valid ErpSaleOutItemsQrPageReqVO pageReqVO) {
        PageResult<ErpSaleOutItemsQrDO> pageResult = saleOutItemsQrService.getSaleOutItemsQrPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpSaleOutItemsQrRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 销售出库项二维码 Excel")
    @PreAuthorize("@ss.hasPermission('erp:sale-out-items-qr:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleOutItemsQrExcel(@Valid ErpSaleOutItemsQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpSaleOutItemsQrDO> list = saleOutItemsQrService.getSaleOutItemsQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 销售出库项二维码.xls", "数据", ErpSaleOutItemsQrRespVO.class,
                        BeanUtils.toBean(list, ErpSaleOutItemsQrRespVO.class));
    }

}