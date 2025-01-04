package cn.iocoder.yudao.module.member.enums.giftrecord;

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
public enum MemberGiftRecordBizTypeEnum implements IntArrayValuable {

    CARD_ADD_BEGIN(10,"","",true),
    CARD_ADD_GET(11, "礼品卡兑换", "激活获取，面值{}", true),
    CARD_ADD_BUY(12, "礼品卡购买", "购买获取，面值{}", true),
    CARD_ADD_SYS(13, "管理员操作", "后台获取，面值{}", true),
    CARD_ADD_END(19,"","",true),

    CARD_SUB_BEGIN(20,"","",false),
    CARD_SUB_RECHARGE(21, "礼品卡充值", "充值到钱包，面值{}", false),
    CARD_SUB_SYS(21, "管理员操作", "系统操作，面值{}", false),
    CARD_SUB_END(29,"","",false),
    ;

    /**
     * 类型
     */
    private final Integer type;
    /**
     * 名字
     */
    private final String name;
    /**
     * 描述
     */
    private final String description;
    /**
     * 是否为扣减余额
     */
    private final boolean add;

    @Override
    public int[] array() {
        return new int[0];
    }

    public static MemberGiftRecordBizTypeEnum getByType(Integer type) {
        return EnumUtil.getBy(MemberGiftRecordBizTypeEnum.class,
                e -> Objects.equals(type, e.getType()));
    }

}
