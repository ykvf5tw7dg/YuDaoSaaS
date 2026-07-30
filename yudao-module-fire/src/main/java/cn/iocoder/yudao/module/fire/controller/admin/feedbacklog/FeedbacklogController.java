package cn.iocoder.yudao.module.fire.controller.admin.feedbacklog;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.*;
import cn.iocoder.yudao.module.fire.service.firelog.FireFeedbackLogService;

@Tag(name = "管理后台 - 反馈日志")
@RestController
@RequestMapping("/fire/feedbacklog")
@Validated
public class FeedbacklogController {

    @Resource
    private FireFeedbackLogService fireFeedbackLogService;

    @GetMapping("/page")
    @Operation(summary = "获得反馈日志分页")
    @PreAuthorize("@ss.hasPermission('fire:feedbacklog:query')")
    public CommonResult<PageResult<FireFeedbackLogRespVO>> getFeedbacklogPage(@Valid FireFeedbackLogPageReqVO pageReqVO) {
        return success(fireFeedbackLogService.getFeedbackLogPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出反馈日志 Excel")
    @PreAuthorize("@ss.hasPermission('fire:feedbacklog:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportFeedbacklogExcel(@Valid FireFeedbackLogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        fireFeedbackLogService.exportFeedbackLogExcel(pageReqVO, response);
    }

}
