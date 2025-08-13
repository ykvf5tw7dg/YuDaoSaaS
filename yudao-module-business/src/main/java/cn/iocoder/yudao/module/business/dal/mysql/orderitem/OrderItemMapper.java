package cn.iocoder.yudao.module.business.dal.mysql.orderitem;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.orderitem.OrderItemDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.business.controller.admin.orderitem.vo.*;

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
                .orderByDesc(OrderItemDO::getId));
    }

}