package cn.iocoder.yudao.module.business.controller.admin.order;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.framework.signature.core.annotation.ApiSignature;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.business.controller.admin.order.vo.*;
import cn.iocoder.yudao.module.business.controller.admin.orderitem.vo.OrderItemRespVO;
import cn.iocoder.yudao.module.business.dal.dataobject.order.OrderDO;
import cn.iocoder.yudao.module.business.dal.dataobject.orderitem.OrderItemDO;
import cn.iocoder.yudao.module.business.service.order.OrderService;
import cn.iocoder.yudao.module.business.service.orderitem.OrderItemService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.ORDER_BILL_OF_LADING_PARAM_ERROR;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;


@Tag(name = "管理后台 - 订单")
@RestController
@RequestMapping("/business/order")
@Validated
public class OrderController {

    @Resource
    private OrderService orderService;
    @Resource
    private OrderItemService orderItemService;

    @PostMapping("/create")
    @Operation(summary = "创建订单")
    @PreAuthorize("@ss.hasPermission('business:order:create')")
    public CommonResult<Long> createOrder(@Valid @RequestBody OrderSaveReqVO createReqVO) {
        return success(orderService.createOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新订单")
    @PreAuthorize("@ss.hasPermission('business:order:update')")
    public CommonResult<Boolean> updateOrder(@Valid @RequestBody OrderSaveReqVO updateReqVO) {
        orderService.updateOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除订单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('business:order:delete')")
    public CommonResult<Boolean> deleteOrder(@RequestParam("id") Long id) {
        orderService.deleteOrder(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除订单")
                @PreAuthorize("@ss.hasPermission('business:order:delete')")
    public CommonResult<Boolean> deleteOrderList(@RequestParam("ids") List<Long> ids) {
        orderService.deleteOrderListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:order:query')")
    public CommonResult<OrderRespVO> getOrder(@RequestParam("id") Long id) {
        OrderDO order = orderService.getOrder(id);
        return success(BeanUtils.toBean(order, OrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得订单分页")
    @PreAuthorize("@ss.hasPermission('business:order:query')")
    public CommonResult<PageResult<OrderRespVO>> getOrderPage(@Valid OrderPageReqVO pageReqVO) {
        
        PageResult<OrderDO> pageResult = orderService.getOrderPage(pageReqVO);
        if (pageResult.getList().isEmpty()) {
            return success(BeanUtils.toBean(pageResult, OrderRespVO.class));
        }
        List<OrderDO> orderList = pageResult.getList();
        List<Long> orderIds = orderList.stream().map(OrderDO::getId).collect(Collectors.toList());
        List<OrderItemDO> orderItemList = orderItemService.getOrderItemListByOrderIds(orderIds);
        Map<Long, List<OrderItemDO>> orderItemMap = orderItemList.stream().collect(Collectors.groupingBy(OrderItemDO::getOrderId));
        
        PageResult<OrderRespVO> orderRespVOList = BeanUtils.toBean(pageResult, OrderRespVO.class);

        for (OrderRespVO order : orderRespVOList.getList()) {
           List<OrderItemRespVO> orderItems = BeanUtils.toBean(orderItemMap.get(order.getId()), OrderItemRespVO.class);
           order.setOrderItems(orderItems);
        }

        return success(orderRespVOList);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出订单 Excel")
    @PreAuthorize("@ss.hasPermission('business:order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOrderExcel(@Valid OrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OrderDO> list = orderService.getOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "订单.xls", "数据", OrderRespVO.class,
                        BeanUtils.toBean(list, OrderRespVO.class));
    }


    @PostMapping("/sync")
    @Operation(summary = "同步订单")
    // @PermitAll
    // @ApiSignature(timeout = 30, timeUnit = TimeUnit.MINUTES)
    public CommonResult<Boolean> syncOrder(@RequestBody List<OrderSyncReqVO> syncReqVOList) {
        orderService.syncOrderList(syncReqVOList);
        return success(true);
    }


    @GetMapping("/sum")
    @Operation(summary = "获得订单统计")
    @PreAuthorize("@ss.hasPermission('business:order:query')")
    public CommonResult<OrderSumRespVO> getOrderSum(@Valid OrderPageReqVO pageReqVO) {
        return success(orderService.getOrderSum(pageReqVO));
    }

    @GetMapping("/get-ship-time-by-tid")
    @Operation(summary = "根据tid获取发货时间")
    // @PermitAll
    // @ApiSignature(timeout = 30, timeUnit = TimeUnit.MINUTES)
    public CommonResult<String> getShipTimeByTid(@RequestParam("tid") String tid) {
        return success(orderService.getShipTimeByTid(tid));
    }


    @GetMapping("/bill-of-lading")
    @Operation(summary = "获得提货单")
    @PreAuthorize("@ss.hasPermission('business:order:bill-of-lading')")
    public CommonResult<List<OrderBillOfLadingRespVO>> getBillOfLading(@Valid OrderPageReqVO pageReqVO) {
        // 检查至少要选择支付时间/创建时间/发货时间之一
        if ((pageReqVO.getPayTime() == null || pageReqVO.getPayTime().length == 0) 
            && (pageReqVO.getCreated() == null || pageReqVO.getCreated().length == 0) 
            && (pageReqVO.getShipTime() == null || pageReqVO.getShipTime().length == 0)) {
            throw exception(ORDER_BILL_OF_LADING_PARAM_ERROR);
        }
        return success(orderService.getBillOfLading(pageReqVO));
    }

}