package cn.iocoder.yudao.module.shop.dal.mysql.purchase;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchaseOrderItemDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 进货明细 Mapper。
 */
@Mapper
public interface ShopPurchaseOrderItemMapper extends BaseMapperX<ShopPurchaseOrderItemDO> {

    /**
     * 查询进货单明细。
     *
     * @param orderId 进货单编号
     * @return 进货明细列表
     */
    default List<ShopPurchaseOrderItemDO> selectListByOrderId(Long orderId) {
        return selectList(new LambdaQueryWrapperX<ShopPurchaseOrderItemDO>()
                .eq(ShopPurchaseOrderItemDO::getOrderId, orderId)
                .orderByAsc(ShopPurchaseOrderItemDO::getId));
    }

}
