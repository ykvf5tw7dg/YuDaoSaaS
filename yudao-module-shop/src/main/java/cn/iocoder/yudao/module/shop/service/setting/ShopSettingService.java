package cn.iocoder.yudao.module.shop.service.setting;

import cn.iocoder.yudao.module.shop.controller.admin.setting.vo.ShopSettingRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.setting.vo.ShopSettingSaveReqVO;

/**
 * Shop 业务设置 Service 接口。
 */
public interface ShopSettingService {

    /**
     * 获取业务设置。
     *
     * @return 业务设置
     */
    ShopSettingRespVO getSetting();

    /**
     * 更新业务设置。
     *
     * @param updateReqVO 业务设置更新参数
     */
    void updateSetting(ShopSettingSaveReqVO updateReqVO);

    /**
     * 获得默认库存预警数量。
     *
     * @return 默认库存预警数量
     */
    Integer getDefaultWarningStockCount();

    /**
     * 更新默认库存预警数量。
     *
     * @param warningStockCount 默认库存预警数量
     */
    void updateDefaultWarningStockCount(Integer warningStockCount);

}
