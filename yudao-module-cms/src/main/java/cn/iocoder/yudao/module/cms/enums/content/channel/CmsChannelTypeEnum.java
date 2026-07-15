package cn.iocoder.yudao.module.cms.enums.content.channel;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * CMS 栏目类型枚举。
 */
@Getter
@RequiredArgsConstructor
public enum CmsChannelTypeEnum implements ArrayValuable<Integer> {

    NORMAL(1, "常规栏目"),
    SINGLE_PAGE(2, "单页栏目"),
    LINK(3, "转向链接"),
    LINK_CHILD(4, "链接到第一个子栏目");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(CmsChannelTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型值
     */
    private final Integer type;
    /**
     * 类型名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

}
