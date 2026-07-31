package cn.iocoder.yudao.module.fire.controller.admin.feedbacklog;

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

import cn.iocoder.yudao.module.fire.controller.admin.feedbacklog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.feedbacklog.FeedbacklogDO;
import cn.iocoder.yudao.module.fire.service.feedbacklog.FeedbacklogService;

@Tag(name = "管理后台 - 反馈日志")
@RestController
@RequestMapping("/fire/feedbacklog")
@Validated
public class FeedbacklogController {

    @Resource
    private FeedbacklogService feedbacklogService;

    @PostMapping("/create")
    @Operation(summary = "创建反馈日志")
    @PreAuthorize("@ss.hasPermission('fire:feedbacklog:create')")
    public CommonResult<Long> createFeedbacklog(@Valid @RequestBody FeedbacklogSaveReqVO createReqVO) {
        return success(feedbacklogService.createFeedbacklog(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新反馈日志")
    @PreAuthorize("@ss.hasPermission('fire:feedbacklog:update')")
    public CommonResult<Boolean> updateFeedbacklog(@Valid @RequestBody FeedbacklogSaveReqVO updateReqVO) {
        feedbacklogService.updateFeedbacklog(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除反馈日志")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:feedbacklog:delete')")
    public CommonResult<Boolean> deleteFeedbacklog(@RequestParam("id") Long id) {
        feedbacklogService.deleteFeedbacklog(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除反馈日志")
    @PreAuthorize("@ss.hasPermission('fire:feedbacklog:delete')")
    public CommonResult<Boolean> deleteFeedbacklogList(@RequestParam("ids") List<Long> ids) {
        feedbacklogService.deleteFeedbacklogListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得反馈日志")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fire:feedbacklog:query')")
    public CommonResult<FeedbacklogRespVO> getFeedbacklog(@RequestParam("id") Long id) {
        FeedbacklogDO feedbacklog = feedbacklogService.getFeedbacklog(id);
        return success(BeanUtils.toBean(feedbacklog, FeedbacklogRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得反馈日志分页")
    @PreAuthorize("@ss.hasPermission('fire:feedbacklog:query')")
    public CommonResult<PageResult<FeedbacklogRespVO>> getFeedbacklogPage(@Valid FeedbacklogPageReqVO pageReqVO) {
        PageResult<FeedbacklogDO> pageResult = feedbacklogService.getFeedbacklogPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, FeedbacklogRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出反馈日志 Excel")
    @PreAuthorize("@ss.hasPermission('fire:feedbacklog:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportFeedbacklogExcel(@Valid FeedbacklogPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<FeedbacklogDO> list = feedbacklogService.getFeedbacklogPage(pageReqVO).getList();
        ExcelUtils.write(response, "反馈日志.xls", "数据", FeedbacklogRespVO.class,
                        BeanUtils.toBean(list, FeedbacklogRespVO.class));
    }

}
