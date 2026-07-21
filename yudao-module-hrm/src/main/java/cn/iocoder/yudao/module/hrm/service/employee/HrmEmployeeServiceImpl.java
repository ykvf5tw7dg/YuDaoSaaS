package cn.iocoder.yudao.module.hrm.service.employee;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.IdcardUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.validation.ValidationUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeImportExcelVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeImportRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeProfileUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeRehireReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateStatusReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeBirthdayTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeIdTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitCandidateService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitChannelService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CONFIRM_ENTRY_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_ID_NUMBER_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_IMPORT_LIST_IS_EMPTY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_JOB_NUMBER_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_LEADER_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_MOBILE_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_REHIRE_DATA_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_REHIRE_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_USER_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_CREATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_CREATE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_DELETE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_DELETE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_PROFILE_UPDATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_PROFILE_UPDATE_SUCCESS;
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
    @Lazy // 延迟加载，避免循环依赖
    // TODO @AI：这里的变量，不要省略了 employee
    private HrmEmployeeChangeRecordService changeRecordService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    // TODO @AI：这里的变量，不要省略了 employee
    private HrmEmployeeQuitInfoService quitInfoService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmRecruitCandidateService recruitCandidateService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void confirmEmployeeEntry(Long employeeId) {
        // 1. 校验员工状态
        HrmEmployeeDO employee = validateEmployeeExists(employeeId);
        if (!HrmEmployeeEntryStatusEnum.PENDING_ENTRY.getStatus().equals(employee.getEntryStatus())) {
            throw exception(EMPLOYEE_CONFIRM_ENTRY_STATUS_INVALID);
        }

        // 2. 更新员工入职状态
        HrmEmployeeDO updateObj = new HrmEmployeeDO().setId(employeeId)
                .setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus());
        if (employee.getEntryDate() == null) {
            updateObj.setEntryDate(LocalDate.now());
        }
        employeeMapper.updateById(updateObj);

        // 3. 同步招聘候选人状态
        if (employee.getCandidateId() != null) {
            HrmRecruitCandidateUpdateStatusReqVO reqVO = new HrmRecruitCandidateUpdateStatusReqVO()
                    .setId(employee.getCandidateId())
                    .setStatus(HrmRecruitCandidateStatusEnum.JOINED.getStatus());
            recruitCandidateService.updateRecruitCandidateStatus(reqVO);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void rehireEmployee(HrmEmployeeRehireReqVO reqVO) {
        // 1. 校验员工和再入职信息
        HrmEmployeeDO employee = validateEmployeeExists(reqVO.getEmployeeId());
        // TODO @AI：notEquals 尽量；
        if (!HrmEmployeeEntryStatusEnum.LEFT.getStatus().equals(employee.getEntryStatus())) {
            throw exception(EMPLOYEE_REHIRE_STATUS_INVALID);
        }
        if (reqVO.getCompanyAgeStartDate() != null
                && reqVO.getCompanyAgeStartDate().toLocalDate().isAfter(reqVO.getEntryDate())) {
            throw exception(EMPLOYEE_REHIRE_DATA_INVALID);
        }

        int probation = ObjUtil.defaultIfNull(reqVO.getProbation(), 0);
        Integer status = reqVO.getStatus();
        LocalDate regularDate = null;
        if (HrmEmployeeTypeEnum.FORMAL.getType().equals(reqVO.getType())) {
            regularDate = reqVO.getEntryDate().plusMonths(probation);
            status = regularDate.isAfter(LocalDate.now())
                    ? HrmEmployeeStatusEnum.PROBATION.getStatus() : HrmEmployeeStatusEnum.REGULAR.getStatus();
        // TODO @AI：notEqauls 哈。
        } else if (!HrmEmployeeTypeEnum.INFORMAL.getType().equals(reqVO.getType())) {
            throw exception(EMPLOYEE_REHIRE_DATA_INVALID);
        } else {
            // TODO @AI：是不是把 HrmEmployeeStatusEnum 拿到前面解析哈。
            HrmEmployeeStatusEnum statusEnum = HrmEmployeeStatusEnum.valueOf(status);
            // TODO @AI：notEqauls 哈。是不是这样，都可以去掉 statusEnum 判空哈？
            if (statusEnum == null || !HrmEmployeeTypeEnum.INFORMAL.getType().equals(statusEnum.getType())) {
                throw exception(EMPLOYEE_REHIRE_DATA_INVALID);
            }
            probation = 0;
        }
        LocalDateTime companyAgeStartDate = ObjUtil.defaultIfNull(
                reqVO.getCompanyAgeStartDate(), reqVO.getEntryDate().atStartOfDay());

        // TODO @AI：是不是分成 2.1 2. 哈。
        // 2. 保存再入职异动记录，并清理原离职信息
        HrmEmployeeChangeRecordDO changeRecord = HrmEmployeeChangeRecordDO.builder()
                .employeeId(employee.getId()).type(HrmEmployeeChangeTypeEnum.REHIRE.getType())
                .newDeptId(reqVO.getDeptId()).newPostName(reqVO.getPostName()).newPostLevel(reqVO.getPostLevel())
                .newWorkAddress(reqVO.getWorkAddress()).newLeaderEmployeeId(reqVO.getLeaderEmployeeId())
                .probation(probation).effectTime(reqVO.getEntryDate()).remark(reqVO.getRemark()).build();
        fillOldChangeFields(changeRecord, employee);
        changeRecordService.saveChangeRecord(changeRecord);
        quitInfoService.deleteQuitInfoByEmployeeId(employee.getId());

        // 3. 更新员工档案
        // TODO @AI：是不是可以整个 DO 去更新，尽量避免 service 有 mapper 的东西；
        employeeMapper.update(null, new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, employee.getId())
                .set(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.ACTIVE.getStatus())
                .set(HrmEmployeeDO::getEntryDate, reqVO.getEntryDate())
                .set(HrmEmployeeDO::getLeaveDate, null)
                .set(HrmEmployeeDO::getCompanyAgeStartDate, companyAgeStartDate)
                .set(HrmEmployeeDO::getCompanyAge, calculateCompanyAge(companyAgeStartDate, LocalDate.now()))
                .set(HrmEmployeeDO::getType, reqVO.getType()).set(HrmEmployeeDO::getStatus, status)
                .set(HrmEmployeeDO::getProbation, probation).set(HrmEmployeeDO::getRegularDate, regularDate)
                .set(HrmEmployeeDO::getDeptId, reqVO.getDeptId())
                .set(HrmEmployeeDO::getLeaderEmployeeId, reqVO.getLeaderEmployeeId())
                .set(HrmEmployeeDO::getPostName, reqVO.getPostName()).set(HrmEmployeeDO::getPostLevel, reqVO.getPostLevel())
                .set(HrmEmployeeDO::getWorkCity, reqVO.getWorkCity())
                .set(HrmEmployeeDO::getWorkAddress, reqVO.getWorkAddress())
                .set(HrmEmployeeDO::getWorkDetailAddress, reqVO.getWorkDetailAddress()));
    }

    @Override
    public void applyChangeRecord(HrmEmployeeChangeRecordDO record) {
        HrmEmployeeDO updateObj = new HrmEmployeeDO().setId(record.getEmployeeId());
        if (HrmEmployeeChangeTypeEnum.REGULAR.getType().equals(record.getType())) {
            updateObj.setRegularDate(record.getEffectTime())
                    .setEntryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus())
                    .setStatus(HrmEmployeeStatusEnum.REGULAR.getStatus()).setProbation(record.getProbation());
        // TODO @AI：ObjUtil equalany？
        } else if (HrmEmployeeChangeTypeEnum.TRANSFER.getType().equals(record.getType())
                || HrmEmployeeChangeTypeEnum.PROMOTION.getType().equals(record.getType())
                || HrmEmployeeChangeTypeEnum.DEMOTION.getType().equals(record.getType())) {
            updateObj.setDeptId(record.getNewDeptId()).setPostName(record.getNewPostName())
                    .setPostLevel(record.getNewPostLevel()).setWorkAddress(record.getNewWorkAddress())
                    .setLeaderEmployeeId(record.getNewLeaderEmployeeId());
        } else if (HrmEmployeeChangeTypeEnum.FULL_TIME.getType().equals(record.getType())) {
            updateObj.setType(HrmEmployeeTypeEnum.FORMAL.getType()).setStatus(HrmEmployeeStatusEnum.REGULAR.getStatus());
        }
        employeeMapper.updateById(updateObj);
    }

    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CREATE_SUB_TYPE,
            bizNo = "{{#employee.id}}", success = HRM_EMPLOYEE_CREATE_SUCCESS)
    public Long createEmployee(HrmEmployeeSaveReqVO createReqVO) {
        // 1. 校验员工档案及其关联数据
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
        HrmEmployeeDO updateObj = buildEmployee(updateReqVO).setId(updateReqVO.getId());
        employeeMapper.updateById(updateObj);
        if (updateObj.getRegularDate() == null) {
            // 2.1 MyBatis Plus 默认跳过 null，需要显式清理非正式员工原有的转正日期
            employeeMapper.updateRegularDateById(updateObj.getId(), null);
        }

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(employee, HrmEmployeeSaveReqVO.class));
    }

    @Override
    @SuppressWarnings("ExtractMethodRecommender")
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_PROFILE_UPDATE_SUB_TYPE,
            bizNo = "{{#employee.id}}", success = HRM_EMPLOYEE_PROFILE_UPDATE_SUCCESS)
    public void updateEmployeeProfile(Long userId, HrmEmployeeProfileUpdateReqVO updateReqVO) {
        // 1. 校验员工档案和可编辑字段
        HrmEmployeeDO employee = validateEmployeeByUserId(userId);
        Set<String> editableFields = employeeFieldConfigService.getEditableArchiveFieldNames();
        if (CollUtil.isEmpty(editableFields)) {
            return;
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
                BeanUtils.toBean(employee, HrmEmployeeProfileUpdateReqVO.class));
    }

    // TODO @AI：看看是不是对齐，去掉删除功能。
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
        // TODO DONE @AI：对齐 System 批量删除，不重复查询存在性。
        employeeMapper.deleteByIds(ids);
    }

    @Override
    public void updateEmployeeChannelByChannelId(Long channelId, Long newChannelId) {
        employeeMapper.updateChannelIdByChannelId(channelId, newChannelId);
    }

    @Override
    public HrmEmployeeDO getEmployee(Long id) {
        return employeeMapper.selectById(id);
    }

    @Override
    public HrmEmployeeDO getEmployeeByUserId(Long userId) {
        return employeeMapper.selectByUserId(userId);
    }

    @Override
    public HrmEmployeeDO validateEmployeeByUserId(Long userId) {
        HrmEmployeeDO employee = getEmployeeByUserId(userId);
        if (employee == null) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
        return employee;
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
    public PageResult<HrmEmployeeDO> getEmployeePage(HrmEmployeePageReqVO pageReqVO) {
        return employeeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeList(HrmEmployeePageReqVO listReqVO) {
        return employeeMapper.selectList(listReqVO);
    }

    // TODO @AI：对齐 system user 了的导入；看看是不是注释风格对齐下；
    @Override
    @Transactional(rollbackFor = Exception.class)
    public HrmEmployeeImportRespVO importEmployeeList(List<HrmEmployeeImportExcelVO> importEmployees, boolean updateSupport) {
        if (CollUtil.isEmpty(importEmployees)) {
            throw exception(EMPLOYEE_IMPORT_LIST_IS_EMPTY);
        }

        // 1. 初始化导入结果
        HrmEmployeeImportRespVO respVO = HrmEmployeeImportRespVO.builder()
                .createJobNumbers(new ArrayList<>()).updateJobNumbers(new ArrayList<>())
                .failureJobNumbers(new LinkedHashMap<>()).build();
        AtomicInteger index = new AtomicInteger(1);
        // 2. 逐行校验并新增或更新员工档案
        importEmployees.forEach(importEmployee -> {
            int currentIndex = index.getAndIncrement();
            String key = getImportKey(importEmployee, currentIndex);
            HrmEmployeeSaveReqVO saveReqVO = BeanUtils.toBean(importEmployee, HrmEmployeeSaveReqVO.class);
            try {
                ValidationUtils.validate(saveReqVO);
            } catch (ConstraintViolationException ex) {
                respVO.getFailureJobNumbers().put(key, ex.getMessage());
                return;
            }

            HrmEmployeeDO existEmployee = getImportExistEmployee(importEmployee);
            if (existEmployee == null) {
                try {
                    validateEmployeeForCreateOrUpdate(null, saveReqVO);
                    employeeMapper.insert(buildEmployee(saveReqVO));
                    respVO.getCreateJobNumbers().add(key);
                } catch (ServiceException ex) {
                    respVO.getFailureJobNumbers().put(key, ex.getMessage());
                }
                return;
            }
            if (!updateSupport) {
                respVO.getFailureJobNumbers().put(key, "员工档案已存在");
                return;
            }
            try {
                validateEmployeeForCreateOrUpdate(existEmployee.getId(), saveReqVO);
                HrmEmployeeDO updateObj = buildEmployee(saveReqVO).setId(existEmployee.getId());
                employeeMapper.updateById(updateObj);
                if (updateObj.getRegularDate() == null) {
                    employeeMapper.updateRegularDateById(updateObj.getId(), null);
                }
                respVO.getUpdateJobNumbers().add(key);
            } catch (ServiceException ex) {
                respVO.getFailureJobNumbers().put(key, ex.getMessage());
            }
        });
        return respVO;
    }

    @Override
    public Map<Integer, Long> getEmployeeStatusCount(HrmEmployeePageReqVO pageReqVO) {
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

    private HrmEmployeeDO validateEmployeeForCreateOrUpdate(Long id, HrmEmployeeSaveReqVO reqVO) {
        // 1. 校验员工档案是否存在
        HrmEmployeeDO employee = id != null ? validateEmployeeExists(id) : null;
        // 2. 校验工号、后台用户和手机号的唯一性
        validateEmployeeUnique(id, reqVO);
        // 3. 校验关联的后台用户和部门
        if (reqVO.getUserId() != null) {
            adminUserApi.validateUser(reqVO.getUserId());
        }
        if (reqVO.getDeptId() != null) {
            deptApi.validateDeptList(Collections.singleton(reqVO.getDeptId()));
        }
        // 4. 校验直属上级员工
        if (reqVO.getLeaderEmployeeId() != null) {
            validateEmployeeExists(reqVO.getLeaderEmployeeId());
            if (reqVO.getLeaderEmployeeId().equals(id)) {
                throw exception(EMPLOYEE_LEADER_INVALID);
            }
        }
        // 5. 校验招聘渠道
        if (reqVO.getChannelId() != null) {
            recruitChannelService.validateRecruitChannelExists(reqVO.getChannelId());
        }
        return employee;
    }

    private void validateEmployeeUnique(Long id, HrmEmployeeSaveReqVO reqVO) {
        // TODO @AI：这里是不是要写下注释
        validateJobNumberUnique(id, reqVO.getJobNumber());
        // TODO @AI：这里是不是要写下注释
        validateUserUnique(id, reqVO.getUserId());
        // TODO @AI：这里是不是要写下注释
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
     */
    // TODO DONE @AI：补充方法用途说明。
    private HrmEmployeeDO buildEmployee(HrmEmployeeSaveReqVO reqVO) {
        HrmEmployeeDO employee = BeanUtils.toBean(reqVO, HrmEmployeeDO.class);
        normalizeEmployeePersonalInfo(employee);
        LocalDate today = LocalDate.now();
        // 正式员工根据入职日期和试用期计算员工状态、转正日期
        if (HrmEmployeeTypeEnum.FORMAL.getType().equals(employee.getType())) {
            int probation = employee.getProbation() != null ? employee.getProbation() : 0;
            LocalDate regularDate = employee.getEntryDate().plusMonths(probation);
            employee.setProbation(probation).setRegularDate(regularDate)
                    .setStatus(regularDate.isAfter(today) ? HrmEmployeeStatusEnum.PROBATION.getStatus()
                            : HrmEmployeeStatusEnum.REGULAR.getStatus());
        } else {
            HrmEmployeeStatusEnum status = HrmEmployeeStatusEnum.valueOf(employee.getStatus());
            if (status == null || !HrmEmployeeTypeEnum.INFORMAL.getType()
                    .equals(status.getType())) {
                throw exception(EMPLOYEE_STATUS_INVALID);
            }
            employee.setProbation(0).setRegularDate(null);
        }
        // 根据司龄开始日期计算司龄
        if (employee.getCompanyAgeStartDate() == null) {
            employee.setCompanyAgeStartDate(employee.getEntryDate().atStartOfDay());
        }
        LocalDate companyAgeStartDate = employee.getCompanyAgeStartDate().toLocalDate();
        employee.setCompanyAge(companyAgeStartDate.isAfter(today) ? 0
                : Period.between(companyAgeStartDate, today).getYears());
        return employee;
    }

    /**
     * 规范化员工个人信息，并根据证件和出生时间计算生日、年龄
     */
    private void normalizeEmployeePersonalInfo(HrmEmployeeDO employee) {
        LocalDate today = LocalDate.now();
        // 根据身份证补充出生日期
        if (HrmEmployeeIdTypeEnum.ID_CARD.getType().equals(employee.getIdType())
                && StrUtil.isNotBlank(employee.getIdNumber())) {
            if (!IdcardUtil.isValidCard(employee.getIdNumber())) {
                throw exception(EMPLOYEE_ID_NUMBER_INVALID, employee.getIdNumber());
            }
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
        employee.setAge(Period.between(employee.getDateOfBirth().toLocalDate(), today).getYears());
        if (HrmEmployeeBirthdayTypeEnum.SOLAR.getType().equals(employee.getBirthdayType())) {
            employee.setBirthday(employee.getDateOfBirth().format(DateTimeFormatter.ofPattern("MMdd")));
        }
    }

    private void fillOldChangeFields(HrmEmployeeChangeRecordDO record, HrmEmployeeDO employee) {
        record.setOldDeptId(ObjUtil.defaultIfNull(record.getOldDeptId(), employee.getDeptId()))
                .setOldPostName(ObjUtil.defaultIfNull(record.getOldPostName(), employee.getPostName()))
                .setOldPostLevel(ObjUtil.defaultIfNull(record.getOldPostLevel(), employee.getPostLevel()))
                .setOldWorkAddress(ObjUtil.defaultIfNull(record.getOldWorkAddress(), employee.getWorkAddress()))
                .setOldLeaderEmployeeId(ObjUtil.defaultIfNull(record.getOldLeaderEmployeeId(),
                        employee.getLeaderEmployeeId()));
    }

    private Integer calculateCompanyAge(LocalDateTime companyAgeStartDate, LocalDate targetDate) {
        if (companyAgeStartDate == null || companyAgeStartDate.toLocalDate().isAfter(targetDate)) {
            return 0;
        }
        return Math.max(Period.between(companyAgeStartDate.toLocalDate(), targetDate).getYears(), 0);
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

}
