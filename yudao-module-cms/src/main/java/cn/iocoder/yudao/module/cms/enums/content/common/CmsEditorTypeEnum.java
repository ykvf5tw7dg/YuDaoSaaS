package cn.iocoder.yudao.module.cms.enums.content.common;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * CMS 正文编辑器类型枚举。
 */
@Getter
@RequiredArgsConstructor
public enum CmsEditorTypeEnum implements ArrayValuable<Integer> {

    RICH_TEXT(1, "富文本"),
    MARKDOWN(2, "Markdown");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(CmsEditorTypeEnum::getType).toArray(Integer[]::new);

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
