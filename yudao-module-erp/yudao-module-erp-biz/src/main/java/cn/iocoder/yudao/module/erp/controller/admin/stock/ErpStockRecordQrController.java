package cn.iocoder.yudao.module.erp.controller.admin.stock;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockRecordQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockRecordQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockRecordQrSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockQrDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpWarehouseDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.warehouse.WarehouseLocationDO;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import cn.iocoder.yudao.module.erp.service.stock.ErpWarehouseService;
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
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;

import cn.iocoder.yudao.module.erp.dal.dataobject.stockrecordqr.ErpStockRecordQrDO;
import cn.iocoder.yudao.module.erp.service.stock.ErpStockRecordQrService;

@Tag(name = "管理后台 - ERP 产品库存明细二维码")
@RestController
@RequestMapping("/erp/stock-record-qr")
@Validated
public class ErpStockRecordQrController {

    @Resource
    private ErpStockRecordQrService stockRecordQrService;
    @Resource
    private ErpProductService productService;
    @Resource
    private ErpWarehouseService warehouseService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 产品库存明细二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-record-qr:create')")
    public CommonResult<Long> createStockRecordQr(@Valid @RequestBody ErpStockRecordQrSaveReqVO createReqVO) {
        return success(stockRecordQrService.createStockRecordQr(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 产品库存明细二维码")
    @PreAuthorize("@ss.hasPermission('erp:stock-record-qr:update')")
    public CommonResult<Boolean> updateStockRecordQr(@Valid @RequestBody ErpStockRecordQrSaveReqVO updateReqVO) {
        stockRecordQrService.updateStockRecordQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 产品库存明细二维码")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:stock-record-qr:delete')")
    public CommonResult<Boolean> deleteStockRecordQr(@RequestParam("id") Long id) {
        stockRecordQrService.deleteStockRecordQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 产品库存明细二维码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:stock-record-qr:query')")
    public CommonResult<ErpStockRecordQrRespVO> getStockRecordQr(@RequestParam("id") Long id) {
        ErpStockRecordQrDO stockRecordQr = stockRecordQrService.getStockRecordQr(id);
        return success(BeanUtils.toBean(stockRecordQr, ErpStockRecordQrRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 产品库存明细二维码分页")
    @PreAuthorize("@ss.hasPermission('erp:stock-record-qr:query')")
    public CommonResult<PageResult<ErpStockRecordQrRespVO>> getStockRecordQrPage(@Valid ErpStockRecordQrPageReqVO pageReqVO) {
        PageResult<ErpStockRecordQrDO> pageResult = stockRecordQrService.getStockRecordQrPage(pageReqVO);
        return success(buildStockRecordQrVOPageResult(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 产品库存明细二维码 Excel")
    @PreAuthorize("@ss.hasPermission('erp:stock-record-qr:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStockRecordQrExcel(@Valid ErpStockRecordQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpStockRecordQrDO> list = stockRecordQrService.getStockRecordQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 产品库存明细二维码.xls", "数据", ErpStockRecordQrRespVO.class,
                        BeanUtils.toBean(list, ErpStockRecordQrRespVO.class));
    }

    private PageResult<ErpStockRecordQrRespVO> buildStockRecordQrVOPageResult(PageResult<ErpStockRecordQrDO> pageResult) {
        if (CollUtil.isEmpty(pageResult.getList())) {
            return PageResult.empty(pageResult.getTotal());
        }
        Map<Long, ErpProductRespVO> productMap = productService.getProductVOMap(
                convertSet(pageResult.getList(), ErpStockRecordQrDO::getProductId));
        Map<Long, ErpWarehouseDO> warehouseMap = warehouseService.getWarehouseMap(
                convertSet(pageResult.getList(), ErpStockRecordQrDO::getWarehouseId));
        Map<Long, WarehouseLocationDO> warehouseLocationMap = warehouseService.getWarehouseLocationMap(pageResult.getList().stream().map(ErpStockRecordQrDO::getWarehouseLocationId).toList());
        return BeanUtils.toBean(pageResult, ErpStockRecordQrRespVO.class, stockRecordQr -> {
            MapUtils.findAndThen(productMap, stockRecordQr.getProductId(), product -> stockRecordQr.setProductName(product.getName()));
            MapUtils.findAndThen(warehouseMap, stockRecordQr.getWarehouseId(), warehouse -> stockRecordQr.setWarehouseName(warehouse.getName()));
            MapUtils.findAndThen(warehouseLocationMap, stockRecordQr.getWarehouseLocationId(), warehouseLocation -> stockRecordQr.setWarehouseLocationName(warehouseLocation.getName()));
        });
    }
}