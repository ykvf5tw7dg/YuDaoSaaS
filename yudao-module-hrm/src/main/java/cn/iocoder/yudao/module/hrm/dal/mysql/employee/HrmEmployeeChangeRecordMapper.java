package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;


@Mapper
public interface HrmEmployeeChangeRecordMapper extends BaseMapperX<HrmEmployeeChangeRecordDO> {

    default List<HrmEmployeeChangeRecordDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeChangeRecordDO>()
                .eq(HrmEmployeeChangeRecordDO::getEmployeeId, employeeId)
                .orderByDesc(HrmEmployeeChangeRecordDO::getEffectTime)
                .orderByDesc(HrmEmployeeChangeRecordDO::getId));
    }

    // TODO @AI：status 通过 service 传递；
    default List<HrmEmployeeChangeRecordDO> selectListByEffectTime(LocalDate effectTime) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeChangeRecordDO>()
                .eq(HrmEmployeeChangeRecordDO::getEffectTime, effectTime)
                .in(HrmEmployeeChangeRecordDO::getType, Arrays.asList(
                        HrmEmployeeChangeTypeEnum.REGULAR.getType(),
                        HrmEmployeeChangeTypeEnum.TRANSFER.getType(),
                        HrmEmployeeChangeTypeEnum.PROMOTION.getType(),
                        HrmEmployeeChangeTypeEnum.DEMOTION.getType(),
                        HrmEmployeeChangeTypeEnum.FULL_TIME.getType()))
                .orderByDesc(HrmEmployeeChangeRecordDO::getCreateTime)
                .orderByDesc(HrmEmployeeChangeRecordDO::getId));
    }

    default List<HrmEmployeeChangeRecordDO> selectListByEmployeeIdsAndEffectTimeBetween(Collection<Long> employeeIds,
                                                                                       LocalDate begin,
                                                                                       LocalDate end) {
        // TODO @AI：判空，应该在 service；然后一般使用 CollUtil isEmpty
        if (employeeIds == null || employeeIds.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmEmployeeChangeRecordDO>()
                .in(HrmEmployeeChangeRecordDO::getEmployeeId, employeeIds)
                .geIfPresent(HrmEmployeeChangeRecordDO::getEffectTime, begin)
                .leIfPresent(HrmEmployeeChangeRecordDO::getEffectTime, end)
                .orderByDesc(HrmEmployeeChangeRecordDO::getEffectTime)
                .orderByDesc(HrmEmployeeChangeRecordDO::getId));
    }

}
