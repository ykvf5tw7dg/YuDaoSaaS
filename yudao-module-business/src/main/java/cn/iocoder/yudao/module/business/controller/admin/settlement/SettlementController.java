package cn.iocoder.yudao.module.business.controller.admin.settlement;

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

import cn.iocoder.yudao.module.business.controller.admin.order.vo.OrderPageReqVO;
import cn.iocoder.yudao.module.business.controller.admin.order.vo.OrderRespVO;
import cn.iocoder.yudao.module.business.controller.admin.settlement.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.settlement.SettlementDO;
import cn.iocoder.yudao.module.business.service.settlement.SettlementService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Tag(name = "管理后台 - 结算")
@RestController
@RequestMapping("/business/settlement")
@Validated
public class SettlementController {

    @Resource
    private SettlementService settlementService;

    @GetMapping("/create")
    @Operation(summary = "创建结算")
    @PreAuthorize("@ss.hasPermission('business:settlement:create')")
    public CommonResult<Long> createSettlement(@Valid OrderPageReqVO createReqVO) {
        return success(settlementService.createSettlement(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新结算")
    @PreAuthorize("@ss.hasPermission('business:settlement:update')")
    public CommonResult<Boolean> updateSettlement(@Valid @RequestBody SettlementSaveReqVO updateReqVO) {
        settlementService.updateSettlement(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除结算")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('business:settlement:delete')")
    public CommonResult<Boolean> deleteSettlement(@RequestParam("id") Long id) {
        settlementService.deleteSettlement(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除结算")
                @PreAuthorize("@ss.hasPermission('business:settlement:delete')")
    public CommonResult<Boolean> deleteSettlementList(@RequestParam("ids") List<Long> ids) {
        settlementService.deleteSettlementListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得结算")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:settlement:query')")
    public CommonResult<SettlementRespVO> getSettlement(@RequestParam("id") Long id) {
        SettlementDO settlement = settlementService.getSettlement(id);
        return success(BeanUtils.toBean(settlement, SettlementRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得结算分页")
    @PreAuthorize("@ss.hasPermission('business:settlement:query')")
    public CommonResult<PageResult<SettlementRespVO>> getSettlementPage(@Valid SettlementPageReqVO pageReqVO) {
        PageResult<SettlementDO> pageResult = settlementService.getSettlementPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SettlementRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出结算 Excel")
    @PreAuthorize("@ss.hasPermission('business:settlement:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSettlementExcel(@Valid SettlementPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SettlementDO> list = settlementService.getSettlementPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "结算.xls", "数据", SettlementRespVO.class,
                        BeanUtils.toBean(list, SettlementRespVO.class));
    }

    @GetMapping("/detail")
    @Operation(summary = "获得结算详情")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:settlement:query')")
    public CommonResult<SettlementDetailVO> getSettlementDetail(@RequestParam("id") Long id) {
        return success(settlementService.getSettlementDetail(id));
    }


    @PostMapping("/settlement")
    @Operation(summary = "结算")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:settlement:settlement')")
    public CommonResult<Boolean> settlement(@RequestParam("id") Long id) {
        settlementService.settlement(id);
        return success(true);
    }

    @GetMapping("/refund-stat")
    @Operation(summary = "获得结算退款统计")
    @Parameter(name = "shopId", description = "店铺id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:settlement:query')")
    public CommonResult<SettlementRefundStatRespVO> getSettlementRefundStat(@RequestParam("shopId") Long shopId) {
        return success(settlementService.getSettlementRefundStat(shopId));
    }


    @PostMapping("/refund-mark")
    @Operation(summary = "标记退款")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:settlement:refund-mark')")
    public CommonResult<Boolean> refundMark(@RequestBody List<Long> orderItemIds) {
        settlementService.refundMark(orderItemIds);
        return success(true);
    }
    
    @GetMapping("/order")
    @Operation(summary = "获得结算单中的订单")
    @Parameter(name = "settlementId", description = "结算单id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:settlement:query')")
    public CommonResult<List<OrderRespVO>> getSettlementOrder(@RequestParam("settlementId") Long settlementId) {
        return success(settlementService.getSettlementOrder(settlementId));
    }

}