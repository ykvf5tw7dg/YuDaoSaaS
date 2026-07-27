package cn.iocoder.yudao.module.hrm.dal.mysql.salary;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalarySlipTemplateDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HrmSalarySlipTemplateMapper extends BaseMapperX<HrmSalarySlipTemplateDO> {

    default List<HrmSalarySlipTemplateDO> selectListByDefaultStatusDesc() {
        return selectList(new LambdaQueryWrapperX<HrmSalarySlipTemplateDO>()
                .orderByDesc(HrmSalarySlipTemplateDO::getDefaultStatus)
                .orderByDesc(HrmSalarySlipTemplateDO::getId));
    }

    // TODO @AI：selectByDefault？
    default HrmSalarySlipTemplateDO selectDefault() {
        return selectOne(new LambdaQueryWrapperX<HrmSalarySlipTemplateDO>()
                .eq(HrmSalarySlipTemplateDO::getDefaultStatus, true)
                .last("LIMIT 1"));
    }

    // TODO @AI：是不是查询后，按照 id 更新噢。然后 updateObj 也在 service 处理；mapper 尽量专注；
    default void updateDefaultStatusToFalse(Long excludeId) {
        update(null, new LambdaUpdateWrapper<HrmSalarySlipTemplateDO>()
                .ne(HrmSalarySlipTemplateDO::getId, excludeId)
                .eq(HrmSalarySlipTemplateDO::getDefaultStatus, true)
                .set(HrmSalarySlipTemplateDO::getDefaultStatus, false));
    }

}
