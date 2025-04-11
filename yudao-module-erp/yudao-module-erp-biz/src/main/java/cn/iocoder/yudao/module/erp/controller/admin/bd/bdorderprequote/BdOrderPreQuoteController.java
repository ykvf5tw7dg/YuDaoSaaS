package cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.enums.erp.BdOrderPreQuoteStatusEnum;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpSupplierDO;
import cn.iocoder.yudao.module.erp.service.purchase.ErpSupplierService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import java.util.*;
import java.io.IOException;
import java.util.stream.Collectors;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.error;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.BD_ORDER_PRE_QUOTE_CANCEL_REMARK_NOT_NULL;

import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.BdOrderPreQuoteDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import cn.iocoder.yudao.module.erp.service.bd.bdorderprequote.BdOrderPreQuoteService;

@Tag(name = "管理后台 - erp商务预报价")
@RestController
@RequestMapping("/erp/bd-order-pre-quote")
@Validated
public class BdOrderPreQuoteController {

    @Resource
    private BdOrderPreQuoteService bdOrderPreQuoteService;

    @Resource
    private ErpSupplierService supplierService;

    /**
     * 更新erp商务预报价-状态
     * @param updateReqVO
     * @return
     */
    @PutMapping("/update-status")
    @Operation(summary = "更新erp商务预报价-状态")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:update')")
    public CommonResult<Boolean> updateBdOrderPreQuoteStatus(@Valid @RequestBody BdOrderPreQuoteUpdateStatusReqVO updateReqVO) {
        if (updateReqVO.getOrderStatusId().equals(BdOrderPreQuoteStatusEnum.CANCEL.getValue())&& StrUtil.isBlank(updateReqVO.getCancelRemark())) {
            throw exception(BD_ORDER_PRE_QUOTE_CANCEL_REMARK_NOT_NULL);
        }
        bdOrderPreQuoteService.updateBdOrderPreQuoteStatus(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-expedited-if-win")
    @Operation(summary = "更新erp商务预报价-加急-中标状态")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:update')")
    public CommonResult<Boolean> updateBdOrderPreQuoteExpeditedIfWin(@Valid @RequestBody BdOrderPreQuoteExpeditedIfWinReqVO updateReqVO) {
        if(updateReqVO.getExpedited() == null && updateReqVO.getIfWin() == null){
            return success(false);
        }
        bdOrderPreQuoteService.updateBdOrderPreQuoteExpeditedIfWin(updateReqVO);
        return success(true);
    }

    @PostMapping("/create")
    @Operation(summary = "创建erp商务预报价")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:create')")
    public CommonResult<String> createBdOrderPreQuote(@Valid @RequestBody BdOrderPreQuoteSaveReqVO createReqVO) {
        return success(bdOrderPreQuoteService.createBdOrderPreQuote(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新erp商务预报价")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:update')")
    public CommonResult<Boolean> updateBdOrderPreQuote(@Valid @RequestBody BdOrderPreQuoteSaveReqVO updateReqVO) {
        bdOrderPreQuoteService.updateBdOrderPreQuote(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除erp商务预报价")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:delete')")
    public CommonResult<Boolean> deleteBdOrderPreQuote(@RequestParam("id") String id) {
        bdOrderPreQuoteService.deleteBdOrderPreQuote(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得erp商务预报价")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:query')")
    public CommonResult<BdOrderPreQuoteRespVO> getBdOrderPreQuote(@RequestParam("id") String id) {
        BdOrderPreQuoteDO bdOrderPreQuote = bdOrderPreQuoteService.getBdOrderPreQuote(id);
        return success(BeanUtils.toBean(bdOrderPreQuote, BdOrderPreQuoteRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得erp商务预报价分页")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:query')")
    public CommonResult<PageResult<BdOrderPreQuoteRespVO>> getBdOrderPreQuotePage(@Valid BdOrderPreQuotePageReqVO pageReqVO) {
        PageResult<BdOrderPreQuoteDO> pageResult = bdOrderPreQuoteService.getBdOrderPreQuotePage(pageReqVO);
        if(CollUtil.isEmpty(pageResult.getList())){
            return success(PageResult.empty(pageResult.getTotal()));
        }
        List<BdOrderPreQuoteDO> bdOrderPreQuoteDOS = pageResult.getList();
        // 补充供应商名称
        Set<Long> supplierIds = bdOrderPreQuoteDOS.stream().map(BdOrderPreQuoteDO::getSupplierId).collect(Collectors.toSet());
        Map<Long, ErpSupplierDO> supplierMap =
                supplierService.getSupplierMap(supplierIds);
        PageResult<BdOrderPreQuoteRespVO> quoteRespVOPageResult = BeanUtils.toBean(pageResult, BdOrderPreQuoteRespVO.class);
        List<BdOrderPreQuoteRespVO> quoteRespVOPageResultList = quoteRespVOPageResult.getList();
        quoteRespVOPageResultList.forEach(quoteRespVO -> {
            ErpSupplierDO supplierDO = supplierMap.get(quoteRespVO.getSupplierId());
            if(supplierDO != null){
                quoteRespVO.setSupplierName(supplierDO.getName());
            }
        });

        return success(quoteRespVOPageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出erp商务预报价 Excel")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportBdOrderPreQuoteExcel(@Valid BdOrderPreQuotePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BdOrderPreQuoteDO> list = bdOrderPreQuoteService.getBdOrderPreQuotePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "erp商务预报价.xls", "数据", BdOrderPreQuoteRespVO.class,
                        BeanUtils.toBean(list, BdOrderPreQuoteRespVO.class));
    }
    @PutMapping("/update-pick")
    @Operation(summary = "更新erp商务预报价 接单人")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:update')")
    public CommonResult<Boolean> updatePickUser(@RequestBody BdOrderPreQuoteSaveReqVO updateReqVO) {
        bdOrderPreQuoteService.updatePickUser(updateReqVO);
        return success(true);
    }

    // ==================== 子表（Erp单据文件） ====================

    @GetMapping("/order-file/list-by-order-id")
    @Operation(summary = "获得Erp单据文件列表")
    @Parameter(name = "orderId", description = "关联单号")
    @PreAuthorize("@ss.hasPermission('erp:bd-order-pre-quote:query')")
    public CommonResult<List<OrderFileDO>> getOrderFileListByOrderId(@RequestParam("orderId") String orderId) {
        return success(bdOrderPreQuoteService.getOrderFileListByOrderId(orderId));
    }

}