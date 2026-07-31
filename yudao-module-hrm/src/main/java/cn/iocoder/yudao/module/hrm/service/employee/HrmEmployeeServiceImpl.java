package cn.iocoder.yudao.module.hrm.service.employee;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.ChineseDate;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.framework.common.util.validation.ValidationUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeChangeRecordCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeConvertToFullTimeReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeDemoteReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeePromoteReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeRegularReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeTransferReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeImportExcelVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeImportRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeCancelQuitReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeConfirmEntryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeQuitReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeRehireReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.portal.employee.vo.employee.HrmPortalEmployeeUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.quitinfo.HrmEmployeeQuitInfoSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.salarycard.HrmEmployeeSalaryCardSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.employeeinfo.HrmInsuranceEmployeeInfoSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateStatusReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeQuitInfoDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitChannelDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeBirthdayTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeIdTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeQuitTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTodoTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import cn.iocoder.yudao.module.hrm.framework.excel.core.HrmRecruitChannelExcelColumnSelectFunction;
import cn.iocoder.yudao.module.hrm.service.insurance.HrmInsuranceEmployeeInfoService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitCandidateService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitChannelService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import static cn.hutool.core.util.ObjectUtil.defaultIfNull;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.afterNow;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.beforeOrEqualNow;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.getYearsBetween;
import static cn.iocoder.yudao.module.hrm.framework.excel.core.HrmRecruitChannelExcelColumnSelectFunction.formatOption;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CONFIRM_ENTRY_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CHANGE_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CHANGE_TYPE_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_IMPORT_LIST_IS_EMPTY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_JOB_NUMBER_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_LEADER_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_MOBILE_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_PROFILE_FIELD_REQUIRED;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_QUIT_CANCEL_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_QUIT_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_QUIT_TIME_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_REHIRE_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_USER_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_CREATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_CREATE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_CANCEL_QUIT_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_CANCEL_QUIT_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_CONFIRM_ENTRY_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_CONFIRM_ENTRY_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_DELETE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_DELETE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_DEMOTE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_DEMOTE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_FULL_TIME_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_FULL_TIME_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_PROFILE_UPDATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_PROFILE_UPDATE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_PROMOTE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_PROMOTE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_QUIT_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_QUIT_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_REGULAR_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_REGULAR_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_REHIRE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_REHIRE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_TRANSFER_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_TRANSFER_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_UPDATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_UPDATE_SUCCESS;

/**
 * HRM 员工档案 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class HrmEmployeeServiceImpl implements HrmEmployeeService {

    @Resource
    private HrmEmployeeMapper employeeMapper;

    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;

    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmRecruitChannelService recruitChannelService;
    @Resource
    private HrmEmployeeFieldConfigService employeeFieldConfigService;
    @Resource
    private HrmEmployeeChangeRecordService employeeChangeRecordService;
    @Resource
    private HrmEmployeeQuitInfoService employeeQuitInfoService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmEmployeeSalaryCardService employeeSalaryCardService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmInsuranceEmployeeInfoService insuranceEmployeeInfoService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmRecruitCandidateService recruitCandidateService;
    @Resource
    private TransactionTemplate transactionTemplate;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CONFIRM_ENTRY_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_EMPLOYEE_CONFIRM_ENTRY_SUCCESS)
    public void confirmEmployeeEntry(HrmEmployeeConfirmEntryReqVO reqVO) {
        // 1. 校验员工状态和完整固定字段
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getId());
        if (ObjUtil.notEqual(HrmEmployeeEntryStatusEnum.PENDING_ENTRY.getStatus(), employee.getEntryStatus())) {
            throw exception(EMPLOYEE_CONFIRM_ENTRY_STATUS_INVALID);
        }
        reqVO.setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus());
        ValidationUtils.validate(reqVO);
        employeeFieldConfigService.validateEmployeeCreateFields(
                reqVO, HrmEmployeeEntryStatusEnum.ACTIVE.getStatus());
        validateEmployeeForCreateOrUpdate(employee.getId(), reqVO);

        // 2. 保存完整员工固定字段并确认入职
        HrmEmployeeDO updateObj = buildEmployee(reqVO).setId(employee.getId())
                .setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus()).setLeaveDate(null);
        employeeMapper.updateForEntryById(updateObj);

        // 3. 同步招聘候选人状态
        if (employee.getCandidateId() != null) {
            recruitCandidateService.updateRecruitCandidateStatus(new HrmRecruitCandidateUpdateStatusReqVO()
                    .setId(employee.getCandidateId()).setStatus(HrmRecruitCandidateStatusEnum.JOINED.getStatus()));
        }

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_REHIRE_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_REHIRE_SUCCESS)
    public void rehireEmployee(HrmEmployeeRehireReqVO reqVO) {
        // 1. 校验员工和再入职信息
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        if (ObjUtil.notEqual(HrmEmployeeEntryStatusEnum.LEFT.getStatus(), employee.getEntryStatus())) {
            throw exception(EMPLOYEE_REHIRE_STATUS_INVALID);
        }
        reqVO.setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus());
        ValidationUtils.validate(reqVO);
        employeeFieldConfigService.validateEmployeeCreateFields(
                reqVO, HrmEmployeeEntryStatusEnum.ACTIVE.getStatus());
        validateEmployeeForCreateOrUpdate(employee.getId(), reqVO);

        // 2.1 计算试用期和转正日期
        int probation = defaultIfNull(reqVO.getProbation(), 0);
        Integer status = reqVO.getStatus();
        LocalDateTime regularDate = null;
        if (HrmEmployeeTypeEnum.FORMAL.getType().equals(reqVO.getType())) {
            regularDate = reqVO.getEntryDate().plusMonths(probation);
            status = regularDate.isAfter(LocalDateTime.now())
                    ? HrmEmployeeStatusEnum.PROBATION.getStatus() : HrmEmployeeStatusEnum.REGULAR.getStatus();
        } else {
            probation = 0;
        }
        LocalDateTime companyAgeStartDate = defaultIfNull(reqVO.getCompanyAgeStartDate(), reqVO.getEntryDate());
        // 2.2 保存再入职异动记录
        createEmployeeChangeRecord(BeanUtils.toBean(
                reqVO, HrmEmployeeChangeRecordCreateReqVO.class)
                .setNewDeptId(reqVO.getDeptId()).setNewPostName(reqVO.getPostName())
                .setNewPostLevel(reqVO.getPostLevel()).setNewWorkAddress(reqVO.getWorkAddress())
                .setNewLeaderEmployeeId(reqVO.getLeaderEmployeeId())
                .setProbation(probation).setEffectTime(reqVO.getEntryDate()),
                employee, HrmEmployeeChangeTypeEnum.REHIRE.getType());
        // 2.3 清理原离职信息
        employeeQuitInfoService.deleteEmployeeQuitInfo(employee.getId());

        // 3. 更新员工档案
        HrmEmployeeDO updateObj = BeanUtils.toBean(reqVO, HrmEmployeeDO.class);
        normalizeEmployeePersonalInfo(updateObj);
        updateObj.setId(employee.getId())
                .setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus()).setEntryDate(reqVO.getEntryDate())
                .setCompanyAgeStartDate(companyAgeStartDate)
                .setCompanyAge(getYearsBetween(companyAgeStartDate.toLocalDate(), LocalDate.now()))
                .setType(reqVO.getType()).setStatus(status).setProbation(probation).setRegularDate(regularDate)
                .setDeptId(reqVO.getDeptId()).setLeaderEmployeeId(reqVO.getLeaderEmployeeId())
                .setPostName(reqVO.getPostName()).setPostLevel(reqVO.getPostLevel())
                .setWorkCity(reqVO.getWorkCity()).setWorkAddress(reqVO.getWorkAddress())
                .setWorkDetailAddress(reqVO.getWorkDetailAddress()).setLeaveDate(null);
        employeeMapper.updateForEntryById(updateObj);

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_REGULAR_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_REGULAR_SUCCESS)
    public void regularEmployee(HrmEmployeeRegularReqVO reqVO) {
        // 1. 校验员工
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        validateEmployeeInService(employee, HrmEmployeeChangeTypeEnum.REGULAR);
        if (ObjUtil.notEqual(HrmEmployeeStatusEnum.PROBATION.getStatus(), employee.getStatus())) {
            throw exception(EMPLOYEE_CHANGE_STATUS_INVALID, HrmEmployeeChangeTypeEnum.REGULAR.getName());
        }

        // 2. 创建转正记录
        HrmEmployeeChangeRecordCreateReqVO changeRecord = createEmployeeChangeRecord(
                BeanUtils.toBean(reqVO, HrmEmployeeChangeRecordCreateReqVO.class),
                employee, HrmEmployeeChangeTypeEnum.REGULAR.getType());

        // 3. 立即应用已生效的转正
        if (beforeOrEqualNow(changeRecord.getEffectTime())) {
            employeeMapper.updateById(new HrmEmployeeDO().setId(employee.getId())
                    .setRegularDate(changeRecord.getEffectTime())
                    .setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus())
                    .setStatus(HrmEmployeeStatusEnum.REGULAR.getStatus())
                    .setProbation(changeRecord.getProbation()));
        }

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_TRANSFER_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_TRANSFER_SUCCESS)
    public void transferEmployee(HrmEmployeeTransferReqVO reqVO) {
        // 1. 校验员工
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        validatePositionChange(employee, HrmEmployeeChangeTypeEnum.TRANSFER,
                reqVO.getNewDeptId(), reqVO.getNewLeaderEmployeeId());

        // 2. 创建调岗记录
        HrmEmployeeChangeRecordCreateReqVO changeRecord = createEmployeeChangeRecord(
                BeanUtils.toBean(reqVO, HrmEmployeeChangeRecordCreateReqVO.class),
                employee, HrmEmployeeChangeTypeEnum.TRANSFER.getType());

        // 3. 立即应用已生效的调岗
        if (beforeOrEqualNow(changeRecord.getEffectTime())) {
            employeeMapper.updatePositionById(changeRecord.getEmployeeId(), changeRecord.getNewDeptId(),
                    changeRecord.getNewPostName(), changeRecord.getNewPostLevel(),
                    changeRecord.getNewWorkAddress(), changeRecord.getNewLeaderEmployeeId());
        }

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_PROMOTE_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_PROMOTE_SUCCESS)
    public void promoteEmployee(HrmEmployeePromoteReqVO reqVO) {
        // 1. 校验员工
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        validatePositionChange(employee, HrmEmployeeChangeTypeEnum.PROMOTION,
                reqVO.getNewDeptId(), reqVO.getNewLeaderEmployeeId());

        // 2. 创建晋升记录
        HrmEmployeeChangeRecordCreateReqVO changeRecord = createEmployeeChangeRecord(
                BeanUtils.toBean(reqVO, HrmEmployeeChangeRecordCreateReqVO.class),
                employee, HrmEmployeeChangeTypeEnum.PROMOTION.getType());

        // 3. 立即应用已生效的晋升
        if (beforeOrEqualNow(changeRecord.getEffectTime())) {
            employeeMapper.updatePositionById(changeRecord.getEmployeeId(), changeRecord.getNewDeptId(),
                    changeRecord.getNewPostName(), changeRecord.getNewPostLevel(),
                    changeRecord.getNewWorkAddress(), changeRecord.getNewLeaderEmployeeId());
        }

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_DEMOTE_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_DEMOTE_SUCCESS)
    public void demoteEmployee(HrmEmployeeDemoteReqVO reqVO) {
        // 1. 校验员工
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        validatePositionChange(employee, HrmEmployeeChangeTypeEnum.DEMOTION,
                reqVO.getNewDeptId(), reqVO.getNewLeaderEmployeeId());

        // 2. 创建降级记录
        HrmEmployeeChangeRecordCreateReqVO changeRecord = createEmployeeChangeRecord(
                BeanUtils.toBean(reqVO, HrmEmployeeChangeRecordCreateReqVO.class),
                employee, HrmEmployeeChangeTypeEnum.DEMOTION.getType());

        // 3. 立即应用已生效的降级
        if (beforeOrEqualNow(changeRecord.getEffectTime())) {
            employeeMapper.updatePositionById(changeRecord.getEmployeeId(), changeRecord.getNewDeptId(),
                    changeRecord.getNewPostName(), changeRecord.getNewPostLevel(),
                    changeRecord.getNewWorkAddress(), changeRecord.getNewLeaderEmployeeId());
        }

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_FULL_TIME_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_FULL_TIME_SUCCESS)
    public void convertEmployeeToFullTime(HrmEmployeeConvertToFullTimeReqVO reqVO) {
        // 1. 校验员工
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        validateEmployeeInService(employee, HrmEmployeeChangeTypeEnum.FULL_TIME);
        if (!HrmEmployeeStatusEnum.CONVERTIBLE_TO_FULL_TIME_STATUSES.contains(employee.getStatus())) {
            throw exception(EMPLOYEE_CHANGE_STATUS_INVALID, HrmEmployeeChangeTypeEnum.FULL_TIME.getName());
        }

        // 2. 创建转为全职记录
        HrmEmployeeChangeRecordCreateReqVO changeRecord = createEmployeeChangeRecord(
                BeanUtils.toBean(reqVO, HrmEmployeeChangeRecordCreateReqVO.class),
                employee, HrmEmployeeChangeTypeEnum.FULL_TIME.getType());

        // 3. 立即应用已生效的转为全职
        if (beforeOrEqualNow(changeRecord.getEffectTime())) {
            employeeMapper.updateById(new HrmEmployeeDO().setId(employee.getId())
                    .setType(HrmEmployeeTypeEnum.FORMAL.getType())
                    .setStatus(HrmEmployeeStatusEnum.REGULAR.getStatus()));
        }

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void applyEmployeeChange(HrmEmployeeChangeRecordDO changeRecord) {
        if (HrmEmployeeChangeTypeEnum.REGULAR.getType().equals(changeRecord.getType())) {
            employeeMapper.updateById(new HrmEmployeeDO().setId(changeRecord.getEmployeeId())
                    .setRegularDate(changeRecord.getEffectTime())
                    .setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus())
                    .setStatus(HrmEmployeeStatusEnum.REGULAR.getStatus())
                    .setProbation(changeRecord.getProbation()));
            return;
        }
        if (ObjectUtils.equalsAny(changeRecord.getType(), HrmEmployeeChangeTypeEnum.TRANSFER.getType(),
                HrmEmployeeChangeTypeEnum.PROMOTION.getType(), HrmEmployeeChangeTypeEnum.DEMOTION.getType())) {
            employeeMapper.updatePositionById(changeRecord.getEmployeeId(), changeRecord.getNewDeptId(),
                    changeRecord.getNewPostName(), changeRecord.getNewPostLevel(),
                    changeRecord.getNewWorkAddress(), changeRecord.getNewLeaderEmployeeId());
            return;
        }
        if (HrmEmployeeChangeTypeEnum.FULL_TIME.getType().equals(changeRecord.getType())) {
            employeeMapper.updateById(new HrmEmployeeDO().setId(changeRecord.getEmployeeId())
                    .setType(HrmEmployeeTypeEnum.FORMAL.getType())
                    .setStatus(HrmEmployeeStatusEnum.REGULAR.getStatus()));
            return;
        }
        throw exception(EMPLOYEE_CHANGE_TYPE_INVALID, changeRecord.getType());
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeListByRegularDate(LocalDate regularDate) {
        return employeeMapper.selectListByRegularDate(regularDate);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void applyEmployeeRegular(Long employeeId) {
        employeeMapper.updateById(new HrmEmployeeDO().setId(employeeId)
                .setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus())
                .setStatus(HrmEmployeeStatusEnum.REGULAR.getStatus()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean applyEmployeeQuit(HrmEmployeeQuitInfoDO quitInfo) {
        // 1. 校验员工
        HrmEmployeeDO employee = employeeMapper.selectById(quitInfo.getEmployeeId());
        if (employee == null) {
            return false;
        }

        // 2. 更新员工离职状态
        LocalDate companyAgeStartDate = employee.getCompanyAgeStartDate() == null
                ? null : employee.getCompanyAgeStartDate().toLocalDate();
        employeeMapper.updateById(new HrmEmployeeDO().setId(employee.getId())
                .setEntryStatus(HrmEmployeeEntryStatusEnum.LEFT.getStatus())
                .setLeaveDate(quitInfo.getPlanQuitTime())
                .setCompanyAge(getYearsBetween(companyAgeStartDate, quitInfo.getPlanQuitTime().toLocalDate())));
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_QUIT_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_QUIT_SUCCESS)
    public void quitEmployee(HrmEmployeeQuitReqVO reqVO) {
        // 1. 校验员工状态和离职信息
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        if (ObjectUtils.notEqualsAny(employee.getEntryStatus(), HrmEmployeeEntryStatusEnum.ACTIVE.getStatus(),
                HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus(),
                HrmEmployeeEntryStatusEnum.LEFT.getStatus())) {
            throw exception(EMPLOYEE_QUIT_STATUS_INVALID);
        }
        boolean alreadyLeft = HrmEmployeeEntryStatusEnum.LEFT.getStatus().equals(employee.getEntryStatus());
        if (alreadyLeft && afterNow(reqVO.getPlanQuitTime())) {
            throw exception(EMPLOYEE_QUIT_TIME_INVALID);
        }

        // 2. 保存离职信息
        if (HrmEmployeeQuitTypeEnum.RETIREMENT.getType().equals(reqVO.getType())) {
            reqVO.setReason(null);
        }
        HrmEmployeeQuitInfoSaveReqVO quitInfo = BeanUtils.toBean(reqVO, HrmEmployeeQuitInfoSaveReqVO.class)
                .setApplyQuitTime(reqVO.getApplyQuitTime().toLocalDate().atStartOfDay())
                .setSalarySettlementTime(reqVO.getSalarySettlementTime().toLocalDate().atStartOfDay())
                .setOldEmployeeStatus(employee.getStatus());
        employeeQuitInfoService.saveEmployeeQuitInfo(quitInfo);

        // 3. 更新员工离职状态
        boolean effectiveImmediately = beforeOrEqualNow(reqVO.getPlanQuitTime());
        Integer entryStatus = alreadyLeft ? HrmEmployeeEntryStatusEnum.LEFT.getStatus()
                : HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus();
        Integer companyAge = null;
        if (alreadyLeft || effectiveImmediately) {
            entryStatus = HrmEmployeeEntryStatusEnum.LEFT.getStatus();
            companyAge = getYearsBetween(employee.getCompanyAgeStartDate() != null
                    ? employee.getCompanyAgeStartDate().toLocalDate() : null, reqVO.getPlanQuitTime().toLocalDate());
        }
        employeeMapper.updateById(new HrmEmployeeDO().setId(reqVO.getEmployeeId())
                .setEntryStatus(entryStatus).setLeaveDate(reqVO.getPlanQuitTime()).setCompanyAge(companyAge));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CANCEL_QUIT_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_CANCEL_QUIT_SUCCESS)
    public void cancelEmployeeQuit(HrmEmployeeCancelQuitReqVO reqVO) {
        // 1. 校验员工和离职信息
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        if (ObjUtil.notEqual(HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus(), employee.getEntryStatus())) {
            throw exception(EMPLOYEE_QUIT_CANCEL_STATUS_INVALID);
        }
        employeeQuitInfoService.validateQuitInfoByEmployeeId(reqVO.getEmployeeId());

        // 2. 删除离职信息
        employeeQuitInfoService.deleteEmployeeQuitInfo(reqVO.getEmployeeId());

        // 3. 恢复员工在职状态
        employeeMapper.updateById(new HrmEmployeeDO().setId(reqVO.getEmployeeId())
                .setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus()));
        employeeMapper.updateLeaveDateById(reqVO.getEmployeeId(), null);

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CREATE_SUB_TYPE,
            bizNo = "{{#employee.id}}", success = HRM_EMPLOYEE_CREATE_SUCCESS)
    public Long createEmployee(HrmEmployeeSaveReqVO createReqVO) {
        // 1. 校验员工档案及其关联数据
        employeeFieldConfigService.validateEmployeeCreateFields(createReqVO, createReqVO.getEntryStatus());
        validateEmployeeForCreateOrUpdate(null, createReqVO);

        // 2. 插入员工档案
        HrmEmployeeDO employee = buildEmployee(createReqVO);
        employeeMapper.insert(employee);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
        return employee.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = HRM_EMPLOYEE_UPDATE_SUCCESS)
    public void updateEmployee(HrmEmployeeSaveReqVO updateReqVO) {
        // 1. 校验员工档案及其关联数据
        HrmEmployeeDO employee = validateEmployeeForCreateOrUpdate(updateReqVO.getId(), updateReqVO);

        // 2. 更新员工档案
        HrmEmployeeDO updateObj = buildEmployeeForUpdate(updateReqVO, employee);
        employeeMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(employee, HrmEmployeeSaveReqVO.class));
    }

    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_DELETE_SUB_TYPE,
            bizNo = "{{#employee.id}}", success = HRM_EMPLOYEE_DELETE_SUCCESS)
    public void deleteEmployee(Long id) {
        // 1. 校验员工档案是否存在
        HrmEmployeeDO employee = validateEmployeeExists(id);

        // 2. 删除员工档案
        employeeMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteEmployeeList(List<Long> ids) {
        // 1. 查询员工
        List<HrmEmployeeDO> employees = employeeMapper.selectByIds(ids);
        if (CollUtil.isEmpty(employees)) {
            return;
        }

        // 2. 删除员工
        for (HrmEmployeeDO employee : employees) {
            getSelf().deleteEmployee(employee.getId());
        }
    }

    @Override
    public void updateEmployeeChannelByChannelId(Long channelId, Long newChannelId) {
        employeeMapper.updateChannelIdByChannelId(channelId, newChannelId);
    }

    @Override
    public HrmEmployeeDO getEmployee(Long id) {
        if (id == null) {
            return null;
        }
        return employeeMapper.selectById(id);
    }

    @Override
    public HrmEmployeeDO getEmployeeByUserId(Long userId) {
        if (userId == null) {
            return null;
        }
        return employeeMapper.selectByUserId(userId);
    }

    @Override
    public HrmEmployeeDO getEmployeeByJobNumber(String jobNumber) {
        return employeeMapper.selectByJobNumber(jobNumber);
    }

    @Override
    public HrmEmployeeDO validateEmployeeExists(Long id) {
        HrmEmployeeDO employee = employeeMapper.selectById(id);
        if (employee == null) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
        return employee;
    }

    @Override
    public void validateEmployeeListExists(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        Set<Long> employeeIds = new HashSet<>(ids);
        if (getEmployeeListByIds(employeeIds).size() != employeeIds.size()) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
    }

    @Override
    public HrmEmployeeDO getEmployeeByCandidateId(Long candidateId) {
        return employeeMapper.selectByCandidateId(candidateId);
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeListByCandidateIds(Collection<Long> candidateIds) {
        if (CollUtil.isEmpty(candidateIds)) {
            return Collections.emptyList();
        }
        return employeeMapper.selectListByCandidateIds(candidateIds);
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeListByIds(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return employeeMapper.selectByIds(ids);
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeListByEntryStatus(Collection<Integer> entryStatuses) {
        if (CollUtil.isEmpty(entryStatuses)) {
            return Collections.emptyList();
        }
        return employeeMapper.selectListByEntryStatus(entryStatuses);
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeListByDeptIds(Collection<Long> deptIds) {
        if (CollUtil.isEmpty(deptIds)) {
            return Collections.emptyList();
        }
        return employeeMapper.selectListByDeptIds(deptIds);
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeListByLeaderEmployeeId(Long leaderEmployeeId) {
        return employeeMapper.selectListByLeaderEmployeeId(leaderEmployeeId);
    }

    @Override
    public PageResult<HrmEmployeeDO> getEmployeePage(HrmEmployeePageReqVO pageReqVO) {
        prepareEmployeeTodoFilter(pageReqVO);
        return employeeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeList(HrmEmployeeListReqVO listReqVO) {
        return employeeMapper.selectList(BeanUtils.toBean(listReqVO, HrmEmployeePageReqVO.class));
    }

    @Override
    public HrmEmployeeImportRespVO importEmployeeList(List<HrmEmployeeImportExcelVO> importEmployees, boolean updateSupport) {
        // 1. 参数校验
        if (CollUtil.isEmpty(importEmployees)) {
            throw exception(EMPLOYEE_IMPORT_LIST_IS_EMPTY);
        }

        // 2. 遍历，逐个创建 or 更新
        HrmEmployeeImportRespVO respVO = HrmEmployeeImportRespVO.builder()
                .createJobNumbers(new ArrayList<>()).updateJobNumbers(new ArrayList<>())
                .failureJobNumbers(new LinkedHashMap<>()).build();
        // TODO @AI：这个解析，可以放到 function 里么？excel 自带的？；；；如果不行，可以通过 erpexcelutils 简化么？
        List<HrmRecruitChannelDO> recruitChannels = recruitChannelService.getRecruitChannelSimpleList();
        Map<String, Long> recruitChannelOptionIdMap = convertMap(recruitChannels,
                HrmRecruitChannelExcelColumnSelectFunction::formatOption, HrmRecruitChannelDO::getId);
        Map<String, List<Long>> recruitChannelNameIdMap = new HashMap<>();
        recruitChannels.forEach(channel -> recruitChannelNameIdMap
                .computeIfAbsent(channel.getName(), key -> new ArrayList<>()).add(channel.getId()));
        AtomicInteger index = new AtomicInteger(1);
        importEmployees.forEach(importEmployee -> {
            int currentIndex = index.getAndIncrement();
            String key = getImportKey(importEmployee, currentIndex);
            HrmEmployeeSaveReqVO saveReqVO = BeanUtils.toBean(importEmployee, HrmEmployeeSaveReqVO.class);
            if (StrUtil.isNotBlank(importEmployee.getChannelName())) {
                Long recruitChannelId = recruitChannelOptionIdMap.get(importEmployee.getChannelName());
                List<Long> recruitChannelIds = recruitChannelNameIdMap.get(importEmployee.getChannelName());
                if (recruitChannelId == null && CollUtil.size(recruitChannelIds) > 1) {
                    respVO.getFailureJobNumbers().put(key, "招聘渠道名称重复，请从下拉框选择“名称（ID）”");
                    return;
                }
                if (recruitChannelId == null && CollUtil.size(recruitChannelIds) == 1) {
                    recruitChannelId = CollUtil.getFirst(recruitChannelIds);
                }
                if (recruitChannelId == null) {
                    respVO.getFailureJobNumbers().put(key, RECRUIT_CHANNEL_NOT_EXISTS.getMsg());
                    return;
                }
                saveReqVO.setChannelId(recruitChannelId);
            }
            // 2.1 校验员工、工资卡和社保字段
            try {
                ValidationUtils.validate(saveReqVO);
                validateImportedEmployeeResources(importEmployee);
            } catch (ConstraintViolationException ex) {
                respVO.getFailureJobNumbers().put(key, ex.getMessage());
                return;
            }

            HrmEmployeeDO existEmployee = getImportExistEmployee(importEmployee);
            // 2.2 已存在且不允许更新时，记录失败
            if (existEmployee != null && !updateSupport) {
                respVO.getFailureJobNumbers().put(key, "员工档案已存在");
                return;
            }

            // 2.3 在独立事务内保存员工及其工资卡、社保信息
            try {
                transactionTemplate.executeWithoutResult(status -> {
                    validateEmployeeForCreateOrUpdate(
                            existEmployee == null ? null : existEmployee.getId(), saveReqVO);
                    HrmEmployeeDO importedEmployee = buildImportedEmployee(saveReqVO);
                    if (existEmployee == null) {
                        employeeMapper.insert(importedEmployee);
                    } else {
                        importedEmployee.setId(existEmployee.getId());
                        employeeMapper.updateById(importedEmployee);
                    }
                    saveImportedEmployeeResources(importedEmployee.getId(), importEmployee);
                });
                if (existEmployee == null) {
                    respVO.getCreateJobNumbers().add(key);
                } else {
                    respVO.getUpdateJobNumbers().add(key);
                }
            } catch (Exception ex) {
                if (ex instanceof ConstraintViolationException || ex instanceof ServiceException) {
                    respVO.getFailureJobNumbers().put(key, ex.getMessage());
                } else {
                    log.error("[importEmployeeList][员工({}) 导入异常]", key, ex);
                    respVO.getFailureJobNumbers().put(key, "导入异常");
                }
            }
        });
        return respVO;
    }

    @Override
    public Map<Integer, Long> getEmployeeStatusCount(HrmEmployeePageReqVO pageReqVO) {
        prepareEmployeeTodoFilter(pageReqVO);
        Map<Integer, Long> countMap = new LinkedHashMap<>();
        for (HrmEmployeeStatusTabEnum statusTab : HrmEmployeeStatusTabEnum.values()) {
            countMap.put(statusTab.getStatus(), 0L);
        }
        for (Map<String, Object> record : employeeMapper.selectCountListByStatus(pageReqVO)) {
            Integer status = MapUtil.getInt(record, "status");
            Integer entryStatus = MapUtil.getInt(record, "entryStatus");
            Long count = MapUtil.getLong(record, "count");
            if (count == null) {
                continue;
            }
            // 在职人数包含“在职”和“待离职”，并继续按员工状态统计
            if (HrmEmployeeEntryStatusEnum.ACTIVE_STATUSES.contains(entryStatus)) {
                addStatusCount(countMap, HrmEmployeeStatusTabEnum.ACTIVE.getStatus(), count);
                if (HrmEmployeeStatusEnum.valueOf(status) != null) {
                    addStatusCount(countMap, status, count);
                }
                if (HrmEmployeeStatusEnum.FULL_TIME_STATUSES.contains(status)) {
                    addStatusCount(countMap, HrmEmployeeStatusTabEnum.FULL_TIME.getStatus(), count);
                }
            }
            if (HrmEmployeeEntryStatusEnum.PENDING_ENTRY.getStatus().equals(entryStatus)) {
                addStatusCount(countMap, HrmEmployeeStatusTabEnum.PENDING_ENTRY.getStatus(), count);
            } else if (HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus().equals(entryStatus)) {
                addStatusCount(countMap, HrmEmployeeStatusTabEnum.PENDING_LEAVE.getStatus(), count);
            } else if (HrmEmployeeEntryStatusEnum.LEFT.getStatus().equals(entryStatus)) {
                addStatusCount(countMap, HrmEmployeeStatusTabEnum.LEFT.getStatus(), count);
            }
        }
        return countMap;
    }

    @Override
    public Map<Long, Map<Integer, Long>> getEmployeeCountMapByDeptAndType() {
        // TODO DONE @AI：先完成一次聚合查询，再统一转换为部门与聘用形式数量映射。
        // 1. 查询各部门在职员工的聘用形式数量
        List<Map<String, Object>> countList = employeeMapper.selectCountListByDeptIdAndType(
                HrmEmployeeEntryStatusEnum.ACTIVE_STATUSES);

        // 2. 转换为部门编号、聘用形式与数量的映射
        Map<Long, Map<Integer, Long>> countMap = new LinkedHashMap<>();
        for (Map<String, Object> record : countList) {
            Long deptId = MapUtil.getLong(record, "deptId");
            Integer type = MapUtil.getInt(record, "type");
            Long count = MapUtil.getLong(record, "count");
            if (deptId == null || count == null) {
                continue;
            }
            countMap.computeIfAbsent(deptId, key -> new LinkedHashMap<>()).put(type, count);
        }
        return countMap;
    }

    @Override
    public Map<Integer, Long> getEmployeeSurveyCountMap() {
        LocalDate monthStartDate = LocalDate.now().withDayOfMonth(1);
        return employeeMapper.selectCountMapBySurveyType(
                monthStartDate.atStartOfDay(), monthStartDate.plusMonths(1).atStartOfDay());
    }

    /**
     * 准备生日待办所需的本月公历和农历日期条件。
     */
    private void prepareEmployeeTodoFilter(HrmEmployeePageReqVO pageReqVO) {
        if (ObjUtil.notEqual(HrmEmployeeTodoTypeEnum.BIRTHDAY.getType(), pageReqVO.getTodoType())) {
            return;
        }
        LocalDate monthStartDate = LocalDate.now().withDayOfMonth(1);
        LocalDate nextMonthStartDate = monthStartDate.plusMonths(1);
        Set<String> solarBirthdays = new LinkedHashSet<>();
        Set<String> lunarBirthdays = new LinkedHashSet<>();
        for (LocalDate date = monthStartDate; date.isBefore(nextMonthStartDate); date = date.plusDays(1)) {
            solarBirthdays.add(String.format("%02d%02d", date.getMonthValue(), date.getDayOfMonth()));
            ChineseDate chineseDate = new ChineseDate(Date.from(
                    date.atStartOfDay(ZoneId.systemDefault()).toInstant()));
            lunarBirthdays.add(String.format("%02d%02d", chineseDate.getMonth(), chineseDate.getDay()));
        }
        pageReqVO.setTodoSolarBirthdays(new ArrayList<>(solarBirthdays));
        pageReqVO.setTodoLunarBirthdays(new ArrayList<>(lunarBirthdays));
    }

    // ==================== 员工个人操作 ====================

    @Override
    public HrmEmployeeDO validateEmployeeBySelf(Long userId) {
        HrmEmployeeDO employee = getEmployeeByUserId(userId);
        if (employee == null) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
        return employee;
    }

    @Override
    @SuppressWarnings("ExtractMethodRecommender")
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_PROFILE_UPDATE_SUB_TYPE,
            bizNo = "{{#employee.id}}", success = HRM_EMPLOYEE_PROFILE_UPDATE_SUCCESS)
    public void updateEmployeeBySelf(Long userId, HrmPortalEmployeeUpdateReqVO updateReqVO) {
        // 1. 校验员工档案和可编辑字段
        HrmEmployeeDO employee = validateEmployeeBySelf(userId);
        Set<String> editableFields = employeeFieldConfigService.getEditableArchiveFieldNames();
        if (CollUtil.isEmpty(editableFields)) {
            return;
        }
        if (editableFields.contains(HrmEmployeeArchiveFieldEnum.NAME.getName())
                && StrUtil.isBlank(updateReqVO.getName())) {
            throw exception(EMPLOYEE_PROFILE_FIELD_REQUIRED,
                    HrmEmployeeArchiveFieldEnum.NAME.getTitle());
        }
        if (editableFields.contains(HrmEmployeeArchiveFieldEnum.MOBILE.getName())
                && StrUtil.isNotBlank(updateReqVO.getMobile())) {
            validateMobileUnique(employee.getId(), updateReqVO.getMobile());
        }

        // 2.1 按字段白名单构造员工档案
        HrmEmployeeDO updateObj = new HrmEmployeeDO().setId(employee.getId())
                .setName(editableFields.contains(HrmEmployeeArchiveFieldEnum.NAME.getName())
                        ? updateReqVO.getName() : employee.getName())
                .setMobile(editableFields.contains(HrmEmployeeArchiveFieldEnum.MOBILE.getName())
                        ? updateReqVO.getMobile() : employee.getMobile())
                .setEmail(editableFields.contains(HrmEmployeeArchiveFieldEnum.EMAIL.getName())
                        ? updateReqVO.getEmail() : employee.getEmail())
                .setCountry(editableFields.contains(HrmEmployeeArchiveFieldEnum.COUNTRY.getName())
                        ? updateReqVO.getCountry() : employee.getCountry())
                .setNation(editableFields.contains(HrmEmployeeArchiveFieldEnum.NATION.getName())
                        ? updateReqVO.getNation() : employee.getNation())
                .setIdType(editableFields.contains(HrmEmployeeArchiveFieldEnum.ID_TYPE.getName())
                        ? updateReqVO.getIdType() : employee.getIdType())
                .setIdNumber(editableFields.contains(HrmEmployeeArchiveFieldEnum.ID_NUMBER.getName())
                        ? updateReqVO.getIdNumber() : employee.getIdNumber())
                .setSex(editableFields.contains(HrmEmployeeArchiveFieldEnum.SEX.getName())
                        ? updateReqVO.getSex() : employee.getSex())
                .setNativePlace(editableFields.contains(HrmEmployeeArchiveFieldEnum.NATIVE_PLACE.getName())
                        ? updateReqVO.getNativePlace() : employee.getNativePlace())
                .setDateOfBirth(editableFields.contains(HrmEmployeeArchiveFieldEnum.DATE_OF_BIRTH.getName())
                        ? updateReqVO.getDateOfBirth() : employee.getDateOfBirth())
                .setBirthdayType(editableFields.contains(HrmEmployeeArchiveFieldEnum.BIRTHDAY_TYPE.getName())
                        ? updateReqVO.getBirthdayType() : employee.getBirthdayType())
                .setBirthday(editableFields.contains(HrmEmployeeArchiveFieldEnum.BIRTHDAY.getName())
                        ? updateReqVO.getBirthday() : employee.getBirthday())
                .setAddress(editableFields.contains(HrmEmployeeArchiveFieldEnum.ADDRESS.getName())
                        ? updateReqVO.getAddress() : employee.getAddress())
                .setHighestEducation(editableFields.contains(
                        HrmEmployeeArchiveFieldEnum.HIGHEST_EDUCATION.getName())
                        ? updateReqVO.getHighestEducation() : employee.getHighestEducation());
        normalizeEmployeePersonalInfo(updateObj);
        // 2.2 更新员工档案。出生日期、年龄和生日随证件及生日配置联动更新
        Set<String> updateFields = new HashSet<>(editableFields);
        if (updateFields.contains(HrmEmployeeArchiveFieldEnum.ID_TYPE.getName())
                || updateFields.contains(HrmEmployeeArchiveFieldEnum.ID_NUMBER.getName())) {
            updateFields.add(HrmEmployeeArchiveFieldEnum.DATE_OF_BIRTH.getName());
        }
        if (updateFields.contains(HrmEmployeeArchiveFieldEnum.DATE_OF_BIRTH.getName())) {
            updateFields.add(HrmEmployeeArchiveFieldEnum.AGE.getName());
            updateFields.add(HrmEmployeeArchiveFieldEnum.BIRTHDAY.getName());
        }
        if (updateFields.contains(HrmEmployeeArchiveFieldEnum.BIRTHDAY_TYPE.getName())) {
            updateFields.add(HrmEmployeeArchiveFieldEnum.BIRTHDAY.getName());
        }
        employeeMapper.updateProfile(updateObj, updateFields);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(employee, HrmPortalEmployeeUpdateReqVO.class));
    }

    private HrmEmployeeDO validateEmployeeForCreateOrUpdate(Long id, HrmEmployeeSaveReqVO reqVO) {
        // 1. 校验员工档案是否存在
        HrmEmployeeDO employee = id != null ? validateEmployeeExists(id) : null;
        // 2. 校验工号、后台用户和手机号的唯一性
        validateEmployeeUnique(id, reqVO);
        // 3. 校验关联的后台用户和部门
        if (reqVO.getUserId() != null) {
            adminUserApi.validateUser(reqVO.getUserId());
        }
        // 4. 校验部门和直属上级
        validateDeptAndLeader(id, reqVO.getDeptId(), reqVO.getLeaderEmployeeId());
        // 5. 校验招聘渠道
        if (reqVO.getChannelId() != null) {
            recruitChannelService.validateRecruitChannelExists(reqVO.getChannelId());
        }
        return employee;
    }

    private void validatePositionChange(HrmEmployeeDO employee, HrmEmployeeChangeTypeEnum changeType,
                                        Long newDeptId, Long newLeaderEmployeeId) {
        // 1. 校验员工处于在职状态
        validateEmployeeInService(employee, changeType);
        // 2. 校验新部门和新直属上级
        validateDeptAndLeader(employee.getId(), newDeptId, newLeaderEmployeeId);
    }

    private void validateEmployeeInService(HrmEmployeeDO employee, HrmEmployeeChangeTypeEnum changeType) {
        if (!HrmEmployeeEntryStatusEnum.ACTIVE_STATUSES.contains(employee.getEntryStatus())) {
            throw exception(EMPLOYEE_CHANGE_STATUS_INVALID, changeType.getName());
        }
    }

    private void validateDeptAndLeader(Long employeeId, Long deptId, Long leaderEmployeeId) {
        // 1. 校验部门是否存在
        if (deptId != null) {
            deptApi.validateDeptList(Collections.singleton(deptId));
        }
        // 2.1 校验直属上级是否存在
        if (leaderEmployeeId == null) {
            return;
        }
        validateEmployeeExists(leaderEmployeeId);
        // 2.2 校验直属上级不能是自己
        if (leaderEmployeeId.equals(employeeId)) {
            throw exception(EMPLOYEE_LEADER_INVALID);
        }
    }

    private void validateEmployeeUnique(Long id, HrmEmployeeSaveReqVO reqVO) {
        // 1. 校验工号唯一
        validateJobNumberUnique(id, reqVO.getJobNumber());
        // 2. 校验后台用户唯一
        validateUserUnique(id, reqVO.getUserId());
        // 3. 校验手机号唯一
        validateMobileUnique(id, reqVO.getMobile());
    }

    private void validateJobNumberUnique(Long id, String jobNumber) {
        if (StrUtil.isBlank(jobNumber)) {
            return;
        }
        HrmEmployeeDO employee = employeeMapper.selectByJobNumber(jobNumber);
        if (employee == null) {
            return;
        }
        if (id == null || ObjUtil.notEqual(id, employee.getId())) {
            throw exception(EMPLOYEE_JOB_NUMBER_DUPLICATE);
        }
    }

    private void validateUserUnique(Long id, Long userId) {
        if (userId == null) {
            return;
        }
        HrmEmployeeDO employee = employeeMapper.selectByUserId(userId);
        if (employee == null) {
            return;
        }
        if (id == null || ObjUtil.notEqual(id, employee.getId())) {
            throw exception(EMPLOYEE_USER_DUPLICATE);
        }
    }

    private void validateMobileUnique(Long id, String mobile) {
        if (StrUtil.isBlank(mobile)) {
            return;
        }
        HrmEmployeeDO employee = employeeMapper.selectByMobile(mobile);
        if (employee == null) {
            return;
        }
        if (id == null || ObjUtil.notEqual(id, employee.getId())) {
            throw exception(EMPLOYEE_MOBILE_DUPLICATE);
        }
    }

    /**
     * 构建员工档案，并补充由业务规则计算的状态、日期和司龄
     *
     * @param reqVO 员工档案保存请求对象
     * @return 构建后的员工档案对象
     */
    private HrmEmployeeDO buildEmployee(HrmEmployeeSaveReqVO reqVO) {
        HrmEmployeeDO employee = BeanUtils.toBean(reqVO, HrmEmployeeDO.class);
        normalizeEmployeePersonalInfo(employee);
        LocalDate today = LocalDate.now();
        // 正式员工根据入职日期和试用期计算员工状态、转正日期
        if (HrmEmployeeTypeEnum.FORMAL.getType().equals(employee.getType())) {
            int probation = employee.getProbation() != null ? employee.getProbation() : 0;
            LocalDateTime regularDate = employee.getEntryDate().plusMonths(probation);
            employee.setProbation(probation).setRegularDate(regularDate)
                    .setStatus(regularDate.isAfter(LocalDateTime.now()) ? HrmEmployeeStatusEnum.PROBATION.getStatus()
                            : HrmEmployeeStatusEnum.REGULAR.getStatus());
        } else {
            employee.setProbation(0).setRegularDate(null);
        }
        // 根据司龄开始日期计算司龄
        if (employee.getCompanyAgeStartDate() == null) {
            employee.setCompanyAgeStartDate(employee.getEntryDate());
        }
        employee.setCompanyAge(getYearsBetween(employee.getCompanyAgeStartDate().toLocalDate(), today));
        return employee;
    }

    /**
     * 构建员工档案更新对象，并保留只能通过专用流程修改的生命周期字段
     *
     * @param reqVO 员工档案保存请求对象
     * @param employee 原员工档案
     * @return 构建后的员工档案更新对象
     */
    private HrmEmployeeDO buildEmployeeForUpdate(HrmEmployeeSaveReqVO reqVO, HrmEmployeeDO employee) {
        HrmEmployeeSaveReqVO normalizedReqVO = BeanUtils.toBean(reqVO, HrmEmployeeSaveReqVO.class)
                .setEntryStatus(employee.getEntryStatus()).setType(employee.getType())
                .setStatus(employee.getStatus()).setProbation(employee.getProbation());
        return buildEmployee(normalizedReqVO).setId(employee.getId())
                .setEntryStatus(employee.getEntryStatus()).setType(employee.getType())
                .setStatus(employee.getStatus()).setProbation(employee.getProbation())
                .setRegularDate(employee.getRegularDate()).setLeaveDate(employee.getLeaveDate());
    }

    /**
     * 构建导入员工档案。导入允许覆盖完整固定字段，正式员工填写转正时间时以导入值为准。
     *
     * @param reqVO 员工导入请求
     * @return 员工档案
     */
    private HrmEmployeeDO buildImportedEmployee(HrmEmployeeSaveReqVO reqVO) {
        HrmEmployeeDO employee = buildEmployee(reqVO);
        if (HrmEmployeeTypeEnum.FORMAL.getType().equals(employee.getType()) && reqVO.getRegularDate() != null) {
            employee.setRegularDate(reqVO.getRegularDate())
                    .setStatus(reqVO.getRegularDate().isAfter(LocalDateTime.now())
                            ? HrmEmployeeStatusEnum.PROBATION.getStatus()
                            : HrmEmployeeStatusEnum.REGULAR.getStatus());
        }
        return employee;
    }

    /**
     * 校验导入的工资卡和社保字段组
     *
     * @param importEmployee 导入员工
     */
    private void validateImportedEmployeeResources(HrmEmployeeImportExcelVO importEmployee) {
        HrmEmployeeSalaryCardSaveReqVO salaryCard = buildImportedSalaryCard(0L, importEmployee);
        if (salaryCard != null) {
            ValidationUtils.validate(salaryCard);
        }
        HrmInsuranceEmployeeInfoSaveReqVO insuranceEmployeeInfo =
                buildImportedInsuranceEmployeeInfo(0L, importEmployee);
        if (insuranceEmployeeInfo != null) {
            ValidationUtils.validate(insuranceEmployeeInfo);
        }
    }

    /**
     * 保存导入员工的工资卡和社保字段组
     *
     * @param employeeId 员工编号
     * @param importEmployee 导入员工
     */
    private void saveImportedEmployeeResources(Long employeeId, HrmEmployeeImportExcelVO importEmployee) {
        HrmEmployeeSalaryCardSaveReqVO salaryCard = buildImportedSalaryCard(employeeId, importEmployee);
        if (salaryCard != null) {
            employeeSalaryCardService.saveSalaryCard(salaryCard);
        }
        HrmInsuranceEmployeeInfoSaveReqVO insuranceEmployeeInfo =
                buildImportedInsuranceEmployeeInfo(employeeId, importEmployee);
        if (insuranceEmployeeInfo != null) {
            insuranceEmployeeInfoService.saveInsuranceEmployeeInfo(insuranceEmployeeInfo);
        }
    }

    private HrmEmployeeSalaryCardSaveReqVO buildImportedSalaryCard(
            Long employeeId, HrmEmployeeImportExcelVO importEmployee) {
        if (StrUtil.isAllBlank(importEmployee.getBankCardNumber(), importEmployee.getBankName(),
                importEmployee.getBankBranchName()) && importEmployee.getBankAreaId() == null) {
            return null;
        }
        return new HrmEmployeeSalaryCardSaveReqVO().setEmployeeId(employeeId)
                .setBankCardNumber(importEmployee.getBankCardNumber()).setBankAreaId(importEmployee.getBankAreaId())
                .setBankName(importEmployee.getBankName()).setBankBranchName(importEmployee.getBankBranchName());
    }

    private HrmInsuranceEmployeeInfoSaveReqVO buildImportedInsuranceEmployeeInfo(
            Long employeeId, HrmEmployeeImportExcelVO importEmployee) {
        if (importEmployee.getFirstSocialSecurity() == null && importEmployee.getFirstAccumulationFund() == null
                && StrUtil.isAllBlank(importEmployee.getSocialSecurityNumber(),
                importEmployee.getAccumulationFundNumber())
                && importEmployee.getSocialSecurityStartMonth() == null && importEmployee.getSchemeId() == null) {
            return null;
        }
        return new HrmInsuranceEmployeeInfoSaveReqVO().setEmployeeId(employeeId)
                .setFirstSocialSecurity(importEmployee.getFirstSocialSecurity())
                .setFirstAccumulationFund(importEmployee.getFirstAccumulationFund())
                .setSocialSecurityNumber(importEmployee.getSocialSecurityNumber())
                .setAccumulationFundNumber(importEmployee.getAccumulationFundNumber())
                .setSocialSecurityStartMonth(importEmployee.getSocialSecurityStartMonth())
                .setSchemeId(importEmployee.getSchemeId());
    }

    /**
     * 规范化员工个人信息，并根据证件和出生时间计算生日、年龄
     */
    private void normalizeEmployeePersonalInfo(HrmEmployeeDO employee) {
        LocalDate today = LocalDate.now();
        // 根据身份证补充出生日期
        if (HrmEmployeeIdTypeEnum.ID_CARD.getType().equals(employee.getIdType())
                && StrUtil.isNotBlank(employee.getIdNumber())) {
            LocalDate dateOfBirth = LocalDate.parse(employee.getIdNumber().substring(6, 14),
                    DateTimeFormatter.BASIC_ISO_DATE);
            LocalTime birthTime = employee.getDateOfBirth() != null
                    ? employee.getDateOfBirth().toLocalTime() : LocalTime.MIDNIGHT;
            employee.setDateOfBirth(dateOfBirth.atTime(birthTime));
        }
        // 根据出生日期计算年龄和公历生日
        if (employee.getDateOfBirth() == null) {
            employee.setAge(null);
            if (HrmEmployeeBirthdayTypeEnum.SOLAR.getType().equals(employee.getBirthdayType())) {
                employee.setBirthday(null);
            }
            return;
        }
        employee.setAge(getYearsBetween(employee.getDateOfBirth().toLocalDate(), today));
        if (HrmEmployeeBirthdayTypeEnum.SOLAR.getType().equals(employee.getBirthdayType())) {
            employee.setBirthday(employee.getDateOfBirth().format(DateTimeFormatter.ofPattern("MMdd")));
        }
    }

    /**
     * 创建员工异动记录
     *
     * @param record 异动记录
     * @param employee 员工
     * @param type 异动类型
     * @return 已保存的异动记录
     */
    private HrmEmployeeChangeRecordCreateReqVO createEmployeeChangeRecord(
            HrmEmployeeChangeRecordCreateReqVO record, HrmEmployeeDO employee, Integer type) {
        record.setEmployeeId(employee.getId()).setType(type)
                .setOldDeptId(employee.getDeptId()).setOldPostName(employee.getPostName())
                .setOldPostLevel(employee.getPostLevel()).setOldWorkAddress(employee.getWorkAddress())
                .setOldLeaderEmployeeId(employee.getLeaderEmployeeId());
        employeeChangeRecordService.createEmployeeChangeRecord(record);
        return record;
    }

    private void addStatusCount(Map<Integer, Long> countMap, Integer status, Long count) {
        countMap.put(status, countMap.getOrDefault(status, 0L) + count);
    }

    private String getImportKey(HrmEmployeeImportExcelVO importEmployee, int index) {
        if (StrUtil.isNotBlank(importEmployee.getJobNumber())) {
            return importEmployee.getJobNumber();
        }
        if (importEmployee.getUserId() != null) {
            return "用户 " + importEmployee.getUserId();
        }
        return "第 " + index + " 行";
    }

    private HrmEmployeeDO getImportExistEmployee(HrmEmployeeImportExcelVO importEmployee) {
        if (StrUtil.isNotBlank(importEmployee.getJobNumber())) {
            return employeeMapper.selectByJobNumber(importEmployee.getJobNumber());
        }
        if (importEmployee.getUserId() != null) {
            return employeeMapper.selectByUserId(importEmployee.getUserId());
        }
        return null;
    }

    /**
     * 获得自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private HrmEmployeeServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }

}
