package cn.iocoder.yudao.module.fire.controller.admin.companyplace;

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

import cn.iocoder.yudao.module.fire.controller.admin.companyplace.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.companyplace.CompanyplaceDO;
import cn.iocoder.yudao.module.fire.service.companyplace.CompanyplaceService;

@Tag(name = "管理后台 - 场所")
@RestController
@RequestMapping("/fire/companyplace")
@Validated
public class CompanyplaceController {

    @Resource
    private CompanyplaceService companyplaceService;

    @PostMapping("/create")
    @Operation(summary = "创建场所")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:create')")
    public CommonResult<Long> createCompanyplace(@Valid @RequestBody CompanyplaceSaveReqVO createReqVO) {
        return success(companyplaceService.createCompanyplace(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新场所")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:update')")
    public CommonResult<Boolean> updateCompanyplace(@Valid @RequestBody CompanyplaceSaveReqVO updateReqVO) {
        companyplaceService.updateCompanyplace(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除场所")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:companyplace:delete')")
    public CommonResult<Boolean> deleteCompanyplace(@RequestParam("id") Long id) {
        companyplaceService.deleteCompanyplace(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除场所")
                @PreAuthorize("@ss.hasPermission('fire:companyplace:delete')")
    public CommonResult<Boolean> deleteCompanyplaceList(@RequestParam("ids") List<Long> ids) {
        companyplaceService.deleteCompanyplaceListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得场所")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:query')")
    public CommonResult<CompanyplaceRespVO> getCompanyplace(@RequestParam("id") Long id) {
        CompanyplaceDO companyplace = companyplaceService.getCompanyplace(id);
        return success(BeanUtils.toBean(companyplace, CompanyplaceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得场所分页")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:query')")
    public CommonResult<PageResult<CompanyplaceRespVO>> getCompanyplacePage(@Valid CompanyplacePageReqVO pageReqVO) {
        PageResult<CompanyplaceDO> pageResult = companyplaceService.getCompanyplacePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CompanyplaceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出场所 Excel")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCompanyplaceExcel(@Valid CompanyplacePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyplaceDO> list = companyplaceService.getCompanyplacePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "场所.xls", "数据", CompanyplaceRespVO.class,
                        BeanUtils.toBean(list, CompanyplaceRespVO.class));
    }

}