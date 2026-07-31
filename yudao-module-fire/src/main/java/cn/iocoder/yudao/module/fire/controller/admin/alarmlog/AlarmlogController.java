package cn.iocoder.yudao.module.fire.controller.admin.alarmlog;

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
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import cn.iocoder.yudao.module.fire.service.alarmlog.AlarmlogService;

@Tag(name = "管理后台 - 报警日志")
@RestController
@RequestMapping("/fire/alarmlog")
@Validated
public class AlarmlogController {

    @Resource
    private AlarmlogService alarmlogService;

    @PostMapping("/create")
    @Operation(summary = "创建报警日志")
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:create')")
    public CommonResult<Long> createAlarmlog(@Valid @RequestBody AlarmlogSaveReqVO createReqVO) {
        return success(alarmlogService.createAlarmlog(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新报警日志")
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:update')")
    public CommonResult<Boolean> updateAlarmlog(@Valid @RequestBody AlarmlogSaveReqVO updateReqVO) {
        alarmlogService.updateAlarmlog(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除报警日志")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:delete')")
    public CommonResult<Boolean> deleteAlarmlog(@RequestParam("id") Long id) {
        alarmlogService.deleteAlarmlog(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除报警日志")
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:delete')")
    public CommonResult<Boolean> deleteAlarmlogList(@RequestParam("ids") List<Long> ids) {
        alarmlogService.deleteAlarmlogListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得报警日志")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:query')")
    public CommonResult<AlarmlogRespVO> getAlarmlog(@RequestParam("id") Long id) {
        AlarmlogDO alarmlog = alarmlogService.getAlarmlog(id);
        return success(BeanUtils.toBean(alarmlog, AlarmlogRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得报警日志分页")
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:query')")
    public CommonResult<PageResult<AlarmlogRespVO>> getAlarmlogPage(@Valid AlarmlogPageReqVO pageReqVO) {
        PageResult<AlarmlogDO> pageResult = alarmlogService.getAlarmlogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AlarmlogRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出报警日志 Excel")
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAlarmlogExcel(@Valid AlarmlogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AlarmlogDO> list = alarmlogService.getAlarmlogPage(pageReqVO).getList();
        ExcelUtils.write(response, "报警日志.xls", "数据", AlarmlogRespVO.class,
                        BeanUtils.toBean(list, AlarmlogRespVO.class));
    }

    @PostMapping("/confirm")
    @Operation(summary = "消警")
    @Parameter(name = "id", description = "报警日志编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:update')")
    public CommonResult<Boolean> confirmAlarmlog(@RequestParam("id") Long id) {
        alarmlogService.confirmAlarmlog(id);
        return success(true);
    }

    @PostMapping("/handle")
    @Operation(summary = "人工确认（处置）报警")
    @PreAuthorize("@ss.hasPermission('fire:alarmlog:update')")
    public CommonResult<Boolean> handleAlarmlog(
            @RequestParam("id") Long id,
            @RequestParam("confirmResult") Integer confirmResult,
            @RequestParam(value = "remark", required = false) String remark) {
        String operator = SecurityFrameworkUtils.getLoginUserNickname();
        alarmlogService.handleAlarmlog(id, confirmResult, operator, remark);
        return success(true);
    }

}
