package cn.iocoder.yudao.module.infra.dal.mysql.autocode;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule.AutoCodeRulePageReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRuleDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Mapper
public interface AutoCodeRuleMapper extends BaseMapperX<AutoCodeRuleDO>
{

    /**
     * 分页查询自动编码规则信息
     *
     * @param reqVO 分页查询请求参数对象
     * @return 分页查询结果
     */
    default PageResult<AutoCodeRuleDO> selectPage(AutoCodeRulePageReqVO reqVO)
    {
        return selectPage(reqVO, new LambdaQueryWrapperX<AutoCodeRuleDO>()
                .likeIfPresent(AutoCodeRuleDO::getRuleCode, reqVO.getRuleCode())
                .likeIfPresent(AutoCodeRuleDO::getRuleName, reqVO.getRuleName())
                .eqIfPresent(AutoCodeRuleDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(AutoCodeRuleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AutoCodeRuleDO::getRuleId));
    }

    /**
     * 根据编码规则对象查询对应的AutoCodeRuleDO对象列表
     *
     * @param autoCodeRuleDO 编码规则对象
     * @return AutoCodeRuleDO对象列表
     */
    default List<AutoCodeRuleDO> selectAutoCodeRecordList(AutoCodeRuleDO autoCodeRuleDO)
    {
        return selectList(new LambdaQueryWrapperX<AutoCodeRuleDO>().eq(AutoCodeRuleDO::getRuleCode, autoCodeRuleDO.getRuleCode()));
    }

    /**
     * 根据规则代码查询自动编码规则对象
     *
     * @param ruleCode 规则代码
     * @return 符合条件的自动编码规则对象
     */
    default AutoCodeRuleDO selectByCode(String ruleCode)
    {
        return selectOne(new LambdaQueryWrapperX<AutoCodeRuleDO>().eq(AutoCodeRuleDO::getRuleCode, ruleCode));
    }

    /**
     * 根据规则名称查询自动编码规则对象
     *
     * @param ruleName 规则名称
     * @return 符合条件的自动编码规则对象
     */
    default AutoCodeRuleDO selectByName(String ruleName)
    {
        return selectOne(new LambdaQueryWrapperX<AutoCodeRuleDO>().eq(AutoCodeRuleDO::getRuleName, ruleName));
    }

}

