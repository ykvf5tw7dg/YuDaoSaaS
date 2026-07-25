package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.group.HrmSalaryGroupPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.group.HrmSalaryGroupSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryGroupDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryGroupMapper;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_GROUP_DEPT_CONFLICT;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_GROUP_EMPLOYEE_CONFLICT;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_GROUP_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_GROUP_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_GROUP_SCOPE_EMPTY;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.*;

/**
 * HRM 薪资组 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmSalaryGroupServiceImpl implements HrmSalaryGroupService {

    @Resource
    private HrmSalaryGroupMapper salaryGroupMapper;

    @Resource
    private HrmSalaryTaxRuleService salaryTaxRuleService;
    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_GROUP_TYPE, subType = HRM_SALARY_GROUP_CREATE_SUB_TYPE,
            bizNo = "{{#salaryGroup.id}}", success = HRM_SALARY_GROUP_CREATE_SUCCESS)
    public Long createSalaryGroup(HrmSalaryGroupSaveReqVO createReqVO) {
        // 1. 校验薪资组
        validateSalaryGroupNameUnique(null, createReqVO.getName());
        validateSalaryGroupRelations(null, createReqVO);

        // 2. 创建薪资组
        HrmSalaryGroupDO group = BeanUtils.toBean(createReqVO, HrmSalaryGroupDO.class);
        fillSalaryGroupDefaultValue(group);
        normalizeSalaryGroupScope(group);
        salaryGroupMapper.insert(group);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryGroup", group);
        return group.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_GROUP_TYPE, subType = HRM_SALARY_GROUP_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = HRM_SALARY_GROUP_UPDATE_SUCCESS)
    public void updateSalaryGroup(HrmSalaryGroupSaveReqVO updateReqVO) {
        // 1. 校验薪资组
        HrmSalaryGroupDO oldGroup = validateSalaryGroupExists(updateReqVO.getId());
        HrmSalaryGroupSaveReqVO oldGroupVO = BeanUtils.toBean(oldGroup, HrmSalaryGroupSaveReqVO.class);
        validateSalaryGroupNameUnique(updateReqVO.getId(), updateReqVO.getName());
        validateSalaryGroupRelations(updateReqVO.getId(), updateReqVO);

        // 2. 更新薪资组
        HrmSalaryGroupDO group = BeanUtils.toBean(updateReqVO, HrmSalaryGroupDO.class);
        fillSalaryGroupDefaultValue(group);
        normalizeSalaryGroupScope(group);
        salaryGroupMapper.updateById(group);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, oldGroupVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_GROUP_TYPE, subType = HRM_SALARY_GROUP_DELETE_SUB_TYPE,
            bizNo = "{{#salaryGroup.id}}", success = HRM_SALARY_GROUP_DELETE_SUCCESS)
    public void deleteSalaryGroup(Long id) {
        // 1. 校验薪资组存在
        HrmSalaryGroupDO salaryGroup = validateSalaryGroupExists(id);

        // 2. 删除薪资组
        salaryGroupMapper.deleteById(id);
        LogRecordContext.putVariable("salaryGroup", salaryGroup);
    }

    @Override
    public HrmSalaryGroupDO getSalaryGroup(Long id) {
        return salaryGroupMapper.selectById(id);
    }

    @Override
    public PageResult<HrmSalaryGroupDO> getSalaryGroupPage(HrmSalaryGroupPageReqVO pageReqVO) {
        return salaryGroupMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmSalaryGroupDO> getSalaryGroupList() {
        return salaryGroupMapper.selectSimpleList();
    }

    @Override
    public Map<Long, HrmSalaryGroupDO> getEmployeeSalaryGroupMap(Collection<HrmEmployeeDO> employees) {
        if (CollUtil.isEmpty(employees)) {
            return Collections.emptyMap();
        }
        // 1. 查询薪资组
        List<HrmSalaryGroupDO> groupList = salaryGroupMapper.selectSimpleList();
        if (CollUtil.isEmpty(groupList)) {
            return Collections.emptyMap();
        }

        // 2. 员工单独配置优先，其次匹配最近的上级部门配置
        Map<Long, DeptRespDTO> deptCache = new HashMap<>();
        Map<Long, HrmSalaryGroupDO> result = new LinkedHashMap<>();
        for (HrmEmployeeDO employee : employees) {
            if (employee.getId() == null) {
                continue;
            }
            HrmSalaryGroupDO salaryGroup = CollUtil.findOne(groupList,
                    group -> CollUtil.contains(group.getEmployeeIds(), employee.getId()));
            if (salaryGroup == null) {
                salaryGroup = findDeptSalaryGroup(employee.getDeptId(), groupList, deptCache);
            }
            if (salaryGroup != null) {
                result.put(employee.getId(), salaryGroup);
            }
        }
        return result;
    }

    @Override
    public Map<Long, Long> getTaxRuleUsedGroupCountMap(Collection<Long> taxRuleIds) {
        if (CollUtil.isEmpty(taxRuleIds)) {
            return Collections.emptyMap();
        }
        Map<Long, Long> result = new HashMap<>();
        salaryGroupMapper.selectSimpleList().stream()
                .map(HrmSalaryGroupDO::getTaxRuleId)
                .filter(taxRuleIds::contains)
                .forEach(taxRuleId -> result.merge(taxRuleId, 1L, Long::sum));
        return result;
    }

    private HrmSalaryGroupDO findDeptSalaryGroup(Long employeeDeptId, List<HrmSalaryGroupDO> groupList,
                                                Map<Long, DeptRespDTO> deptCache) {
        Set<Long> visitedDeptIds = new HashSet<>();
        Long deptId = employeeDeptId;
        // TODO @AI：参考下别的模块，我记得有类似逻辑；
        // TODO @AI：尽量不要 while 死循环。可以兜底 for i short 最大次数；
        while (deptId != null && deptId > 0 && visitedDeptIds.add(deptId)) {
            Long currentDeptId = deptId;
            HrmSalaryGroupDO salaryGroup = CollUtil.findOne(groupList,
                    group -> CollUtil.contains(group.getDeptIds(), currentDeptId));
            if (salaryGroup != null) {
                return salaryGroup;
            }
            DeptRespDTO dept = deptCache.computeIfAbsent(deptId, deptApi::getDept);
            deptId = dept == null ? null : dept.getParentId();
        }
        return null;
    }

    private HrmSalaryGroupDO validateSalaryGroupExists(Long id) {
        HrmSalaryGroupDO group = salaryGroupMapper.selectById(id);
        if (group == null) {
            throw exception(SALARY_GROUP_NOT_EXISTS);
        }
        return group;
    }

    private void validateSalaryGroupNameUnique(Long id, String name) {
        HrmSalaryGroupDO group = salaryGroupMapper.selectByName(name);
        // TODO @AI：notEquals；
        if (group != null && !Objects.equals(group.getId(), id)) {
            throw exception(SALARY_GROUP_NAME_DUPLICATE);
        }
    }

    private void validateSalaryGroupRelations(Long groupId, HrmSalaryGroupSaveReqVO reqVO) {
        // 1. 校验适用范围不为空
        // TODO @AI：validator 校验掉就好了这个。
        if (CollUtil.isEmpty(reqVO.getDeptIds()) && CollUtil.isEmpty(reqVO.getEmployeeIds())) {
            throw exception(SALARY_GROUP_SCOPE_EMPTY);
        }

        // 2. 校验计税规则
        if (reqVO.getTaxRuleId() != null) {
            salaryTaxRuleService.validateSalaryTaxRuleExists(reqVO.getTaxRuleId());
        }

        // 3. 校验适用部门及其上下级部门未归属其他薪资组
        Set<Long> deptIds = new HashSet<>(CollUtil.emptyIfNull(reqVO.getDeptIds()));
        // TODO @AI：不用考虑存在 null 的情况；（有点过度呀。。。）
        deptIds.remove(null);
        deptApi.validateDeptList(deptIds);
        List<HrmSalaryGroupDO> otherGroups = convertList(salaryGroupMapper.selectSimpleList(),
                group -> group, group -> !Objects.equals(group.getId(), groupId));
        if (CollUtil.isNotEmpty(deptIds)) {
            Set<Long> deptScope = getDeptScope(deptIds);
            Set<Long> otherDeptIds = convertSetByFlatMap(
                    otherGroups, HrmSalaryGroupDO::getDeptIds, Collection::stream);
            if (!Collections.disjoint(deptScope, getDeptScope(otherDeptIds))) {
                throw exception(SALARY_GROUP_DEPT_CONFLICT);
            }
        }

        // 4. 校验适用员工存在且未归属其他薪资组
        Set<Long> employeeIds = new HashSet<>(CollUtil.emptyIfNull(reqVO.getEmployeeIds()));
        // TODO @AI：不用考虑存在 null 的情况；；；
        if (employeeIds.remove(null)) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
        if (CollUtil.isEmpty(employeeIds)) {
            return;
        }
        // TODO @AI：有批量校验的；employeeService 里；
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        if (employeeMap.size() != employeeIds.size()) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
        Set<Long> otherEmployeeIds = convertSetByFlatMap(
                otherGroups, HrmSalaryGroupDO::getEmployeeIds, Collection::stream);
        if (!Collections.disjoint(employeeIds, otherEmployeeIds)) {
            throw exception(SALARY_GROUP_EMPLOYEE_CONFLICT);
        }
    }

    // TODO @AI：deptApi 是不是有 getChildDeptList 这种方法哈；
    private Set<Long> getDeptScope(Collection<Long> deptIds) {
        Set<Long> result = new HashSet<>(deptIds);
        for (Long deptId : deptIds) {
            List<DeptRespDTO> childDepts = deptApi.getChildDeptList(deptId);
            if (CollUtil.isNotEmpty(childDepts)) {
                childDepts.stream().map(DeptRespDTO::getId).filter(Objects::nonNull).forEach(result::add);
            }
        }
        return result;
    }

    private void fillSalaryGroupDefaultValue(HrmSalaryGroupDO group) {
        group.setSalaryStandard(HrmSalaryGroupDO.DEFAULT_SALARY_STANDARD);
        group.setChangeRule(HrmSalaryGroupDO.DEFAULT_CHANGE_RULE);
    }

    // TODO @AI：这种可以去掉。相信前端；
    private void normalizeSalaryGroupScope(HrmSalaryGroupDO group) {
        group.setDeptIds(convertList(new LinkedHashSet<>(CollUtil.emptyIfNull(group.getDeptIds())), id -> id));
        group.setEmployeeIds(convertList(
                new LinkedHashSet<>(CollUtil.emptyIfNull(group.getEmployeeIds())), id -> id));
    }

}
