package cn.iocoder.yudao.module.shop.dal.mysql.sale;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.dal.dataobject.sale.ShopSaleOrderItemDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 出售订单明细 Mapper。
 */
@Mapper
public interface ShopSaleOrderItemMapper extends BaseMapperX<ShopSaleOrderItemDO> {

    /**
     * 查询订单明细。
     *
     * @param orderId 订单编号
     * @return 订单明细列表
     */
    default List<ShopSaleOrderItemDO> selectListByOrderId(Long orderId) {
        return selectList(new LambdaQueryWrapperX<ShopSaleOrderItemDO>()
                .eq(ShopSaleOrderItemDO::getOrderId, orderId)
                .orderByAsc(ShopSaleOrderItemDO::getId));
    }

}
