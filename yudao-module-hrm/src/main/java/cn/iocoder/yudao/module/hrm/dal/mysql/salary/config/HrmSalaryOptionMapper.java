package cn.iocoder.yudao.module.hrm.dal.mysql.salary.config;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.config.HrmSalaryOptionDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface HrmSalaryOptionMapper extends BaseMapperX<HrmSalaryOptionDO> {

    default HrmSalaryOptionDO selectByCode(Integer code) {
        return selectOne(HrmSalaryOptionDO::getCode, code);
    }

    default HrmSalaryOptionDO selectByCodeForUpdate(Integer code) {
        return selectOneForUpdate(HrmSalaryOptionDO::getCode, code);
    }

    default List<HrmSalaryOptionDO> selectListByEnabledAndVisible(Boolean enabled, Boolean visible) {
        return selectList(new LambdaQueryWrapperX<HrmSalaryOptionDO>()
                .eqIfPresent(HrmSalaryOptionDO::getEnabled, enabled)
                .eqIfPresent(HrmSalaryOptionDO::getVisible, visible)
                .orderByAsc(HrmSalaryOptionDO::getCode));
    }

    @Select("SELECT MAX(code) FROM hrm_salary_option WHERE parent_code = #{parentCode}")
    Integer selectMaxCodeByParentCode(@Param("parentCode") Integer parentCode);

}
