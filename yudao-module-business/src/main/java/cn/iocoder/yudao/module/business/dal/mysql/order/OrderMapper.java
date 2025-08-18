package cn.iocoder.yudao.module.business.dal.mysql.order;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.order.OrderDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.business.controller.admin.order.vo.*;

/**
 * 订单 Mapper
 *
 * @author Larry
 */
@Mapper
public interface OrderMapper extends BaseMapperX<OrderDO> {

    default PageResult<OrderDO> selectPage(OrderPageReqVO reqVO) {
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
                .eqIfPresent(OrderDO::getCreated, reqVO.getCreated())
                .eqIfPresent(OrderDO::getSysStatus, reqVO.getSysStatus())
                .betweenIfPresent(OrderDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(OrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderDO::getId));
    }

    default List<OrderDO> selectList(OrderPageReqVO reqVO) {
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
                .eqIfPresent(OrderDO::getCreated, reqVO.getCreated())
                .eqIfPresent(OrderDO::getSysStatus, reqVO.getSysStatus())
                .betweenIfPresent(OrderDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(OrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderDO::getId));
    }
}