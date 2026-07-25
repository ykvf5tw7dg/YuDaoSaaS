package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;


@Mapper
public interface HrmEmployeeChangeRecordMapper extends BaseMapperX<HrmEmployeeChangeRecordDO> {

    default List<HrmEmployeeChangeRecordDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeChangeRecordDO>()
                .eq(HrmEmployeeChangeRecordDO::getEmployeeId, employeeId)
                .orderByDesc(HrmEmployeeChangeRecordDO::getEffectTime)
                .orderByDesc(HrmEmployeeChangeRecordDO::getId));
    }

    default List<HrmEmployeeChangeRecordDO> selectListByEffectTimeAndTypeIn(LocalDate effectTime,
                                                                            Collection<Integer> types) {
        LocalDateTime beginTime = effectTime.atStartOfDay();
        return selectList(new LambdaQueryWrapperX<HrmEmployeeChangeRecordDO>()
                .ge(HrmEmployeeChangeRecordDO::getEffectTime, beginTime)
                .lt(HrmEmployeeChangeRecordDO::getEffectTime, beginTime.plusDays(1))
                .in(HrmEmployeeChangeRecordDO::getType, types)
                .orderByAsc(HrmEmployeeChangeRecordDO::getCreateTime)
                .orderByAsc(HrmEmployeeChangeRecordDO::getId));
    }

// TODO @AI：类似这种，直接还是 between，然后有个 LocalDateUtils 统一处理下。你看看其他模块，有没类似的问题
    default List<HrmEmployeeChangeRecordDO> selectListByEmployeeIdsAndEffectTimeBetween(Collection<Long> employeeIds,
                                                                                       LocalDate beginEffectTime,
                                                                                       LocalDate endEffectTime) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeChangeRecordDO>()
                .in(HrmEmployeeChangeRecordDO::getEmployeeId, employeeIds)
                .geIfPresent(HrmEmployeeChangeRecordDO::getEffectTime,
                        beginEffectTime == null ? null : beginEffectTime.atStartOfDay())
                .ltIfPresent(HrmEmployeeChangeRecordDO::getEffectTime,
                        endEffectTime == null ? null : endEffectTime.plusDays(1).atStartOfDay())
                .orderByDesc(HrmEmployeeChangeRecordDO::getEffectTime)
                .orderByDesc(HrmEmployeeChangeRecordDO::getId));
    }

}
