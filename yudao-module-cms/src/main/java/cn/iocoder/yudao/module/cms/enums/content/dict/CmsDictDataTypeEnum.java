package cn.iocoder.yudao.module.cms.enums.content.dict;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * CMS 字典值数据类型枚举。
 */
@Getter
@RequiredArgsConstructor
public enum CmsDictDataTypeEnum implements ArrayValuable<Integer> {

    STRING(0, "字符串"),
    INTEGER(1, "整数");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(CmsDictDataTypeEnum::getType).toArray(Integer[]::new);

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
