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
public enum MemberGiftCardTakeTypeEnum implements IntArrayValuable {

    TAKE_TYPE_WORD(11, "卡密兑换"),
    TAKE_TYPE_BUY(21, "在线购买"),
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

    public static MemberGiftCardTakeTypeEnum getByType(Integer type) {
        return EnumUtil.getBy(MemberGiftCardTakeTypeEnum.class,
                e -> Objects.equals(type, e.getType()));
    }

}
