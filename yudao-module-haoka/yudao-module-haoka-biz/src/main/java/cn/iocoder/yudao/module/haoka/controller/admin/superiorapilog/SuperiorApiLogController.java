package cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog;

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

import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapilog.SuperiorApiLogDO;
import cn.iocoder.yudao.module.haoka.service.superiorapilog.SuperiorApiLogService;

@Tag(name = "管理后台 - 订单接口记录")
@RestController
@RequestMapping("/haoka/superior-api-log")
@Validated
public class SuperiorApiLogController {

    @Resource
    private SuperiorApiLogService superiorApiLogService;

    @PostMapping("/create")
    @Operation(summary = "创建订单接口记录")
    @PreAuthorize("@ss.hasPermission('haoka:superior-api-log:create')")
    public CommonResult<Long> createSuperiorApiLog(@Valid @RequestBody SuperiorApiLogSaveReqVO createReqVO) {
        return success(superiorApiLogService.createSuperiorApiLog(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新订单接口记录")
    @PreAuthorize("@ss.hasPermission('haoka:superior-api-log:update')")
    public CommonResult<Boolean> updateSuperiorApiLog(@Valid @RequestBody SuperiorApiLogSaveReqVO updateReqVO) {
        superiorApiLogService.updateSuperiorApiLog(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除订单接口记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('haoka:superior-api-log:delete')")
    public CommonResult<Boolean> deleteSuperiorApiLog(@RequestParam("id") Long id) {
        superiorApiLogService.deleteSuperiorApiLog(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得订单接口记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('haoka:superior-api-log:query')")
    public CommonResult<SuperiorApiLogRespVO> getSuperiorApiLog(@RequestParam("id") Long id) {
        SuperiorApiLogDO superiorApiLog = superiorApiLogService.getSuperiorApiLog(id);
        return success(BeanUtils.toBean(superiorApiLog, SuperiorApiLogRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得订单接口记录分页")
    @PreAuthorize("@ss.hasPermission('haoka:superior-api-log:query')")
    public CommonResult<PageResult<SuperiorApiLogRespVO>> getSuperiorApiLogPage(@Valid SuperiorApiLogPageReqVO pageReqVO) {
        PageResult<SuperiorApiLogDO> pageResult = superiorApiLogService.getSuperiorApiLogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SuperiorApiLogRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出订单接口记录 Excel")
    @PreAuthorize("@ss.hasPermission('haoka:superior-api-log:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSuperiorApiLogExcel(@Valid SuperiorApiLogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SuperiorApiLogDO> list = superiorApiLogService.getSuperiorApiLogPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "订单接口记录.xls", "数据", SuperiorApiLogRespVO.class,
                        BeanUtils.toBean(list, SuperiorApiLogRespVO.class));
    }

}
