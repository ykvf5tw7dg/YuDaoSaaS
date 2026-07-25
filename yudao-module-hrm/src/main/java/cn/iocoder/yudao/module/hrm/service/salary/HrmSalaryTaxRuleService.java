package cn.iocoder.yudao.module.hrm.service.salary;

import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.taxrule.HrmSalaryTaxRuleUpdateReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryTaxRuleDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

// TODO @AI：注释风格；5
/**
 * HRM 计税规则 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmSalaryTaxRuleService {

    void updateSalaryTaxRule(HrmSalaryTaxRuleUpdateReqVO updateReqVO);

    List<HrmSalaryTaxRuleDO> getSalaryTaxRuleList();

    // TODO @AI：应该一个返回 list（ids） 的方法；然后 有个 default map 转换；项目有可以参考的
    Map<Long, HrmSalaryTaxRuleDO> getSalaryTaxRuleMap(Collection<Long> ids);

    HrmSalaryTaxRuleDO validateSalaryTaxRuleExists(Long id);

}
