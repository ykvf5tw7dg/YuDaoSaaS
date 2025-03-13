package cn.iocoder.yudao.module.haoka.controller.admin.smstask;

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

import cn.iocoder.yudao.module.haoka.controller.admin.smstask.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.smstask.SmsTaskDO;
import cn.iocoder.yudao.module.haoka.service.smstask.SmsTaskService;

@Tag(name = "管理后台 - 短信任务")
@RestController
@RequestMapping("/haoka/sms-task")
@Validated
public class SmsTaskController {

    @Resource
    private SmsTaskService smsTaskService;

    @PostMapping("/create")
    @Operation(summary = "创建短信任务")
    @PreAuthorize("@ss.hasPermission('haoka:sms-task:create')")
    public CommonResult<Long> createSmsTask(@Valid @RequestBody SmsTaskSaveReqVO createReqVO) {
        return success(smsTaskService.createSmsTask(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新短信任务")
    @PreAuthorize("@ss.hasPermission('haoka:sms-task:update')")
    public CommonResult<Boolean> updateSmsTask(@Valid @RequestBody SmsTaskSaveReqVO updateReqVO) {
        smsTaskService.updateSmsTask(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除短信任务")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('haoka:sms-task:delete')")
    public CommonResult<Boolean> deleteSmsTask(@RequestParam("id") Long id) {
        smsTaskService.deleteSmsTask(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得短信任务")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('haoka:sms-task:query')")
    public CommonResult<SmsTaskRespVO> getSmsTask(@RequestParam("id") Long id) {
        SmsTaskDO smsTask = smsTaskService.getSmsTask(id);
        return success(BeanUtils.toBean(smsTask, SmsTaskRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得短信任务分页")
    @PreAuthorize("@ss.hasPermission('haoka:sms-task:query')")
    public CommonResult<PageResult<SmsTaskRespVO>> getSmsTaskPage(@Valid SmsTaskPageReqVO pageReqVO) {
        PageResult<SmsTaskDO> pageResult = smsTaskService.getSmsTaskPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SmsTaskRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出短信任务 Excel")
    @PreAuthorize("@ss.hasPermission('haoka:sms-task:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSmsTaskExcel(@Valid SmsTaskPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SmsTaskDO> list = smsTaskService.getSmsTaskPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "短信任务.xls", "数据", SmsTaskRespVO.class,
                        BeanUtils.toBean(list, SmsTaskRespVO.class));
    }

}