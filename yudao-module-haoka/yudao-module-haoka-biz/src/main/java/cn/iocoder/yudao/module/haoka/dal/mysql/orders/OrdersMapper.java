package cn.iocoder.yudao.module.haoka.dal.mysql.orders;

import java.util.*;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.haoka.controller.admin.orders.vo.*;

/**
 * 订单 Mapper
 *
 * @author xiongxiong
 */
@Mapper
public interface OrdersMapper extends BaseMapperX<OrdersDO> {

    default PageResult<OrdersDO> selectPage(OrdersPageReqVO reqVO) {
        List<Long> status = reqVO.getStatus();
        LambdaQueryWrapperX<OrdersDO> lambdaQueryWrapperX = new LambdaQueryWrapperX<OrdersDO>()
                .eqIfPresent(OrdersDO::getId, reqVO.getId())
                .likeIfPresent(OrdersDO::getSupplierProductSku, reqVO.getSupplierProductSku())
                .likeIfPresent(OrdersDO::getSupplierProductName, reqVO.getSupplierProductName())
                .eqIfPresent(OrdersDO::getSource, reqVO.getSource())
                .betweenIfPresent(OrdersDO::getOrderedAt, reqVO.getOrderedAt())
                .betweenIfPresent(OrdersDO::getProducedAt, reqVO.getProducedAt())
                .eqIfPresent(OrdersDO::getPlanMobileProduced, reqVO.getPlanMobileProduced())
                .betweenIfPresent(OrdersDO::getActivatedAt, reqVO.getActivatedAt())
                .eqIfPresent(OrdersDO::getIdCardNum, reqVO.getIdCardNum())
                .betweenIfPresent(OrdersDO::getRechargedAt, reqVO.getRechargedAt())
                .eqIfPresent(OrdersDO::getMemo, reqVO.getMemo())
                .eqIfPresent(OrdersDO::getAmount, reqVO.getAmount())
                .betweenIfPresent(OrdersDO::getStatusUpdatedAt, reqVO.getStatusUpdatedAt())
                .eqIfPresent(OrdersDO::getRefundStatus, reqVO.getRefundStatus())
                .eqIfPresent(OrdersDO::getActiveStatus, reqVO.getActiveStatus())
                .eqIfPresent(OrdersDO::getPlanMobile, reqVO.getPlanMobile())
                .eqIfPresent(OrdersDO::getIsUrgent, reqVO.getIsUrgent())
                .eqIfPresent(OrdersDO::getRealSourceId, reqVO.getRealSourceId())
                .eqIfPresent(OrdersDO::getAddressMobile, reqVO.getAddressMobile())
                .eqIfPresent(OrdersDO::getTrackingNumber, reqVO.getTrackingNumber())
                .likeIfPresent(OrdersDO::getMerchantName, reqVO.getMerchantName())
                .eqIfPresent(OrdersDO::getFlag, reqVO.getFlag())
                .betweenIfPresent(OrdersDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrdersDO::getCreateTime);
        if(CollectionUtil.isNotEmpty(status)){
            lambdaQueryWrapperX.in(OrdersDO::getStatus, status);
        }

        return selectPage(reqVO, lambdaQueryWrapperX);
    }

}
