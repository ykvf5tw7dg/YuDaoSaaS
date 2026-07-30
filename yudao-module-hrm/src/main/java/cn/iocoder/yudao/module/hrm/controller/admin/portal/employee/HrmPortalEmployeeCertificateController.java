package cn.iocoder.yudao.module.hrm.controller.admin.portal.employee;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.certificate.HrmEmployeeCertificateRespVO;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeCertificateService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - HRM 员工端证书")
@RestController
@RequestMapping("/hrm/portal/employee/certificate")
@Validated
public class HrmPortalEmployeeCertificateController {

    @Resource
    private HrmEmployeeCertificateService certificateService;
    @Resource
    private HrmEmployeeService employeeService;

    @GetMapping("/list")
    @Operation(summary = "获得我的证书列表")
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<List<HrmEmployeeCertificateRespVO>> getCertificateList() {
        Long employeeId = employeeService.validateEmployeeBySelf(getLoginUserId()).getId();
        // TODO @AI：get 和 bean 拷贝处理分开
        return success(BeanUtils.toBean(
                certificateService.getCertificateListByEmployeeId(employeeId),
                HrmEmployeeCertificateRespVO.class));
    }

}
