package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeQuitInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface HrmEmployeeQuitInfoMapper extends BaseMapperX<HrmEmployeeQuitInfoDO> {

    default HrmEmployeeQuitInfoDO selectByEmployeeId(Long employeeId) {
        return selectOne(HrmEmployeeQuitInfoDO::getEmployeeId, employeeId);
    }

    default void deleteByEmployeeId(Long employeeId) {
        delete(HrmEmployeeQuitInfoDO::getEmployeeId, employeeId);
    }

    default List<HrmEmployeeQuitInfoDO> selectListByPlanQuitTimeBetween(LocalDateTime beginTime,
                                                                        LocalDateTime endTime) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeQuitInfoDO>()
                .ge(HrmEmployeeQuitInfoDO::getPlanQuitTime, beginTime)
                .lt(HrmEmployeeQuitInfoDO::getPlanQuitTime, endTime)
                .orderByDesc(HrmEmployeeQuitInfoDO::getId));
    }

}
