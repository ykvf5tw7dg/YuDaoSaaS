package cn.iocoder.yudao.module.cms.enums.content.article;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * CMS 文章录入来源枚举。
 */
@Getter
@RequiredArgsConstructor
public enum CmsArticleInputTypeEnum implements ArrayValuable<Integer> {

    NORMAL(0, "常规"),
    CONTRIBUTION(1, "投稿"),
    COLLECTION(2, "采集"),
    INTERFACE(3, "接口"),
    INTERNAL_PUSH(4, "站内推送"),
    EXTERNAL_PUSH(5, "站群推送");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(CmsArticleInputTypeEnum::getType).toArray(Integer[]::new);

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
