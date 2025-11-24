package cn.iocoder.yudao.module.system.controller.admin.webhook;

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

import cn.iocoder.yudao.module.system.controller.admin.webhook.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.webhook.WebhookDO;
import cn.iocoder.yudao.module.system.service.webhook.WebhookService;

@Tag(name = "管理后台 - webhook")
@RestController
@RequestMapping("/system/webhook")
@Validated
public class WebhookController {

    @Resource
    private WebhookService webhookService;

    @PostMapping("/create")
    @Operation(summary = "创建webhook")
    @PreAuthorize("@ss.hasPermission('system:webhook:create')")
    public CommonResult<Long> createWebhook(@Valid @RequestBody WebhookSaveReqVO createReqVO) {
        return success(webhookService.createWebhook(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新webhook")
    @PreAuthorize("@ss.hasPermission('system:webhook:update')")
    public CommonResult<Boolean> updateWebhook(@Valid @RequestBody WebhookSaveReqVO updateReqVO) {
        webhookService.updateWebhook(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除webhook")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:webhook:delete')")
    public CommonResult<Boolean> deleteWebhook(@RequestParam("id") Long id) {
        webhookService.deleteWebhook(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除webhook")
                @PreAuthorize("@ss.hasPermission('system:webhook:delete')")
    public CommonResult<Boolean> deleteWebhookList(@RequestParam("ids") List<Long> ids) {
        webhookService.deleteWebhookListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得webhook")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:webhook:query')")
    public CommonResult<WebhookRespVO> getWebhook(@RequestParam("id") Long id) {
        WebhookDO webhook = webhookService.getWebhook(id);
        return success(BeanUtils.toBean(webhook, WebhookRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得webhook分页")
    @PreAuthorize("@ss.hasPermission('system:webhook:query')")
    public CommonResult<PageResult<WebhookRespVO>> getWebhookPage(@Valid WebhookPageReqVO pageReqVO) {
        PageResult<WebhookDO> pageResult = webhookService.getWebhookPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, WebhookRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出webhook Excel")
    @PreAuthorize("@ss.hasPermission('system:webhook:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportWebhookExcel(@Valid WebhookPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<WebhookDO> list = webhookService.getWebhookPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "webhook.xls", "数据", WebhookRespVO.class,
                        BeanUtils.toBean(list, WebhookRespVO.class));
    }

}