package cn.iocoder.yudao.module.shop.enums.point;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.RoundingMode;

/**
 * 积分舍入方式枚举。
 */
@Getter
@AllArgsConstructor
public enum ShopPointRoundingModeEnum {

    FLOOR(10, "向下取整", RoundingMode.FLOOR),
    HALF_UP(20, "四舍五入", RoundingMode.HALF_UP),
    CEILING(30, "向上取整", RoundingMode.CEILING);

    /**
     * 状态值。
     */
    private final Integer mode;
    /**
     * 名称。
     */
    private final String name;
    /**
     * BigDecimal 舍入方式。
     */
    private final RoundingMode roundingMode;

    /**
     * 根据状态值获取舍入方式。
     *
     * @param mode 状态值
     * @return BigDecimal 舍入方式
     */
    public static RoundingMode getRoundingMode(Integer mode) {
        for (ShopPointRoundingModeEnum value : values()) {
            if (value.mode.equals(mode)) {
                return value.roundingMode;
            }
        }
        return FLOOR.roundingMode;
    }

}
