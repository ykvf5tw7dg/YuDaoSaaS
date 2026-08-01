package cn.iocoder.yudao.module.hrm.dal.mysql.employee.employment;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.employment.HrmEmployeeSalaryCardDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmEmployeeSalaryCardMapper extends BaseMapperX<HrmEmployeeSalaryCardDO> {

    default HrmEmployeeSalaryCardDO selectByEmployeeId(Long employeeId) {
        return selectOne(HrmEmployeeSalaryCardDO::getEmployeeId, employeeId);
    }

    default List<HrmEmployeeSalaryCardDO> selectListByEmployeeIds(Collection<Long> employeeIds) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeSalaryCardDO>()
                .in(HrmEmployeeSalaryCardDO::getEmployeeId, employeeIds));
    }

}
