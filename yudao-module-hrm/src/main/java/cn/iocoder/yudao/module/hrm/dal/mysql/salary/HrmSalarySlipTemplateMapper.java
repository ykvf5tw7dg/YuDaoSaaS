package cn.iocoder.yudao.module.hrm.dal.mysql.salary;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalarySlipTemplateDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HrmSalarySlipTemplateMapper extends BaseMapperX<HrmSalarySlipTemplateDO> {

    default List<HrmSalarySlipTemplateDO> selectListByDefaultStatusDesc() {
        return selectList(new LambdaQueryWrapperX<HrmSalarySlipTemplateDO>()
                .orderByDesc(HrmSalarySlipTemplateDO::getDefaultStatus)
                .orderByDesc(HrmSalarySlipTemplateDO::getId));
    }

    default HrmSalarySlipTemplateDO selectByDefaultStatus(Boolean defaultStatus) {
        return selectOne(new LambdaQueryWrapperX<HrmSalarySlipTemplateDO>()
                .eq(HrmSalarySlipTemplateDO::getDefaultStatus, defaultStatus)
                .orderByDesc(HrmSalarySlipTemplateDO::getId)
                .last("LIMIT 1"));
    }

}
