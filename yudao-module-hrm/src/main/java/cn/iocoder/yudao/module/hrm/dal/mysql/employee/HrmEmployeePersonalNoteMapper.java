package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeePersonalNoteDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface HrmEmployeePersonalNoteMapper extends BaseMapperX<HrmEmployeePersonalNoteDO> {

    default List<HrmEmployeePersonalNoteDO> selectListByEmployeeIdAndReminderTimeBetween(
            Long employeeId, LocalDateTime[] reminderTimeRange) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeePersonalNoteDO>()
                .eq(HrmEmployeePersonalNoteDO::getEmployeeId, employeeId)
                .betweenIfPresent(HrmEmployeePersonalNoteDO::getReminderTime, reminderTimeRange)
                .orderByAsc(HrmEmployeePersonalNoteDO::getReminderTime)
                .orderByAsc(HrmEmployeePersonalNoteDO::getId));
    }

}
