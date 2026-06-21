package cn.iocoder.yudao.module.shop.dal.mysql.product;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopStockRecordDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * Shop 商品库存流水 Mapper。
 */
@Mapper
public interface ShopStockRecordMapper extends BaseMapperX<ShopStockRecordDO> {
}
