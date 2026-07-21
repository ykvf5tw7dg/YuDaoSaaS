package cn.iocoder.yudao.module.hrm.service.employee;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.IdcardUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.validation.ValidationUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeImportExcelVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeImportRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeProfileUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeBirthdayTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeIdTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitChannelService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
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
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_BIRTH_DATE_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_ID_NUMBER_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_IMPORT_LIST_IS_EMPTY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_JOB_NUMBER_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_LEADER_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_MOBILE_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_NOT_EXISTS;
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

    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CREATE_SUB_TYPE,
            bizNo = "{{#employee.id}}", success = HRM_EMPLOYEE_CREATE_SUCCESS)
    public Long createEmployee(HrmEmployeeSaveReqVO createReqVO) {
        // 校验员工档案及其关联数据
        validateEmployeeForCreateOrUpdate(null, createReqVO);

        // 插入员工档案
        HrmEmployeeDO employee = buildEmployee(createReqVO);
        employeeMapper.insert(employee);

        // 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
        return employee.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = HRM_EMPLOYEE_UPDATE_SUCCESS)
    public void updateEmployee(HrmEmployeeSaveReqVO updateReqVO) {
        // 校验员工档案及其关联数据
        HrmEmployeeDO employee = validateEmployeeForCreateOrUpdate(updateReqVO.getId(), updateReqVO);

        // 更新员工档案
        HrmEmployeeDO updateObj = buildEmployee(updateReqVO).setId(updateReqVO.getId());
        employeeMapper.updateById(updateObj);
        if (updateObj.getRegularDate() == null) {
            // MyBatis Plus 默认跳过 null，需要显式清理非正式员工原有的转正日期
            employeeMapper.updateRegularDateById(updateObj.getId(), null);
        }

        // 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(employee, HrmEmployeeSaveReqVO.class));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_PROFILE_UPDATE_SUB_TYPE,
            bizNo = "{{#employee.id}}", success = HRM_EMPLOYEE_PROFILE_UPDATE_SUCCESS)
    public void updateEmployeeProfile(Long userId, HrmEmployeeProfileUpdateReqVO updateReqVO) {
        // 1. 校验员工档案和可编辑字段
        // TODO @AI：抽个方法噢；
        HrmEmployeeDO employee = userId == null ? null : employeeMapper.selectByUserId(userId);
        if (employee == null) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
        Set<String> editableFields = employeeFieldConfigService.getEditableArchiveFieldNames();
        if (CollUtil.isEmpty(editableFields)) {
            return;
        }
        if (editableFields.contains(HrmEmployeeArchiveFieldEnum.MOBILE.getFieldName())
                && StrUtil.isNotBlank(updateReqVO.getMobile())) {
            validateDuplicate(employee.getId(), employeeMapper.selectByMobile(updateReqVO.getMobile()),
                    EMPLOYEE_MOBILE_DUPLICATE);
        }

        // 2.1 按字段白名单构造员工档案
        HrmEmployeeDO updateObj = new HrmEmployeeDO().setId(employee.getId())
                .setEmployeeName(editableFields.contains(HrmEmployeeArchiveFieldEnum.EMPLOYEE_NAME.getFieldName())
                        ? updateReqVO.getEmployeeName() : employee.getEmployeeName())
                .setMobile(editableFields.contains(HrmEmployeeArchiveFieldEnum.MOBILE.getFieldName())
                        ? updateReqVO.getMobile() : employee.getMobile())
                .setEmail(editableFields.contains(HrmEmployeeArchiveFieldEnum.EMAIL.getFieldName())
                        ? updateReqVO.getEmail() : employee.getEmail())
                .setCountry(editableFields.contains(HrmEmployeeArchiveFieldEnum.COUNTRY.getFieldName())
                        ? updateReqVO.getCountry() : employee.getCountry())
                .setNation(editableFields.contains(HrmEmployeeArchiveFieldEnum.NATION.getFieldName())
                        ? updateReqVO.getNation() : employee.getNation())
                .setIdType(editableFields.contains(HrmEmployeeArchiveFieldEnum.ID_TYPE.getFieldName())
                        ? updateReqVO.getIdType() : employee.getIdType())
                .setIdNumber(editableFields.contains(HrmEmployeeArchiveFieldEnum.ID_NUMBER.getFieldName())
                        ? updateReqVO.getIdNumber() : employee.getIdNumber())
                .setSex(editableFields.contains(HrmEmployeeArchiveFieldEnum.SEX.getFieldName())
                        ? updateReqVO.getSex() : employee.getSex())
                .setNativePlace(editableFields.contains(HrmEmployeeArchiveFieldEnum.NATIVE_PLACE.getFieldName())
                        ? updateReqVO.getNativePlace() : employee.getNativePlace())
                .setDateOfBirth(editableFields.contains(HrmEmployeeArchiveFieldEnum.DATE_OF_BIRTH.getFieldName())
                        ? updateReqVO.getDateOfBirth() : employee.getDateOfBirth())
                .setBirthdayType(editableFields.contains(HrmEmployeeArchiveFieldEnum.BIRTHDAY_TYPE.getFieldName())
                        ? updateReqVO.getBirthdayType() : employee.getBirthdayType())
                .setBirthday(editableFields.contains(HrmEmployeeArchiveFieldEnum.BIRTHDAY.getFieldName())
                        ? updateReqVO.getBirthday() : employee.getBirthday())
                .setAddress(editableFields.contains(HrmEmployeeArchiveFieldEnum.ADDRESS.getFieldName())
                        ? updateReqVO.getAddress() : employee.getAddress())
                .setHighestEducation(editableFields.contains(
                        HrmEmployeeArchiveFieldEnum.HIGHEST_EDUCATION.getFieldName())
                        ? updateReqVO.getHighestEducation() : employee.getHighestEducation());
        normalizeEmployeePersonalInfo(updateObj);
        // 2.2 更新员工档案。出生日期、年龄和生日随证件及生日配置联动更新
        // TODO @AI：是不是可以 update 对象就行了？不用小的？
        Set<String> updateFields = new HashSet<>(editableFields);
        if (updateFields.contains(HrmEmployeeArchiveFieldEnum.ID_TYPE.getFieldName())
                || updateFields.contains(HrmEmployeeArchiveFieldEnum.ID_NUMBER.getFieldName())) {
            updateFields.add(HrmEmployeeArchiveFieldEnum.DATE_OF_BIRTH.getFieldName());
        }
        if (updateFields.contains(HrmEmployeeArchiveFieldEnum.DATE_OF_BIRTH.getFieldName())) {
            updateFields.add(HrmEmployeeArchiveFieldEnum.AGE.getFieldName());
            updateFields.add(HrmEmployeeArchiveFieldEnum.BIRTHDAY.getFieldName());
        }
        if (updateFields.contains(HrmEmployeeArchiveFieldEnum.BIRTHDAY_TYPE.getFieldName())) {
            updateFields.add(HrmEmployeeArchiveFieldEnum.BIRTHDAY.getFieldName());
        }
        employeeMapper.updateProfile(updateObj, updateFields);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(employee, HrmEmployeeProfileUpdateReqVO.class));
    }

    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_DELETE_SUB_TYPE,
            bizNo = "{{#employee.id}}", success = HRM_EMPLOYEE_DELETE_SUCCESS)
    public void deleteEmployee(Long id) {
        // 校验员工档案是否存在
        HrmEmployeeDO employee = validateEmployeeExists(id);

        // 删除员工档案
        employeeMapper.deleteById(id);

        // 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteEmployeeList(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        // 校验全部员工档案都存在，避免只删除部分数据
        // TODO @AI：是不是不用校验？类似 system 里的；
        List<Long> distinctIds = new ArrayList<>(new LinkedHashSet<>(ids));
        if (employeeMapper.selectByIds(distinctIds).size() != distinctIds.size()) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }

        // 删除员工档案
        employeeMapper.deleteByIds(distinctIds);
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
    public Map<Long, HrmEmployeeDO> getEmployeeMapByCandidateIds(Collection<Long> candidateIds) {
        // TODO @AI：这个是不是放到 default 里；然后这里只返回 list 噢；
        if (CollUtil.isEmpty(candidateIds)) {
            return Collections.emptyMap();
        }
        return convertMap(employeeMapper.selectListByCandidateIds(candidateIds), HrmEmployeeDO::getCandidateId);
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeListByIds(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return employeeMapper.selectByIds(ids);
    }

    @Override
    public List<HrmEmployeeDO> getEmployeeListByEntryStatuses(Collection<Integer> entryStatuses) {
        if (CollUtil.isEmpty(entryStatuses)) {
            return Collections.emptyList();
        }
        return employeeMapper.selectListByEntryStatuses(entryStatuses);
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
        return employeeMapper.selectListByExportReqVO(listReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public HrmEmployeeImportRespVO importEmployeeList(List<HrmEmployeeImportExcelVO> importEmployees, boolean updateSupport) {
        if (CollUtil.isEmpty(importEmployees)) {
            throw exception(EMPLOYEE_IMPORT_LIST_IS_EMPTY);
        }

        // TODO @AI：是不是补充下相关的注释；
        HrmEmployeeImportRespVO respVO = HrmEmployeeImportRespVO.builder()
                .createJobNumbers(new ArrayList<>()).updateJobNumbers(new ArrayList<>())
                .failureJobNumbers(new LinkedHashMap<>()).build();
        AtomicInteger index = new AtomicInteger(1);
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
            // TODO @AI：这里有办法优化么？例如说，if xxx 为哪些 statuses；然后接着 addStatusCount；
            if (HrmEmployeeEntryStatusEnum.ACTIVE.getStatus().equals(entryStatus)
                    || HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus().equals(entryStatus)) {
                addStatusCount(countMap, HrmEmployeeStatusTabEnum.ACTIVE.getStatus(), count);
                if (HrmEmployeeStatusEnum.valueOf(status) != null) {
                    addStatusCount(countMap, status, count);
                }
                if (HrmEmployeeStatusEnum.REGULAR.getStatus().equals(status)
                        || HrmEmployeeStatusEnum.PROBATION.getStatus().equals(status)) {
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
        // 校验员工档案是否存在
        HrmEmployeeDO employee = id != null ? validateEmployeeExists(id) : null;
        // 校验工号、后台用户和手机号的唯一性
        validateUnique(id, reqVO);
        // 校验关联的后台用户和部门
        if (reqVO.getUserId() != null) {
            adminUserApi.validateUser(reqVO.getUserId());
        }
        if (reqVO.getDeptId() != null) {
            deptApi.validateDeptList(Collections.singleton(reqVO.getDeptId()));
        }
        // 校验直属上级员工
        if (reqVO.getLeaderEmployeeId() != null) {
            validateEmployeeExists(reqVO.getLeaderEmployeeId());
            if (reqVO.getLeaderEmployeeId().equals(id)) {
                throw exception(EMPLOYEE_LEADER_INVALID);
            }
        }
        // 校验招聘渠道
        if (reqVO.getChannelId() != null) {
            recruitChannelService.validateRecruitChannelExists(reqVO.getChannelId());
        }
        return employee;
    }

    // TODO @AI：参考别的方法，对齐别的模块的方法名
    private void validateUnique(Long id, HrmEmployeeSaveReqVO reqVO) {
        if (StrUtil.isNotBlank(reqVO.getJobNumber())) {
            validateDuplicate(id, employeeMapper.selectByJobNumber(reqVO.getJobNumber()), EMPLOYEE_JOB_NUMBER_DUPLICATE);
        }
        if (reqVO.getUserId() != null) {
            validateDuplicate(id, employeeMapper.selectByUserId(reqVO.getUserId()), EMPLOYEE_USER_DUPLICATE);
        }
        if (StrUtil.isNotBlank(reqVO.getMobile())) {
            validateDuplicate(id, employeeMapper.selectByMobile(reqVO.getMobile()), EMPLOYEE_MOBILE_DUPLICATE);
        }
    }

    // TODO @AI：参考别的方法，对齐别的模块的方法名
    private void validateDuplicate(Long id, HrmEmployeeDO employee, ErrorCode errorCode) {
        if (employee == null) {
            return;
        }
        // TODO @AI：ObjUtil notEquals
        if (!employee.getId().equals(id)) {
            throw exception(errorCode);
        }
    }

    // TODO @AI：注释；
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

    // TODO @AI：注释；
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
        // TODO @AI：employee.getDateOfBirth(). 是不是 validator
        if (employee.getDateOfBirth().isAfter(LocalDateTime.now())) {
            throw exception(EMPLOYEE_BIRTH_DATE_INVALID);
        }
        employee.setAge(Period.between(employee.getDateOfBirth().toLocalDate(), today).getYears());
        if (HrmEmployeeBirthdayTypeEnum.SOLAR.getType().equals(employee.getBirthdayType())) {
            employee.setBirthday(employee.getDateOfBirth().format(DateTimeFormatter.ofPattern("MMdd")));
        }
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
