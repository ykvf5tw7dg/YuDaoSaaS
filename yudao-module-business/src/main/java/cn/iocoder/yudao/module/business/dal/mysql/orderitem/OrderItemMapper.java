package cn.iocoder.yudao.module.business.dal.mysql.orderitem;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.order.OrderDO;
import cn.iocoder.yudao.module.business.dal.dataobject.orderitem.OrderItemDO;
import cn.iocoder.yudao.module.business.enums.OrderRefundStatusEnum;
import cn.iocoder.yudao.module.business.enums.SysRefundStatusEnum;
import cn.iocoder.yudao.module.business.enums.SysSettlementStatusEnum;

import org.apache.ibatis.annotations.Mapper;

import com.github.yulichang.wrapper.MPJLambdaWrapper;

import cn.iocoder.yudao.module.business.controller.admin.orderitem.vo.*;
import cn.iocoder.yudao.framework.common.util.date.DateUtils;

/**
 * 订单条目 Mapper
 *
 * @author Larry
 */
@Mapper
public interface OrderItemMapper extends BaseMapperX<OrderItemDO> {

    default PageResult<OrderItemDO> selectPage(OrderItemPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderItemDO>()
                .eqIfPresent(OrderItemDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(OrderItemDO::getTid, reqVO.getTid())
                .eqIfPresent(OrderItemDO::getOid, reqVO.getOid())
                .eqIfPresent(OrderItemDO::getSkuId, reqVO.getSkuId())
                .eqIfPresent(OrderItemDO::getTitle, reqVO.getTitle())
                .eqIfPresent(OrderItemDO::getOrderRefundTagsStatus, reqVO.getOrderRefundTagsStatus())
                .eqIfPresent(OrderItemDO::getOrderStatus, reqVO.getOrderStatus())
                .eqIfPresent(OrderItemDO::getOrderStatusDesc, reqVO.getOrderStatusDesc())
                .eqIfPresent(OrderItemDO::getOuterId, reqVO.getOuterId())
                .eqIfPresent(OrderItemDO::getOuterSkuId, reqVO.getOuterSkuId())
                .eqIfPresent(OrderItemDO::getSkuPrice, reqVO.getSkuPrice())
                .likeIfPresent(OrderItemDO::getSkuPropertiesName, reqVO.getSkuPropertiesName())
                .likeIfPresent(OrderItemDO::getSkuShortPropertiesName, reqVO.getSkuShortPropertiesName())
                .eqIfPresent(OrderItemDO::getNum, reqVO.getNum())
                .eqIfPresent(OrderItemDO::getPicPath, reqVO.getPicPath())
                .eqIfPresent(OrderItemDO::getLogisticNo, reqVO.getLogisticNo())
                .eqIfPresent(OrderItemDO::getLogisticCompany, reqVO.getLogisticCompany())
                .eqIfPresent(OrderItemDO::getPayment, reqVO.getPayment())
                .eqIfPresent(OrderItemDO::getAdjustAmount, reqVO.getAdjustAmount())
                .betweenIfPresent(OrderItemDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OrderItemDO::getSysRefundStatus, reqVO.getSysRefundStatus())
                .eqIfPresent(OrderItemDO::getSysSettlementStatus, reqVO.getSysSettlementStatus())
                .orderByDesc(OrderItemDO::getId));
    }

    default List<OrderItemDO> selectList(OrderItemPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OrderItemDO>()
                .eqIfPresent(OrderItemDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(OrderItemDO::getTid, reqVO.getTid())
                .eqIfPresent(OrderItemDO::getOid, reqVO.getOid())
                .eqIfPresent(OrderItemDO::getSkuId, reqVO.getSkuId())
                .eqIfPresent(OrderItemDO::getTitle, reqVO.getTitle())
                .eqIfPresent(OrderItemDO::getOrderRefundTagsStatus, reqVO.getOrderRefundTagsStatus())
                .eqIfPresent(OrderItemDO::getOrderStatus, reqVO.getOrderStatus())
                .eqIfPresent(OrderItemDO::getOrderStatusDesc, reqVO.getOrderStatusDesc())
                .eqIfPresent(OrderItemDO::getOuterId, reqVO.getOuterId())
                .eqIfPresent(OrderItemDO::getOuterSkuId, reqVO.getOuterSkuId())
                .eqIfPresent(OrderItemDO::getSkuPrice, reqVO.getSkuPrice())
                .likeIfPresent(OrderItemDO::getSkuPropertiesName, reqVO.getSkuPropertiesName())
                .likeIfPresent(OrderItemDO::getSkuShortPropertiesName, reqVO.getSkuShortPropertiesName())
                .eqIfPresent(OrderItemDO::getNum, reqVO.getNum())
                .eqIfPresent(OrderItemDO::getPicPath, reqVO.getPicPath())
                .eqIfPresent(OrderItemDO::getLogisticNo, reqVO.getLogisticNo())
                .eqIfPresent(OrderItemDO::getLogisticCompany, reqVO.getLogisticCompany())
                .eqIfPresent(OrderItemDO::getPayment, reqVO.getPayment())
                .eqIfPresent(OrderItemDO::getAdjustAmount, reqVO.getAdjustAmount())
                .eqIfPresent(OrderItemDO::getSysRefundStatus, reqVO.getSysRefundStatus())
                .eqIfPresent(OrderItemDO::getSysSettlementStatus, reqVO.getSysSettlementStatus())
                .orderByDesc(OrderItemDO::getId));
    }


    /**
     * 查询31天前退款成功的订单条目
     * @return
     */
    default List<OrderItemDO> select31DaysRefundSuccessOrderItem() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime thirtyDaysAgo = DateUtils.of(DateUtils.addTime(Duration.ofDays(-31)));
        return selectList(new MPJLambdaWrapper<OrderItemDO>()
                .leftJoin(OrderDO.class, OrderDO::getId, OrderItemDO::getOrderId)
                .eq(OrderItemDO::getRefundStatus, OrderRefundStatusEnum.REFUND_SUCCESS.getCode())
                .between(OrderDO::getShipTime, thirtyDaysAgo, now));
    }


    /**
     * 查询店铺已结算待退款订单条目
     * @param platformId 店铺平台id
     * @return 待退款订单条目列表
     */
    default List<OrderItemDO> selectWaitRefundListByShopId(String platformId) {
        return selectList(new MPJLambdaWrapper<OrderItemDO>()
                .leftJoin(OrderDO.class, OrderDO::getId, OrderItemDO::getOrderId)
                .eq(OrderDO::getPlatformId, platformId)
                .eq(OrderItemDO::getSysSettlementStatus, SysSettlementStatusEnum.SETTLED.getCode())
                .eq(OrderItemDO::getSysRefundStatus, SysRefundStatusEnum.WAIT_REFUND.getCode())
              );
    }

}