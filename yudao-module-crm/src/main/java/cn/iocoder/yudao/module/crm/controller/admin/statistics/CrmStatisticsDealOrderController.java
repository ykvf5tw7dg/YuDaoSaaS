package cn.iocoder.yudao.module.crm.controller.admin.statistics;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByCustomerRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByDateRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByUserRespVO;
import cn.iocoder.yudao.module.crm.service.statistics.CrmStatisticsDealOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - CRM 成交订单统计")
@RestController
@RequestMapping("/crm/statistics-deal-order")
@Validated
public class CrmStatisticsDealOrderController {

    @Resource
    private CrmStatisticsDealOrderService dealOrderService;

    @GetMapping("/get-summary-by-date")
    @Operation(summary = "成交订单按时间统计")
    @PreAuthorize("@ss.hasPermission('crm:statistics-deal-order:query')")
    public CommonResult<List<CrmStatisticsDealOrderSummaryByDateRespVO>> getSummaryByDate(
            @Valid CrmStatisticsDealOrderReqVO reqVO) {
        return success(dealOrderService.getDealOrderSummaryByDate(reqVO));
    }

    @GetMapping("/get-summary-by-customer")
    @Operation(summary = "成交订单按客户统计")
    @PreAuthorize("@ss.hasPermission('crm:statistics-deal-order:query')")
    public CommonResult<List<CrmStatisticsDealOrderSummaryByCustomerRespVO>> getSummaryByCustomer(
            @Valid CrmStatisticsDealOrderReqVO reqVO) {
        return success(dealOrderService.getDealOrderSummaryByCustomer(reqVO));
    }

    @GetMapping("/get-summary-by-user")
    @Operation(summary = "成交订单按销售人员统计")
    @PreAuthorize("@ss.hasPermission('crm:statistics-deal-order:query')")
    public CommonResult<List<CrmStatisticsDealOrderSummaryByUserRespVO>> getSummaryByUser(
            @Valid CrmStatisticsDealOrderReqVO reqVO) {
        return success(dealOrderService.getDealOrderSummaryByUser(reqVO));
    }

}
