package cn.iocoder.yudao.module.hrm.service.salary;

import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryChangeRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_CHANGE_RECORD_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_CHANGE_RECORD_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.CANCELLED;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.EFFECTIVE;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.PENDING;

/**
 * HRM 定薪/调薪记录 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmSalaryChangeRecordServiceImpl implements HrmSalaryChangeRecordService {

    @Resource
    private HrmSalaryChangeRecordMapper salaryChangeRecordMapper;

    @Override
    public void saveSalaryChangeRecord(HrmSalaryChangeRecordDO changeRecord) {
        salaryChangeRecordMapper.insertOrUpdate(changeRecord);
    }

    @Override
    public HrmSalaryChangeRecordDO validateSalaryChangeRecordExists(Long id) {
        HrmSalaryChangeRecordDO changeRecord = salaryChangeRecordMapper.selectById(id);
        if (changeRecord == null) {
            throw exception(SALARY_CHANGE_RECORD_NOT_EXISTS);
        }
        return changeRecord;
    }

    @Override
    public boolean hasPendingSalaryChangeRecord(Long employeeId, Long excludeId) {
        return salaryChangeRecordMapper.selectCountByEmployeeIdAndStatus(
                employeeId, PENDING.getStatus(), excludeId) > 0;
    }

    @Override
    public List<HrmSalaryChangeRecordDO> getChangeRecordList(Long employeeId) {
        return salaryChangeRecordMapper.selectListByEmployeeId(employeeId);
    }

    @Override
    public void cancelChangeRecord(Long id) {
        // 1. 校验记录处于待生效状态
        HrmSalaryChangeRecordDO changeRecord = validateSalaryChangeRecordExists(id);
        if (!Objects.equals(changeRecord.getStatus(), PENDING.getStatus())) {
            throw exception(SALARY_CHANGE_RECORD_STATUS_INVALID);
        }

        // 2. 取消定薪/调薪记录
        salaryChangeRecordMapper.updateById(
                new HrmSalaryChangeRecordDO().setId(id).setStatus(CANCELLED.getStatus()));
    }

    @Override
    public void deleteChangeRecord(Long id) {
        // 1. 校验已生效记录不能删除
        HrmSalaryChangeRecordDO changeRecord = validateSalaryChangeRecordExists(id);
        if (Objects.equals(changeRecord.getStatus(), EFFECTIVE.getStatus())) {
            throw exception(SALARY_CHANGE_RECORD_STATUS_INVALID);
        }

        // 2. 删除定薪/调薪记录
        salaryChangeRecordMapper.deleteById(id);
    }

    // TODO @AI：是不是直接 long 就好了？
    @Override
    public int getDueSalaryChangeCount(LocalDate targetDate) {
        LocalDate date = targetDate == null ? LocalDate.now() : targetDate;
        // TODO @AI：LocaldateUtils 啥的，是不是已经有这个功能的方法了 date.plusDays(1).atStartOfDay();；没有的话，抽一个会不会更好？
        LocalDateTime nextDayBeginTime = date.plusDays(1).atStartOfDay();
        return Math.toIntExact(salaryChangeRecordMapper.selectCountByStatusAndEffectDateBefore(
                PENDING.getStatus(), nextDayBeginTime));
    }

    @Override
    public List<HrmSalaryChangeRecordDO> getDueSalaryChangeRecordList(LocalDate targetDate) {
        LocalDate date = targetDate == null ? LocalDate.now() : targetDate;
        // TODO @AI：LocaldateUtils 啥的，是不是已经有这个功能的方法了 date.plusDays(1).atStartOfDay();；没有的话，抽一个会不会更好？
        LocalDateTime nextDayBeginTime = date.plusDays(1).atStartOfDay();
        return salaryChangeRecordMapper.selectListByStatusAndEffectDateBefore(
                PENDING.getStatus(), nextDayBeginTime);
    }

}
