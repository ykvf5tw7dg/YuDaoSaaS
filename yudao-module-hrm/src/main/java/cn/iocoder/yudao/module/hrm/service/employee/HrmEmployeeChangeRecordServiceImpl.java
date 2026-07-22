package cn.iocoder.yudao.module.hrm.service.employee;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeChangeRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CHANGE_RECORD_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum.*;
import static java.util.Arrays.asList;

// TODO DONE @AI：员工异动由 Employee Service 编排，本 Service 只负责异动记录持久化和查询。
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

    @Override
    public Long saveChangeRecord(HrmEmployeeChangeRecordDO changeRecord) {
        // 1. 校验异动记录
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
