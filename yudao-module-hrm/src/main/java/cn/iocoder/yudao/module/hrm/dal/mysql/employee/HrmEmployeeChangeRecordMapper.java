package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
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
        return selectList(new LambdaQueryWrapperX<HrmEmployeeChangeRecordDO>()
                .ge(HrmEmployeeChangeRecordDO::getEffectTime, LocalDateTimeUtils.getDayBeginTime(effectTime))
                .le(HrmEmployeeChangeRecordDO::getEffectTime, LocalDateTimeUtils.getDayEndTime(effectTime))
                .in(HrmEmployeeChangeRecordDO::getType, types)
                .orderByAsc(HrmEmployeeChangeRecordDO::getCreateTime)
                .orderByAsc(HrmEmployeeChangeRecordDO::getId));
    }

    default List<HrmEmployeeChangeRecordDO> selectListByEmployeeIdsAndEffectTimeBetween(Collection<Long> employeeIds,
                                                                                       LocalDate beginEffectTime,
                                                                                       LocalDate endEffectTime) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeChangeRecordDO>()
                .in(HrmEmployeeChangeRecordDO::getEmployeeId, employeeIds)
                .geIfPresent(HrmEmployeeChangeRecordDO::getEffectTime,
                        LocalDateTimeUtils.getDayBeginTime(beginEffectTime))
                .leIfPresent(HrmEmployeeChangeRecordDO::getEffectTime,
                        LocalDateTimeUtils.getDayEndTime(endEffectTime))
                .orderByDesc(HrmEmployeeChangeRecordDO::getEffectTime)
                .orderByDesc(HrmEmployeeChangeRecordDO::getId));
    }

}
