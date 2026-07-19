//package cn.iocoder.yudao.module.fire.controller.admin.companyPlace;
//
//import cn.iocoder.yudao.framework.common.pojo.CommonResult;
//import cn.iocoder.yudao.framework.common.pojo.PageResult;
//import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
//import cn.iocoder.yudao.module.fire.controller.admin.companyPlace.vo.CompanyPlacePageReqVO;
//import cn.iocoder.yudao.module.fire.controller.admin.companyPlace.vo.CompanyPlaceRespVO;
//import cn.iocoder.yudao.module.fire.controller.admin.companyPlace.vo.CompanyPlaceSaveReqVO;
//import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
//import cn.iocoder.yudao.module.fire.dal.dataobject.companyPlace.CompanyPlaceDO;
//import cn.iocoder.yudao.module.fire.service.company.CompanyService;
//import cn.iocoder.yudao.module.fire.service.companyPlace.CompanyPlaceService;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.Parameter;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.annotation.Resource;
//import jakarta.validation.Valid;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//
//import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
//
//@Tag(name = "管理后台 - 场所")
//@RestController
//@RequestMapping("/system/company-place")
//@Validated
//public class CompanyPlaceController {
//
//    @Resource
//    private CompanyPlaceService companyPlaceService;
//    @Resource
//    private CompanyService companyService;
//
//    @PostMapping("/create")
//    @Operation(summary = "创建场所")
//    @PreAuthorize("@ss.hasPermission('system:company-place:create')")
//    public CommonResult<Long> createCompanyPlace(@Valid @RequestBody CompanyPlaceSaveReqVO createReqVO) {
//        return success(companyPlaceService.createCompanyPlace(createReqVO));
//    }
//
//    @PutMapping("/update")
//    @Operation(summary = "更新场所")
//    @PreAuthorize("@ss.hasPermission('system:company-place:update')")
//    public CommonResult<Boolean> updateCompanyPlace(@Valid @RequestBody CompanyPlaceSaveReqVO updateReqVO) {
//        companyPlaceService.updateCompanyPlace(updateReqVO);
//        return success(true);
//    }
//
//    @GetMapping("/get")
//    @Operation(summary = "获得场所")
//    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('system:company-place:query')")
//    public CommonResult<CompanyPlaceRespVO> getCompanyPlace(@RequestParam("id") Long id) {
//        CompanyPlaceDO place = companyPlaceService.getCompanyPlace(id);
//        CompanyPlaceRespVO respVO = BeanUtils.toBean(place, CompanyPlaceRespVO.class);
//        if (place != null) {
//            CompanyDO company = companyService.getCompany(place.getCompanyId());
//            if (company != null) {
//                respVO.setCompanyName(company.getName());
//            }
//        }
//        return success(respVO);
//    }
//
//    @GetMapping("/page")
//    @Operation(summary = "获得场所分页")
//    @PreAuthorize("@ss.hasPermission('system:company-place:query')")
//    public CommonResult<PageResult<CompanyPlaceRespVO>> getCompanyPlacePage(@Valid CompanyPlacePageReqVO pageVO) {
//        PageResult<CompanyPlaceDO> pageResult = companyPlaceService.getCompanyPlacePage(pageVO);
//        PageResult<CompanyPlaceRespVO> voPageResult = BeanUtils.toBean(pageResult, CompanyPlaceRespVO.class);
//        if (voPageResult.getList() != null) {
//            voPageResult.getList().forEach(vo -> {
//                CompanyDO company = companyService.getCompany(vo.getCompanyId());
//                if (company != null) {
//                    vo.setCompanyName(company.getName());
//                }
//            });
//        }
//        return success(voPageResult);
//    }
//
//    @DeleteMapping("/delete")
//    @Operation(summary = "删除场所")
//    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('system:company-place:delete')")
//    public CommonResult<Boolean> deleteCompanyPlace(@RequestParam("id") Long id) {
//        companyPlaceService.deleteCompanyPlace(id);
//        return success(true);
//    }
//
//}
