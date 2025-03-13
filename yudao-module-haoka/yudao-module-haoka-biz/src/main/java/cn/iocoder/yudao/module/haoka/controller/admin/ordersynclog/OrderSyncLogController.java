package cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog;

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

import cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.ordersynclog.OrderSyncLogDO;
import cn.iocoder.yudao.module.haoka.service.ordersynclog.OrderSyncLogService;

@Tag(name = "管理后台 - 抓单记录")
@RestController
@RequestMapping("/haoka/order-sync-log")
@Validated
public class OrderSyncLogController {

    @Resource
    private OrderSyncLogService orderSyncLogService;

    @PostMapping("/create")
    @Operation(summary = "创建抓单记录")
    @PreAuthorize("@ss.hasPermission('haoka:order-sync-log:create')")
    public CommonResult<Long> createOrderSyncLog(@Valid @RequestBody OrderSyncLogSaveReqVO createReqVO) {
        return success(orderSyncLogService.createOrderSyncLog(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新抓单记录")
    @PreAuthorize("@ss.hasPermission('haoka:order-sync-log:update')")
    public CommonResult<Boolean> updateOrderSyncLog(@Valid @RequestBody OrderSyncLogSaveReqVO updateReqVO) {
        orderSyncLogService.updateOrderSyncLog(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除抓单记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('haoka:order-sync-log:delete')")
    public CommonResult<Boolean> deleteOrderSyncLog(@RequestParam("id") Long id) {
        orderSyncLogService.deleteOrderSyncLog(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得抓单记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('haoka:order-sync-log:query')")
    public CommonResult<OrderSyncLogRespVO> getOrderSyncLog(@RequestParam("id") Long id) {
        OrderSyncLogDO orderSyncLog = orderSyncLogService.getOrderSyncLog(id);
        return success(BeanUtils.toBean(orderSyncLog, OrderSyncLogRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得抓单记录分页")
    @PreAuthorize("@ss.hasPermission('haoka:order-sync-log:query')")
    public CommonResult<PageResult<OrderSyncLogRespVO>> getOrderSyncLogPage(@Valid OrderSyncLogPageReqVO pageReqVO) {
        PageResult<OrderSyncLogDO> pageResult = orderSyncLogService.getOrderSyncLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OrderSyncLogRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出抓单记录 Excel")
    @PreAuthorize("@ss.hasPermission('haoka:order-sync-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOrderSyncLogExcel(@Valid OrderSyncLogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OrderSyncLogDO> list = orderSyncLogService.getOrderSyncLogPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "抓单记录.xls", "数据", OrderSyncLogRespVO.class,
                        BeanUtils.toBean(list, OrderSyncLogRespVO.class));
    }

}