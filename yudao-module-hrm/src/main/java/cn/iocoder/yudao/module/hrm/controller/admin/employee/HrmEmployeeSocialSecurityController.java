package cn.iocoder.yudao.module.hrm.controller.admin.employee;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.socialsecurity.HrmEmployeeSocialSecurityRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.socialsecurity.HrmEmployeeSocialSecuritySaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.socialsecurity.HrmEmployeeSocialSecurityUpdateSchemeReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeSocialSecurityInfoDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeDO;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeSocialSecurityService;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceSchemeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 员工社保信息")
@RestController
@RequestMapping("/hrm/employee/social-security")
@Validated
public class HrmEmployeeSocialSecurityController {

    @Resource
    private HrmEmployeeSocialSecurityService socialSecurityService;
    @Resource
    private HrmInsuranceSchemeService insuranceSchemeService;

    @GetMapping("/get")
    @Operation(summary = "获得员工社保信息")
    @Parameter(name = "employeeId", description = "员工编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<HrmEmployeeSocialSecurityRespVO> getEmployeeSocialSecurity(
            @RequestParam("employeeId") Long employeeId) {
        HrmEmployeeSocialSecurityInfoDO socialSecurity = socialSecurityService
                .getSocialSecurityByEmployeeId(employeeId);
        HrmEmployeeSocialSecurityRespVO respVO = BeanUtils.toBean(
                socialSecurity, HrmEmployeeSocialSecurityRespVO.class);
        if (respVO != null && respVO.getSchemeId() != null) {
            HrmInsuranceSchemeDO scheme = insuranceSchemeService.getScheme(respVO.getSchemeId());
            respVO.setSchemeName(scheme == null ? null : scheme.getName());
        }
        return success(respVO);
    }

    @PutMapping("/save")
    @Operation(summary = "保存员工社保信息")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Long> saveEmployeeSocialSecurity(
            @Valid @RequestBody HrmEmployeeSocialSecuritySaveReqVO reqVO) {
        return success(socialSecurityService.saveSocialSecurity(reqVO));
    }

    @PutMapping("/update-scheme")
    @Operation(summary = "更新员工参保方案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateEmployeeScheme(
            @Valid @RequestBody HrmEmployeeSocialSecurityUpdateSchemeReqVO reqVO) {
        socialSecurityService.updateEmployeeScheme(reqVO.getEmployeeId(), reqVO.getSchemeId());
        return success(true);
    }

}
