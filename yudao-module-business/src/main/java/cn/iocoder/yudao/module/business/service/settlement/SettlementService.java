package cn.iocoder.yudao.module.business.service.settlement;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.business.controller.admin.order.vo.OrderPageReqVO;
import cn.iocoder.yudao.module.business.controller.admin.order.vo.OrderRespVO;
import cn.iocoder.yudao.module.business.controller.admin.settlement.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.settlement.SettlementDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 结算 Service 接口
 *
 * @author 德鲁艾萌
 */
public interface SettlementService {

    /**
     * 创建结算
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSettlement(@Valid OrderPageReqVO createReqVO);

    /**
     * 更新结算
     *
     * @param updateReqVO 更新信息
     */
    void updateSettlement(@Valid SettlementSaveReqVO updateReqVO);

    /**
     * 删除结算
     *
     * @param id 编号
     */
    void deleteSettlement(Long id);

    /**
    * 批量删除结算
    *
    * @param ids 编号
    */
    void deleteSettlementListByIds(List<Long> ids);

    /**
     * 获得结算
     *
     * @param id 编号
     * @return 结算
     */
    SettlementDO getSettlement(Long id);

    /**
     * 获得结算分页
     *
     * @param pageReqVO 分页查询
     * @return 结算分页
     */
    PageResult<SettlementDO> getSettlementPage(SettlementPageReqVO pageReqVO);


    /**
     * 获得结算详情
     *
     * @param id 编号
     * @return 结算详情
     */
    SettlementDetailVO getSettlementDetail(Long id);


    /**
     * 结算
     *
     * @param id 编号
     */
    void settlement(Long id);



    void markRefundOrder();


    /**
     * 获得结算退款统计
     * 统计当前店铺应当退款额数据
     * @param shopId 店铺id
     * @return 结算退款统计
     */
    SettlementRefundStatRespVO getSettlementRefundStat(Long shopId);

    /**
     * 标记退款
     * @param orderItemIds 订单子项id
     */
    void refundMark(List<Long> orderItemIds);


    /**
     * 获得结算单中的订单
     * @param settlementId 结算id
     * @return 结算单中的订单
     */
    List<OrderRespVO> getSettlementOrder(Long settlementId);
}