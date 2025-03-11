package cn.iocoder.yudao.module.haoka.controller.admin.orders;

import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import jakarta.annotation.security.PermitAll;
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

import cn.iocoder.yudao.module.haoka.controller.admin.orders.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.service.orders.OrdersService;

@Tag(name = "管理后台 - 订单")
@RestController
@RequestMapping("/haoka/orders")
@Validated
public class OrdersController {

    @Resource
    private OrdersService ordersService;

    @PermitAll
    @PostMapping("/create")
    @Operation(summary = "创建订单")
    //@PreAuthorize("@ss.hasPermission('haoka:orders:create')")
    public CommonResult<Long> createOrders(@Valid @RequestBody OrdersSaveReqVO createReqVO) {
        TenantContextHolder.setTenantId(162L);
        return success(ordersService.createOrders(createReqVO));
    }

    @PostMapping("/reCreateOrder/{orderId}")
    @Operation(summary = "订单重提")
    // @PreAuthorize("@ss.hasPermission('haoka:orders:resubmit')")
    public CommonResult<Long> reCreateOrders(@NotNull  @PathVariable Long orderId) {
        return success(ordersService.reCreateOrder(orderId));
    }

    @PutMapping("/update")
    @Operation(summary = "更新订单")
    @PreAuthorize("@ss.hasPermission('haoka:orders:update')")
    public CommonResult<Boolean> updateOrders(@Valid @RequestBody OrdersSaveReqVO updateReqVO) {
        ordersService.updateOrders(updateReqVO);
        return success(true);
    }
    @PutMapping("/changeStatus")
    @Operation(summary = "强制修改订单提交状态")
    @PreAuthorize("@ss.hasPermission('haoka:orders:changeStatus')")
    public CommonResult<Boolean> changeStatus(@Valid @RequestBody OrdersSaveReqVO updateReqVO) {
        ordersService.changeStatus(updateReqVO);
        return success(true);
    }

    @PutMapping("/audit")
    @Operation(summary = "审核订单")
    @PreAuthorize("@ss.hasPermission('haoka:orders:audit')")
    public CommonResult<Boolean> auditOrders(@Valid @RequestBody OrdersSaveReqVO updateReqVO) {
        ordersService.auditOrders(updateReqVO);
        return success(true);
    }
    @PutMapping("/submit")
    @Operation(summary = "提交订单")
    @PreAuthorize("@ss.hasPermission('haoka:orders:submit')")
    public CommonResult<Boolean> submitOrders(@Valid @RequestBody OrdersSaveReqVO updateReqVO) {
        ordersService.submitOrders(updateReqVO);
        return success(true);
    }

    @PutMapping("/submitUpStreamStatus")
    @Operation(summary = "强制修改订单提交状态")
    @PreAuthorize("@ss.hasPermission('haoka:orders:submitUpStreamStatus')")
    public CommonResult<Boolean> submitUpStreamStatus(@Valid @RequestBody OrdersSaveReqVO updateReqVO) {
        ordersService.submitUpStreamStatus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除订单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('haoka:orders:delete')")
    public CommonResult<Boolean> deleteOrders(@RequestParam("id") Long id) {
        ordersService.deleteOrders(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('haoka:orders:query')")
    public CommonResult<OrdersRespVO> getOrders(@RequestParam("id") Long id) {
        OrdersDO orders = ordersService.getOrders(id);
        return success(BeanUtils.toBean(orders, OrdersRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得订单分页")
    @PreAuthorize("@ss.hasPermission('haoka:orders:query')")
    public CommonResult<PageResult<OrdersRespVO>> getOrdersPage(@Valid OrdersPageReqVO pageReqVO) {
        PageResult<OrdersDO> pageResult = ordersService.getOrdersPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OrdersRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出订单 Excel")
    @PreAuthorize("@ss.hasPermission('haoka:orders:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOrdersExcel(@Valid OrdersPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OrdersDO> list = ordersService.getOrdersPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "订单.xls", "数据", OrdersRespVO.class,
                        BeanUtils.toBean(list, OrdersRespVO.class));
    }

}
