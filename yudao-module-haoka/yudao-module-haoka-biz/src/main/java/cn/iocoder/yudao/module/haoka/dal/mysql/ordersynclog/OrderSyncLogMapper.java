package cn.iocoder.yudao.module.haoka.dal.mysql.ordersynclog;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.ordersynclog.OrderSyncLogDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo.*;

/**
 * 抓单记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface OrderSyncLogMapper extends BaseMapperX<OrderSyncLogDO> {

    default PageResult<OrderSyncLogDO> selectPage(OrderSyncLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderSyncLogDO>()
                .eqIfPresent(OrderSyncLogDO::getSyncType, reqVO.getSyncType())
                .eqIfPresent(OrderSyncLogDO::getSyncShopId, reqVO.getSyncShopId())
                .betweenIfPresent(OrderSyncLogDO::getSyncEndTime, reqVO.getSyncEndTime())
                .betweenIfPresent(OrderSyncLogDO::getSyncCreateTime, reqVO.getSyncCreateTime())
                .betweenIfPresent(OrderSyncLogDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderSyncLogDO::getCreateTime));
    }

}