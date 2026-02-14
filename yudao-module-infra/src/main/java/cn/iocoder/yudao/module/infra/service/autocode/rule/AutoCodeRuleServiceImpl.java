package cn.iocoder.yudao.module.infra.service.autocode.rule;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule.AutoCodeRulePageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule.AutoCodeRuleSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRuleDO;
import cn.iocoder.yudao.module.infra.dal.mysql.autocode.AutoCodeRuleMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.infra.enums.ErrorCodeConstants.*;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Service
@Validated
public class AutoCodeRuleServiceImpl implements AutoCodeRuleService
{

    @Resource
    private AutoCodeRuleMapper autoCodeRuleMapper;

    /**
     * 创建自动编码规则
     *
     * @param createReqVO 创建自动编码规则所需的请求参数对象
     * @return 创建成功的自动编码规则的ID
     */
    @Override
    public Long createAutoCodeRule(AutoCodeRuleSaveReqVO createReqVO)
    {
        // 校验规则编码是否唯一
        validateRuleUnique(createReqVO);
        // 插入
        AutoCodeRuleDO autoCodeRule = BeanUtils.toBean(createReqVO, AutoCodeRuleDO.class);
        autoCodeRuleMapper.insert(autoCodeRule);
        // 返回
        return autoCodeRule.getRuleId();
    }

    /**
     * 更新自动编码规则
     *
     * @param updateReqVO 更新请求参数对象
     */
    @Override
    public void updateAutoCodeRule(AutoCodeRuleSaveReqVO updateReqVO)
    {
        // 校验唯一性
        validateRuleUnique(updateReqVO);
        // 检查要更新的记录是否存在
        validateAutoCodeRuleExists(updateReqVO.getRuleId());
        // 更新
        AutoCodeRuleDO updateObj = BeanUtils.toBean(updateReqVO, AutoCodeRuleDO.class);
        autoCodeRuleMapper.updateById(updateObj);
    }

    /**
     * 根据规则ID删除自动编码规则
     *
     * @param ruleId 规则ID
     */
    @Override
    public void deleteAutoCodeRule(Long ruleId)
    {
        // 校验存在
        validateAutoCodeRuleExists(ruleId);
        // 删除
        autoCodeRuleMapper.deleteById(ruleId);
    }

    @Override
    public void deleteAutoCodeRuleList(List<Long> ruleIds)
    {
        autoCodeRuleMapper.deleteByIds(ruleIds);
    }

    @Override
    public List<AutoCodeRuleDO> getRuleList()
    {
        return autoCodeRuleMapper.selectList();
    }

    /**
     * 根据规则ID获取自动编码规则对象
     *
     * @param ruleId 规则ID
     * @return 自动编码规则对象
     */
    @Override
    public AutoCodeRuleDO getAutoCodeRule(Long ruleId)
    {
        return autoCodeRuleMapper.selectById(ruleId);
    }

    /**
     * 分页查询自动编码规则列表
     *
     * @param pageReqVO 分页查询请求参数对象
     * @return 分页查询结果
     */
    @Override
    public PageResult<AutoCodeRuleDO> getAutoCodeRulePage(AutoCodeRulePageReqVO pageReqVO)
    {
        return autoCodeRuleMapper.selectPage(pageReqVO);
    }

    /**
     * 根据规则代码获取自动编码规则对象
     *
     * @param ruleCode 规则代码
     * @return 符合条件的自动编码规则对象
     */
    @Override
    public AutoCodeRuleDO getOne(String ruleCode)
    {
        AutoCodeRuleDO param = new AutoCodeRuleDO();
        param.setRuleCode(ruleCode);
        List<AutoCodeRuleDO> rules = autoCodeRuleMapper.selectAutoCodeRecordList(param);
        if (CollectionUtil.isNotEmpty(rules)) {
            return rules.get(0);
        }
        return null;
    }

    // TODO gnomeshgh: 后面考虑把autoCodeUtil迁移到公共类common
    // @Override
    // public List<AutoCodeRuleDO> selectAutoCodeRecordList(AutoCodeRuleDO param)
    // {
    //     List<AutoCodeRuleDO> list = autoCodeRuleMapper.selectList(AutoCodeRuleDO::getRuleCode, param.getRuleCode());
    //     list.sort(Comparator.comparing(AutoCodeRuleDO::getRuleCode));
    //     return list;
    // }


    // =============================== 校验方法 ===============================


    /**
     * 校验规则编码和名称是否唯一
     *
     * @param reqVO 规则保存请求对象
     */
    private void validateRuleUnique(AutoCodeRuleSaveReqVO reqVO)
    {
        // 校验编码是否唯一
        AutoCodeRuleDO partByCode = autoCodeRuleMapper.selectByCode(reqVO.getRuleCode());
        if (partByCode != null && !partByCode.getRuleCode().equals(reqVO.getRuleCode())) {
            throw exception(AUTO_CODE_RULE_CODE_EXISTS);
        }

        // 校验名称是否唯一
        AutoCodeRuleDO partByName = autoCodeRuleMapper.selectByName(reqVO.getRuleName());
        if (partByName != null && !partByName.getRuleId().equals(reqVO.getRuleId())) {
            throw exception(AUTO_CODE_RULE_NAME_EXISTS);
        }
    }

    /**
     * 验证自动编码规则是否存在
     *
     * @param ruleId 自动编码规则ID
     */
    private void validateAutoCodeRuleExists(Long ruleId)
    {
        if (ruleId == null) {
            return;
        }
        if (autoCodeRuleMapper.selectById(ruleId) == null) {
            throw exception(AUTO_CODE_RULE_NOT_EXISTS);
        }
    }
}
