package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.hutool.core.map.MapUtil;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeSocialSecurityInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Mapper
public interface HrmEmployeeSocialSecurityInfoMapper extends BaseMapperX<HrmEmployeeSocialSecurityInfoDO> {

    default HrmEmployeeSocialSecurityInfoDO selectByEmployeeId(Long employeeId) {
        return selectOne(HrmEmployeeSocialSecurityInfoDO::getEmployeeId, employeeId);
    }

    default List<HrmEmployeeSocialSecurityInfoDO> selectListByEmployeeIds(Collection<Long> employeeIds) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeSocialSecurityInfoDO>()
                .in(HrmEmployeeSocialSecurityInfoDO::getEmployeeId, employeeIds));
    }

    default Map<Long, Long> selectCountMapBySchemeIds(Collection<Long> schemeIds) {
        List<Map<String, Object>> result = selectMaps(new MPJLambdaWrapperX<HrmEmployeeSocialSecurityInfoDO>()
                .selectAs(HrmEmployeeSocialSecurityInfoDO::getSchemeId, "schemeId")
                .selectCount(HrmEmployeeSocialSecurityInfoDO::getId, "count")
                .in(HrmEmployeeSocialSecurityInfoDO::getSchemeId, schemeIds)
                .groupBy(HrmEmployeeSocialSecurityInfoDO::getSchemeId));
        return CollectionUtils.convertMap(result,
                record -> MapUtil.getLong(record, "schemeId"),
                record -> MapUtil.getLong(record, "count"));
    }

}
