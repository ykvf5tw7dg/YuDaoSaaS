package cn.iocoder.yudao.module.shop.dal.mysql.point;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopPointRulePageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopPointRuleDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 积分规则 Mapper。
 */
@Mapper
public interface ShopPointRuleMapper extends BaseMapperX<ShopPointRuleDO> {

    /**
     * 分页查询积分规则。
     *
     * @param reqVO 积分规则分页查询条件
     * @return 积分规则分页结果
     */
    default PageResult<ShopPointRuleDO> selectPage(ShopPointRulePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopPointRuleDO>()
                .likeIfPresent(ShopPointRuleDO::getName, reqVO.getName())
                .eqIfPresent(ShopPointRuleDO::getStatus, reqVO.getStatus())
                .orderByDesc(ShopPointRuleDO::getId));
    }

    /**
     * 查询其他已启用积分规则。
     *
     * @param excludeId 需要排除的规则编号
     * @return 已启用积分规则
     */
    default ShopPointRuleDO selectEnabledRuleExcludeId(Long excludeId) {
        LambdaQueryWrapperX<ShopPointRuleDO> queryWrapper = new LambdaQueryWrapperX<ShopPointRuleDO>()
                .eq(ShopPointRuleDO::getStatus, CommonStatusEnum.ENABLE.getStatus())
                .last("LIMIT 1");
        if (excludeId != null) {
            queryWrapper.ne(ShopPointRuleDO::getId, excludeId);
        }
        return selectOne(queryWrapper);
    }

    /**
     * 禁用排除指定规则外的已启用规则。
     *
     * @param excludeId 需要保留启用状态的规则编号
     */
    default void disableEnabledRuleExcludeId(Long excludeId) {
        LambdaUpdateWrapper<ShopPointRuleDO> updateWrapper = new LambdaUpdateWrapper<ShopPointRuleDO>()
                .set(ShopPointRuleDO::getStatus, CommonStatusEnum.DISABLE.getStatus())
                .eq(ShopPointRuleDO::getStatus, CommonStatusEnum.ENABLE.getStatus());
        if (excludeId != null) {
            updateWrapper.ne(ShopPointRuleDO::getId, excludeId);
        }
        update(null, updateWrapper);
    }

}
