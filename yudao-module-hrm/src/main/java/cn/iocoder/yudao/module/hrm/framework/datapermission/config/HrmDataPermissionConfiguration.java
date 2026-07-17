package cn.iocoder.yudao.module.hrm.framework.datapermission.config;

import cn.iocoder.yudao.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * hrm 模块的 datapermission 组件的 Configuration
 *
 * @author 芋道源码
 */
@Configuration(proxyBeanMethods = false)
public class HrmDataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer hrmDeptDataPermissionRuleCustomizer() {
        return rule -> {
            rule.addDeptColumn(HrmEmployeeDO.class);
            rule.addUserColumn(HrmEmployeeDO.class);
            rule.addDeptColumn(HrmRecruitPostDO.class);
        };
    }

}
