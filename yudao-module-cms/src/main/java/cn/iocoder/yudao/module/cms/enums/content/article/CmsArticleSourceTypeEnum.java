package cn.iocoder.yudao.module.cms.enums.content.article;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * CMS 文章与源文章的关系类型枚举。
 */
@Getter
@RequiredArgsConstructor
public enum CmsArticleSourceTypeEnum implements ArrayValuable<Integer> {

    NORMAL(0, "常规"),
    COPY(1, "复制"),
    MAP(2, "映射"),
    REFERENCE(3, "引用");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(CmsArticleSourceTypeEnum::getType).toArray(Integer[]::new);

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
