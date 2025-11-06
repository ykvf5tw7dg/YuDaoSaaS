package cn.iocoder.yudao.module.note.controller.admin.publishconfig;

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

import cn.iocoder.yudao.module.note.controller.admin.publishconfig.vo.*;
import cn.iocoder.yudao.module.note.dal.dataobject.publishconfig.PublishConfigDO;
import cn.iocoder.yudao.module.note.service.publishconfig.PublishConfigService;

@Tag(name = "管理后台 - 发布配置")
@RestController
@RequestMapping("/note/publish-config")
@Validated
public class PublishConfigController {

    @Resource
    private PublishConfigService publishConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建发布配置")
    @PreAuthorize("@ss.hasPermission('note:publish-config:create')")
    public CommonResult<Long> createPublishConfig(@Valid @RequestBody PublishConfigSaveReqVO createReqVO) {
        return success(publishConfigService.createPublishConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新发布配置")
    @PreAuthorize("@ss.hasPermission('note:publish-config:update')")
    public CommonResult<Boolean> updatePublishConfig(@Valid @RequestBody PublishConfigSaveReqVO updateReqVO) {
        publishConfigService.updatePublishConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除发布配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('note:publish-config:delete')")
    public CommonResult<Boolean> deletePublishConfig(@RequestParam("id") Long id) {
        publishConfigService.deletePublishConfig(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除发布配置")
                @PreAuthorize("@ss.hasPermission('note:publish-config:delete')")
    public CommonResult<Boolean> deletePublishConfigList(@RequestParam("ids") List<Long> ids) {
        publishConfigService.deletePublishConfigListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得发布配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('note:publish-config:query')")
    public CommonResult<PublishConfigRespVO> getPublishConfig(@RequestParam("id") Long id) {
        PublishConfigDO publishConfig = publishConfigService.getPublishConfig(id);
        return success(BeanUtils.toBean(publishConfig, PublishConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得发布配置分页")
    @PreAuthorize("@ss.hasPermission('note:publish-config:query')")
    public CommonResult<PageResult<PublishConfigRespVO>> getPublishConfigPage(@Valid PublishConfigPageReqVO pageReqVO) {
        PageResult<PublishConfigDO> pageResult = publishConfigService.getPublishConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PublishConfigRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得发布配置分页")
    @PreAuthorize("@ss.hasPermission('note:publish-config:query')")
    public CommonResult<List<PublishConfigRespVO>> getPublishConfigList(@Valid PublishConfigPageReqVO listReqVO) {
        listReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        PageResult<PublishConfigDO> pageResult = publishConfigService.getPublishConfigPage(listReqVO);
        return success(BeanUtils.toBean(pageResult.getList(), PublishConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出发布配置 Excel")
    @PreAuthorize("@ss.hasPermission('note:publish-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPublishConfigExcel(@Valid PublishConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PublishConfigDO> list = publishConfigService.getPublishConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "发布配置.xls", "数据", PublishConfigRespVO.class,
                        BeanUtils.toBean(list, PublishConfigRespVO.class));
    }

}