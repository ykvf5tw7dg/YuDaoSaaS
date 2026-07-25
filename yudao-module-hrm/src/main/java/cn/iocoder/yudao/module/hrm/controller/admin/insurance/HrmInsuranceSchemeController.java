package cn.iocoder.yudao.module.hrm.controller.admin.insurance;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.ip.core.utils.AreaUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.scheme.HrmInsuranceSchemeProjectRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.scheme.HrmInsuranceSchemeRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.scheme.HrmInsuranceSchemeSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.scheme.HrmInsuranceSchemeScaleQueryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.scheme.HrmInsuranceSchemeScaleRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.scheme.HrmInsuranceSchemeTypeQueryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.scheme.HrmInsuranceSchemeTypeRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeProjectDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeDO;
import cn.iocoder.yudao.module.hrm.enums.insurance.HrmInsuranceProjectTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeSocialSecurityService;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceSchemeService;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceStandardProject;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceStandardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - HRM 社保方案")
@RestController
@RequestMapping("/hrm/insurance-scheme")
@Validated
public class HrmInsuranceSchemeController {

    @Resource
    private HrmInsuranceSchemeService insuranceSchemeService;
    @Resource
    private HrmEmployeeSocialSecurityService employeeSocialSecurityService;
    @Resource
    private HrmInsuranceStandardService insuranceStandardService;

    @PostMapping("/create")
    @Operation(summary = "创建社保方案")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-scheme:create')")
    public CommonResult<Long> createScheme(@Valid @RequestBody HrmInsuranceSchemeSaveReqVO reqVO) {
        return success(insuranceSchemeService.createScheme(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新社保方案")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-scheme:update')")
    public CommonResult<Boolean> updateScheme(@Valid @RequestBody HrmInsuranceSchemeSaveReqVO reqVO) {
        insuranceSchemeService.updateScheme(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除社保方案")
    @Parameter(name = "id", description = "方案编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-scheme:delete')")
    public CommonResult<Boolean> deleteScheme(@RequestParam("id") Long id) {
        insuranceSchemeService.deleteScheme(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得社保方案")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-scheme:query')")
    public CommonResult<HrmInsuranceSchemeRespVO> getScheme(@RequestParam("id") Long id) {
        // TODO @AI：是不是参考别的模块，还是先有个变量，在去 build？
        return success(buildSchemeRespVO(insuranceSchemeService.getScheme(id)));
    }

    @GetMapping("/list")
    @Operation(summary = "获得社保方案列表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-scheme:query')")
    public CommonResult<List<HrmInsuranceSchemeRespVO>> getSchemeList() {
        // TODO @AI：是不是参考别的模块，还是先有个变量，在去 build？
        return success(buildSchemeRespVOList(insuranceSchemeService.getSchemeList()));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得社保方案精简列表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-scheme:query')")
    public CommonResult<List<HrmInsuranceSchemeRespVO>> getSchemeSimpleList() {
        // TODO @AI：是不是参考别的模块，还是先有个变量，在去 build？
        return success(BeanUtils.toBean(insuranceSchemeService.getSchemeList(), HrmInsuranceSchemeRespVO.class,
                scheme -> scheme.setAreaName(AreaUtils.format(scheme.getAreaId()))));
    }

    // TODO @AI：HrmInsuranceSchemeTypeQueryReqVO =》ListReqVO；
    // TODO @AI：是不是抽一个单独的 controller，里面有类型；
    @GetMapping("/type-list")
    @Operation(summary = "获得社保方案参保类型列表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-scheme:query')")
    public CommonResult<List<HrmInsuranceSchemeTypeRespVO>> getSchemeTypeList(
            @Validated HrmInsuranceSchemeTypeQueryReqVO reqVO) {
        return success(BeanUtils.toBean(insuranceStandardService.getStandardTypeList(reqVO.getAreaId()),
                HrmInsuranceSchemeTypeRespVO.class));
    }

    @GetMapping("/scale-list")
    @Operation(summary = "获得标准参保项目")
    @PreAuthorize("@ss.hasPermission('hrm:insurance-scheme:query')")
    public CommonResult<HrmInsuranceSchemeScaleRespVO> getSchemeScaleList(
            @Validated HrmInsuranceSchemeScaleQueryReqVO reqVO) {
        List<HrmInsuranceStandardProject> projectList = insuranceStandardService.getStandardProjectList(
                reqVO.getAreaId(), reqVO.getTypeCode());
        // TODO @AI：为什么不返回 list？而要包一层？
        return success(new HrmInsuranceSchemeScaleRespVO()
                .setProjectList(BeanUtils.toBean(projectList, HrmInsuranceSchemeProjectRespVO.class)));
    }

    // ==================== 拼接 VO ====================

    private HrmInsuranceSchemeRespVO buildSchemeRespVO(HrmInsuranceSchemeDO scheme) {
        if (scheme == null) {
            return null;
        }
        return buildSchemeRespVOList(Collections.singletonList(scheme)).get(0);
    }

    private List<HrmInsuranceSchemeRespVO> buildSchemeRespVOList(List<HrmInsuranceSchemeDO> schemeList) {
        if (CollUtil.isEmpty(schemeList)) {
            return Collections.emptyList();
        }
        // 1. 批量查询社保项目和使用人数
        Set<Long> schemeIds = convertSet(schemeList, HrmInsuranceSchemeDO::getId);
        Map<Long, List<HrmInsuranceSchemeProjectDO>> projectMap = insuranceSchemeService.getSchemeProjectListMap(schemeIds);
        Map<Long, Long> useCountMap = employeeSocialSecurityService.getSocialSecurityCountMapBySchemeIds(schemeIds);

        // 2. 拼接响应
        return convertList(schemeList, scheme -> {
            HrmInsuranceSchemeRespVO respVO = BeanUtils.toBean(scheme, HrmInsuranceSchemeRespVO.class);
            respVO.setAreaName(AreaUtils.format(respVO.getAreaId()));
            List<HrmInsuranceSchemeProjectRespVO> projects = buildProjectRespVOList(
                    projectMap.getOrDefault(scheme.getId(), Collections.emptyList()));
            respVO.setProjectList(projects);
            respVO.setSocialSecurityProjectList(convertList(projects,
                    project -> project, project -> !isProvidentFund(project.getType())));
            respVO.setProvidentFundProjectList(convertList(projects,
                    project -> project, project -> isProvidentFund(project.getType())));
            respVO.setPersonalInsuranceAmount(sumPersonalAmount(respVO.getSocialSecurityProjectList()))
                    .setCorporateInsuranceAmount(sumCorporateAmount(respVO.getSocialSecurityProjectList()))
                    .setPersonalProvidentFundAmount(sumPersonalAmount(respVO.getProvidentFundProjectList()))
                    .setCorporateProvidentFundAmount(sumCorporateAmount(respVO.getProvidentFundProjectList()))
                    .setUseCount(useCountMap.getOrDefault(scheme.getId(), 0L));
            return respVO;
        });
    }

    // TODO @AI：一次性，是不是就不抽了。
    private List<HrmInsuranceSchemeProjectRespVO> buildProjectRespVOList(List<HrmInsuranceSchemeProjectDO> projectList) {
        return BeanUtils.toBean(projectList, HrmInsuranceSchemeProjectRespVO.class);
    }

    // TODO @AI：相信一定可以解析到。。。所以这个是不是也可以不抽。
    private boolean isProvidentFund(Integer type) {
        HrmInsuranceProjectTypeEnum projectType = HrmInsuranceProjectTypeEnum.valueOf(type);
        return projectType != null && projectType.isProvidentFund();
    }

    // TODO @AI：CollectionUtils 可以直接 sum；不用这么复杂噢。
    private BigDecimal sumPersonalAmount(List<HrmInsuranceSchemeProjectRespVO> projects) {
        return scale(projects.stream().map(HrmInsuranceSchemeProjectRespVO::getPersonalAmount)
                .map(this::nvl).reduce(BigDecimal.ZERO, BigDecimal::add));
    }

    // TODO @AI：CollectionUtils 可以直接 sum；不用这么复杂噢。
    private BigDecimal sumCorporateAmount(List<HrmInsuranceSchemeProjectRespVO> projects) {
        return scale(projects.stream().map(HrmInsuranceSchemeProjectRespVO::getCorporateAmount)
                .map(this::nvl).reduce(BigDecimal.ZERO, BigDecimal::add));
    }

    // TODO @AI：没必要抽取，东西也不多呀。
    private BigDecimal scale(BigDecimal value) {
        return nvl(value).setScale(2, RoundingMode.HALF_UP);
    }

    // TODO @AI：没必要抽取，东西也不多呀。
    private BigDecimal nvl(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

}
