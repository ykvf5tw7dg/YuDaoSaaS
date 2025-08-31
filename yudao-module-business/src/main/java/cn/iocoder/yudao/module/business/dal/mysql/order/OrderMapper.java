package cn.iocoder.yudao.module.business.dal.mysql.order;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.order.OrderDO;
import cn.iocoder.yudao.module.business.enums.SysSettlementStatusEnum;

import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.business.controller.admin.order.vo.*;

/**
 * 订单 Mapper
 *
 * @author Larry
 */
@Mapper
public interface OrderMapper extends BaseMapperX<OrderDO> {

    default LocalDateTime[] parseShipTime(LocalDate[] shipTime) {
        LocalDateTime[] result = new LocalDateTime[2];
        if (shipTime == null || shipTime.length < 1) {
            return result;
        }
        // 暂时取第一个日期，
        result[0] = shipTime[0].atStartOfDay();
        result[1] = shipTime[1].plusDays(1).atStartOfDay();
        return result;
    }

    default PageResult<OrderDO> selectPage(OrderPageReqVO reqVO) {
        LocalDateTime[] shipTime = parseShipTime(reqVO.getShipTime());
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderDO>()
                .eqIfPresent(OrderDO::getBuyerOpenId, reqVO.getBuyerOpenId())
                .eqIfPresent(OrderDO::getPlatformId, reqVO.getPlatformId())
                .eqIfPresent(OrderDO::getTid, reqVO.getTid())
                .eqIfPresent(OrderDO::getStatus, reqVO.getStatus())
                .eqIfPresent(OrderDO::getStatusDesc, reqVO.getStatusDesc())
                .betweenIfPresent(OrderDO::getPayTime, reqVO.getPayTime())
                .eqIfPresent(OrderDO::getPayment, reqVO.getPayment())
                .eqIfPresent(OrderDO::getSellerPrice, reqVO.getSellerPrice())
                .eqIfPresent(OrderDO::getTotalFee, reqVO.getTotalFee())
                .eqIfPresent(OrderDO::getTotalPromotionAmount, reqVO.getTotalPromotionAmount())
                .eqIfPresent(OrderDO::getLogisticsInfoList, reqVO.getLogisticsInfoList())
                .eqIfPresent(OrderDO::getReceiverCity, reqVO.getReceiverCity())
                .eqIfPresent(OrderDO::getReceiverDistrict, reqVO.getReceiverDistrict())
                .eqIfPresent(OrderDO::getReceiverState, reqVO.getReceiverState())
                .betweenIfPresent(OrderDO::getCreated, reqVO.getCreated())
                .eqIfPresent(OrderDO::getSysRefundStatus, reqVO.getSysRefundStatus())
                .eqIfPresent(OrderDO::getSysSettlementStatus, reqVO.getSysSettlementStatus())
                .betweenIfPresent(OrderDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(OrderDO::getCreateTime, reqVO.getCreateTime())
                .geIfPresent(OrderDO::getShipTime, shipTime[0])
                .ltIfPresent(OrderDO::getShipTime, shipTime[1])
                .orderByDesc(OrderDO::getCreated));
    }

    default List<OrderDO> selectList(OrderPageReqVO reqVO) {
        LocalDateTime[] shipTime = parseShipTime(reqVO.getShipTime());
        return selectList(new LambdaQueryWrapperX<OrderDO>()
                .eqIfPresent(OrderDO::getPlatformId, reqVO.getPlatformId())
                .eqIfPresent(OrderDO::getStatus, reqVO.getStatus())
                .eqIfPresent(OrderDO::getStatusDesc, reqVO.getStatusDesc())
                .betweenIfPresent(OrderDO::getPayTime, reqVO.getPayTime())
                .eqIfPresent(OrderDO::getPayment, reqVO.getPayment())
                .eqIfPresent(OrderDO::getSellerPrice, reqVO.getSellerPrice())
                .eqIfPresent(OrderDO::getTotalFee, reqVO.getTotalFee())
                .eqIfPresent(OrderDO::getTotalPromotionAmount, reqVO.getTotalPromotionAmount())
                .eqIfPresent(OrderDO::getLogisticsInfoList, reqVO.getLogisticsInfoList())
                .eqIfPresent(OrderDO::getReceiverCity, reqVO.getReceiverCity())
                .eqIfPresent(OrderDO::getReceiverDistrict, reqVO.getReceiverDistrict())
                .eqIfPresent(OrderDO::getReceiverState, reqVO.getReceiverState())
                .betweenIfPresent(OrderDO::getCreated, reqVO.getCreated())
                .eqIfPresent(OrderDO::getSysRefundStatus, reqVO.getSysRefundStatus())
                .eqIfPresent(OrderDO::getSysSettlementStatus, reqVO.getSysSettlementStatus())
                .betweenIfPresent(OrderDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(OrderDO::getCreateTime, reqVO.getCreateTime())
                .geIfPresent(OrderDO::getShipTime, shipTime[0])
                .ltIfPresent(OrderDO::getShipTime, shipTime[1])
                .orderByDesc(OrderDO::getCreated));
    }


    default List<OrderDO> selectNotSettledList(OrderPageReqVO reqVO) {
        LocalDateTime[] shipTime = parseShipTime(reqVO.getShipTime());
        return selectList(new LambdaQueryWrapperX<OrderDO>()
                .eqIfPresent(OrderDO::getPlatformId, reqVO.getPlatformId())
                .eqIfPresent(OrderDO::getStatus, reqVO.getStatus())
                .eqIfPresent(OrderDO::getStatusDesc, reqVO.getStatusDesc())
                .betweenIfPresent(OrderDO::getPayTime, reqVO.getPayTime())
                .eqIfPresent(OrderDO::getPayment, reqVO.getPayment())
                .eqIfPresent(OrderDO::getSellerPrice, reqVO.getSellerPrice())
                .eqIfPresent(OrderDO::getTotalFee, reqVO.getTotalFee())
                .eqIfPresent(OrderDO::getTotalPromotionAmount, reqVO.getTotalPromotionAmount())
                .eqIfPresent(OrderDO::getLogisticsInfoList, reqVO.getLogisticsInfoList())
                .eqIfPresent(OrderDO::getReceiverCity, reqVO.getReceiverCity())
                .eqIfPresent(OrderDO::getReceiverDistrict, reqVO.getReceiverDistrict())
                .eqIfPresent(OrderDO::getReceiverState, reqVO.getReceiverState())
                .betweenIfPresent(OrderDO::getCreated, reqVO.getCreated())
                .betweenIfPresent(OrderDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(OrderDO::getCreateTime, reqVO.getCreateTime())
                .geIfPresent(OrderDO::getShipTime, shipTime[0])
                .ltIfPresent(OrderDO::getShipTime, shipTime[1])
                .eq(OrderDO::getSysSettlementStatus, SysSettlementStatusEnum.UNSETTLED.getCode())
                .orderByDesc(OrderDO::getId));
    }
}