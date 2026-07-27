package cn.iocoder.yudao.module.hrm.dal.mysql.salary;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryChangeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryChangeRecordStatusEnum.PENDING;

@Mapper
public interface HrmSalaryChangeRecordMapper extends BaseMapperX<HrmSalaryChangeRecordDO> {

    default List<HrmSalaryChangeRecordDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmSalaryChangeRecordDO>()
                .eq(HrmSalaryChangeRecordDO::getEmployeeId, employeeId)
                .orderByDesc(HrmSalaryChangeRecordDO::getEffectDate)
                .orderByDesc(HrmSalaryChangeRecordDO::getId));
    }

    // TODO @AI：status，参数传递
    default Long selectPendingCountByEmployeeId(Long employeeId, Long excludeId) {
        return selectCount(new LambdaQueryWrapperX<HrmSalaryChangeRecordDO>()
                .eq(HrmSalaryChangeRecordDO::getEmployeeId, employeeId)
                .eq(HrmSalaryChangeRecordDO::getStatus, PENDING.getStatus())
                .neIfPresent(HrmSalaryChangeRecordDO::getId, excludeId));
    }

    // TODO @AI：status，参数传递
    default List<HrmSalaryChangeRecordDO> selectDuePendingList(LocalDate targetDate) {
        LocalDateTime nextDayBeginTime = targetDate.plusDays(1).atStartOfDay();
        return selectList(new LambdaQueryWrapperX<HrmSalaryChangeRecordDO>()
                .eq(HrmSalaryChangeRecordDO::getStatus, PENDING.getStatus())
                .lt(HrmSalaryChangeRecordDO::getEffectDate, nextDayBeginTime)
                .orderByAsc(HrmSalaryChangeRecordDO::getEffectDate)
                .orderByAsc(HrmSalaryChangeRecordDO::getId));
    }

    // TODO @AI：status，参数传递
    default Long selectDuePendingCount(LocalDate targetDate) {
        LocalDateTime nextDayBeginTime = targetDate.plusDays(1).atStartOfDay();
        return selectCount(new LambdaQueryWrapperX<HrmSalaryChangeRecordDO>()
                .eq(HrmSalaryChangeRecordDO::getStatus, PENDING.getStatus())
                .lt(HrmSalaryChangeRecordDO::getEffectDate, nextDayBeginTime));
    }

}
