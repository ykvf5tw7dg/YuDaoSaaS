package cn.iocoder.yudao.module.shop.service.point;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopPointRulePageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopPointRuleSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopPointRuleDO;

import java.util.List;

/**
 * 积分规则 Service 接口。
 */
public interface ShopPointRuleService {

    /**
     * 创建积分规则。
     *
     * @param createReqVO 积分规则创建参数
     * @return 积分规则编号
     */
    Long createPointRule(ShopPointRuleSaveReqVO createReqVO);

    /**
     * 更新积分规则。
     *
     * @param updateReqVO 积分规则更新参数
     */
    void updatePointRule(ShopPointRuleSaveReqVO updateReqVO);

    /**
     * 删除积分规则。
     *
     * @param id 积分规则编号
     */
    void deletePointRule(Long id);

    /**
     * 批量删除积分规则。
     *
     * @param ids 积分规则编号列表
     */
    void deletePointRuleList(List<Long> ids);

    /**
     * 获取积分规则分页。
     *
     * @param pageReqVO 积分规则分页查询参数
     * @return 积分规则分页
     */
    PageResult<ShopPointRuleDO> getPointRulePage(ShopPointRulePageReqVO pageReqVO);

    /**
     * 获取积分规则。
     *
     * @param id 积分规则编号
     * @return 积分规则
     */
    ShopPointRuleDO getPointRule(Long id);

    /**
     * 校验积分规则存在。
     *
     * @param id 积分规则编号
     */
    void validatePointRuleExists(Long id);

}
