package cn.iocoder.yudao.module.hrm.dal.mysql.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.holiday.HrmAttendanceHolidayPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceHolidayDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface HrmAttendanceHolidayMapper extends BaseMapperX<HrmAttendanceHolidayDO> {

    default PageResult<HrmAttendanceHolidayDO> selectPage(HrmAttendanceHolidayPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmAttendanceHolidayDO>()
                .eqIfPresent(HrmAttendanceHolidayDO::getType, reqVO.getType())
                .betweenIfPresent(HrmAttendanceHolidayDO::getDate, reqVO.getDate())
                .orderByDesc(HrmAttendanceHolidayDO::getDate)
                .orderByDesc(HrmAttendanceHolidayDO::getId));
    }

    // TODO @AI：使用父方法的 selectLastOne()
    default HrmAttendanceHolidayDO selectByDate(LocalDate date) {
        return selectOne(new LambdaQueryWrapperX<HrmAttendanceHolidayDO>()
                .eq(HrmAttendanceHolidayDO::getDate, date)
                .orderByDesc(HrmAttendanceHolidayDO::getId)
                .last("LIMIT 1"));
    }

    default List<HrmAttendanceHolidayDO> selectListByDateBetween(LocalDate beginDate, LocalDate endDate) {
        return selectList(new LambdaQueryWrapperX<HrmAttendanceHolidayDO>()
                .between(HrmAttendanceHolidayDO::getDate, beginDate, endDate)
                .orderByAsc(HrmAttendanceHolidayDO::getDate));
    }

}
