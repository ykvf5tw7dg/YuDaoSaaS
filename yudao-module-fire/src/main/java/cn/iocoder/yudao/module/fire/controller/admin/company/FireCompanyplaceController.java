package cn.iocoder.yudao.module.fire.controller.admin.company;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.place.CompanyPlacePageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.place.CompanyPlaceRespVO;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.place.CompanyPlaceSaveReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyPlaceDO;
import cn.iocoder.yudao.module.fire.service.company.CompanyPlaceService;
import cn.iocoder.yudao.module.fire.service.company.CompanyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "消防管理 - 场所")
@RestController
@RequestMapping("/fire/companyplace")
@Validated
public class FireCompanyplaceController {

    @Resource
    private CompanyPlaceService companyPlaceService;
    @Resource
    private CompanyService companyService;

    @PostMapping("/create")
    @Operation(summary = "创建场所")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:create')")
    public CommonResult<Long> createCompanyplace(@Valid @RequestBody CompanyPlaceSaveReqVO createReqVO) {
        return success(companyPlaceService.createCompanyPlace(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新场所")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:update')")
    public CommonResult<Boolean> updateCompanyplace(@Valid @RequestBody CompanyPlaceSaveReqVO updateReqVO) {
        companyPlaceService.updateCompanyPlace(updateReqVO);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得场所")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:companyplace:query')")
    public CommonResult<CompanyPlaceRespVO> getCompanyplace(@RequestParam("id") Long id) {
        CompanyPlaceDO place = companyPlaceService.getCompanyPlace(id);
        CompanyPlaceRespVO respVO = BeanUtils.toBean(place, CompanyPlaceRespVO.class);
        if (place != null) {
            CompanyDO company = companyService.getCompany(place.getCompanyId());
            if (company != null) {
                respVO.setCompanyName(company.getName());
            }
        }
        return success(respVO);
    }

    @GetMapping("/page")
    @Operation(summary = "获得场所分页")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:query')")
    public CommonResult<PageResult<CompanyPlaceRespVO>> getCompanyplacePage(@Valid CompanyPlacePageReqVO pageVO) {
        PageResult<CompanyPlaceDO> pageResult = companyPlaceService.getCompanyPlacePage(pageVO);
        PageResult<CompanyPlaceRespVO> voPageResult = BeanUtils.toBean(pageResult, CompanyPlaceRespVO.class);
        if (voPageResult.getList() != null) {
            voPageResult.getList().forEach(vo -> {
                CompanyDO company = companyService.getCompany(vo.getCompanyId());
                if (company != null) {
                    vo.setCompanyName(company.getName());
                }
            });
        }
        return success(voPageResult);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除场所")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:companyplace:delete')")
    public CommonResult<Boolean> deleteCompanyplace(@RequestParam("id") Long id) {
        companyPlaceService.deleteCompanyPlace(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除场所")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:delete')")
    public CommonResult<Boolean> deleteCompanyplaceList(@RequestParam("ids") List<Long> ids) {
        ids.forEach(companyPlaceService::deleteCompanyPlace);
        return success(true);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出场所 Excel")
    @PreAuthorize("@ss.hasPermission('fire:companyplace:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCompanyplaceExcel(@Valid CompanyPlacePageReqVO exportReqVO,
                                        @RequestParam(value = "ids", required = false) List<Long> ids,
                                        HttpServletResponse response) throws IOException {
        // 勾选了行：按勾选的 id 导出；否则按查询条件导出
        List<CompanyPlaceDO> placeList;
        if (ids != null && !ids.isEmpty()) {
            placeList = companyPlaceService.getCompanyPlaceListByIds(ids);
        } else {
            exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
            placeList = companyPlaceService.getCompanyPlacePage(exportReqVO).getList();
        }
        List<CompanyPlaceRespVO> list = BeanUtils.toBean(placeList, CompanyPlaceRespVO.class);
        list.forEach(vo -> {
            CompanyDO company = companyService.getCompany(vo.getCompanyId());
            if (company != null) {
                vo.setCompanyName(company.getName());
            }
        });
        ExcelUtils.write(response, "场所.xls", "数据", CompanyPlaceRespVO.class, list);
    }

}
