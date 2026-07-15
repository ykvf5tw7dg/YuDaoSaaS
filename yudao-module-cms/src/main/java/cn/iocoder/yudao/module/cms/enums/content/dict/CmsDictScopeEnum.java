package cn.iocoder.yudao.module.cms.enums.content.dict;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * CMS 字典共享范围枚举。
 */
@Getter
@RequiredArgsConstructor
public enum CmsDictScopeEnum implements ArrayValuable<Integer> {

    PRIVATE(0, "本站私有"),
    CHILD_SITE(1, "子站点共享"),
    GLOBAL(2, "全局共享");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(CmsDictScopeEnum::getScope).toArray(Integer[]::new);

    /**
     * 范围值
     */
    private final Integer scope;
    /**
     * 范围名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

}
