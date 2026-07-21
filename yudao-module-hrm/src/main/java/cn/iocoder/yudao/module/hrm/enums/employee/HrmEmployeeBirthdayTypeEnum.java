package cn.iocoder.yudao.module.hrm.enums.employee;

import cn.hutool.core.util.ArrayUtil;
import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工生日历法类型枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeBirthdayTypeEnum implements ArrayValuable<Integer> {

    SOLAR(1, "公历"),
    LUNAR(2, "农历");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(HrmEmployeeBirthdayTypeEnum::getType).toArray(Integer[]::new);

    private final Integer type;
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmEmployeeBirthdayTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }

}
