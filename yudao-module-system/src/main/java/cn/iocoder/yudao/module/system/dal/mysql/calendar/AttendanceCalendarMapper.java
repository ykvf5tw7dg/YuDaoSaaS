package cn.iocoder.yudao.module.system.dal.mysql.calendar;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.admin.calendar.vo.calendar.AttendanceCalendarListReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.calendar.AttendanceCalendarDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface AttendanceCalendarMapper extends BaseMapperX<AttendanceCalendarDO> {

    default List<AttendanceCalendarDO> selectList(AttendanceCalendarListReqVO reqVO, LocalDate startDate, LocalDate endDate) {
        return selectList(new LambdaQueryWrapperX<AttendanceCalendarDO>()
                .eqIfPresent(AttendanceCalendarDO::getOrgId, reqVO.getOrgId())
                .betweenIfPresent(AttendanceCalendarDO::getWorkDate, startDate, endDate)
                .orderByAsc(AttendanceCalendarDO::getWorkDate));
    }

    default AttendanceCalendarDO selectByOrgIdAndWorkDate(Long orgId, LocalDate workDate) {
        return selectOne(new LambdaQueryWrapperX<AttendanceCalendarDO>()
                .eq(AttendanceCalendarDO::getOrgId, orgId)
                .eq(AttendanceCalendarDO::getWorkDate, workDate));
    }
}
