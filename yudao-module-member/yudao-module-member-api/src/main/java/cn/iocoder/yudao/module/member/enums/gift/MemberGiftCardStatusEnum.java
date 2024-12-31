package cn.iocoder.yudao.module.member.enums.gift;

import cn.hutool.core.util.EnumUtil;
import cn.iocoder.yudao.framework.common.core.IntArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

/**
 * 会员余额的业务类型枚举
 *
 * @author 梁栋
 */
@AllArgsConstructor
@Getter
public enum MemberGiftCardStatusEnum implements IntArrayValuable {

    CARD_EMPTY(11, "未领取"),
    CARD_GET(21, "已领取"),
    CARD_USE(31, "已使用"),
    CARD_CANCEL(41, "已作废"),
    ;

    /**
     * 类型
     */
    private final Integer type;
    /**
     * 名字
     */
    private final String name;

    @Override
    public int[] array() {
        return new int[0];
    }

    public static MemberGiftCardStatusEnum getByType(Integer type) {
        return EnumUtil.getBy(MemberGiftCardStatusEnum.class,
                e -> Objects.equals(type, e.getType()));
    }

}
