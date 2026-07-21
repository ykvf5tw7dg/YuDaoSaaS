package cn.iocoder.yudao.module.fire.controller.admin.company;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanyPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanyRespVO;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanySaveReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyPlaceDO;
import cn.iocoder.yudao.module.fire.dal.mysql.company.CompanyMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.company.CompanyPlaceMapper;
import cn.iocoder.yudao.module.fire.service.company.CompanyService;
import cn.iocoder.yudao.module.system.dal.dataobject.tenant.TenantDO;
import cn.iocoder.yudao.module.system.dal.mysql.tenant.TenantMapper;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "消防管理 - 企业")
@RestController
@RequestMapping("/fire/company")
@Validated
public class FireCompanyController {

    @Resource
    private CompanyService companyService;
    @Resource
    private CompanyMapper companyMapper;
    @Resource
    private CompanyPlaceMapper companyPlaceMapper;
    @Resource
    private cn.iocoder.yudao.module.system.dal.mysql.tenant.TenantMapper tenantMapper;

    @PostMapping("/create")
    @Operation(summary = "创建企业")
    @PreAuthorize("@ss.hasPermission('fire:company:create')")
    public CommonResult<Long> createCompany(@Valid @RequestBody CompanySaveReqVO createReqVO) {
        return success(companyService.createCompany(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新企业")
    @PreAuthorize("@ss.hasPermission('fire:company:update')")
    public CommonResult<Boolean> updateCompany(@Valid @RequestBody CompanySaveReqVO updateReqVO) {
        companyService.updateCompany(updateReqVO);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得企业")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:company:query')")
    public CommonResult<CompanyRespVO> getCompany(@RequestParam("id") Long id) {
        return success(BeanUtils.toBean(companyService.getCompany(id), CompanyRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得企业分页")
    @PreAuthorize("@ss.hasPermission('fire:company:query')")
    public CommonResult<PageResult<CompanyRespVO>> getCompanyPage(@Valid CompanyPageReqVO pageVO) {
        return success(BeanUtils.toBean(companyService.getCompanyPage(pageVO), CompanyRespVO.class));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除企业")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:company:delete')")
    public CommonResult<Boolean> deleteCompany(@RequestParam("id") Long id) {
        companyService.deleteCompany(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除企业")
    @PreAuthorize("@ss.hasPermission('fire:company:delete')")
    public CommonResult<Boolean> deleteCompanyList(@RequestParam("ids") List<Long> ids) {
        ids.forEach(companyService::deleteCompany);
        return success(true);
    }

    @GetMapping("/check-username")
    @Operation(summary = "检查账号是否可用")
    @Parameter(name = "username", description = "账号", required = true)
    public CommonResult<Boolean> checkUsername(@RequestParam("username") String username) {
        return success(companyService.checkUsername(username));
    }

    @GetMapping("/current")
    @Operation(summary = "获取当前租户的企业信息")
    public CommonResult<CompanyRespVO> getCurrentTenantCompany() {
        CompanyDO company = companyService.getCurrentTenantCompany();
        return success(BeanUtils.toBean(company, CompanyRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出企业 Excel")
    @PreAuthorize("@ss.hasPermission('fire:company:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCompanyExcel(@Valid CompanyPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyDO> list = companyService.getCompanyPage(exportReqVO).getList();
        ExcelUtils.write(response, "企业.xls", "数据", CompanyRespVO.class,
                BeanUtils.toBean(list, CompanyRespVO.class));
    }

    /**
     * 企业树形接口（用于场所页面的左侧企业树）
     * - 企业身份：返回两层结构（企业 -> 场所）
     * - 运营商身份：返回三层结构（运营商 -> 企业 -> 场所）
     */
    @GetMapping("/tree")
    @Operation(summary = "获取企业树形结构")
    //@PreAuthorize("@ss.hasPermission('fire:company:query')")
    public CommonResult<List<Map<String, Object>>> getCompanyTree() {
        // 获取当前租户信息
        Long currentTenantId = TenantContextHolder.getTenantId();
        cn.iocoder.yudao.module.system.dal.dataobject.tenant.TenantDO currentTenant = tenantMapper.selectById(currentTenantId);

        if (currentTenant == null) {
            return success(Collections.emptyList());
        }

        // 企业身份：返回两层结构（企业 -> 场所）
        if ("2".equals(currentTenant.getTenantType())) {
            return success(buildEnterpriseTree());
        }

        // 运营商身份：返回三层结构（运营商 -> 企业 -> 场所）
        if ("1".equals(currentTenant.getTenantType())) {
            return success(buildOperatorTree(currentTenant.getTenantCode()));
        }

        return success(Collections.emptyList());
    }

    /**
     * 构建企业树（两层结构：企业 -> 场所）
     */
    private List<Map<String, Object>> buildEnterpriseTree() {
        List<CompanyDO> companies = companyService.getCompanyListForCurrentTenant();
        List<Long> companyIds = companies.stream().map(CompanyDO::getId).collect(Collectors.toList());
        List<CompanyPlaceDO> places = companyIds.isEmpty()
                ? Collections.emptyList()
                : companyPlaceMapper.selectList(new LambdaQueryWrapperX<CompanyPlaceDO>()
                        .in(CompanyPlaceDO::getCompanyId, companyIds));

        Map<Long, List<CompanyPlaceDO>> placesByCompany = places.stream()
                .collect(Collectors.groupingBy(CompanyPlaceDO::getCompanyId));

        return companies.stream()
                .map(company -> {
                    Map<String, Object> node = new LinkedHashMap<>();
                    node.put("id", company.getId());
                    node.put("label", company.getName());
                    node.put("companyId", company.getId());
                    node.put("nodeType", "company");
                    List<CompanyPlaceDO> companyPlaces = placesByCompany.getOrDefault(company.getId(), Collections.emptyList());
                    if (!companyPlaces.isEmpty()) {
                        List<Map<String, Object>> placeNodes = companyPlaces.stream()
                                .map(place -> {
                                    Map<String, Object> placeNode = new LinkedHashMap<>();
                                    placeNode.put("id", place.getId());
                                    placeNode.put("label", place.getName());
                                    placeNode.put("placeId", place.getId());
                                    placeNode.put("nodeType", "place");
                                    return placeNode;
                                })
                                .collect(Collectors.toList());
                        node.put("children", placeNodes);
                    }
                    return node;
                })
                .collect(Collectors.toList());
    }

    /**
     * 构建运营商树（三层结构：运营商 -> 企业 -> 场所）
     */
    private List<Map<String, Object>> buildOperatorTree(String operatorTenantCode) {
        // 1. 查询所有下级运营商（tenantCode LIKE 'operatorTenantCode%'）
        List<cn.iocoder.yudao.module.system.dal.dataobject.tenant.TenantDO> subOperators =
                tenantMapper.selectListByTenantCodePrefix(operatorTenantCode);

         //排除当前运营商自身
        if(subOperators.size()>1){
            subOperators = subOperators.stream()
                    .filter(t -> !operatorTenantCode.equals(t.getTenantCode()))
                    .collect(Collectors.toList());
        }
        if (subOperators.isEmpty()) {
            return Collections.emptyList();
        }

        // 2. 查询所有企业（按运营商的 tenantCode 前缀过滤）
        LambdaQueryWrapper<CompanyDO> query = new LambdaQueryWrapper<CompanyDO>();
        query.likeRight(CompanyDO::getTenantCode, operatorTenantCode);
        List<CompanyDO> allCompanies = companyMapper.selectList(query);

        // 3. 查询所有场所
        List<CompanyPlaceDO> allPlaces = companyPlaceMapper.selectList();
        Map<Long, List<CompanyPlaceDO>> placesByCompany = allPlaces.stream()
                .collect(Collectors.groupingBy(CompanyPlaceDO::getCompanyId));

        // 4. 构建三层树结构
        return subOperators.stream()
                .map(operator -> {
                    Map<String, Object> operatorNode = new LinkedHashMap<>();
                    operatorNode.put("id", operator.getId());
                    operatorNode.put("label", operator.getName());
                    operatorNode.put("tenantCode", operator.getTenantCode());
                    operatorNode.put("nodeType", "operator");

                    // 查找该运营商下的企业（企业的 tenantCode 以运营商的 tenantCode 开头）
                    List<CompanyDO> operatorCompanies = allCompanies.stream()
                            .filter(c -> c.getTenantCode() != null && c.getTenantCode().startsWith(operator.getTenantCode()))
                            .collect(Collectors.toList());

                    if (!operatorCompanies.isEmpty()) {
                        List<Map<String, Object>> companyNodes = operatorCompanies.stream()
                                .map(company -> {
                                    Map<String, Object> companyNode = new LinkedHashMap<>();
                                    companyNode.put("id", company.getId());
                                    companyNode.put("label", company.getName());
                                    companyNode.put("companyId", company.getId());
                                    companyNode.put("nodeType", "company");

                                    List<CompanyPlaceDO> companyPlaces = placesByCompany.getOrDefault(company.getId(), Collections.emptyList());
                                    if (!companyPlaces.isEmpty()) {
                                        List<Map<String, Object>> placeNodes = companyPlaces.stream()
                                                .map(place -> {
                                                    Map<String, Object> placeNode = new LinkedHashMap<>();
                                                    placeNode.put("id", place.getId());
                                                    placeNode.put("label", place.getName());
                                                    placeNode.put("placeId", place.getId());
                                                    placeNode.put("nodeType", "place");
                                                    return placeNode;
                                                })
                                                .collect(Collectors.toList());
                                        companyNode.put("children", placeNodes);
                                    }
                                    return companyNode;
                                })
                                .collect(Collectors.toList());
                        operatorNode.put("children", companyNodes);
                    }

                    return operatorNode;
                })
                .collect(Collectors.toList());
    }

}
