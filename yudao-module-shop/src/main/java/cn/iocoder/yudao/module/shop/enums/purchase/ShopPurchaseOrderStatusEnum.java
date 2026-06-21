package cn.iocoder.yudao.module.shop.enums.purchase;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 进货单状态枚举。
 */
@Getter
@AllArgsConstructor
public enum ShopPurchaseOrderStatusEnum {

    UNPAID(10, "未结清"),
    PAID(20, "已结清"),
    CANCELED(30, "已取消");

    /**
     * 状态值。
     */
    private final Integer status;
    /**
     * 名称。
     */
    private final String name;

}
