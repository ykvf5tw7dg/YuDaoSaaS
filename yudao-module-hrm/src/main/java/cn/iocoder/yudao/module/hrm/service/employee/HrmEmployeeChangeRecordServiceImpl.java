package cn.iocoder.yudao.module.hrm.service.employee;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeChangeRecordSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeChangeRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CHANGE_RECORD_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum.*;
import static java.util.Arrays.asList;

// TODO @AI：异动这个，是不是前端调用 employee 的变更，然后插入到这个里面？
/**
 * HRM 员工异动记录 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeChangeRecordServiceImpl implements HrmEmployeeChangeRecordService {

    @Resource
    private HrmEmployeeChangeRecordMapper changeRecordMapper;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long saveChangeRecord(HrmEmployeeChangeRecordSaveReqVO reqVO) {
        // 1. 校验员工并构建异动记录
        HrmEmployeeDO employee = employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        // TODO @AI：这个是不是要挪到 2 那里？
        HrmEmployeeChangeRecordDO changeRecord = BeanUtils.toBean(reqVO, HrmEmployeeChangeRecordDO.class);
        changeRecord.setOldDeptId(ObjectUtil.defaultIfNull(changeRecord.getOldDeptId(), employee.getDeptId()))
                .setOldPostName(ObjectUtil.defaultIfNull(changeRecord.getOldPostName(), employee.getPostName()))
                .setOldPostLevel(ObjectUtil.defaultIfNull(changeRecord.getOldPostLevel(), employee.getPostLevel()))
                .setOldWorkAddress(ObjectUtil.defaultIfNull(changeRecord.getOldWorkAddress(), employee.getWorkAddress()))
                .setOldLeaderEmployeeId(ObjectUtil.defaultIfNull(changeRecord.getOldLeaderEmployeeId(),
                        employee.getLeaderEmployeeId()));
        if (changeRecord.getEffectTime() == null) {
            changeRecord.setEffectTime(LocalDate.now());
        }

        // 2. 保存异动记录
        Long recordId = saveChangeRecord(changeRecord);

        // 3. 立即应用已生效的异动
        if (!changeRecord.getEffectTime().isAfter(LocalDate.now())) {
            employeeService.applyEmployeeChangeRecord(changeRecord);
        }
        return recordId;
    }

    @Override
    public Long saveChangeRecord(HrmEmployeeChangeRecordDO changeRecord) {
        // 1. 校验员工和异动记录
        employeeService.validateEmployeeExists(changeRecord.getEmployeeId());
        if (changeRecord.getId() != null) {
            validateChangeRecordExists(changeRecord.getId());
        }

        // 2. 新增或更新异动记录
        if (changeRecord.getId() == null) {
            changeRecordMapper.insert(changeRecord);
        } else {
            changeRecordMapper.updateById(changeRecord);
        }
        return changeRecord.getId();
    }

    @Override
    public HrmEmployeeChangeRecordDO validateChangeRecordExists(Long id) {
        HrmEmployeeChangeRecordDO changeRecord = changeRecordMapper.selectById(id);
        if (changeRecord == null) {
            throw exception(EMPLOYEE_CHANGE_RECORD_NOT_EXISTS);
        }
        return changeRecord;
    }

    @Override
    public List<HrmEmployeeChangeRecordDO> getChangeRecordListByEmployeeId(Long employeeId) {
        return changeRecordMapper.selectListByEmployeeId(employeeId);
    }

    @Override
    public List<HrmEmployeeChangeRecordDO> getChangeRecordListByEffectTime(LocalDate effectTime) {
        return changeRecordMapper.selectListByEffectTimeAndTypeIn(effectTime, asList(
                REGULAR.getType(), TRANSFER.getType(), PROMOTION.getType(), DEMOTION.getType(), FULL_TIME.getType()));
    }

    @Override
    public List<HrmEmployeeChangeRecordDO> getChangeRecordListByEmployeeIdsAndEffectTimeBetween(
            Collection<Long> employeeIds, LocalDate beginEffectTime, LocalDate endEffectTime) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return changeRecordMapper.selectListByEmployeeIdsAndEffectTimeBetween(
                employeeIds, beginEffectTime, endEffectTime);
    }

}
