package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeContactsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HrmEmployeeContactsMapper extends BaseMapperX<HrmEmployeeContactsDO> {

    default List<HrmEmployeeContactsDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeContactsDO>()
                .eq(HrmEmployeeContactsDO::getEmployeeId, employeeId)
                .orderByAsc(HrmEmployeeContactsDO::getSort)
                .orderByDesc(HrmEmployeeContactsDO::getId));
    }

}
