package cn.iocoder.yudao.module.shop.enums.point;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 会员积分业务类型枚举。
 */
@Getter
@AllArgsConstructor
public enum ShopPointBizTypeEnum {

    SALE_ORDER(10, "购买商品获得积分"),
    SALE_ORDER_CANCEL(20, "取消订单退回积分"),
    ADMIN_ADD(30, "管理员手动增加积分"),
    ADMIN_DEDUCT(40, "管理员手动减少积分");

    /**
     * 类型。
     */
    private final Integer type;
    /**
     * 名称。
     */
    private final String name;

}
