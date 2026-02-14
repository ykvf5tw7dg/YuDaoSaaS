package cn.iocoder.yudao.module.infra.service.autocode.rule;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule.AutoCodeRulePageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule.AutoCodeRuleSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRuleDO;

import javax.validation.Valid;
import java.util.List;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
public interface AutoCodeRuleService
{

    /**
     * 创建编码生成规则
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAutoCodeRule(@Valid AutoCodeRuleSaveReqVO createReqVO);

    /**
     * 更新编码生成规则
     *
     * @param updateReqVO 更新信息
     */
    void updateAutoCodeRule(@Valid AutoCodeRuleSaveReqVO updateReqVO);

    /**
     * 删除编码生成规则
     *
     * @param ruleId 编号
     */
    void deleteAutoCodeRule(Long ruleId);

    /**
     * 批量删除编码生成规则
     *
     * @param ruleIds 编号
     */
    void deleteAutoCodeRuleList(List<Long> ruleIds);

    /**
     * 获得全部编码生成规则列表
     *
     * @return 编码生成规则列表
     */
    List<AutoCodeRuleDO> getRuleList();

    /**
     * 获得编码生成规则
     *
     * @param ruleId 编号
     * @return 编码生成规则
     */
    AutoCodeRuleDO getAutoCodeRule(Long ruleId);

    /**
     * 获得编码生成规则分页
     *
     * @param pageReqVO 分页查询
     * @return 编码生成规则分页
     */
    PageResult<AutoCodeRuleDO> getAutoCodeRulePage(AutoCodeRulePageReqVO pageReqVO);

    /**
     * 根据编码获取AutoCodeRuleDO对象
     *
     * @param code 编码
     * @return 对应的AutoCodeRuleDO对象
     */
    AutoCodeRuleDO getOne(String code);



    // List<AutoCodeRuleDO> selectAutoCodeRecordList(AutoCodeRuleDO param);
}

