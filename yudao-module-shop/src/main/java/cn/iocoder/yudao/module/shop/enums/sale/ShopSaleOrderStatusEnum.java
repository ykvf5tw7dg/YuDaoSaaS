package cn.iocoder.yudao.module.shop.enums.sale;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 出售订单状态枚举。
 */
@Getter
@AllArgsConstructor
public enum ShopSaleOrderStatusEnum {

    NORMAL(10, "正常"),
    CANCELED(20, "已取消");

    /**
     * 状态值。
     */
    private final Integer status;
    /**
     * 名称。
     */
    private final String name;

}
