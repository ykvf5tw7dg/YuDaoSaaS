package cn.iocoder.yudao.module.haoka.dal.mysql.orderoperatelog;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orderoperatelog.OrderOperateLogDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog.vo.*;

/**
 * 订单操作日志 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface OrderOperateLogMapper extends BaseMapperX<OrderOperateLogDO> {

    default PageResult<OrderOperateLogDO> selectPage(OrderOperateLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderOperateLogDO>()
                .eqIfPresent(OrderOperateLogDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(OrderOperateLogDO::getMsg, reqVO.getMsg())
                .eqIfPresent(OrderOperateLogDO::getMsgSource, reqVO.getMsgSource())
                .eqIfPresent(OrderOperateLogDO::getMsgType, reqVO.getMsgType())
                .eqIfPresent(OrderOperateLogDO::getRemark, reqVO.getRemark())
                .eqIfPresent(OrderOperateLogDO::getDeptId, reqVO.getDeptId())
                .betweenIfPresent(OrderOperateLogDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OrderOperateLogDO::getId));
    }

}