package cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog;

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
import java.util.concurrent.ExecutionException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orderoperatelog.OrderOperateLogDO;
import cn.iocoder.yudao.module.haoka.service.orderoperatelog.OrderOperateLogService;

@Tag(name = "管理后台 - 订单操作日志")
@RestController
@RequestMapping("/haoka/order-operate-log")
@Validated
public class OrderOperateLogController {

    @Resource
    private OrderOperateLogService orderOperateLogService;

    @PostMapping("/create")
    @Operation(summary = "创建订单操作日志")
    @PreAuthorize("@ss.hasPermission('haoka:order-operate-log:create')")
    public CommonResult<Long> createOrderOperateLog(@Valid @RequestBody OrderOperateLogSaveReqVO createReqVO) throws ExecutionException, InterruptedException {

        return success( orderOperateLogService.createOrderOperateLog(createReqVO).get());
    }

    @PutMapping("/update")
    @Operation(summary = "更新订单操作日志")
    @PreAuthorize("@ss.hasPermission('haoka:order-operate-log:update')")
    public CommonResult<Boolean> updateOrderOperateLog(@Valid @RequestBody OrderOperateLogSaveReqVO updateReqVO) {
        orderOperateLogService.updateOrderOperateLog(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除订单操作日志")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('haoka:order-operate-log:delete')")
    public CommonResult<Boolean> deleteOrderOperateLog(@RequestParam("id") Long id) {
        orderOperateLogService.deleteOrderOperateLog(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得订单操作日志")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('haoka:order-operate-log:query')")
    public CommonResult<OrderOperateLogRespVO> getOrderOperateLog(@RequestParam("id") Long id) {
        OrderOperateLogDO orderOperateLog = orderOperateLogService.getOrderOperateLog(id);
        return success(BeanUtils.toBean(orderOperateLog, OrderOperateLogRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得订单操作日志分页")
    @PreAuthorize("@ss.hasPermission('haoka:order-operate-log:query')")
    public CommonResult<PageResult<OrderOperateLogRespVO>> getOrderOperateLogPage(@Valid OrderOperateLogPageReqVO pageReqVO) {
        PageResult<OrderOperateLogDO> pageResult = orderOperateLogService.getOrderOperateLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OrderOperateLogRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出订单操作日志 Excel")
    @PreAuthorize("@ss.hasPermission('haoka:order-operate-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOrderOperateLogExcel(@Valid OrderOperateLogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OrderOperateLogDO> list = orderOperateLogService.getOrderOperateLogPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "订单操作日志.xls", "数据", OrderOperateLogRespVO.class,
                        BeanUtils.toBean(list, OrderOperateLogRespVO.class));
    }

}
