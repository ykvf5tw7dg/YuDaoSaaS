package cn.iocoder.yudao.module.system.service.employee;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeeListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeePageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeeSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.employee.EmployeeDO;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgDO;
import cn.iocoder.yudao.module.system.dal.mysql.employee.EmployeeMapper;
import cn.iocoder.yudao.module.system.service.org.OrgService;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

@Service
@Validated
public class EmployeeServiceImpl implements EmployeeService {

    @Resource
    private EmployeeMapper employeeMapper;

    @Resource
    private OrgService orgService;

    @Override
    public Long createEmployee(EmployeeSaveReqVO createReqVO) {
        OrgDO org = validateAndGetOrg(createReqVO.getOrgId(), createReqVO.getStatus());
        validateEmployeeUnique(null, createReqVO);

        EmployeeDO employee = BeanUtils.toBean(createReqVO, EmployeeDO.class);
        fillOrgFields(employee, org);
        fillWorkFields(employee);
        fillCreateFields(employee);
        employeeMapper.insert(employee);
        return employee.getEmpId();
    }

    @Override
    public void updateEmployee(EmployeeSaveReqVO updateReqVO) {
        validateEmployeeExists(updateReqVO.getEmpId());
        OrgDO org = validateAndGetOrg(updateReqVO.getOrgId(), updateReqVO.getStatus());
        validateEmployeeUnique(updateReqVO.getEmpId(), updateReqVO);

        EmployeeDO employee = BeanUtils.toBean(updateReqVO, EmployeeDO.class);
        fillOrgFields(employee, org);
        fillWorkFields(employee);
        fillUpdateFields(employee);
        employeeMapper.updateById(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        validateEmployeeExists(id);
        employeeMapper.deleteById(id);
    }

    @Override
    public void deleteEmployeeList(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        employeeMapper.deleteByIds(ids);
    }

    @Override
    public EmployeeDO getEmployee(Long id) {
        return employeeMapper.selectById(id);
    }

    @Override
    public List<EmployeeDO> getEmployeeList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return employeeMapper.selectByIds(ids);
    }

    @Override
    public List<EmployeeDO> getEmployeeList(EmployeeListReqVO reqVO) {
        fillQueryOrgScope(reqVO.getOrgId(), reqVO.getOrgIds(), reqVO::setOrgIds);
        return employeeMapper.selectList(reqVO);
    }

    @Override
    public PageResult<EmployeeDO> getEmployeePage(EmployeePageReqVO reqVO) {
        fillQueryOrgScope(reqVO.getOrgId(), reqVO.getOrgIds(), reqVO::setOrgIds);
        return employeeMapper.selectPage(reqVO);
    }

    private void fillQueryOrgScope(Long orgId, Collection<Long> orgIds, java.util.function.Consumer<Collection<Long>> setter) {
        if (orgId == null || CollUtil.isNotEmpty(orgIds)) {
            return;
        }
        List<Long> scopedOrgIds = orgService.getChildOrgList(orgId).stream()
                .map(OrgDO::getOrgId)
                .collect(Collectors.toList());
        scopedOrgIds.add(0, orgId);
        setter.accept(scopedOrgIds);
    }

    @VisibleForTesting
    void validateEmployeeExists(Long empId) {
        if (empId == null) {
            return;
        }
        if (employeeMapper.selectById(empId) == null) {
            throw exception(EMPLOYEE_NOT_FOUND);
        }
    }

    private OrgDO validateAndGetOrg(Long orgId, Integer status) {
        OrgDO org = orgService.getOrg(orgId);
        if (org == null) {
            throw exception(ORG_NOT_FOUND);
        }
        if (Integer.valueOf(1).equals(status) && !Integer.valueOf(1).equals(org.getOrgStatus())) {
            throw exception(EMPLOYEE_ORG_DISABLED);
        }
        return org;
    }

    private void validateEmployeeUnique(Long empId, EmployeeSaveReqVO reqVO) {
        validateEmpNoUnique(empId, reqVO.getEmpNo());
        validateAttendanceNoUnique(empId, reqVO.getAttendanceNo());
        validateIdCardUnique(empId, reqVO.getIdCard());
        validateWorkWechatUnique(empId, reqVO.getWorkWechatId());
    }

    @VisibleForTesting
    void validateEmpNoUnique(Long empId, String empNo) {
        EmployeeDO employee = employeeMapper.selectByEmpNo(empNo);
        if (employee != null && (empId == null || ObjectUtil.notEqual(employee.getEmpId(), empId))) {
            throw exception(EMPLOYEE_EMP_NO_DUPLICATE);
        }
    }

    @VisibleForTesting
    void validateAttendanceNoUnique(Long empId, String attendanceNo) {
        EmployeeDO employee = employeeMapper.selectByAttendanceNo(attendanceNo);
        if (employee != null && (empId == null || ObjectUtil.notEqual(employee.getEmpId(), empId))) {
            throw exception(EMPLOYEE_ATTENDANCE_NO_DUPLICATE);
        }
    }

    @VisibleForTesting
    void validateIdCardUnique(Long empId, String idCard) {
        if (idCard == null || idCard.isBlank()) {
            return;
        }
        EmployeeDO employee = employeeMapper.selectByIdCard(idCard);
        if (employee != null && (empId == null || ObjectUtil.notEqual(employee.getEmpId(), empId))) {
            throw exception(EMPLOYEE_ID_CARD_DUPLICATE);
        }
    }

    @VisibleForTesting
    void validateWorkWechatUnique(Long empId, String workWechatId) {
        if (workWechatId == null || workWechatId.isBlank()) {
            return;
        }
        EmployeeDO employee = employeeMapper.selectByWorkWechatId(workWechatId);
        if (employee != null && (empId == null || ObjectUtil.notEqual(employee.getEmpId(), empId))) {
            throw exception(EMPLOYEE_WORK_WECHAT_DUPLICATE);
        }
    }

    private void fillOrgFields(EmployeeDO employee, OrgDO org) {
        employee.setOrgId(org.getOrgId());
        employee.setOrgDept(org.getOrgName());
        employee.setOrgCompany(resolveCompanyName(org));
    }

    private String resolveCompanyName(OrgDO org) {
        OrgDO current = org;
        OrgDO companyOrg = org;
        while (current != null && current.getParentId() != null && !OrgDO.PARENT_ID_ROOT.equals(current.getParentId())) {
            if (current.getOrgLevel() != null && current.getOrgLevel() <= 2) {
                companyOrg = current;
            }
            current = orgService.getOrg(current.getParentId());
        }
        if (current != null && current.getOrgLevel() != null && current.getOrgLevel() <= 2) {
            companyOrg = current;
        }
        return companyOrg.getOrgName();
    }

    private void fillWorkFields(EmployeeDO employee) {
        if (employee.getCompanyWorkDate() == null) {
            employee.setCompanyWorkDate(employee.getHireDate());
        }
        employee.setSocialWorkYears(calculateYears(employee.getSocialWorkDate(), LocalDate.now()));
        LocalDate companyEndDate = Integer.valueOf(0).equals(employee.getStatus()) ? employee.getLeaveDate() : LocalDate.now();
        employee.setCompanyWorkYears(calculateYears(employee.getCompanyWorkDate(), companyEndDate));
    }

    private BigDecimal calculateYears(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null || endDate.isBefore(startDate)) {
            return BigDecimal.ZERO.setScale(1, RoundingMode.HALF_UP);
        }
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        return BigDecimal.valueOf(days)
                .divide(BigDecimal.valueOf(365), 1, RoundingMode.HALF_UP);
    }

    private void fillCreateFields(EmployeeDO employee) {
        LocalDateTime now = LocalDateTime.now();
        if (employee.getCreateTime() == null) {
            employee.setCreateTime(now);
        }
        if (employee.getUpdateTime() == null) {
            employee.setUpdateTime(now);
        }
        if (employee.getDeleted() == null) {
            employee.setDeleted(Boolean.FALSE);
        }
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        if (userId != null && employee.getCreator() == null) {
            employee.setCreator(String.valueOf(userId));
        }
        if (userId != null && employee.getUpdater() == null) {
            employee.setUpdater(String.valueOf(userId));
        }
    }

    private void fillUpdateFields(EmployeeDO employee) {
        employee.setUpdateTime(LocalDateTime.now());
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        if (userId != null && employee.getUpdater() == null) {
            employee.setUpdater(String.valueOf(userId));
        }
    }
}
