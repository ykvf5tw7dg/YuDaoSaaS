package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.hutool.core.map.MapUtil;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeContractDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface HrmEmployeeContractMapper extends BaseMapperX<HrmEmployeeContractDO> {

    default List<HrmEmployeeContractDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeContractDO>()
                .eq(HrmEmployeeContractDO::getEmployeeId, employeeId)
                .orderByAsc(HrmEmployeeContractDO::getSort)
                .orderByDesc(HrmEmployeeContractDO::getId));
    }

    default Long selectCountByEndTimeBetween(LocalDate monthStartDate, LocalDate nextMonthStartDate) {
        MPJLambdaWrapperX<HrmEmployeeContractDO> query = new MPJLambdaWrapperX<>();
        query.ge(HrmEmployeeContractDO::getEndTime, monthStartDate)
                .lt(HrmEmployeeContractDO::getEndTime, nextMonthStartDate);
        query.selectFunc("COUNT(DISTINCT %s)",
                arg -> arg.accept(HrmEmployeeContractDO::getEmployeeId), "count");
        List<Map<String, Object>> result = selectMaps(query);
        return MapUtil.getLong(result.get(0), "count");
    }

}
