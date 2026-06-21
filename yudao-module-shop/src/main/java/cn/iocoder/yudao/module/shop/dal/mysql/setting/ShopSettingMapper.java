package cn.iocoder.yudao.module.shop.dal.mysql.setting;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * Shop 业务设置 Mapper。
 */
@Mapper
public interface ShopSettingMapper extends BaseMapperX<ShopSettingDO> {

    default ShopSettingDO selectByKeyName(String keyName) {
        return selectOne(new LambdaQueryWrapperX<ShopSettingDO>()
                .eq(ShopSettingDO::getKeyName, keyName));
    }

    default ShopSettingDO selectByKeyNameAndTenantId(String keyName, Long tenantId) {
        return selectOne(new LambdaQueryWrapperX<ShopSettingDO>()
                .eq(ShopSettingDO::getKeyName, keyName)
                .eq(ShopSettingDO::getTenantId, tenantId));
    }

}
