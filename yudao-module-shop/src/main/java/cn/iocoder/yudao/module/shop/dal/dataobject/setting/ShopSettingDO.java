package cn.iocoder.yudao.module.shop.dal.dataobject.setting;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Shop 业务设置 DO。
 */
@TableName("shop_setting")
@KeySequence("shop_setting_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopSettingDO extends BaseDO {

    /**
     * 设置编号。
     */
    private Long id;
    /**
     * 设置键。
     */
    private String keyName;
    /**
     * 设置值。
     */
    private String settingValue;
    /**
     * 备注。
     */
    private String remark;
    /**
     * 租户编号。
     */
    private Long tenantId;

}
