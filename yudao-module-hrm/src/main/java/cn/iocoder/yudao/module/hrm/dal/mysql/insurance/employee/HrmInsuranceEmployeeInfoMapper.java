package cn.iocoder.yudao.module.hrm.dal.mysql.insurance.employee;

import cn.hutool.core.map.MapUtil;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.employee.HrmInsuranceEmployeeInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Mapper
public interface HrmInsuranceEmployeeInfoMapper extends BaseMapperX<HrmInsuranceEmployeeInfoDO> {

    default HrmInsuranceEmployeeInfoDO selectByEmployeeId(Long employeeId) {
        return selectOne(HrmInsuranceEmployeeInfoDO::getEmployeeId, employeeId);
    }

    default List<HrmInsuranceEmployeeInfoDO> selectListByEmployeeIds(Collection<Long> employeeIds) {
        return selectList(new LambdaQueryWrapperX<HrmInsuranceEmployeeInfoDO>()
                .in(HrmInsuranceEmployeeInfoDO::getEmployeeId, employeeIds));
    }

    default Map<Long, Long> selectCountMapBySchemeIds(Collection<Long> schemeIds) {
        List<Map<String, Object>> result = selectMaps(new MPJLambdaWrapperX<HrmInsuranceEmployeeInfoDO>()
                .selectAs(HrmInsuranceEmployeeInfoDO::getSchemeId, "schemeId")
                .selectCount(HrmInsuranceEmployeeInfoDO::getId, "count")
                .in(HrmInsuranceEmployeeInfoDO::getSchemeId, schemeIds)
                .groupBy(HrmInsuranceEmployeeInfoDO::getSchemeId));
        return CollectionUtils.convertMap(result,
                record -> MapUtil.getLong(record, "schemeId"),
                record -> MapUtil.getLong(record, "count"));
    }

}
