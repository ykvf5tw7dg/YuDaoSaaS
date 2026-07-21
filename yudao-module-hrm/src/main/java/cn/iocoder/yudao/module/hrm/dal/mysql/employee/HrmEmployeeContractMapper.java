package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeContractDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Mapper
public interface HrmEmployeeContractMapper extends BaseMapperX<HrmEmployeeContractDO> {

    default List<HrmEmployeeContractDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeContractDO>()
                .eq(HrmEmployeeContractDO::getEmployeeId, employeeId)
                .orderByAsc(HrmEmployeeContractDO::getSort)
                .orderByDesc(HrmEmployeeContractDO::getId));
    }

    // TODO @AI：mapper 只复杂查询；后续的计算交给 service 或者 controller，更解耦一点；
    default Long selectExpireEmployeeCountInMonth(LocalDate monthBegin, LocalDate nextMonthBegin) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeContractDO>()
                .ge(HrmEmployeeContractDO::getEndTime, monthBegin)
                .lt(HrmEmployeeContractDO::getEndTime, nextMonthBegin))
                .stream()
                .map(HrmEmployeeContractDO::getEmployeeId)
                .filter(Objects::nonNull)
                .distinct()
                .count();
    }

}
