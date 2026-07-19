//package cn.iocoder.yudao.module.fire.controller.admin.company;
//
//import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
//import cn.iocoder.yudao.framework.common.pojo.CommonResult;
//import cn.iocoder.yudao.framework.common.pojo.PageParam;
//import cn.iocoder.yudao.framework.common.pojo.PageResult;
//import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
//import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
//import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
//import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanyPageReqVO;
//import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanyRespVO;
//import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanySaveReqVO;
//import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
//import cn.iocoder.yudao.module.fire.dal.dataobject.companyPlace.CompanyPlaceDO;
//import cn.iocoder.yudao.module.fire.dal.mysql.company.CompanyMapper;
//import cn.iocoder.yudao.module.fire.dal.mysql.companyPlace.CompanyPlaceMapper;
//import cn.iocoder.yudao.module.fire.service.company.CompanyService;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.Parameter;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.annotation.Resource;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.validation.Valid;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//import java.io.IOException;
//import java.util.*;
//import java.util.stream.Collectors;
//
//import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
//import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
//
//@Tag(name = "消防管理 - 企业")
//@RestController
//@RequestMapping("/fire/company")
//@Validated
//public class FireCompanyController {
//
//    @Resource
//    private CompanyService companyService;
//    @Resource
//    private CompanyMapper companyMapper;
//    @Resource
//    private CompanyPlaceMapper companyPlaceMapper;
//
//    @PostMapping("/create")
//    @Operation(summary = "创建企业")
//    @PreAuthorize("@ss.hasPermission('fire:company:create')")
//    public CommonResult<Long> createCompany(@Valid @RequestBody CompanySaveReqVO createReqVO) {
//        return success(companyService.createCompany(createReqVO));
//    }
//
//    @PutMapping("/update")
//    @Operation(summary = "更新企业")
//    @PreAuthorize("@ss.hasPermission('fire:company:update')")
//    public CommonResult<Boolean> updateCompany(@Valid @RequestBody CompanySaveReqVO updateReqVO) {
//        companyService.updateCompany(updateReqVO);
//        return success(true);
//    }
//
//    @GetMapping("/get")
//    @Operation(summary = "获得企业")
//    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('fire:company:query')")
//    public CommonResult<CompanyRespVO> getCompany(@RequestParam("id") Long id) {
//        return success(BeanUtils.toBean(companyService.getCompany(id), CompanyRespVO.class));
//    }
//
//    @GetMapping("/page")
//    @Operation(summary = "获得企业分页")
//    @PreAuthorize("@ss.hasPermission('fire:company:query')")
//    public CommonResult<PageResult<CompanyRespVO>> getCompanyPage(@Valid CompanyPageReqVO pageVO) {
//        return success(BeanUtils.toBean(companyService.getCompanyPage(pageVO), CompanyRespVO.class));
//    }
//
//    @DeleteMapping("/delete")
//    @Operation(summary = "删除企业")
//    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('fire:company:delete')")
//    public CommonResult<Boolean> deleteCompany(@RequestParam("id") Long id) {
//        companyService.deleteCompany(id);
//        return success(true);
//    }
//
//    @DeleteMapping("/delete-list")
//    @Operation(summary = "批量删除企业")
//    @PreAuthorize("@ss.hasPermission('fire:company:delete')")
//    public CommonResult<Boolean> deleteCompanyList(@RequestParam("ids") List<Long> ids) {
//        ids.forEach(companyService::deleteCompany);
//        return success(true);
//    }
//
//    @GetMapping("/check-username")
//    @Operation(summary = "检查账号是否可用")
//    @Parameter(name = "username", description = "账号", required = true)
//    public CommonResult<Boolean> checkUsername(@RequestParam("username") String username) {
//        return success(companyService.checkUsername(username));
//    }
//
//    @GetMapping("/export-excel")
//    @Operation(summary = "导出企业 Excel")
//    @PreAuthorize("@ss.hasPermission('fire:company:export')")
//    @ApiAccessLog(operateType = EXPORT)
//    public void exportCompanyExcel(@Valid CompanyPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
//        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
//        List<CompanyDO> list = companyService.getCompanyPage(exportReqVO).getList();
//        ExcelUtils.write(response, "企业.xls", "数据", CompanyRespVO.class,
//                BeanUtils.toBean(list, CompanyRespVO.class));
//    }
//
//    /**
//     * 企业树形接口（用于场所页面的左侧企业树）
//     * 按当前运营商的 tenantCode 前缀过滤，只展示本运营商下的企业和场所
//     */
//    @GetMapping("/tree")
//    @Operation(summary = "获取企业树形结构")
//    //@PreAuthorize("@ss.hasPermission('fire:company:query')")
//    public CommonResult<List<Map<String, Object>>> getCompanyTree() {
//        // 只查当前运营商下的企业（按 tenantCode LIKE 过滤）
//        List<CompanyDO> companies = companyService.getCompanyListForCurrentTenant();
//        // 只查这些企业下的场所
//        List<Long> companyIds = companies.stream().map(CompanyDO::getId).collect(Collectors.toList());
//        List<CompanyPlaceDO> places = companyIds.isEmpty()
//                ? Collections.emptyList()
//                : companyPlaceMapper.selectList(new LambdaQueryWrapperX<CompanyPlaceDO>()
//                        .in(CompanyPlaceDO::getCompanyId, companyIds));
//
//        Map<Long, List<CompanyPlaceDO>> placesByCompany = places.stream()
//                .collect(Collectors.groupingBy(CompanyPlaceDO::getCompanyId));
//
//        // 直接返回企业列表作为树（无根节点）
//        List<Map<String, Object>> tree = companies.stream()
//                .map(company -> {
//                    Map<String, Object> node = new LinkedHashMap<>();
//                    node.put("id", company.getId());
//                    node.put("label", company.getName());
//                    List<CompanyPlaceDO> companyPlaces = placesByCompany.getOrDefault(company.getId(), Collections.emptyList());
//                    if (!companyPlaces.isEmpty()) {
//                        List<Map<String, Object>> placeNodes = companyPlaces.stream()
//                                .map(place -> {
//                                    Map<String, Object> placeNode = new LinkedHashMap<>();
//                                    placeNode.put("id", place.getId());
//                                    placeNode.put("label", place.getName());
//                                    return placeNode;
//                                })
//                                .collect(Collectors.toList());
//                        node.put("children", placeNodes);
//                    }
//                    return node;
//                })
//                .collect(Collectors.toList());
//
//        return success(tree);
//    }
//
//}
