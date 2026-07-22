package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeContractDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface HrmEmployeeContractMapper extends BaseMapperX<HrmEmployeeContractDO> {

    default List<HrmEmployeeContractDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeContractDO>()
                .eq(HrmEmployeeContractDO::getEmployeeId, employeeId)
                .orderByAsc(HrmEmployeeContractDO::getSort)
                .orderByDesc(HrmEmployeeContractDO::getId));
    }

    default List<HrmEmployeeContractDO> selectListByEndTimeBetween(LocalDate monthStartDate,
                                                                   LocalDate nextMonthStartDate) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeContractDO>()
                .ge(HrmEmployeeContractDO::getEndTime, monthStartDate)
                .lt(HrmEmployeeContractDO::getEndTime, nextMonthStartDate));
    }

}
