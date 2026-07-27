package cn.iocoder.yudao.module.hrm.controller.admin.portal;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.ip.core.utils.AreaUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.certificate.HrmEmployeeCertificateRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeChangeRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.contact.HrmEmployeeContactRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.contract.HrmEmployeeContractRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.educationexperience.HrmEmployeeEducationExperienceRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.quitinfo.HrmEmployeeQuitInfoRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.salarycard.HrmEmployeeSalaryCardRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.socialsecurity.HrmEmployeeSocialSecurityRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.trainingexperience.HrmEmployeeTrainingExperienceRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.workexperience.HrmEmployeeWorkExperienceRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.employee.HrmPortalEmployeeDetailRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.employee.HrmPortalEmployeeRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.employee.HrmPortalEmployeeSalarySocialSecurityRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.vo.employee.HrmPortalEmployeeUpdateReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeSocialSecurityInfoDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeDO;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeCertificateService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeChangeRecordService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeContactService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeContractService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeEducationExperienceService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeQuitInfoService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeSalaryCardService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeSocialSecurityService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeTrainingExperienceService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeWorkExperienceService;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceSchemeService;
import cn.iocoder.yudao.module.hrm.service.salary.HrmSalaryArchiveService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

// TODO @AI：是不是分开查询更好哈？类似 detail 界面的？
@Tag(name = "管理后台 - HRM 员工端档案")
@RestController
@RequestMapping("/hrm/portal/employee")
@Validated
public class HrmPortalEmployeeController {

    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmEmployeeEducationExperienceService educationExperienceService;
    @Resource
    private HrmEmployeeWorkExperienceService workExperienceService;
    @Resource
    private HrmEmployeeTrainingExperienceService trainingExperienceService;
    @Resource
    private HrmEmployeeCertificateService certificateService;
    @Resource
    private HrmEmployeeContactService contactService;
    @Resource
    private HrmEmployeeContractService contractService;
    @Resource
    private HrmEmployeeChangeRecordService changeRecordService;
    @Resource
    private HrmEmployeeQuitInfoService quitInfoService;
    @Resource
    private HrmEmployeeSalaryCardService employeeSalaryCardService;
    @Resource
    private HrmEmployeeSocialSecurityService employeeSocialSecurityService;
    @Resource
    private HrmSalaryArchiveService salaryArchiveService;
    @Resource
    private HrmInsuranceSchemeService insuranceSchemeService;

    @Resource
    private DeptApi deptApi;

    // TODO @AI：url 风格，需要保持一致，别的模块
    @GetMapping
    @Operation(summary = "获得我的员工档案")
    // TODO @AI：这个就不用权限了把。。操作自己的
    @PreAuthorize("@ss.hasPermission('hrm:portal:query')")
    public CommonResult<HrmPortalEmployeeRespVO> getEmployee() {
        HrmEmployeeDO employee = employeeService.validateEmployeeByUserId(getLoginUserId());
        return success(buildPortalEmployeeRespVO(employee));
    }

    // TODO @AI：url 风格，需要保持一致，别的模块
    @PutMapping
    @Operation(summary = "更新我的员工档案")
    // TODO @AI：这个就不用权限了把。。操作自己的
    @PreAuthorize("@ss.hasPermission('hrm:portal:employee-update')")
    public CommonResult<Boolean> updateEmployee(
            @Valid @RequestBody HrmPortalEmployeeUpdateReqVO reqVO) {
        employeeService.updateEmployeeByUserId(getLoginUserId(), reqVO);
        return success(true);
    }

    // ==================== 拼接 VO ====================

    // TODO @AI：不用额外套一层把？HrmPortalEmployeeDetailRespVO 不是直接可以么。
    private HrmPortalEmployeeRespVO buildPortalEmployeeRespVO(HrmEmployeeDO employee) {
        Long employeeId = employee.getId();
        HrmPortalEmployeeDetailRespVO detail = new HrmPortalEmployeeDetailRespVO();
        detail.setEmployee(buildEmployeeRespVO(employee));
        // TODO @AI：还是先读？在 copy 好点。
        detail.setEducationExperiences(BeanUtils.toBean(
                educationExperienceService.getEducationExperienceListByEmployeeId(employeeId),
                HrmEmployeeEducationExperienceRespVO.class));
        detail.setWorkExperiences(BeanUtils.toBean(
                workExperienceService.getWorkExperienceListByEmployeeId(employeeId),
                HrmEmployeeWorkExperienceRespVO.class));
        detail.setTrainingExperiences(BeanUtils.toBean(
                trainingExperienceService.getTrainingExperienceListByEmployeeId(employeeId),
                HrmEmployeeTrainingExperienceRespVO.class));
        detail.setCertificates(BeanUtils.toBean(
                certificateService.getCertificateListByEmployeeId(employeeId),
                HrmEmployeeCertificateRespVO.class));
        detail.setContactsList(BeanUtils.toBean(
                contactService.getContactListByEmployeeId(employeeId),
                HrmEmployeeContactRespVO.class));
        detail.setContracts(BeanUtils.toBean(
                contractService.getContractListByEmployeeId(employeeId),
                HrmEmployeeContractRespVO.class));
        detail.setChangeRecords(BeanUtils.toBean(
                changeRecordService.getChangeRecordListByEmployeeId(employeeId),
                HrmEmployeeChangeRecordRespVO.class));
        detail.setQuitInfo(BeanUtils.toBean(
                quitInfoService.getQuitInfoByEmployeeId(employeeId),
                HrmEmployeeQuitInfoRespVO.class))
                .setSalaryArchive(salaryArchiveService.getArchiveByEmployeeId(employeeId))
                .setSalarySocialSecurity(buildSalarySocialSecurityRespVO(employeeId))
                .setSalaryChangeRecords(salaryArchiveService.getChangeRecordList(employeeId));
        HrmPortalEmployeeRespVO respVO = new HrmPortalEmployeeRespVO();
        respVO.setDetail(detail);
        return respVO;
    }

    // TODO @AI：一次性的就不抽方法了把。
    private HrmEmployeeRespVO buildEmployeeRespVO(HrmEmployeeDO employee) {
        HrmEmployeeRespVO respVO = BeanUtils.toBean(employee, HrmEmployeeRespVO.class);
        if (employee.getDeptId() != null) {
            DeptRespDTO dept = deptApi.getDept(employee.getDeptId());
            respVO.setDeptName(dept == null ? null : dept.getName());
        }
        if (employee.getLeaderEmployeeId() != null) {
            HrmEmployeeDO leader = employeeService.getEmployee(employee.getLeaderEmployeeId());
            respVO.setLeaderEmployeeName(leader == null ? null : leader.getName());
        }
        return respVO;
    }

    private HrmPortalEmployeeSalarySocialSecurityRespVO buildSalarySocialSecurityRespVO(
            Long employeeId) {
        HrmEmployeeSalaryCardRespVO salaryCard = BeanUtils.toBean(
                employeeSalaryCardService.getSalaryCardByEmployeeId(employeeId),
                HrmEmployeeSalaryCardRespVO.class);
        if (salaryCard != null) {
            salaryCard.setBankAreaName(AreaUtils.format(salaryCard.getBankAreaId()));
        }
        HrmEmployeeSocialSecurityInfoDO socialSecurity =
                employeeSocialSecurityService.getSocialSecurityByEmployeeId(employeeId);
        HrmEmployeeSocialSecurityRespVO socialSecurityRespVO = BeanUtils.toBean(
                socialSecurity, HrmEmployeeSocialSecurityRespVO.class);
        if (socialSecurityRespVO != null && socialSecurityRespVO.getSchemeId() != null) {
            HrmInsuranceSchemeDO scheme = insuranceSchemeService.getScheme(
                    socialSecurityRespVO.getSchemeId());
            socialSecurityRespVO.setSchemeName(scheme == null ? null : scheme.getName());
        }
        HrmPortalEmployeeSalarySocialSecurityRespVO respVO =
                new HrmPortalEmployeeSalarySocialSecurityRespVO();
        respVO.setSalaryCard(salaryCard);
        respVO.setSocialSecurityInfo(socialSecurityRespVO);
        return respVO;
    }

}
