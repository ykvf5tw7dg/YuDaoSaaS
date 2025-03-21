package cn.iocoder.yudao.module.crm.controller.admin.visitor;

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

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorDO;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorService;

@Tag(name = "管理后台 - CRM 访客")
@RestController
@RequestMapping("/crm/visitor")
@Validated
public class CrmVisitorController {

    @Resource
    private CrmVisitorService visitorService;

    @PostMapping("/change-status")
    @Operation(summary = "状态变更CRM 访客")
    @PreAuthorize("@ss.hasPermission('crm:visitor:update-status')")
    public CommonResult<Boolean> submitVisitor(@Valid @RequestBody CrmVisitorChangeStatusReqVO changeStatusReqVO) {
        return success(visitorService.changeStatus(changeStatusReqVO));
    }

    @PostMapping("/create")
    @Operation(summary = "创建CRM 访客")
    @PreAuthorize("@ss.hasPermission('crm:visitor:create')")
    public CommonResult<Long> createVisitor(@Valid @RequestBody CrmVisitorSaveReqVO createReqVO) {
        return success(visitorService.createVisitor(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新CRM 访客")
    @PreAuthorize("@ss.hasPermission('crm:visitor:update')")
    public CommonResult<Boolean> updateVisitor(@Valid @RequestBody CrmVisitorSaveReqVO updateReqVO) {
        visitorService.updateVisitor(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除CRM 访客")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:visitor:delete')")
    public CommonResult<Boolean> deleteVisitor(@RequestParam("id") Long id) {
        visitorService.deleteVisitor(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得CRM 访客")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:visitor:query')")
    public CommonResult<CrmVisitorRespVO> getVisitor(@RequestParam("id") Long id) {
        CrmVisitorDO visitor = visitorService.getVisitor(id);
        return success(BeanUtils.toBean(visitor, CrmVisitorRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得CRM 访客分页")
    @PreAuthorize("@ss.hasPermission('crm:visitor:query')")
    public CommonResult<PageResult<CrmVisitorRespVO>> getVisitorPage(@Valid CrmVisitorPageReqVO pageReqVO) {
        PageResult<CrmVisitorDO> pageResult = visitorService.getVisitorPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CrmVisitorRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出CRM 访客 Excel")
    @PreAuthorize("@ss.hasPermission('crm:visitor:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVisitorExcel(@Valid CrmVisitorPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CrmVisitorDO> list = visitorService.getVisitorPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "CRM 访客.xls", "数据", CrmVisitorRespVO.class,
                        BeanUtils.toBean(list, CrmVisitorRespVO.class));
    }

}