package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.taxrule.HrmSalaryTaxRuleUpdateReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryTaxRuleDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryTaxRuleMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_TAX_RULE_CANNOT_MODIFY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_TAX_RULE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.*;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryTaxTypeEnum.SALARY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryTaxTypeEnum.REMUNERATION;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryTaxTypeEnum.NONE;

/**
 * HRM 计税规则 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmSalaryTaxRuleServiceImpl implements HrmSalaryTaxRuleService {

    @Resource
    private HrmSalaryTaxRuleMapper salaryTaxRuleMapper;

    // TODO @AI：我们是不是搞成新建；编辑，这样噢？？？貌似这样更合理点？

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_TAX_RULE_TYPE, subType = HRM_SALARY_TAX_RULE_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = HRM_SALARY_TAX_RULE_UPDATE_SUCCESS)
    public void updateSalaryTaxRule(HrmSalaryTaxRuleUpdateReqVO updateReqVO) {
        // 1. 初始化并校验计税规则存在
        initializeSalaryTaxRules();
        HrmSalaryTaxRuleDO taxRule = validateSalaryTaxRuleExists(updateReqVO.getId());
        if (!Objects.equals(SALARY.getType(), taxRule.getType())) {
            throw exception(SALARY_TAX_RULE_CANNOT_MODIFY);
        }

        // 2. 仅更新工资薪金所得税的计税周期
        salaryTaxRuleMapper.updateById(new HrmSalaryTaxRuleDO().setId(taxRule.getId())
                .setCycleType(updateReqVO.getCycleType()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryTaxRule", taxRule);
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(taxRule, HrmSalaryTaxRuleUpdateReqVO.class));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<HrmSalaryTaxRuleDO> getSalaryTaxRuleList() {
        initializeSalaryTaxRules();
        return salaryTaxRuleMapper.selectSimpleList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<Long, HrmSalaryTaxRuleDO> getSalaryTaxRuleMap(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyMap();
        }
        initializeSalaryTaxRules();
        return convertMap(salaryTaxRuleMapper.selectByIds(ids), HrmSalaryTaxRuleDO::getId);
    }

    @Override
    public HrmSalaryTaxRuleDO validateSalaryTaxRuleExists(Long id) {
        initializeSalaryTaxRules();
        HrmSalaryTaxRuleDO taxRule = salaryTaxRuleMapper.selectById(id);
        if (taxRule == null) {
            throw exception(SALARY_TAX_RULE_NOT_EXISTS);
        }
        return taxRule;
    }

    private synchronized void initializeSalaryTaxRules() {
        if (CollUtil.isNotEmpty(salaryTaxRuleMapper.selectSimpleList())) {
            return;
        }
        salaryTaxRuleMapper.insert(new HrmSalaryTaxRuleDO().setName("工资薪金所得税")
                .setType(SALARY.getType()).setTaxEnabled(true).setThreshold(new BigDecimal("5000"))
                .setDecimalScale(2).setCycleType(1));
        salaryTaxRuleMapper.insert(new HrmSalaryTaxRuleDO().setName("劳务报酬所得税")
                .setType(REMUNERATION.getType()).setTaxEnabled(true).setThreshold(new BigDecimal("800"))
                .setDecimalScale(2));
        salaryTaxRuleMapper.insert(new HrmSalaryTaxRuleDO().setName("不计税")
                .setType(NONE.getType()).setTaxEnabled(false).setThreshold(BigDecimal.ZERO));
    }

}
