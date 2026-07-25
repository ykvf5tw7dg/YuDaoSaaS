package cn.iocoder.yudao.module.hrm.service.employee;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.socialsecurity.HrmEmployeeSocialSecuritySaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeSocialSecurityInfoDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeSocialSecurityInfoMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceSchemeService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_SOCIAL_SECURITY_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_EMP_STATUS_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_INSURANCE_SCHEME_UPDATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_INSURANCE_SCHEME_UPDATE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_SOCIAL_SECURITY_SAVE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_SOCIAL_SECURITY_SAVE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_TYPE;

/**
 * HRM 员工社保信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeSocialSecurityServiceImpl implements HrmEmployeeSocialSecurityService {

    @Resource
    private HrmEmployeeSocialSecurityInfoMapper socialSecurityInfoMapper;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmInsuranceSchemeService insuranceSchemeService;

    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_SOCIAL_SECURITY_SAVE_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_SOCIAL_SECURITY_SAVE_SUCCESS)
    public Long saveSocialSecurity(HrmEmployeeSocialSecuritySaveReqVO reqVO) {
        // 1. 校验员工、社保信息和参保方案
        HrmEmployeeDO employee = employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        if (reqVO.getId() != null) {
            HrmEmployeeSocialSecurityInfoDO socialSecurity = validateSocialSecurityExists(reqVO.getId());
            if (notEqual(socialSecurity.getEmployeeId(), reqVO.getEmployeeId())) {
                throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "社保信息");
            }
        }
        if (reqVO.getSchemeId() != null) {
            validateEmployeeEligible(employee);
            insuranceSchemeService.validateSchemeExists(reqVO.getSchemeId());
        }

        // 2. 保存员工社保信息
        HrmEmployeeSocialSecurityInfoDO socialSecurity = BeanUtils.toBean(
                reqVO, HrmEmployeeSocialSecurityInfoDO.class);
        HrmEmployeeSocialSecurityInfoDO dbSocialSecurity = socialSecurityInfoMapper
                .selectByEmployeeId(reqVO.getEmployeeId());
        if (socialSecurity.getId() == null && dbSocialSecurity != null) {
            socialSecurity.setId(dbSocialSecurity.getId());
        }
        socialSecurityInfoMapper.insertOrUpdate(socialSecurity);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
        return socialSecurity.getId();
    }

    @Override
    public HrmEmployeeSocialSecurityInfoDO validateSocialSecurityExists(Long id) {
        HrmEmployeeSocialSecurityInfoDO socialSecurity = socialSecurityInfoMapper.selectById(id);
        if (socialSecurity == null) {
            throw exception(EMPLOYEE_SOCIAL_SECURITY_NOT_EXISTS);
        }
        return socialSecurity;
    }

    @Override
    public HrmEmployeeSocialSecurityInfoDO getSocialSecurityByEmployeeId(Long employeeId) {
        return socialSecurityInfoMapper.selectByEmployeeId(employeeId);
    }

    @Override
    public List<HrmEmployeeSocialSecurityInfoDO> getSocialSecurityList() {
        return socialSecurityInfoMapper.selectList();
    }

    // TODO @AI：参考别的模块的 map 返回。应该是 lsit + CollectionUtils 去 convertMap；
    @Override
    public Map<Long, HrmEmployeeSocialSecurityInfoDO> getSocialSecurityMap(Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyMap();
        }
        return socialSecurityInfoMapper.selectListByEmployeeIds(employeeIds).stream()
                .collect(Collectors.toMap(HrmEmployeeSocialSecurityInfoDO::getEmployeeId, Function.identity(),
                        (first, ignored) -> first));
    }

    @Override
    public long getSocialSecurityCountBySchemeId(Long schemeId) {
        return socialSecurityInfoMapper.selectCount(HrmEmployeeSocialSecurityInfoDO::getSchemeId, schemeId);
    }

    @Override
    public Map<Long, Long> getSocialSecurityCountMapBySchemeIds(Collection<Long> schemeIds) {
        if (CollUtil.isEmpty(schemeIds)) {
            return Collections.emptyMap();
        }
        return socialSecurityInfoMapper.selectCountMapBySchemeIds(schemeIds);
    }

    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_INSURANCE_SCHEME_UPDATE_SUB_TYPE,
            bizNo = "{{#employeeId}}", success = HRM_EMPLOYEE_INSURANCE_SCHEME_UPDATE_SUCCESS)
    public void updateEmployeeScheme(Long employeeId, Long schemeId) {
        // 1. 校验员工和社保方案
        HrmEmployeeDO employee = employeeService.validateEmployeeExists(employeeId);
        validateEmployeeEligible(employee);
        HrmInsuranceSchemeDO newScheme = insuranceSchemeService.validateSchemeExists(schemeId);

        // 2. 创建或更新员工参保方案
        HrmEmployeeSocialSecurityInfoDO socialSecurity = socialSecurityInfoMapper.selectByEmployeeId(employeeId);
        HrmInsuranceSchemeDO oldScheme = socialSecurity == null || socialSecurity.getSchemeId() == null ? null
                : insuranceSchemeService.getScheme(socialSecurity.getSchemeId());
        if (socialSecurity == null) {
            socialSecurity = HrmEmployeeSocialSecurityInfoDO.builder().employeeId(employeeId).schemeId(schemeId)
                    .firstSocialSecurity(false).firstAccumulationFund(false).build();
            socialSecurityInfoMapper.insert(socialSecurity);
        } else {
            socialSecurityInfoMapper.updateById(new HrmEmployeeSocialSecurityInfoDO()
                    .setId(socialSecurity.getId()).setSchemeId(schemeId));
        }

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
        LogRecordContext.putVariable("oldSchemeName", oldScheme == null ? "未设置" : oldScheme.getName());
        LogRecordContext.putVariable("newSchemeName", newScheme.getName());
    }

    @Override
    public void updateSocialSecurityStartMonthIfAbsent(Long employeeId, LocalDate startMonth) {
        // 1. 起缴月份已存在时，无需重复更新
        HrmEmployeeSocialSecurityInfoDO socialSecurity = socialSecurityInfoMapper.selectByEmployeeId(employeeId);
        if (socialSecurity != null && socialSecurity.getSocialSecurityStartMonth() != null) {
            return;
        }

        // 2. 创建员工社保信息或回填起缴月份
        if (socialSecurity == null) {
            socialSecurity = HrmEmployeeSocialSecurityInfoDO.builder().employeeId(employeeId)
                    .firstSocialSecurity(false).firstAccumulationFund(false)
                    .socialSecurityStartMonth(startMonth).build();
            socialSecurityInfoMapper.insert(socialSecurity);
            return;
        }
        socialSecurityInfoMapper.updateById(new HrmEmployeeSocialSecurityInfoDO().setId(socialSecurity.getId())
                .setSocialSecurityStartMonth(startMonth));
    }

    // TODO @AI：status 不会出现这个情况把。。是不是有点额外校验了？
    /**
     * 校验员工是否可以设置参保方案
     *
     * @param employee 员工
     */
    private void validateEmployeeEligible(HrmEmployeeDO employee) {
        HrmEmployeeEntryStatusEnum entryStatus = HrmEmployeeEntryStatusEnum.valueOf(employee.getEntryStatus());
        if (!HrmEmployeeStatusEnum.FULL_TIME_STATUSES.contains(employee.getStatus())
                || entryStatus == null || entryStatus == HrmEmployeeEntryStatusEnum.LEFT) {
            throw exception(INSURANCE_EMP_STATUS_ILLEGAL);
        }
    }

}
